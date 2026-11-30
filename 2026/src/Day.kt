import java.io.File

abstract class Day(val isTest: Boolean) {
    abstract fun problemOne(): Any
    abstract fun problemTwo(): Any

    fun inputFile() = File("2026/resources/${dirName()}/${filename()}")

    private fun dirName() = javaClass.canonicalName.split(".")[1].lowercase()
    private fun filename() = if (isTest) "test-input.txt" else "input.txt"
}