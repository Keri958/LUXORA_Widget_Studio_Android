# LUXORA Widget Studio — Android MVP

A native Android starter app using Kotlin, Jetpack Compose and Jetpack Glance. It includes a premium dark interface, three selectable widget styles, accent selection, a preview, and Android's native pinned-widget request.

## Requirements
- Android Studio (a current stable release)
- JDK 17
- Android SDK 35
- Android device or emulator running Android 8.0 (API 26) or later

## Open and run
1. Extract this project ZIP.
2. In Android Studio choose **Open** and select the `luxora-widget-studio` folder.
3. Allow Gradle sync and install any requested Android SDK components.
4. Connect an Android phone with USB debugging enabled, or use an emulator.
5. Press **Run**.

## Add a widget
Choose a widget style and accent in the app, then tap **ADD TO HOME SCREEN**. On launchers that support Android's pinned-widget flow, confirm the placement. If the launcher does not support pin requests, long-press the home screen, open **Widgets**, find **LUXORA Widget Studio**, and drag it onto the screen.

## MVP limitations / next development steps
- The selected style and accent are currently saved as one app-wide preference. A production version should save settings per widget instance and provide a widget configuration activity.
- Android launcher pinning support varies by launcher and device.
- The clock is rendered when Android updates the widget; Android's periodic widget update interval is limited to 30 minutes. For a dependable live clock, implement a carefully battery-conscious update strategy and follow current Android background-execution rules.
- This MVP does not yet include account login, online payments, a cloud catalogue, downloadable creator packs, AI generation, or Play Store billing.
- Before publishing, add a proper launcher icon, screenshots, privacy policy, accessibility review, automated tests, and signed release build.

## Project identity
Application ID: `com.luxora.widgetstudio`
Version: `1.0` (prototype)

## Build an APK without installing Android Studio on your phone
This project includes a GitHub Actions workflow at `.github/workflows/android-build.yml`.
1. Create a GitHub repository and upload the extracted project files (including the hidden `.github` folder).
2. Open the repository's **Actions** tab and select **Build Android APK**.
3. Choose **Run workflow**. Wait for the workflow to finish successfully.
4. Open the completed run and download the `luxora-widget-studio-debug-apk` artifact.
5. Extract the artifact and install `app-debug.apk` on your Android phone. You may need to allow installation from your browser or file manager.

The debug APK is for testing, not a Play Store release. A signed release build and store compliance work are still required before public distribution.
