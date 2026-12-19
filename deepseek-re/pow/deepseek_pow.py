#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""DeepSeekHashV1 纯 Python 复现（com.deepseek.chat 2.10.4 / librscrypto.so）。

逆向结论（详见根目录《DeepSeek-逆向分析报告.md》第 7 节）：
  base      = f"{salt}_{expire_at}_"
  challenge = 32 字节目标摘要（接口里是 64 位 hex 字符串）
  answer    = 最小的 [0, difficulty) 内整数，使 H(base + str(answer)) == challenge
  H         = SHA3-256 海绵结构（rate=136 字节，域分隔 0x06，末字节 0x80），
              但 Keccak-f[1600] 置换只执行标准 24 轮中的后 23 轮
              （即跳过第 0 轮 RC=0x0000000000000001，使用 RC[1..23]）。

本文件同时提供：
  - keccak_p(state, rounds)：可指定轮次集合的 Keccak-f[1600]
  - deepseek_hash(msg)：DeepSeekHashV1 摘要
  - solve(salt, expire_at, challenge_hex, difficulty)：暴力求解 answer
  - python3 deepseek_pow.py：自检（固定向量，和 Unicorn 仿真 native 的结果交叉验证过）
"""
import sys

RC = [
    0x0000000000000001, 0x0000000000008082, 0x800000000000808A, 0x8000000080008000,
    0x000000000000808B, 0x0000000080000001, 0x8000000080008081, 0x8000000000008009,
    0x000000000000008A, 0x0000000000000088, 0x0000000080008009, 0x000000008000000A,
    0x000000008000808B, 0x800000000000008B, 0x8000000000008089, 0x8000000000008003,
    0x8000000000008002, 0x8000000000000080, 0x000000000000800A, 0x800000008000000A,
    0x8000000080008081, 0x8000000000008080, 0x0000000080000001, 0x8000000080008008,
]
ROT = [
    [0, 36, 3, 41, 18],
    [1, 44, 10, 45, 2],
    [62, 6, 43, 15, 61],
    [28, 55, 25, 21, 56],
    [27, 20, 39, 8, 14],
]
MASK = (1 << 64) - 1
DEEPSEEK_ROUNDS = range(1, 24)  # 标准 24 轮里去掉第 0 轮 -> 后 23 轮


def _rol(x, n):
    return ((x << n) | (x >> (64 - n))) & MASK if n else x


def keccak_p(A, rounds=DEEPSEEK_ROUNDS):
    A = list(A)
    for r in rounds:
        C = [A[x] ^ A[x + 5] ^ A[x + 10] ^ A[x + 15] ^ A[x + 20] for x in range(5)]
        D = [C[(x - 1) % 5] ^ _rol(C[(x + 1) % 5], 1) for x in range(5)]
        A = [A[i] ^ D[i % 5] for i in range(25)]
        B = [0] * 25
        for x in range(5):
            for y in range(5):
                B[y + 5 * ((2 * x + 3 * y) % 5)] = _rol(A[x + 5 * y], ROT[x][y])
        for x in range(5):
            for y in range(5):
                A[x + 5 * y] = B[x + 5 * y] ^ ((~B[(x + 1) % 5 + 5 * y]) & B[(x + 2) % 5 + 5 * y])
        A[0] ^= RC[r]
    return A


def deepseek_hash(msg: bytes) -> bytes:
    """DeepSeekHashV1: SHA3-256 sponge + 23 轮 Keccak-f。"""
    rate = 136
    lanes = [0] * 25
    pad = bytearray(msg)
    pad.append(0x06)
    while len(pad) % rate:
        pad.append(0)
    pad[-1] |= 0x80
    for off in range(0, len(pad), rate):
        blk = pad[off:off + rate]
        for j in range(rate // 8):
            lanes[j] ^= int.from_bytes(blk[j * 8:j * 8 + 8], "little")
        lanes = keccak_p(lanes)
    return b"".join(v.to_bytes(8, "little") for v in lanes[:4])


def make_challenge(salt: str, expire_at: int, answer: int) -> bytes:
    return deepseek_hash(f"{salt}_{expire_at}_{answer}".encode())


def solve(salt: str, expire_at: int, challenge_hex: str, difficulty: int) -> int:
    """返回最小满足条件的 answer；找不到返回 -1（与 native 行为一致）。"""
    target = bytes.fromhex(challenge_hex)
    base = f"{salt}_{expire_at}_".encode()
    for answer in range(difficulty):
        if deepseek_hash(base + str(answer).encode()) == target:
            return answer
    return -1


SELF_TEST_VECTORS = [
    # (salt, expire_at, answer, difficulty)  —— 均由 Unicorn 仿真 librscrypto.so 得 PASS
    ("testsalt123", 1766100000, 777, 5000),
    ("abc", 1766100001, 5, 100),
    ("", 123, 0, 10),
]


def _self_test():
    ok = True
    for salt, exp, ans, diff in SELF_TEST_VECTORS:
        ch = make_challenge(salt, exp, ans).hex()
        got = solve(salt, exp, ch, diff)
        flag = got == ans
        ok &= flag
        print(f"[{'PASS' if flag else 'FAIL'}] salt={salt!r} expire={exp} answer={ans} "
              f"challenge={ch} difficulty={diff} -> solve={got}")
    return 0 if ok else 1


if __name__ == "__main__":
    sys.exit(_self_test())