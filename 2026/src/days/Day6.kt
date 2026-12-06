package days

import Day
import util.Point2
import util.by

class Day6(isTest: Boolean) : Day(isTest) {

    val directConnections = inputFile().readLines()
        .flatMap { line ->
            val (num, nums) = line.split("-")
            val light = num.toInt()
            val connectedTo = nums.split(",").map { it.toInt() }.toSet()
            listOf(light to connectedTo) + connectedTo.map { it to setOf(light) }
        }.fold(mutableMapOf<Int, Set<Int>>()) { map, pair ->
            map.merge(pair.first, pair.second) { one, two -> one + two }
            map
        }
    val distances = findAllDistances()


    override fun problemOne(): Any {
        val corners = directConnections.filter { it.value.size == 2 }.keys
        val cornerDistances = corners.flatMap { corner ->
            distances.filter { it.key.first == corner || it.key.second == corner }
                .map {
                    val newKey = if (it.key.first == corner) it.key.second else it.key.first
                    newKey to it.value
                }
        }
        val num = cornerDistances.groupingBy { it }.eachCount().filter { it.value == 4 }.keys.first()
        return num.first
    }

    val onePos = if (isTest) 11 by 20 else 47 by 30
    val twoPos = if (isTest) 10 by 22 else 29 by 59
    val threePos = if (isTest) 12 by 20 else 56 by 35
    val targetLight = if (isTest) 7 else 2026

    override fun problemTwo(): Any {
        val ptsToDistances = listOf(
            onePos to distances[1 to targetLight]!!,
            twoPos to distances[2 to targetLight]!!,
            threePos to distances[3 to targetLight]!!
        )
        val (pt, dist) = ptsToDistances.minBy { it.second }

        val pointsToShortest = mutableListOf<Point2>()
        for (i in 0 until dist) {
            pointsToShortest.add(Point2(pt.x + i, pt.y + dist - i))
            pointsToShortest.add(Point2(pt.x + dist - i, pt.y - i))
            pointsToShortest.add(Point2(pt.x - i, pt.y - dist + i))
            pointsToShortest.add(Point2(pt.x - dist + i, pt.y + i))
        }

        return pointsToShortest.filter {
            ptsToDistances.all { pair -> it.manhatDistance(pair.first) == pair.second }
        }
    }

    fun solveByPerimeter(points: List<Point2>, distances: List<Int>): List<Point2> {
        val sorted = points.zip(distances).sortedBy { it.second }
        val (p1, d1) = sorted[0]
        val (p2, d2) = sorted[1]
        val (p3, d3) = sorted[2]

        val pointsToShortest = mutableListOf<Point2>()
        for (i in 0 until d1) {
            pointsToShortest.add(Point2(p1.x + i, p1.y + d1 - i))
            pointsToShortest.add(Point2(p1.x + d1 - i, p1.y - i))
            pointsToShortest.add(Point2(p1.x - i, p1.y - d1 + i))
            pointsToShortest.add(Point2(p1.x - d1 + i, p1.y + i))
        }

        // Filter points that satisfy the Manhattan distances to p2 and p3
        return pointsToShortest.filter { pt ->
            pt.manhatDistance(p2) == d2 &&
                    pt.manhatDistance(p3) == d3
        }
    }

    fun findAllDistances(): Map<Pair<Int, Int>, Int> {
        fun pairKey(a: Int, b: Int) = minOf(a, b) to maxOf(a, b)

        val allNodes = (directConnections.keys + directConnections.values.flatten()).distinct()

        val distances = allNodes.flatMap { key1 ->
            allNodes.map { key2 -> pairKey(key1, key2) }
        }.distinct().associateWith { -1 }.toMutableMap()

        for (start in allNodes) {
            distances[pairKey(start, start)] = 0
            val queue = ArrayDeque<Int>().apply { add(start) }
            val visited = mutableSetOf(start)

            while (queue.isNotEmpty()) {
                val pop = queue.removeFirst()
                val currentDist = distances[pairKey(start, pop)]!!

                for (neighbour in directConnections[pop].orEmpty()) {
                    if (visited.add(neighbour)) {
                        distances[pairKey(start, neighbour)] = currentDist + 1
                        queue.add(neighbour)
                    }
                }
            }
        }
        return distances
    }
}
