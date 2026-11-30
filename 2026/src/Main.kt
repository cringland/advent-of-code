import days.Day1
import java.io.File

fun main() {
    val currentDay = 1
    logDay(currentDay, { Day1(it) })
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
    println("\tSolved in ${System.currentTimeMillis() - start}ms")
}