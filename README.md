# FaceToFace — Android App

**Connect Beyond the Screen.**

Native Android social app built with **Kotlin** and **Jetpack Compose (Material 3)**, implementing the FaceToFace Design System and all 14 UI screens.

## Design System Tokens
- **Primary Deep Blue**: `#0B2A6F`
- **Primary Electric Blue**: `#2563EB`
- **Accent Cyan**: `#22D3EE`
- **Background Soft White**: `#F8FAFC`
- **Surface Light Gray**: `#F1F5F9`
- **Text Charcoal**: `#0F172A`
- **Text Muted**: `#64748B`
- **Border Default**: `#E2E8F0`
- **Icons**: Lucide-style `24dp` vector icons with `2dp` stroke width

## Implemented Screens
- `01-Welcome` — Deep-blue onboarding screen with brand logo and CTA buttons
- `02-Login` — Email/password login, Forgot password link, Google/Apple social buttons
- `03-Register` — Account creation form
- `04-ForgetPassword` — Password reset request flow
- `05-Verification` — 6-digit OTP verification with live resend countdown
- `06-HomeFeed` — Top bar, stories row, interactive feed posts (like & bookmark)
- `07-Explore` — Search bar, category chips, trending topics, suggested accounts, popular posts grid
- `08-CreatePost` — Media preview, caption, location, hashtags, audience selector, and live publish
- `09-Notifications` — Filterable activity alerts (`All`, `Likes`, `Comments`, `Followers`, `Mentions`)
- `10-Profile` — Textured header banner, stats, bio, `Followed`/`Message` actions, and 3-column post grid
- `11-Community`, `12-Messages`, `13-Chat`, and `14-Settings`

## Build & Run
1. Open the `FaceToFace` folder in **Android Studio** (Ladybug or newer, JDK 17, Android SDK 35).
2. Let Gradle sync, then run on an Android emulator or device (`minSdk 26`).

## GitHub Actions CI
Every push to `main` or `master` automatically builds the installable Android APK via `.github/workflows/android-ci.yml` and uploads `facetoface-debug-apk` as a workflow artifact.
