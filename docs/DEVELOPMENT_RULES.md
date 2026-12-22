# AURA Development Documentation Rules

**Status:** Active working agreement  
**Applies to:** All future AURA development work in this repository

## 1. Documentation-first working process

Every development session and every meaningful change must be documented directly in this GitHub repository.

For each change:
1. Record the date, module ID/name, and objective.
2. Record what was inspected or changed.
3. Record files created, edited, or removed.
4. Record implementation decisions and reasons.
5. Record tests or validation actually performed, including results.
6. Record blockers, known limitations, and remaining work.
7. Update the module status tracker.
8. Commit the documentation and implementation changes to GitHub when the work is complete for that session.

Do not claim a test passed unless it was actually run. Distinguish implemented, partially implemented, planned, blocked, and verified behavior.

## 2. README policy — strict

The root `README.md` is the public project overview and completion summary.

**Do not update the root README for routine progress, partial implementation, experiments, design discussions, or incomplete modules.**

Update README only after a module is fully implemented and verified against its documented acceptance criteria. The README update must describe only the completed, verified capability. If a module is not fully working, its progress belongs in the development log and module documentation, not README.

## 3. Documentation locations

- `docs/DEVELOPMENT_LOG.md` — chronological record of every meaningful work session and update.
- `docs/MODULE_STATUS.md` — current status, scope, acceptance criteria, dependencies, and next work for each module.
- `docs/modules/` — detailed module specifications, implementation notes, interfaces, and tests. Create a module document when work on that module begins.
- `docs/adr/` — architectural decisions that affect boundaries, technologies, security, data, or contracts.
- `README.md` — update only when a module is fully working and verified, as described above.

## 4. Status definitions

- **Planned:** Described but no implementation started.
- **In progress:** Implementation work has started.
- **Partially implemented:** Some requirements work, but acceptance criteria are not all met.
- **Blocked:** Work cannot proceed until a dependency or issue is resolved.
- **Implemented — unverified:** Code is present, but required validation has not been completed.
- **Complete — verified:** All documented acceptance criteria pass and evidence is recorded.

Only **Complete — verified** qualifies a module for a README completion update.

## 5. Module completion gate

A module is complete only when:
- Its responsibilities and public interfaces are documented.
- Required functionality is implemented.
- Relevant unit, integration, and UI tests pass where applicable.
- Error handling, cancellation, and offline behavior are addressed where relevant.
- Security and permission requirements are checked where applicable.
- Platform/build validation succeeds.
- Known limitations are documented and do not violate the agreed acceptance criteria.

## 6. GitHub workflow

- Work directly in `shaikirfan129/Project-AURA`, on the intended branch.
- Inspect existing files before changing them.
- Keep changes scoped and modular.
- Never overwrite existing work without inspecting it first.
- Use clear commit messages that identify the module and purpose.
- Update the development log and module tracker in the same work session as the related implementation.
- Keep README unchanged until the completion gate is met.
- If a change cannot be made or verified, document that honestly rather than implying success.

## 7. Session handoff

At the end of each work session, the development log must state:
- What was completed during this session.
- What remains incomplete.
- The exact next step.
- Any decisions that need the user's approval.

This repository documentation is the source of truth for AURA development progress.
