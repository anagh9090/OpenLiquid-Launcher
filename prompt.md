Act as an autonomous Android reverse-engineering and build agent (freebuff). I own or have explicit permission to modify this APK. Execute the full workflow locally on Linux (Pop!_OS on a Dell Latitude 7490, i5-7th gen, 16 GB RAM). Check if required dev tools (apktool, jadx, aapt2, zipalign, apksigner, java/jdk, android sdk/build-tools) are installed, and install any missing ones automatically.

Target rebrand:
- App name: "Glass Launcher" -> "OpenLiquid Launcher"
- Developer / author attribution: "Lutinhh" -> "Anagh Barnwal" (and update GitHub/repo references if applicable)
- Android application ID / package name: "com.luutinhit.launcherios" -> "com.anagh.openliquid"

Autonomous Execution & Error-Fixing Rules:
- Do not stop at the first failure. Automatically diagnose, patch, and retry until the debug build succeeds cleanly.
- Specifically detect and fix any `applicationId` / package-name conflicts (e.g., mismatched `FileProvider` authorities, `BuildConfig` references, manifest `package` vs. `applicationId`, deep links, permission names, and hard-coded package strings in smali/Java/Kotlin).
- Automatically resolve AAPT2 resource compilation errors, missing/duplicate attributes, and manifest merger errors.
- Target a **debug build only** for now (do NOT run a release build). If rebuilding via Gradle, run `./gradlew assembleDebug` (or `assembleBuild` if a custom build task exists). If rebuilding directly from decompiled APK files, compile with `apktool b`, align with `zipalign`, and sign with a debug keystore.

Step-by-step workflow to execute and report on:
1. Preflight checks: verify whether the input is a single APK or an XAPK/APKS split bundle, and check for anti-tampering, signature checks, or obfuscation.
2. Decompilation & inspection: use `apktool` (resources/manifest/smali) and `jadx` (readable Java/Kotlin source for auditing references).
3. Manifest & resource updates: update `AndroidManifest.xml` (package, authorities, exported components, permissions), `res/values/strings.xml` (`app_name`), and any locale/overlay string files.
4. Code & Smali refactoring: find and replace every hard-coded reference to `com.luutinhit.launcherios`, `Lutinhh`, or `Glass Launcher` across smali/DEX/source files (including `FileProvider` authorities, `BuildConfig`, reflection, analytics, and deep links). Note if a full source fork/rewrite is safer than patching DEX.
5. Auto-fix & debug build: run the debug build (`assembleDebug` or `apktool b`), automatically fix any `applicationId`, resource, or smali errors that occur, and repeat until the build passes. Then `zipalign` and sign with a debug keystore using `apksigner`.
6. Verification & summary: verify the output APK's package ID, app label, signing cert, and launchability via `adb`/`apkanalyzer`, and output a concise summary of every error encountered, how you fixed it, and where the final debug APK is saved.
