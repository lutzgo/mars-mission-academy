/**
 * Ãœbung 2 SOLUTION: Binary Search Implementierung
 * Sol 221-233 (12-13 Sols)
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
public class Exercise02_LÃ¶sung {

    public static void main(String[] args) {
        System.out.println("=== RESOURCE COORDINATE LOOKUP ===\n");

        Exercise02_LÃ¶sung mission = new Exercise02_LÃ¶sung();

        // Test data: Resource IDs (SORTED in ascending order)
        // WHY sorted: Manifest organized by ID for efficient lookup
        int[] sortedResourceIDs = {1012, 1045, 1203, 1507, 1850, 2001, 2145, 2403, 2756, 3001};

        System.out.println("[SOL 221] RESOURCE MANIFEST - BINARY SEARCH");
        System.out.println("================================================");
        System.out.println("Resource IDs (SORTED ascending):");
        mission.displayArray(sortedResourceIDs);
        System.out.println("Total resources: " + sortedResourceIDs.length);
        System.out.println("================================================\n");

        // Test TODO 2.1: Basic binary search
        System.out.println("[SOL 223] Test 1: Finde Resource ID 1507");
        int Ergebnis1 = mission.findResourceID(sortedResourceIDs, 1507);
        if (Ergebnis1 != -1) {
            System.out.println("  Ergebnis: Found at index " + Ergebnis1);
            System.out.println("  Resource ID: " + sortedResourceIDs[Ergebnis1]);
        } else {
            System.out.println("  Ergebnis: Not found");
        }
        System.out.println();

        // Test TODO 2.2: Binary search with trace
        System.out.println("[SOL 225] Test 2: Finde Resource ID 2145 (with trace)");
        int Ergebnis2 = mission.findResourceIDWithTrace(sortedResourceIDs, 2145);
        if (Ergebnis2 != -1) {
            System.out.println("  Final Ergebnis: Found at index " + Ergebnis2);
        } else {
            System.out.println("  Final Ergebnis: Not found");
        }
        System.out.println();

        // Test not found case
        System.out.println("[SOL 227] Test 3: Finde non-existent Resource ID 1999");
        int Ergebnis3 = mission.findResourceIDWithTrace(sortedResourceIDs, 1999);
        if (Ergebnis3 != -1) {
            System.out.println("  Final Ergebnis: Found at index " + Ergebnis3);
        } else {
            System.out.println("  Final Ergebnis: Not found (exhausted search space)");
        }
        System.out.println();

        // Test edge cases
        System.out.println("[SOL 229] Test 4: Edge case - Erstes Element (ID 1012)");
        int Ergebnis4 = mission.findResourceID(sortedResourceIDs, 1012);
        System.out.println("  Ergebnis: " + (Ergebnis4 != -1 ? "Found at index " + Ergebnis4 : "Not found"));
        System.out.println();

        System.out.println("[SOL 231] Test 5: Edge case - Last element (ID 3001)");
        int Ergebnis5 = mission.findResourceID(sortedResourceIDs, 3001);
        System.out.println("  Ergebnis: " + (Ergebnis5 != -1 ? "Found at index " + Ergebnis5 : "Not found"));
        System.out.println();

        // Test TODO 2.3: Demonstrate failure on unsorted data
        System.out.println("[SOL 233] Test 6: CRITICAL DEMONSTRATION - Binary search on UNSORTED data");
        mission.demonstrateSortedRequirement();

        System.out.println("\n================================================");
        System.out.println("[SOL 233] BINARY SEARCH TESTING COMPLETE");
        System.out.println("================================================");

        System.out.println("\n=== Ãœbung 2 Complete ===");
    }

    /**
     * TODO 2.1 SOLUTION: Binary search returning index
     *
     * WHY this Implementierung:
     * - Divide-and-conquer: eliminates half the search space each iteration
     * - Uses While-Schleife because number of iterations is unknown
     * - low and high define the boundaries of the current search space
     * - mid is recalculated each iteration as search space shrinks
     *
     * WHY low <= high:
     * - Continues while there are elements to check
     * - When low > high, we've exhausted the search space
     * - Equal case (low == high) checks the last remaining element
     *
     * WHY mid + 1 and mid - 1:
     * - We already checked array[mid]
     * - Must exclude it from next search or risk infinite loop
     * - Using just mid without +1/-1 causes boundary to not move
     *
     * Performance:
     * - Best case: O(1) - target at middle on first check
     * - Worst case: O(log n) - requires log2(n) iterations
     * - Average case: O(log n) - much faster than linear O(n)
     * - Beispiel: 1000 elements needs ~10 iterations max (2^10 = 1024)
     *
     * @param sortedArray Array to search (MUST BE SORTED!)
     * @param target Value to find
     * @return Index where value is found, or -1 if not found
     */
    public int findResourceID(int[] sortedArray, int target) {
        // WHY low = 0: Start at beginning of array
        int low = 0;

        // WHY high = length - 1: Start at end of array (zero-indexed)
        int high = sortedArray.length - 1;

        // WHY while low <= high: Continue while search space is non-empty
        while (low <= high) {
            // WHY (low + high) / 2: Finde middle element of current search space
            // Java integer division automatically truncates (no need for Math.floor)
            int mid = (low + high) / 2;

            // Check if middle element matches target
            if (sortedArray[mid] == target) {
                // WHY return mid: Found the target, return its index
                return mid;
            }

            // If middle is too small, target must be in upper half
            else if (sortedArray[mid] < target) {
                // WHY mid + 1: Already checked mid, search upper half [mid+1, high]
                // Excluding mid prevents infinite loop when low == mid
                low = mid + 1;
            }

            // If middle is too large, target must be in lower half
            else {
                // WHY mid - 1: Already checked mid, search lower half [low, mid-1]
                // Excluding mid prevents infinite loop when high == mid
                high = mid - 1;
            }
        }

        // WHY return -1: Exited loop without finding target
        // low > high means search space is empty
        // -1 is sentinel value meaning "not found"
        return -1;
    }

    /**
     * TODO 2.2 SOLUTION: Binary search with trace output
     *
     * WHY trace output:
     * - Educational: zeigt algorithm working step-by-step
     * - Debugging: helps identify logic errors
     * - Understanding: visualizes how search space shrinks
     * - Performance visualization: see iteration count
     *
     * This is the EXACT SAME algorithm as TODO 2.1, but with added
     * print statements inside the loop to show each step.
     *
     * WHY iteration counter:
     * - Shows how few iterations binary search needs
     * - Demonstriert O(log n) efficiency visually
     * - Helps students appreciate the algorithm's power
     *
     * @param sortedArray Array to search (MUST BE SORTED!)
     * @param target Value to find
     * @return Index where value is found, or -1 if not found
     */
    public int findResourceIDWithTrace(int[] sortedArray, int target) {
        int low = 0;
        int high = sortedArray.length - 1;

        // WHY iteration counter: Track number of steps for educational purposes
        int iteration = 0;

        while (low <= high) {
            // WHY increment first: iteration 1 is more intuitive than iteration 0
            iteration++;

            int mid = (low + high) / 2;

            // TRACE OUTPUT: Show current state of algorithm
            System.out.println("  Iteration " + iteration + ": low=" + low + ", high=" + high + ", mid=" + mid);
            System.out.println("    array[mid]=" + sortedArray[mid] + ", target=" + target);

            if (sortedArray[mid] == target) {
                // TRACE: Show successful completion
                System.out.println("    ’ FOUND at index " + mid);
                return mid;
            }
            else if (sortedArray[mid] < target) {
                // TRACE: Show search direction
                System.out.println("    ’ " + sortedArray[mid] + " < " + target + ", search UPPER half");
                low = mid + 1;
            }
            else {
                // TRACE: Show search direction
                System.out.println("    ’ " + sortedArray[mid] + " > " + target + ", search LOWER half");
                high = mid - 1;
            }
        }

        // TRACE: Show loop termination
        System.out.println("  Loop terminated: low=" + low + ", high=" + high + " (low > high)");
        System.out.println("    ’ Not found in array");
        return -1;
    }

    /**
     * TODO 2.3 SOLUTION: Demonstrate why binary search requires sorted data
     *
     * WHY this demonstration:
     * - Critical pitfall #1: Using binary search on unsorted data
     * - Shows that binary search can FAIL SILENTLY on unsorted data
     * - Returns wrong Ergebnis without error - very dangerous!
     * - Reinforces the SORTED DATA requirement
     *
     * How binary search fails on unsorted data:
     * - Comparison logic assumes order: if mid < target, target must be in upper half
     * - But if array is unsorted, this assumption is FALSE
     * - Binary search eliminates sections that might contain the target
     * - Ergebnis: falsch negatives (says "not found" when item exists)
     *
     * KEY LESSON:
     * Always verify or document that data is sorted before using binary search!
     */
    public void demonstrateSortedRequirement() {
        System.out.println("================================================");
        System.out.println("WICHTIG: Why binary search REQUIRES sorted data");
        System.out.println("================================================\n");

        // WHY unsorted: Deliberately shuffle order to show failure
        // Same IDs as sorted array, but mixed up
        int[] unsortedIDs = {1507, 1012, 2403, 1045, 3001, 1203, 2145};

        System.out.println("Unsorted Resource IDs:");
        displayArray(unsortedIDs);
        System.out.println();

        // WHY pick 1045: It IS in the array at index 3
        // Binary search should find it, but won't because array is unsorted
        int target = 1045;
        System.out.println("Suche for: " + target + " (which IS in array at index 3)");
        System.out.println();

        // WHY trace the search: Show step-by-step how it goes wrong
        System.out.println("Binary search execution:");
        int Ergebnis = findResourceIDWithTrace(unsortedIDs, target);
        System.out.println();

        // Explain the Ergebnis
        if (Ergebnis == -1) {
            System.out.println("Ergebnis: NOT FOUND (returned -1)");
            System.out.println();
            System.out.println("WHY IT FAILED:");
            System.out.println("  - Binary search ASSUMES sorted order for comparison logic");
            System.out.println("  - When array[mid] < target, it assumes target is in UPPER half");
            System.out.println("  - But in unsorted data, this assumption is WRONG");
            System.out.println("  - Binary search eliminated the section containing " + target);
            System.out.println();
            System.out.println("CRITICAL LESSON:");
            System.out.println("   NEVER use binary search on unsorted data!");
            System.out.println("   ALWAYS verify data is sorted first");
            System.out.println("   If unsorted, use linear search instead");
            System.out.println("   Or sort the data first (Lesson 7)");
        } else {
            System.out.println("Ergebnis: Found at index " + Ergebnis);
            System.out.println("(Got lucky this time - but Ergebnis is unreliable!)");
            System.out.println();
            System.out.println("WARNUNG:");
            System.out.println("  - Even if binary search sometimes works on unsorted data");
            System.out.println("  - It's NOT guaranteed to work correctly");
            System.out.println("  - Different search targets will produce different (wrong) Ergebniss");
            System.out.println("  - ALWAYS ensure data is sorted before using binary search!");
        }

        System.out.println("\n================================================");
    }

    /**
     * Helper method to display array contents.
     *
     * WHY utility method: Avoid repeating display code
     * Same pattern as Ãœbung 1 for consistency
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
}
