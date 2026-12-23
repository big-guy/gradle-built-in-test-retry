# Gradle built-in test retry

A Java and JUnit Jupiter example using the Kotlin DSL, Gradle's built-in test
suite model, and Gradle 9.10.0-milestone-3's
[built-in test retry](https://docs.gradle.org/release-nightly/userguide/java_testing.html#sec:test_retry);
no retry plugin is required. The Gradle daemon uses Java 17, which must be
installed locally. 

Run the example:

```shell
./gradlew clean test
```

`flakyGreeting` deliberately fails on its first attempt and passes on retry.
`greetsNormally` passes without being retried. The test task permits one retry
and succeeds if that retry passes; the output shows both attempts. A marker under
`build/retry-demo` simulates the transient failure across test processes and is
reset whenever the test task runs. Use `./gradlew test --rerun` to see the
demonstration again without cleaning.

The HTML test report is available at `build/reports/tests/test/index.html`.

Disable the test retries by commenting out `maxRetries` in `build.gradle.kts`.
