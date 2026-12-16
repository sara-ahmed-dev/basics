fun main(){
    val numbers = intArrayOf(1, 4, 2, 5, -1, 8)
    var sum = 0
    for (i in numbers){
        if (i %2==0){
            sum+=i
        }
    }
    println(sum)
}