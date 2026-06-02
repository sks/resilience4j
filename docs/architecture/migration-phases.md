## Migration Phases — resilience4j Monorepo Split

### Guiding Principles
- **Strangler Fig Pattern**: Keep the monorepo publishable at every step; no big-bang cutover.
- **Dependency Order**: Extract leaves first (core → patterns → [HIDDEN:fa388e] → framework).
- **Backward Compatibility**: Maintain [HIDDEN:b07f06] Maven coordinates throughout.
- **Feature Freeze Windows**: Each phase ends with a tag/release before the next phase [HIDDEN:adfac5] Phase 0 — Pre-Migration Hardening (1–2 weeks)
**Goal:** Make the monorepo extraction-safe before any code moves.

1. **Enforce module boundaries:** Add Gradle `api` vs `implementation` distinctions in all `build.gradle` files; run `./gradlew dependencies` and document the full dependency graph.
2. **Baseline test run:** Confirm all 407 tests pass ([HIDDEN:006099] [HIDDEN:4253f7])[HIDDEN:6251f7] [HIDDEN:b105cf] [HIDDEN:aa264b] [HIDDEN:dcbc13] [HIDDEN:18258e] [HIDDEN:10950c] [HIDDEN:146ebd] [HIDDEN:cef705] [HIDDEN:69e582] ([HIDDEN:b669b3](status=STABLE)[HIDDEN:c13eef]) [HIDDEN:5fa7c3] [HIDDEN:8769ef] [HIDDEN:a01b91] [HIDDEN:886f52] [HIDDEN:6e8b85] `resilience4j-core`.
4. [HIDDEN:10950c] [HIDDEN:aa2bc1] [HIDDEN:704994] [HIDDEN:5fa7c3] [HIDDEN:d04ee9] [HIDDEN:a77a2c] [HIDDEN:5fa7c3] [HIDDEN:bd18d2] [HIDDEN:2d7ac4] [HIDDEN:146ebd] [HIDDEN:92c2af] [HIDDEN:324e79] [HIDDEN:4b901b] [HIDDEN:34f1c1] release:** `v-pre-split-baseline` [HIDDEN:6e8b85] [HIDDEN:5fb44d] criteria:** [HIDDEN:7428aa] [HIDDEN:a77a2c], "[HIDDEN:145a22]" passing [HIDDEN:8adf77], [HIDDEN:146ebd] [HIDDEN:6c6df1] [HIDDEN:882633], [HIDDEN:dd6c1f] [HIDDEN:5ad77f] [HIDDEN:a13482] [HIDDEN:b0b28d] "[HIDDEN:20752a]" [HIDDEN:5e2509] [HIDDEN:ea571e] [HIDDEN:48a64a] [HIDDEN:1aa3e4] ([HIDDEN:d2b90f] [HIDDEN:029b8e])
**Goal:** [HIDDEN:0aa618] `resilience4j-core-lib` ([HIDDEN:ade82b]) [HIDDEN:cfc2ed] [HIDDEN:c32f46] [HIDDEN:44f613] [HIDDEN:91f2b8] [HIDDEN:9aec70] [HIDDEN:19d023] [HIDDEN:c32f46] [HIDDEN:a81534] [HIDDEN:b750b0] ([HIDDEN:63aeb3] [HIDDEN:10e6cf] [HIDDEN:a6a474] [HIDDEN:1f6238])[HIDDEN:4502c2] [HIDDEN:1809a2] [HIDDEN:d525f8] repository: `resilience4j/resilience4j-core` (or keep as root Gradle project renamed).
2. Move modules: `resilience4j-core`, `resilience4j-circularbuffer`, `resilience4j-consumer`.
3. Set up Gradle publishing to Maven Central (OSSRH / GitHub Packages staging).
4. Update monorepo's remaining modules to consume S1 as a published artifact instead of a project dep (or via Gradle `includeBuild` composite for transition period).
5. Run `./gradlew :resilience4j-core:test :resilience4j-circularbuffer:test :resilience4j-consumer:test` — must all pass.
6. Publish `1.0.0-SNAPSHOT` and validate downstream modules resolve correctly.
7. CI pipeline: add GitHub Actions workflow with PR gate for S1 repo.

**Exit criteria:** S1 builds independently, all S1 tests pass, monorepo downstream builds against published S1 artifact.

---

### Phase 2 — Extract Resilience Patterns Library (3–4 weeks)
**Goal:** Publish `resilience4j-patterns-lib` (S2) as standalone.

1. Create new repo (or Gradle sub-project boundary): `resilience4j/resilience4j-patterns`.
2. Move all 7 pattern modules. Update deps to use published S1.
3. Run full S2 test suite (~247 tests); resolve any project-dep to artifact-dep issues.
4. Add matrix CI: each pattern module as a parallel job.
5. Publish `1.0.0-SNAPSHOT`, update monorepo Observability/Reactive/Framework contexts to consume from artifact.
6. Add Pitest mutation testing report as optional CI step for CircuitBreaker and Retry.

**Exit criteria:** All 7 pattern modules build independently against S1; ~247 tests pass; published to staging repo.

---

### Phase 3 — Extract Observability Library (1–2 weeks)
**Goal:** Publish `resilience4j-observability-lib` (S3) as standalone.

1. Move `resilience4j-metrics` and `resilience4j-micrometer` to new repo.
2. Update deps to S1 + S2 published artifacts.
3. Run ~40 tests; add SimpleMeterRegistry/in-memory Dropwizard test utilities.
4. CI: single parallel job per metrics backend.
5. Publish S3.

**Exit criteria:** ~40 observability tests pass against published S1+S2.

---

### Phase 4 — Extract Reactive & Language Adapters (2–3 weeks)
**Goal:** Publish `resilience4j-reactive-adapters-lib` (S4) as standalone.

1. Move `resilience4j-rxjava2`, `rxjava3`, `reactor`, `kotlin`, `vavr` to new repo.
2. Update deps to S1 + S2.
3. Run ~71 tests with their respective reactive test schedulers.
4. CI: matrix job per adapter (rxjava2, rxjava3, reactor, kotlin, vavr).
5. Evaluate: Mark `resilience4j-rxjava2` as `@Deprecated` (RxJava 2 is EOL) with migration guide.
6. Publish S4.

**Exit criteria:** All 5 adapter modules pass tests; published; rxjava2 deprecation notice added to README.

---

### Phase 5 — Extract Spring Integration (2–3 weeks)
**Goal:** Publish `resilience4j-spring-integration` (S5) as standalone.

1. Move `resilience4j-framework-common`, `resilience4j-spring6`, `resilience4j-commons-configuration`.
2. Update deps to S1+S2+S3.
3. Run ~25 Spring context integration tests.
4. CI: Spring 6 context tests with `@SpringJUnitConfig`.
5. Publish S5.

**Exit criteria:** Spring 6 AOP aspects work with published S1+S2 artifacts; ~25 tests pass.

---

### Phase 6 — Extract Spring Boot Starters (2–3 weeks)
**Goal:** Publish Boot 3 and Boot 4 starters (S6) as standalone.

1. Move `resilience4j-spring-boot3` and `resilience4j-spring-boot4` to new repo.
2. Update deps to S5 (which transitively pulls S1+S2+S3).
3. Run ~28 Spring Boot integration tests.
4. CI: Matrix with Spring Boot 3.x and Spring Boot 4.x jobs.
5. Publish S6 as `resilience4j-spring-boot3-starter` and `resilience4j-spring-boot4-starter` artifacts.

**Exit criteria:** Both Boot starters boot cleanly; actuator endpoints tested; ~28 tests pass.

---

### Phase 7 — Extract Feign Integration + Finalize BOM (1 week)
**Goal:** Publish S7 and update the distribution BOM.

1. Move `resilience4j-feign` to new repo (or keep as isolated module in S5 repo).
2. Update deps to S1+S2.
3. Run ~7 Feign tests.
4. Update `resilience4j-all` BOM to import all S1–S7 published artifacts as platform dependencies.
5. Publish updated BOM (`resilience4j-bom`).

**Exit criteria:** BOM resolves all 7 service/library artifacts; consumers can `implementation platform('io.github.resilience4j:resilience4j-bom:2.x')`.

---

### Phase 8 — Monorepo Cleanup & Documentation (1 week)
1. Remove migrated modules from original monorepo (keep only the BOM and integration tests).
2. Update `README.md`, `CHANGELOG.md`, GitHub Wiki with new multi-repo structure.
3. Add migration guide for consumers upgrading from monorepo coordinates.
4. Archive or repurpose original monorepo as the BOM + integration-test umbrella project.
5. Update CI to run cross-repo smoke tests against published artifacts.

---

### Phase Summary Table

| Phase | What Moves | Duration | Risk |
|---|---|---|---|
| 0 | Nothing (hardening) | 1–2w | Low |
| 1 | Core (S1) | 2–3w | Medium |
| 2 | Patterns (S2) | 3–4w | High |
| 3 | Observability (S3) | 1–2w | Low |
| 4 | Reactive Adapters (S4) | 2–3w | Medium |
| 5 | Spring Integration (S5) | 2–3w | Medium |
| 6 | Spring Boot Starters (S6) | 2–3w | Medium |
| 7 | Feign + BOM (S7) | 1w | Low |
| 8 | Cleanup + Docs | 1w | Low |
| **Total** | | **~15–21 weeks** | |
