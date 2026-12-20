$ErrorActionPreference='Stop'
foreach($name in @('install-device.ps1','collect-device.ps1')){
 $tokens=$null;$errors=$null
 [void][System.Management.Automation.Language.Parser]::ParseFile((Join-Path $PSScriptRoot $name),[ref]$tokens,[ref]$errors)
 if($errors.Count){throw ($errors | Out-String)}
}
$dir=Join-Path ([IO.Path]::GetTempPath()) ([guid]::NewGuid().ToString())
New-Item -ItemType Directory $dir | Out-Null
try{
 Copy-Item (Join-Path $PSScriptRoot 'install-device.ps1') $dir
 $names=@('TRA-SON-Face.apk','TRA-SON-Watch-Provider.apk','TRA-SON-Phone.apk')
 foreach($n in $names){Set-Content (Join-Path $dir $n) 'mock apk'}
 $names | ForEach-Object {((Get-FileHash (Join-Path $dir $_)).Hash.ToLower()+'  '+$_)} | Set-Content (Join-Path $dir 'SHA256SUMS.txt')
 $global:mockCalls=[System.Collections.Generic.List[string]]::new()
 function global:adb {
  $global:LASTEXITCODE=0
  $global:mockCalls.Add(($args -join ' '))
  if($args -contains 'features'){if($args[1] -eq 'watch'){ 'feature:android.hardware.type.watch' }else{'feature:android.hardware.touchscreen'}}
  elseif($args -contains 'get-state'){'device'}
  elseif($args -contains 'install'){'Success'}
 }
 & (Join-Path $dir 'install-device.ps1') -WatchSerial watch -PhoneSerial phone
 if(@($global:mockCalls | Where-Object {$_ -match ' install '}).Count -ne 3){throw 'Expected three installs'}
 $global:mockCalls.Clear()
 Add-Content (Join-Path $dir $names[0]) 'tamper'
 $rejected=$false
 try{& (Join-Path $dir 'install-device.ps1') -WatchSerial watch -PhoneSerial phone}catch{if($_.Exception.Message -match 'Checksum mismatch'){$rejected=$true}else{throw}}
 if(-not $rejected -or @($global:mockCalls | Where-Object {$_ -match ' install '}).Count){throw 'Tampered APK not safely rejected'}
 $rejected=$false
 try{& (Join-Path $dir 'install-device.ps1') -WatchSerial phone -PhoneSerial watch}catch{if($_.Exception.Message -match 'not a watch'){$rejected=$true}else{throw}}
 if(-not $rejected){throw 'Wrong device not rejected'}
 Write-Host 'PowerShell syntax, mocked install, tamper rejection and device guard PASS'
}finally{Remove-Item Function:\adb -ErrorAction SilentlyContinue;Remove-Item $dir -Recurse -Force}
