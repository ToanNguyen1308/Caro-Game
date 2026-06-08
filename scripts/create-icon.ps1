Add-Type -AssemblyName System.Drawing
$bmp = New-Object System.Drawing.Bitmap 64, 64
$g = [System.Drawing.Graphics]::FromImage($bmp)
$g.Clear([System.Drawing.Color]::FromArgb(31, 31, 51))
$brush = New-Object System.Drawing.SolidBrush ([System.Drawing.Color]::FromArgb(0, 200, 100))
$g.FillEllipse($brush, 8, 8, 48, 48)
$font = New-Object System.Drawing.Font("Arial", 24, [System.Drawing.FontStyle]::Bold)
$g.DrawString("C", $font, [System.Drawing.Brushes]::White, 18, 14)
$g.Dispose()
$iconDir = Join-Path $PSScriptRoot "..\file\img"
New-Item -ItemType Directory -Force -Path $iconDir | Out-Null
$iconPath = Join-Path $iconDir "icon.png"
$bmp.Save($iconPath, [System.Drawing.Imaging.ImageFormat]::Png)
$bmp.Dispose()
Write-Output "Icon created at $iconPath"
