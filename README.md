# DroidLab-REA

Full decompiled output and REA analysis of the complete `DroidLab` APK (**DroidLab** `com.lightsourcelabs.droidlab` v2.1.4, `versionCode 67`, SHA-256 `09d6ed342c77e43b06f24788231ad631a42c1e02ccd6c50d9b3fa9628aef9995`).

## Toolchain

- **REA CLI**: `rea-agents` v7.2.0 (`github.com/morluto/rea`)
- **JADX Headless MCP**: `jadx-headless-mcp` v0.8.0 (`SHA-256: 4b9a01c23845c123c217840182d2b5f2c26a7ca20dec3d08810b310fc80a2372`)
- **JADX CLI**: `jadx` v1.5.7 (`--show-bad-code --deobf`)
- **Apktool**: v3.0.3

## Repository Contents

- `jadx-decompiled/` — Full JADX Java source & resource decompilation:
  - `sources/` — 3,552 decompiled `.java` source files (`com/lightsourcelabs/droidlab/...` and bundled libraries)
  - `resources/` — Decoded `AndroidManifest.xml`, `res/`, `assets/` (including `flutter_assets/`), and `META-INF/`
- `rea-evidence/` — Canonical REA Evidence JSON bundles:
  - `package_inspection.json` (`rea inspect-android-package`)
  - `android_resources.json` (`rea decode-android-resources`)
  - `app_classes.json` (`rea search-android-classes` for `com.lightsourcelabs`)
  - `class_MainActivity.json` (`rea inspect-android-class`)
  - `class_TapAccessibilityService.json` (`rea inspect-android-class`)
- `apktool-decoded/` — Full `apktool d` output (`AndroidManifest.xml`, `res/`, `smali*`, `assets/`, `kotlin/`, `lib/arm64-v8a/` including `libflutter.so` and `libapp.so`), configured with `com.lightsourcelabs.droidlab.rea` for side-by-side installation.
