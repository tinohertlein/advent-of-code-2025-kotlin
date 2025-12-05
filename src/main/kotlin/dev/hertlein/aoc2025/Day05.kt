package dev.hertlein.aoc2025

import kotlin.math.max

typealias Ingredient = Long
typealias FreshIngredientRange = LongRange

internal class Day05 : Day<Void?> {

    override fun part1(inputLines: List<String>, additionalInput: Void?): Any {
        return IngredientDatabase.of(inputLines).availableFreshIngredients().count()
    }

    override fun part2(inputLines: List<String>, additionalInput: Void?): Any {
        return IngredientDatabase.of(inputLines).numberOfAllFreshIngredients()
    }

    data class IngredientDatabase(val fresh: List<FreshIngredientRange>, val available: List<Ingredient> = emptyList()) {
        companion object {
            fun of(input: List<String>): IngredientDatabase {
                val fresh = input
                    .takeWhile { it.isNotEmpty() }
                    .map { line ->
                        val (start, end) = line.split("-")
                        FreshIngredientRange(start.toLong(), end.toLong())
                    }

                val available = input
                    .dropWhile { it.isNotEmpty() }
                    .drop(1)
                    .map { it.toLong() }

                return IngredientDatabase(fresh, available)
            }
        }

        fun availableFreshIngredients(): List<Ingredient> {
            return available.filter { ingredient -> fresh.any { ingredient in it } }
        }

        fun numberOfAllFreshIngredients(): Long {
            var index = 0L
            var sum = 0L
            fresh.sortedBy { it.first }
                .forEach { range ->
                    if (index <= range.last) {
                        sum += range.last - max(range.first, index) + 1
                        index = range.last + 1
                    }
                }
            return sum
        }
    }
}
