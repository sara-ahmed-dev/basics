fun main(){
    val numbers =intArrayOf(1, 2, 3, 2, 1, 6, 3, 4, 5, 2)
    fun getDistinctNumbers(newnember:IntArray){
        val distinct =IntArray(numbers.size)
        var counter=0
        for (i in numbers){
            var found = false
            for (j in 0 until counter) {
                if (i == distinct[j]) {
                    found = true
                    break
                }
            }
            if (!found){
                distinct[counter]=i
                counter++
            }
        }
        println("The number of distinct numbers is $counter")

        print("The distinct numbers are: ")
        for (i in 0 until counter) {
            print("${distinct[i]} ")
        }
    }
    getDistinctNumbers(numbers)
}
