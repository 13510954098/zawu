$ErrorActionPreference = 'Continue'
try {
  Add-Type -AssemblyName System.Windows.Forms,System.Drawing
  $b = [System.Windows.Forms.Screen]::PrimaryScreen.Bounds
  $bmp = New-Object System.Drawing.Bitmap $b.Width, $b.Height
  $g = [System.Drawing.Graphics]::FromImage($bmp)
  $g.CopyFromScreen($b.Location, [System.Drawing.Point]::Empty, $b.Size)
  $bmp.Save("$((Get-Location).Path)\out\desktop_dbg.png")
} catch { "screenshot err $_" | Out-File out/screenshot_err2.txt }
Get-ChildItem "$env:APPDATA","$env:LOCALAPPDATA" -Directory -ErrorAction SilentlyContinue | Where-Object { $_.Name -match 'doubao|saman|lark|bytedance|cici|dola' } | ForEach-Object {
  $logdirs = Get-ChildItem $_.FullName -Recurse -Directory -ErrorAction SilentlyContinue | Where-Object { $_.Name -match 'log' } | Select-Object -First 6
  foreach ($ld in $logdirs) {
    "=== $($ld.FullName) ===" | Out-File -Append out/logs.txt
    Get-ChildItem $ld.FullName -File -ErrorAction SilentlyContinue | Sort-Object LastWriteTime -Descending | Select-Object -First 8 | ForEach-Object {
      "--- $($_.FullName) ($($_.Length)) ---" | Out-File -Append out/logs.txt
      try { Get-Content $_.FullName -TotalCount 60 -ErrorAction SilentlyContinue | Out-File -Append out/logs.txt } catch {}
    }
  }
}
Get-Process | Where-Object { $_.Path -like '*Doubao*' -or $_.ProcessName -match '^(Doubao|ttdaemon|push_detect|ghelper)' } | ForEach-Object { try { Stop-Process -Id $_.Id -Force -ErrorAction SilentlyContinue } catch {} }
Start-Sleep -Seconds 2
