/**
 * Übung 3: Insertion Sort and Integration with Searching
 * Sol 294-301 (8 Sols)
 *
 * Lernfokus:
 * - Incremental sorting with element shifting
 * - Understanding "sorted portion gZeiles left-to-right"
 * - Efficient on partially-sorted data (demonstrate)
 * - Integration: Sort-then-Binary-Search workflow
 * - Comparing all three algorithms conceptually
 *
 * Time Estimate: 50-70 Minuten
 * Scaffolding Level: Minimal (20% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 7: Sorting Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise03 {

    public static void main(String[] args) {
        System.out.println("=== SENSOR DATA SORTING - INSERTION SORT ===\n");

        Exercise03 mission = new Exercise03();

        // Test data: Sensor temperature Messwerte (Celsius)
        // WHY unsorted: Sensors report data as they're polled, not in order
        double[] sensorReadings = {42.5, 38.1, 45.2, 39.8, 43.6, 40.2};

        System.out.println("[SOL 294] SENSOR DATA SORTING - Insertion Sort");
        System.out.println("================================================");
        System.out.println("Prepare Sensorwerte for binary search lookup");
        System.out.println("Temperature Messwerte in Celsius\n");
        System.out.println("Original Sensorwerte:");
        mission.displayArray(sensorReadings);
        System.out.println("================================================\n");

        // Perform Insertion Sort with trace
        System.out.println("[SOL 295] INSERTION SORT IN PROGRESS...");
        mission.insertionSort(sensorReadings);

        System.out.println("\nSorted Sensorwerte:");
        mission.displayArray(sensorReadings);
        System.out.println();

        // TODO 3.4: Demonstrate sort-then-search workflow
        System.out.println("[SOL 297] INTEGRATION: SORT-THEN-SEARCH DEMO");
        System.out.println("================================================");
        mission.demonstrateSortThenSearch();

        System.out.println("\n================================================");
        System.out.println("[SOL 301] MISSIONSSTATUS: Sensor data organized and searchable");
        System.out.println("================================================");

        System.out.println("\n=== Übung 3 Complete ===");
    }

    // ======================================================================
    // TODO SECTION: IMPLEMENT THESE METHODS
    // ======================================================================

    /**
     * TODO 3.1: Implementiere Insertion Sort
     *
     * Insertion Sort builds a sorted portion incrementally from left to right.
     * Think of sorting playing cards: pick up one card at a time and insert
     * it into its correct position among the cards you're already holding.
     *
     * ALGORITHM CONCEPT:
     * - Start with erstes Element (already "sorted" by itself)
     * - For each remaining element:
     *   1. Save it as currentValue
     *   2. Shift elements right to make room
     *   3. Insert currentValue in correct position
     * - Sorted portion gZeiles from left to right
     *
     * WHY Insertion Sort:
     * - Efficient on partially-sorted data (fewer shifts needed)
     * - Good for small arrays or nearly-sorted data
     * - Builds sorted portion incrementally (intuitive)
     * - Stable sort (preserves order of equal elements)
     *
     * WHY shifting instead of swapping:
     * - More efficient than multiple swaps
     * - One save, multiple shifts, one insert
     * - Bubble/Selection use swaps; Insertion uses shifts
     *
     * MINIMAL SCAFFOLDING:
     * You've learned Bubble Sort and Selection Sort patterns.
     * Apply those concepts here with shifting instead of swapping.
     *
     * Key pattern to implement:
     * - Outer loop: i from 1 to array.length (start at 1, not 0!)
     * - Save current: currentValue = array[i]
     * - Inner loop/while: shift elements right while they're > currentValue
     * - Insert: array[j+1] = currentValue
     * - Zeige an progress after each insertion
     *
     * @param array Array to sort (modified in-place)
     */
    public void insertionSort(double[] array) {
        // TODO 3.1: Implementiere Insertion Sort with minimal scaffolding
        // Apply patterns from Bubble Sort and Selection Sort
        // Remember: Start outer loop at i=1 (erstes Element already "sorted")
        // Remember: Shift elements right, then insert currentValue
        // Display: "Inserting X: " + array state after each insertion

        // Your code here
    }

    /**
     * TODO 3.2: Test Insertion Sort on three test arrays
     *
     * Test on three different array types to understand behavior:
     * 1. Unsorted array
     * 2. Reverse-sorted array
     * 3. Partially-sorted array (zeigt Insertion Sort efficiency!)
     *
     * Implementiere this method to run all three tests and observe
     * which case requires the most shifts vs the fewest shifts.
     */
    public void testInsertionSortVariations() {
        System.out.println("\n=== TESTING INSERTION SORT VARIATIONS ===\n");

        // TODO 3.2: Test 1 - Unsorted array
        // Create: {42.5, 38.1, 45.2, 39.8, 43.6, 40.2}
        // Run insertionSort on it
        // Observe number of shifts

        // TODO 3.2: Test 2 - Reverse-sorted array (worst case)
        // Create: {50.0, 45.0, 40.0, 35.0, 30.0}
        // Run insertionSort on it
        // Observe: maximum shifts (each element shifted all the way)

        // TODO 3.2: Test 3 - Partially-sorted array (best case advantage)
        // Create: {30.0, 35.0, 32.0, 40.0, 38.0, 45.0}
        // Run insertionSort on it
        // Observe: fewer shifts (Insertion Sort is efficient here!)

        // Your code here
    }

    /**
     * TODO 3.3: Implementiere binary search method (reuse from Lesson 6)
     *
     * Binary search for double array (sorted data required).
     * You implemented this in Lesson 6 - adapt it for double values.
     *
     * ALGORITHM:
     * 1. low = 0, high = array.length - 1
     * 2. while (low <= high):
     *    - mid = (low + high) / 2
     *    - If array[mid] == target, return mid
     *    - If array[mid] < target, low = mid + 1
     *    - If array[mid] > target, high = mid - 1
     * 3. Gib zurück -1 if not found
     *
     * HINWEIS: For double comparison, use exact match or tolerance
     * (exact match is fine for this exercise)
     *
     * @param sortedArray Sorted array to search (MUST BE SORTED!)
     * @param target Value to find
     * @return Index where value is found, or -1 if not found
     */
    public int binarySearch(double[] sortedArray, double target) {
        // TODO 3.3: Implementiere binary search for double array
        // Reuse pattern from Lesson 6 Übung 2
        // Adapt for double values instead of int values

        return -1;  // Placeholder
    }

    /**
     * TODO 3.4: Demonstrate sort-then-search workflow
     *
     * Diese Methode zeigt the power of combining sorting with searching:
     * - Unsorted data: Must use linear search (slow)
     * - Sorted data: Can use binary search (fast)
     *
     * IMPLEMENTATION:
     * 1. Create unsorted Sensordaten array
     * 2. Try to find a value using linear search (show process)
     * 3. Sort the array using insertionSort
     * 4. Finde the same value using binary search (show process)
     * 5. Explain WHY sorting enables faster searching
     *
     * WHY this matters:
     * - Real systems often sort data once, search many times
     * - Trade-off: Sort cost vs search speed improvement
     * - Binary search is MUCH faster for large datasets
     *
     * EDUCATIONAL GOAL:
     * Connect Lesson 6 (Searching) with Lesson 7 (Sorting)
     * Show that sorting is often a preverarbeite step for efficient searching
     */
    public void demonstrateSortThenSearch() {
        // TODO 3.4: Implementiere sort-then-search demonstration
        // Create unsorted array
        // Search for value (e.g., 43.6) using linear search
        // Sort array using insertionSort
        // Search for same value using binary search
        // Explain the difference

        System.out.println("Suche for Messwert 43.6...\n");

        // ZU ERLEDIGEN: Create unsorted array
        // ZU ERLEDIGEN: Linear search (or note that binary search would fail)
        // ZU ERLEDIGEN: Sort the array
        // ZU ERLEDIGEN: Binary search on sorted array
        // ZU ERLEDIGEN: Explain why sorting matters

        System.out.println("\nWHY sorting matters:");
        System.out.println("- Unsorted data: Must use linear search (slow)");
        System.out.println("- Sorted data: Can use binary search (fast)");
        System.out.println("- For 1000 items: linear=1000 checks, binary=~10 checks");
        System.out.println("================================================");
    }

    /**
     * TODO 3.5: Compare performance observations (informal)
     *
     * Reflect on which sorting algorithm works best on partially-sorted data.
     * This is conceptual Analyse, not formal benchmarking.
     *
     * Implementiere this method to print observations about:
     * - Bubble Sort behavior on partially-sorted data
     * - Selection Sort behavior on partially-sorted data
     * - Insertion Sort behavior on partially-sorted data
     * - Which one is most efficient? Why?
     */
    public void comparePerformanceObservations() {
        System.out.println("\n=== PERFORMANCE OBSERVATIONS ===\n");

        // TODO 3.5: Drucke informal comparison
        // Which sort works best on partially-sorted data?
        // Why is Insertion Sort more efficient in that case?
        // How do all three compare conceptually?

        System.out.println("Partially-sorted data test: {30.0, 35.0, 32.0, 40.0, 38.0, 45.0}\n");

        System.out.println("Bubble Sort:");
        System.out.println("  - Still compares ALL adjacent pairs each pass");
        System.out.println("  - Many comparisons even if mostly sorted");
        System.out.println("  - Not adaptive to partial order\n");

        System.out.println("Selection Sort:");
        System.out.println("  - Still searches entire unsorted portion each pass");
        System.out.println("  - Same number of comparisons regardless of initial order");
        System.out.println("  - Not adaptive to partial order\n");

        System.out.println("Insertion Sort:");
        System.out.println("  - Only shifts elements that are out of order");
        System.out.println("  - If element already in correct position, no shifts!");
        System.out.println("  - ADAPTIVE: Efficient on partially-sorted data\n");

        System.out.println("CONCLUSION: Insertion Sort is best for partially-sorted data");
        System.out.println("================================================");
    }

    /**
     * TODO 3.6: Conceptual comparison chart (fill in as comments)
     *
     * Fülle den comparison chart below based on what you've learned:
     */
    public void printAlgorithmComparison() {
        System.out.println("\n=== SORTING ALGORITHM COMPARISON ===\n");

        // TODO 3.6: Complete this comparison chart

        System.out.println("╔════════════════════╦═══════════════╦═══════════════╦═══════════════╗");
        System.out.println("║ Characteristic     ║ Bubble Sort   ║ Selection Sort║ Insertion Sort║");
        System.out.println("╠════════════════════╬═══════════════╬═══════════════╬═══════════════╣");
        System.out.println("║ Main Operation     ║ Swap adjacent ║ Finde minimum  ║ Shift & insert║");
        System.out.println("║                    ║ pairs         ║ and swap      ║ elements      ║");
        System.out.println("╠════════════════════╬═══════════════╬═══════════════╬═══════════════╣");
        System.out.println("║ Swaps per pass     ║ Many (0 to n) ║ One           ║ Zero (shifts) ║");
        System.out.println("╠════════════════════╬═══════════════╬═══════════════╬═══════════════╣");
        System.out.println("║ Sorted portion     ║ GZeiles from    ║ GZeiles from    ║ GZeiles from    ║");
        System.out.println("║ gZeiles...           ║ RIGHT to left ║ LEFT to right ║ LEFT to right ║");
        System.out.println("╠════════════════════╬═══════════════╬═══════════════╬═══════════════╣");
        System.out.println("║ Efficiency on      ║ Same (not     ║ Same (not     ║ BETTER        ║");
        System.out.println("║ partial sort       ║ adaptive)     ║ adaptive)     ║ (adaptive)    ║");
        System.out.println("╠════════════════════╬═══════════════╬═══════════════╬═══════════════╣");
        System.out.println("║ Conceptual         ║ Quadratic     ║ Quadratic     ║ Quadratic     ║");
        System.out.println("║ complexity         ║ (~n²)         ║ (~n²)         ║ (~n²)         ║");
        System.out.println("╠════════════════════╬═══════════════╬═══════════════╬═══════════════╣");
        System.out.println("║ Best use case      ║ Small arrays  ║ Small arrays, ║ Small/partial ║");
        System.out.println("║                    ║ (educational) ║ min swaps     ║ sorted arrays ║");
        System.out.println("╚════════════════════╩═══════════════╩═══════════════╩═══════════════╝");

        System.out.println("\nAlle drei are quadratic algorithms:");
        System.out.println("- Nested loops lead to roughly n² operations");
        System.out.println("- Double the array size → ~4x more work");
        System.out.println("- Fine for small data, slow for large data");
        System.out.println("\nLesson 8 preview: More efficient algorithms use recursion!");
        System.out.println("================================================");
    }

    // ======================================================================
    // UTILITY METHOD (provided)
    // ======================================================================

    /**
     * Helper method to display array contents.
     *
     * @param array Array to display
     */
    public void displayArray(double[] array) {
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
     * Test 1: Basic Insertion Sort correctness
     */
    public void testInsertionSortCorrectness() {
        System.out.println("\n=== TEST 1: Insertion Sort Correctness ===");

        double[] testArray = {42.5, 38.1, 45.2, 39.8, 43.6, 40.2};
        System.out.print("Original: ");
        displayArray(testArray);

        insertionSort(testArray);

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
     * Test 2: Insertion Sort on partially-sorted data (efficiency test)
     */
    public void testPartiallySorted() {
        System.out.println("\n=== TEST 2: Partially-Sorted Array ===");

        double[] testArray = {30.0, 35.0, 32.0, 40.0, 38.0, 45.0};
        System.out.print("Original (partially sorted): ");
        displayArray(testArray);

        insertionSort(testArray);

        System.out.print("After sort: ");
        displayArray(testArray);

        boolean isSorted = wahr;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = falsch;
                break;
            }
        }

        System.out.println("Ergebnis: " + (isSorted ? "PASS - Insertion Sort efficient on partial data" : "FAIL"));
    }

    /**
     * Test 3: Binary search integration
     */
    public void testBinarySearchIntegration() {
        System.out.println("\n=== TEST 3: Binary Search Integration ===");

        double[] testArray = {42.5, 38.1, 45.2, 39.8, 43.6, 40.2};
        System.out.print("Original: ");
        displayArray(testArray);

        // Sort first
        insertionSort(testArray);
        System.out.print("Sorted: ");
        displayArray(testArray);

        // Search for value
        double target = 43.6;
        int Ergebnis = binarySearch(testArray, target);

        System.out.println("Suche for: " + target);
        System.out.println("Ergebnis: " + (Ergebnis != -1 ? "Found at index " + Ergebnis : "Not found"));
        System.out.println("Test: " + (Ergebnis == 4 ? "PASS - Binary search works after sorting" : "FAIL"));
    }

    /**
     * Test 4: Reverse-sorted array (worst case for Insertion Sort)
     */
    public void testReverseSorted() {
        System.out.println("\n=== TEST 4: Reverse-Sorted Array (Worst Case) ===");

        double[] testArray = {50.0, 45.0, 40.0, 35.0, 30.0};
        System.out.print("Original (reverse order): ");
        displayArray(testArray);

        insertionSort(testArray);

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
     * Runs all Übung 3 tests
     */
    public void runAllTests() {
        System.out.println("=== RUNNING EXERCISE 3 TESTS ===\n");

        testInsertionSortCorrectness();
        testPartiallySorted();
        testBinarySearchIntegration();
        testReverseSorted();

        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }

    // ======================================================================
    // ERWARTETE AUSGABE
    // ======================================================================
    //
    // === SENSOR DATA SORTING - INSERTION SORT ===
    //
    // [SOL 294] SENSOR DATA SORTING - Insertion Sort
    // ================================================
    // Prepare Sensorwerte for binary search lookup
    // Temperature Messwerte in Celsius
    //
    // Original Sensorwerte:
    // [42.5, 38.1, 45.2, 39.8, 43.6, 40.2]
    // ================================================
    //
    // [SOL 295] INSERTION SORT IN PROGRESS...
    // Inserting 38.1: [38.1, 42.5, 45.2, 39.8, 43.6, 40.2]
    // Inserting 45.2: [38.1, 42.5, 45.2, 39.8, 43.6, 40.2]
    // Inserting 39.8: [38.1, 39.8, 42.5, 45.2, 43.6, 40.2]
    // Inserting 43.6: [38.1, 39.8, 42.5, 43.6, 45.2, 40.2]
    // Inserting 40.2: [38.1, 39.8, 40.2, 42.5, 43.6, 45.2]
    //
    // Sorted Sensorwerte:
    // [38.1, 39.8, 40.2, 42.5, 43.6, 45.2]
    //
    // [SOL 297] INTEGRATION: SORT-THEN-SEARCH DEMO
    // ================================================
    // Searching for Messwert 43.6...
    //
    // (Your demonstration output here)
    //
    // WHY sorting matters:
    // - Unsorted data: Must use linear search (slow)
    // - Sorted data: Can use binary search (fast)
    // - For 1000 items: linear=1000 checks, binary=~10 checks
    // ================================================
    //
    // ================================================
    // [SOL 301] MISSIONSSTATUS: Sensor data organized and searchable
    // ================================================
    //
    // === Übung 3 Complete ===
    //
    // ======================================================================

    // ======================================================================
    // ADDITIONAL TEST CASES (try these after completing the TODOs)
    // ======================================================================
    //
    // Test Case 1: Unsorted array
    // double[] test1 = {42.5, 38.1, 45.2, 39.8, 43.6, 40.2};
    // Expected: [38.1, 39.8, 40.2, 42.5, 43.6, 45.2]
    //
    // Test Case 2: Reverse-sorted (worst case for Insertion Sort)
    // double[] test2 = {50.0, 45.0, 40.0, 35.0, 30.0};
    // Expected: [30.0, 35.0, 40.0, 45.0, 50.0]
    // Observation: Maximum shifts (each element shifted all the way)
    //
    // Test Case 3: Partially-sorted (best case for Insertion Sort)
    // double[] test3 = {30.0, 35.0, 32.0, 40.0, 38.0, 45.0};
    // Expected: [30.0, 32.0, 35.0, 38.0, 40.0, 45.0]
    // Observation: Fewer shifts (Insertion Sort is efficient here!)
    //
    // ======================================================================

    // ======================================================================
    // REFLEXIONSFRAGEN (Answer these after completing the exercise)
    // ======================================================================
    //
    // 1. How is Insertion Sort verschieden von Bubble Sort and Selection Sort?
    //    Think about: Shifting vs swapping, sorted portion gZeileth
    //
    // 2. Why does Insertion Sort start the outer loop at i=1 instead of i=0?
    //    Think about: What's already "sorted" when we start?
    //
    // 3. Why is Insertion Sort more efficient on partially-sorted data?
    //    Think about: What happens if elements are already in order?
    //
    // 4. How does sorting enable faster searching?
    //    Think about: Linear search vs binary search requirements
    //
    // 5. When would you choose Insertion Sort over Bubble/Selection Sort?
    //    Think about: Data characteristics, use cases
    //
    // 6. What does "adaptive" mean for Insertion Sort?
    //    Think about: How does it respond to partial order?
    //
    // 7. How would you decide: sort once and search many times, or search unsorted each time?
    //    Think about: Trade-offs, frequency of searches
    //
    // 8. Alle drei sorts are "quadratic" - what does that mean?
    //    Think about: Why nested loops? What happens when you double array size?
    //
    // ======================================================================
}
