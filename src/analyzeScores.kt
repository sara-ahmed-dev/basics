fun main() {
    val scores = intArrayOf(8, 5, 1, 3)
    fun analyzeScores(scores: IntArray) {
        val average = scores.average()
        var above = 0
        var below = 0
        var equal = 0
        for (i in scores) {
            if (i > average) {
                above++
            } else if (i < average) {
                below++
            } else {
                equal++
            }
        }
        println("Above average: $above")
        println("Below average: $below")
        println("Equal average: $equal")
    }
    analyzeScores(scores)
}