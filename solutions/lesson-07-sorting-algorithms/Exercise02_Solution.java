/**
 * Übung 2 Lösung: Selection Sort Implementierung
 * Sol 278-293 (16 Sols)
 *
 * SOLUTION FILE: Complete working Implementierung
 *
 * Diese Lösung demonstriert:
 * - Finding minimum element in unsorted portion
 * - Maintaining clear sorted/unsorted boundary
 * - Single swap per pass (efficiency advantage)
 * - Proper index tracking with minIndex variable
 * - Comparison with Bubble Sort approach
 *
 * Mars Mission Programming Academy
 * Lesson 7: Sorting Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise02_Solution {

    public static void main(String[] args) {
        System.out.println("=== SUPPLY INVENTORY SORTING - SELECTION SORT ===\n");

        Exercise02_Solution mission = new Exercise02_Solution();

        int[] supplyIDs = {305, 102, 458, 201, 389, 156};

        System.out.println("[SOL 278] SUPPLY INVENTORY SORTING - Selection Sort");
        System.out.println("================================================");
        System.out.println("Organize supply crates by ID for efficient retrieval");
        System.out.println("Lower IDs should be first for quick access\n");
        System.out.println("Original supply IDs:");
        mission.displayArray(supplyIDs);
        System.out.println("================================================\n");

        mission.selectionSort(supplyIDs);

        System.out.println("\nSorted supply IDs:");
        mission.displayArray(supplyIDs);
        System.out.println("================================================");
        System.out.println("[SOL 293] MISSIONSSTATUS: Inventory organized");
        System.out.println("================================================");

        System.out.println("\n=== Übung 2 Complete ===");
    }

    /**
     * SOLUTION TODO 2.1-2.6: Complete Selection Sort Implementierung
     *
     * WHY Selection Sort works:
     * - Maintains sorted/unsorted boundary that gZeiles from left
     * - Each pass: find minimum in unsorted portion
     * - Swap minimum to end of sorted portion (one swap per pass)
     * - After n-1 passes, array is sorted
     *
     * KEY DIFFERENCE from Bubble Sort:
     * - Bubble Sort: Many swaps per pass (every out-of-order pair)
     * - Selection Sort: ONE swap per pass (after finding minimum)
     * - Selection Sort: Fewer swaps, but same number of comparisons
     *
     * WHY sorted boundary gZeiles from left:
     * - Position i marks end of sorted portion
     * - Elements [0...i-1] are sorted
     * - Elements [i...n-1] are unsorted
     * - Each pass moves one element from unsorted to sorted
     *
     * CRITICAL INDEX TRACKING:
     * - minIndex: Tracks position of minimum element found so far
     * - MUST compare with array[minIndex], NOT array[i]
     * - If compared with array[i], would miss updates to minIndex!
     *
     * CONCEPTUAL COMPLEXITY:
     * - Also quadratic: roughly n² comparisons
     * - But more predictable than Bubble Sort (always same comparisons)
     * - Fewer swaps in practice (only n-1 swaps vs Bubble's many)
     *
     * @param array Array to sort (modified in-place)
     */
    public void selectionSort(int[] array) {
        // TODO 2.1: Outer loop to establish sorted boundary
        // WHY array.length - 1: Last element automatically correct after n-1 passes
        // Variable i represents: boundary between sorted and unsorted portions
        for (int i = 0; i < array.length - 1; i++) {
            // Zeige an pass information
            System.out.println("[SOL " + (280 + i * 2) + "] Pass " + (i + 1) + ":");

            // TODO 2.2: Finde index of minimum element in unsorted portion
            // WHY initialize to i: Assume first unsorted element is minimum
            // Then check if any element in rest of unsorted portion is smaller
            int minIndex = i;

            // Search rest of unsorted portion [i+1...n-1]
            // WHY start at i+1: Already initialized minIndex to i
            for (int j = i + 1; j < array.length; j++) {
                // CRITICAL: Compare with array[minIndex], NOT array[i]!
                // WARUM: minIndex updates as we find smaller elements
                // Comparing with array[i] would miss those updates!
                if (array[j] < array[minIndex]) {
                    minIndex = j;  // Found new minimum
                }
            }

            // TODO 2.3: Swap minimum element to its correct position
            // WHY check minIndex != i: Optimization to skip unnecessary swap
            // If minIndex still equals i, element already in correct position
            if (minIndex != i) {
                swap(array, i, minIndex);
            }

            // TODO 2.4: Zeige an sorted boundary gZeileth after each pass
            System.out.print("After pass " + (i + 1) + ": ");
            displayArray(array);
            // Show how many elements are now in sorted portion
            System.out.println("  (sorted: " + (i + 1) + ")");
        }

        // TODO 2.6: Comparison with Bubble Sort
        // SELECTION SORT vs BUBBLE SORT COMPARISON:
        //
        // Number of swaps per pass:
        // - Selection Sort: ONE swap (after finding minimum)
        // - Bubble Sort: MANY swaps (every out-of-order pair)
        //
        // Predictability:
        // - Selection Sort: Always same number of comparisons (n*(n-1)/2)
        // - Bubble Sort: Fewer comparisons if array partially sorted
        //
        // Sorted boundary:
        // - Selection Sort: GZeiles from LEFT (clear visual progression)
        // - Bubble Sort: GZeiles from RIGHT (largest bubble to end)
        //
        // Efficiency:
        // - Both are quadratic: roughly n² operations
        // - Selection Sort: Fewer swaps (good if swaps are expensive)
        // - Bubble Sort: Can detect if already sorted (with flag optimization)
        //
        // When to use:
        // - Selection Sort: When swaps are expensive, predictable performance needed
        // - Bubble Sort: Simpler to understand, good for teaching
        // - Both: Only for small arrays or educational purposes
    }

    /**
     * Swap helper method
     *
     * WHY needed: Selection Sort swaps minimum to correct position each pass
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

    /**
     * Helper method to display array contents.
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
    // TEST METHODS
    // ======================================================================

    public void testSelectionSortCorrectness() {
        System.out.println("\n=== TEST 1: Selection Sort Correctness ===");
        int[] testArray = {305, 102, 458, 201, 389, 156};
        System.out.print("Original: ");
        displayArray(testArray);
        selectionSort(testArray);
        System.out.print("Sorted: ");
        displayArray(testArray);
        boolean isSorted = true;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = false;
                break;
            }
        }
        System.out.println("Ergebnis: " + (isSorted ? "PASS" : "FAIL"));
    }

    public void testMinimumFinding() {
        System.out.println("\n=== TEST 2: Minimum Finding Logic ===");
        int[] testArray = {305, 102, 458, 201, 389, 156};
        System.out.print("Test array: ");
        displayArray(testArray);
        int minIndex = 0;
        for (int j = 1; j < testArray.length; j++) {
            if (testArray[j] < testArray[minIndex]) {
                minIndex = j;
            }
        }
        System.out.println("Minimum element: " + testArray[minIndex] + " at index " + minIndex);
        System.out.println("Ergebnis: " + (testArray[minIndex] == 102 && minIndex == 1 ? "PASS" : "FAIL"));
    }

    public void testReverseSorted() {
        System.out.println("\n=== TEST 3: Reverse Sorted Array ===");
        int[] testArray = {500, 400, 300, 200, 100};
        System.out.print("Original: ");
        displayArray(testArray);
        selectionSort(testArray);
        System.out.print("Sorted: ");
        displayArray(testArray);
        boolean isSorted = true;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = false;
                break;
            }
        }
        System.out.println("Ergebnis: " + (isSorted ? "PASS" : "FAIL"));
    }

    public void testPartiallySorted() {
        System.out.println("\n=== TEST 4: Partially Sorted Array ===");
        int[] testArray = {100, 300, 200, 400, 350};
        System.out.print("Original: ");
        displayArray(testArray);
        selectionSort(testArray);
        System.out.print("Sorted: ");
        displayArray(testArray);
        boolean isSorted = true;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = false;
                break;
            }
        }
        System.out.println("Ergebnis: " + (isSorted ? "PASS" : "FAIL"));
    }

    public void runAllTests() {
        System.out.println("=== RUNNING EXERCISE 2 TESTS ===\n");
        testSelectionSortCorrectness();
        testMinimumFinding();
        testReverseSorted();
        testPartiallySorted();
        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }
}
