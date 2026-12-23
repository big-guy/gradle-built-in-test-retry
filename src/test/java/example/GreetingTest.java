package example;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class GreetingTest {
    @Test
    void greetsNormally() {
        assertEquals("Hello, Gradle!", Greeting.greet("Gradle"));
    }

    @Test
    void flakyGreeting() throws Exception {
        Path marker = Path.of(System.getProperty("retryDemo.marker"));
        Files.createDirectories(marker.getParent());
        boolean firstAttempt = Files.notExists(marker);
        if (firstAttempt) {
            Files.createFile(marker);
        }

        assertFalse(firstAttempt, "Simulated transient failure on the first attempt");
        assertEquals("Hello, Gradle!", Greeting.greet("Gradle"));
    }
}
