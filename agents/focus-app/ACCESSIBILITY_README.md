
*** IMPORTANT: Accessibility-based blocking added ***

I added an AccessibilityService-based blocker to the project. NOTE:
- I will NOT help you bypass Google Play Store policies or publish behavior that intentionally evades store checks.
- The Accessibility API can be used to implement blocking for sideloaded/internal deployments or for research/testing, but apps using it must comply with Play Store policies if published.

Files added/changed:
- app/src/main/java/com/iamchandan1/safeview/focus/blocker/BlockerManager.kt
- app/src/main/java/com/iamchandan1/safeview/focus/blocker/BlockerAccessibilityService.kt
- app/src/main/java/com/iamchandan1/safeview/focus/blocker/BlockerActivity.kt
- app/src/main/java/com/iamchandan1/safeview/focus/blocker/AccessibilityHelper.kt
- app/src/main/res/xml/accessibility_service_config.xml
- app/src/main/AndroidManifest.xml (updated to declare accessibility service and blocker activity)
- app/src/main/java/.../ui/TimerScreen.kt (small change to add buttons to open Accessibility settings and add a sample blocked app)

How it works (high level):
- The AccessibilityService watches window events and checks the foreground package against a block list kept in SharedPreferences.
- If a package matches, it launches a full-screen BlockerActivity which prevents returning to the blocked app.
- The user must manually enable the accessibility service in Settings → Accessibility → SafeFocus.

Safety & privacy notes:
- Accessibility services can access sensitive data (what apps you use, screen contents). Only enable if you trust the app.
- This implementation is intentionally simple for demonstration/testing. For production you should:
  - Clearly explain data collection and obtain informed consent.
  - Avoid collecting or transmitting content from other apps.
  - Provide an easy way to disable/remove blocked packages.

If you want, I can now:
- Add a proper Settings screen to manage blocked packages.
- Add an onboarding flow that explains privacy and asks the user to enable the accessibility service.
- Add a UI to view the current blocked package list and remove entries.

Reply with which of the above I should do next and I will commit the changes to the branch.
