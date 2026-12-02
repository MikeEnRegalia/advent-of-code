package aoc2026

fun main() {
    val colors = "roygbvroygbv"
    val program = readln().toMutableList()
    var colorIndex = 0
    var traveled = 0

    while(true) {
        val bestNextColors = colors.substring(colorIndex, colorIndex + 6)
        val nextColor = bestNextColors.firstOrNull { it in program } ?: break

        colorIndex = colors.indexOf(nextColor)
        traveled += 6 - bestNextColors.indexOf(nextColor)
        program -= nextColor
    }

    println(traveled)
}
