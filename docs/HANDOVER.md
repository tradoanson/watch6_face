# TRA SON — v0.9.0 device candidate
CI #23 (50574893232) passed Android, Windows mock tests and disposable-key signing. Official owner key and physical device acceptance remain pending.
## Release gate
1. Download one complete candidate bundle from a successful run; verify SHA256SUMS.txt.
2. For durable upgrades provision owner key following SIGNING.md. Record certificate fingerprint, never private key.
3. Install on Watch6 SM-R940 and S24 using README.md. Record each device acceptance item with actual evidence. Test same-key upgrade with preserved settings.
4. Record AOD power comparison under matched conditions; do not infer battery life from static XML.
5. Resolve all device failures before v1.0.0. Build production release variants, verify non-debuggable manifests and signatures, then repeat acceptance on those exact APKs.
## Known limitations
Weather/calendar/system providers depend on device support. Lunar, phone battery and Maps slots require manual configuration. Background sync may be delayed by OS. No physical tests have been performed. Debug artifacts are not production releases. No claim of Play Store eligibility.
