# Migration Phases: Resilience4j Split

## Phase 1: Core Foundation (Strangler Fig)
- Extract `resilience4j-core` and common modules into `resilience-core-service`.
- Establish common build logic and shared libraries.
- Redirect internal dependencies to the new core service.

## Phase 2: Core Pattern Extraction
- Extract individual patterns: Circuit Breaker, Rate Limiter, Retry.
- Maintain backward compatibility via shim modules if necessary.
- Ensure independent versioning and release cycles for each pattern.

## Phase 3: Secondary Pattern Extraction
- Extract remaining patterns: Bulkhead, Time Limiter, Cache.
- Decouple any remaining inter-module dependencies.

## Phase 4: Integration and Observability
- Move Spring Boot, Micronaut, and Reactive integrations to dedicated services.
- Move Micrometer and Metrics modules to the observability service.
- Finalize the strangler fig migration by removing the old monorepo structure.
