$ErrorActionPreference = 'Continue'
"APP_EXE=$env:APP_EXE" | Out-File out/app_exe.txt
$dir = Split-Path $env:APP_EXE
"DIR=$dir" | Add-Content out/app_exe.txt
Get-ChildItem -Path $dir -Recurse -Depth 3 -ErrorAction SilentlyContinue | Select-Object FullName,Length,LastWriteTime | Format-Table -AutoSize | Out-File -Width 400 out/app_tree.txt
foreach ($rel in @('manifest.json', 'local_webcontents\apps\env.json', 'local_webcontents\biz\env.json', 'local_webcontents\apps\entry-main\manifest.json')) {
  if (Test-Path (Join-Path $dir $rel)) { Copy-Item (Join-Path $dir $rel) (Join-Path out ('installed_' + ($rel -replace '[\\/]', '_'))) }
}
$regPaths = @('HKCU:\Software\Doubao', 'HKCU:\Software\doubao', 'HKLM:\SOFTWARE\Doubao', 'HKLM:\SOFTWARE\WOW6432Node\Doubao')
foreach ($r in $regPaths) { if (Test-Path $r) { Get-ItemProperty $r | Format-List * | Out-File -Append out/registry.txt } }
Get-ChildItem HKCU:\Software | Where-Object { $_.Name -match 'doubao|saman|lark|bytedance' } | Out-File -Append out/registry.txt
Get-ItemProperty 'HKCU:\Software\Microsoft\Windows\CurrentVersion\Uninstall\*' -ErrorAction SilentlyContinue | Where-Object { $_.DisplayName -match 'Doubao|豆包' } | Format-List * | Out-File -Append out/registry.txt
Get-ItemProperty 'HKLM:\Software\Microsoft\Windows\CurrentVersion\Uninstall\*' -ErrorAction SilentlyContinue | Where-Object { $_.DisplayName -match 'Doubao|豆包' } | Format-List * | Out-File -Append out/registry.txt
Get-ChildItem "$env:APPDATA","$env:LOCALAPPDATA" -Directory -ErrorAction SilentlyContinue | Where-Object { $_.Name -match 'doubao|saman|lark|bytedance|cici|dola' } | Select-Object FullName | Out-File -Append out/data_dirs_before.txt
