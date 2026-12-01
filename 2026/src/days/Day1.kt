package days

import Day

class Day1(isTest: Boolean) : Day(isTest) {

    val numbersSortedByFrequency = inputFile().readLines().map { it.toInt() }
        .fold(mutableMapOf<Int, Int>()) { acc, i ->
            acc[i] = acc.getOrElse(i, { 0 }) + 1
            acc
        }.toList().sortedBy { (_, value) -> value}
        .map { it.first }

    override fun problemOne(): Any {
        return numbersSortedByFrequency
            .takeLast(3)
            .reduceRight(Int::times)
    }

    override fun problemTwo(): Any {
        return numbersSortedByFrequency
            .take(3)
            .reduceRight(Int::times)
    }
}