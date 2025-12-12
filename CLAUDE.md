# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is an Android application called "AppInfoList" built with Kotlin and Jetpack Compose. It appears to be designed to display information about installed apps on an Android device.

### Key Architecture Details

- **Namespace**: `com.saitotk.appinfolist`
- **Build System**: Gradle with Kotlin DSL
- **UI Framework**: Jetpack Compose with Material 3
- **Minimum SDK**: 29 (Android 10)
- **Target SDK**: 36
- **Kotlin Version**: 2.2.21
- **Compose BOM**: 2025.12.00

### App Details
- **AppInfoList**: 端末にインストールされている全アプリの情報を閲覧できるアプリ
- **Detail**: topの一覧ではアイコン、アプリ名、パッケージ名、versionName(versionCode)が項目で閲覧できる

### Project Structure

- `app/src/main/java/com/saitotk/appinfolist/` - Main application code
- `app/src/main/java/com/saitotk/appinfolist/ui/theme/` - Compose theme definitions
- `app/src/test/` - Unit tests
- `app/src/androidTest/` - Instrumented tests

## Common Development Commands

### Building
```bash
# Clean and build
./gradlew clean build

# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease
```

### Testing
```bash
# Run unit tests
./gradlew test

# Run instrumented tests
./gradlew connectedAndroidTest

# Run specific test class
./gradlew test --tests "com.saitotk.appinfolist.ExampleUnitTest"
```

### Development
```bash
# Install debug APK to connected device
./gradlew installDebug

# Run lint checks
./gradlew lint
```

## Dependencies Management

Dependencies are managed through `gradle/libs.versions.toml` using version catalogs. When adding new dependencies, update the version catalog rather than hardcoding versions in build files.