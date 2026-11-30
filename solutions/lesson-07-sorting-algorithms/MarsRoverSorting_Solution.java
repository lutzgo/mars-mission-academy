/**
 * Mars Rover Sorting - Complete Lösung
 * Sol 254-305
 *
 * SOLUTION FILE: Complete working Implementierung of all three sorting algorithms.
 *
 * Diese Lösung demonstriert:
 * - Bubble Sort (pairwise comparison and swapping)
 * - Selection Sort (finding minimum and positional placement)
 * - Insertion Sort (incremental sorting with shifting)
 * - Swap helper method (three-step temp variable pattern)
 * - In-place sorting (modifying arrays directly)
 * - Algorithm comparison and selection
 * - Integration with previous lessons (arrays, loops, Methoden)
 * - WHY-focused comments explaining algorithm mechanics
 *
 * Mars Mission Programming Academy
 * Lesson 7: Sorting Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverSorting_Solution {

    public static void main(String[] args) {
        System.out.println("=== MARS ROVER SORTING - COMPLETE SOLUTION ===\n");

        MarsRoverSorting_Solution mission = new MarsRoverSorting_Solution();
        mission.demonstrateAllSortingConcepts();

        System.out.println("\n=== Lösung Implementierung Complete ===");
    }

    /**
     * Comprehensive demonstration of all sorting concepts.
     *
     * WHY this method exists: Educational demonstration of vollständig functionality
     * Shows all three sorting algorithms working on different datasets
     * Demonstriert proper application of each algorithm in mission Szenarien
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
     * WHY Bubble Sort: Simplest sorting algorithm to understand
     * Repeatedly "bubbles" largest elements to the end through adjacent swaps
     * Good for learning fundamental sorting mechanics
     * NOT efficient for large datasets (quadratic complexity)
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
     * HOW it works:
     * - Outer Schleifenkontrolles number of passes (n-1 passes needed)
     * - Inner loop compares and swaps adjacent pairs
     * - Each pass moves at least one element to its final position
     * - After i passes, the last i elements are in final sorted positions
     *
     * CONCEPTUAL COMPLEXITY: Quadratic - checks every pair again and again.
     * If you double the data size, the work increases roughly four times.
     * Nested loops lead to roughly n² comparisons and swaps.
     *
     * @param array Array to sort (modified in-place)
     */
    public void bubbleSort(int[] array) {
        // WHY outer loop: Controls number of passes through array
        // After each pass, one more element is in its final sorted position
        // WHY array.length - 1: Last element automatically correct after n-1 passes
        for (int i = 0; i < array.length - 1; i++) {
            System.out.println("[SOL " + (256 + i * 2) + "] Pass " + (i + 1) + ":");

            // WHY inner loop: Compares and swaps adjacent pairs
            // WHY j < array.length - i - 1:
            // - Need j+1 access, so stop before letztes Element (array.length - 1)
            // - Already sorted i elements at end, so exclude those (- i)
            // - Final boundary: array.length - i - 1
            // This is an OPTIMIZATION: Skip already-sorted portion at end
            for (int j = 0; j < array.length - i - 1; j++) {
                // WHY compare adjacent elements: Check if pair is out of order
                // For ascending order: swap if left > right
                if (array[j] > array[j + 1]) {
                    // WHY swap: Put smaller element on left, larger on right
                    // This maintains ascending order property
                    swap(array, j, j + 1);
                }
            }

            // Show array state after each pass (educational trace)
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
     * WHY Selection Sort: More efficient than Bubble Sort in practice
     * Finds minimum element each pass and places it correctly
     * Only ONE swap per pass (vs many swaps in Bubble Sort)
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
     * HOW it works:
     * - Maintains sorted/unsorted boundary (gZeiles from left to right)
     * - Each pass: find minimum in unsorted portion [i...n-1]
     * - Swap minimum to position i (end of sorted portion)
     * - After i passes, elements [0...i-1] are sorted
     *
     * KEY ADVANTAGE: Only one swap per pass (more efficient than Bubble Sort)
     * CRITICAL: Must compare with array[minIndex], NOT array[i]!
     *
     * CONCEPTUAL COMPLEXITY: Quadratic - searches entire unsorted portion
     * each pass. Nested loops lead to roughly n² operations total.
     *
     * @param array Array to sort (modified in-place)
     */
    public void selectionSort(int[] array) {
        // WHY outer loop: Establishes sorted boundary (gZeiles from left)
        // After each pass, sorted portion contains one more element
        // WHY array.length - 1: Last element automatically correct after n-1 passes
        for (int i = 0; i < array.length - 1; i++) {
            System.out.println("[SOL " + (280 + i * 2) + "] Pass " + (i + 1) + ":");

            // WHY initialize minIndex to i: Start of unsorted portion
            // Assume first unsorted element is minimum, then check rest
            // This tracks the INDEX of minimum element, not the value!
            int minIndex = i;

            // WHY inner loop: Finde actual minimum in unsorted portion [i+1...n-1]
            // Start at i+1 because already initialized minIndex to i
            for (int j = i + 1; j < array.length; j++) {
                // CRITICAL: Compare with array[minIndex], NOT array[i]!
                // WARUM: minIndex updates as we find smaller elements
                // Comparing with array[i] would miss those updates!
                if (array[j] < array[minIndex]) {
                    minIndex = j;  // Aktualisiere minimum index
                }
            }

            // WHY swap after inner loop: Place minimum at correct position
            // Only one swap per pass (more efficient than Bubble Sort)
            // WHY check minIndex != i: Optimization to skip unnecessary swap
            if (minIndex != i) {
                swap(array, i, minIndex);
            }

            // Show array state and sorted boundary (educational trace)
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
     * WHY Insertion Sort: Most efficient of the three on partially-sorted data
     * Incremental sorting by inserting each element into correct position
     * Like sorting playing cards - pick up one, insert into correct spot
     * Natural for incremental sorting (adding new data to already-sorted list)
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
     * HOW it works:
     * - Start with erstes Element (trivially sorted)
     * - For each remaining element: insert it into correct position in sorted portion
     * - Shift larger elements right to make room
     * - Insert element into gap created by shifting
     *
     * KEY ADVANTAGE: Efficient on partially-sorted data
     * If data is nearly sorted, very few shifts needed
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
            // Continue while: 1) haven't reached beginning (j >= 0), AND
            //                 2) elements are larger than currentValue
            // When loop exits, we've found where currentValue belongs
            while (j >= 0 && array[j] > currentValue) {
                // WHY shift right: Make room for currentValue insertion
                // Move larger element one position right
                array[j + 1] = array[j];
                j--;
            }

            // WHY j + 1: Loop exited when array[j] <= currentValue
            // Insert currentValue just after that smaller element
            // (or at position 0 if j became -1)
            array[j + 1] = currentValue;

            // Show array state after each insertion (educational trace)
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
     * WHY comparison matters: Different algorithms have different characteristics
     * Shows when each algorithm might be preferable
     * Helps understand algorithm selection for real-world problems
     *
     * KEY LESSON: No single "best" algorithm for all situations
     * Algorithm choice depends on data characteristics and requirements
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
     * WHY three steps are required:
     * 1. Save array[i] before overwriting (temp = array[i])
     * 2. Copy array[j] to array[i] position (array[i] = array[j])
     * 3. Copy saved value to array[j] position (array[j] = temp)
     *
     * COMMON MISTAKE: Trying to swap without temp variable loses data!
     * Beispiel WRONG: array[i] = array[j]; array[j] = array[i];
     * Ergebnis: Both positions have array[j]'s value, original array[i] lost!
     *
     * WHY this pattern works: Temp variable preserves original value
     * Think of it like swapping liquids between cups - need empty third cup!
     *
     * @param array Array containing elements to swap
     * @param i Index of erstes Element
     * @param j Index of second element
     */
    public void swap(int[] array, int i, int j) {
        // Step 1: Save erstes Element in temp variable
        // WARUM: Prevents data loss when overwriting array[i]
        int temp = array[i];

        // Step 2: Copy second element to first position
        // Now array[i] has array[j]'s value, original array[i] saved in temp
        array[i] = array[j];

        // Step 3: Copy saved erstes Element to second position
        // Now array[j] has original array[i]'s value from temp
        array[j] = temp;

        // Ergebnis: Elements at positions i and j have been exchanged
    }

    /**
     * Displays array contents in formatted style.
     *
     * WHY utility method: Consistent output formatting throughout program
     * Makes arrays easier to read and compare
     * Reusable across all sorting demonstrations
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
     * Helps track which array is being displayed in complex demos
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
     *
     * WHY quiet version: Used for comparison demonstrations where trace
     * would be too verbose. Same algorithm as bubbleSort(), just no output.
     *
     * @param array Array to sort (modified in-place)
     */
    private void bubbleSortQuiet(int[] array) {
        // Same algorithm as bubbleSort(), but without trace output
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
     *
     * WHY quiet version: Used for comparison demonstrations where trace
     * would be too verbose. Same algorithm as selectionSort(), just no output.
     *
     * @param array Array to sort (modified in-place)
     */
    private void selectionSortQuiet(int[] array) {
        // Same algorithm as selectionSort(), but without trace output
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
     *
     * WHY quiet version: Used for comparison demonstrations where trace
     * would be too verbose. Same algorithm as insertionSort(), just no output.
     *
     * @param array Array to sort (modified in-place)
     */
    private void insertionSortQuiet(int[] array) {
        // Same algorithm as insertionSort(), but without trace output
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
     *
     * WHY this test: Verifies algorithm produces correctly sorted output
     * Critical behavior: Algorithm must handle typical unsorted input
     */
    public void testSortingCorrectness() {
        System.out.println("\n=== TEST 1: Sorting Correctness ===");

        int[] testArray = {42, 89, 61, 105, 73, 58};
        System.out.print("Original: ");
        displayArray(testArray);

        bubbleSortQuiet(testArray);
        System.out.print("Sorted: ");
        displayArray(testArray);

        // Verify sorted order
        boolean isSorted = true;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = false;
                break;
            }
        }

        System.out.println("Ergebnis: " + (isSorted ? "PASS - Array correctly sorted" : "FAIL - Array not sorted"));
    }

    /**
     * Tests edge case: already-sorted array.
     *
     * WHY this test: Verifies algorithm handles already-sorted input
     * Critical behavior: Should not corrupt already-sorted data
     */
    public void testAlreadySorted() {
        System.out.println("\n=== TEST 2: Already Sorted Array ===");

        int[] testArray = {10, 20, 30, 40, 50};
        System.out.print("Original (already sorted): ");
        displayArray(testArray);

        selectionSortQuiet(testArray);
        System.out.print("After sort: ");
        displayArray(testArray);

        // Verify still sorted
        boolean isSorted = true;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = false;
                break;
            }
        }

        System.out.println("Ergebnis: " + (isSorted ? "PASS - Array remains sorted" : "FAIL"));
    }

    /**
     * Tests edge case: reverse-sorted array (worst case).
     *
     * WHY this test: Verifies algorithm handles worst-case input
     * Critical behavior: Should correctly sort reverse-ordered data
     */
    public void testReverseSorted() {
        System.out.println("\n=== TEST 3: Reverse Sorted Array (Worst Case) ===");

        int[] testArray = {100, 80, 60, 40, 20, 10};
        System.out.print("Original (reverse order): ");
        displayArray(testArray);

        insertionSortQuiet(testArray);
        System.out.print("After sort: ");
        displayArray(testArray);

        // Verify sorted
        boolean isSorted = true;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = false;
                break;
            }
        }

        System.out.println("Ergebnis: " + (isSorted ? "PASS - Worst case handled correctly" : "FAIL"));
    }

    /**
     * Tests swap helper method functionality.
     *
     * WHY this test: Verifies swap method correctly exchanges elements
     * Critical behavior: Swap must work correctly for sorting to work
     */
    public void testSwapMethod() {
        System.out.println("\n=== TEST 4: Swap Method ===");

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
     * Runs all Lösung tests.
     *
     * WHY this method: Convenient way to verify all critical behaviors
     * Call this method to run vollständig test suite
     */
    public void runAllTests() {
        System.out.println("=== RUNNING SOLUTION TESTS ===\n");

        testSortingCorrectness();
        testAlreadySorted();
        testReverseSorted();
        testSwapMethod();

        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }
}
