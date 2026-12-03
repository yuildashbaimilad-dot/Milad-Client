# Milad Client — Android prototype 0.1.0

A Kotlin + Jetpack Compose starter project for a Minecraft Bedrock companion app.

## Open the project
1. Install Android Studio.
2. Open the `MiladClient` folder.
3. Let Gradle sync. Use JDK 17.
4. Select an Android device (Android 8.0 / API 26 or newer).
5. Press Run, or use Build > Build APK(s).

## Current working parts
- Dark Blue, Flarial-inspired dashboard and navigation.
- Feature catalogue showing planned integrations honestly.
- HUD preview with adjustable 9-slot preview visibility, size, and opacity.
- Android system document picker to select a resource/pack file.
- Android create-document picker to choose an export destination.

## Not implemented yet
The app does not inject code into Minecraft. TNT timer, reach, true hitboxes, view model/swing, in-game CPS/FPS, pack activation, and game HUD overlays need supported Bedrock APIs, resource/behavior packs, or another legitimate integration route. The current import/export screens are UI groundwork; selecting a file does not yet install it into Minecraft or export pack contents.

## Build notes
- Namespace/application ID: `com.milad.client`
- Min Android: 8.0 (API 26)
- Compile SDK: 35
- Kotlin / Compose
