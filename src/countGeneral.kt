fun main() {
    val numbers = intArrayOf(1, 2, 3, 1, 3, 6)
    fun countGeneral(numbers: IntArray) {
        val distinct = IntArray(numbers.size)
        var counter=0
        for (i in numbers) {
            var found =false
            for (j in 0 until counter) {
                if (i == distinct[j]) {
                    found = true
                    break
                }
            }
            if (!found) {
                distinct[counter] = i
                counter++
            }
        }
        for (i in 0 until counter) {
            var occurrences = 0
            for (j in numbers) {
                if (distinct[i] == j) {
                    occurrences++
                }
            }
            println("${distinct[i]}->$occurrences")
        }
    }
    countGeneral(numbers)
}