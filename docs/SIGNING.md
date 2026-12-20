# Stable signing
Owner generates and securely backs up a PKCS12 key locally. Never commit private keys or passwords. Configure repository Actions secrets TRA_SON_KEYSTORE_B64, TRA_SON_KEYSTORE_PASSWORD, TRA_SON_KEY_PASSWORD, TRA_SON_KEY_ALIAS. Base64 is encoding, not encryption. Manually dispatch the workflow on main. Automatic pushes and PRs remain debug-only. Partial configuration fails closed. SIGNING.txt identifies signing mode; verify certificates before installation. Stable signing of debug-built APKs is for private device testing, not a production release. Existing debug-signed installations may need one uninstall before switching keys. Subsequent upgrades require the same key and nondecreasing versionCode. Do not share secrets in chat. No key has been provisioned or tested yet.

## Owner setup on Windows
Install JDK 17. In a private folder outside the repository run:
```powershell
keytool -genkeypair -keystore tra-son-owner.p12 -storetype PKCS12 -alias trason -keyalg RSA -keysize 3072 -validity 10000
```
Choose a strong password when prompted; PKCS12 normally uses the same key and store password. Keep encrypted offline backups. In PowerShell copy the encoded key directly to clipboard:
```powershell
[Convert]::ToBase64String([IO.File]::ReadAllBytes((Resolve-Path .\tra-son-owner.p12).Path)) | Set-Clipboard
```
Paste into TRA_SON_KEYSTORE_B64 in GitHub Settings > Secrets and variables > Actions. Add the other three secrets, then clear clipboard. Do not commit or upload the key elsewhere. Review main workflow and restrict write access before provisioning secrets. Run workflow manually on main. Verify SIGNING.txt says stable and record public certificate fingerprint. Stable signing does not convert debug builds to production release builds.
