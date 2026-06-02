plugins { id("java-library"); id("jacoco") }
description = "Resilience4j - timelimiter service (DDD extract)"
tasks.test { useJUnitPlatform(); finalizedBy(tasks.jacocoTestReport) }
