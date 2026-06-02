# Migration Phases — resilience4j Monorepo Split

## Principles

- **Strangler fig:** keep the monorepo publishable at every step.
- **Dependency order:** core → patterns → observability/reactive → framework → distribution.
- **Baseline gate:** `./gradlew test` must pass before each phase merge (407 tests today).

## Phases

| Phase | Action | Duration | Risk |
|-------|--------|----------|------|
| 0 | Harden monorepo boundaries; baseline all tests; add tests for `resilience4j-annotations` | 1–2w | Low |
| 1 | Extract S1 (core-lib) | 2–3w | Medium |
| 2 | Extract S2 (patterns, 7 modules) | 3–4w | High |
| 3 | Extract S3 (observability) | 1–2w | Low |
| 4 | Extract S4 (reactive adapters); plan rxjava2 deprecation | 2–3w | Medium |
| 5 | Extract S5 (Spring 6 integration) | 2–3w | Medium |
| 6 | Extract S6 (Spring Boot starters) | 2–3w | Medium |
| 7 | Extract S7 (Feign); update BOM | 1w | Low |
| 8 | Monorepo becomes BOM-only umbrella | 1w | Low |

**Estimated effort:** 15–21 weeks sequential; 8–12 weeks with two parallel teams after core is stable.
