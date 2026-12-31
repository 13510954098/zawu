$ErrorActionPreference = 'Continue'
$exe = "$env:RUNNER_TEMP\Doubao_installer_2.41.16.exe"
$log = "out\install_attempts.log"
$main = "$env:LOCALAPPDATA\Doubao\Application\Doubao.exe"
function Find-App {
  $cands = @(
    "$env:LOCALAPPDATA\Doubao\Application\Doubao.exe",
    "$env:LOCALAPPDATA\Programs\Doubao\Doubao.exe",
    "C:\Program Files\Doubao\Doubao.exe"
  )
  foreach ($c in $cands) { if ((Test-Path $c) -and ((Get-Item $c).Length -gt 1000000)) { return $c } }
  return $null
}
Add-Content $log "=== run installer --quiet ==="
$p = Start-Process -FilePath $exe -ArgumentList '--quiet' -PassThru
$found = $null
for ($i = 0; $i -lt 150; $i++) {
  Start-Sleep -Seconds 2
  if (Test-Path $main) { $sz = (Get-Item $main).Length; if ($sz -gt 1000000) { $found = $main; Add-Content $log "FOUND main exe size=$sz after $($i*2)s"; break } }
  if ($p.HasExited -and $i -gt 3) { Add-Content $log "installer exited code=$($p.ExitCode) after $($i*2)s" }
}
if (-not $found) {
  Add-Content $log "--- registry scan ---"
  reg query "HKCU\Software\Doubao" 2>&1 | Add-Content $log
  Add-Content $log "--- find Doubao.exe ---"
  Get-ChildItem "$env:LOCALAPPDATA\Doubao" -Filter Doubao.exe -Recurse -Depth 5 -ErrorAction SilentlyContinue | Select-Object FullName,Length | Format-Table -AutoSize | Out-File -Append -Width 300 $log
  $found = Find-App
}
if ($found) {
  Add-Content $log "APP_EXE=$found"
  Add-Content $env:GITHUB_ENV "APP_EXE=$found"
  Add-Content $env:GITHUB_ENV "INSTALLED=1"
}
