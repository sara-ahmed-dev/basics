fun main() {
    val numbers = intArrayOf(1, 9, 0, 5, 4, 2)
    var smallest = Int.MAX_VALUE
    var secondSmallest = Int.MAX_VALUE
    for (number in numbers) {
        if (number < smallest) {
            secondSmallest = smallest
            smallest = number
        }
        else if (number > smallest && number < secondSmallest) {
            secondSmallest = number
        }
    }
    println(secondSmallest)
}