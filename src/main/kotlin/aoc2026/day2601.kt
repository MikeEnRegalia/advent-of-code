package aoc2026

fun main() {
    generateSequence(::readLine)
        .groupBy { it }.map { it.key to it.value.size }
        .sortedByDescending { it.second }
        .run {
            listOf(take(3), takeLast(3)).map { l ->
                l.map { it.first.toInt() }.reduce { a, b -> a * b }
            }
        }.forEach(::println)

}
