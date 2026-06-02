# Migration Phases — Resilience4j DDD Split
## Phase 0: Tests-First Baseline (Week 1-2)
Run: ./gradlew test && ./gradlew jacocoTestReport
Gate: 0 failures, coverage report archived
## Phase 1: Extract Shared Kernel (Week 3-4)
Target: services/resilience-core/ | Gate: ./gradlew :services:resilience-core:test
## Phase 2: Extract Pattern Services (Week 5-8)
Order: timelimiter -> retry -> circuitbreaker -> ratelimiter -> bulkhead
## Phase 3: Observability (Week 9-10) | ## Phase 4: Integrations+Adapters (Week 11-14)
## Phase 5: Deprecate + Publish (Week 15-16)
