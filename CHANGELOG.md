# Changelog — DUI Files

## [0.1.0] - 2026-12-11
### Added
- Initial pure-Kotlin Android project scaffold (`com.dui.files`, minSdk 26, targetSdk 35).
- Zero-permission, translucent no-flash `MainActivity` (`excludeFromRecents` + `noHistory`).
- Multi-level `DocumentsUiLauncher` supporting Google DocumentsUI, AOSP DocumentsUI, and SAF document root fallback.
- Latest Android OS (Dynamic Monet on Android 12–16, AOSP Teal on Android 8–11) `FallbackActivity` for OEM-restricted devices, including phone and tablet two-pane layouts.
- Custom high-precision VectorDrawable adaptive icon with Android 13–16 monochrome themed icon layer.
- GitHub Actions automated Debug APK build workflow.
