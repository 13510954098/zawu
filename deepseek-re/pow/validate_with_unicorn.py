#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""用 Unicorn 仿真 librscrypto.so 的 JNI 下层函数 FUN_00119bc0，交叉验证 deepseek_pow.py 的还原。

用法:
  python3 validate_with_unicorn.py <path/to/librscrypto.so>

依赖: unicorn, pyelftools
输出: 每个向量 PASS/FAIL；全部 PASS 退出码 0。

说明:
  - librscrypto.so 是 aarch64 ELF；在 x86_64 主机上直接用 Unicorn 跑。
  - FUN_00119bc0(challenge_hex_ptr, challenge_hex_len, base_ptr, base_len, difficulty)
    第 1/2 参是 64 位 hex 的 challenge 字符串（按 UTF-8），第 3/4 参是 base 字节串。
  - 重定位: 1027=RELATIVE -> BASE+addend；1025/1026=GLOB_DAT/JUMP_SLOT -> 本地打桩 (libc 函数用 Python 模拟)。
"""
import struct
import sys

from elftools.elf.elffile import ELFFile
from unicorn import Uc, UcError, UC_ARCH_ARM64, UC_MODE_ARM, UC_HOOK_CODE
from unicorn.arm64_const import (
    UC_ARM64_REG_X0, UC_ARM64_REG_X1, UC_ARM64_REG_X2, UC_ARM64_REG_X3, UC_ARM64_REG_X4,
    UC_ARM64_REG_SP, UC_ARM64_REG_LR, UC_ARM64_REG_PC,
)

sys.path.insert(0, __file__.rsplit("/", 1)[0])
from deepseek_pow import make_challenge, SELF_TEST_VECTORS  # noqa: E402

BASE = 0x10000000
ENTRY_OFF = 0x19BC0          # FUN_00119bc0 (文件 vaddr)
STUB = BASE + 0x380000
HEAP = BASE + 0x400000
STACK = BASE + 0x7F0000


class LiteEmu:
    def __init__(self, so_path: str):
        self.data = open(so_path, "rb").read()
        self.mu = mu = Uc(UC_ARCH_ARM64, UC_MODE_ARM)
        mu.mem_map(BASE, 0x800000)
        f = open(so_path, "rb")
        elf = ELFFile(f)
        for seg in [s for s in elf.iter_segments() if s["p_type"] == "PT_LOAD"]:
            mu.mem_write(BASE + seg["p_vaddr"], self.data[seg["p_offset"]:seg["p_offset"] + seg["p_filesz"]])
        ds = elf.get_section_by_name(".dynsym")
        relocs = []
        for secname in (".rela.dyn", ".rela.plt"):
            sec = elf.get_section_by_name(secname)
            if sec is None:
                continue
            for r in sec.iter_relocations():
                relocs.append((r["r_offset"], r["r_info_type"], r["r_info_sym"], r["r_addend"]))
        self.name2stub, self.stub2name = {}, {}

        def stub_for(name):
            if name not in self.name2stub:
                a = STUB + 4 * len(self.name2stub)
                self.name2stub[name] = a
                self.stub2name[a] = name
            return self.name2stub[name]

        for off, typ, sym_i, addend in relocs:
            if typ == 1027:  # R_AARCH64_RELATIVE
                mu.mem_write(BASE + off, struct.pack("<Q", (BASE + addend) & 0xFFFFFFFFFFFFFFFF))
            elif typ in (1025, 1026):  # GLOB_DAT / JUMP_SLOT
                name = ds.get_symbol(sym_i).name or f"sym_{sym_i}"
                mu.mem_write(BASE + off, struct.pack("<Q", stub_for(name)))
        f.close()
        self.heap_ptr = HEAP
        self.allocs = {}
        self.errno_ptr = 0
        mu.hook_add(UC_HOOK_CODE, self._stub, begin=STUB, end=STUB + 0x2000)

    def _alloc(self, sz):
        sz = max(sz, 1)
        a = (self.heap_ptr + 15) & ~15
        self.heap_ptr = a + sz + 16
        self.allocs[a] = sz
        return a

    def _stub(self, uc, addr, size, user):
        name = self.stub2name.get(addr)
        x = [uc.reg_read(UC_ARM64_REG_X0 + i) for i in range(6)]
        lr = uc.reg_read(UC_ARM64_REG_LR)
        ret = 0
        if name == "malloc":
            ret = self._alloc(x[0])
        elif name == "free":
            ret = 0
        elif name == "calloc":
            s = x[0] * x[1]
            ret = self._alloc(s)
            uc.mem_write(ret, b"\0" * s)
        elif name == "realloc":
            if x[0] == 0:
                ret = self._alloc(x[1])
            else:
                ret = self._alloc(x[1])
                uc.mem_write(ret, bytes(uc.mem_read(x[0], min(self.allocs.get(x[0], x[1]), x[1]))))
        elif name == "posix_memalign":
            p = self._alloc(x[2] + x[1])
            uc.mem_write(x[0], struct.pack("<Q", p))
            ret = 0
        elif name in ("memcpy", "memmove"):
            if x[2]:
                uc.mem_write(x[0], bytes(uc.mem_read(x[1], x[2])))
            ret = x[0]
        elif name == "memset":
            if x[2]:
                uc.mem_write(x[0], bytes([x[1] & 0xFF]) * x[2])
            ret = x[0]
        elif name == "memcmp":
            a = bytes(uc.mem_read(x[0], x[2]))
            b = bytes(uc.mem_read(x[1], x[2]))
            ret = 0 if a == b else (1 if a > b else -1)
        elif name == "strlen":
            buf = bytes(uc.mem_read(x[0], 512))
            ret = buf.index(0)
        elif name == "__errno":
            if not self.errno_ptr:
                self.errno_ptr = self._alloc(8)
            ret = self.errno_ptr
        elif name in ("pthread_getspecific", "pthread_setspecific", "pthread_key_create",
                      "pthread_key_delete", "pthread_rwlock_rdlock", "pthread_rwlock_unlock",
                      "pthread_rwlock_wrlock", "__cxa_atexit", "write", "writev"):
            ret = 0
        elif name == "abort":
            raise RuntimeError("native abort() called (panic)")
        uc.reg_write(UC_ARM64_REG_X0, ret & 0xFFFFFFFFFFFFFFFF)
        uc.reg_write(UC_ARM64_REG_PC, lr)

    def run_native(self, base: bytes, challenge_hex: bytes, difficulty: int) -> int:
        self.heap_ptr = HEAP
        self.allocs.clear()
        mu = self.mu
        bp, cp = BASE + 0x200000, BASE + 0x210000
        mu.mem_write(bp, base)
        mu.mem_write(cp, challenge_hex)
        # FUN_00119bc0(challenge_hex_ptr, challenge_hex_len, base_ptr, base_len, difficulty)
        mu.reg_write(UC_ARM64_REG_X0, cp)
        mu.reg_write(UC_ARM64_REG_X1, len(challenge_hex))
        mu.reg_write(UC_ARM64_REG_X2, bp)
        mu.reg_write(UC_ARM64_REG_X3, len(base))
        mu.reg_write(UC_ARM64_REG_X4, difficulty)
        mu.reg_write(UC_ARM64_REG_SP, STACK)
        mu.reg_write(UC_ARM64_REG_LR, 0)
        mu.emu_start(BASE + ENTRY_OFF, 0, timeout=60_000_000, count=200_000_000)
        return mu.reg_read(UC_ARM64_REG_X0)


def main():
    so = sys.argv[1] if len(sys.argv) > 1 else "decoded/lib/arm64-v8a/librscrypto.so"
    emu = LiteEmu(so)
    ok = True
    for salt, exp, ans, diff in SELF_TEST_VECTORS:
        base = f"{salt}_{exp}_".encode()
        ch_hex = make_challenge(salt, exp, ans).hex().encode()
        r = emu.run_native(base, ch_hex, diff)
        flag = (r == ans)
        ok &= flag
        print(f"[{'PASS' if flag else 'FAIL'}] salt={salt!r} expire={exp} answer={ans} difficulty={diff} native={r}")
    print("ALL PASS" if ok else "SOME FAIL")
    return 0 if ok else 1


if __name__ == "__main__":
    sys.exit(main())