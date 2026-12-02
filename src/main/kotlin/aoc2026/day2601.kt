package aoc2026

fun main() {
    generateSequence(::readLine)
        .groupBy(String::toInt)
        .run { keys.sortedByDescending { getValue(it).size } }
        .run { listOf(take(3), takeLast(3)) }
        .forEach { println(it.reduce(Int::times)) }
}
