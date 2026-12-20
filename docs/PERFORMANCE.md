# Performance acceptance (v0.9.4)
Google's memory evaluator runs on the actual resource-only APK, schema version 2, with 10 MB ambient and 100 MB active limits, based on https://github.com/google/watchface/tree/main/play-validations . The tool is SHA256 pinned and its output is included in the handover and failure logs. This is an estimate, not measured RAM or battery drain.
Keep the black minute-only AOD, all eight slots and all six hand combinations. No new polling or background services.
Device gate: compare battery percentage per hour over matched 24-hour periods against the stock face, with the same AOD, brightness, notifications, activity and connectivity. Record both runs; do not claim improvement from static checks alone.
