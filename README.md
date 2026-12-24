# Franco AI — Rectified Android Starter

Native Android starter using Kotlin, Jetpack Compose, Android Gradle Plugin 8.7.3,
Kotlin 2.0.21 and Gradle 8.9.

## Upload to GitHub from Android
1. Download and extract this ZIP on your phone.
2. Create a GitHub repository named `franco-ai-android`.
3. Upload the **contents** of the extracted folder to the repository root.
   Keep the `.github/workflows/franco-ai-build.yml` file and its folders.
4. Commit to the `main` branch.
5. Open the Actions tab. Run `Franco AI - Android APK Build` if it has not
   already started.
6. Download the `Franco-AI-Android-APK` artifact from the completed run.
   Extract the artifact ZIP and install `app-debug.apk` on your Android phone.

## Current implementation
- Native Android application shell
- Recorded gameplay video import using Android document picker
- Video preview with playback controls
- Placeholder areas for enemy tracking, movement analysis, hook prediction,
  and training statistics

## Not implemented yet
Automatic MLBB hero detection, multi-object tracking, movement prediction,
and hook interception are future development phases. This app analyses
recorded footage only; it does not automate live gameplay or modify MLBB.
