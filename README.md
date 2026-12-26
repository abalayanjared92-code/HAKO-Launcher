# HAKO Launcher — Android UI prototype

A minimal native Android starter project for the HAKO launcher concept.

## Included
- Black-and-white launcher screen
- Minecraft version selector UI
- Smooth PvP / balanced / visual profile selector
- Render-distance selector
- Android app identity: `com.hako.launcher`
- GitHub Actions workflow to build a debug APK in the cloud

## Build an APK from a phone
1. Upload this project to a new GitHub repository (extract the ZIP first).
2. Open the repository's **Actions** tab.
3. Select **Build HAKO APK** and tap **Run workflow** (or push to `main`).
4. When the run finishes, open it and download the `HAKO-debug-apk` artifact.
5. Extract the artifact ZIP and install `app-debug.apk`.

## Important limitation
This is an **installable launcher-interface prototype**, not yet a working Minecraft launcher. It does not include Minecraft, a Java runtime, Microsoft authentication, Fabric installation, graphics backends, or game launching. Those pieces need separate integration and testing with a maintained Android Java-launcher codebase.

## Local build
Open in Android Studio with Android SDK 35 and JDK 17, then run `gradle assembleDebug` (Gradle 8.9).
