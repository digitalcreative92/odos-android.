# ODOS Android project

This is an Android Studio/Gradle wrapper project for ODOS. The web app is packaged as local Android assets in a WebView; its localStorage persists between launches. The Android document bridge prompts the user to choose where to save generated backup/PDF files. The app itself does not require a backend.

## Build APK using GitHub Actions
1. Create a new GitHub repository, e.g. `odos-android`.
2. Upload the **contents** of this folder to the repository root (including `.github/workflows/build-apk.yml`).
3. Open the repository's **Actions** tab. If prompted, enable workflows.
4. Run **Build ODOS APK** using **Run workflow**, or push to `main`.
5. Open the completed workflow run and download the `ODOS-debug-apk` artifact. Extract it; `app-debug.apk` is the installable test APK.
6. Transfer the APK to Android and allow installation from that source when prompted.

## Android Studio
Open this folder as a project, allow Gradle sync, then Build > Build APK(s). The debug APK is at `app/build/outputs/apk/debug/app-debug.apk`.

## Important current limitations
- The bundled index still references jsPDF and AutoTable from a CDN. Therefore PDF generation currently needs internet until those two libraries are bundled locally. Other app data is local.
- This is a debug APK, not a Play Store signed release.
- Local-only activation codes cannot enforce one-use globally or prevent copying to another device; there is no server.
- Android app storage can be cleared by the user or OS; export backups regularly.
- Review and test the source index's features and activation code list before distributing. Do not publish private activation codes in this repository.
