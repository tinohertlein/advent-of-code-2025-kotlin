package dev.hertlein.aoc2025


internal class Day06 : Day<Void?> {

    override fun part1(inputLines: List<String>, additionalInput: Void?): Any {
        return Worksheet.of(inputLines).solveProblems()
    }

    override fun part2(inputLines: List<String>, additionalInput: Void?): Any {
        return Worksheet.ofInCephalopodMath(inputLines).solveProblems()
    }

    data class Worksheet(val problems: List<Problem>) {

        companion object {
            fun of(input: List<String>): Worksheet {
                val splitPattern = "(\\s)+".toRegex()
                val problems = createProblems(input)

                val rowsSize = input.size - 1
                val columnsSize = input.first().trim().split(splitPattern).size

                for (x in 0 until rowsSize) {
                    for (y in 0 until columnsSize) {
                        val number = input[x].trim().split(splitPattern).elementAt(y).toInt()
                        problems[y].numbers.add(number)
                    }
                }
                return Worksheet(problems)
            }

            fun ofInCephalopodMath(input: List<String>): Worksheet {
                val problems = createProblems(input)
                val transposedInput = transpose(input.dropLast(1))

                var problemIndex = 0
                transposedInput.forEach { line ->
                    if (line.isBlank()) {
                        problemIndex++
                    } else {
                        problems[problemIndex].numbers.add(line.trim().toInt())
                    }
                }
                return Worksheet(problems)
            }

            private fun createProblems(input: List<String>): List<Problem> {
                return input
                    .last()
                    .split("(\\s)+".toRegex())
                    .filter { it.isNotBlank() }
                    .map { Operator.of(it) }
                    .map { Problem(it) }
            }

            private fun transpose(input: List<String>): List<String> {
                return input.first().indices
                    .map { column ->
                        input.indices
                            .map { row -> input[row][column] }
                            .joinToString("")
                    }
            }
        }

        fun solveProblems(): Long = problems.sumOf { it.solve() }

        data class Problem(var operator: Operator, val numbers: MutableList<Int> = mutableListOf()) {

            fun solve(): Long = operator.apply(numbers)
        }

        enum class Operator {
            ADD {
                override fun apply(numbers: MutableList<Int>) =
                    numbers.sum().toLong()
            },
            MULTIPLY {
                override fun apply(numbers: MutableList<Int>) =
                    numbers.fold(1L) { product, factor -> product * factor.toLong() }
            };

            abstract fun apply(numbers: MutableList<Int>): Long

            companion object {
                fun of(input: String) = when (input) {
                    "+" -> ADD
                    "*" -> MULTIPLY
                    else -> throw IllegalArgumentException("Unknown operator: '$input'")
                }
            }
        }
    }
}
