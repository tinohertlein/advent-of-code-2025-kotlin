package dev.hertlein.aoc2025

interface Day<T> {
    fun part1(inputLines: List<String>, additionalInput: T): Any

    fun part2(inputLines: List<String>, additionalInput: T): Any

    companion object {
        val EMPTY: Void? = null
    }
}
