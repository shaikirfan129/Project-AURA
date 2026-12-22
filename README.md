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

**Architecture planning. No application implementation has started.**

See [Master Architecture v1.0](docs/MASTER_ARCHITECTURE_v1.0.md) for the complete module catalogue, dependency rules, technology baseline, security model, roadmap and quality gates.

## Repository layout (planned)

- android/ — native Android app
- core/ — AURA runtime, intelligence, personality and orchestration
- modules/ — memory, voice, phone capabilities, agents and integrations
- shared/ — contracts and common models
- future/windows/ — later Windows runtime
- docs/ — architecture, ADRs and development documentation
- tests/ — cross-module test plans and fixtures

The directory layout will be created incrementally when each stage is implemented; empty placeholder modules are intentionally avoided.
