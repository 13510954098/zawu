$ErrorActionPreference = 'Continue'
$exe = "$env:RUNNER_TEMP\Doubao_installer_2.41.16.exe"
$log = "out\install_attempts.log"
function Find-App {
  $cands = @(
    "$env:LOCALAPPDATA\Programs\Doubao\Doubao.exe",
    "$env:LOCALAPPDATA\Doubao\Doubao.exe",
    "$env:LOCALAPPDATA\Programs\Doubao\Doubao\Doubao.exe",
    "C:\Program Files\Doubao\Doubao.exe",
    "C:\Program Files (x86)\Doubao\Doubao.exe"
  )
  foreach ($c in $cands) { if (Test-Path $c) { return $c } }
  return $null
}
$argsList = @('/S', '--quiet', 'quiet_install', '/quiet', '--command=quiet_install', '/quiet_install')
foreach ($a in $argsList) {
  Add-Content $log "=== attempt arg: $a ==="
  try {
    $p = Start-Process -FilePath $exe -ArgumentList $a -PassThru
    $ok = $false
    for ($i = 0; $i -lt 45; $i++) {
      Start-Sleep -Seconds 2
      $f = Find-App
      if ($f) { Add-Content $log "FOUND app at $f after $($i*2)s arg=$a"; $ok = $true; break }
      if ($p.HasExited -and $i -gt 3) { Add-Content $log "installer exited code=$($p.ExitCode) after $($i*2)s arg=$a"; break }
    }
    if ($ok) { Add-Content $log "SUCCESS_ARG=$a"; Add-Content $env:GITHUB_ENV "INSTALL_ARG=$a"; break }
    if (-not $p.HasExited) { try { $p.Kill() } catch {} }
    Get-Process | Where-Object { $_.Path -like '*Doubao_installer*' -or $_.ProcessName -match 'Doubao_installer|Saman' } | ForEach-Object { try { Stop-Process -Id $_.Id -Force } catch {} }
    Start-Sleep -Seconds 2
  } catch { Add-Content $log "ERR $_" }
}
Add-Content $log "--- registry scan ---"
reg query "HKCU\Software" /f "doubao" /s 2>&1 | Add-Content $log
reg query "HKLM\SOFTWARE" /f "Doubao" /s 2>&1 | Select-Object -First 60 | Add-Content $log
Add-Content $log "--- find Doubao.exe ---"
Get-ChildItem -Path C:\ -Filter Doubao.exe -Recurse -Depth 4 -ErrorAction SilentlyContinue | Select-Object -ExpandProperty FullName | Add-Content $log
$f = Find-App
if ($f) { Add-Content $env:GITHUB_ENV "APP_EXE=$f" }
