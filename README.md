# COROS Pulse

A native Android 4x4 home-screen widget for a quick view of COROS training and recovery data.

## Project status

Early scaffold. The current app is a UI and widget foundation; it does not yet connect to live COROS data.

## Planned features

- 4x4 Android home-screen widget
- Weekly and monthly training summaries
- Recent activities
- Sleep, HRV, and recovery metrics where supported by an authorized data source
- Background refresh with WorkManager and cached values

## COROS integration

Live data integration is gated on confirming COROS's official developer/API access, supported authorization flow, available scopes, and permitted use. Do not put client secrets in the Android APK. If a confidential client secret is required, token exchange must happen on a secure backend.

## Build

The Android project and GitHub Actions build workflow will be added next. The debug APK will be published as a workflow artifact after a successful build.
