# Goniometer – Android app and Google Play

The Android app is the same web app (repo root `index.html`) running inside a native shell that adds:

- **Vibration that works on silent** (uses the alarm vibration channel; browsers turn vibration off in silent mode)
- Spoken cues through Android text-to-speech
- Screen kept awake while measuring
- CSV saved through the Android file picker, Print / PDF through the Android print dialog
- Back button moves back through the app's screens
- Works fully offline (font bundled, no internet permission)

Package name: `io.github.stepa780.goniometer` (permanent once uploaded to Play).

## Build

Needs the Android SDK (platform 36, build-tools 36) and Java 17+.

```sh
cd android
./sync-web.sh                 # copy ../index.html into the app
./gradlew bundleRelease       # -> app/build/outputs/bundle/release/app-release.aab
./gradlew assembleRelease     # -> app/build/outputs/apk/release/app-release.apk (to install directly)
```

Signing reads `android/keystore.properties` (not committed):

```
storeFile=/path/to/goniometer-upload.jks
storePassword=...
keyAlias=upload
keyPassword=...
```

For every new upload, raise `versionCode` (and usually `versionName`) in `app/build.gradle`.

## Publish on Google Play

1. **Developer account**: play.google.com/console, one-off US$25 fee and ID verification.
   New *personal* accounts must run a **closed test with at least 12 testers for 14 days** before production.
   An *organisation* account (needs a D-U-N-S number) skips that.
2. **Create app**: name "Goniometer" (or your brand), App, Free.
3. **Testing → Closed testing** (or Internal testing first): create a release, upload `app-release.aab`,
   accept **Play App Signing** (Google keeps the final signing key; ours is only the *upload* key).
4. **Store listing** (files in `android/store/`):
   - App icon: `icon-512.png`
   - Feature graphic: `feature-graphic-1024x500.png`
   - Phone screenshots: `phone-1-home.png` … `phone-4-summary.png`
   - Short description (80 chars):
     `Phone goniometer: zero, move, record joint range of motion against norms.`
   - Full description: see below.
5. **App content** (Policy section):
   - Privacy policy URL: `https://stepa780.github.io/goniometer/privacy.html`
   - Data safety: **No data collected, no data shared** (everything stays on the device).
   - Ads: No. Target audience: 18+. Content rating questionnaire: category *Utility/Productivity*, all answers No.
   - Health apps declaration: it is a measurement tool for clinicians, not a medical device; it does not diagnose or treat.
6. Send the release for review.

### Full description (suggested)

Goniometer turns your phone into an inclinometer for measuring joint and spinal range of motion.

• Zero, move to end range, record: place the phone on the landmark, tap Zero, take the joint to end range and tap Record.
• 27 tests across lumbar, thoracic, cervical, shoulder, elbow and wrist, hip, knee and ankle, each with a picture of where the phone goes.
• Left and right quick switch with the other side shown on the bar and the left/right gap.
• Red, amber and green against literature norms, with a buzz when green is reached (works on silent), plus chime and spoken cues.
• Plan a test list in advance, or pick a body area and go movement by movement, with "All" and Skip.
• Summary table, CSV export and print/PDF; sessions saved as you go.
• Works offline. No account, no ads, no data leaves your phone.

Phone sensors are typically accurate to about ±1–3°; placement and skin movement matter more. A screening tool, not a replacement for clinical judgement.
