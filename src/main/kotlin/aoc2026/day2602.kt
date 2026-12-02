package aoc2026

fun main() {
    val input = readln()
    val colors = "roygbvroygbv"

    println(input.fold(0 to 0) { (i, d), c ->
        colors.indexOf(c) to d + colors.indexOf(c, i + 1) - i
    }.second)

    with(input.toMutableList()) {
        var i = 0
        var d = 0

        while (true) {
            val options = colors.substring(i, i + 6)
            val c = options.firstOrNull { it in this } ?: break

            i = colors.indexOf(c)
            d += 6 - options.indexOf(c)
            this -= c
        }

        println(d)
    }
}
