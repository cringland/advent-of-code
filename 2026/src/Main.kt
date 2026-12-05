import days.*

fun main() {
    val currentDay = 4
    val days = listOf<(Boolean) -> Day>(
        { Day1(it)},
        { Day2(it)},
        { Day3(it)},
        { Day4(it)},
        { Day5(it)},
        { Day6(it)},
        { Day7(it)},
        { Day8(it)},
        { Day9(it)},
        { Day10(it)},
        { Day11(it)},
        { Day12(it)}
    )
    logDay(currentDay, days[currentDay-1])
}

fun logDay(i: Int, dayCreator: (Boolean) -> Day) {
    println("Day $i:")
    val testDay = dayCreator(true)

    println("\tTest:")
    println("\t\tProblem 1: ${testDay.problemOne()}")
    println("\t\tProblem 2: ${testDay.problemTwo()}")

    val start = System.currentTimeMillis()
    val day = dayCreator(false)
    println("\tFor real")
    println("\t\tProblem 1: ${day.problemOne()}")
    println("\t\tProblem 2: ${day.problemTwo()}")
    println("\t\tSolved in ${System.currentTimeMillis() - start}ms")
}
