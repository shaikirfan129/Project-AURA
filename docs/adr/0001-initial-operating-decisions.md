# ADR-0001: Initial user-selected AURA operating decisions

- **Status:** Accepted
- **Date:** 2026-12-23
- **Scope:** Initial Android-first architecture

## Context

AURA is being designed as a modular personal AI ecosystem. Android is the first application target; a Windows runtime will follow later. Before implementation begins, the main operating assumptions need to be explicit.

## Decisions

### 1. AI placement: cloud-first

The initial AURA intelligence path will use cloud AI providers through a provider-neutral interface.

Consequences:
- Provider selection and credentials are configuration, not hardcoded implementation details.
- Credentials are protected using Android Keystore-backed storage.
- Network failure, provider rate limits and unavailable services need clear handling.
- Local models may be added later as optional providers, but are not required for the first release.

### 2. Memory: hybrid

AURA uses local-first storage on Android, with optional synchronized backup/replication when the sync capability is implemented.

Consequences:
- Room is the Android source of truth for structured local data.
- The app remains able to access local conversations and memory offline.
- Sync is opt-in and must define what data is synchronized.
- Synchronized data requires encryption in transit and at rest, conflict handling, deletion propagation and recovery rules.
- Secrets and credentials are not ordinary memory and must not be synchronized as plain text.

### 3. Autonomy: mixed

AURA may automatically perform routine, reversible actions only within capabilities and scopes the user has explicitly enabled. It must ask for confirmation before consequential, destructive, externally visible, security-sensitive or ambiguous actions.

Examples:
- A pre-approved local reminder or read-only lookup may run without asking each time.
- Sending a message, deleting data, making a purchase, publishing content, installing software, changing privileges or running consequential PC commands requires confirmation.
- The user must be able to review, revoke and narrow permissions.
- Every action must be auditable, cancellable where practical, and report its outcome honestly.

## Implementation constraints

These decisions do not authorize unrestricted background operation, unrestricted shell access, or bypassing Android platform permissions. They define product direction; detailed threat modelling and technical design are still required before implementation of sensitive capabilities.

## Related architecture

See [Master Architecture v1.0](../MASTER_ARCHITECTURE_v1.0.md), especially sections 6, 7, 9 and 12.
