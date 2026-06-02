# Monorepo Split Analysis — sks/resilience4j

## Overview
This document outlines the analysis and strategy for splitting the `sks/resilience4j` monorepo into independently deployable services and library artifacts.

## Bounded Contexts
Based on the boundary scan, the repository is divided into 5 bounded contexts:

1.  **Fault Tolerance Kernel (BC-1)**: Core primitives (Circuit Breaker, Rate Limiter, etc.). **Action: DO NOT EXTRACT**. Remains a library.
2.  **Observability (BC-2)**: Metrics and Micrometer integrations. **Action: EXTRACT WITH CARE**.
3.  **Framework Integration (BC-3)**: Spring Boot and Micronaut adapters. **Action: PHASED EXTRACTION**.
4.  **Reactive Integration (BC-4)**: Reactor, RxJava, and Kotlin extensions. **Action: EXTRACT FIRST**.
5.  **Third-Party Adapters (BC-5)**: Feign and Vavr integrations. **Action: EXTRACT COMMUNITY-OWNED**.

## Key Findings
- **High Test Confidence**: 0.85 score. 0 packages without tests.
- **Critical Coupling**: `resilience4j-core` has 22+ inbound edges, making it a "Shared Kernel".
- **Recommended First Move**: BC-4 (Reactive Integration) has the lowest coupling and is the best candidate for initial extraction.

## Split Strategy
We recommend the **Strangler Fig + Contract-First** approach.
- Establish a green test baseline before extraction.
- Define SPI contracts for highly coupled boundaries (e.g., Observability).
- Extract leaf adapters first to minimize disruption.

See `migration-phases.md` for the detailed execution plan.
