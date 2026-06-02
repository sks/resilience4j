plugins { id("java-library"); id("jacoco") }
description = "Resilience4j - reactive-adapters service (DDD extract)"
tasks.test { useJUnitPlatform(); finalizedBy(tasks.jacocoTestReport) }
