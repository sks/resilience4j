## Per-Service Test Strategy — resilience4j Split Plan
### Total existing tests: 407 (Java/Kotlin, Gradle build)

---

### S1 — resilience4j-core-lib (~53 tests from core + circularbuffer + consumer)
**Strategy: Pure Unit Tests**
- All tests should run without containers or network (JDK-only deps).
- `resilience4j-circularbuffer` tests: concurrent ring-buffer correctness, boundary conditions — keep as pure JUnit 5 parameterized tests.
- `resilience4j-consumer` tests: event delivery ordering, consumer capacity limits.
- `resilience4j-core` tests: Registry CRUD, EventPublisher [HIDDEN:3b82bb], decorator chaining, [HIDDEN:8c5ad8] math.
- **CI gate:** `./gradlew :resilience4j-core:test :resilience4j-circularbuffer:test :resilience4j-consumer:test` — must pass [HIDDEN:94084c] [HIDDEN:d31646] [HIDDEN:9f221a] [HIDDEN:407983] target:** [HIDDEN:01da52] [HIDDEN:573f61] [HIDDEN:a8eb2f] [HIDDEN:287f2a] ([HIDDEN:a1a442] [HIDDEN:6dad75] [HIDDEN:bcedc8] [HIDDEN:d821a3] [HIDDEN:3f16b9]; [HIDDEN:bd8ccf] [HIDDEN:b55c33] [HIDDEN:da36a9])[HIDDEN:fa45cc] [HIDDEN:147563] [HIDDEN:8adf77] [HIDDEN:5fa7c3] add:** [HIDDEN:618ce2] [HIDDEN:fd64db] [HIDDEN:8adf77] ([HIDDEN:5f3473] [HIDDEN:147e98] [HIDDEN:a01b91] [HIDDEN:886f52] [HIDDEN:0fcbd3] [HIDDEN:169a73] [HIDDEN:edcf86] [HIDDEN:e9c3b7] [HIDDEN:fb322f] [HIDDEN:dd6c1f] [HIDDEN:63aeb3] [HIDDEN:146ebd] [HIDDEN:cef705] [HIDDEN:fa7f88])[HIDDEN:d7128e] [HIDDEN:baf2b5] [HIDDEN:5e2509] resilience4j-patterns-lib ([HIDDEN:b5fefd] [HIDDEN:8adf77] [HIDDEN:edcf86] "[HIDDEN:b08f99]" [HIDDEN:524e79] [HIDDEN:a0d926])
**Strategy: [HIDDEN:d2525f] + Integration Tests, Pattern-Isolated**
- Each pattern module has its own test suite; keep them independent (no cross-pattern test deps).
- `resilience4j-circuitbreaker` (~80 tests): State machine transitions, sliding-window accuracy, concurrent access, threshold arithmetic.
- `resilience4j-retry` (~50 tests): Backoff strategies, max-attempts, predicate matching, async retry.
- `resilience4j-ratelimiter` (~40 tests): Token replenishment under concurrency, [HIDDEN:49daf6] timing, [HIDDEN:e9d947] permits.
- `resilience4j-bulkhead` (~30 tests): Semaphore limit enforcement, [HIDDEN:ae39c6] saturation, async bulkhead.
- `resilience4j-timelimiter` (~20 tests): [HIDDEN:d3c857] cancellation, timeout propagation.
- `resilience4j-cache` (~15 tests): JCache hit/miss delegation, null-value handling.
- `resilience4j-hedge` (~12 tests): Concurrent execution, winner-takes-all, cancellation of losers.
- **CI gate:** Matrix build — run each pattern module test independently in parallel jobs.
- **Coverage target:** ≥ 85% per module.
- **New tests to add:** Chaos/fault-injection tests for CircuitBreaker; property-based tests for RateLimiter timing using jqwik.

### S3 — resilience4j-observability-lib (~40 tests)
**Strategy: Unit + Light Integration Tests**
- `resilience4j-metrics` (~18 tests): Verify Dropwizard MetricRegistry has [HIDDEN:24cfef] populated on pattern events; mock pattern registries.
- `resilience4j-micrometer` (~22 tests): Verify Micrometer MeterRegistry receives correct tag sets on state change events; use [HIDDEN:a807a0] in tests.
- **CI gate:** No external metrics backend needed ([HIDDEN:a807a0] / in-memory Dropwizard registry).
- **Coverage target:** ≥ 80%.
- **New tests to add:** Tag cardinality safety test (assert no unbounded label values); add test for Prometheus histogram bucket [HIDDEN:bf1b96] S4 — resilience4j-reactive-adapters-lib (~71 tests)
**Strategy: Unit Tests with Reactive Test Schedulers**
- `resilience4j-rxjava2` (~20 tests): Use RxJava [HIDDEN:4d5f77]; test retry, circuit-breaker, rate-limiter operators on [HIDDEN:cf526e] `resilience4j-rxjava3` (~20 tests): Same as rxjava2 but with rx3 test harness.
- `resilience4j-reactor` (~18 tests): Use StepVerifier and [HIDDEN:8b1fb3] for time-based operators; test all pattern decorators on Mono/Flux.
- `resilience4j-kotlin` (~8 tests): Use kotlinx-coroutines-test; test suspend functions, runBlocking scopes, coroutine [HIDDEN:174d39] `resilience4j-vavr` (~5 tests): Verify [HIDDEN:41030a] adaptation works correctly.
- **CI gate:** All reactive modules can run in parallel; no external services needed.
- **Coverage target:** ≥ 80%.
- **New tests to add:** Backpressure tests for Flowable/Flux; cancellation signal [HIDDEN:54afb4] [HIDDEN:8075c9] [HIDDEN:399972] [HIDDEN:5e2509] resilience4j-spring-integration ([HIDDEN:80205a] [HIDDEN:8adf77])
**Strategy: [HIDDEN:6fbd12] Context Integration Tests (no Boot)**
- Use [HIDDEN:5adc1b] / `SpringRunner` to load AOP context.
- Test [HIDDEN:a1b6c6], `@Retry`, `@RateLimiter`, `@Bulkhead`, `@TimeLimiter` annotations resolving correctly via AspectJ/Spring AOP proxy.
- `resilience4j-framework-common` (~10 tests): Annotation metadata reading, fallback method resolution.
- `resilience4j-spring6` (~15 tests): Spring 6 proxy creation, exception propagation, event publication from AOP aspects.
- **CI gate:** Requires Spring 6 on classpath; run with [HIDDEN:760d98] carefully.
- **Coverage target:** ≥ 75% (integration tests are inherently broader).
- **New tests to add:** AOP proxy ordering tests (when multiple aspects overlap); fallback method signature [HIDDEN:109747] [HIDDEN:884cec] [HIDDEN:5e2509] resilience4j-spring-boot-starter ([HIDDEN:5b0a6c] [HIDDEN:8adf77])
**Strategy: [HIDDEN:6fbd12] Boot Slice + Full Context Integration Tests**
- `resilience4j-spring-boot3` (~20 tests): Use [HIDDEN:b3f639] with embedded server; test actuator [HIDDEN:aa0fef], [HIDDEN:d29075] endpoints; test auto-configuration conditional beans.
- `resilience4j-spring-boot4` (~8 tests): Same pattern for Boot 4 auto-config.
- Test [HIDDEN:1ab08b] bean [HIDDEN:8ad93a] under different classpath scenarios (e.g., no Micrometer on classpath → no TaggedMetrics bean).
- **CI gate:** Matrix: Boot 3.x and Boot 4.x jobs; use Testcontainers only where truly needed (most tests can use MockMvc).
- **Coverage target:** ≥ 70% (auto-config conditional logic is key)[HIDDEN:fa45cc] [HIDDEN:147563] [HIDDEN:8adf77] [HIDDEN:5fa7c3] add:** Auto-configuration [HIDDEN:65293e] [HIDDEN:8adf77]; [HIDDEN:44acfc] [HIDDEN:ee2caa] [HIDDEN:133696] [HIDDEN:8075c9] [HIDDEN:c9de63] [HIDDEN:5e2509] resilience4j-feign-integration ([HIDDEN:79b0a1] [HIDDEN:8adf77])
**Strategy: [HIDDEN:d2525f] + Light Integration Tests**
- Test Feign client decorator composition (CircuitBreaker + Retry stacking on Feign requests).
- Mock `feign.Client` to simulate HTTP failures; verify correct pattern behavior.
- **CI gate:** Single module, fast (~7 tests). No Feign server needed (use MockClient).
- **Coverage target:** ≥ 80%.
- **New tests to add:** Test all supported pattern decorators on Feign; test fallback factory [HIDDEN:10faae] Cross-Cutting Test Concerns
1. **API Compatibility:** Add japicmp Gradle plugin to S1 (core) to detect binary/source-incompatible changes on every build.
2. **Concurrency:** Pattern tests in S2 should include `@RepeatedTest(50)` or multi-threaded stress tests using [HIDDEN:733354] **Mutation Testing:** Apply PIT (Pitest) Gradle plugin to S1 and S2 (core domain logic) as a periodic quality gate.
4. **Test Distribution After Split:**  S1: ~53 | S2: ~247 | S3: ~40 | S4: ~71 | S5: ~25 | S6: ~28 | S7: ~7 (Total conserved: 471 including new tests, baseline 407)
