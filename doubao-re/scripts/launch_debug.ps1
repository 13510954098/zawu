$ErrorActionPreference = 'Continue'
$exe = $env:APP_EXE
$argList = @('--remote-debugging-port=9222', '--remote-allow-origins=*', '--enable-logging', '--v=1')
$p = Start-Process -FilePath $exe -ArgumentList $argList -PassThru -RedirectStandardOutput out/launch_stdout.log -RedirectStandardError out/launch_stderr.log
"launched pid=$($p.Id)" | Tee-Object out/cdp_launch.txt
$ok = $false
for ($i = 0; $i -lt 45; $i++) {
  Start-Sleep -Seconds 2
  try { $v = Invoke-WebRequest -UseBasicParsing -Uri 'http://127.0.0.1:9222/json/version' -TimeoutSec 3; $v.Content | Out-File out/cdp_version.json; $ok = $true; break } catch {}
}
"cdp_ok=$ok after $($i*2)s" | Tee-Object -Append out/cdp_launch.txt
Start-Sleep -Seconds 35
try { (Invoke-WebRequest -UseBasicParsing -Uri 'http://127.0.0.1:9222/json/list' -TimeoutSec 5).Content | Out-File out/cdp_targets_raw.json } catch { "targets err $_" | Out-File out/cdp_targets_raw.json }
try { (Invoke-WebRequest -UseBasicParsing -Uri 'http://127.0.0.1:9229/json/list' -TimeoutSec 3).Content | Out-File out/node_targets_raw.json } catch { "node inspect err $_" | Out-File out/node_targets_raw.json }
Get-CimInstance Win32_Process | Where-Object { $_.ExecutablePath -like '*Doubao*' -or $_.CommandLine -like '*Doubao*' -or $_.Name -match '^(Doubao|ttdaemon|push_detect|ghelper)' } | Select-Object ProcessId,ParentProcessId,Name,ExecutablePath,CommandLine | Format-List | Out-File -Width 600 out/processes_dbg.txt
$pids = (Get-Process | Where-Object { $_.Path -like '*Doubao*' -or $_.ProcessName -match '^Doubao' } | Select-Object -ExpandProperty Id) -join '|'
if ($pids) { netstat -ano | Select-String -Pattern "LISTENING" | Select-String -Pattern $pids | Out-File out/netstat_listen_app.txt }
Get-NetTCPConnection -ErrorAction SilentlyContinue | Select-Object LocalAddress,LocalPort,RemoteAddress,RemotePort,State,OwningProcess | Format-Table -AutoSize | Out-File -Width 300 out/tcp_dbg.txt
Get-DnsClientCache | Select-Object Entry,Name,Data | Format-Table -AutoSize | Out-File -Width 300 out/dns_cache_dbg.txt
Get-ChildItem "$env:APPDATA","$env:LOCALAPPDATA" -Directory -ErrorAction SilentlyContinue | Where-Object { $_.Name -match 'doubao|saman|lark|bytedance|cici|dola' } | ForEach-Object {
  "=== $($_.FullName) ===" | Out-File -Append out/data_tree.txt
  Get-ChildItem $_.FullName -Recurse -Depth 2 -ErrorAction SilentlyContinue | Select-Object FullName,Length | Format-Table -AutoSize | Out-File -Append -Width 400 out/data_tree.txt
}
