package dev.hertlein.aoc2025

import dev.hertlein.aoc2025.Day10.Factory.Button
import dev.hertlein.aoc2025.lib.InputReader
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test


@DisplayName("Day10")
internal class Day10Test {
    private val day = Day10()

    @Nested
    internal inner class Units {

        @Nested
        internal inner class Machine {

            @Nested
            internal inner class Of {

                @Test
                fun `should create machine`() {
                    val actual = Day10.Factory.Machine.of("[.##.] (3) (1,3) (2) (2,3) (0,2) (0,1) {3,5,4,7}")

                    assertThat(actual).isEqualTo(
                        Day10.Factory.Machine(
                            Day10.Factory.Lights(listOf(false, true, true, false)),
                            listOf(
                                Button(listOf(3)),
                                Button(listOf(1, 3)),
                                Button(listOf(2)),
                                Button(listOf(2, 3)),
                                Button(listOf(0, 2)),
                                Button(listOf(0, 1)),
                            ),
                            listOf(3, 5, 4, 7)
                        )
                    )
                }
            }

            @Nested
            internal inner class MinButtonPresses {
                @Test
                fun `should calculate min button presses for sample 1`() {
                    val machine = Day10.Factory.Machine.of("[.##.] (3) (1,3) (2) (2,3) (0,2) (0,1) {3,5,4,7}")

                    val actual = machine.minButtonPresses()

                    assertThat(actual).isEqualTo(2)
                }

                @Test
                fun `should calculate min button presses for sample 2`() {
                    val machine = Day10.Factory.Machine.of("[...#.] (0,2,3,4) (2,3) (0,4) (0,1,2) (1,2,3,4) {7,5,12,7,2}")

                    val actual = machine.minButtonPresses()

                    assertThat(actual).isEqualTo(3)
                }

                @Test
                fun `should calculate min button presses for sample 3`() {
                    val machine = Day10.Factory.Machine.of("[.###.#] (0,1,2,3,4) (0,3,4) (0,1,2,4,5) (1,2) {10,11,11,5,10,5}")

                    val actual = machine.minButtonPresses()

                    assertThat(actual).isEqualTo(2)
                }
            }
        }

        @Nested
        internal inner class MinButtonPressesForJoltages {
            @Test
            fun `should calculate min button presses for sample 1`() {
                val machine = Day10.Factory.Machine.of("[.##.] (3) (1,3) (2) (2,3) (0,2) (0,1) {3,5,4,7}")

                assertThat(machine.minButtonPressesForJoltages()).isEqualTo(10)
            }

            @Test
            fun `should calculate min button presses for sample 2`() {
                val machine = Day10.Factory.Machine.of("[...#.] (0,2,3,4) (2,3) (0,4) (0,1,2) (1,2,3,4) {7,5,12,7,2}")

                assertThat(machine.minButtonPressesForJoltages()).isEqualTo(12)
            }

            @Test
            fun `should calculate min button presses for sample 3`() {
                val machine = Day10.Factory.Machine.of("[.###.#] (0,1,2,3,4) (0,3,4) (0,1,2,4,5) (1,2) {10,11,11,5,10,5}")

                assertThat(machine.minButtonPressesForJoltages()).isEqualTo(11)
            }
        }

        @Nested
        internal inner class Button {

            @Nested
            internal inner class Press {

                @Test
                fun `should toggle lights`() {
                    val button = Button(listOf(1, 3))

                    val actual = button.press(Day10.Factory.Lights(listOf(false, true, true, false)))

                    assertThat(actual.toggles).containsExactly(false, false, true, true)
                }
            }
        }
    }

    @Nested
    internal inner class Part1 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part1(InputReader.readSampleInputFor(day), Day.EMPTY)).isEqualTo(7)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part1(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(500)
        }
    }

    @Nested
    internal inner class Part2 {
        @Test
        fun sampleShouldBeSolved() {
            assertThat(day.part2(InputReader.readSampleInputFor(day), Day.EMPTY)).isEqualTo(33)
        }

        @ChallengeTest
        fun challengeShouldBeSolved() {
            assertThat(day.part2(InputReader.readChallengeInputFor(day), Day.EMPTY)).isEqualTo(19763)
        }
    }
}
