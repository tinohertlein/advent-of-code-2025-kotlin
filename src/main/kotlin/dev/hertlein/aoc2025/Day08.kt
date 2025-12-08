package dev.hertlein.aoc2025

import kotlin.math.pow
import kotlin.math.sqrt

internal class Day08 : Day<Int> {

    override fun part1(inputLines: List<String>, additionalInput: Int): Any {
        return JunctionBoxes.of(inputLines)
            .circuits(additionalInput)
            .map { it.size() }
            .sortedDescending()
            .take(3)
            .reduce { product, factor -> product * factor }
    }

    override fun part2(inputLines: List<String>, additionalInput: Int): Any {
        return JunctionBoxes.of(inputLines)
            .lastBoxesCreatingSingleCircuit()
            .let { it.first.x.toLong() * it.second.x.toLong() }
    }

    data class JunctionBoxes(val boxes: List<Box>) {

        companion object {
            fun of(input: List<String>): JunctionBoxes {
                val boxes = input.map { line ->
                    val (x, y, z) = line.split(",")
                    Box(x.toInt(), y.toInt(), z.toInt())
                }
                return JunctionBoxes(boxes)
            }
        }

        fun circuits(numberOfShortestConnections: Int): MutableSet<Circuit> {
            val distances = calculateDistancesBetweenBoxes()
            val circuits = createInitialCircuits(distances)

            distances
                .sortedBy { it.value }
                .take(numberOfShortestConnections)
                .forEach { distance -> updateCircuits(distance, circuits) }

            return circuits
        }

        fun lastBoxesCreatingSingleCircuit(): Pair<Box, Box> {
            val distances = calculateDistancesBetweenBoxes()
            val circuits = createInitialCircuits(distances)

            distances
                .sortedBy { it.value }
                .forEach { distance ->
                    updateCircuits(distance, circuits)

                    if (circuits.size == 1) {
                        return distance.box1 to distance.box2
                    }
                }
            throw IllegalStateException("No last two boxes found")
        }

        private fun updateCircuits(distance: Distance, circuits: MutableSet<Circuit>) {
            val (box1, box2, _) = distance

            val circuit1 = circuits.first { box1 in it.boxes }
            val circuit2 = circuits.first { box2 in it.boxes }

            if (circuit1 != circuit2) {
                circuits.remove(circuit1)
                circuits.remove(circuit2)
                circuits.add(circuit1 + circuit2)
            }
        }

        private fun calculateDistancesBetweenBoxes(): List<Distance> = boxes
            .flatMap { box1 ->
                val connectableBoxes = boxes.subList(boxes.indexOf(box1) + 1, boxes.size)
                connectableBoxes.map { box2 -> box1.distanceTo(box2) }
            }

        private fun createInitialCircuits(distances: List<Distance>): MutableSet<Circuit> = distances
            .flatMap { listOf(Circuit.of(it.box1), Circuit.of(it.box2)) }
            .toMutableSet()

        data class Distance(val box1: Box, val box2: Box, val value: Double)

        data class Box(val x: Int, val y: Int, val z: Int) {
            fun distanceTo(other: Box) = Distance(this, other, euclidDistanceTo(other))

            private fun euclidDistanceTo(other: Box): Double = sqrt(
                (x - other.x).toDouble().pow(2) +
                        (y - other.y).toDouble().pow(2) +
                        (z - other.z).toDouble().pow(2)
            )
        }

        data class Circuit(val boxes: Set<Box>) {
            companion object {
                fun of(box: Box) = Circuit(mutableSetOf(box))
            }

            fun size() = boxes.size

            operator fun plus(other: Circuit) = Circuit(boxes.union(other.boxes))
        }
    }
}