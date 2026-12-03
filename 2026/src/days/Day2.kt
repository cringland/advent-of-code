package days

import Day

class Day2(isTest: Boolean) : Day(isTest) {

    val input = inputFile().readText().toList()
    val order = listOf('r', 'o', 'y', 'g', 'b', 'v')

    fun List<Char>.repeatingIndexOf(currentIdx: Int, char: Char): Int {
        val idx = currentIdx % this.size
        // Definitely able to do this with a maths instead of creating this silly list.
        val newList = this.subList(idx + 1, this.size) + this.subList(0, idx + 1)
        return newList.indexOf(char)
    }

    fun List<Char>.calcDistance(): Int =
        this.fold(0) { distance, char ->
            distance + order.repeatingIndexOf(distance, char) + 1
        }

    override fun problemOne(): Any {
        return input.calcDistance()
    }

    override fun problemTwo(): Any {
        val maxOrder = listOf('r', 'v', 'b', 'g', 'y', 'o')
        return input.toList().sortedBy(maxOrder::indexOf).calcDistance()
    }
}