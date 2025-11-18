/**
 * Übung 2: Binary Search Implementierung
 * Sol 221-233 (12-13 Sols)
 *
 * Lernfokus:
 * - Divide-and-conquer algorithm pattern
 * - Mid-point calculation: mid = (low + high) / 2
 * - Boundary updates: low = mid + 1, high = mid - 1
 * - While-Schleife condition: low <= high
 * - Sorted data requirement (CRITICAL!)
 * - Algorithm tracing for educational understanding
 *
 * Time Estimate: 45-60 Minuten
 * Scaffolding Level: Moderate (40% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 6: Searching Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise02 {

    public static void main(String[] args) {
        System.out.println("=== RESOURCE COORDINATE LOOKUP ===\n");

        Exercise02 mission = new Exercise02();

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

        System.out.println("\n=== Übung 2 Complete ===");
    }

    // ======================================================================
    // TODO SECTION: IMPLEMENT THESE METHODS
    // ======================================================================

    /**
     * TODO 2.1: Implementiere binary search returning index
     *
     * Binary search uses "divide and conquer":
     * 1. Check middle element
     * 2. If match, return its index
     * 3. If middle < target, search upper half
     * 4. If middle > target, search lower half
     * 5. Repeat until found or no elements left
     *
     * CRITICAL: Array MUST be sorted!
     *
     * STEPS:
     * 1. Initialisiere low = 0 and high = array.length - 1
     * 2. Loop while low <= high:
     *    a. Berechne mid = (low + high) / 2
     *    b. If array[mid] == target, return mid (found!)
     *    c. If array[mid] < target, set low = mid + 1 (search upper half)
     *    d. If array[mid] > target, set high = mid - 1 (search lower half)
     * 3. After loop, return -1 (not found)
     *
     * WHY binary search:
     * - Much faster than linear search for large sorted data
     * - Eliminates half the possibilities each iteration
     * - 1000 items: linear=1000 checks max, binary=~10 checks max
     *
     * WHY mid + 1 and mid - 1:
     * - We already checked array[mid]
     * - Must exclude it from next search
     * - Using just mid (without +1/-1) can cause infinite loop!
     *
     * WHY low <= high:
     * - Continues while search space is non-empty
     * - When low > high, we've eliminated all possibilities
     *
     * EXPECTED BEHAVIOR:
     * - On sorted [1012, 1045, 1203, 1507, 1850], find 1203 → returns 2
     * - On sorted [1012, 1045, 1203, 1507, 1850], find 1999 → returns -1
     *
     * @param sortedArray Array to search (MUST BE SORTED!)
     * @param target Value to find
     * @return Index where value is found, or -1 if not found
     */
    public int findResourceID(int[] sortedArray, int target) {
        // ZU ERLEDIGEN: Implementiere binary search here
        // HINWEIS: int low = 0;
        // HINWEIS: int high = sortedArray.length - 1;
        // HINWEIS: while (low <= high) { ... }
        // HINWEIS: int mid = (low + high) / 2;
        // HINWEIS: Compare sortedArray[mid] with target
        // HINWEIS: Aktualisiere low or high based on comparison
        // HINWEIS: Don't forget to return -1 after the loop!

        return -1;  // Placeholder - replace with your Implementierung
    }

    /**
     * TODO 2.2: Implementiere binary search with trace output
     *
     * This method is the SAME algorithm as TODO 2.1, but with added
     * print statements to show how the algorithm works step-by-step.
     *
     * Add these trace outputs INSIDE the While-Schleife:
     * - Drucke iteration number
     * - Drucke low, high, mid values
     * - Drucke array[mid] value
     * - Drucke which half we're searching next
     *
     * WHY tracing:
     * - Educational: see algorithm working in real-time
     * - Debugging: identify where logic goes wrong
     * - Understanding: visualize how search space shrinks
     *
     * EXAMPLE TRACE OUTPUT:
     * Iteration 1: low=0, high=9, mid=4
     *   array[mid]=1850, target=2145
     *   → 1850 < 2145, search UPPER half
     * Iteration 2: low=5, high=9, mid=7
     *   array[mid]=2403, target=2145
     *   → 2403 > 2145, search LOWER half
     * Iteration 3: low=5, high=6, mid=5
     *   array[mid]=2001, target=2145
     *   → 2001 < 2145, search UPPER half
     * Iteration 4: low=6, high=6, mid=6
     *   array[mid]=2145, target=2145
     *   → FOUND at index 6
     *
     * @param sortedArray Array to search (MUST BE SORTED!)
     * @param target Value to find
     * @return Index where value is found, or -1 if not found
     */
    public int findResourceIDWithTrace(int[] sortedArray, int target) {
        // ZU ERLEDIGEN: Implementiere binary search with trace output
        // HINWEIS: Gleich wie TODO 2.1, but add print statements inside the loop
        // HINWEIS: Track iteration count: int iteration = 0; then iteration++
        // HINWEIS: Drucke iteration, low, high, mid, array[mid] each iteration
        // HINWEIS: Drucke which direction you're searching (upper/lower half)

        return -1;  // Placeholder
    }

    /**
     * TODO 2.3: Demonstrate why binary search requires sorted data
     *
     * Diese Methode zeigt what happens when you use binary search on
     * UNSORTED data. It should:
     *
     * 1. Create an UNSORTED array (mix up the order)
     * 2. Try to find a value that IS in the array using binary search
     * 3. Show that it returns -1 (not found) even though the value exists
     * 4. Explain WHY it failed
     *
     * STEPS:
     * 1. Create unsorted array: {1507, 1012, 2403, 1045, 3001, 1203, 2145}
     * 2. Pick a target that IS in the array (e.g., 1045 at index 3)
     * 3. Call findResourceID() on the unsorted array
     * 4. Drucke the Ergebnis
     * 5. Explain that binary search REQUIRES sorted data
     *
     * WHY this matters:
     * - Pitfall #1: Using binary search on unsorted data
     * - Binary search assumes order for comparison logic
     * - If data isn't sorted, comparisons are meaningless
     * - Ergebnis: Wrong answers or falsch negatives
     *
     * KEY LESSON:
     * Always verify data is sorted before using binary search!
     * If unsorted, either:
     * - Use linear search, or
     * - Sort first (you'll learn sorting in Lesson 7)
     */
    public void demonstrateSortedRequirement() {
        System.out.println("================================================");
        System.out.println("WICHTIG: Why binary search REQUIRES sorted data");
        System.out.println("================================================\n");

        // ZU ERLEDIGEN: Create an UNSORTED array
        // HINWEIS: int[] unsortedIDs = {1507, 1012, 2403, 1045, 3001, 1203, 2145};

        // ZU ERLEDIGEN: Drucke the unsorted array
        // HINWEIS: System.out.println("Unsorted Resource IDs:");
        // HINWEIS: displayArray(unsortedIDs);

        // ZU ERLEDIGEN: Pick a target that IS in the array (e.g., 1045)
        // HINWEIS: int target = 1045;
        // HINWEIS: System.out.println("Suche for: " + target + " (which IS at index 3)");

        // ZU ERLEDIGEN: Try binary search on unsorted data
        // HINWEIS: int Ergebnis = findResourceID(unsortedIDs, target);

        // ZU ERLEDIGEN: Show the Ergebnis and explain
        // HINWEIS: if (Ergebnis == -1) {
        //           System.out.println("Ergebnis: NOT FOUND (even though value exists!)");
        //           System.out.println("WARUM: Binary search assumes sorted order");
        //           System.out.println("  The comparison logic breaks down on unsorted data");
        //           System.out.println("LESSON: ALWAYS verify data is sorted first!");
        //       }

        System.out.println("\n(Demonstration placeholder - implement this method)");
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
    // ERWARTETE AUSGABE (partial - yours may vary based on trace Implementierung)
    // ======================================================================
    //
    // === RESOURCE COORDINATE LOOKUP ===
    //
    // [SOL 221] RESOURCE MANIFEST - BINARY SEARCH
    // ================================================
    // Resource IDs (SORTED ascending):
    //   [1012, 1045, 1203, 1507, 1850, 2001, 2145, 2403, 2756, 3001]
    // Total resources: 10
    // ================================================
    //
    // [SOL 223] Test 1: Finde Resource ID 1507
    //   Ergebnis: Found at index 3
    //   Resource ID: 1507
    //
    // [SOL 225] Test 2: Finde Resource ID 2145 (with trace)
    // Iteration 1: low=0, high=9, mid=4
    //   array[mid]=1850, target=2145
    //   → 1850 < 2145, search UPPER half
    // Iteration 2: low=5, high=9, mid=7
    //   array[mid]=2403, target=2145
    //   → 2403 > 2145, search LOWER half
    // Iteration 3: low=5, high=6, mid=5
    //   array[mid]=2001, target=2145
    //   → 2001 < 2145, search UPPER half
    // Iteration 4: low=6, high=6, mid=6
    //   array[mid]=2145, target=2145
    //   → FOUND at index 6
    //   Final Ergebnis: Found at index 6
    //
    // [SOL 227] Test 3: Finde non-existent Resource ID 1999
    // Iteration 1: low=0, high=9, mid=4
    //   array[mid]=1850, target=1999
    //   → 1850 < 1999, search UPPER half
    // Iteration 2: low=5, high=9, mid=7
    //   array[mid]=2403, target=1999
    //   → 2403 > 1999, search LOWER half
    // Iteration 3: low=5, high=6, mid=5
    //   array[mid]=2001, target=1999
    //   → 2001 > 1999, search LOWER half
    // Iteration 4: low=5, high=4
    //   → Loop terminates (low > high)
    //   Final Ergebnis: Not found (exhausted search space)
    //
    // [SOL 229] Test 4: Edge case - Erstes Element (ID 1012)
    //   Ergebnis: Found at index 0
    //
    // [SOL 231] Test 5: Edge case - Last element (ID 3001)
    //   Ergebnis: Found at index 9
    //
    // [SOL 233] Test 6: CRITICAL DEMONSTRATION - Binary search on UNSORTED data
    // ================================================
    // WICHTIG: Why binary search REQUIRES sorted data
    // ================================================
    //
    // (Your demonstration output here)
    //
    // ================================================
    // [SOL 233] BINARY SEARCH TESTING COMPLETE
    // ================================================
    //
    // === Übung 2 Complete ===
    //
    // ======================================================================

    // ======================================================================
    // REFLEXIONSFRAGEN (Answer these after completing the exercise)
    // ======================================================================
    //
    // 1. Why does binary search require sorted data?
    //    Think about: How does the algorithm decide which half to search?
    //
    // 2. What happens if you use low = mid or high = mid (without +1/-1)?
    //    Think about: Can the search space shrink? Can you get stuck?
    //
    // 3. Why is binary search faster than linear search for large arrays?
    //    Think about: How many elements are eliminated each iteration?
    //
    // 4. For an array of 1000 items, how many iterations does binary search need (worst case)?
    //    Think about: Each iteration cuts the search space in half
    //    Hint: 2^10 = 1024, so about 10 iterations
    //
    // 5. When would linear search be better than binary search?
    //    Think about: What are the requirements and trade-offs?
    //
    // 6. What does it mean when low > high in binary search?
    //    Think about: What does this say about the search space?
    //
    // 7. How does the trace output help you understand the algorithm?
    //    Think about: What patterns do you notice in how low/high change?
    //
    // ======================================================================
}
