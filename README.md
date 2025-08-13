# Branch teller assist (audit trail)

![platform](https://img.shields.io/badge/platform-Android-3DDC84) ![language](https://img.shields.io/badge/Kotlin-1.9-7F52FF) ![minSdk](https://img.shields.io/badge/minSdk-24-blue) ![license](https://img.shields.io/badge/license-MIT-green)

## Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Policy reference](#policy-reference)
- [Build and run](#build-and-run)
- [See also](#see-also)

## Overview

Logs every decision for the customers to an append-only file, with no images, and can purge by age.

`AuditLog` appends one JSON line per decision (time, person id, similarity, liveness, outcome) to the app's private storage, rotates the file by size, and offers `purgeOlderThan(days)`. Images are never written; the log stores numbers and ids only.

## Architecture

```
  identify --> AuditLog.record --> filesDir/audit/decisions.jsonl (ids + numbers, no images)
                                                |
                                   rotate by size / purgeOlderThan(days)
```

Files:

- `App.kt`
- `AuditLog.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `Policy.kt`
- `Ui.kt`

## Policy reference

| Setting | Value | What it does |
|---|---|---|
| `Policy.MATCH` | 0.85 | similarity needed to count as the same customer |
| `Policy.LIVENESS` | 0.60 | liveness score needed before a match is even tried |
| `Policy.COOLDOWN_SEC` | 12 | seconds before the same customer can trigger again |
| `Policy.MAX_FAILS` | 2 | failed tries before it hands over to a person |

## Build and run

1. `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
2. Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
3. Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
4. Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
5. Identify a few photos, then watch the history fill. *Purge* removes old entries.

## See also

- Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android
- Need the document step as well? See [idv-agent](https://github.com/faceonlive/idv-agent), an identity-verification agent from FaceOnLive that runs document, liveness and face match as one flow.
