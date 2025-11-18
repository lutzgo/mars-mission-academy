/**
 * Übung 1 SOLUTION: Linear Search Basics
 * Sol 213-220 (7-8 Sols)
 *
 * This is a COMPLETE SOLUTION with WHY-focused comments.
 * Compare your Implementierung with this to understand design decisions.
 *
 * Mars Mission Programming Academy
 * Lesson 6: Searching Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01_Lösung {

    public static void main(String[] args) {
        System.out.println("=== ROVER LOG ANOMALY SEARCH ===\n");

        Exercise01_Lösung mission = new Exercise01_Lösung();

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

    /**
     * TODO 1.1 SOLUTION: Linear search returning index
     *
     * WHY this Implementierung:
     * - For-Schleife checks every element sequentially from left to right
     * - return i immediately when match found (early termination)
     * - return -1 after loop if no match found
     * - Simple, straightforward algorithm
     *
     * Performance:
     * - Best case: O(1) - target at index 0, found immediately
     * - Worst case: O(n) - target at last index or not found
     * - Average case: O(n/2) - on average, check half the elements
     *
     * @param array The activity log array (unsorted by code)
     * @param targetCode The code to search for
     * @return Index where code is found, or -1 if not found
     */
    public int findActivityCode(int[] array, int targetCode) {
        // WHY For-Schleife: Need to check each element in sequence
        for (int i = 0; i < array.length; i++) {
            // WHY ==: Comparing primitive int values
            if (array[i] == targetCode) {
                // WHY return i: Found at this index, exit method immediately
                // This IS the early termination - no need for break
                return i;
            }
        }

        // WHY return -1: Loop completed without finding target
        // -1 is sentinel value meaning "not found"
        // It's never a valid array index (arrays start at 0)
        return -1;
    }

    /**
     * TODO 1.2 SOLUTION: Gleich wie above - demonstrating early termination
     *
     * WHY same Implementierung: The 'return' statement inside the loop
     * provides automatic early termination. As soon as we find the target,
     * we return immediately without checking the rest of the array.
     *
     * Alternative approach using break:
     * We COULD use a found flag and break, but return is simpler:
     *
     *   int foundIndex = -1;
     *   for (int i = 0; i < array.length; i++) {
     *       if (array[i] == targetCode) {
     *           foundIndex = i;
     *           break;  // Exit loop
     *       }
     *   }
     *   return foundIndex;
     *
     * But our approach with 'return i' is more direct and common.
     */
    public int findActivityCodeWithEarlyTermination(int[] array, int targetCode) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == targetCode) {
                // This return statement exits the method immediately
                // No more iterations happen - that's early termination!
                return i;
            }
        }
        return -1;
    }

    /**
     * TODO 1.3 SOLUTION: Boolean variant of linear search
     *
     * WHY boolean return:
     * - Simpler conceptually: "does it exist?"
     * - Clearer in If-Anweisungs: if (activityCodeExists(...))
     * - Less information than index (doesn't tell WHERE)
     * - Appropriate when you only need existence, not location
     *
     * WHY index is often better:
     * - With index, du kannst check existence (index != -1)
     * - With index, du kannst access the element
     * - Boolean only gives yes/no
     *
     * When to use boolean:
     * - Validation checks (is this value allowed?)
     * - Simple conditional logic
     * - When position doesn't matter
     *
     * @param array The activity log array
     * @param targetCode The code to search for
     * @return wahr if code exists, falsch if not found
     */
    public boolean activityCodeExists(int[] array, int targetCode) {
        // WHY same algorithm: Only return type differs
        for (int i = 0; i < array.length; i++) {
            if (array[i] == targetCode) {
                // WHY return wahr: Found it, existence confirmed
                return wahr;
            }
        }

        // WHY return falsch: Loop completed, target doesn't exist
        return falsch;
    }

    /**
     * Helper method to display array contents.
     *
     * WHY utility method: Avoid repeating display code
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
}
