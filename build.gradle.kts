import java.nio.file.Files
import org.gradle.api.plugins.jvm.JvmTestSuite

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
        Files.deleteIfExists(marker.toPath())
    }

    testLogging {
        events("passed", "failed")
    }
}
