$ErrorActionPreference = 'Continue'
$exe = "$env:RUNNER_TEMP\Doubao_installer_2.41.16.exe"
$log = "out\install_attempts.log"
$found = $null
function Find-App {
  $cands = @(
    "$env:LOCALAPPDATA\Doubao\Application\Doubao.exe",
    "$env:LOCALAPPDATA\Doubao\Application\app\launcher\Doubao.exe",
    "$env:LOCALAPPDATA\Programs\Doubao\Doubao.exe",
    "$env:LOCALAPPDATA\Programs\Doubao\Doubao\Doubao.exe",
    "C:\Program Files\Doubao\Doubao.exe"
  )
  foreach ($c in $cands) { if (Test-Path $c) { return $c } }
  return $null
}
Add-Content $log "=== run installer --quiet ==="
$p = Start-Process -FilePath $exe -ArgumentList '--quiet' -PassThru
for ($i = 0; $i -lt 90; $i++) {
  Start-Sleep -Seconds 2
  $f = Find-App
  if ($f) { Add-Content $log "FOUND app at $f after $($i*2)s"; $found = $f; break }
  if ($p.HasExited -and $i -gt 2) { Add-Content $log "installer exited code=$($p.ExitCode) after $($i*2)s" }
}
if (-not $found) {
  Add-Content $log "--- registry scan ---"
  reg query "HKCU\Software" /f "doubao" /s 2>&1 | Select-Object -First 80 | Add-Content $log
  Add-Content $log "--- find Doubao.exe ---"
  Get-ChildItem "$env:LOCALAPPDATA\Doubao" -Filter Doubao.exe -Recurse -Depth 4 -ErrorAction SilentlyContinue | Select-Object -ExpandProperty FullName | Add-Content $log
  $found = Find-App
}
if ($found) {
  Add-Content $log "APP_EXE=$found"
  Add-Content $env:GITHUB_ENV "APP_EXE=$found"
  Add-Content $env:GITHUB_ENV "INSTALLED=1"
}
