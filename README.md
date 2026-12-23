# Project AURA

AURA is a modular personal AI ecosystem. Development starts with a native Android application; a Windows runtime and advanced desktop capabilities are planned for later.

## Product principles

- One AURA identity across multiple device runtimes.
- Android first, Windows later.
- Modular capabilities with versioned contracts.
- External apps remain independent and connect through explicit integrations.
- Lightweight, optional voice assets; no heavyweight speech model required for the first release.
- Permission-first tool execution, user-controlled memory and auditable actions.
- Future PC development workflows will use controlled workspaces and approval-gated execution.

## Current status

**APP-01 — Android App Shell: Complete — verified.** The native Android app builds and passes its unit-test task in GitHub Actions. The debug APK has been installed and manually checked on an Android phone, including launch, basic navigation and background/reopen behavior.

See [Master Architecture v1.0](docs/MASTER_ARCHITECTURE_v1.0.md) for the complete module catalogue, dependency rules, technology baseline, security model, roadmap and quality gates.

## Accepted initial operating decisions

- **AI:** Cloud-first through a provider-neutral interface; local inference may be added later.
- **Memory:** Hybrid, local-first on Android with optional encrypted sync/backup when implemented.
- **Autonomy:** Mixed; explicitly enabled routine/reversible actions may run within granted scopes, while consequential or risky actions require confirmation.

See [ADR-0001](docs/adr/0001-initial-operating-decisions.md) for rationale and constraints. These decisions are recorded; the full architecture freeze remains subject to the remaining technical reviews.

## Implemented repository structure

- app/ — native Android application shell (APP-01)
- docs/ — architecture, ADRs, module specifications, module tracker and development log
- gradle/ — pinned Gradle wrapper and version catalog
- .github/workflows/ — Android CI validation and debug APK artifact publishing

## Next module

APP-02 — Design System is planned but has not started. Other runtime, memory, voice, agent, integration and Windows capabilities remain planned.
