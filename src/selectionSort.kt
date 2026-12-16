fun main() {
    val numbers = intArrayOf(1, 0, 3, 6, 2, 5)
    fun selectionSort(numbers: IntArray) {
        for (i in numbers.indices) {
            var minIndex = i
            for (j in i + 1 until numbers.size) {
                if (numbers[j] < numbers[minIndex]) {
                    minIndex = j
                }
            }
            val temp = numbers[i]
            numbers[i] = numbers[minIndex]
            numbers[minIndex] = temp
        }
        println(numbers.contentToString())
    }
    selectionSort(numbers)
}