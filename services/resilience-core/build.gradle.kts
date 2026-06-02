plugins { id("java-library"); id("jacoco") }
description = "Resilience4j - resilience-core service (DDD extract)"
tasks.test { useJUnitPlatform(); finalizedBy(tasks.jacocoTestReport) }
