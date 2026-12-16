fun main(){
    val numbers = intArrayOf(8, 0, 1, 5)
    print("Enter a number: ")
    val s = readLine()!!.toInt()
    var found: Boolean = false
    for (i in numbers) {
        if (i ==s){
        found = true
        }
    }
    if (found) {
        println("Yes")
    } else {
        println("No")
    }
}