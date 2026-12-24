# PocketCodex Android starter

A minimal Android launcher for Termux-based Codex CLI use. This is a starter/MVP, not a standalone terminal or a bundled Codex runtime.

## Requirements
- Android device
- Termux installed (prefer the F-Droid or official GitHub release; do not mix Termux/plugin sources)
- In Termux: `pkg update && pkg install nodejs`
- Install Codex CLI in Termux: `npm install -g @openai/codex`
- Complete Codex sign-in inside Termux

The app sends commands to Termux's `RunCommandService`. Enable **Allow external apps** in Termux settings. Command output and interactive login remain in Termux; this MVP does not embed a terminal view.

## Build APK with GitHub Actions
1. Upload the project files to your GitHub repository root.
2. Open the repository's **Actions** tab.
3. Select **Build PocketCodex APK** and press **Run workflow** (or push to main/master).
4. Open the completed workflow run and download the `PocketCodex-debug-apk` artifact.
5. Extract the artifact ZIP and install `app-debug.apk` on Android.

The APK is a debug build for testing. It is not Play Store signed.
