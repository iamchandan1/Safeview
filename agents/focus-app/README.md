# SafeFocus (agents/focus-app)

This is a scaffolded Android app (Kotlin + Jetpack Compose) implementing a focus timer with background foreground service and basic DND helpers.

How to open and run

- Open the `agents/focus-app` folder in Android Studio.
- Let Android Studio import the Gradle project and sync.
- Build and run the `app` module on a device or emulator (minSdk 21).

Notes

- Background timer: The app includes a simple foreground service (FocusForegroundService) and a notification channel so the timer can be kept running in the background.
- DND: The app contains a helper to open system DND access settings. The user must grant "Notification policy access" to enable automatic DND changes.
- Blocking other apps: Full app blocking requires device-owner/profile-owner permissions or use of Accessibility APIs; I can add an Accessibility-based blocker in a follow-up if you want, with clear privacy notes.

What's included

- Minimal Compose UI (MainActivity, TimerScreen)
- TimerViewModel with basic start/pause/reset logic
- Foreground service and notification helper
- Unit test for timer logic
- MIT license and CI workflow

Next steps I can do for you

- Improve UI and add presets (25/50/custom)
- Add persistent storage for sessions
- Add DND automation (with permission flow)
- Implement Accessibility-based app blocking (optional, has implications)

