<p align="center">
  <img src="android/store/icon-512.png" width="96" alt="Goniometer logo: a G drawn as a dial">
</p>

<h1 align="center">Goniometer</h1>

<p align="center">
  Measure joint and spinal range of motion with your phone.<br>
  <b>Zero</b> at the start position, move to end range, <b>Record</b>. Red, amber and green against literature norms.
</p>

<p align="center">
  <a href="https://stepa780.github.io/goniometer/"><b>Open the web app</b></a> ·
  <a href="android/PLAY-STORE.md">Android app</a> ·
  <a href="https://stepa780.github.io/goniometer/privacy.html">Privacy</a>
</p>

<p align="center">
  <img src="docs/launch.gif" width="200" alt="Launch animation: the needle winds round the G, red to amber to green, then snaps back">
  <img src="android/store/phone-1-home.png" width="200" alt="Home screen with squad picker and body areas">
  <img src="android/store/phone-2-measure.png" width="200" alt="Measuring screen with live angle, bar to the norm and left/right comparison">
  <img src="android/store/phone-4-summary.png" width="200" alt="Summary table with left, right, norm and L/R gap">
</p>

## What it does

- **29 tests** across lumbar, thoracic, cervical, shoulder, elbow and wrist, hip, knee and ankle, each
  with a picture of where the phone goes and which way to move.
- **Two ways to work:** plan a test list (or tap a quick set such as *Lumbar screen*), or tap a body
  area and go movement by movement, with **All** to run every movement in that area and **Skip**.
- **Left / right switch** with the other side shown on the bar and the **L/R gap** live
  (flagged at 15% or more).
- **Red → amber → green** towards the norm, with a buzz, chime and screen flash when green is reached,
  and spoken cues for the test and side.
- **Squad list:** pick a player from the squad (Surrey CCC preloaded); add, edit or delete players in Settings.
- **Saves as you go.** Summary table with Copy, CSV and Print / PDF. Past sessions kept on the phone.
- **Private:** no account, no ads, no tracking; nothing leaves the phone.

## Get it

| | |
|---|---|
| **Web** (any phone) | [stepa780.github.io/goniometer](https://stepa780.github.io/goniometer/). Add to Home Screen to use it like an app; works offline once loaded. |
| **Android app** | Same app, plus a buzz that works with the phone on silent, screen kept awake, save CSV through Android's file picker. Build and Play Store steps: [android/PLAY-STORE.md](android/PLAY-STORE.md). |

On iPhone, Safari can't buzz on green (Apple doesn't let web pages vibrate); you get the chime,
voice and flash instead. On Android in the browser, the buzz works unless the phone is on **Silent**:
use Vibrate mode, or the Android app.

## Measuring

1. Choose a player or type a name (optional).
2. Pick a body area, or plan a list.
3. Put the phone on the landmark at the start position and tap **Zero** (hold still about a second).
4. Take the joint to end range and tap **Record**. Zero becomes **Re-zero** while measuring.
5. When you're done, tap **End testing** twice to see the summary.

### How angles are measured

| Mode | Used for | What it measures |
|---|---|---|
| Tilt | Most tests (flexion, extension, side flexion, side-lying hip abduction, rotations in lying or sitting) | Change in the phone's angle to gravity since Zero. Turning about the vertical is ignored |
| Rotation | Seated thoracic rotation, cervical rotation, supine hip abduction | Turn about the vertical since Zero. Keep the phone flat and away from metal |
| Shin angle | Knee to wall | Angle of the phone's long edge from vertical. No Zero needed |

**Record** saves the median angle over the half second before the tap, so the tap's jolt isn't
recorded. Settings can switch this to the peak since Zero, add 2–3 trials per side (best or mean),
or turn on hands-free auto-record (hold still for 1.5 s at end range).

### Settings

Green and amber thresholds (default green ≥ 100% of norm, amber ≥ 75%), side order, trials, buzz
(with a test button), sounds, spoken cues, the squad list, and every reference norm with its source.

## Accuracy and norms

- Phone sensors are typically within 1–3° of a goniometer; placement and skin movement matter more.
  Use the same landmarks each time.
- Norms are approximate adult references (AMA Guides 5th ed., AAOS, and test-specific papers) and
  vary by method, age and sport. Edit them in Settings to match your clinic.
- A screening tool, not a replacement for clinical judgement.

## Project layout

| Path | What |
|---|---|
| `index.html` | The whole app: one file, no build step |
| `manifest.webmanifest`, `icon*` | Home-screen install and icons |
| `android/` | Android app (WebView shell with native vibration, speech, file save, print) |
| `android/store/` | Play Store icon, feature graphic and screenshots |
| `privacy.html` | Privacy policy |
| `buzz.html` | Vibration test page for troubleshooting |

Motion sensors only work over **https**, so host it on GitHub Pages or any static https host.
