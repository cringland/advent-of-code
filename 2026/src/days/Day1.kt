package days

import Day

class Day1(isTest: Boolean) : Day(isTest) {

    override fun problemOne(): Any {
        return inputFile().readLines()[0]
    }

    override fun problemTwo(): Any {
        return "tobe done"
    }
}