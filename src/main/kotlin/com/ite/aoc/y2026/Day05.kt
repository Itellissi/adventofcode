package com.ite.aoc.y2026

import com.ite.aoc.AocDay
import com.ite.aoc.mapLines

typealias Day05Input = List<Pair<String, (Int) -> Int>>

class Day05 : AocDay<Day05Input>(
    day = 5,
    year = 2026,
) {

    val instructionRegex = "\\[(bksp|oct|[*/]{0,1}\\d+(->){0,1}\\d*)]".toRegex()
    val swapRegex = "(\\d+)->(\\d+)".toRegex()

    val bkspFunction = { s: Int -> s / 10 }
    val octFunction = { s: Int -> s.toString(8).toInt() }

    override fun part1(entries: Day05Input): Number {
        val numbersSet = mutableSetOf<Int>()
        entries.forEach { pi ->
            val currI = pi.second.invoke(0)
            entries.forEach { pj ->
                val currJ = pj.second.invoke(currI)
                entries.forEach { pk ->
                    val currK = pk.second.invoke(currJ)
                    numbersSet += currK
                }
            }
        }
        return numbersSet.sumOf { it }
    }

    override fun part2(entries: Day05Input): Number {
        return mutableSetOf<Int>()
            .also { recursive(0, entries, it) }
            .sumOf { it }
    }

    fun recursive(curr: Int, entries: Day05Input, numbers: MutableSet<Int>) {
        if (curr > 9999) return
        numbers += curr
        entries.forEach { pi ->
            val next = pi.second.invoke(curr)
            if (!numbers.contains(next)) recursive(next, entries, numbers)
        }
    }

    override fun convert(file: String): Day05Input = file.mapLines { _, l -> l }
        .first()
        .let { instructionRegex.findAll(it).toList() }
        .map { it.groupValues[1] }
        .map { v ->
            v to when {
                v.startsWith("/") -> { s: Int -> s / v.substring(1).toInt() }
                v.startsWith("*") -> { s: Int -> s * v.substring(1).toInt() }
                v == ("bksp") -> bkspFunction
                v == ("oct") -> octFunction
                v.matches(swapRegex) -> swapRegex.find(v)
                    .let { it!!.groupValues[1] to it.groupValues[2] }
                    .let { { s: Int -> s.toString().replace(it.first, it.second).toInt() } }

                else -> { s: Int -> s * 10 + v.toInt() }
            }
        }


}

fun main() {
    Day05().solve()
}