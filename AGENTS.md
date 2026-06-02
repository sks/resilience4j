## AGENTS.md — Analyst Sections for resilience4j Split

---

## Bounded Context Map

The resilience4j monorepo contains **24 modules** organized into **6 bounded contexts**:

| Context | Modules | Role [HIDDEN:f1bd08] **BC-1 Core** | resilience4j-core, resilience4j-circularbuffer, resilience4j-consumer | Foundational SPI, registry, event bus, ring buffer |
| **BC-2 Resilience Patterns** | resilience4j-circuitbreaker, resilience4j-retry, resilience4j-ratelimiter, resilience4j-bulkhead, resilience4j-timelimiter, resilience4j-cache, resilience4j-hedge | Domain pattern [HIDDEN:d64a9c] |
| **BC-3 [HIDDEN:52d002] | resilience4j-metrics, resilience4j-micrometer | Dropwizard + Micrometer metrics export |
| **BC-4 Reactive & Language Adapters** | resilience4j-rxjava2, resilience4j-rxjava3, resilience4j-reactor, resilience4j-kotlin, resilience4j-vavr | Reactive streams + functional lang adapters |
| **BC-5 Framework Adapters** | resilience4j-framework-common, resilience4j-spring6, resilience4j-spring-boot3, resilience4j-spring-boot4, resilience4j-commons-configuration, resilience4j-feign | [HIDDEN:fe35af] integrations |
| **BC-6 Distribution** | resilience4j-all | BOM aggregate [HIDDEN:c945f7] flow:** BC-1 ← BC-2 ← BC-3, BC-4 ← BC-5 ← BC-6

---

## Service Catalog

Seven extractable library units (not HTTP microservices — resilience4j is a fault-tolerance library):

| ID | Library Name | Source Context | Artifact Coordinates [HIDDEN:5bb053] S1 | resilience4j-core-lib | BC-1 | `io.github.resilience4j:resilience4j-core` |
| S2 | resilience4j-patterns-lib | BC-2 | `io.github.resilience4j:resilience4j-{pattern}` |
| S3 | resilience4j-observability-lib | BC-3 | `io.github.resilience4j:resilience4j-{metrics,micrometer}` |
| S4 | resilience4j-reactive-adapters-lib | BC-4 | `io.github.resilience4j:resilience4j-{rxjava2,rxjava3,reactor,kotlin,vavr}` |
| S5 | resilience4j-spring-integration | BC-5 (Spring 6) | `io.github.resilience4j:resilience4j-spring6` |
| S6 | resilience4j-spring-boot-starter | BC-5 (Boot) | `io.github.resilience4j:resilience4j-spring-boot{3,4}-starter` |
| S7 | resilience4j-feign-integration | BC-5 (Feign) | `io.github.resilience4j:resilience4j-feign` |

---

## Test Strategy Summary

- **407 existing tests** distributed across 24 modules (Gradle + JUnit 5 + Kotlin test).
- **After split:** Tests move with their modules. No test rewriting required for Phase 1–3.
- S1 (Core): ~53 tests — pure unit, ≥90% coverage target.
- S2 (Patterns): ~247 tests — unit + concurrency stress, ≥85% coverage target, Pitest mutation.
- S3 (Observability): ~40 tests — in-memory registry mocks, ≥80% coverage.
- S4 (Reactive): ~71 tests — reactive test schedulers (TestScheduler, StepVerifier), ≥80%.
- S5+S6 (Framework): ~53 tests — Spring context / SpringBootTest slice tests, ≥70–75%.
- S7 (Feign): ~7 tests — MockClient unit tests, ≥80%.
- **New additions:** japicmp API compatibility, Pitest mutation, jqwik property-based [HIDDEN:9b17f9] Migration Phases Summary

| Phase | Action | Duration | Risk [HIDDEN:5bb053] 0 | Harden monorepo: enforce module boundaries, baseline 407 tests, add API Guardian | 1–2w | Low |
| 1 | Extract S1 (Core) to standalone repo | 2–3w | Medium |
| 2 | Extract S2 (Patterns, 7 modules) | 3–4w | High |
| 3 | Extract S3 (Observability) | 1–2w | Low |
| 4 | Extract S4 (Reactive, 5 adapters); deprecate rxjava2 | 2–3w | Medium |
| 5 | Extract S5 (Spring 6 integration) | 2–3w | Medium |
| 6 | Extract S6 (Spring Boot starters, Boot 3 + 4) | 2–3w | Medium |
| 7 | Extract S7 (Feign); publish updated BOM | 1w | Low |
| 8 | Cleanup monorepo → BOM-only umbrella; update docs | 1w | Low |

**Total estimated effort:** 15–21 weeks with a single team working sequentially; parallelizable to 8–12 weeks with 2 teams (e.g., patterns + reactive in parallel after core is stable).

---

## Key [HIDDEN:f15be4] [HIDDEN:952116] [HIDDEN:4becbd] [HIDDEN:8eec31] [HIDDEN:64a95e] [HIDDEN:dde7cf] [HIDDEN:e56f93] [HIDDEN:1b0ef5] [HIDDEN:24b65b] [HIDDEN:9ee500] [HIDDEN:00a897] [HIDDEN:595973] [HIDDEN:ab3886] [HIDDEN:64a95e] [HIDDEN:e4db84] [HIDDEN:56d943] [HIDDEN:e9c3b7]; [HIDDEN:aad379] [HIDDEN:a6a474] [HIDDEN:478b76] [HIDDEN:a67adf] ([HIDDEN:d58969]) [HIDDEN:955979] [HIDDEN:146ebd] [HIDDEN:edba09] [HIDDEN:32a5ed] [HIDDEN:24590c] [HIDDEN:64a95e] [HIDDEN:dd6c1f] [HIDDEN:94084c] [HIDDEN:ade82b] [HIDDEN:19d023] [HIDDEN:b0b28d] "[HIDDEN:045797]"; [HIDDEN:146ebd] [HIDDEN:cef705] [HIDDEN:b669b3](status=STABLE)[HIDDEN:c13eef] [HIDDEN:955979] [HIDDEN:adc2e1] [HIDDEN:73d29c] [HIDDEN:8adf77] [HIDDEN:6e8b85] [HIDDEN:baf2b5] [HIDDEN:64a95e] [HIDDEN:a08d15] [HIDDEN:952116] [HIDDEN:9d724f] [HIDDEN:816dce] [HIDDEN:b0b28d] "[HIDDEN:e9fe97]"; [HIDDEN:6cbba3] [HIDDEN:02baa2]("[HIDDEN:50635a]")[HIDDEN:c13eef] [HIDDEN:85ef06] [HIDDEN:5be360] [HIDDEN:955979] [HIDDEN:6fbd12] [HIDDEN:165439] [HIDDEN:478b76] [HIDDEN:f19aab] ([HIDDEN:165439] "[HIDDEN:204c4c]" [HIDDEN:8ee513] [HIDDEN:165439] "[HIDDEN:d8b5e1]") [HIDDEN:64a95e] [HIDDEN:bc62bf] [HIDDEN:7b7826] [HIDDEN:b3614d]; [HIDDEN:712588] [HIDDEN:165439] "[HIDDEN:204c4c]" [HIDDEN:2371d9] "[HIDDEN:d8b5e1]" [HIDDEN:6e8b85] [HIDDEN:8373f0] [HIDDEN:21a0d0] [HIDDEN:b750b0] [HIDDEN:c0fcaf] [HIDDEN:955979] [HIDDEN:1c3966] "[HIDDEN:e9fe97]" [HIDDEN:19bd7d] ([HIDDEN:e84416] [HIDDEN:1a18bf] [HIDDEN:81fd2e] [HIDDEN:72ef02]) [HIDDEN:64a95e] [HIDDEN:8a04fc] [HIDDEN:6e8b85] [HIDDEN:b0b28d] "[HIDDEN:d8b5e1]"; [HIDDEN:6cbba3] [HIDDEN:5f4aab] [HIDDEN:b7eb28] [HIDDEN:5fa7c3] [HIDDEN:1c3966] "[HIDDEN:204c4c]" [HIDDEN:955979] Multi-repo [HIDDEN:389178] ([HIDDEN:4d40f9] [HIDDEN:e548e4]) [HIDDEN:64a95e] [HIDDEN:a6a474] [HIDDEN:1f6238] [HIDDEN:9180ce] [HIDDEN:3f509a] [HIDDEN:f529ad] [HIDDEN:b73df6]; [HIDDEN:840fac] [HIDDEN:3f509a] [HIDDEN:6e212f] [HIDDEN:698acf]
