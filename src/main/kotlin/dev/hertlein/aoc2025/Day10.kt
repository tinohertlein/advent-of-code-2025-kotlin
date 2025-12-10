package dev.hertlein.aoc2025

internal class Day10 : Day<Void?> {

    override fun part1(inputLines: List<String>, additionalInput: Void?): Any {
        return Factory.of(inputLines).sumOfMinButtonPresses()
    }

    override fun part2(inputLines: List<String>, additionalInput: Void?): Any {
        return 0L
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

        data class Machine(val finalLights: Lights, val buttons: List<Button>) {
            companion object {

                private val lightsPattern = "\\[([.#]+)]".toRegex()
                private val buttonPattern = "\\((\\d,?)+\\)".toRegex()

                fun of(line: String): Machine {
                    val lights = lightsPattern.find(line)
                        ?.groupValues
                        ?.get(1)!!
                    val buttons = buttonPattern.findAll(line)
                        .map { Button.of(it.groupValues[0]) }
                        .toList()

                    return Machine(Lights.of(lights), buttons)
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
