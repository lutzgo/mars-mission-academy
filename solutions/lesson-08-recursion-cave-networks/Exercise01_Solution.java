/**
 * Übung 1: Basic Recursion Fundamentals - LÖSUNG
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
 * @version 1.0 - LÖSUNG
 */
public class Exercise01_Lösung {

    // Static counter for call stack visualization depth tracking
    private static int callDepth = 0;

    public static void main(String[] args) {
        System.out.println("[SOL 306] CAVE EXPLORATION - Basic Recursion");
        System.out.println("================================================");
        System.out.println("Mission: Measuring cave depth using recursive layer counting\n");

        Exercise01_Lösung mission = new Exercise01_Lösung();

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
    // SOLUTION: RECURSIVE METHODS IMPLEMENTATION
    // ======================================================================

    /**
     * SOLUTION: Factorial method with cave layer metaphor
     *
     * Dies demonstriert the fundamental pattern of recursion:
     * 1. Check for base case (termination condition)
     * 2. If not base case, make recursive call with modified parameter
     * 3. Combine Ergebnis from recursive call
     *
     * CALL STACK VISUALIZATION for factorial(5):
     * ┌─────────────────────────────────────┐
     * │ factorial(5)                        │ ← Initial call
     * │   returns 5 * factorial(4)          │
     * │   ┌─────────────────────────────────┤
     * │   │ factorial(4)                    │
     * │   │   returns 4 * factorial(3)      │
     * │   │   ┌─────────────────────────────┤
     * │   │   │ factorial(3)                │
     * │   │   │   returns 3 * factorial(2)  │
     * │   │   │   ┌─────────────────────────┤
     * │   │   │   │ factorial(2)            │
     * │   │   │   │   returns 2 * fact(1)   │
     * │   │   │   │   ┌─────────────────────┤
     * │   │   │   │   │ factorial(1)        │ ← Base case!
     * │   │   │   │   │   returns 1         │
     * │   │   │   │   └─────────────────────┤
     * │   │   │   │   returns 2 * 1 = 2     │
     * │   │   │   └─────────────────────────┤
     * │   │   │   returns 3 * 2 = 6         │
     * │   │   └─────────────────────────────┤
     * │   │   returns 4 * 6 = 24            │
     * │   └─────────────────────────────────┤
     * │   returns 5 * 24 = 120              │
     * └─────────────────────────────────────┘
     *
     * @param depth Cave depth (layer number)
     * @return Product of all layers from depth down to 1
     */
    public int factorial(int depth) {
        // Zeige an descent visualization
        displayCallStack("factorial(" + depth + ")", callDepth, "DESCENDING");
        callDepth++;

        // SOLUTION TODO 1.1: Base case Implementierung
        // When depth is 0 or 1, we've reached the bottom layer
        if (depth <= 1) {
            callDepth--;
            displayCallStack("factorial(" + depth + ")", callDepth, "BASE_CASE");
            return 1;
        }

        // SOLUTION TODO 1.2: Recursive case Implementierung
        // Multiply current depth by Ergebnis from deeper layer
        int Ergebnis = depth * factorial(depth - 1);

        callDepth--;
        displayCallStack("factorial(" + depth + "): " + Ergebnis, callDepth, "RETURNING");
        return Ergebnis;
    }

    /**
     * SOLUTION: Fibonacci method with energy pattern metaphor
     *
     * Dies demonstriert MULTIPLE recursive calls in one method.
     * Each call branches into TWO more calls (except base cases).
     *
     * CALL TREE VISUALIZATION for fibonacci(4):
     *                    fib(4) = 3
     *                   /          \
     *              fib(3) = 2       fib(2) = 1
     *             /        \        /        \
     *        fib(2) = 1  fib(1)  fib(1)   fib(0)
     *       /        \      |       |         |
     *   fib(1)    fib(0)    1       1         0
     *      |         |
     *      1         0
     *
     * Notice: fib(2) is calculated TWICE, fib(1) is called THREE times!
     * This redundancy makes naive Fibonacci very inefficient for large n.
     *
     * EFFICIENCY HINWEIS:
     * fibonacci(10) → 177 function calls
     * fibonacci(20) → 21,891 function calls
     * fibonacci(40) → 331,160,281 function calls (very slow!)
     *
     * Future lessons will explore memoization to cache Ergebniss and avoid
     * recalculating the same values repeatedly.
     *
     * @param position Position in Fibonacci sequence
     * @return Fibonacci number at that position
     */
    public int fibonacci(int position) {
        // SOLUTION TODO 1.4: Base cases Implementierung
        // First two Fibonacci numbers are defined explicitly
        if (position == 0) {
            return 0;
        }
        if (position == 1) {
            return 1;
        }

        // SOLUTION TODO 1.5: Recursive case Implementierung
        // Each position equals the sum of the previous two positions
        // Note: TWO recursive calls here! This creates a branching tree
        return fibonacci(position - 1) + fibonacci(position - 2);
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
    // SOLUTION NOTES
    // ======================================================================
    //
    // KEY CONCEPTS DEMONSTRATED:
    // ==========================
    //
    // 1. BASE CASE (Critical!):
    //    - Every recursive function MUST have a base case
    //    - Base case stops the recursion (returns without recursing)
    //    - Without base case → infinite recursion → StackOverflowError
    //
    // 2. RECURSIVE CASE:
    //    - Calls the function again with MODIFIED parameters
    //    - Parameters must move toward base case
    //    - Beispiel: factorial(depth - 1) decreases depth toward 1
    //
    // 3. CALL STACK:
    //    - Each recursive call creates a new "stack frame"
    //    - Stack frames are pushed during descent (recursive calls)
    //    - Stack frames are popped during ascent (returns)
    //    - Java has a stack depth limit (typically ~1000-10000 calls)
    //
    // 4. SINGLE vs MULTIPLE RECURSION:
    //    - factorial: ONE recursive call per invocation (linear recursion)
    //    - fibonacci: TWO recursive calls per invocation (tree recursion)
    //    - Tree recursion is exponentially more expensive!
    //
    // 5. EFFICIENCY CONSIDERATIONS:
    //    - factorial(n): n recursive calls (linear)
    //    - fibonacci(n): ~2^n recursive calls (exponential - very slow!)
    //    - For fibonacci(40), you'd have over 300 million calls!
    //
    // COMMON MISTAKES AVOIDED:
    // =========================
    //
    // Mistake 1: Missing base case
    // ❌ public int factorial(int n) {
    //        return n * factorial(n - 1); // Never stops!
    //    }
    //
    // Mistake 2: Base case that's never reached
    // ❌ public int factorial(int n) {
    //        if (n == 5) return 1;  // Only works for n=5!
    //        return n * factorial(n - 1);
    //    }
    //
    // Mistake 3: Not moving toward base case
    // ❌ public int factorial(int n) {
    //        if (n <= 1) return 1;
    //        return n * factorial(n); // n never changes!
    //    }
    //
    // Mistake 4: Forgetting to return the Ergebnis
    // ❌ public int factorial(int n) {
    //        if (n <= 1) return 1;
    //        factorial(n - 1); // Ergebnis is lost!
    //        return n;
    //    }
    //
    // CORRECT MUSTER:
    // ================
    // public int recursiveMethod(int parameter) {
    //     // 1. Check base case first
    //     if (baseCondition) {
    //         return baseValue;
    //     }
    //
    //     // 2. Make recursive call with modified parameter
    //     // 3. Combine Ergebnis and return
    //     return combineWith(recursiveMethod(parameter - 1));
    // }
    //
    // MANUAL TRACING SOLUTIONS:
    // ==========================
    //
    // factorial(3) trace:
    // factorial(3)
    //   → 3 * factorial(2)
    //     → 2 * factorial(1)
    //       → 1 (base case)
    //     ← returns 2 * 1 = 2
    //   ← returns 3 * 2 = 6
    // Ergebnis: 6
    //
    // fibonacci(4) trace:
    // fib(4) = fib(3) + fib(2)
    // fib(3) = fib(2) + fib(1)
    // fib(2) = fib(1) + fib(0) = 1 + 0 = 1
    // fib(1) = 1 (base case)
    // So: fib(3) = 1 + 1 = 2
    // And: fib(2) = 1 (calculated again)
    // Therefore: fib(4) = 2 + 1 = 3
    //
    // Total calls for fibonacci(4): 9 function calls
    // (Much redundancy - fib(2) calculated twice, fib(1) three times!)
    //
    // ======================================================================
}
