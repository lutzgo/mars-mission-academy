/**
 * Übung 1: Basic Recursion Fundamentals
 * Sol 306-327 (22 Sols)
 *
 * Lernfokus:
 * - Identifying base cases and recursive cases
 * - Understanding "descent" (recursive call) vs "return" (base case)
 * - Writing first recursive Methoden from scratch
 * - Tracing recursive execution manually
 * - Cave metaphor: counting rock layers, energy level patterns
 *
 * Time Estimate: 60-75 Minuten
 * Scaffolding Level: Heavy (60% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 8: Recursion (Cave Networks)
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01 {

    // Static counter for call stack visualization depth tracking
    private static int callDepth = 0;

    public static void main(String[] args) {
        System.out.println("[SOL 306] CAVE EXPLORATION - Basic Recursion");
        System.out.println("================================================");
        System.out.println("Mission: Measuring cave depth using recursive layer counting\n");

        Exercise01 mission = new Exercise01();

        // Test factorial with cave layer metaphor
        System.out.println("[SOL 308] Calculating depth for 5 layers...");
        int factorialErgebnis = mission.factorial(5);
        System.out.println("\nFactorial(5) = " + factorialErgebnis + " total depth units\n");

        // Test Fibonacci with energy pattern metaphor
        System.out.println("[SOL 315] Calculating energy patterns (Fibonacci)...");
        System.out.println("Energy sequence for position 7:");
        for (int i = 0; i <= 7; i++) {
            int fibValue = mission.fibonacci(i);
            System.out.println("  Position " + i + ": " + fibValue + " units");
        }

        System.out.println("\n================================================");
        System.out.println("[SOL 327] MISSIONSSTATUS: Basic recursion mastered");
        System.out.println("================================================");

        System.out.println("\n=== Übung 1 Complete ===");
    }

    // ======================================================================
    // TODO SECTION: IMPLEMENT THESE RECURSIVE METHODS
    // ======================================================================

    /**
     * TODO 1.1 & 1.2: Implementiere factorial method with cave layer metaphor
     *
     * RECURSION CONCEPT:
     * Factorial is a classic Beispiel of recursion. Each "layer" of the cave
     * multiplies with all the layers below it.
     *
     * DEFINITION:
     * - factorial(n) = n * factorial(n-1)
     * - factorial(1) = 1  (base case)
     * - factorial(0) = 1  (base case)
     *
     * CAVE METAPHOR:
     * - Each recursive call descends one layer deeper into the cave
     * - Base case is when we hit the bottom layer (depth 0 or 1)
     * - As we return, we multiply the current depth by the Ergebnis from below
     *
     * TODO 1.1: Identify and implement base case
     * - When depth is 0 or 1, return 1 (reached bottom layer)
     * - This prevents infinite recursion!
     *
     * TODO 1.2: Implementiere recursive case
     * - Gib zurück depth * factorial(depth - 1)
     * - This descends one layer deeper and multiplies Ergebniss as we return
     *
     * VISUALIZATION:
     * factorial(5)
     *   → 5 * factorial(4)
     *     → 4 * factorial(3)
     *       → 3 * factorial(2)
     *         → 2 * factorial(1)
     *           → 1 (base case!)
     *         ← returns 1
     *       ← returns 2 * 1 = 2
     *     ← returns 3 * 2 = 6
     *   ← returns 4 * 6 = 24
     * ← returns 5 * 24 = 120
     *
     * EXPECTED BEHAVIOR:
     * factorial(0) → 1
     * factorial(1) → 1
     * factorial(5) → 120
     * factorial(10) → 3628800
     *
     * @param depth Cave depth (layer number)
     * @return Product of all layers from depth down to 1
     */
    public int factorial(int depth) {
        // Zeige an descent visualization
        displayCallStack("factorial(" + depth + ")", callDepth, "DESCENDING");
        callDepth++;

        // TODO 1.1: Implementiere base case
        // HINWEIS: if (depth <= 1) { ... }
        // HINWEIS: Zeige an base case reached with displayCallStack
        // HINWEIS: Gib zurück 1
        // YOUR CODE HERE

        // TODO 1.2: Implementiere recursive case
        // HINWEIS: Berechne Ergebnis: depth * factorial(depth - 1)
        // HINWEIS: Zeige an return with displayCallStack
        // HINWEIS: Gib zurück the Ergebnis
        // YOUR CODE HERE

        callDepth--;
        return 0; // Replace this with your Implementierung
    }

    /**
     * TODO 1.4 & 1.5: Implementiere Fibonacci method with energy pattern metaphor
     *
     * RECURSION CONCEPT:
     * Fibonacci demonstriert MULTIPLE recursive calls in one method.
     * Each position's energy equals the sum of the previous two positions.
     *
     * DEFINITION:
     * - fibonacci(0) = 0  (base case)
     * - fibonacci(1) = 1  (base case)
     * - fibonacci(n) = fibonacci(n-1) + fibonacci(n-2)
     *
     * CAVE METAPHOR:
     * - Each position represents an energy Messwert in the cave
     * - Energy at current position equals energy from two previous Messwerte
     * - Base cases are the first two Messwerte (0 and 1)
     *
     * TODO 1.4: Identify and implement base cases
     * - When position is 0, return 0
     * - When position is 1, return 1
     * - These two base cases prevent infinite recursion
     *
     * TODO 1.5: Implementiere recursive case
     * - Gib zurück fibonacci(position - 1) + fibonacci(position - 2)
     * - Notice: TWO recursive calls! This creates a "tree" of calls
     *
     * VISUALIZATION (fibonacci(4)):
     *                    fib(4)
     *                 /          \
     *            fib(3)            fib(2)
     *           /      \          /      \
     *       fib(2)   fib(1)   fib(1)   fib(0)
     *      /      \
     *   fib(1)  fib(0)
     *
     * Call order: fib(4) → fib(3) → fib(2) → fib(1) → fib(0) → ...
     *
     * EXPECTED BEHAVIOR:
     * fibonacci(0) → 0
     * fibonacci(1) → 1
     * fibonacci(2) → 1
     * fibonacci(7) → 13
     * fibonacci(10) → 55
     *
     * HINWEIS: This is NOT the most efficient Implementierung (it recalculates
     * the same values many times). Future lessons will explore optimization
     * techniques like memoization.
     *
     * @param position Position in Fibonacci sequence
     * @return Fibonacci number at that position
     */
    public int fibonacci(int position) {
        // TODO 1.4: Implementiere base cases
        // HINWEIS: if (position == 0) return 0;
        // HINWEIS: if (position == 1) return 1;
        // YOUR CODE HERE

        // TODO 1.5: Implementiere recursive case
        // HINWEIS: return fibonacci(position - 1) + fibonacci(position - 2);
        // YOUR CODE HERE

        return 0; // Replace this with your Implementierung
    }

    // ======================================================================
    // UTILITY METHODS (provided - for visualization)
    // ======================================================================

    /**
     * Helper method to display call-stack visualization.
     * Shows the descent into and ascent from recursive calls.
     *
     * @param methodName Name of the method being called
     * @param level Current recursion depth
     * @param phase Either "DESCENDING" or "RETURNING"
     */
    public void displayCallStack(String methodName, int level, String phase) {
        // Create indentation based on depth
        String indent = "";
        for (int i = 0; i < level; i++) {
            indent += "  ";
        }

        if (phase.equals("DESCENDING")) {
            System.out.println(indent + "Descending to " + methodName + "...");
        } else if (phase.equals("BASE_CASE")) {
            System.out.println(indent + "  BASE CASE: Reached bottom layer (" + methodName + ")");
        } else if (phase.equals("RETURNING")) {
            System.out.println(indent + "Returning from " + methodName);
        }
    }

    /**
     * Helper method to visualize cave depth.
     * Used for understanding recursion depth metaphorically.
     *
     * @param depth Current cave depth
     */
    public void displayCaveDepth(int depth) {
        System.out.print("Cave depth " + depth + ": ");
        for (int i = 0; i < depth; i++) {
            System.out.print("▼ ");
        }
        System.out.println();
    }

    // ======================================================================
    // TEST METHODS (for verification)
    // ======================================================================

    /**
     * Test 1: Factorial with edge case (0)
     */
    public void testFactorialZero() {
        System.out.println("\n=== TEST 1: Factorial(0) - Edge Case ===");
        int Ergebnis = factorial(0);
        System.out.println("Ergebnis: " + Ergebnis);
        boolean pass = (Ergebnis == 1);
        System.out.println("Status: " + (pass ? "PASS - Base case correct" : "FAIL - Expected 1"));
    }

    /**
     * Test 2: Factorial with edge case (1)
     */
    public void testFactorialOne() {
        System.out.println("\n=== TEST 2: Factorial(1) - Edge Case ===");
        int Ergebnis = factorial(1);
        System.out.println("Ergebnis: " + Ergebnis);
        boolean pass = (Ergebnis == 1);
        System.out.println("Status: " + (pass ? "PASS - Base case correct" : "FAIL - Expected 1"));
    }

    /**
     * Test 3: Factorial with small value (5)
     */
    public void testFactorialFive() {
        System.out.println("\n=== TEST 3: Factorial(5) - Small Value ===");
        int Ergebnis = factorial(5);
        System.out.println("Ergebnis: " + Ergebnis);
        boolean pass = (Ergebnis == 120);
        System.out.println("Status: " + (pass ? "PASS - Correct value" : "FAIL - Expected 120"));
    }

    /**
     * Test 4: Factorial with medium value (10)
     */
    public void testFactorialTen() {
        System.out.println("\n=== TEST 4: Factorial(10) - Medium Value ===");
        int Ergebnis = factorial(10);
        System.out.println("Ergebnis: " + Ergebnis);
        boolean pass = (Ergebnis == 3628800);
        System.out.println("Status: " + (pass ? "PASS - Correct value" : "FAIL - Expected 3628800"));
    }

    /**
     * Test 5: Fibonacci with edge case (0)
     */
    public void testFibonacciZero() {
        System.out.println("\n=== TEST 5: Fibonacci(0) - Edge Case ===");
        int Ergebnis = fibonacci(0);
        System.out.println("Ergebnis: " + Ergebnis);
        boolean pass = (Ergebnis == 0);
        System.out.println("Status: " + (pass ? "PASS - Base case correct" : "FAIL - Expected 0"));
    }

    /**
     * Test 6: Fibonacci with edge case (1)
     */
    public void testFibonacciOne() {
        System.out.println("\n=== TEST 6: Fibonacci(1) - Edge Case ===");
        int Ergebnis = fibonacci(1);
        System.out.println("Ergebnis: " + Ergebnis);
        boolean pass = (Ergebnis == 1);
        System.out.println("Status: " + (pass ? "PASS - Base case correct" : "FAIL - Expected 1"));
    }

    /**
     * Test 7: Fibonacci with small value (7)
     */
    public void testFibonacciSeven() {
        System.out.println("\n=== TEST 7: Fibonacci(7) - Small Value ===");
        int Ergebnis = fibonacci(7);
        System.out.println("Ergebnis: " + Ergebnis);
        boolean pass = (Ergebnis == 13);
        System.out.println("Status: " + (pass ? "PASS - Correct value" : "FAIL - Expected 13"));
    }

    /**
     * Test 8: Fibonacci with medium value (10)
     */
    public void testFibonacciTen() {
        System.out.println("\n=== TEST 8: Fibonacci(10) - Medium Value ===");
        int Ergebnis = fibonacci(10);
        System.out.println("Ergebnis: " + Ergebnis);
        boolean pass = (Ergebnis == 55);
        System.out.println("Status: " + (pass ? "PASS - Correct value" : "FAIL - Expected 55"));
    }

    /**
     * Runs all Übung 1 tests
     */
    public void runAllTests() {
        System.out.println("=== RUNNING EXERCISE 1 TESTS ===\n");

        testFactorialZero();
        testFactorialOne();
        testFactorialFive();
        testFactorialTen();
        testFibonacciZero();
        testFibonacciOne();
        testFibonacciSeven();
        testFibonacciTen();

        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }

    // ======================================================================
    // ERWARTETE AUSGABE
    // ======================================================================
    //
    // [SOL 306] CAVE EXPLORATION - Basic Recursion
    // ================================================
    // Mission: Measuring cave depth using recursive layer counting
    //
    // [SOL 308] Calculating depth for 5 layers...
    //   Descending to factorial(5)...
    //     Descending to factorial(4)...
    //       Descending to factorial(3)...
    //         Descending to factorial(2)...
    //           Descending to factorial(1)...
    //             BASE CASE: Reached bottom layer (1)
    //           Returning from factorial(1): 1
    //         Returning from factorial(2): 2
    //       Returning from factorial(3): 6
    //     Returning from factorial(4): 24
    //   Returning from factorial(5): 120
    //
    // Factorial(5) = 120 total depth units
    //
    // [SOL 315] Calculating energy patterns (Fibonacci)...
    // Energy sequence for position 7:
    //   Position 0: 0 units
    //   Position 1: 1 units
    //   Position 2: 1 units
    //   Position 3: 2 units
    //   Position 4: 3 units
    //   Position 5: 5 units
    //   Position 6: 8 units
    //   Position 7: 13 units
    //
    // ================================================
    // [SOL 327] MISSIONSSTATUS: Basic recursion mastered
    // ================================================
    //
    // === Übung 1 Complete ===
    //
    // ======================================================================

    // ======================================================================
    // REFLEXIONSFRAGEN (Answer these after completing the exercise)
    // ======================================================================
    //
    // TODO 1.3: Manual Tracing Exercise
    // Trace factorial(3) by hand:
    // - Draw the call stack showing each recursive call
    // - Show when each call returns and what value it returns
    // - Verify your answer matches the program output
    //
    // TODO 1.6: Fibonacci Tracing Exercise
    // Trace fibonacci(4) by hand:
    // - Draw the tree of recursive calls (hint: it branches!)
    // - Zähle how many times fibonacci(1) and fibonacci(0) are called
    // - Notice how the same values are calculated multiple times
    // - Why is this inefficient for large values?
    //
    // Questions:
    // 1. What happens if you remove the base case from factorial?
    //    Think about: Will it ever stop recursing?
    //
    // 2. Why does factorial need ONE base case but Fibonacci needs TWO?
    //    Think about: How many recursive calls does each make?
    //
    // 3. What is the "depth" of recursion for factorial(5)?
    //    Think about: How many times does factorial call itself?
    //
    // 4. Why does fibonacci(4) call fibonacci(2) twice?
    //    Think about: Draw the call tree and trace the branches
    //
    // 5. What would happen if you called factorial(1000)?
    //    Think about: Stack depth, memory limits, StackOverflowError
    //
    // 6. Can you think of an iterative (loop-based) way um zu berechnen factorial?
    //    Think about: When is recursion better than iteration?
    //
    // 7. TODO 1.7: Call-stack visualization challenge
    //    Run factorial(5) and fibonacci(4) with the visualization enabled.
    //    Observe the "descent" and "return" patterns. How are they different?
    //
    // ======================================================================
}
