package com.ite.aoc.y2026

import com.ite.aoc.AocDay
import com.ite.aoc.Position
import com.ite.aoc.mapLines
import org.apache.commons.math3.linear.Array2DRowRealMatrix
import org.apache.commons.math3.linear.SingularValueDecomposition
import kotlin.math.abs
import kotlin.math.roundToInt

typealias Day07Input = List<Equation>

class Day07 : AocDay<Day07Input>(
    day = 7,
    year = 2026,
) {

    val actualPositionRegex = "(\\w+) is at (-?\\d+),(-?\\d+)".toRegex()
    val relativePositionRegex = "(\\w+) is ([+-]?\\d+),([+-]?\\d+) from (\\w+)".toRegex()
    val betweenRegex = "(\\w+) is between (\\w+) and (\\w+)".toRegex()

    override fun part1(entries: Day07Input): Position = entries.solve("SHOVEL")

    override fun part2(entries: Day07Input): Position = entries.solve("X")

    override fun convert(file: String): Day07Input = file.mapLines { _, l ->
        when {
            actualPositionRegex.matches(l) -> actualPositionRegex.find(l)!!
                .destructured
                .let { (a, x, y) ->
                    Equation(mapOf(a to 1), Position(x.toInt(), y.toInt()))
                }

            relativePositionRegex.matches(l) -> relativePositionRegex.find(l)!!
                .destructured
                .let { (a, dx, dy, b) ->
                    Equation(mapOf(a to 1, b to -1), Position(dx.toInt(), dy.toInt()))
                }

            betweenRegex.matches(l) -> betweenRegex.find(l)!!
                .destructured
                .let { (a, b, c) ->
                    Equation(mapOf(a to 2, b to -1, c to -1), Position(0, 0))
                }

            else -> null
        }
    }.filterNotNull()
}

private fun Day07Input.solve(target: String): Position {
    val ids = flatMap { it.coefs.keys }.distinct().withIndex().associate { it.value to it.index }
    val a = Array2DRowRealMatrix(size, ids.size)
    val b = Array2DRowRealMatrix(size, 2)
    forEachIndexed { i, eq ->
        eq.coefs.forEach { (p, k) -> a.addToEntry(i, ids[p]!!, k.toDouble()) }
        b.setRow(i, doubleArrayOf(eq.rhs.first.toDouble(), eq.rhs.second.toDouble()))
    }
    val svd = SingularValueDecomposition(a)
    val t = ids[target]!!
    require(abs(1 - (0 until svd.rank).sumOf { svd.v.getEntry(t, it).let { v -> v * v } }) < 1e-9) {
        "$target is not uniquely determined"
    }
    return svd.solver.solve(b).getRow(t).let { Position(it[0].roundToInt(), it[1].roundToInt()) }
}

data class Equation(val coefs: Map<String, Int>, val rhs: Position)

fun main() {
    Day07().solve()
}