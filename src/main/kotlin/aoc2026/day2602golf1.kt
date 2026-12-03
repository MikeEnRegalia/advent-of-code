package aoc2026

fun main() = println("roygbv".repeat(10000).run {
    readln().fold(0) { index, it -> indexOf(it, index + 1) }
})