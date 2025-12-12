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

### App Features
- **AppInfoList**: 端末にインストールされている全アプリの情報を閲覧できるアプリ
- **App List View**: アイコン、アプリ名、パッケージ名、versionName(versionCode)を一覧表示
- **Search Functionality**: アプリ名やパッケージ名での検索機能
- **System App Filter**: システムアプリの表示/非表示切り替え
- **App Detail View**: 選択したアプリの詳細情報（権限、アクティビティ、サービス等）
- **Navigation**: アプリリスト ⇔ 詳細画面の遷移
- **Settings Integration**: アプリ設定画面への直接アクセス

### Architecture Pattern
- **MVVM (Model-View-ViewModel)** with Jetpack Compose
- **Repository Pattern** for data access abstraction
- **StateFlow** for reactive state management
- **Navigation Component** for screen transitions

### Project Structure

```
app/src/main/java/com/saitotk/appinfolist/
├── MainActivity.kt                 # Main activity with navigation setup
├── data/
│   └── AppInfo.kt                 # Data class for app information
├── repository/
│   └── AppRepository.kt           # Data access layer
├── viewmodel/
│   ├── AppListViewModel.kt        # ViewModel for app list screen
│   └── AppDetailViewModel.kt      # ViewModel for app detail screen
├── ui/
│   ├── AppListScreen.kt           # App list UI screen
│   ├── AppDetailScreen.kt         # App detail UI screen
│   └── theme/                     # Compose theme definitions
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
app/src/test/                      # Unit tests
├── java/com/saitotk/appinfolist/
│   ├── data/
│   │   └── AppInfoTest.kt         # AppInfo data class tests
│   ├── repository/
│   │   └── AppRepositoryTest.kt   # Repository tests
│   └── viewmodel/
│       ├── AppListViewModelTest.kt    # App list ViewModel tests
│       └── AppDetailViewModelTest.kt  # App detail ViewModel tests
app/src/androidTest/               # Instrumented tests
├── java/com/saitotk/appinfolist/
│   ├── ui/
│   │   ├── AppListScreenTest.kt   # UI tests for app list
│   │   └── AppDetailScreenTest.kt # UI tests for app detail
│   └── integration/
│       └── AppInfoIntegrationTest.kt # End-to-end integration tests
```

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
# Run all unit tests
./gradlew test

# Run specific unit test class
./gradlew test --tests "com.saitotk.appinfolist.viewmodel.AppListViewModelTest"

# Run all instrumented tests
./gradlew connectedAndroidTest

# Run specific instrumented test class
./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.saitotk.appinfolist.ui.AppListScreenTest

# Run integration tests
./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.saitotk.appinfolist.integration.AppInfoIntegrationTest
```

### Development
```bash
# Install debug APK to connected device
./gradlew installDebug

# Run lint checks
./gradlew lint
```

## Key Dependencies

### Main Dependencies
- **Jetpack Compose**: Modern UI toolkit with Material 3
- **Navigation Compose**: Type-safe navigation between screens
- **Lifecycle ViewModel Compose**: ViewModel integration with Compose
- **Material Icons Extended**: Comprehensive icon library

### Test Dependencies
- **JUnit**: Unit testing framework
- **Mockito**: Mocking framework for unit tests
- **Kotlin Coroutines Test**: Testing coroutines and StateFlow
- **Arch Core Testing**: Testing Architecture Components
- **Turbine**: Flow testing library (for StateFlow testing)
- **Compose UI Test**: UI testing for Compose components
- **AndroidX Test**: Instrumented testing framework

## Data Models

### AppInfo Data Class
```kotlin
data class AppInfo(
    val appName: String,           // User-visible app name
    val packageName: String,       // Unique app package identifier
    val versionName: String,       // Version string (e.g., "1.0.0")
    val versionCode: Long,         // Internal version number
    val icon: Drawable,            // App icon drawable
    val isSystemApp: Boolean,      // Whether it's a system app
    val installTime: Date?,        // Installation timestamp
    val lastUpdateTime: Date?,     // Last update timestamp
    val targetSdkVersion: Int,     // Target SDK version
    val minSdkVersion: Int,        // Minimum SDK version
    val dataDir: String?,          // App data directory path
    val sourceDir: String?,        // APK source path
    val permissions: List<String>, // Requested permissions
    val activities: List<String>,  // Declared activities
    val services: List<String>     // Declared services
)
```

## Screen Specifications

### AppListScreen
- **Search Field**: Real-time filtering by app name/package name
- **System App Toggle**: Hide/show system applications
- **App List**: Scrollable list with app icons, names, package names, versions
- **Scroll to Top**: Tap title to scroll to top of list
- **Item Count**: Display total number of visible apps

### AppDetailScreen
- **Header Card**: App icon, name, and package name
- **Basic Information**: Version, SDK versions, system app status
- **Installation Info**: Install/update timestamps, directories
- **Expandable Sections**: 
  - Permissions (with count)
  - Activities (with count) 
  - Services (with count)
- **Settings Button**: Direct link to system app settings

## Testing Strategy

### Unit Tests
- **Data Classes**: Validation of AppInfo properties
- **Repository**: Data access logic and error handling
- **ViewModels**: State management and business logic

### UI Tests  
- **Compose Components**: Screen rendering and user interactions
- **Navigation**: Screen transitions and back navigation
- **Search & Filter**: User input handling and results

### Integration Tests
- **End-to-End Flows**: Complete user scenarios
- **Repository Integration**: Real data access validation
- **UI State Consistency**: Cross-component state synchronization

## Dependencies Management

Dependencies are managed through `gradle/libs.versions.toml` using version catalogs. When adding new dependencies, update the version catalog rather than hardcoding versions in build files.

## Development Notes

### ViewModels
- Use `AndroidViewModel` for access to Application context
- Implement proper coroutine handling with `viewModelScope`
- Use `StateFlow` for reactive UI updates
- Handle loading states and error scenarios

### Compose UI
- Follow Material 3 design guidelines
- Use semantic properties for accessibility and testing
- Implement proper state hoisting patterns
- Add content descriptions for UI testing

### Testing Considerations
- UI tests require proper ViewModelStoreOwner setup
- Use `waitForIdle()` and `waitUntil()` for async operations
- Mock Application context for unit tests
- Integration tests may need longer timeouts for data loading