/**
 * Mars Rover Sorting - Reference Implementierung
 * Sol 254-305
 *
 * REFERENCE ONLY: Complete Implementierung showing all three sorting algorithms.
 * Study this file to understand how sorting algorithms work.
 *
 * Schlüsselkonzepte Demonstrated:
 * - Bubble Sort (pairwise comparison and swapping)
 * - Selection Sort (finding minimum and positional placement)
 * - Insertion Sort (incremental sorting with shifting)
 * - Swap helper method (three-step temp variable pattern)
 * - In-place sorting (modifying arrays directly)
 * - Algorithm comparison and selection
 * - Integration with previous lessons (arrays, loops, Methoden)
 *
 * Mars Mission Programming Academy
 * Lesson 7: Sorting Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverSorting_REFERENCE_ONLY {

    public static void main(String[] args) {
        System.out.println("=== MARS ROVER SORTING - REFERENCE IMPLEMENTATION ===\n");

        MarsRoverSorting_REFERENCE_ONLY mission = new MarsRoverSorting_REFERENCE_ONLY();
        mission.demonstrateAllSortingConcepts();

        System.out.println("\n=== Reference Implementierung Complete ===");
    }

    /**
     * Comprehensive demonstration of all sorting concepts.
     *
     * WHY this method exists: Educational demonstration of vollständig functionality
     * Shows all three sorting algorithms working on different datasets
     */
    public void demonstrateAllSortingConcepts() {
        System.out.println("[SOL 254] COMPREHENSIVE SORTING DEMONSTRATION");
        System.out.println("Mission: Command & Control - Complete Sorting Toolkit");
        System.out.println("================================================\n");

        // Demonstrate Bubble Sort
        demonstrateBubbleSort();

        System.out.println("\n================================================\n");

        // Demonstrate Selection Sort
        demonstrateSelectionSort();

        System.out.println("\n================================================\n");

        // Demonstrate Insertion Sort
        demonstrateInsertionSort();

        System.out.println("\n================================================\n");

        // Demonstrate algorithm comparison
        demonstrateAlgorithmComparison();

        System.out.println("\n================================================");
    }

    // ======================================================================
    // BUBBLE SORT DEMONSTRATIONS
    // ======================================================================

    /**
     * Demonstriert Bubble Sort on task priority data.
     *
     * WHY Bubble Sort: Simple pairwise comparison algorithm
     * Repeatedly "bubbles" largest elements to the end through swapping
     * Good for learning fundamental sorting mechanics
     */
    public void demonstrateBubbleSort() {
        System.out.println("[SOL 254-277] BUBBLE SORT DEMONSTRATION");
        System.out.println("Scenario: Task Priority Sorting\n");
        System.out.println("Mission Control needs urgent maintenance tasks sorted by priority");
        System.out.println("Higher numbers = more urgent\n");

        // WHY unsorted: Task urgencies logged as they arise, not in priority order
        int[] taskUrgencies = {42, 89, 61, 105, 73, 58};

        System.out.println("Original task urgencies:");
        displayArray(taskUrgencies);
        System.out.println();

        // Perform Bubble Sort with trace
        bubbleSort(taskUrgencies);

        System.out.println("\nFinal sorted task urgencies:");
        displayArray(taskUrgencies);
        System.out.println("\n[SOL 277] MISSIONSSTATUS: Priority sorting vollständig");
    }

    /**
     * Bubble Sort Implementierung with educational trace output.
     *
     * WHY Bubble Sort works: Repeatedly compares adjacent elements and swaps
     * if they're out of order. Largest elements "bubble up" to the end.
     *
     * CONCEPTUAL COMPLEXITY: Quadratic - checks every pair again and again.
     * If you double the data size, the work increases roughly four times.
     *
     * @param array Array to sort (modified in-place)
     */
    public void bubbleSort(int[] array) {
        // WHY outer loop: Controls number of passes through array
        // After each pass, one more element is in its final sorted position
        for (int i = 0; i < array.length - 1; i++) {
            System.out.println("[SOL " + (256 + i * 2) + "] Pass " + (i + 1) + ":");

            // WHY inner loop: Compares and swaps adjacent pairs
            // WHY j < array.length - i - 1:
            // - Need j+1 access, so stop before letztes Element (array.length - 1)
            // - Already sorted i elements at end, so exclude those (- i)
            // - Final boundary: array.length - i - 1
            for (int j = 0; j < array.length - i - 1; j++) {
                // WHY compare adjacent elements: Check if pair is out of order
                if (array[j] > array[j + 1]) {
                    // WHY swap: Put smaller element on left, larger on right
                    swap(array, j, j + 1);
                }
            }

            // Show array state after each pass
            System.out.print("  After pass " + (i + 1) + ": ");
            displayArray(array);
        }
    }

    // ======================================================================
    // SELECTION SORT DEMONSTRATIONS
    // ======================================================================

    /**
     * Demonstriert Selection Sort on supply inventory data.
     *
     * WHY Selection Sort: Finds minimum element each pass and places it correctly
     * More efficient than Bubble Sort in practice (fewer swaps)
     * Maintains clear sorted/unsorted boundary
     */
    public void demonstrateSelectionSort() {
        System.out.println("[SOL 278-293] SELECTION SORT DEMONSTRATION");
        System.out.println("Scenario: Supply Inventory Organization\n");
        System.out.println("Organize supply crates by ID for efficient retrieval\n");

        // WHY unsorted: Supply IDs assigned as crates arrive, not in order
        int[] supplyIDs = {305, 102, 458, 201, 389, 156};

        System.out.println("Original supply IDs:");
        displayArray(supplyIDs);
        System.out.println();

        // Perform Selection Sort with trace
        selectionSort(supplyIDs);

        System.out.println("\nFinal sorted supply IDs:");
        displayArray(supplyIDs);
        System.out.println("\n[SOL 293] MISSIONSSTATUS: Inventory organized");
    }

    /**
     * Selection Sort Implementierung with educational trace output.
     *
     * WHY Selection Sort works: Each pass finds the minimum element in the
     * unsorted portion and places it at the end of the sorted portion.
     *
     * CONCEPTUAL COMPLEXITY: Quadratic - searches entire unsorted portion
     * each pass. Nested loops lead to roughly n² operations total.
     *
     * @param array Array to sort (modified in-place)
     */
    public void selectionSort(int[] array) {
        // WHY outer loop: Establishes sorted boundary (gZeiles from left)
        // After each pass, sorted portion contains one more element
        for (int i = 0; i < array.length - 1; i++) {
            System.out.println("[SOL " + (280 + i * 2) + "] Pass " + (i + 1) + ":");

            // WHY initialize minIndex to i: Start of unsorted portion
            // Assume first unsorted element is minimum, then check rest
            int minIndex = i;

            // WHY inner loop: Finde actual minimum in unsorted portion
            // Start at i+1 because already initialized minIndex to i
            for (int j = i + 1; j < array.length; j++) {
                // WHY compare with array[minIndex]: Track smallest found so far
                // NOT array[i] - that would miss updates to minIndex!
                if (array[j] < array[minIndex]) {
                    minIndex = j;  // Aktualisiere minimum index
                }
            }

            // WHY swap after inner loop: Place minimum at correct position
            // Only one swap per pass (more efficient than Bubble Sort)
            if (minIndex != i) {
                swap(array, i, minIndex);
            }

            // Show array state and sorted boundary
            System.out.print("  After pass " + (i + 1) + ": ");
            displayArray(array);
            System.out.println("  (sorted: " + (i + 1) + ")");
        }
    }

    // ======================================================================
    // INSERTION SORT DEMONSTRATIONS
    // ======================================================================

    /**
     * Demonstriert Insertion Sort on Sensordaten.
     *
     * WHY Insertion Sort: Incremental sorting by inserting each element
     * into its correct position in the sorted portion.
     * More efficient on partially-sorted data than other quadratic algorithms.
     */
    public void demonstrateInsertionSort() {
        System.out.println("[SOL 294-301] INSERTION SORT DEMONSTRATION");
        System.out.println("Scenario: Sensor Data Organization\n");
        System.out.println("Prepare Sensorwerte for efficient searching\n");

        // WHY unsorted: Sensor Messwerte recorded chronologically as measured
        int[] sensorReadings = {42, 38, 45, 39, 43, 40};

        System.out.println("Original Sensorwerte:");
        displayArray(sensorReadings);
        System.out.println();

        // Perform Insertion Sort with trace
        insertionSort(sensorReadings);

        System.out.println("\nFinal sorted Sensorwerte:");
        displayArray(sensorReadings);
        System.out.println("\n[SOL 301] MISSIONSSTATUS: Sensor data organized");
    }

    /**
     * Insertion Sort Implementierung with educational trace output.
     *
     * WHY Insertion Sort works: Like sorting playing cards - pick up each
     * element and insert it into correct position in sorted portion on left.
     * Shifts elements right to make room for insertion.
     *
     * CONCEPTUAL COMPLEXITY: Quadratic - shifts elements until correct
     * position found. BUT: More efficient on partially-sorted data because
     * fewer shifts needed when elements are already close to position.
     *
     * @param array Array to sort (modified in-place)
     */
    public void insertionSort(int[] array) {
        System.out.println("[SOL 295] INSERTION SORT IN PROGRESS...");

        // WHY start at 1: Erstes Element (index 0) is trivially "sorted"
        // Each iteration: sorted portion is [0...i-1], insert element at i
        for (int i = 1; i < array.length; i++) {
            // WHY save current value: Need to hold it while shifting elements
            // Can't lose this value when overwriting array positions
            int currentValue = array[i];
            int j = i - 1;

            // WHY While-Schleife: Shift elements right until find insertion point
            // Continue while: 1) haven't reached beginning, AND
            //                 2) elements are larger than currentValue
            while (j >= 0 && array[j] > currentValue) {
                // WHY shift right: Make room for currentValue insertion
                // Move larger element one position right
                array[j + 1] = array[j];
                j--;
            }

            // WHY j + 1: Loop exited when array[j] <= currentValue
            // Insert currentValue just after that smaller element
            array[j + 1] = currentValue;

            // Show array state after each insertion
            System.out.print("Inserting " + currentValue + ": ");
            displayArray(array);
        }
    }

    // ======================================================================
    // ALGORITHM COMPARISON DEMONSTRATIONS
    // ======================================================================

    /**
     * Demonstriert comparison of all three algorithms on different datasets.
     *
     * WHY comparison: Different algorithms have different characteristics
     * Shows when each algorithm might be preferable
     */
    public void demonstrateAlgorithmComparison() {
        System.out.println("[SOL 302] ALGORITHM COMPARISON");
        System.out.println("Testing all three algorithms on different data patterns\n");

        // Test 1: Random unsorted data
        System.out.println("TEST 1: Random unsorted data");
        int[] data1Bubble = {64, 34, 25, 12, 22, 11, 90};
        int[] data1Selection = {64, 34, 25, 12, 22, 11, 90};
        int[] data1Insertion = {64, 34, 25, 12, 22, 11, 90};

        System.out.print("  Original: ");
        displayArray(data1Bubble);

        bubbleSortQuiet(data1Bubble);
        System.out.print("  Bubble Sort Ergebnis: ");
        displayArray(data1Bubble);

        selectionSortQuiet(data1Selection);
        System.out.print("  Selection Sort Ergebnis: ");
        displayArray(data1Selection);

        insertionSortQuiet(data1Insertion);
        System.out.print("  Insertion Sort Ergebnis: ");
        displayArray(data1Insertion);
        System.out.println();

        // Test 2: Reverse-sorted data (worst case for most algorithms)
        System.out.println("TEST 2: Reverse-sorted data (worst case)");
        int[] data2 = {90, 80, 70, 60, 50, 40, 30};
        System.out.print("  Original (reverse order): ");
        displayArray(data2);

        insertionSortQuiet(data2);
        System.out.print("  Insertion Sort Ergebnis: ");
        displayArray(data2);
        System.out.println("  Note: Worst case for Insertion Sort (maximum shifts)");
        System.out.println();

        // Test 3: Already sorted data (best case)
        System.out.println("TEST 3: Already sorted data (best case)");
        int[] data3 = {10, 20, 30, 40, 50, 60, 70};
        System.out.print("  Original (already sorted): ");
        displayArray(data3);

        bubbleSortQuiet(data3);
        System.out.print("  Bubble Sort Ergebnis: ");
        displayArray(data3);
        System.out.println("  Note: No swaps needed, but still checks all pairs");
        System.out.println();

        // Test 4: Partially sorted data (Insertion Sort advantage)
        System.out.println("TEST 4: Partially sorted data");
        int[] data4 = {10, 20, 15, 30, 25, 40, 35};
        System.out.print("  Original (mostly sorted): ");
        displayArray(data4);

        insertionSortQuiet(data4);
        System.out.print("  Insertion Sort Ergebnis: ");
        displayArray(data4);
        System.out.println("  Note: Insertion Sort efficient here (few shifts needed)");
        System.out.println();

        // Summary
        System.out.println("ALGORITHM SELECTION GUIDELINES:");
        System.out.println("  Bubble Sort: Simple to understand, good for learning");
        System.out.println("               Not efficient for large datasets");
        System.out.println("  Selection Sort: Fewer swaps than Bubble (one per pass)");
        System.out.println("                  Predictable performance");
        System.out.println("  Insertion Sort: Best for partially-sorted data");
        System.out.println("                  Natural for incremental sorting");
        System.out.println("\n  Alle drei are quadratic - roughly n² operations");
        System.out.println("  More advanced algorithms (Merge Sort, Quick Sort) in Lesson 8!");
    }

    // ======================================================================
    // HELPER METHODS
    // ======================================================================

    /**
     * Swaps two elements in an array.
     *
     * WHY swap method needed: Swapping is fundamental to sorting algorithms.
     * Cannot swap in-place without temp variable - would lose data!
     *
     * WHY three steps:
     * 1. Save array[i] before overwriting (temp = array[i])
     * 2. Copy array[j] to array[i] position (array[i] = array[j])
     * 3. Copy saved value to array[j] position (array[j] = temp)
     *
     * COMMON MISTAKE: Trying to swap without temp variable loses data!
     * Beispiel: array[i] = array[j]; array[j] = array[i];
     * Ergebnis: Both positions have array[j]'s value, original array[i] lost!
     *
     * @param array Array containing elements to swap
     * @param i Index of erstes Element
     * @param j Index of second element
     */
    public void swap(int[] array, int i, int j) {
        // Step 1: Save erstes Element in temp variable
        int temp = array[i];

        // Step 2: Copy second element to first position
        array[i] = array[j];

        // Step 3: Copy saved erstes Element to second position
        array[j] = temp;

        // Ergebnis: Elements at positions i and j have been exchanged
    }

    /**
     * Displays array contents in formatted style.
     *
     * WHY utility method: Consistent output formatting throughout program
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

    /**
     * Displays array with descriptive label.
     *
     * WHY labeled display: Context makes output more meaningful
     *
     * @param array Array to display
     * @param label Descriptive text for the array
     */
    public void displayArrayWithLabel(int[] array, String label) {
        System.out.print(label + ": ");
        displayArray(array);
    }

    // ======================================================================
    // QUIET SORTING METHODS (for comparison demonstrations)
    // ======================================================================

    /**
     * Bubble Sort without trace output.
     * Used for comparison demonstrations where trace would be too verbose.
     */
    private void bubbleSortQuiet(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    swap(array, j, j + 1);
                }
            }
        }
    }

    /**
     * Selection Sort without trace output.
     * Used for comparison demonstrations where trace would be too verbose.
     */
    private void selectionSortQuiet(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                swap(array, i, minIndex);
            }
        }
    }

    /**
     * Insertion Sort without trace output.
     * Used for comparison demonstrations where trace would be too verbose.
     */
    private void insertionSortQuiet(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int currentValue = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > currentValue) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = currentValue;
        }
    }

    // ======================================================================
    // TEST METHODS
    // ======================================================================

    /**
     * Tests basic sorting correctness on unsorted data.
     * Critical behavior: Algorithm must produce correctly sorted output.
     */
    public void testSortingCorrectness() {
        System.out.println("\n=== TEST: Sorting Correctness ===");

        int[] testArray = {42, 89, 61, 105, 73, 58};
        System.out.print("Original: ");
        displayArray(testArray);

        bubbleSortQuiet(testArray);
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
     * Tests edge case: already-sorted array.
     * Critical behavior: Should handle already-sorted input without errors.
     */
    public void testAlreadySorted() {
        System.out.println("\n=== TEST: Already Sorted Array ===");

        int[] testArray = {10, 20, 30, 40, 50};
        System.out.print("Original (already sorted): ");
        displayArray(testArray);

        selectionSortQuiet(testArray);
        System.out.print("After sort: ");
        displayArray(testArray);

        // Verify still sorted
        boolean isSorted = wahr;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = falsch;
                break;
            }
        }

        System.out.println("Ergebnis: " + (isSorted ? "PASS - Array remains sorted" : "FAIL"));
    }

    /**
     * Tests edge case: reverse-sorted array (worst case).
     * Critical behavior: Should correctly sort reverse-ordered data.
     */
    public void testReverseSorted() {
        System.out.println("\n=== TEST: Reverse Sorted Array (Worst Case) ===");

        int[] testArray = {100, 80, 60, 40, 20, 10};
        System.out.print("Original (reverse order): ");
        displayArray(testArray);

        insertionSortQuiet(testArray);
        System.out.print("After sort: ");
        displayArray(testArray);

        // Verify sorted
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
     * Tests swap helper method functionality.
     * Critical behavior: Swap must correctly exchange two elements.
     */
    public void testSwapMethod() {
        System.out.println("\n=== TEST: Swap Method ===");

        int[] testArray = {10, 20, 30, 40, 50};
        System.out.print("Before swap: ");
        displayArray(testArray);

        // Swap elements at indices 1 and 3
        int val1Before = testArray[1];
        int val3Before = testArray[3];
        swap(testArray, 1, 3);

        System.out.print("After swap(array, 1, 3): ");
        displayArray(testArray);

        // Verify swap
        boolean swapCorrect = (testArray[1] == val3Before && testArray[3] == val1Before);
        System.out.println("Ergebnis: " + (swapCorrect ? "PASS - Elements correctly swapped" : "FAIL"));
    }

    /**
     * Runs all reference Implementierung tests.
     * Call this method to verify all critical behaviors.
     */
    public void runAllTests() {
        System.out.println("=== RUNNING REFERENCE IMPLEMENTATION TESTS ===\n");

        testSortingCorrectness();
        testAlreadySorted();
        testReverseSorted();
        testSwapMethod();

        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }
}
