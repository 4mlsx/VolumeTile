# Volume Tile

A Quick Settings tile for phones whose hardware volume buttons are broken.
Tap the **Volume** tile and a panel with sliders opens (Media, Ring, Notifications, Alarm, Call),
plus a button that shows the system volume panel.

Made for the Oppo A96 (Android 13, ColorOS 13). Works on Android 10 and newer.

## Build the APK with GitHub Actions

1. Push this project to a GitHub repository. The `.github` folder must be at the repo root.
2. Open the **Actions** tab, choose **Build APK**, and press **Run workflow**. It also runs on every push.
3. When the run is green, open it and download the **VolumeTile-debug-apk** artifact.
   Unzip it to get `app-debug.apk`.

## Install and add the tile

1. Install `app-debug.apk` (allow "install unknown apps" for your browser or file manager).
2. Open the **Volume Tile** app once.
3. Open Quick Settings, tap the edit (pencil) icon, and drag the **Volume** tile into your active tiles.

## Notes

- Moving Ring or Notification volume out of silent mode needs "Do Not Disturb access".
  The app has a button that opens that setting.
- The APK is debug-signed, which is fine for personal use.
- Local build: install JDK 17 and Gradle 8.7, then run `gradle assembleDebug`.
