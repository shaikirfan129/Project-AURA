# APP-02 — Design System

**Status:** In progress — shared theme/components integrated into app-shell screens; CI passed; device review pending  
**Platform:** Android  
**Depends on:** MOD-00 — AURA Foundation & Project Bootstrap; APP-01 — Android App Shell

## 1. Purpose
Establish AURA's shared visual language and reusable UI primitives so future screens remain consistent, accessible and responsive. APP-02 owns visual tokens and common presentation components; it does not own navigation, application lifecycle or feature-specific business logic.

## 2. Design direction
The initial direction is calm, warm, modern and readable rather than visually noisy. Use a restrained blue/teal accent family, neutral surfaces, clear hierarchy and generous spacing. This is a starting system and can evolve through documented design review.

## 3. In scope
- Light and dark Material 3 color schemes, following Android system theme by default.
- Central color, typography and shape definitions.
- Reusable button, card and text-field components.
- Consistent component dimensions and interaction states.
- Preview/test coverage and accessibility review as the system grows.
- Migration of existing app-shell UI to shared components where practical.

## 4. Out of scope
- Feature-specific screen design and navigation.
- User-selectable theme settings or persistence (APP-04).
- Branding artwork, custom illustration and animation system.
- A web/PWA design system.
- Feature workflows, AI, memory or provider configuration.

## 5. Initial implementation structure
```text
app/src/main/java/com/aura/app/ui/
  theme/
    Color.kt
    Shapes.kt
    Typography.kt
    Theme.kt
  components/
    AuraButton.kt
    AuraCard.kt
    AuraTextField.kt
```

The code is initially hosted inside the app module to avoid premature Gradle module fragmentation. Extract to a dedicated design-system Gradle module only when module boundaries and reuse justify it.

## 6. Initial token baseline
- Color roles are defined semantically through Material 3 color schemes.
- Light and dark schemes are included; system theme is followed by default.
- Shape scale uses rounded corners at small, medium and large component sizes.
- Typography initially uses the Material 3 type scale and platform default font family for native readability.
- Components use Material 3 defaults where possible, with AURA shape and spacing conventions.

## 7. Acceptance criteria
| ID | Criterion | Evidence |
|---|---|---|
| APP02-AC-01 | Semantic light and dark color schemes are defined centrally | Source review and CI build |
| APP02-AC-02 | Typography and shape tokens are centralized | Source review |
| APP02-AC-03 | Reusable button, card and text-field primitives are available | Source review and usage |
| APP02-AC-04 | Theme follows system light/dark mode without crashing | Device test in both modes |
| APP02-AC-05 | Components expose enabled/disabled and editable states appropriately | UI review/test |
| APP02-AC-06 | Existing app screens can consume the shared theme and components | Integration review |
| APP02-AC-07 | Build and unit tests pass in CI | Successful GitHub Actions run |
| APP02-AC-08 | Accessibility and contrast are reviewed on-device | Recorded manual validation |

## 8. Validation record
### Initial implementation
- Added semantic AURA light and dark color palettes.
- Added centralized Material 3 typography and shape definitions.
- Updated `AuraTheme` to select the system light/dark scheme by default.
- Added reusable `AuraButton`, `AuraCard` and `AuraTextField` Compose components.
- Migrated the Home and System Info screens to the shared `AuraCard` and `AuraButton` primitives.
- GitHub Actions run [51325101926](https://github.com/shaikirfan129/Project-AURA/actions/runs/51325101926) passed all steps, including `testDebugUnitTest`, `assembleDebug` and APK artifact upload.
- Light/dark theme and accessibility checks on the user's phone remain pending.

### CI and integration validation
- The latest APP-02 commit (`0d44a979b44e63e9379988c89b9211916bbd49f2`) passed GitHub Actions run [51325101926](https://github.com/shaikirfan129/Project-AURA/actions/runs/51325101926).
- Gradle wrapper/root validation, version catalog parsing, ignore-rule checks, unit tests, debug APK assembly and APK upload all succeeded.
- `HomeScreen` and `SystemInfoScreen` now use the shared card and button components.
- Device validation for both system themes, contrast, text scaling and touch targets is still pending.

## 9. Completion rule
APP-02 is complete only after the CI build passes, the components are integrated into the app shell, both system themes are checked on a device, and accessibility/contrast review is recorded. Do not mark it complete merely because token files compile.
