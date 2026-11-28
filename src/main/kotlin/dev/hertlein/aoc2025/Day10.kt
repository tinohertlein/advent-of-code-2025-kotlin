package dev.hertlein.aoc2025

internal class Day10 : Day<Void?> {

    override fun part1(inputLines: List<String>, additionalInput: Void?): Any {
        return Factory.of(inputLines).sumOfMinButtonPresses()
    }

    override fun part2(inputLines: List<String>, additionalInput: Void?): Any {
        return Factory.of(inputLines).sumOfMinButtonPressesForJoltages()
    }

    data class Factory(val machines: List<Machine>) {

        companion object {
            fun of(input: List<String>): Factory {
                return Factory(input.map { Machine.of(it) })
            }
        }

        fun sumOfMinButtonPresses(): Int {
            return machines.sumOf { it.minButtonPresses() }
        }

        fun sumOfMinButtonPressesForJoltages(): Int {
            return machines.sumOf { it.minButtonPressesForJoltages() }
        }

        data class Machine(val finalLights: Lights, val buttons: List<Button>, val joltages: List<Int>) {
            companion object {

                private val lightsPattern = "\\[([.#]+)]".toRegex()
                private val buttonPattern = "\\((\\d,?)+\\)".toRegex()
                private val joltagesPattern = "\\{([\\d,]+)}".toRegex()

                fun of(line: String): Machine {
                    val lights = lightsPattern.find(line)
                        ?.groupValues
                        ?.get(1)!!
                    val buttons = buttonPattern.findAll(line)
                        .map { Button.of(it.groupValues[0]) }
                        .toList()
                    val joltages = joltagesPattern.find(line)
                        ?.groupValues
                        ?.get(1)!!
                        .split(",")
                        .map { it.toInt() }

                    return Machine(Lights.of(lights), buttons, joltages)
                }
            }

            fun minButtonPresses(): Int {
                var numberOfButtonPresses = 1
                val singleButtonPresses = buttons.map { listOf(it) }.asSequence()

                while (true) {
                    val permutations = buttonPermutationsOf(numberOfButtonPresses, singleButtonPresses)
                    permutations.forEach { combination ->
                        var currentLights = finalLights.allOff()
                        combination.forEach { button ->
                            currentLights = button.press(currentLights)
                            if (currentLights == finalLights) {
                                return numberOfButtonPresses
                            }
                        }
                    }
                    numberOfButtonPresses++
                }
            }

            /**
             * Pressing a button twice does not change the parity of any counter. So the buttons pressed an odd
             * number of times must produce the parity of the target joltages. After pressing them once, all
             * remaining joltages are even and can be halved: each press in the halved problem counts twice.
             */
            fun minButtonPressesForJoltages(): Int {
                val combinationsByParity = singlePressCombinations().groupBy { it.parity() }
                val cache = mutableMapOf<List<Int>, Int?>()

                fun minPresses(targets: List<Int>): Int? {
                    if (targets.all { it == 0 }) return 0
                    if (targets in cache) return cache[targets]

                    val parity = Lights(targets.map { it % 2 == 1 })
                    val result = combinationsByParity[parity].orEmpty()
                        .mapNotNull { combination ->
                            val remaining = targets.zip(combination.increments) { target, increment -> target - increment }
                            if (remaining.any { it < 0 }) {
                                null
                            } else {
                                minPresses(remaining.map { it / 2 })?.let { combination.presses + 2 * it }
                            }
                        }
                        .minOrNull()

                    cache[targets] = result
                    return result
                }

                return minPresses(joltages) ?: error("No solution for machine $this")
            }

            private fun singlePressCombinations(): List<PressCombination> {
                return (0 until (1 shl buttons.size)).map { mask ->
                    val increments = IntArray(joltages.size)
                    buttons.forEachIndexed { index, button ->
                        if (mask and (1 shl index) != 0) {
                            button.togglePositions.forEach { increments[it]++ }
                        }
                    }
                    PressCombination(Integer.bitCount(mask), increments.toList())
                }
            }

            private fun buttonPermutationsOf(size: Int, permutations: Sequence<List<Button>>): Sequence<List<Button>> {
                if (size == 1) {
                    return permutations
                } else {
                    val next = permutations.flatMap { permutation ->
                        buttons.map { button -> permutation + button }
                    }
                    return buttonPermutationsOf(size - 1, next)
                }
            }
        }

        data class PressCombination(val presses: Int, val increments: List<Int>) {
            fun parity() = Lights(increments.map { it % 2 == 1 })
        }

        data class Lights(val toggles: List<Boolean>) {

            companion object {
                const val ON = '#'

                fun of(input: String): Lights {
                    return Lights(input.map { it == ON })
                }
            }

            fun allOff() = Lights(List(toggles.size) { false })
        }

        data class Button(val togglePositions: List<Int>) {
            companion object {
                fun of(value: String): Button {
                    return Button(value.substring(1, value.length - 1).split(",").map { it.toInt() })
                }
            }

            fun press(lights: Lights): Lights {
                val lightsAfterPress = lights
                    .toggles
                    .mapIndexed { index, toggle -> if (togglePositions.contains(index)) !toggle else toggle }
                return Lights(lightsAfterPress)
            }
        }
    }
}
