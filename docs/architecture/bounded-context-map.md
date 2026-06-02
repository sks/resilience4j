# Bounded Context Map — resilience4j Monorepo

## Overview

The resilience4j monorepo contains **29 Gradle modules** organized into **6 bounded contexts** (library extraction units, not HTTP microservices).

## Contexts

### BC-1: Core (extract first)

**Modules:** `resilience4j-core`, `resilience4j-circularbuffer`, `resilience4j-consumer`, `resilience4j-annotations`, `resilience4j-test`

Foundational SPI, registry, event bus, and shared utilities. Every pattern module depends on core.

**Risk:** `resilience4j-annotations` has no unit tests — add tests before extracting this package.

### BC-2: Resilience Patterns

**Modules:** `resilience4j-circuitbreaker`, `resilience4j-retry`, `resilience4j-ratelimiter`, `resilience4j-bulkhead`, `resilience4j-timelimiter`, `resilience4j-cache`, `resilience4j-hedge`

Domain fault-tolerance patterns with strong test coverage (JUnit 5, jcstress where applicable).

### BC-3: Observability

**Modules:** `resilience4j-metrics`, `resilience4j-micrometer`

Metrics export adapters (Dropwizard and Micrometer).

### BC-4: Reactive and Language Adapters

**Modules:** `resilience4j-rxjava2`, `resilience4j-rxjava3`, `resilience4j-reactor`, `resilience4j-kotlin`, `resilience4j-vavr`

Optional reactive and functional adapters.

### BC-5: Framework Integrations

**Modules:** `resilience4j-framework-common`, `resilience4j-spring6`, `resilience4j-spring-boot3`, `resilience4j-spring-boot4`, `resilience4j-feign`, `resilience4j-micronaut`, `resilience4j-commons-configuration`

**Coupling hotspot:** `resilience4j-framework-common` aggregates all patterns for Spring integration.

### BC-6: Distribution

**Modules:** `resilience4j-all`, `resilience4j-bom`

Composite decorator and BOM — extract last.

## Dependency flow

BC-1 → BC-2 → BC-3 / BC-4 → BC-5 → BC-6
