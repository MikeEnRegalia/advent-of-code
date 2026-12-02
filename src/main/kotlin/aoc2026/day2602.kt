package aoc2026

fun main() {
    val colors = "roygbvroygbv"
    val program = readln()

    var oldColorIndex = 0
    var traveled = 0

    for (newColor in program) {
        val newColorIndex = colors.indexOf(newColor)
        traveled += colors.indexOf(newColor, oldColorIndex + 1) - oldColorIndex
        oldColorIndex = newColorIndex
    }

    println(traveled)

    val programColors = program.toMutableList()
    var traveled2 = 0
    var colorIndex = 0

    while (programColors.isNotEmpty()) {
        val bestNextColors = colors.substring(colorIndex, colorIndex + 6)
        val nextColor = bestNextColors.first { it in programColors }

        colorIndex = colors.indexOf(nextColor)
        traveled2 += 6 - bestNextColors.indexOf(nextColor)
        programColors.removeAt(programColors.indexOf(nextColor))
    }

    println(traveled2)
}
