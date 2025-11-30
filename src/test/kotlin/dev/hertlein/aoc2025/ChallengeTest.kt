package dev.hertlein.aoc2025

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.condition.DisabledIfEnvironmentVariable

/**
 * All input files `(src/test/resources/ *-challenge.txt)` are excluded from the repository with `.gitignore` –
 * they should not be posted publicly, as [Eric Wastl requested for](https://twitter.com/ericwastl/status/1465805354214830081).
 *
 *
 * As a consequence, challenge tests are disabled in public CI/CD environments like GitHub Actions by setting env variable below to `true`
 */
@Target(AnnotationTarget.FUNCTION, AnnotationTarget.PROPERTY_GETTER, AnnotationTarget.PROPERTY_SETTER)
@Retention(AnnotationRetention.RUNTIME)
@Test
@DisabledIfEnvironmentVariable(named = "DISABLE_TESTS_FOR_CHALLENGES", matches = "true")
annotation class ChallengeTest 
