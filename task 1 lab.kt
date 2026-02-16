fun main() {

    println("========== Kotlin Kickstart: Session Progress Report ==========\n")
    val userName = "Nandhidakavi"
    println("Hello, I'm $userName, and this is my Kotlin learning report!\n")
    
    val initialScore = 10
    var currentScore = 10
    currentScore = initialScore+15
    println("My initial goal score was $initialScore, but now I've reached $currentScore points!\n")
    
    val totalProgress = calculateProgress(30, 20)
    println("In total, I've earned $totalProgress learning points today.\n")
     
    val topics = mutableListOf("Variables", "Functions", "Strings")
    topics.add("Loops")
    topics.removeAt(1)
    println("Today, I explored the following topics: $topics\n")
    
    encourageUser("Nandhidakavi", topics)

    println("\n========== End of My Kotlin Learning Report ==========")
}

// =========================================================
// FUNCTION SECTION – define your functions below main()
// =========================================================

// FUNCTION 1: calculateProgress
// Purpose: Accepts two Int values (base and bonus) and returns their sum.
// ---------------------------------------------------------
fun calculateProgress(base: Int, bonus: Int): Int {
    return base + bonus
}

// FUNCTION 2: summarizeTopics
// Purpose: Takes a List<String> and returns them joined with commas.
// ---------------------------------------------------------
fun summarizeTopics(topics: List<String>): String {
    return topics.joinToString(", ")
}

// FUNCTION 3 (Optional): encourageUser
// Purpose: Print a reflective summary line with the user's name and topics count.
// ---------------------------------------------------------
fun encourageUser(name: String, topics: List<String>) {
    println("I'm proud of myself! I, $name, completed ${topics.size} topics in this session.")
}

// =========================================================
// SAMPLE OUTPUT
// =========================================================
//
// ========== Kotlin Kickstart: Session Progress Report ==========
//
// Hello, I'm Aditi, and this is my Kotlin learning report for today.
//
// My initial goal score was 10, but now I've reached 25 points!
//
// In total, I've earned 50 learning points today.
//
// Today, I explored the following topics: Variables, Strings, Loops
//
// I'm proud of myself! I, Aditi, completed 3 topics in this session.
//
// ========== End of My Kotlin Learning Report ==========
