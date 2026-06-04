# Migration phases (library / multi-module repo)

## Phase 0 — Tests and toolchain

Ensure Java/Go/Node toolchain matches repo requirements; `./gradlew test` or equivalent green.

## Phase 1 — Stabilize shared kernel

Lock APIs for the hub module; publish SNAPSHOT or document internal-only status.

## Phase 2 — Extract leaf modules

Publish independent artifacts for modules with low inbound coupling (see `coupling-matrix.json` extraction_order).

## Phase 3 — Framework and integration modules

Extract adapters (Spring, Reactor, etc.) after core pattern libraries have stable coordinates.

## Phase 4 — BOM and consumer alignment

Update BOM and downstream consumer version pins; run compatibility tests.

Suggested extraction order (from coupling scan):
- resilience4j-all
- resilience4j-annotations
- resilience4j-bom
- resilience4j-bulkhead
- resilience4j-cache
- resilience4j-circuitbreaker
- resilience4j-circularbuffer
- resilience4j-commons-configuration
- resilience4j-consumer
- resilience4j-core
- resilience4j-feign
- resilience4j-framework-common
- resilience4j-hedge
- resilience4j-kotlin
- resilience4j-metrics
- resilience4j-micrometer
- resilience4j-micronaut
- resilience4j-micronaut-annotation
- resilience4j-ratelimiter
- resilience4j-reactor
- resilience4j-retry
- resilience4j-rxjava2
- resilience4j-rxjava3
- resilience4j-spring-boot3
- resilience4j-spring-boot4
- resilience4j-spring6
- resilience4j-test
- resilience4j-timelimiter
- resilience4j-vavr
