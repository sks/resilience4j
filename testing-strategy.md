# Testing Strategy: Resilience4j Split

## 1. Baseline Verification
- Run existing Gradle tests on the monorepo to establish a "green" state.
- Document current coverage and test results.

## 2. Unit Testing
- Each extracted service must maintain at least 85% unit test coverage.
- Use JUnit 5 and Mockito for component-level isolation.
- Fast feedback loop: Unit tests must run in < 2 minutes per service.

## 3. Integration Testing
- Framework-specific tests (Spring Test, Micronaut Test) for integration services.
- Contract testing (Pact) between core and pattern-specific services.

## 4. Regression Testing
- Cross-module tests to ensure `resilience4j-all` functionality remains intact.
- Verify compatibility with major supported frameworks (Spring Boot 2/3).

## 5. Confidence Gates
- Every PR must pass all unit and integration tests.
- Static analysis (Checkstyle, SpotBugs) must pass.
- No decrease in code coverage allowed.
