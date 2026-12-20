param([Parameter(Mandatory=$true)][string]$WatchSerial,[Parameter(Mandatory=$true)][string]$PhoneSerial)
$ErrorActionPreference='Stop'
if($WatchSerial -eq $PhoneSerial){throw 'Serials must differ'}
function Invoke-DeviceAdb([string]$Serial,[string[]]$Arguments){
 & adb -s $Serial @Arguments
 if($LASTEXITCODE -ne 0){throw "ADB failed on $Serial"}
}
foreach($s in @($WatchSerial,$PhoneSerial)){Invoke-DeviceAdb $s @('get-state')}
$features=(& adb -s $WatchSerial shell pm list features | Out-String)
if($LASTEXITCODE -ne 0 -or $features -notmatch 'android.hardware.type.watch'){throw 'Watch serial is not a watch'}
$features=(& adb -s $PhoneSerial shell pm list features | Out-String)
if($LASTEXITCODE -ne 0 -or $features -match 'android.hardware.type.watch'){throw 'Phone serial is not a phone'}
$apks=@('TRA-SON-Face.apk','TRA-SON-Watch-Provider.apk','TRA-SON-Phone.apk')
$manifest=Get-Content (Join-Path $PSScriptRoot 'SHA256SUMS.txt')
foreach($name in $apks){
 $path=Join-Path $PSScriptRoot $name
 $hash=(Get-FileHash $path -Algorithm SHA256).Hash
 if(-not ($manifest | Where-Object {$_ -match ('^'+$hash+'\s+\*?'+[regex]::Escape($name)+'$')})){throw "Checksum mismatch: $name"}
}
Invoke-DeviceAdb $WatchSerial @('install','-r',(Join-Path $PSScriptRoot $apks[0]))
Invoke-DeviceAdb $WatchSerial @('install','-r',(Join-Path $PSScriptRoot $apks[1]))
Invoke-DeviceAdb $PhoneSerial @('install','-r',(Join-Path $PSScriptRoot $apks[2]))
Write-Host 'APK installation commands completed. Open phone app and select watch face manually.'
