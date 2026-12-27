# OpenLiquid Launcher

A rebranded iOS-style Android launcher based on the original **Glass Launcher** by **Luutinh** (`com.luutinhit.launcherios`).

## Acknowledgments

Special thanks to **Luutinh** (Lutinhh), the original developer of Glass Launcher. This project rebrands and builds upon his work — we took assets, code structure, and design from the original Glass Launcher and adapted it into OpenLiquid Launcher. Thank you, Luutinh, for the foundation.

## Project Details

| Field | Value |
|-------|-------|
| Package name | `com.anagh.openliquid` |
| App label | OpenLiquid Launcher |
| Author | Anagh Barnwal |
| Version | 9.8.6 (code 986) |
| Min SDK | 21 |
| Target SDK | 37 |
| Original app | Glass Launcher (`com.luutinhit.launcherios`) |

## Rebranding Summary

- `com.luutinhit.launcherios` → `com.anagh.openliquid`
- `com.luutinhit.launcher6` → `com.anagh.openliquid.internal`
- `com.luutinhit.weather` → `com.anagh.weather`
- `com.luutinhit.wallpaper` → `com.anagh.wallpaper`
- Cross-app intents rebranded to `com.anagh.*`
- App label: `Glass Launcher` → `OpenLiquid Launcher`
- Splash screen + homescreen banner: replaced with `logo_banner.png`
- App icon: `logo_square.png` (`ic_launcher`, mdpi–xxxhdpi)
- Author URLs: `https://github.com/anagh9090`

## How to Build

This APK was built by decompiling the original APK with `apktool`, rebranding smali/resources/manifest, reassembling with `aapt2`, zipaligning, and signing with `apksigner`.

### Prerequisites

- `apktool` (2.7.0+)
- `aapt2` (Android build-tools)
- `zipalign`, `apksigner`
- `smali` / `baksmali`
- Java (JDK)
- Android SDK

### Generate a Release Signing Key

For a **release APK**, generate your own signing key (do not use the debug keystore for production releases):

```bash
keytool -genkeypair -v \
  -keystore openliquid-release.keystore \
  -alias openliquid \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000
```

This will prompt you for:
- Keystore password
- Key password
- Your name / organization details (CN, OU, O, L, S, C)

**Important:** Back up `openliquid-release.keystore` and remember the passwords. You need the same key to sign updates to your app on the Play Store.

### Build Steps (summary)

1. Decompile the original APK:
   ```bash
   apktool d Glass-Launcher_9.8.6_apkcube.apk -o work/apktool_out
   ```
2. Rebrand package names, strings, smali internal references, and resource files (see `work/rebrand.py` for the approach used).
3. Replace branding assets:
   - `logo_square.png` → `res/mipmap-*/ic_launcher.png` (mdpi–xxxhdpi)
   - `logo_banner.png` → `res/drawable-nodpi/nav_background.jpg` (homescreen banner)
   - `logo_banner.png` → `res/mipmap-*/ic_sign.png` (splash screen)
4. Remove `com.android.vending.splits` meta-data from `AndroidManifest.xml` (monolithic APK).
5. Store `.so` files uncompressed in the final APK zip (required for native lib extraction).
6. Compile resources:
   ```bash
   aapt2 compile --dir res -o work/res.zip
   aapt2 link -o work/resources.ap_ --manifest AndroidManifest.xml \
     -I <framework.apk> work/res.zip --no-version-vectors
   ```
7. Assemble APK (add `classes.dex`, `lib/`, `assets/`, `META-INF/` to `resources.ap_`).
8. Zipalign:
   ```bash
   zipalign -p 4 unsigned.apk unsigned_aligned.apk
   ```
9. Sign with your release key:
   ```bash
   apksigner sign --ks openliquid-release.keystore \
     --ks-key-alias openliquid \
     --out OpenLiquid_Launcher_release.apk \
     unsigned_aligned.apk
   ```

### Debug Build

A signed **debug** APK is included at:
`work/OpenLiquid_Launcher_debug.apk`

It is signed with the Android debug keystore (`~/.android/debug.keystore`, alias `androiddebugkey`). Use it only for testing, not for distribution.

## How to Install

```bash
adb install -r OpenLiquid_Launcher_debug.apk
```

Or manually transfer the APK to your device and open it.

## Features

- iOS-style launcher interface
- Splash screen
- Homescreen with app drawer
- Wallpaper support (live wallpaper)
- Weather widget/app
- Control center, assistive touch, lock screen notifications (cross-app intents rebranded)
- Theme studio and customization options

## License

This project is a rebrand of Glass Launcher by Luutinh. The original code and assets remain the property of their respective authors. This repository is for educational / personal rebranding purposes.

## Contact

- GitHub: https://github.com/anagh9090
- Author: Anagh Barnwal
