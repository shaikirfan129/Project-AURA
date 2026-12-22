# Project AURA — Master Architecture v1.0

**Status:** Architecture baseline proposal — selected user decisions recorded; full freeze pending remaining reviews  
**Product direction:** Android first; Windows runtime later  
**Repository:** https://github.com/shaikirfan129/Project-AURA  
**Scope:** Architecture and module boundaries only. No application code has been implemented yet.

---

## 1. Product vision

AURA is a personal AI system with one identity and multiple platform runtimes. The first deliverable is a native Android application. A Windows runtime will be developed later and will add desktop, development and heavier compute capabilities.

AURA is intended to:
- Converse through text and voice.
- Maintain personal, conversational and project context.
- Coordinate specialist agents and approved tools.
- Connect to external applications such as StoryForge, the manga application and Roleforge through explicit integration adapters.
- Initiate, monitor and report work across connected applications.
- Later coordinate PC development workflows, including code inspection, editing, test execution and debugging, subject to user permissions and execution safeguards.

**Core distinction:** AURA is the central intelligence and coordinator. Modules provide capabilities. External applications remain independent systems accessed through versioned connectors.

## 2. Architecture principles

1. **Android first, platform-neutral contracts:** Android is the first complete runtime. Shared domain concepts and API contracts must not depend on Android UI or Android framework classes.
2. **Modular monolith first:** Keep the first Android release as one application with well-separated Gradle modules. Do not introduce microservices or a distributed backend before there is a real need.
3. **One responsibility per module:** Modules own their domain, public interface, internal implementation and tests.
4. **Dependency inversion:** Feature modules depend on shared contracts, not on one another's private implementation.
5. **Replaceable providers:** AI, speech, storage and integration providers are adapters behind interfaces.
6. **Offline-aware:** The app shell, local settings, local memory access and basic functions remain useful without the PC or network. Cloud-dependent intelligence is clearly reported as unavailable when offline.
7. **Resource-aware Android:** Heavy models are optional, downloaded on demand, loaded only when needed and released when idle. No heavyweight TTS model is a baseline dependency.
8. **Permission-first execution:** Reading, writing, messaging, running commands and destructive actions have separate permissions and approval policies.
9. **Observable and testable:** Every module has unit tests; cross-module flows have integration tests; important actions are auditable.
10. **Versioned integration contracts:** External apps and future PC runtime communicate through explicit, versioned APIs/events.
11. **No hidden coupling:** No feature reaches into another module's database or private files.
12. **User-owned data:** Provide export, backup and deletion paths for AURA-managed data.

## 3. System overview

### Initial Android system

- Android application shell and presentation layer.
- AURA Core runtime and orchestration.
- Cloud-first AI provider interface; local inference remains an optional future capability.
- Local persistence and memory.
- Optional lightweight voice and speech input.
- Android capability adapters.
- Connector framework for external apps.
- Security, permissions, audit and diagnostics.

### Future Windows system

- Windows AURA application and runtime.
- PC-side tool execution and desktop automation.
- Development workspace, code editing, test runner and debugging tools.
- Optional local model and heavier speech engines.
- Secure connection to the Android companion.
- Reuse of versioned contracts and compatible domain logic; do not assume Android modules can be copied unchanged to Windows.

### Logical architecture

    AURA Identity / User Preferences
                 |
          AURA Core Orchestrator
                 |
    +------------+-------------+-------------+
    |                          |             |
 Intelligence                Memory      Agent Runtime
    |                          |             |
 AI Providers             Context/Projects  Tool Registry
    |                          |             |
    +------------+-------------+-------------+
                 |
          Capability Contracts
                 |
    +------------+-------------+-------------+
    |                          |             |
 Android Modules          App Integrations  Future PC Runtime
 Voice / Phone            StoryForge        Desktop tools
 Notifications            Manga             Coding / tests
 Scheduler                Roleforge         PC voice

## 4. Module catalogue

The following modules are the planned boundaries. A module may contain several internal packages. Do not create every module as a separate deployable service.

### 0. Repository and engineering foundation

| ID | Module | Responsibility | Initial status |
|---|---|---|---|
| MOD-00 | AURA Foundation & Project Bootstrap | Repository-wide Gradle foundation, version catalog, shared conventions, source-control hygiene and CI baseline | In progress |

MOD-00 is a prerequisite infrastructure module. It does not own the Android application shell or user-facing features. It establishes the build root and engineering conventions used by APP-01 and subsequent modules. Its detailed specification is [MOD-00 — AURA Foundation & Project Bootstrap](modules/MOD-00-AURA-FOUNDATION.md).

### A. Application and platform layer

| ID | Module | Responsibility | Initial status |
|---|---|---|---|
| APP-01 | Android App Shell | App entry point, lifecycle, navigation host and dependency composition | V1 |
| APP-02 | Design System | Theme, typography, reusable components, accessibility and responsive layouts | V1 |
| APP-03 | Session & Device Identity | Local user profile, device identity, trusted-device records | V1 |
| APP-04 | Settings & Feature Configuration | Preferences, feature flags, provider settings and module configuration | V1 |
| APP-05 | Diagnostics & Updates | Logs, crash reports with consent, app/module version reporting and update checks | Later |

### B. AURA Core

| ID | Module | Responsibility | Initial status |
|---|---|---|---|
| CORE-01 | Core Runtime | Application-level lifecycle and coordination of core services | V1 |
| CORE-02 | Identity & Personality | AURA's name, tone, persona rules and response preferences; separate from model intelligence | V1 |
| CORE-03 | Conversation | Threads, messages, turn state, streaming responses and conversation history | V1 |
| CORE-04 | Intelligence Providers | Provider-neutral interface for cloud and optional local language models | V1 |
| CORE-05 | Orchestration & Planning | Intent analysis, task plans, tool selection, delegation and result synthesis | V1 |
| CORE-06 | Event Bus | Typed internal events for module communication; local process only initially | V1 |
| CORE-07 | Policy & Approval | Permission checks, confirmation requirements, action limits and refusal/deny decisions | V1 |

### C. Memory and knowledge

| ID | Module | Responsibility | Initial status |
|---|---|---|---|
| MEM-01 | Working Memory | Current conversation and active task context | V1 |
| MEM-02 | Long-Term Memory | User-approved durable preferences and facts with provenance | V1 |
| MEM-03 | Project Memory | Separate knowledge spaces for AURA, ELAR, StoryForge and other projects | V1 |
| MEM-04 | Retrieval & Indexing | Search, ranking, source references and context assembly | V1 basic; advanced later |
| MEM-05 | Data Lifecycle | Export, backup, retention, correction and deletion controls | V1 |

Memory is not a license to silently store everything. Sensitive data, credentials and private content require explicit handling rules. Secrets must never be stored as ordinary memory.

### D. Voice and audio

| ID | Module | Responsibility | Initial status |
|---|---|---|---|
| VOICE-01 | Audio Session | Microphone/speaker lifecycle, focus, interruption and routing | V1 basic |
| VOICE-02 | Speech Recognition Adapter | Speech-to-text provider interface | V1 optional |
| VOICE-03 | TTS Adapter | Text-to-speech provider interface | V1 |
| VOICE-04 | Voice Profiles & Library | Downloaded voice metadata, selection, licensing and profile IDs | V1 basic |
| VOICE-05 | Audio Cache & Streaming | Cache common phrases, stream generated audio and manage playback | V1 basic |
| VOICE-06 | Voice Cloning & Design | Optional personal/custom voice workflows | Later; PC preferred for heavier models |

**Lightweight rule:** V1 must not require Kokoro, OmniVoice or another large model on Android. Begin with one tested small voice/runtime. Download voice assets separately; support uninstalling them. Measure APK size, voice asset size, cold-start time, RAM, CPU, battery and offline behaviour on the target phone before selecting the default. Voice cloning is not a V1 dependency.

### E. Android capabilities

| ID | Module | Responsibility | Initial status |
|---|---|---|---|
| AND-01 | Phone Capability Gateway | Single permission-checked interface for Android actions | V1 |
| AND-02 | Accessibility Adapter | Optional UI inspection/actions through Android Accessibility Service | Later, explicit opt-in |
| AND-03 | App & Intent Launcher | Open apps, deep links and Android intents where supported | V1 basic |
| AND-04 | Notifications | Read/respond to supported notifications only with granted permissions | Later |
| AND-05 | Files & Share Intents | User-selected files, document picker and share-sheet intake | V1 basic |
| AND-06 | Background Work | Deferred work and scheduled jobs using Android-supported lifecycle APIs | V1 basic |

Android restrictions must be respected: background execution limits, accessibility disclosure/consent, notification permissions, scoped storage and app-specific API limits. AURA must not promise arbitrary control of every app.

### F. Agents and tools

| ID | Module | Responsibility | Initial status |
|---|---|---|---|
| AGENT-01 | Agent Registry | Register specialist agents, capabilities, versions and permissions | V1 foundation |
| AGENT-02 | Tool Registry | Discover tools and validate typed tool inputs/outputs | V1 |
| AGENT-03 | Task Runner | Execute plans, track progress, cancel, retry safely and report results | V1 |
| AGENT-04 | Research Agent | Research using permitted search/connectors and retain source references | Later |
| AGENT-05 | Project Assistant | Work with project context, tasks and connected project tools | Later |
| AGENT-06 | Development Agent | Code inspection, edits, test execution and debugging | PC phase |
| AGENT-07 | Monitor Agent | Observe explicitly configured tasks and report status | Later |

Agents do not receive unrestricted access merely because they are agents. Every tool call is authorized by the policy layer.

### G. Application integrations

| ID | Module | Responsibility | Initial status |
|---|---|---|---|
| INT-01 | Connector Framework | Connector lifecycle, auth, capability discovery, schemas, retries and error handling | V1 foundation |
| INT-02 | StoryForge Connector | Approved StoryForge functions and Vihaan (the Forge AI) interaction, subject to available app APIs | Later |
| INT-03 | Manga Connector | Approved manga app data and actions, subject to available app APIs | Later |
| INT-04 | Roleforge Connector | Approved roleplay sessions, characters and actions, subject to available app APIs | Later |
| INT-05 | Generic Local API Connector | Connect other user-owned apps through documented authenticated APIs | Later |

AURA must not directly edit another app's private database or bypass its authorization. Each app exposes a deliberate API/connector contract. Integrations may be read-only initially and gain write capabilities separately.

### H. Connectivity, sync and security

| ID | Module | Responsibility | Initial status |
|---|---|---|---|
| NET-01 | Transport Abstraction | Versioned request/response and event transport; local in-process implementation first | V1 |
| NET-02 | Device Discovery | Discover trusted AURA peers on a local network when PC runtime exists | PC phase |
| NET-03 | Pairing & Trust | QR/code pairing, device revocation and trust records | PC phase |
| NET-04 | Sync & Offline Queue | Conflict-aware sync for selected data and queued actions | Later |
| SEC-01 | Secret Vault | API keys and tokens protected using Android Keystore-backed encryption | V1 |
| SEC-02 | Authorization & Permissions | Least-privilege capabilities, per-connector scopes and approval policies | V1 |
| SEC-03 | Audit Trail | Record who/what requested an action, target, approval and outcome without logging secrets | V1 |
| SEC-04 | Secure Communication | TLS for remote transport; authenticated encrypted local pairing/session | PC phase |
| SEC-05 | Sandboxing & Execution Policy | Restrict risky tools and future PC code execution | PC phase |



## 4.1 Logical components versus build modules

The capability catalogue names **50 logical components across eight system groups**, in addition to the MOD-00 repository foundation. This is not a requirement to create 50 Gradle projects. That would add unnecessary build and maintenance overhead for a solo developer.

For the first Android implementation, group those responsibilities into a smaller set of Gradle modules (approximately 12–15), for example:

- app
- core:common
- core:contracts
- core:runtime
- core:intelligence
- core:memory
- core:agents
- feature:voice
- feature:phone
- feature:integrations
- platform:android
- data:local
- security
- design-system

Split a grouped module only when its size, ownership, dependency graph or testing needs justify it. Keep logical interfaces separate even when their first implementation shares a Gradle module. This preserves modularity without creating needless project overhead.

## 5. Dependency rules

Allowed direction:
- App UI -> public feature interfaces.
- Feature modules -> shared contracts and approved core interfaces.
- Core orchestration -> provider/tool/connector interfaces.
- Platform adapters -> platform APIs and shared contracts.
- Implementations are injected at the application composition root.

Forbidden direction:
- One feature importing another feature's internal implementation.
- UI directly calling an AI provider, database or shell command.
- Connectors reaching into another app's private storage.
- Agents bypassing policy/approval checks.
- Modules creating their own duplicate user identity or memory stores.
- Android framework types leaking into platform-neutral domain contracts.

## 6. Technology baseline

### Android V1
- Language: Kotlin.
- UI: Jetpack Compose.
- Build: Gradle Kotlin DSL, multi-module project.
- Async work: Kotlin Coroutines and Flow.
- Local database: Room / SQLite.
- Small preferences: DataStore.
- Secrets: Android Keystore-backed encryption.
- Background/deferred work: WorkManager where appropriate.
- Networking: Ktor client; WebSocket support behind transport interfaces.
- Dependency injection: Hilt for Android dependency composition.
- Tests: JUnit, coroutine test utilities, Android instrumented tests and UI tests.

### AI providers

**Approved direction: cloud-first.** Use a provider-neutral interface and support compatible remote APIs first, with provider configuration and secure secret storage. Canonical cross-platform contracts use versioned JSON schemas/OpenAPI definitions; Android and the future PC runtime each implement those contracts in their native language. Local inference is an optional future capability, not a V1 requirement. Do not hardcode API keys or bind AURA to one vendor.

### Future PC

Choose the PC runtime implementation when its phase begins. Python is a strong candidate for desktop tools, development workflows and local AI ecosystem integration. It must implement the same versioned contracts rather than sharing Android-specific code.

## 7. Data ownership and storage

- Room is the source of truth for AURA's structured local data on Android. The local copy remains usable when offline.
- DataStore stores small app preferences, not conversation history or secrets.
- Android Keystore protects encryption keys; API secrets are encrypted at rest.
- Large voice models/audio attachments live in managed app storage and are separately removable.
- Every memory item has a type, source/provenance, creation/update time and retention policy.
- Project memory is namespaced by project.
- Connector credentials are isolated by connector and never included in prompts or logs.
- Hybrid memory is the approved direction: local-first storage on Android, with optional synchronized backup/replication when a secure sync service is introduced. Define sync scopes, encryption, conflict handling and deletion propagation before enabling sync.
- Export and deletion are designed from the beginning.

## 8. API and event contracts

All cross-module calls use typed interfaces. Events are versioned and carry correlation IDs for traceability.

Initial contract families:
- ConversationRequest, ConversationDelta, ConversationCompleted
- TaskPlan, TaskStatus, TaskCancelled, TaskResult
- ToolDescriptor, ToolInvocation, ToolResult
- MemoryRecord, MemoryQuery, MemorySource
- VoiceRequest, VoiceAsset, AudioChunk, PlaybackState
- ConnectorDescriptor, ConnectorCapability, ConnectorInvocation
- PermissionRequest, ApprovalDecision, AuditRecord
- DeviceHello, PairingRequest, PeerStatus, SyncEnvelope (future PC phase)

Every network-facing contract has a schema version. Unknown major versions are rejected safely; compatible minor versions may add optional fields.

## 9. Security model

- Pair devices explicitly; local network presence alone never grants trust.
- Use short-lived session credentials and revocable device identities.
- Separate read, write, send, execute and destructive permissions.
- **Mixed autonomy is approved:** routine, reversible actions may run automatically only when the user has explicitly enabled the relevant capability and scope. Ask for confirmation for consequential, externally visible, destructive, security-sensitive or ambiguous actions, including sending messages, purchases, deletion, publishing, software installation, privilege changes and consequential PC commands.
- PC command execution must use an allowlisted tool broker and isolated workspace/sandbox where possible. No unrestricted shell as a default tool.
- Keep audit records of approvals and actions; redact credentials and sensitive payloads.
- Make connector scopes visible and revocable.
- Provide a clear stop/cancel control for running tasks.

## 10. Android-first delivery roadmap

### Stage 0 — Architecture freeze and repository foundation
- Approve module catalogue and dependency rules.
- Freeze Android baseline technology choices.
- Define API/event schema conventions.
- Define security and data ownership policies.
- Establish MOD-00 repository/build foundation and CI baseline.
- Approve module catalogue and dependency rules.
- Freeze Android baseline technology choices.
- Define API/event schema conventions.
- Define security and data ownership policies.
- Create repository docs and ADR process.

**Exit:** Architecture accepted; repository foundation validated; no app feature implementation yet.

### Stage 1 — Android foundation
- Gradle multi-module skeleton.
- App shell, navigation and design system.
- Dependency injection and configuration.
- Core runtime, event bus and typed contracts.
- Room, DataStore and secure secret storage.
- CI build and unit-test baseline.

**Exit:** App installs, launches, navigates, persists settings and passes CI.

### Stage 2 — First usable AURA
- Identity/personality.
- Conversation UI and streaming.
- One configurable AI provider.
- Error/offline states and cancellation.
- Basic working memory and conversation persistence.

**Exit:** User can have reliable text conversations with AURA.

### Stage 3 — Memory and agents
- Long-term/project memory.
- Retrieval and source provenance.
- Tool registry, task runner and policy gates.
- One safe demonstrator tool.

**Exit:** AURA can execute a bounded multi-step task and explain its result.

### Stage 4 — Lightweight voice
- Benchmark small Android TTS options on the target phone.
- Select one runtime and one downloadable voice.
- Add speech input only after a viable ASR choice is benchmarked.
- Playback controls, cache and resource release.

**Exit:** Voice works offline for supported TTS cases without unacceptable resource use.

### Stage 5 — Android capabilities
- App launching, share intents and document picker.
- Optional accessibility adapter with explicit opt-in.
- Notifications and scheduled work where platform policy permits.

**Exit:** AURA performs a small set of reliable, permissioned phone actions.

### Stage 6 — Application integrations
- Connector framework.
- Integrate one app at a time, starting with documented APIs.
- Add read capabilities before write capabilities.
- Add connector-level approval, logging and tests.

**Exit:** AURA completes a bounded task in a connected application.

### Stage 7 — PC runtime
- Windows AURA runtime and secure pairing.
- Local discovery and connection.
- Shared conversations and selected memory sync.
- PC tool broker and desktop capabilities.

**Exit:** Android AURA can securely delegate a permitted PC task and receive its result.

### Stage 8 — Development capabilities
- Project/workspace connector.
- Repository inspection and patch generation.
- Sandboxed test runner.
- Build/test logs, diff review and approval before risky actions.
- Debugging workflow and task recovery.

**Exit:** AURA can safely inspect, modify and test code in a controlled workspace.

## 11. Quality gates

No module is considered complete until it has:
1. A written responsibility and public interface.
2. Explicit dependencies and no forbidden dependency cycles.
3. Unit tests for domain logic.
4. Integration tests for persistence/network/provider boundaries.
5. Error, cancellation and offline behaviour.
6. Permission and security review where applicable.
7. Resource measurements for Android-sensitive modules.
8. User-facing status and failure reporting.
9. Documentation and versioning.
10. No unresolved critical defects.

## 12. Architecture Decision Records

Use docs/adr/ for decisions that may change. Each ADR records context, options, decision, consequences and status.

Initial decisions (selected user decisions recorded; implementation choices remain subject to technical validation):
- ADR-001: Android native Kotlin + Jetpack Compose.
- ADR-002: Modular monolith on Android, not microservices.
- ADR-003: **Cloud-first AI placement**, behind a provider-neutral interface; local inference is optional later.
- ADR-004: **Hybrid memory** — local-first Room storage, with optional encrypted synchronization/backup when sync is implemented; DataStore for preferences and Keystore-backed secret protection.
- ADR-005: Lightweight, optional, downloadable voice assets.
- ADR-006: Versioned connector and tool contracts.
- ADR-007: Explicit device pairing; Wi-Fi discovery is not authentication.
- ADR-008: Windows runtime is a later implementation of shared contracts.
- ADR-009: **Mixed autonomy** — explicitly enabled routine/reversible actions may run within granted scopes; consequential, destructive, external or security-sensitive actions require confirmation.
- ADR-010: Memory is provenance-aware and user-controllable.

The three bolded directions above were explicitly selected by the user on 2026-12-23. This records those choices; it does not imply the complete architecture or every technology choice has been finally approved.

## 13. Out of scope for the first Android release

- Full Windows desktop automation.
- Autonomous unrestricted shell access.
- Heavy local LLMs or heavy TTS models bundled in the app.
- Voice cloning.
- All integrations at once.
- Background always-listening without an explicit design, permissions and battery/privacy review.
- Automatic actions in third-party apps without supported APIs or explicit user authorization.

## 14. Definition of AURA V1

AURA V1 is a stable Android assistant with:
- Its own identity and personality.
- A working AI provider interface.
- Persistent conversations and basic memory.
- Secure settings and secret storage.
- Modular tool/agent foundations.
- One lightweight voice path or a documented voice benchmark result.
- A clear integration framework.
- Automated tests and documented architecture.

The Windows runtime and advanced autonomous coding are later milestones, not hidden requirements for the first mobile release.

---

**Freeze policy:** Once approved, module boundaries and contracts are treated as the baseline. Changes require an ADR and impact review. Frozen does not mean unchangeable; it means changes are deliberate, documented and tested.
