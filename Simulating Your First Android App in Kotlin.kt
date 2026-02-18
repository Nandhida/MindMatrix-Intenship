// =========================================================
// KOTLIN PROJECT LAB
// Topic: Simulating Your First Android App in Kotlin
// Duration: ~40–50 minutes
// =========================================================
//
// Overview:
// In this task, you will simulate an Android "Greeting Card" app using plain Kotlin.
// This lab mirrors the logic of Jetpack Compose but runs without Android Studio.
//
// Follow all TODOs carefully. You will build a structure similar to:
// MainActivity -> setContent -> Greeting() -> Preview()
//
// =========================================================

@Target(AnnotationTarget.FUNCTION)
annotation class Composable

// Simulating the MainActivity structure
class MainActivity {

    fun onCreate() {
        println("Launching Greeting Card Simulation...")

        // TODO 1: Call the setContent() function and pass a lambda that calls GreetingScreen("YourName")
        // Example: setContent { GreetingScreen("Tirumal") }
        setContent {
            GreetingScreen("Nandhidakavi A L")
        }
    }

    // Simulated setContent() method
    private fun setContent(content: () -> Unit) {
        println("Setting up the content...")
        content()
    }
}

// TODO 2: Define the GreetingScreen composable function.
// It should accept a name (String) and print: "Hello <name>! Welcome to your first Kotlin App!"
@Composable
fun GreetingScreen(name: String) {
    println("Hello $name! Welcome to your first Kotlin App!")
}

// TODO 3: Create another composable called AppTheme() which prints:
// "Applying GreetingCard Theme..." before running the screen content
@Composable
fun AppTheme(content: () -> Unit) {
    println("Applying GreetingCard Theme...")
    content()
}

// TODO 4: Define a preview() function that simulates an app preview.
// It should call GreetingScreen() with a sample name and print extra lines
fun preview() {
    println("--- Preview Mode ---")
    GreetingScreen("Android Learner")
    println("--- End of Preview ---")
}

// =========================================================
// MAIN FUNCTION – entry point for simulation
// =========================================================
fun main() {
    println("========== Simulated Android App ==========\n")

    // Create instance of MainActivity and simulate onCreate()
    val activity = MainActivity()
    activity.onCreate()

    // TODO 5: Wrap a composable inside AppTheme() and run GreetingScreen("YourName")
    println()
    AppTheme {
        GreetingScreen("Nandhidakavi A L")
    }

    // TODO 6: Finally, call the preview() function
    println()
    preview()

    println("\n========== End of Simulation ==========")
}

// =========================================================
// SAMPLE OUTPUT (for reference)
// =========================================================
//
// ========== Simulated Android App ==========
//
// Launching Greeting Card Simulation...
// Setting up the content...
// Hello Tirumal! Welcome to your first Kotlin App!
//
// Applying GreetingCard Theme...
// Hello Tirumal! Welcome to your first Kotlin App!
//
// --- Preview Mode ---
// Hello Android Learner! Welcome to your first Kotlin App!
// --- End of Preview ---
//
// ========== End of Simulation ==========
