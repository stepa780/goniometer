# Goniometer (web app)

A phone inclinometer for range of motion. One file (`index.html`) plus icons and a manifest, so it
installs to the home screen ("Add to Home Screen") and works offline once it's loaded.

## Use

1. Enter a patient name or ID (optional).
2. **Plan a test list** (tick tests, or tap a quick set such as *Lumbar screen*), or **tap a body area** to select as you go
   (pick one test, measure it, then pick the next).
3. The measuring screen has **Joint** and **Movement** menus at the top (switch test at any time),
   **LEFT** / **RIGHT** quick buttons (blue / violet, showing what's saved), and a drawing of where the
   phone goes with the movement arrow. Tap the drawing for position, placement and movement in full.
   Spoken cues say the side and test.
4. Phone on the landmark at the start position → **Zero** (hold still about 1 s) → take to end range →
   **Record**. Zero becomes **Re-zero** while measuring. Knee to wall needs no Zero.
5. A vertical gauge fills red → amber → green towards the norm (black line). When the other side is
   already saved, a dashed line marks it and the left/right gap shows live. On reaching green the
   phone buzzes (Android), chimes and flashes the screen edge.
6. Every measure is saved on the phone the moment it's recorded. The summary shows left, right,
   % of norm, RAG and the left/right gap (flagged at 15% or more), with Copy, CSV and Print/PDF.

## How angles are measured

| Mode | Used for | What it measures |
|---|---|---|
| Tilt | Most tests (flexion, extension, side flexion, hip and shoulder rotation in lying or sitting) | Change in the phone's angle to gravity since Zero. Ignores turning about the vertical, so body sway around the room doesn't count |
| Rotation | Seated thoracic rotation, cervical rotation, supine hip abduction | Turn about the vertical since Zero (gyroscope). The phone can sit on the spine in either direction |
| Shin angle | Knee to wall | Angle of the phone's long edge from vertical. No Zero needed |

**Record** saves the median of the angle over the half second before the tap, so the tap's jolt
isn't recorded. Settings can switch this to the peak since Zero, add 2–3 trials per side (best or
mean), and turn on hands-free auto-record (holds still for 1.5 s at end range).

## Settings

Green and amber thresholds (default green ≥ 100% of norm, amber ≥ 75%), side order, trials, sounds,
buzz, spoken cues, and every reference norm (with its source).

## Hosting

Motion sensors only work over **https**. Any static host works: GitHub Pages, Netlify Drop (drag the
`goniometer` folder onto app.netlify.com/drop), Cloudflare Pages. On iPhone, Safari asks for motion
access the first time you start a test.

## Limits

- iPhone web pages can't use the vibration motor, so the "green" cue is a chime and a screen flash
  there. A native build (like PuttPace's) would get real haptics.
- Rotation tests need a gyroscope; nearly all current phones have one.
- Phone sensors are typically within 1–3° of a goniometer; placement and skin movement matter more.
  Use the same landmarks each time.
- Norms are approximate adult references (AMA Guides 5th ed., AAOS, and test-specific papers) and
  vary by method, age and sport. Edit them in Settings to match your clinic.
