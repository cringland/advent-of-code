package days

import Day
import util.Point2
import util.by
import kotlin.math.min

class Day3(isTest: Boolean) : Day(isTest) {

    val input = inputFile().readLines()
    val hashes = input.flatMapIndexed { y, line ->
        line.mapIndexedNotNull { x, ch ->
            if (ch == '#') x by y else null
        }
    }

    override fun problemOne(): Any {
        var squaresCount = 0
        for (y in 0 until (input.size-2)) {
            for (x in 0 until (input[y].length-2)) {
                val maxSquareSize = min(input[y].length - x, input.size - y)
                for (squareSize in 1..< maxSquareSize) {
                    val endX = x + squareSize
                    val endY = y + squareSize
                    if (input[y][x] == '#' && input[y][endX] == '#' && input[endY][x] == '#' && input[endY][endX] == '#') {
                        squaresCount++
                    }
                }
            }
        }
        return squaresCount
    }

    override fun problemTwo(): Any {
        val squarePairs = hashes.flatMap { first -> hashes.map { second -> first to second} }.filter {
            val (treeOne, treeTwo) = it
            if (treeOne == treeTwo) return@filter false // If the same tree
            if (treeTwo.x < treeOne.x || treeTwo.y < treeOne.y) return@filter false

            val offset1 = treeTwo.y - treeOne.y
            val offset2 = treeTwo.x - treeOne.x

            if (offset2 == 0) return@filter false

            val bottomRightPoint = (treeTwo.x + offset1) by (treeTwo.y - offset2)
            val bottomLeftPoint = (treeOne.x + offset1) by (treeOne.y - offset2)

            fun Point2.inBounds() =
                !((this.y >= input.size || this.y < 0) || (this.x >= input[this.y].length || this.x < 0))
            fun Point2.isTree() = input[this.y][this.x] == '#'
            fun Point2.inBoundsAndIsTree() = inBounds() && isTree()

            bottomRightPoint.inBoundsAndIsTree() && bottomLeftPoint.inBoundsAndIsTree()
        }
        return squarePairs.size
    }
}