# Galaxy Wearable acceptance gate
Reference: https://developer.android.com/training/wearables/wff/setup
Standard metadata declares preview and Editable=true. This enables standard picker/editor metadata, not a guarantee of Samsung phone UI behavior.
On S24 and Watch6, install the exact signed candidate using existing wireless ADB tools; no new manager. Record APK SHA256, OS and Galaxy Wearable versions. Verify picker on watch, downloaded faces on phone, correct preview/name, apply from phone, open customization, change complication and verify persistence after reboot. Record screenshots and failures. If phone picker does not expose sideloaded face, investigate supported distribution before expanding scope. Do not claim Samsung integration PASS without device evidence.
