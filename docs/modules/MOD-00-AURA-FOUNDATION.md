# MOD-00 — AURA Foundation & Project Bootstrap

**Status:** In progress — initial foundation CI passed; expanded wrapper/ignore validation pending  
**Owner:** AURA project  
**Platform:** Shared repository foundation; Android build baseline  
**Depends on:** None  
**Unblocks:** APP-01 and all subsequent implementation modules

## 1. Purpose

MOD-00 establishes the repository and engineering foundation on which all AURA modules are built. It defines consistent build configuration, source-control hygiene, shared conventions and automated baseline validation.

This is infrastructure work. It does not implement the Android app shell, AURA runtime, AI, memory, voice, or user-facing features.

## 2. Responsibilities

- Establish the root Gradle project and central plugin/version catalog.
- Centralize dependency repositories and reject project-level repository declarations.
- Set baseline Gradle and Kotlin project conventions.
- Add repository ignore rules and editor conventions.
- Add a GitHub Actions workflow to validate the Gradle root and version catalog.
- Document module boundaries, naming and future build integration.
- Keep the repository documentation and module tracker synchronized.

## 3. Initial repository foundation

Files introduced by MOD-00:

| Path | Responsibility |
|---|---|
| `settings.gradle.kts` | Root project identity, plugin repositories and dependency repositories |
| `build.gradle.kts` | Central plugin aliases, applied by modules when introduced |
| `gradle/libs.versions.toml` | Central Android Gradle Plugin and Kotlin plugin versions |
| `gradle.properties` | Shared Gradle, AndroidX and Kotlin defaults |
| `.gitignore` | Excludes local build output, IDE state, signing material and secrets |
| `.editorconfig` | Shared whitespace, encoding and indentation conventions |
| `.github/workflows/foundation.yml` | CI validation of the Gradle root and TOML catalog |

Initial baseline:
- Android Gradle Plugin: 8.13.2
- Kotlin: 2.2.21
- Gradle: 8.14.3
- CI JDK: 17

These are an initial compatible baseline, not a claim that a full Android application has already been built. Review and update versions deliberately when required by Android Studio, SDK or module dependencies.

## 4. Boundaries

MOD-00 owns repository-wide build and engineering infrastructure.

MOD-00 does not own:
- Android application entry point, manifest, activities or Compose navigation (APP-01).
- Design tokens or reusable UI components (APP-02).
- Runtime services, event bus or dependency composition (CORE modules).
- Database schema, memory implementation or secret-vault behavior.
- Voice engines, AI providers, connectors or Android device capabilities.

The root project intentionally starts without application subprojects. APP-01 and later module work will add subprojects and source code when their specifications are approved. This avoids creating empty placeholder modules that appear implemented but have no behavior.

## 5. Build and dependency conventions

- Use Gradle Kotlin DSL for Gradle build scripts.
- Resolve plugins from Google, Maven Central and Gradle Plugin Portal.
- Resolve libraries from Google and Maven Central.
- Keep plugin and library versions in the version catalog.
- Do not declare repositories inside individual subprojects.
- Keep Android framework dependencies out of platform-neutral contracts.
- Avoid adding dependencies until a module has a documented need.
- Use the root build only for shared plugin declarations and project-wide conventions.
- Add each Gradle subproject through settings when its implementation begins.

## 6. Security and repository hygiene

- Never commit API keys, tokens, passwords, signing keys or local machine configuration.
- Keep `local.properties`, signing files and environment files ignored.
- Do not place secrets in GitHub Actions logs.
- CI uses read-only repository permissions.
- Future release signing and secret injection require a separate documented security design.

## 7. Acceptance criteria

| ID | Acceptance criterion | Evidence required |
|---|---|---|
| MOD00-AC-01 | Root Gradle settings use centralized repositories | Gradle configuration validation |
| MOD00-AC-02 | Plugin versions are centralized in a valid TOML catalog | CI TOML parse and Gradle plugin resolution |
| MOD00-AC-03 | Root Gradle help task succeeds on the pinned Gradle/JDK baseline | Successful GitHub Actions run |
| MOD00-AC-04 | Local build output, IDE state and secret files are ignored | Review of `.gitignore`; no secrets committed |
| MOD00-AC-05 | CI workflow runs on pushes, pull requests and manual dispatch | Successful workflow run |
| MOD00-AC-06 | Module ownership and boundaries are documented | This specification and master architecture |
| MOD00-AC-07 | Development log and tracker reflect the real status | Updated repository documentation |

MOD-00 cannot be marked complete until all acceptance criteria have evidence. In particular, committing a workflow file is not proof that the workflow passed.

## 8. Validation record

**Initial scaffold and CI validation:**
- Repository tree and existing architecture/documentation inspected.
- Gradle root, version catalog, project defaults, ignore rules, editor conventions and CI workflow added.
- No Android application subproject exists yet by design.
- GitHub Actions run [51191599872](https://github.com/shaikirfan129/Project-AURA/actions/runs/51191599872) passed Gradle configuration and version catalog validation.
- The same run generated the Gradle 8.14.3 wrapper and verified the wrapper JAR against the official SHA-256 checksum.
- The generated wrapper was committed in `95d70ee44c993b2bc77541608b7a86d6805b9a74`.
- The expanded workflow now runs wrapper-based Gradle help, ignore-rule checks, Android SDK setup, unit tests and debug APK assembly; this run is pending.

## 9. Next steps

1. Observe the expanded workflow and confirm wrapper-based Gradle help and ignore-rule checks.
2. Confirm Android SDK 36 and the app build/test baseline through CI.
3. Review the foundation against MOD00-AC-01 through MOD00-AC-07.
4. Record final acceptance evidence and close MOD-00.

## 10. Completion rule

MOD-00 is complete only after all acceptance criteria pass and the evidence is recorded in the development log. The root README remains unchanged until a module is complete and verified, in accordance with the repository development rules.
