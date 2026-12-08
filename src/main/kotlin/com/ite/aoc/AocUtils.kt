package com.ite.aoc

import java.security.MessageDigest
import kotlin.math.abs

fun String.readFile() = AocUtils::class.java.getResource(this)?.readText()
    ?: throw IllegalArgumentException("Invalid file $this")

fun <R> String.foldInput(initial: R, accumulator: (R, String) -> R): R = readFile()
    .lines()
    .fold(initial, accumulator)

fun <T> String.mapLines(mapper: (Int, String) -> T): List<T> = readFile()
    .lines()
    .mapIndexed(mapper)

fun <T> Position.createGrid(initializer: (Position) -> T): MutableList<MutableList<T>> {
    val mutableList = mutableListOf<MutableList<T>>()
    for (i in 0 until this.first) {
        val row = mutableListOf<T>()
        for (j in 0 until this.second) {
            row += initializer(i to j)
        }
        mutableList += row
    }
    return mutableList
}

fun <T> Int.createGrid(initializer: (Position) -> T): MutableList<MutableList<T>> =
    Position(this, this).createGrid(initializer)

fun <T, R> List<List<T>>.traverse(initial: R, accumulator: (Int, Int, T, R) -> R): R {
    var result = initial
    this.forEachIndexed { i, r ->
        r.forEachIndexed { j, c ->
            result = accumulator(i, j, c, result)
        }
    }
    return result
}

fun <T> List<List<T>>.traverseWithSum(mapper: (Int, Int, T) -> Long): Long = traverse(0) { i, j, c, s ->
    s + mapper(i, j, c)
}

fun <T> List<List<T>>.forEachPosition(consumer: (Position, T) -> Unit) = traverse(null) { i, j, c, s ->
    consumer(i to j, c)
    return@traverse null
}

fun <T> List<List<T>>.forEachCell(consumer: (Int, Int, T) -> Unit) = forEachPosition { p, c ->
    consumer(p.first, p.second, c)
}

fun <T> List<List<T>>.printGrid(marker: (Int, Int, T) -> String = { _, _, c -> c.toString() }) =
    forEachCell { i, j, c ->
        if (j == 0) {
            print("$i\t")
        }
        print(marker(i, j, c))
        if (j == this[i].size - 1) {
            println()
        }
    }

fun <T> List<List<T>>.printGrid(separator: String) = printGrid { _, _, c -> "$c$separator" }

fun <T> List<List<T>>.rotateGridClockwise(): List<List<T>> =
    Position(this[0].size, this.size).createGrid { p ->
        this[this.size - 1 - p.second][p.first]
    }


fun Position.distance(other: Position) = (this - other).let { abs(it.first) + abs(it.second) }

fun Position.navigate(currentPos: Position): Position = this + currentPos

fun Position.negate(): Position = Pair(-this.first, -this.second)

fun <T> Position.inRange(grid: List<List<T>>) =
    this.first in grid.indices && this.second in grid[this.first].indices

fun Position.inDimension(dimensions: Position) =
    this.first >= 0 && this.second >= 0 && this.first < dimensions.first && this.second < dimensions.second

fun <T> List<List<T>>.atPos(pos: Position) = this[pos.first][pos.second]

fun Pair<Int, Int>.toLongPair() = this.first.toLong() to this.second.toLong()

fun Pair<Long, Long>.toIntPair() = this.first.toInt() to this.second.toInt()

operator fun <T : Number> Pair<T, T>.plus(other: Pair<T, T>): Pair<T, T> = when (this.first) {
    is Long -> (first.toLong() + other.first.toLong() to second.toLong() + other.second.toLong()) as Pair<T, T>
    is Int -> (first.toInt() + other.first.toInt() to second.toInt() + other.second.toInt()) as Pair<T, T>
    else -> throw UnsupportedOperationException("Plus unsupported for $this")
}

operator fun <T : Number> Pair<T, T>.minus(other: Pair<T, T>): Pair<T, T> = when (this.first) {
    is Long -> (first.toLong() - other.first.toLong() to second.toLong() - other.second.toLong()) as Pair<T, T>
    is Int -> (first.toInt() - other.first.toInt() to second.toInt() - other.second.toInt()) as Pair<T, T>
    else -> throw UnsupportedOperationException("Plus unsupported for $this")
}

typealias Position = Pair<Int, Int>

class AocUtils {

    object Directions {
        val NW = -1 to -1
        val N = -1 to 0
        val NE = -1 to 1
        val E = 0 to 1
        val SE = 1 to 1
        val S = 1 to 0
        val SW = 1 to -1
        val W = 0 to -1

        val ALL = listOf(NW, N, NE, E, SE, S, SW, W)
    }

    object Math {

        fun gcd(l: Int, r: Int): Long = gcd(l.toLong(), r.toLong())

        fun gcd(l: Long, r: Long): Long {
            var n1 = abs(l)
            var n2 = abs(r)
            while (n1 != n2) {
                if (n1 > n2)
                    n1 -= n2
                else
                    n2 -= n1
            }
            return n1
        }

        fun ppcm(l: Int, r: Int): Long = ppcm(l.toLong(), r.toLong())

        fun ppcm(l: Long, r: Long): Long = ocm.ite.adventofcode.AocUtils.ppcm(l, r)

        fun areInLine(a: Position, b: Position, c: Position): Boolean {
            val area =
                a.first * (b.second - c.second) + b.first * (c.second - a.second) + c.first * (a.second - b.second)
            return area == 0
        }

    }

    object Crypto {

        private val md = MessageDigest.getInstance("MD5")

        @OptIn(ExperimentalStdlibApi::class)
        fun md5(value: String) = md.digest(value.toByteArray()).toHexString()
    }
}