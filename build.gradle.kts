plugins {
    java
}

repositories {
    mavenCentral()
}

testing {
    suites {
        named<JvmTestSuite>("test") {
            useJUnitJupiter("5.13.4")
        }
    }
}

tasks.test {
    retry {
        maxRetries = 1
    }

    val marker = layout.buildDirectory.file("retry-demo/first-attempt").get().asFile
    systemProperty("retryDemo.marker", marker.absolutePath)
    doFirst {
        check(marker.delete() || !marker.exists()) {
            "Could not delete retry demo marker: $marker"
        }
    }

    testLogging {
        events("passed", "failed")
    }
}
