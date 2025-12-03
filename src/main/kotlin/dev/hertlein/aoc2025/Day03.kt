package dev.hertlein.aoc2025

typealias Batteries = String

internal class Day03 : Day<Void?> {

    override fun part1(inputLines: List<String>, additionalInput: Void?): Any {
        return Banks.of(inputLines).maxJoltages(2).sumOf { it.toInt() }
    }

    override fun part2(inputLines: List<String>, additionalInput: Void?): Any {
        return Banks.of(inputLines).maxJoltages(12).sumOf { it.toLong() }
    }

    data class Banks(val banks: List<Bank>) {
        companion object {
            fun of(input: List<String>): Banks {
                return Banks(input.map { Bank.of(it) })
            }
        }

        fun maxJoltages(numberOfBatteries: Int): List<String> = banks.map { bank -> bank.maxJoltage(numberOfBatteriesToFind = numberOfBatteries) }

        data class Bank(val batteries: Batteries) {
            companion object {
                fun of(input: String): Bank {
                    return Bank(input)
                }
            }

            fun maxJoltage(batteries: Batteries = this@Bank.batteries, numberOfBatteriesToFind: Int): String {
                if (numberOfBatteriesToFind == 0) return ""
                val maxLabel = batteries.dropLast(numberOfBatteriesToFind - 1).max()
                return maxLabel + maxJoltage(batteries.drop(batteries.indexOf(maxLabel) + 1), numberOfBatteriesToFind - 1)
            }
        }
    }
}
