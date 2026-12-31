$ErrorActionPreference = 'Continue'
try {
  Add-Type -AssemblyName System.Windows.Forms,System.Drawing
  $b = [System.Windows.Forms.Screen]::PrimaryScreen.Bounds
  $bmp = New-Object System.Drawing.Bitmap $b.Width, $b.Height
  $g = [System.Drawing.Graphics]::FromImage($bmp)
  $g.CopyFromScreen($b.Location, [System.Drawing.Point]::Empty, $b.Size)
  $bmp.Save("$((Get-Location).Path)\out\desktop_dbg.png")
} catch { "screenshot err $_" | Out-File out/screenshot_err2.txt }
$ud = "$env:LOCALAPPDATA\Doubao\User Data"
if (Test-Path $ud) {
  Get-ChildItem $ud -Depth 1 -ErrorAction SilentlyContinue | Select-Object FullName,Length,LastWriteTime | Format-Table -AutoSize | Out-File -Width 400 out/userdata_tree.txt
  foreach ($f in @('Local State', 'Preferences', 'First Run','Last Version','local_state.json')) {
    $src = Join-Path $ud $f
    if (Test-Path $src) { Copy-Item $src (Join-Path out ('ud_' + ($f -replace ' ', '_'))) -ErrorAction SilentlyContinue }
  }
  $logdir = Join-Path $ud 'sdk_storage\log'
  if (Test-Path $logdir) {
    Get-ChildItem $logdir -File -ErrorAction SilentlyContinue | ForEach-Object {
      try {
        $dst = Join-Path out ('rawlog_' + $_.Name)
        $in = [System.IO.File]::Open($_.FullName, 'Open', 'Read', ([System.IO.FileShare]::ReadWrite -bor [System.IO.FileShare]::Delete))
        $outfs = [System.IO.File]::Create($dst)
        $in.CopyTo($outfs); $outfs.Close(); $in.Close()
      } catch { "logcopy err $_ $($_.Name)" | Out-File -Append out/logcopy_err.txt }
    }
  }
  foreach ($f in @('Default\Preferences', 'Default\Secure Preferences')) {
    $src = Join-Path $ud $f
    if (Test-Path $src) { Copy-Item $src (Join-Path out ('ud_' + ($f -replace '[\\ ]', '_'))) -ErrorAction SilentlyContinue }
  }
  $defdir = Join-Path $ud 'Default'
  if (Test-Path $defdir) { Get-ChildItem $defdir -Depth 1 -ErrorAction SilentlyContinue | Select-Object FullName,Length | Format-Table -AutoSize | Out-File -Width 400 out/userdata_default_tree.txt }
  $cfgdir = Join-Path $ud 'sdk_storage'
  if (Test-Path $cfgdir) {
    Get-ChildItem $cfgdir -Recurse -Depth 2 -File -ErrorAction SilentlyContinue | Where-Object { $_.Length -lt 2000000 } | Select-Object -First 60 | ForEach-Object {
      $rel = $_.FullName.Substring($cfgdir.Length).TrimStart('\') -replace '[\\/:]', '_'
      Copy-Item $_.FullName (Join-Path out ('sdkstorage_' + $rel)) -ErrorAction SilentlyContinue
    }
  }
}
$roam = "$env:APPDATA\Doubao"
if (Test-Path $roam) { Get-ChildItem $roam -File -ErrorAction SilentlyContinue | ForEach-Object { Copy-Item $_.FullName (Join-Path out ('roaming_' + $_.Name)) -ErrorAction SilentlyContinue } }
$appRoot = if ($env:APP_EXE) { Split-Path $env:APP_EXE } else { '' }
if ($appRoot -and (Test-Path (Join-Path $appRoot 'Doubao.ini'))) { Copy-Item (Join-Path $appRoot 'Doubao.ini') out/Doubao.ini -ErrorAction SilentlyContinue }
Get-Process | Where-Object { $_.Path -like '*Doubao*' -or $_.ProcessName -match '^(Doubao|ttdaemon|push_detect|ghelper)' } | ForEach-Object { try { Stop-Process -Id $_.Id -Force -ErrorAction SilentlyContinue } catch {} }
Start-Sleep -Seconds 2
