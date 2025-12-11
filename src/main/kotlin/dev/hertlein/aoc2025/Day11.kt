package dev.hertlein.aoc2025

typealias Device = String

internal class Day11 : Day<Void?> {

    override fun part1(inputLines: List<String>, additionalInput: Void?): Any {
        return Rack.of(inputLines).countPathsToOut()
    }

    override fun part2(inputLines: List<String>, additionalInput: Void?): Any {
        return Rack.of(inputLines).countPathsToOutViaDACAndFTT()
    }

    data class Rack(val devices: Map<Device, List<Device>>) {
        companion object {
            fun of(inputLines: List<String>): Rack {
                return Rack(
                    inputLines.associate { line ->
                        val deviceName = line.substringBefore(": ")
                        val outputs = line.substringAfter(": ").split(" ")
                        deviceName to outputs
                    })
            }
        }

        fun countPathsToOut() = countPaths("you", "out")

        fun countPathsToOutViaDACAndFTT() =
            (countPaths("svr", "dac") * countPaths("dac", "fft") * countPaths("fft", "out")) +
                    (countPaths("svr", "fft") * countPaths("fft", "dac") * countPaths("dac", "out"))

        private fun countPaths(source: Device, target: Device, cache: MutableMap<Device, Long> = mutableMapOf()): Long {
            return if (source == target) {
                1
            } else {
                if (cache.containsKey(source)) {
                    cache[source]!!
                } else {
                    devices[source]
                        ?.sumOf { next -> countPaths(next, target, cache) }
                        .also { cache[source] = it ?: 0 } ?: 0L
                }
            }
        }
    }
}
