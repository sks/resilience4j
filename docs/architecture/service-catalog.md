## Service Catalog with Rationale — resilience4j Split Plan

| # | [HIDDEN:0a4ad1] Name | Source Modules | Extract As | Rationale [HIDDEN:7d732f] S1 | resilience4j-core-lib | resilience4j-core, resilience4j-circularbuffer, resilience4j-consumer | **Published Library** | Zero external deps; foundational SPI that all other services depend on. Must be versioned independently so downstream libs can evolve against a stable API contract. Extract first (Phase 1). |
| S2 | resilience4j-patterns-lib | resilience4j-circuitbreaker, resilience4j-retry, resilience4j-ratelimiter, resilience4j-bulkhead, resilience4j-timelimiter, resilience4j-cache, resilience4j-hedge | **Published Library** | These 7 modules share the same lifecycle (pattern logic evolves together), have a clean API boundary over the core SPI, and have no framework or reactive deps. Bundling as one multi-module library avoids cross-repo coupling while enabling individual pattern cherry-picking via Gradle subproject coordinates (e.g., `io.github.resilience4j:resilience4j-circuitbreaker:2.x`). |
| S3 | resilience4j-observability-lib | resilience4j-metrics, resilience4j-micrometer | **Published Library** | Metrics backends evolve on independent cadences (Micrometer vs Dropwizard). Extracting as a library lets teams swap or skip metrics support without pulling transitive monitoring deps. Depends only on S1+S2. |
| S4 | resilience4j-reactive-adapters-lib | resilience4j-rxjava2, resilience4j-rxjava3, resilience4j-reactor, resilience4j-kotlin, resilience4j-vavr | **Published Library** | [HIDDEN:e4ef99] adapters are strictly optional add-ons consumed by a subset of users. RxJava 2 is effectively EOL and can be maintained at a slower cadence or eventually deprecated once isolated. Each adapter can be published as a separate Maven coordinate within this repo. Depends on S1+S2. |
| S5 | resilience4j-spring-integration | resilience4j-framework-common, resilience4j-spring6, resilience4j-commons-configuration | **Published Library** | Spring 6 (non-Boot) integration with annotation-driven AOP aspects. Useful for enterprise Java EE / Spring 6 non-Boot scenarios. Depends on S1+S2+S3 (optional). |
| S6 | resilience4j-spring-boot-starter | resilience4j-spring-boot3, resilience4j-spring-boot4 | **Published Starter Library** | Spring Boot auto-configuration starters; version-aligned with Spring Boot releases (3.x and 4.x). Separate starter per Boot generation to avoid classpath conflicts. Depends on S5. |
| S7 | resilience4j-feign-integration | resilience4j-feign | **Published Library** | OpenFeign changes independently from Spring Boot. Isolating prevents Boot/Feign version lock-in. Slim dependency: just S1+S2. |

### Decision Matrix

| Candidate | Extract as Service? | Extract as Library? | Keep in Monorepo? [HIDDEN:5bb053] Core (BC-1) | ✗ (no RPC boundary) | ✅ S1 | Possible via module, preferred as standalone repo |
| Patterns (BC-2) | ✗ | ✅ S2 | Same |
| Observability (BC-3) | ✗ | ✅ S3 | Same |
| Reactive Adapters (BC-4) | ✗ | ✅ S4 | Same |
| Spring Integration (BC-5a) | ✗ | ✅ S5 | Same |
| Spring Boot Starters (BC-5b) | ✗ | ✅ S6 | Same |
| Feign (BC-5c) | ✗ | ✅ S7 | Same |
| Distribution (BC-6) | ✗ | BOM only | Aggregate BOM stays |

**Note:** resilience4j is a fault-tolerance **library**, not a deployable service. None of the bounded contexts warrant a standalone microservice (HTTP/gRPC). All extractions are **published library repositories** or **multi-module library projects**, each publishing to Maven Central under the same [HIDDEN:b07f06] group.
