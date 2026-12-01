package aoc2026

fun main() {
    generateSequence(::readLine)
        .groupBy { it }.run { keys.sortedByDescending { getValue(it).size } }
        .run {
            listOf(take(3), takeLast(3)).map {
                it.map(String::toInt).reduce { a, b -> a * b }
            }
        }.forEach(::println)
}
