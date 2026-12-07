package com.ite.aoc.y2026

import com.ite.aoc.AocDay
import com.ite.aoc.mapLines

typealias Day02Input = List<Char>

class Day02 : AocDay<Day02Input>(
    day = 2,
    year = 2026,
) {

    val sequence = mapOf(
        'r' to 7,
        'o' to 2,
        'y' to 3,
        'g' to 4,
        'b' to 5,
        'v' to 6
    )

    override fun part1(entries: Day02Input): Number {
        var current = 1
        var dist = 0
        for (c in entries) {
            val next = sequence[c]!!
            dist += if (next > current) next - current else 6 + next - current
            current = next
        }
        return dist
    }

    override fun part2(entries: Day02Input): Number {
        val sorted = entries.sortedByDescending { sequence[it]!! }
        return part1(sorted)
    }

    override fun convert(file: String): Day02Input =
        file.mapLines { _, l -> l }
            .first()
            .toCharArray()
            .toList()
}

fun main() {
    Day02().solve()
}