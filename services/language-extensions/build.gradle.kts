plugins { id("java-library"); id("jacoco") }
description = "Resilience4j - language-extensions service (DDD extract)"
tasks.test { useJUnitPlatform(); finalizedBy(tasks.jacocoTestReport) }
