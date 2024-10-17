# carehome-match-notes

![platform](https://img.shields.io/badge/platform-Android-3DDC84) ![language](https://img.shields.io/badge/Kotlin-1.9-7F52FF) ![minSdk](https://img.shields.io/badge/minSdk-24-blue) ![license](https://img.shields.io/badge/license-MIT-green)

Helps you pick a match threshold for the visitors from your own photos instead of guessing. Records which approved visitors came and went without anyone writing in a book.

> Work in progress. Things move around between releases.

## Features

- Pairwise comparison across a batch
- FAR and FRR for every threshold
- Equal-error and strict-FAR suggestions
- Maths is unit tested without a phone

## Quick start

`app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android. Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`. Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync. Deploy to a phone, not an emulator. Select a folder's worth of photos named `person_1.jpg`, `person_2.jpg`... and read the table.

## Configuration

| Setting | Value | What it does |
|---|---|---|
| `Policy.MATCH` | 0.80 | similarity needed to count as the same visitor |
| `Policy.LIVENESS` | 0.50 | liveness score needed before a match is even tried |
| `Policy.COOLDOWN_SEC` | 20 | seconds before the same visitor can trigger again |
| `Policy.MAX_FAILS` | 3 | failed tries before it hands over to a person |

Tune these on photos from your own devices before trusting them.

## Project layout

- `(unit test) TunerMathTest.kt`
- `App.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `Policy.kt`
- `Tuner.kt`
- `TunerMath.kt`
- `Ui.kt`

## Roadmap

- [x] Pairwise comparison across a batch
- [ ] CSV export of the sweep
- [ ] Plot FAR/FRR curves
- [ ] Separate runs per lighting condition
- [ ] Pick the threshold for a target FAR automatically

## Related

Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android

When you outgrow a single on-device check, [idv-agent](https://github.com/faceonlive/idv-agent) is the FaceOnLive reference for the complete identity-verification flow.

## License

MIT. See `LICENSE`.
