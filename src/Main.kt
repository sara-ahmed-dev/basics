fun main() {
    val numbers = intArrayOf(8, 0, 1, 5)
    var smallest = numbers[0]
    for (number in numbers) {
 if (number < smallest) {
     smallest = number
 }
    }
    println("$smallest")
}