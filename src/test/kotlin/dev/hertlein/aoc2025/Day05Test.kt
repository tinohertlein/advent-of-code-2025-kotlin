package dev.hertlein.aoc2025

import dev.hertlein.aoc2025.lib.InputReader
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test


@DisplayName("Day05")
internal class Day05Test {
    private val day = Day05()

    @Nested
    internal inner class Units {

        @Nested
        internal inner class IngredientDatabase {

            @Nested
            internal inner class Of {

                @Test
                fun `should create database`() {
                    assertThat(Day05.IngredientDatabase.of(listOf("3-5", "", "1"))).isEqualTo(
                        Day05.IngredientDatabase(
                            listOf(LongRange(3, 5)),
                            listOf(1)
                        )
                    )
                }
            }

            @Nested
            internal inner class NumberOfAllFreshIngredients {

                @Test
                fun `should count with non overlapping ranges`() {
                    val database = Day05.IngredientDatabase(listOf(FreshIngredientRange(16, 20), FreshIngredientRange(10, 14)))

                    assertThat(database.numberOfAllFreshIngredients()).isEqualTo(10L)
                }

                @Test
                fun `should count with overlapping ranges`() {
                    val database = Day05.IngredientDatabase(listOf(FreshIngredientRange(12, 18), FreshIngredientRange(10, 14)))

                    assertThat(database.numberOfAllFreshIngredients()).isEqualTo(9L)
                }
            }
        }
    }

    @Nested
    internal inner class Part1 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part1(InputReader.readSampleInputFor(day), Day.EMPTY)).isEqualTo(3)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part1(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(775)
        }
    }

    @Nested
    internal inner class Part2 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part2(InputReader.readSampleInputFor(day), Day.EMPTY)).isEqualTo(14L)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part2(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(350684792662845L)
        }
    }
}
