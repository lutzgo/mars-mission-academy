/**
 * Übung 1: Linear Search Basics
 * Sol 213-220 (7-8 Sols)
 *
 * Lernfokus:
 * - Sequential Array-Durchlauf with For-Schleifes
 * - Index-based return pattern (return i or -1)
 * - Early termination with break statement
 * - Boolean variant of linear search
 * - Handling "item not found" cases
 *
 * Time Estimate: 30-40 Minuten
 * Scaffolding Level: Heavy (60% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 6: Searching Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01 {

    public static void main(String[] args) {
        System.out.println("=== ROVER LOG ANOMALY SEARCH ===\n");

        Exercise01 mission = new Exercise01();

        // Test data: Rover activity log codes (chronological, unsorted)
        // WHY unsorted: Recorded as events happen, not organized by type
        int[] activityLog = {101, 205, 142, 308, 456, 142, 789, 923, 104, 142};

        System.out.println("[SOL 213] ROVER ACTIVITY LOG ANALYSIS");
        System.out.println("================================================");
        System.out.println("Activity codes recorded (chronological order):");
        mission.displayArray(activityLog);
        System.out.println("Total log entries: " + activityLog.length);
        System.out.println("================================================\n");

        // Test TODO 1.1: Basic linear search
        System.out.println("[SOL 214] Test 1: Finde error code 142");
        int Ergebnis1 = mission.findActivityCode(activityLog, 142);
        if (Ergebnis1 != -1) {
            System.out.println("  Ergebnis: Found at log entry " + Ergebnis1);
            System.out.println("  Activity code: " + activityLog[Ergebnis1]);
        } else {
            System.out.println("  Ergebnis: Not found in logs");
        }
        System.out.println();

        // Test TODO 1.2: Search with early termination demonstration
        System.out.println("[SOL 216] Test 2: Finde code 789 (demonstrating early termination)");
        int Ergebnis2 = mission.findActivityCode(activityLog, 789);
        if (Ergebnis2 != -1) {
            System.out.println("  Ergebnis: Found at log entry " + Ergebnis2);
            System.out.println("  Note: Stopped searching after finding match");
        } else {
            System.out.println("  Ergebnis: Not found in logs");
        }
        System.out.println();

        // Test TODO 1.3: Boolean variant
        System.out.println("[SOL 218] Test 3: Check if code 456 exists");
        boolean exists = mission.activityCodeExists(activityLog, 456);
        System.out.println("  Ergebnis: Code 456 " + (exists ? "EXISTS" : "DOES NOT EXIST") + " in logs");
        System.out.println();

        // Test not found case
        System.out.println("[SOL 220] Test 4: Search for non-existent code 999");
        int Ergebnis3 = mission.findActivityCode(activityLog, 999);
        if (Ergebnis3 != -1) {
            System.out.println("  Ergebnis: Found at log entry " + Ergebnis3);
        } else {
            System.out.println("  Ergebnis: Not found in logs (returned -1)");
        }
        System.out.println();

        System.out.println("================================================");
        System.out.println("[SOL 220] SEARCH ANALYSIS COMPLETE");
        System.out.println("================================================");

        System.out.println("\n=== Übung 1 Complete ===");
    }

    // ======================================================================
    // TODO SECTION: IMPLEMENT THESE METHODS
    // ======================================================================

    /**
     * TODO 1.1: Implementiere linear search returning index
     *
     * Search the activityLog for the targetCode and return its index.
     * If not found, return -1.
     *
     * STEPS:
     * 1. Use a For-Schleife to go through each element: for (int i = 0; i < array.length; i++)
     * 2. Inside the loop, check if array[i] == targetCode
     * 3. If match found, return i immediately
     * 4. After the loop (if we get here), return -1 (not found)
     *
     * WHY linear search:
     * - Activity logs are chronological (sorted by time)
     * - We're searching by activity code (not by time)
     * - From the code perspective, data is unsorted
     * - Must check each entry sequentially
     *
     * WHY return index:
     * - Tells us WHERE in the log the code appears
     * - Index -1 is sentinel value for "not found"
     * - Most flexible return pattern
     *
     * EXPECTED BEHAVIOR:
     * - findActivityCode([101, 205, 142, 308], 142) → returns 2
     * - findActivityCode([101, 205, 142, 308], 999) → returns -1
     *
     * @param array The activity log array (unsorted by code)
     * @param targetCode The code to search for
     * @return Index where code is found, or -1 if not found
     */
    public int findActivityCode(int[] array, int targetCode) {
        // ZU ERLEDIGEN: Implementiere linear search here
        // HINWEIS: Use a For-Schleife: for (int i = 0; i < array.length; i++)
        // HINWEIS: Check if array[i] == targetCode
        // HINWEIS: If match, return i
        // HINWEIS: After loop, return -1

        return -1;  // Placeholder - replace with your Implementierung
    }

    /**
     * TODO 1.2: Understanding early termination
     *
     * Linear search automatically terminates early when it finds the target
     * because we use 'return' inside the loop.
     *
     * This method is intentionally the SAME as TODO 1.1 to demonstrate
     * that the 'return' statement causes early termination.
     *
     * WHY early termination matters:
     * - As soon as we find the target, no need to check remaining elements
     * - Saves time, especially if target is near the beginning
     * - Beispiel: Finding code at index 2 means we don't check indices 3-9
     *
     * ALTERNATIVE PATTERN (using break):
     * You COULD use a break statement instead:
     *   int foundIndex = -1;
     *   for (int i = 0; i < array.length; i++) {
     *       if (array[i] == targetCode) {
     *           foundIndex = i;
     *           break;  // Exit loop early
     *       }
     *   }
     *   return foundIndex;
     *
     * But using 'return' directly is simpler and more common.
     *
     * HINWEIS: This method should have the same Implementierung as TODO 1.1.
     * It's here to help you understand that returning inside the loop
     * IS early termination.
     *
     * @param array The activity log array
     * @param targetCode The code to search for
     * @return Index where code is found, or -1 if not found
     */
    public int findActivityCodeWithEarlyTermination(int[] array, int targetCode) {
        // ZU ERLEDIGEN: Implementiere the same way as TODO 1.1
        // The 'return i' inside the loop IS the early termination!

        return -1;  // Placeholder
    }

    /**
     * TODO 1.3: Implementiere boolean variant of linear search
     *
     * This method answers the question: "Does this code exist in the log?"
     * It returns wahr if found, falsch if not found.
     *
     * STEPS:
     * 1. Use same For-Schleife as before
     * 2. If array[i] == targetCode, return wahr immediately
     * 3. After loop, return falsch (not found)
     *
     * WHY boolean return:
     * - Simpler when you only care about existence, not position
     * - Clearer intent: "does it exist?" rather than "where is it?"
     * - Natural fit for If-Anweisungs: if (activityCodeExists(...)) { ... }
     *
     * WHY less flexible than index return:
     * - Doesn't tell you WHERE the code is
     * - Can't access the element afterward
     * - Can't get context (surrounding entries)
     *
     * WHEN to use:
     * - Simple existence checks
     * - Validation (checking if value is allowed)
     * - Boolean conditions in If-Anweisungs
     *
     * EXPECTED BEHAVIOR:
     * - activityCodeExists([101, 205, 142, 308], 142) → returns wahr
     * - activityCodeExists([101, 205, 142, 308], 999) → returns falsch
     *
     * @param array The activity log array
     * @param targetCode The code to search for
     * @return wahr if code exists, falsch if not found
     */
    public boolean activityCodeExists(int[] array, int targetCode) {
        // ZU ERLEDIGEN: Implementiere boolean variant of linear search
        // HINWEIS: Same algorithm, but return wahr when found
        // HINWEIS: Gib zurück falsch after the loop

        return falsch;  // Placeholder
    }

    // ======================================================================
    // UTILITY METHOD (provided)
    // ======================================================================

    /**
     * Helper method to display array contents.
     * (This is provided - you don't need to modify it)
     *
     * @param array Array to display
     */
    public void displayArray(int[] array) {
        System.out.print("  [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    // ======================================================================
    // ERWARTETE AUSGABE
    // ======================================================================
    //
    // === ROVER LOG ANOMALY SEARCH ===
    //
    // [SOL 213] ROVER ACTIVITY LOG ANALYSIS
    // ================================================
    // Activity codes recorded (chronological order):
    //   [101, 205, 142, 308, 456, 142, 789, 923, 104, 142]
    // Total log entries: 10
    // ================================================
    //
    // [SOL 214] Test 1: Finde error code 142
    //   Ergebnis: Found at log entry 2
    //   Activity code: 142
    //
    // [SOL 216] Test 2: Finde code 789 (demonstrating early termination)
    //   Ergebnis: Found at log entry 6
    //   Note: Stopped searching after finding match
    //
    // [SOL 218] Test 3: Check if code 456 exists
    //   Ergebnis: Code 456 EXISTS in logs
    //
    // [SOL 220] Test 4: Search for non-existent code 999
    //   Ergebnis: Not found in logs (returned -1)
    //
    // ================================================
    // [SOL 220] SEARCH ANALYSIS COMPLETE
    // ================================================
    //
    // === Übung 1 Complete ===
    //
    // ======================================================================

    // ======================================================================
    // REFLEXIONSFRAGEN (Answer these after completing the exercise)
    // ======================================================================
    //
    // 1. Why does linear search work on unsorted data?
    //    Think about: What assumption does it make? Why doesn't it need order?
    //
    // 2. What does returning -1 mean in findActivityCode()?
    //    Think about: Why -1 and not 0? What makes -1 a good sentinel value?
    //
    // 3. When would you prefer activityCodeExists() over findActivityCode()?
    //    Think about: What information do you need? Position or just existence?
    //
    // 4. How does the 'return' statement inside the loop provide early termination?
    //    Think about: What happens when return executes? Does the loop continue?
    //
    // 5. What happens if there are multiple occurrences of the targetCode?
    //    Think about: Does linear search find the first, last, or all occurrences?
    //    Test with code 142 which appears at indices 2, 5, and 9.
    //
    // 6. How would you find ALL occurrences instead of just the first?
    //    Think about: Would du brauchst to modify the return strategy? How?
    //
    // ======================================================================
}
