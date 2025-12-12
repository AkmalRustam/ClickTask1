fun main() {
    val firstTestList = listOf(1, 2, 3, 4, 5)
    val secondTestList = listOf(2, 4, 6)
    val thirdTestList = listOf(0)

    printSumOfOddNumber(firstTestList)
    printSumOfOddNumber(secondTestList)
    printSumOfOddNumber(thirdTestList)
}

fun printSumOfOddNumber(list: List<Int>) {
    if (list.isEmpty()) {
        println(LIST_EMPTY_VALUE)
    } else {
        val filteredInputList = list.filter { number -> isOdd(number) }
        val filteredInputListSum = filteredInputList.sum()
        println(filteredInputListSum)
    }
}
private const val LIST_EMPTY_VALUE = 0
private fun isOdd(number: Int): Boolean = number % 2 != 0
