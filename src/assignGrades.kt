fun main() {
    val assignGrades = intArrayOf(40, 55, 70, 58)
    val bestScore = assignGrades.maxOrNull()!!
    for (i in assignGrades) {
        val grade: String
        if (i >= bestScore - 10) {
            grade = "A"
        } else if (i >= bestScore - 20) {
            grade = "B"
        } else if (i >= bestScore - 30) {
            grade = "C"
        } else if (i >= bestScore - 40) {
            grade = "D"
        } else {
            grade = "F"
        }
        println("Score is $i and grade is $grade")
    }
}