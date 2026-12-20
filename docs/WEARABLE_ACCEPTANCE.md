# Galaxy Wearable acceptance gate
Reference: https://developer.android.com/training/wearables/wff/setup
Standard metadata declares preview and Editable=true. This enables standard picker/editor metadata, not a guarantee of Samsung phone UI behavior.
On S24 and Watch6, install the exact signed candidate using existing wireless ADB tools; no new manager. Record APK SHA256, OS and Galaxy Wearable versions. Verify picker on watch, downloaded faces on phone, correct preview/name, apply from phone, open customization, change complication and verify persistence after reboot. Record screenshots and failures. If phone picker does not expose sideloaded face, investigate supported distribution before expanding scope. Do not claim Samsung integration PASS without device evidence.

Native customization: verify white default and silver/light-blue hand colors in the watch editor and Galaxy Wearable if exposed. Verify all eight slots remain selectable, AOD unchanged, and selection persists after reboot. Color choices are optional; white remains the approved default. Hand shape customization deferred until color gate passes.

Verify both classic and pointed hand styles with all three colors; check pivots, AOD, slot selection and persistence. Classic remains default.
