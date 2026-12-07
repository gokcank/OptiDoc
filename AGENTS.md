# OptiDoc

Offline-first, ad-free Android document scanner (`com.gokcank.optidoc`): ML Kit scanning and on-device OCR,
folders, signatures, watermarks, export to PDF/TXT/JPEG. English + Turkish.

## Build & test
- JDK 17; AGP 9.0.1; Kotlin 2.2.0; compile/target SDK 36, minSdk 26.
- Debug APK: `./gradlew assembleDebug`
- Unit tests: `./gradlew testDebugUnitTest`
- Lint: `./gradlew lintDebug` (non-blocking: `abortOnError = false`)
- Room migration test (device/emulator): `./gradlew connectedDebugAndroidTest`
- Release AAB / APK: `./gradlew bundleRelease` / `./gradlew assembleRelease` (R8 full mode, resource shrinking, full native debug symbols).
  Needs `KEYSTORE_PASSWORD` and `KEY_PASSWORD` in `local.properties` (or env vars) and `optidoc.jks` in the repo root (git-ignored); falls back to debug signing when absent.
- CI: `.github/workflows/ci.yml` runs `testDebugUnitTest`, `lintDebug`, `assembleDebug` on push/PR to `main`; runs queue.
- All dependency versions live in `gradle/libs.versions.toml` (`androidx.fragment` pinned to `1.8.1`).

## Layout
- Clean Architecture + MVVM + Hilt under `app/src/main/java/com/gokcank/optidoc/`:
  `data/` (`local/` Room, `scanner/`, `ocr/`, `export/`, `storage/`, `settings/`, `repository/`),
  `domain/` (`model/`, `repository/`, `usecase/`), `ui/` (screens + `components/`), `di/`.
- `app/schemas/` — exported Room schemas (v1, v2). Never delete them.

## Project rules
- Everything stays on the device: 100% ad-free, no cloud, accounts, analytics, advertising IDs or servers.
- PDFs use Android's native `PdfDocument`; do not add third-party PDF libraries.
- Room changes: bump the version, write an explicit migration, export the schema, extend `AppDatabaseMigrationTest`.
  Never use destructive migration.
- Navigation passes only IDs (e.g. `documentId: Long`); screens load paths from Room. Never put file paths or URIs in routes.
- Large images: decode with bounds check and `inSampleSize`; never decode full-resolution camera bitmaps directly.
- Exports go through `MediaStore` (JPEG → `Pictures/<App>`, PDF/TXT → `Documents/<App>`); ASCII-only folder names.
- `file://` URIs from internal storage are read as files, not via `ContentResolver`; share with `FileProvider`.
- R8 keep rules for `com.google.mlkit.**` and `com.google.android.gms.**` must stay; test a minified release build
  before any upload (release crashed on "New Scan" without them).
- String placeholders must be typed (`%1$s`, `%1$d`); resource XML is UTF-8 without BOM.
- Every user-visible string in both `values/strings.xml` and `values-tr/strings.xml`.
- **Git push exception:** User permanently authorized agents to push verified commits to `origin/main` in this repo (2026-12-07).

## Status (as of 2026-12-07)
- Project status: **active** — live on Google Play in production (source of truth: the brain page).
- v1.3.2 (`versionCode = 8`, 2026-12-07, ad-free). Local `main` synced with `origin/main`.

## Open items
- Backlog ideas, only on request: ID-card mode, PDF compression, encrypted vault, QR/barcode scanner.

## More context
Background, decisions and history are in the second brain: `/home/gokcank/ikinci-beyin/projects/optidoc.md` (read on demand).
