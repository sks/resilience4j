plugins { id("java-library"); id("jacoco") }
description = "Resilience4j - spring-integration service (DDD extract)"
tasks.test { useJUnitPlatform(); finalizedBy(tasks.jacocoTestReport) }
