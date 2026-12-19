# GitHub Actions runner 虚拟机配置自检报告

- 生成时间（UTC）：2026-12-19T13:09:01Z
- run_id: 50491234090  run_number: 1  job: inspect
- 仓库: 13510954098/zawu  分支: tmp/runner-vm-inspect-20261219  commit: cf9dab4f443dcb7c4c32200d4b8d0fe958add621

## 1. Runner 与镜像标识

```text
hostname: runnervmee2he
AGENT_TOOLSDIRECTORY=/opt/hostedtoolcache
ImageOS=ubuntu26
ImageVersion=20261214.36.1
RUNNER_ARCH=X64
RUNNER_ENVIRONMENT=github-hosted
RUNNER_NAME=GitHub Actions 1000003267
RUNNER_OS=Linux
RUNNER_TEMP=/home/runner/work/_temp
RUNNER_TOOL_CACHE=/opt/hostedtoolcache
RUNNER_TRACKING_ID=github_6a34616a-b9ec-42d9-89e0-c629449550ab
RUNNER_WORKSPACE=/home/runner/work/zawu
```

## 2. 操作系统 / 内核

```text
Linux runnervmee2he 7.0.0-1024-azure #25-Ubuntu SMP PREEMPT Wed Dec  2 14:21:04 UTC 2026 x86_64 GNU/Linux

PRETTY_NAME="Ubuntu 26.04.1 LTS"
NAME="Ubuntu"
VERSION_ID="26.04"
VERSION="26.04.1 LTS (Resolute Raccoon)"
VERSION_CODENAME=resolute
ID=ubuntu
ID_LIKE=debian
HOME_URL="https://www.ubuntu.com/"
SUPPORT_URL="https://help.ubuntu.com/"
BUG_REPORT_URL="https://bugs.launchpad.net/ubuntu/"
PRIVACY_POLICY_URL="https://www.ubuntu.com/legal/terms-and-policies/privacy-policy"
UBUNTU_CODENAME=resolute
LOGO=ubuntu-logo

内核启动参数: BOOT_IMAGE=/vmlinuz-7.0.0-1024-azure root=PARTUUID=c7bbc59e-1815-4cdd-8b19-67e2ecf4a37c ro console=tty1 console=ttyS0 earlyprintk=ttyS0 nvme_core.io_timeout=240 rootflags=nobarrier,data=writeback,journal_async_commit,commit=30 panic=-1
```

## 3. CPU

```text
nproc: 4
Architecture:                            x86_64
CPU op-mode(s):                          32-bit, 64-bit
Address sizes:                           48 bits physical, 48 bits virtual
Byte Order:                              Little Endian
CPU(s):                                  4
On-line CPU(s) list:                     0-3
Vendor ID:                               AuthenticAMD
Model name:                              AMD EPYC 7763 64-Core Processor
CPU family:                              25
Model:                                   1
Thread(s) per core:                      2
Core(s) per socket:                      2
Socket(s):                               1
Stepping:                                1
BogoMIPS:                                4890.85
Flags:                                   fpu vme de pse tsc msr pae mce cx8 apic sep mtrr pge mca cmov pat pse36 clflush mmx fxsr sse sse2 ht syscall nx mmxext fxsr_opt pdpe1gb rdtscp lm constant_tsc rep_good nopl tsc_reliable nonstop_tsc cpuid extd_apicid aperfmperf tsc_known_freq pni pclmulqdq ssse3 fma cx16 pcid sse4_1 sse4_2 movbe popcnt aes xsave avx f16c rdrand hypervisor lahf_lm cmp_legacy svm cr8_legacy abm sse4a misalignsse 3dnowprefetch osvw topoext vmmcall fsgsbase bmi1 avx2 smep bmi2 erms invpcid rdseed adx smap clflushopt clwb sha_ni xsaveopt xsavec xgetbv1 xsaves user_shstk clzero xsaveerptr rdpru arat npt nrip_save tsc_scale vmcb_clean flushbyasid decodeassists pausefilter pfthreshold v_vmsave_vmload umip vaes vpclmulqdq rdpid fsrm
Virtualization:                          AMD-V
Hypervisor vendor:                       Microsoft
Virtualization type:                     full
L1d cache:                               64 KiB (2 instances)
L1i cache:                               64 KiB (2 instances)
L2 cache:                                1 MiB (2 instances)
L3 cache:                                32 MiB (1 instance)
NUMA node(s):                            1
NUMA node0 CPU(s):                       0-3
Vulnerability Gather data sampling:      Not affected
Vulnerability Ghostwrite:                Not affected
Vulnerability Indirect target selection: Not affected
Vulnerability Itlb multihit:             Not affected
Vulnerability L1tf:                      Not affected
Vulnerability Mds:                       Not affected
Vulnerability Meltdown:                  Not affected
Vulnerability Mmio stale data:           Not affected
Vulnerability Old microcode:             Not affected
Vulnerability Reg file data sampling:    Not affected
Vulnerability Retbleed:                  Not affected
Vulnerability Spec rstack overflow:      Vulnerable: Safe RET, no microcode
Vulnerability Spec store bypass:         Vulnerable
Vulnerability Spectre v1:                Mitigation; usercopy/swapgs barriers and __user pointer sanitization
Vulnerability Spectre v2:                Mitigation; Retpolines; STIBP disabled; RSB filling; PBRSB-eIBRS Not affected; BHI Not affected
Vulnerability Srbds:                     Not affected
Vulnerability Tsa:                       Vulnerable: No microcode
Vulnerability Tsx async abort:           Not affected
Vulnerability Vmscape:                   Not affected
```

## 4. 内存 / cgroup 限额

```text
               total        used        free      shared  buff/cache   available
Mem:            15Gi       1.3Gi        13Gi        40Mi       1.6Gi        14Gi
Swap:          3.0Gi          0B       3.0Gi

MemTotal:       16366600 kB
MemAvailable:   15013132 kB
SwapTotal:       3145724 kB
SwapFree:        3145724 kB
cgroup v2 cpu.max: n/a
cgroup v2 memory.max: n/a
cgroup v2 pids.max: n/a
ulimit -n: 65536   ulimit -u: 58121
```

## 5. 磁盘 / 文件系统

```text
Filesystem     Type      Size  Used Avail Use% Mounted on
/dev/root      ext4      145G   59G   86G  41% /
tmpfs          tmpfs     7.9G     0  7.9G   0% /dev/shm
tmpfs          tmpfs     3.2G 1016K  3.2G   1% /run
efivarfs       efivarfs  128M   32K  128M   1% /sys/firmware/efi/efivars
none           tmpfs     1.0M     0  1.0M   0% /run/credentials/systemd-journald.service
none           tmpfs     1.0M     0  1.0M   0% /run/credentials/systemd-resolved.service
/dev/sda13     ext4      989M   80M  842M   9% /boot
/dev/sda15     vfat      105M  6.3M   99M   7% /boot/efi
none           tmpfs     1.0M     0  1.0M   0% /run/credentials/systemd-networkd.service
tmpfs          tmpfs     1.6G  8.0K  1.6G   1% /run/user/1001
none           tmpfs     1.0M     0  1.0M   0% /run/credentials/getty@tty1.service
none           tmpfs     1.0M     0  1.0M   0% /run/credentials/serial-getty@ttyS0.service

NAME      SIZE TYPE FSTYPE MOUNTPOINT
sda       150G disk        
├─sda1  148.9G part ext4   /
├─sda13  1023M part ext4   /boot
├─sda14     4M part        
└─sda15   106M part vfat   /boot/efi
```

## 6. 虚拟化与云主机硬件标识

```text
systemd-detect-virt: microsoft
sys_vendor: Microsoft Corporation
product_name: Virtual Machine
product_version: Hyper-V UEFI Release v4.1
bios_vendor: Microsoft Corporation
board_vendor: Microsoft Corporation
chassis_vendor: Microsoft Corporation
CPU hypervisor flag: hypervisor
99eb:00:02.0 Ethernet controller: Mellanox Technologies MT27710 Family [ConnectX-4 Lx Virtual Function] (rev 80)
```

## 7. 网络

```text
lo               UNKNOWN        127.0.0.1/8 ::1/128 
eth0             UP             10.1.0.154/20 metric 100 fe80::6245:bdff:fed3:fd6d/64 
enP39403s1       UP             
docker0          DOWN           172.17.0.1/16 

default via 10.1.0.1 dev eth0 proto dhcp src 10.1.0.154 metric 100 
10.1.0.0/20 dev eth0 proto kernel scope link src 10.1.0.154 metric 100 
10.1.0.1 dev eth0 proto dhcp scope link src 10.1.0.154 metric 100 
168.63.129.16 via 10.1.0.1 dev eth0 proto dhcp src 10.1.0.154 metric 100 
169.254.169.254 via 10.1.0.1 dev eth0 proto dhcp src 10.1.0.154 metric 100 
172.17.0.0/16 dev docker0 proto kernel scope link src 172.17.0.1 linkdown 

出网 IP: 4.227.170.115
```

## 8. 云平台元数据（Azure IMDS，若可达）

```json
{
  "vmSize": "Standard_D4ads_v5",
  "location": "eastus",
  "osType": "Linux",
  "name": "B2MkQcgHuYlif3",
  "sku": "",
  "offer": "",
  "version": "20261214.36.1",
  "azEnvironment": "AzurePublicCloud"
}
```

## 9. 预装工具链与资源

```text
docker: Docker version 29.4.2, build 055a478
python3: Python 3.14.4
node: v24.24.0
npm: 11.21.3
dotnet: 11.0.101
gcc: gcc (Ubuntu 15.2.0-16ubuntu1) 15.2.0
go: flag provided but not defined: -version
java: openjdk 25.0.5.1 2026-11-17 LTS
php: PHP 8.5.4 (cli) (built: Dec  6 2026 23:31:12) (NTS)
ruby: ruby 3.3.8 (2025-04-09 revision b200bad6cd) [x86_64-linux-gnu]
hostedtoolcache 子目录数: 9
hostedtoolcache 占用: 5.6G
```

> 由临时工作流 tmp-runner-vm-inspect 自动生成；采集脚本均为只读操作。
