package days

import Day

class Day4(isTest: Boolean) : Day(isTest) {

    val input = inputFile().readLines()

    override fun problemOne(): Any {
        val shortestPatterns = input.map { it.findRepeatingPattern() }
        return shortestPatterns.sumOf { it.length }
    }

    override fun problemTwo(): Any {
        return input.joinToString(separator = "") { it }.findRepeatingPattern().length
    }

    fun String.matches2(barcode: String): Boolean {
        val chunks = barcode.chunked(this.length).drop(1)
        return this.withIndex().all { (i, c) ->
            if (c != '?')
                chunks.all { chunk -> chunk.length <= i || chunk[i] == c || chunk[i] == '?' }
            else {
                val uniqueChars = chunks.map { chunk ->
                    if (chunk.length <= i) '?' else chunk[i]
                }.toSet()
                uniqueChars.size == 1 || (uniqueChars.size == 2 && uniqueChars.contains('?'))
            }
        }
    }

    fun String.findRepeatingPattern(): String {
        for (size in 1 until this.length) {
            val pattern = this.substring(0, size)
            val match = pattern.matches2(this)
            if (match) {
                return pattern
            }
        }
        return this
    }

//  This wouldnt even work with -Xmx32G lol
    fun String.matches(barcode: String): Boolean {
        val chunks = barcode.chunked(this.length).drop(1)
        return this.possiblePatterns().any { pattern ->
            chunks.all { chunk ->
                pattern.substring(0, chunk.length).zip(chunk)
                    .all { it.first == it.second || it.second == '?' }
            }
        }
    }

    val possibleChars = listOf("r", "o", "y", "g", "b", "v")
    fun String.possiblePatterns(): List<String> {
        if (!this.contains('?')) return listOf(this)
        return possibleChars.flatMap { replacement ->
            this.replaceFirst("?", replacement).possiblePatterns()
        }
    }
}
