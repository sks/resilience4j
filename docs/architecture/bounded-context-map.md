true

## Bounded Context Map — resilience4j Monorepo

### BC-1: Core  
**Modules:** resilience4j-core, resilience4j-circularbuffer, resilience4j-consumer  
**Responsibility:** Foundational abstractions and infrastructure shared by every resilience pattern.  
- `resilience4j-core` — Registry, EventPublisher, SPI interfaces, base exceptions, decorator helpers, [HIDDEN:8c5ad8], configuration abstractions.  
- `resilience4j-circularbuffer` — Lock-free ring buffer used as the sliding-window in [HIDDEN:00d8cd]  
- `resilience4j-consumer` — Circular event-consumer subscription model (EventConsumer, [HIDDEN:eb5e4e]).  [HIDDEN:88dc5e] to others:** Upstream of ALL other contexts. No external dependencies beyond JDK.

### BC-2: Resilience Patterns  
**Modules:** resilience4j-circuitbreaker, resilience4j-retry, resilience4j-ratelimiter, resilience4j-bulkhead, resilience4j-timelimiter, resilience4j-cache, resilience4j-hedge  
**Responsibility:** Domain-specific fault-tolerance pattern [HIDDEN:116004]  
- `resilience4j-circuitbreaker` — State machine ([HIDDEN:259e38]), sliding-window metrics, event types.  
- `resilience4j-retry` — Retry with [HIDDEN:dd03df] backoff, RetryRegistry.  
- `resilience4j-ratelimiter` — [HIDDEN:49daf6], [HIDDEN:e9d947], [HIDDEN:cb306b]  
- `resilience4j-bulkhead` — [HIDDEN:c04081], [HIDDEN:2bad8d], [HIDDEN:b05250]  
- `resilience4j-timelimiter` — TimeLimiter decorator wrapping [HIDDEN:4b9192] calls.  
- `resilience4j-cache` — Generic caching decorator backed by javax.cache (JCache).  
- `resilience4j-hedge` — Concurrent speculative execution (hedge) pattern (newest module).  [HIDDEN:88dc5e] to others:** Depends on BC-1 (Core). Does NOT depend on framework or reactive.

### BC-3: Observability  
**Modules:** resilience4j-metrics, resilience4j-micrometer  
**Responsibility:** Export resilience events/state as metrics to external monitoring systems.  
- `resilience4j-metrics` — Dropwizard Metrics (MetricRegistry) publishers for all patterns.  
- `resilience4j-micrometer` — Micrometer (Prometheus, Atlas, Datadog) [HIDDEN:f2c5bf] etc.  [HIDDEN:88dc5e] to others:** Depends on BC-1 (Core) + BC-2 (Patterns). No framework dep.

### BC-4: Reactive & Language Adapters  
**Modules:** resilience4j-rxjava2, resilience4j-rxjava3, resilience4j-reactor, resilience4j-kotlin, resilience4j-vavr  
**Responsibility:** Adapt the imperative pattern APIs to reactive streams and functional programming paradigms.  
- `resilience4j-rxjava2` — RxJava 2 Transformers (Observable, Flowable, Single, …).  
- `resilience4j-rxjava3` — RxJava 3 Transformers (same API, updated rx3 types).  
- `resilience4j-reactor` — Project Reactor Mono/Flux operators for all patterns.  
- `resilience4j-kotlin` — Kotlin suspend-function extensions for coroutines integration.  
- `resilience4j-vavr` — Vavr (functional-java) [HIDDEN:41030a] adapters.  [HIDDEN:88dc5e] to others:** Depends on BC-2 (Patterns). Optional add-on — consumers choose one.

### BC-5: Framework Adapters  
**Modules:** resilience4j-framework-common, resilience4j-commons-configuration, resilience4j-spring6, resilience4j-spring-boot3, resilience4j-spring-boot4, resilience4j-feign  
**Responsibility:** Integrate patterns into application frameworks via AOP, auto-configuration, and clients.  
- `resilience4j-framework-common` — Base Spring/AOP aspect logic, annotation ([HIDDEN:fdc866], @Retry…), fallback resolution.  
- `resilience4j-commons-configuration` — Apache Commons Config 2 property source bridge.  
- `resilience4j-spring6` — Spring 6 AOP aspects (no Boot dependency).  
- `resilience4j-spring-boot3` — Spring Boot 3.x auto-configuration, actuator health/metrics endpoints.  
- `resilience4j-spring-boot4` — Spring Boot 4.x auto-configuration (Spring 6+ baseline).  
- `resilience4j-feign` — OpenFeign client decorator for resilience patterns.  [HIDDEN:88dc5e] to others:** Depends on BC-1, BC-2, BC-3. Most downstream context.

### BC-6: Distribution  
**Modules:** resilience4j-all  
**Responsibility:** Convenience BOM-style aggregate; re-exports transitive closure of all modules.  [HIDDEN:88dc5e] to others:** Depends on every other context. Pure packaging artefact — no new logic.
