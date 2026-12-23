# APP-01 — Android App Shell

**Status:** Complete — verified through CI and user-confirmed Android device testing  
**Platform:** Android  
**Depends on:** MOD-00 — AURA Foundation & Project Bootstrap  
**Next dependencies enabled:** APP-02, APP-03, APP-04 and CORE module integration

## 1. Purpose

APP-01 creates the native Android application entry point and the smallest reliable shell on which AURA's future capabilities can be integrated. It owns Android application startup, activity lifecycle entry, Compose hosting, top-level navigation and the app-level dependency-composition boundary.

This is a foundation module, not the finished AURA assistant experience.

## 2. In scope

- A native Android application module at `app/`.
- Android manifest, application class and launcher activity.
- Jetpack Compose content host.
- A small navigation host with a home destination and a second shell-verification destination.
- App-level dependency composition through an `AppContainer` contract and a default implementation.
- A minimal app theme wrapper, without creating the reusable design system.
- Basic unit test and CI build/test validation.
- Developer setup and run instructions.

## 3. Out of scope

- Final visual design, design tokens and reusable UI library (APP-02).
- User/device identity, login or profile (APP-03).
- Settings and feature configuration (APP-04).
- Conversation UI, AI provider, streaming or chat history (CORE-03 / CORE-04).
- Memory, agents, voice, notifications, device actions or app integrations.
- Windows runtime or browser/PWA shell.
- Production release signing, analytics, crash reporting or remote configuration.

## 4. Initial technical baseline

| Area | Decision |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 |
| Activity | AndroidX Activity Compose |
| Navigation | Navigation Compose |
| Dependency boundary | AppContainer interface with application-owned default composition root |
| Build | Gradle Kotlin DSL and central version catalog |
| JDK | 17 |
| Compile / target SDK | 36 |
| Minimum SDK | 26 |
| Application ID | `com.aura.app` |
| Initial version | `0.1.0` |

The minimum SDK and dependency versions are initial implementation choices. Revisit them only with a documented compatibility reason and a tested build.

## 5. Initial project structure

```text
app/
  build.gradle.kts
  src/
    main/
      AndroidManifest.xml
      java/com/aura/app/
        AuraApplication.kt
        MainActivity.kt
        di/
          AppContainer.kt
          DefaultAppContainer.kt
        navigation/
          AuraNavHost.kt
        ui/
          home/
            HomeScreen.kt
          theme/
            Theme.kt
      res/values/
        strings.xml
    test/
      java/com/aura/app/di/
        DefaultAppContainerTest.kt
```

## 6. Architecture and dependency rules

- `AuraApplication` is the Android application lifecycle owner and composition-root entry point.
- `MainActivity` hosts Compose content and obtains the app container from the application.
- Screens receive only the `AppContainer` contract or explicit callbacks/data; they must not instantiate service implementations.
- The navigation host owns top-level navigation routes.
- The app module may compose future modules, but should not absorb their domain logic.
- Do not introduce Hilt or another DI framework until the cross-module graph justifies it. The initial container is intentionally small and replaceable.
- Keep the browser/PWA shell separate from this Android module.

## 7. Acceptance criteria

| ID | Acceptance criterion | Evidence required |
|---|---|---|
| APP01-AC-01 | Android app module is included in the Gradle build | Gradle project configuration |
| APP01-AC-02 | Debug APK assembles using the pinned wrapper and JDK | Successful CI assembleDebug |
| APP01-AC-03 | Application manifest declares a valid launcher activity and application class | Manifest review and successful build |
| APP01-AC-04 | Compose app launches into the AURA home destination | Android emulator/device launch test |
| APP01-AC-05 | Navigation can move to the shell information destination and return | Android UI/navigation test |
| APP01-AC-06 | Activity obtains dependencies through the app-level contract rather than concrete feature services | Source review and unit test |
| APP01-AC-07 | Unit tests pass in CI | Successful testDebugUnitTest |
| APP01-AC-08 | Setup and run instructions are documented | This specification |
| APP01-AC-09 | Lifecycle/configuration path is checked on an Android device or emulator | Recorded manual/instrumented validation |

APP-01 must not be marked complete based only on APK assembly. Device/emulator launch, navigation and lifecycle acceptance checks must also be evidenced.

## 8. Validation record

### Initial scaffold
- Added the `app` Gradle module and registered it in `settings.gradle.kts`.
- Added the launcher manifest, `AuraApplication`, `MainActivity`, Compose theme, navigation host, home screen and system-info destination.
- Added the app-level `AppContainer` contract and default composition root.
- Added a unit test for the default container.
- Added Compose, Activity and Navigation dependencies to the central version catalog.
- Updated GitHub Actions to install Android SDK 36, validate the Gradle wrapper and ignore rules, run unit tests and assemble a debug APK.
- User confirmed the debug APK installed and launched successfully on their Android phone.

### Verified results
- GitHub Actions run [51254158636](https://github.com/shaikirfan129/Project-AURA/actions/runs/51254158636) completed successfully.
- CI passed wrapper/root validation, version-catalog parsing, ignore-rule checks, `testDebugUnitTest` and `assembleDebug`.
- CI published the `aura-debug-apk` artifact; the user downloaded and installed it on an Android phone.
- User confirmed the app launched and displayed its initial home screen.
- User confirmed Home → System Info → Back navigation worked.
- User confirmed the app could be backgrounded with the Android Home button and reopened from Recent Apps without a reported crash.
- Device model, Android version, orientation-change behavior and automated UI-test coverage were not recorded; the manual lifecycle check is limited to background/reopen.

## 9. Developer setup and run

Requirements:
- Android Studio with Android SDK Platform 36.
- JDK 17 (Android Studio's bundled JBR is acceptable if it reports Java 17).
- Windows PowerShell, macOS Terminal or Linux shell.

From the repository root:

Windows PowerShell:
```powershell
.\gradlew.bat testDebugUnitTest assembleDebug
.\gradlew.bat installDebug
```

macOS/Linux:
```bash
./gradlew testDebugUnitTest assembleDebug
./gradlew installDebug
```

The debug APK is produced at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

To launch from Android Studio, open the repository root as a Gradle project, allow SDK setup/sync to finish, select the `app` run configuration and deploy to a connected device or emulator.

## 10. Completion rule

APP-01 is complete based on the CI build/test evidence and the user's reported physical-device launch, navigation and background/reopen checks. The recorded manual lifecycle evidence covers background/reopen only; orientation-change testing and automated UI navigation tests are not claimed.
