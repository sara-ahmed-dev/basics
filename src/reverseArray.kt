fun main() {
    val numbers = intArrayOf(1, 2, 3, 4, 5)
    fun reverseArray(numbers: IntArray) {
        var start = 0
        var end = numbers.size - 1
        while (start < end) {
            val temp = numbers[start]
            numbers[start] = numbers[end]
            numbers[end] = temp
            start++
            end--
        }
        println(numbers.contentToString())
    }
    reverseArray(numbers)
}