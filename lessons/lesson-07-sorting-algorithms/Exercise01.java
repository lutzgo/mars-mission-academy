/**
 * Übung 1: Bubble Sort Basics
 * Sol 254-277 (24 Sols)
 *
 * Lernfokus:
 * - Pairwise comparison and swapping mechanics
 * - Nested loop structure (outer loop for passes, inner loop for comparisons)
 * - Swapping with temp variable: temp = a; a = b; b = temp;
 * - Understanding why "largest element bubbles to end" each pass
 * - Loop optimization: inner loop can reduce range each pass
 *
 * Time Estimate: 45-60 Minuten
 * Scaffolding Level: Heavy (60% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 7: Sorting Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01 {

    public static void main(String[] args) {
        System.out.println("=== TASK PRIORITY SORTING - BUBBLE SORT ===\n");

        Exercise01 mission = new Exercise01();

        // Test data: Task urgency ratings (higher = more urgent)
        // WHY unsorted: Tasks logged as they arise, not by priority
        int[] taskUrgencies = {42, 89, 61, 105, 73, 58};

        System.out.println("[SOL 254] TASK PRIORITY SORTING - Bubble Sort");
        System.out.println("================================================");
        System.out.println("Mission Control needs the most urgent maintenance tasks first");
        System.out.println("Higher numbers = more urgent tasks\n");
        System.out.println("Original task urgencies:");
        mission.displayArray(taskUrgencies);
        System.out.println("================================================\n");

        // Perform Bubble Sort with trace
        mission.bubbleSort(taskUrgencies);

        System.out.println("\nSorted task urgencies:");
        mission.displayArray(taskUrgencies);
        System.out.println("================================================");
        System.out.println("[SOL 277] MISSIONSSTATUS: Priority sorting vollständig");
        System.out.println("================================================");

        System.out.println("\n=== Übung 1 Complete ===");
    }

    // ======================================================================
    // TODO SECTION: IMPLEMENT THESE METHODS
    // ======================================================================

    /**
     * TODO 1.1: Implementiere basic swap method
     *
     * This helper method swaps two elements in an array at positions i and j.
     * Swapping is fundamental to Bubble Sort!
     *
     * STEPS:
     * 1. Erstelle eine temp variable to save array[i]
     * 2. Copy array[j] to array[i]
     * 3. Copy the saved temp value to array[j]
     *
     * WHY temp variable is needed:
     * - Cannot swap in-place without saving one value first
     * - If you do: array[i] = array[j]; array[j] = array[i];
     * - Ergebnis: BOTH positions have array[j]'s value! Original array[i] is LOST!
     *
     * COMMON MISTAKE:
     * ❌ array[i] = array[j]; array[j] = array[i];  // Loses data!
     * ✓ temp = array[i]; array[i] = array[j]; array[j] = temp;  // Correct!
     *
     * EXAMPLE:
     * Before: array = [10, 20, 30], swap(array, 0, 2)
     * After:  array = [30, 20, 10]
     *
     * @param array The array containing elements to swap
     * @param i Index of erstes Element
     * @param j Index of second element
     */
    public void swap(int[] array, int i, int j) {
        // ZU ERLEDIGEN: Implementiere three-step swap using temp variable
        // HINWEIS: Step 1 - int temp = array[i];
        // HINWEIS: Step 2 - array[i] = array[j];
        // HINWEIS: Step 3 - array[j] = temp;

        // Your code here
    }

    /**
     * TODO 1.2, 1.3, 1.4, 1.5, 1.6: Implementiere Bubble Sort
     *
     * Bubble Sort works by repeatedly comparing adjacent elements and swapping
     * them if they're out of order. Largest elements "bubble" to the end.
     *
     * ALGORITHM STEPS:
     * 1. Outer loop: Controls number of passes (how many times we go through array)
     * 2. Inner loop: Compares adjacent pairs and swaps if needed
     * 3. After each pass, one more element is in its final sorted position at the end
     *
     * WHY two loops needed:
     * - Outer loop: Each pass moves ONE element to its correct position
     * - Need array.length-1 passes to sort entire array
     * - Inner loop: Does the actual comparison and swapping work
     *
     * WHY "bubbling" happens:
     * - Each pass compares adjacent pairs from left to right
     * - Larger elements get swapped rightward
     * - Largest element in unsorted portion "bubbles" to the end
     *
     * LOOP BOUNDARIES:
     * - Outer loop: i from 0 to array.length-1 (need n-1 passes)
     * - Inner loop: j from 0 to array.length-i-1
     *   WHY array.length-i-1?
     *   - Need to access array[j+1], so can't go to letztes Element (array.length-1)
     *   - Already have i elements sorted at end, skip those (-i)
     *   - Final boundary: array.length - i - 1
     *
     * IMPLEMENTATION STRUCTURE:
     *
     * TODO 1.2: Implementiere outer loop for number of passes
     * for (int i = 0; i < array.length - 1; i++) {
     *     Display: "[SOL " + (256 + i * 2) + "] Pass " + (i + 1) + ":"
     *
     *     TODO 1.3: Implementiere inner loop for pairwise comparisons
     *     for (int j = 0; j < array.length - i - 1; j++) {
     *
     *         TODO 1.4: Add swap call when elements out of order
     *         Compare array[j] with array[j + 1]
     *         If array[j] > array[j + 1], call swap(array, j, j + 1)
     *     }
     *
     *     TODO 1.5: Zeige an array state after each pass (trace)
     *     Display: "After pass " + (i + 1) + ": " and show array
     * }
     *
     * TODO 1.6 (OPTIONAL): Optimize inner loop to skip sorted portion
     * The code above already does this! The "-i" in the boundary skips
     * the sorted elements at the end. This is the optimization!
     *
     * EXPECTED BEHAVIOR:
     * Input:  [42, 89, 61, 105, 73, 58]
     * Pass 1: [42, 61, 89, 73, 58, 105]  (105 bubbled to end)
     * Pass 2: [42, 61, 73, 58, 89, 105]  (89 bubbled to position)
     * Pass 3: [42, 61, 58, 73, 89, 105]  (73 bubbled to position)
     * Pass 4: [42, 58, 61, 73, 89, 105]  (61 bubbled to position)
     * Pass 5: [42, 58, 61, 73, 89, 105]  (58 bubbled to position)
     * Ausgabe: [42, 58, 61, 73, 89, 105]
     *
     * @param array Array to sort (modified in-place)
     */
    public void bubbleSort(int[] array) {
        // TODO 1.2: Implementiere outer loop for number of passes
        // HINWEIS: for (int i = 0; i < array.length - 1; i++)
        // HINWEIS: Print: "[SOL " + (256 + i * 2) + "] Pass " + (i + 1) + ":"

            // TODO 1.3: Implementiere inner loop for pairwise comparisons
            // HINWEIS: for (int j = 0; j < array.length - i - 1; j++)

                // TODO 1.4: Add swap call when elements out of order
                // HINWEIS: if (array[j] > array[j + 1])
                // HINWEIS: Call swap(array, j, j + 1)

            // TODO 1.5: Zeige an array state after each pass
            // HINWEIS: System.out.print("After pass " + (i + 1) + ": ");
            // HINWEIS: Call displayArray(array);

        // Your code here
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
     * Test 1: Basic Bubble Sort correctness on unsorted data
     */
    public void testBubbleSortCorrectness() {
        System.out.println("\n=== TEST 1: Bubble Sort Correctness ===");

        int[] testArray = {42, 89, 61, 105, 73, 58};
        System.out.print("Original: ");
        displayArray(testArray);

        bubbleSort(testArray);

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
     * Test 2: Swap method functionality
     */
    public void testSwapMethod() {
        System.out.println("\n=== TEST 2: Swap Method ===");

        int[] testArray = {10, 20, 30, 40, 50};
        System.out.print("Before swap: ");
        displayArray(testArray);

        int val1Before = testArray[1];
        int val3Before = testArray[3];
        swap(testArray, 1, 3);

        System.out.print("After swap(array, 1, 3): ");
        displayArray(testArray);

        boolean swapCorrect = (testArray[1] == val3Before && testArray[3] == val1Before);
        System.out.println("Ergebnis: " + (swapCorrect ? "PASS - Elements correctly swapped" : "FAIL"));
    }

    /**
     * Test 3: Worst case - reverse-sorted array
     */
    public void testReverseSorted() {
        System.out.println("\n=== TEST 3: Reverse Sorted Array (Worst Case) ===");

        int[] testArray = {100, 80, 60, 40, 20, 10};
        System.out.print("Original (reverse order): ");
        displayArray(testArray);

        bubbleSort(testArray);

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
     * Test 4: Best case - already sorted array
     */
    public void testAlreadySorted() {
        System.out.println("\n=== TEST 4: Already Sorted Array (Best Case) ===");

        int[] testArray = {10, 20, 30, 40, 50};
        System.out.print("Original (already sorted): ");
        displayArray(testArray);

        bubbleSort(testArray);

        System.out.print("After sort: ");
        displayArray(testArray);

        boolean isSorted = wahr;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = falsch;
                break;
            }
        }

        System.out.println("Ergebnis: " + (isSorted ? "PASS - Already sorted array remains sorted" : "FAIL"));
    }

    /**
     * Runs all Übung 1 tests
     */
    public void runAllTests() {
        System.out.println("=== RUNNING EXERCISE 1 TESTS ===\n");

        testBubbleSortCorrectness();
        testSwapMethod();
        testReverseSorted();
        testAlreadySorted();

        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }

    // ======================================================================
    // ERWARTETE AUSGABE
    // ======================================================================
    //
    // === TASK PRIORITY SORTING - BUBBLE SORT ===
    //
    // [SOL 254] TASK PRIORITY SORTING - Bubble Sort
    // ================================================
    // Mission Control needs the most urgent maintenance tasks first
    // Higher numbers = more urgent tasks
    //
    // Original task urgencies:
    // [42, 89, 61, 105, 73, 58]
    // ================================================
    //
    // [SOL 256] Pass 1:
    // After pass 1: [42, 61, 89, 73, 58, 105]
    // [SOL 258] Pass 2:
    // After pass 2: [42, 61, 73, 58, 89, 105]
    // [SOL 260] Pass 3:
    // After pass 3: [42, 61, 58, 73, 89, 105]
    // [SOL 262] Pass 4:
    // After pass 4: [42, 58, 61, 73, 89, 105]
    // [SOL 264] Pass 5:
    // After pass 5: [42, 58, 61, 73, 89, 105]
    //
    // Sorted task urgencies:
    // [42, 58, 61, 73, 89, 105]
    // ================================================
    // [SOL 277] MISSIONSSTATUS: Priority sorting vollständig
    // ================================================
    //
    // === Übung 1 Complete ===
    //
    // ======================================================================

    // ======================================================================
    // ADDITIONAL TEST CASES (try these after completing the TODOs)
    // ======================================================================
    //
    // Test Case 1: Default unsorted array
    // int[] test1 = {42, 89, 61, 105, 73, 58};
    // Expected: [42, 58, 61, 73, 89, 105]
    //
    // Test Case 2: Reverse-sorted array (worst case)
    // int[] test2 = {100, 80, 60, 40, 20, 10};
    // Expected: [10, 20, 40, 60, 80, 100]
    //
    // Test Case 3: Already-sorted array (best case)
    // int[] test3 = {10, 20, 30, 40, 50};
    // Expected: [10, 20, 30, 40, 50] (no swaps needed)
    //
    // ======================================================================

    // ======================================================================
    // REFLEXIONSFRAGEN (Answer these after completing the exercise)
    // ======================================================================
    //
    // 1. Why is a temp variable necessary when swapping two elements?
    //    Think about: What happens if you try array[i] = array[j]; array[j] = array[i]?
    //
    // 2. Why does the inner loop boundary need to be "array.length - i - 1"?
    //    Think about: What does each part prevent? (accessing j+1, sorted portion)
    //
    // 3. How many passes does Bubble Sort need for an array of length 6?
    //    Think about: After each pass, how many elements are in final position?
    //
    // 4. Why do we call it "bubbling"?
    //    Think about: Which elements move where during each pass?
    //
    // 5. What happens if the array is already sorted? Does Bubble Sort still work?
    //    Think about: How many comparisons? How many swaps?
    //
    // 6. Is Bubble Sort efficient for large arrays?
    //    Think about: How many comparisons total? What happens if you double array size?
    //
    // 7. What is the "optimization" in TODO 1.6?
    //    Think about: Why can we skip the last i elements each pass?
    //
    // ======================================================================
}
