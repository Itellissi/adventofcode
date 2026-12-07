package com.ite.aoc.y2026

import com.ite.aoc.AocDay
import com.ite.aoc.mapLines

typealias Day04Input = List<String>

class Day04 : AocDay<Day04Input>(
    day = 4,
    year = 2026,
) {

    override fun part1(entries: Day04Input): Number {
        return entries.sumOf { countMinInstructions(it) }
    }

    private fun countMinInstructions(entry: String): Int {
        for (l in 1..entry.lastIndex) {
            var valid = true
            outer@ for (i in 0..<l) {
                var c = entry[i]
                for (j in (i + l)..entry.lastIndex step l) {
                    if (c == '?') c = entry[j]
                    else if (entry[j] != c && entry[j] != '?') {
                        valid = false
                        break@outer
                    }
                }
            }
            if (valid) return l
        }
        return entry.length
    }

    override fun part2(entries: Day04Input): Number {
        return part1(listOf(entries.joinToString("")))
    }

    override fun convert(file: String): Day04Input = file.mapLines { _, l -> l }
}

fun main() {
    Day04().solve()
}