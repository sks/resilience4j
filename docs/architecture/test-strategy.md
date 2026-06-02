# Per-Service Test Strategy — resilience4j Split Plan

**Baseline:** 407 Java/Kotlin test sources across 29 modules. **CI gate:** `./gradlew test`

## S1 — core-lib (~53 tests)

- Unit tests only (JDK); no containers.
- Target ≥90% coverage on core, circularbuffer, consumer.
- **Blocker:** add annotation retention/target tests for `resilience4j-annotations` before extract.

## S2 — patterns-lib (~247 tests)

- Keep per-pattern module test suites independent.
- Use jcstress where already present (bulkhead, circularbuffer).
- Target ≥85% coverage; add Pitest mutation testing at extract boundary.

## S3 — observability-lib (~40 tests)

- In-memory registry mocks; no external metrics backends in unit tests.
- Target ≥80% coverage.

## S4 — reactive-adapters-lib (~71 tests)

- Reactor StepVerifier, RxJava test schedulers, Kotlin coroutine tests.
- Target ≥80% coverage.

## S5 + S6 — framework integrations (~53 tests)

- Spring context / `@SpringBootTest` slice tests per starter generation.
- Target ≥70–75% coverage.

## S7 — feign-integration (~7 tests)

- Mock HTTP client unit tests.
- Target ≥80% coverage.

## New test types at boundaries

- **japicmp** for API compatibility across extracted artifacts.
- **Contract tests** if HTTP/gRPC surfaces are introduced (not required for library-only split today).
