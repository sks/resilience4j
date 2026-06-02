# Monorepo split analysis — resilience4j

Guild workflow `monorepo-services-split-analysis` generated this guidance PR.

## Summary

- **Repository:** Java/Gradle multi-module fault-tolerance library (not a deployable microservice mesh).
- **Modules:** 29 Gradle subprojects; **tests:** 407 test sources; **recommended CI:** `./gradlew test`.
- **Extraction model:** publish independent Maven libraries (S1–S7) with a remaining BOM umbrella.

## Artifacts in this PR

| File | Purpose |
|------|---------|
| `AGENTS.md` | IDE agent setup and test commands from boundary scan |
| `bounded-context-map.md` | DDD bounded contexts |
| `service-catalog.yaml` | Seven extractable library units |
| `migration-phases.md` | Strangler-fig phase plan |
| `test-strategy.md` | Per-unit test gates |
| `coupling-matrix.json` | Machine-readable boundary scan output |

## Next steps

1. Review and merge this guidance PR.
2. Run `./gradlew test` on `master` and attach evidence before any extract workflow.
3. Add unit tests for `resilience4j-annotations` (Phase 0 blocker).
4. Run `monorepo-services-split-extract` only after approving `service-catalog.yaml`.
