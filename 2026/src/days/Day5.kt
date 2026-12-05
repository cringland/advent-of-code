package days

import Day

class Day5(isTest: Boolean) : Day(isTest) {

//    Test Input
//    [9] [*9] [/2] [1->9] [oct] [bksp]
    val testInput = listOf<(Int)->Int>(
        {i -> if (i == 0) 9 else (i * 10) + 9},
        {i -> i * 9},
        {i -> i / 2},
        {i -> i.toString().replace('1', '9').toInt()},
        {i -> i.toString(8).toInt()},
        {i -> i / 10},
    )

//    Real Input
//    [7] [*5] [1->9] [/3] [oct] [0->5] [9] [*9] [bksp]
    val realInput = listOf<(Int)->Int>(
        {i -> if (i == 0) 7 else (i * 10) + 7},
        {i -> i * 5},
        {i -> i.toString().replace('1', '9').toInt()},
        {i -> i / 3},
        {i -> i.toString(8).toInt()},
        {i -> i.toString().replace('0', '5').toInt()},
        {i -> if (i == 0) 9 else (i * 10) + 9},
        {i -> i * 9},
        {i -> i / 10},
    )

    val input = if (isTest) testInput else realInput

    private fun possibilities(i: Int) = input.map { command -> command(i) }

    override fun problemOne(): Any {
        val answers = mutableSetOf<Int>()
        var currentAnswers = setOf(0)
        repeat(3) { _ ->
            currentAnswers = currentAnswers.flatMap(this::possibilities).toSet()
            answers.addAll(currentAnswers)
        }
        return answers.sum()
    }

    override fun problemTwo(): Any {
        val answers = mutableSetOf<Int>()
        var currentAnswers = setOf(0)
        while(true) {
            currentAnswers = currentAnswers.flatMap(this::possibilities)
                .filter { it < 10000 }.toSet()
            val oldSize = answers.size
            answers.addAll(currentAnswers)
            if (answers.size == oldSize) break
        }
        return answers.sum()
    }
}
