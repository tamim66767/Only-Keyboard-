# Gulshan Keys — offline prototype
Android IME, Java, Android 8+ (API 26), compile SDK 35, Gradle 8.9, JDK 17.

## Build
Install Android Studio and SDK 35, open this folder, use Gradle 8.9 and JDK 17, sync and run `gradle assembleDebug` (or use Android Studio Build APK). Output: `app/build/outputs/apk/debug/app-debug.apk`. A GitHub Actions workflow is included: upload this project to your own repository, run Build Android APK, download the artifact. Build requires internet for dependencies. Debug APK is signed for testing, not a production release.

## Install
Install the APK on your Android phone (allow installation from the source only if you trust the APK), open Gulshan Keys, enable the input method in settings, then select it. Android displays a standard keyboard privacy warning. Test in a non-sensitive text field. Switch back to your usual keyboard via the globe button.

## Scope
Offline dictionary corrections on space and manual phrase-based rewriting. Tap the mode button to cycle modes. Not a general AI model, no cloud API, no full grammar engine. Flirty mode has one special phrase; Pro and English currently share basic capitalization and punctuation. Rewrite affects the sentence before the cursor; the host app may restrict access. No network permission, analytics or persistent text storage. Password, email and no-personalized-learning fields disable correction and rewrite. This prototype has not been compiled or device-tested in the provided environment. Review and test before daily use. For real AI, add a secure backend and explicit consent; never embed API keys in an APK.
