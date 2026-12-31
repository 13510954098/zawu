$ErrorActionPreference = 'Continue'
$exe = $env:APP_EXE
Clear-DnsClientCache -ErrorAction SilentlyContinue
$p = Start-Process -FilePath $exe -PassThru
"launched pid=$($p.Id)" | Out-File out/plain_launch.txt
Start-Sleep -Seconds 30
Get-CimInstance Win32_Process | Where-Object { $_.ExecutablePath -like '*Doubao*' -or $_.CommandLine -like '*Doubao*' -or $_.Name -match '^(Doubao|ttdaemon|push_detect|ghelper)' } | Select-Object ProcessId,ParentProcessId,Name,ExecutablePath,CommandLine | Format-List | Out-File -Width 600 out/processes_plain.txt
Get-Process | Where-Object { $_.Path -like '*Doubao*' -or $_.ProcessName -match '^Doubao' } | ForEach-Object {
  "=== PID $($_.Id) $($_.ProcessName) ===" | Out-File -Append -Width 500 out/modules_plain.txt
  try { $_.Modules | Select-Object ModuleName,FileName | Format-Table -AutoSize | Out-File -Append -Width 500 out/modules_plain.txt } catch { "ERR $_" | Out-File -Append out/modules_plain.txt }
}
Get-DnsClientCache | Select-Object Entry,Name,Data | Format-Table -AutoSize | Out-File -Width 300 out/dns_cache.txt
Get-NetTCPConnection -ErrorAction SilentlyContinue | Where-Object { $_.State -ne 'Listen' } | Select-Object LocalAddress,LocalPort,RemoteAddress,RemotePort,State,OwningProcess | Format-Table -AutoSize | Out-File -Width 300 out/tcp_plain.txt
netstat -ano | Out-File out/netstat_plain.txt
Get-ChildItem "$env:APPDATA","$env:LOCALAPPDATA" -Directory -ErrorAction SilentlyContinue | Where-Object { $_.Name -match 'doubao|saman|lark|bytedance|cici|dola' } | Select-Object FullName | Out-File out/data_dirs_after.txt
try {
  Add-Type -AssemblyName System.Windows.Forms,System.Drawing
  $b = [System.Windows.Forms.Screen]::PrimaryScreen.Bounds
  $bmp = New-Object System.Drawing.Bitmap $b.Width, $b.Height
  $g = [System.Drawing.Graphics]::FromImage($bmp)
  $g.CopyFromScreen($b.Location, [System.Drawing.Point]::Empty, $b.Size)
  $bmp.Save("$((Get-Location).Path)\out\desktop_plain.png")
} catch { "screenshot err: $_" | Out-File out/screenshot_err.txt }
Get-Process | Where-Object { $_.Path -like '*Doubao*' -or $_.ProcessName -match '^(Doubao|ttdaemon|push_detect|ghelper)' } | ForEach-Object { try { Stop-Process -Id $_.Id -Force -ErrorAction SilentlyContinue } catch {} }
Start-Sleep -Seconds 3
