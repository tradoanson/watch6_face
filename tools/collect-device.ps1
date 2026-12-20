param([Parameter(Mandatory=$true)][string]$WatchSerial,[Parameter(Mandatory=$true)][string]$PhoneSerial)
$ErrorActionPreference='Stop'
if($WatchSerial -eq $PhoneSerial){throw 'Serials must differ'}
$out=Join-Path $PSScriptRoot ('evidence-'+(Get-Date -Format yyyyMMdd-HHmmss))
New-Item -ItemType Directory -Path $out | Out-Null
foreach($d in @(@{Name='watch';Serial=$WatchSerial},@{Name='phone';Serial=$PhoneSerial})){
 foreach($p in @('ro.product.model','ro.build.version.release','ro.build.version.sdk')){
  $value=& adb -s $d.Serial shell getprop $p
  if($LASTEXITCODE -ne 0){throw 'ADB failed'}
  "$p=$value" | Out-File (Join-Path $out ($d.Name+'-info.txt')) -Append
 }
 $packages=@('vn.trason.provider')
 if($d.Name -eq 'watch'){$packages+= 'vn.trason.hybrid'}
 foreach($pkg in $packages){
  & adb -s $d.Serial shell dumpsys package $pkg | Select-String 'versionName=|versionCode=' | Out-File (Join-Path $out ($d.Name+'-info.txt')) -Append
  if($LASTEXITCODE -ne 0){throw 'ADB failed'}
 }
}
Write-Host "Evidence saved locally: $out. Review before sharing. This is not a functional test."
