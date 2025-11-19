/**
 * Übung 2: Selection Sort Implementierung
 * Sol 278-293 (16 Sols)
 *
 * Lernfokus:
 * - Finding minimum element in unsorted portion
 * - Maintaining sorted/unsorted boundary
 * - Single swap per pass (more efficient than Bubble Sort in practice)
 * - Index tracking for minimum element position
 * - Understanding the "select and place" pattern
 *
 * Time Estimate: 45-60 Minuten
 * Scaffolding Level: Moderate (40% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 7: Sorting Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise02 {

    public static void main(String[] args) {
        System.out.println("=== SUPPLY INVENTORY SORTING - SELECTION SORT ===\n");

        Exercise02 mission = new Exercise02();

        // Test data: Supply crate IDs (need to be organized)
        // WHY unsorted: Crates assigned IDs as they arrive, not in order
        int[] supplyIDs = {305, 102, 458, 201, 389, 156};

        System.out.println("[SOL 278] SUPPLY INVENTORY SORTING - Selection Sort");
        System.out.println("================================================");
        System.out.println("Organize supply crates by ID for efficient retrieval");
        System.out.println("Lower IDs should be first for quick access\n");
        System.out.println("Original supply IDs:");
        mission.displayArray(supplyIDs);
        System.out.println("================================================\n");

        // Perform Selection Sort with trace
        mission.selectionSort(supplyIDs);

        System.out.println("\nSorted supply IDs:");
        mission.displayArray(supplyIDs);
        System.out.println("================================================");
        System.out.println("[SOL 293] MISSIONSSTATUS: Inventory organized");
        System.out.println("================================================");

        System.out.println("\n=== Übung 2 Complete ===");
    }

    // ======================================================================
    // TODO SECTION: IMPLEMENT THESE METHODS
    // ======================================================================

    /**
     * TODO 2.1, 2.2, 2.3, 2.4, 2.5: Implementiere Selection Sort
     *
     * Selection Sort works by finding the minimum element in the unsorted
     * portion and swapping it to the end of the sorted portion.
     *
     * ALGORITHM OVERVIEW:
     * - Maintains a sorted/unsorted boundary that gZeiles from left to right
     * - Each pass: find minimum in unsorted portion, swap to sorted boundary
     * - After each pass, sorted portion gZeiles by one element
     *
     * WHY Selection Sort:
     * - Only ONE swap per pass (vs Bubble Sort's many swaps)
     * - Clear sorted/unsorted boundary visualization
     * - Predictable performance (always same number of comparisons)
     *
     * KEY DIFFERENCE from Bubble Sort:
     * - Bubble Sort: Repeatedly swaps adjacent pairs
     * - Selection Sort: Finds minimum, then ONE swap to correct position
     *
     * ALGORITHM STEPS:
     *
     * TODO 2.1: Implementiere outer loop to establish sorted boundary
     * - Schleife von i = 0 to array.length - 1
     * - Variable i represents: end of sorted portion (sorted boundary)
     * - Elements before i are sorted, elements from i onward are unsorted
     *
     * TODO 2.2: Finde index of minimum element in unsorted portion
     * - Initialisiere minIndex = i (assume first unsorted element is minimum)
     * - Schleife von j = i + 1 to array.length (check rest of unsorted portion)
     * - If array[j] < array[minIndex], update minIndex = j
     * - CRITICAL: Compare with array[minIndex], NOT array[i]!
     *
     * TODO 2.3: Swap minimum element to its correct position
     * - After finding minIndex, swap array[i] with array[minIndex]
     * - This places the minimum at the end of the sorted portion
     * - Only swap if minIndex != i (optimization: skip swap if already in position)
     *
     * TODO 2.4: Zeige an sorted boundary gZeileth after each pass
     * - Drucke array state after each swap
     * - Show how many elements are now sorted: "(sorted: " + (i + 1) + ")"
     * - This visualization helps understand the sorted/unsorted boundary
     *
     * TODO 2.5: Complete Implementierung integrating all parts
     * - You're implementing the vollständig method by following TODOs 2.1-2.4
     * - Study the pattern: outer loop → find minimum → swap → display
     *
     * IMPLEMENTATION STRUCTURE:
     *
     * for (int i = 0; i < array.length - 1; i++) {
     *     Display: "[SOL " + (280 + i * 2) + "] Pass " + (i + 1) + ":"
     *
     *     TODO 2.2: Finde minimum in unsorted portion
     *     int minIndex = i;
     *     for (int j = i + 1; j < array.length; j++) {
     *         if (array[j] < array[minIndex]) {
     *             minIndex = j;
     *         }
     *     }
     *
     *     TODO 2.3: Swap minimum to correct position
     *     if (minIndex != i) {
     *         swap(array, i, minIndex);
     *     }
     *
     *     TODO 2.4: Zeige an progress
     *     Show array and sorted count
     * }
     *
     * TODO 2.6: Compare with Bubble Sort conceptually (discussion comment)
     * After implementing, add a comment comparing:
     * - Number of swaps per pass (Selection: 1, Bubble: many)
     * - Predictability (Selection: always same comparisons)
     * - Visual clarity (Selection: clear sorted boundary)
     *
     * EXPECTED BEHAVIOR:
     * Input:  [305, 102, 458, 201, 389, 156]
     * Pass 1: [102, 305, 458, 201, 389, 156]  (sorted: 1)
     * Pass 2: [102, 156, 458, 201, 389, 305]  (sorted: 2)
     * Pass 3: [102, 156, 201, 458, 389, 305]  (sorted: 3)
     * Pass 4: [102, 156, 201, 305, 389, 458]  (sorted: 4)
     * Pass 5: [102, 156, 201, 305, 389, 458]  (sorted: 5)
     * Ausgabe: [102, 156, 201, 305, 389, 458]
     *
     * @param array Array to sort (modified in-place)
     */
    public void selectionSort(int[] array) {
        // TODO 2.1: Implementiere outer loop to establish sorted boundary
        // HINWEIS: for (int i = 0; i < array.length - 1; i++)
        // HINWEIS: Print: "[SOL " + (280 + i * 2) + "] Pass " + (i + 1) + ":"

            // TODO 2.2: Finde index of minimum element in unsorted portion
            // HINWEIS: int minIndex = i;
            // HINWEIS: for (int j = i + 1; j < array.length; j++)
            // HINWEIS: if (array[j] < array[minIndex]) { minIndex = j; }

            // TODO 2.3: Swap minimum element to its correct position
            // HINWEIS: if (minIndex != i) { swap(array, i, minIndex); }

            // TODO 2.4: Zeige an sorted boundary gZeileth after each pass
            // HINWEIS: System.out.print("After pass " + (i + 1) + ": ");
            // HINWEIS: displayArray(array);
            // HINWEIS: System.out.println("  (sorted: " + (i + 1) + ")");

        // TODO 2.6: Add comparison comment with Bubble Sort
        // COMPARISON: Selection Sort vs Bubble Sort
        // - Selection Sort: ONE swap per pass (finds minimum first)
        // - Bubble Sort: MANY swaps per pass (swaps adjacent pairs repeatedly)
        // - Selection Sort: Clear sorted boundary (gZeiles from left)
        // - Bubble Sort: Sorted portion gZeiles from right
        // - Both are quadratic: roughly n² comparisons for n elements

        // Your code here
    }

    /**
     * Swap helper method (from Übung 1)
     *
     * WHY needed: Selection Sort requires swapping minimum element to position
     * Same three-step pattern as Bubble Sort
     *
     * @param array The array containing elements to swap
     * @param i Index of erstes Element
     * @param j Index of second element
     */
    public void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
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
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    // ======================================================================
    // TEST METHODS (for verification)
    // ======================================================================

    /**
     * Test 1: Basic Selection Sort correctness on unsorted data
     */
    public void testSelectionSortCorrectness() {
        System.out.println("\n=== TEST 1: Selection Sort Correctness ===");

        int[] testArray = {305, 102, 458, 201, 389, 156};
        System.out.print("Original: ");
        displayArray(testArray);

        selectionSort(testArray);

        System.out.print("Sorted: ");
        displayArray(testArray);

        // Verify sorted order
        boolean isSorted = wahr;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = falsch;
                break;
            }
        }

        System.out.println("Ergebnis: " + (isSorted ? "PASS - Array correctly sorted" : "FAIL - Array not sorted"));
    }

    /**
     * Test 2: Minimum-finding logic verification
     */
    public void testMinimumFinding() {
        System.out.println("\n=== TEST 2: Minimum Finding Logic ===");

        int[] testArray = {305, 102, 458, 201, 389, 156};
        System.out.print("Test array: ");
        displayArray(testArray);

        // Manually find minimum (should be 102 at index 1)
        int minIndex = 0;
        for (int j = 1; j < testArray.length; j++) {
            if (testArray[j] < testArray[minIndex]) {
                minIndex = j;
            }
        }

        System.out.println("Minimum element: " + testArray[minIndex] + " at index " + minIndex);
        System.out.println("Ergebnis: " + (testArray[minIndex] == 102 && minIndex == 1 ? "PASS - Minimum correctly found" : "FAIL"));
    }

    /**
     * Test 3: Worst case - reverse-sorted array
     */
    public void testReverseSorted() {
        System.out.println("\n=== TEST 3: Reverse Sorted Array (Worst Case) ===");

        int[] testArray = {500, 400, 300, 200, 100};
        System.out.print("Original (reverse order): ");
        displayArray(testArray);

        selectionSort(testArray);

        System.out.print("After sort: ");
        displayArray(testArray);

        boolean isSorted = wahr;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = falsch;
                break;
            }
        }

        System.out.println("Ergebnis: " + (isSorted ? "PASS - Worst case handled correctly" : "FAIL"));
    }

    /**
     * Test 4: Partially sorted array
     */
    public void testPartiallySorted() {
        System.out.println("\n=== TEST 4: Partially Sorted Array ===");

        int[] testArray = {100, 300, 200, 400, 350};
        System.out.print("Original (partially sorted): ");
        displayArray(testArray);

        selectionSort(testArray);

        System.out.print("After sort: ");
        displayArray(testArray);

        boolean isSorted = wahr;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = falsch;
                break;
            }
        }

        System.out.println("Ergebnis: " + (isSorted ? "PASS - Partially sorted array handled correctly" : "FAIL"));
    }

    /**
     * Runs all Übung 2 tests
     */
    public void runAllTests() {
        System.out.println("=== RUNNING EXERCISE 2 TESTS ===\n");

        testSelectionSortCorrectness();
        testMinimumFinding();
        testReverseSorted();
        testPartiallySorted();

        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }

    // ======================================================================
    // ERWARTETE AUSGABE
    // ======================================================================
    //
    // === SUPPLY INVENTORY SORTING - SELECTION SORT ===
    //
    // [SOL 278] SUPPLY INVENTORY SORTING - Selection Sort
    // ================================================
    // Organize supply crates by ID for efficient retrieval
    // Lower IDs should be first for quick access
    //
    // Original supply IDs:
    // [305, 102, 458, 201, 389, 156]
    // ================================================
    //
    // [SOL 280] Pass 1:
    // After pass 1: [102, 305, 458, 201, 389, 156]
    //   (sorted: 1)
    // [SOL 282] Pass 2:
    // After pass 2: [102, 156, 458, 201, 389, 305]
    //   (sorted: 2)
    // [SOL 284] Pass 3:
    // After pass 3: [102, 156, 201, 458, 389, 305]
    //   (sorted: 3)
    // [SOL 286] Pass 4:
    // After pass 4: [102, 156, 201, 305, 389, 458]
    //   (sorted: 4)
    // [SOL 288] Pass 5:
    // After pass 5: [102, 156, 201, 305, 389, 458]
    //   (sorted: 5)
    //
    // Sorted supply IDs:
    // [102, 156, 201, 305, 389, 458]
    // ================================================
    // [SOL 293] MISSIONSSTATUS: Inventory organized
    // ================================================
    //
    // === Übung 2 Complete ===
    //
    // ======================================================================

    // ======================================================================
    // ADDITIONAL TEST CASES (try these after completing the TODOs)
    // ======================================================================
    //
    // Test Case 1: Default unsorted array
    // int[] test1 = {305, 102, 458, 201, 389, 156};
    // Expected: [102, 156, 201, 305, 389, 458]
    //
    // Test Case 2: Reverse-sorted array (worst case)
    // int[] test2 = {500, 400, 300, 200, 100};
    // Expected: [100, 200, 300, 400, 500]
    //
    // Test Case 3: Partially-sorted array
    // int[] test3 = {100, 300, 200, 400, 350};
    // Expected: [100, 200, 300, 350, 400]
    //
    // ======================================================================

    // ======================================================================
    // REFLEXIONSFRAGEN (Answer these after completing the exercise)
    // ======================================================================
    //
    // 1. Why do wir brauchen to track minIndex separately from the loop variable j?
    //    Think about: What if we compared with array[i] instead of array[minIndex]?
    //
    // 2. How is the sorted/unsorted boundary verschieden von Bubble Sort?
    //    Think about: Which direction does the sorted portion gZeile?
    //
    // 3. Why does Selection Sort make fewer swaps than Bubble Sort?
    //    Think about: How many swaps per pass in each algorithm?
    //
    // 4. What does "sorted: 3" mean after pass 3?
    //    Think about: How many elements are in their final positions?
    //
    // 5. Why initialize minIndex = i at the start of each pass?
    //    Think about: What element are we starting with as "assumed minimum"?
    //
    // 6. What happens if minIndex == i after finding minimum?
    //    Think about: Is the swap necessary? Why or why not?
    //
    // 7. Compare Selection Sort to Bubble Sort:
    //    - Which has fewer swaps per pass?
    //    - Which has clearer sorted boundary visualization?
    //    - Which would you choose for a small array? Why?
    //
    // 8. Is Selection Sort more efficient than Bubble Sort?
    //    Think about: Number of comparisons vs number of swaps
    //
    // ======================================================================
}
