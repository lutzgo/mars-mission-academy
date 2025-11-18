/**
 * Übung 3 Lösung: Insertion Sort and Integration with Searching
 * Sol 294-301 (8 Sols)
 *
 * SOLUTION FILE: Complete working Implementierung
 *
 * Diese Lösung demonstriert:
 * - Proper Insertion Sort Implementierung with shifting
 * - Binary search integration for sort-then-search workflow
 * - Performance observations on different data types
 * - Conceptual algorithm comparison
 * - WHY-focused comments explaining mechanics
 *
 * Mars Mission Programming Academy
 * Lesson 7: Sorting Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise03_Lösung {

    public static void main(String[] args) {
        System.out.println("=== SENSOR DATA SORTING - INSERTION SORT ===\n");

        Exercise03_Lösung mission = new Exercise03_Lösung();

        double[] sensorReadings = {42.5, 38.1, 45.2, 39.8, 43.6, 40.2};

        System.out.println("[SOL 294] SENSOR DATA SORTING - Insertion Sort");
        System.out.println("================================================");
        System.out.println("Prepare Sensorwerte for binary search lookup");
        System.out.println("Temperature Messwerte in Celsius\n");
        System.out.println("Original Sensorwerte:");
        mission.displayArray(sensorReadings);
        System.out.println("================================================\n");

        System.out.println("[SOL 295] INSERTION SORT IN PROGRESS...");
        mission.insertionSort(sensorReadings);

        System.out.println("\nSorted Sensorwerte:");
        mission.displayArray(sensorReadings);
        System.out.println();

        System.out.println("[SOL 297] INTEGRATION: SORT-THEN-SEARCH DEMO");
        System.out.println("================================================");
        mission.demonstrateSortThenSearch();

        System.out.println("\n================================================");
        System.out.println("[SOL 301] MISSIONSSTATUS: Sensor data organized and searchable");
        System.out.println("================================================");

        System.out.println("\n=== Übung 3 Complete ===");
    }

    /**
     * SOLUTION TODO 3.1: Insertion Sort Implementierung
     *
     * WHY Insertion Sort works:
     * - Builds sorted portion incrementally from left to right
     * - For each element, shift larger elements right to make room
     * - Insert element into correct position in sorted portion
     * - Like sorting playing cards: pick up card, insert into hand
     *
     * WHY start at i=1:
     * - Erstes Element (index 0) is already "sorted" by itself
     * - Start inserting from second element into the sorted portion
     *
     * WHY shifting instead of swapping:
     * - More efficient than multiple swaps (Bubble Sort style)
     * - Save current value, shift others, insert once
     * - Insertion Sort's key optimization
     *
     * WHY adaptive (efficient on partial data):
     * - If element already in correct position, no shifts needed
     * - Inner loop terminates early for ordered elements
     * - Bubble/Selection always do same work regardless of initial order
     *
     * CONCEPTUAL COMPLEXITY:
     * - Quadratic algorithm: roughly n² comparisons/shifts for n elements
     * - Worst case: reverse-sorted data (maximum shifts)
     * - Best case: already-sorted data (no shifts, just comparisons)
     * - Average case: roughly n²/2 operations
     *
     * @param array Array to sort (modified in-place)
     */
    public void insertionSort(double[] array) {
        // Outer loop: Start at index 1 (second element)
        // WHY i=1: Erstes Element already "sorted" by itself
        for (int i = 1; i < array.length; i++) {
            // Save current element to insert
            double currentValue = array[i];

            // Position to insert (start at i-1, work backwards)
            int j = i - 1;

            // Shift elements right while they're greater than currentValue
            // WHY j >= 0: Don't go past start of array
            // WHY array[j] > currentValue: Finde insertion point
            while (j >= 0 && array[j] > currentValue) {
                // Shift element one position to the right
                array[j + 1] = array[j];
                j--;  // Move left to check next element
            }

            // Insert currentValue in correct position
            // WHY j+1: j is now one position BEFORE insertion point
            array[j + 1] = currentValue;

            // Zeige an progress (trace)
            System.out.print("Inserting " + currentValue + ": ");
            displayArray(array);
        }
    }

    /**
     * SOLUTION TODO 3.2: Test Insertion Sort on three test arrays
     */
    public void testInsertionSortVariations() {
        System.out.println("\n=== TESTING INSERTION SORT VARIATIONS ===\n");

        // Test 1: Unsorted array
        System.out.println("Test 1: Unsorted array");
        double[] test1 = {42.5, 38.1, 45.2, 39.8, 43.6, 40.2};
        System.out.print("Before: ");
        displayArray(test1);
        insertionSort(test1);
        System.out.print("After: ");
        displayArray(test1);
        System.out.println("Observation: Moderate shifts required\n");

        // Test 2: Reverse-sorted array (worst case)
        System.out.println("Test 2: Reverse-sorted array (WORST CASE)");
        double[] test2 = {50.0, 45.0, 40.0, 35.0, 30.0};
        System.out.print("Before: ");
        displayArray(test2);
        insertionSort(test2);
        System.out.print("After: ");
        displayArray(test2);
        System.out.println("Observation: MAXIMUM shifts (each element shifted all the way)\n");

        // Test 3: Partially-sorted array (best case advantage)
        System.out.println("Test 3: Partially-sorted array (BEST CASE ADVANTAGE)");
        double[] test3 = {30.0, 35.0, 32.0, 40.0, 38.0, 45.0};
        System.out.print("Before: ");
        displayArray(test3);
        insertionSort(test3);
        System.out.print("After: ");
        displayArray(test3);
        System.out.println("Observation: FEWER shifts (Insertion Sort is efficient here!)");
        System.out.println("WARUM: Many elements already close to correct position");
        System.out.println("================================================");
    }

    /**
     * SOLUTION TODO 3.3: Binary search for double array
     *
     * WHY binary search after sorting:
     * - Sorted data enables divide-and-conquer search
     * - Much faster than linear search for large datasets
     * - Trade-off: Sort cost vs repeated search speed
     *
     * ALGORITHM:
     * - Initialisiere low=0, high=length-1
     * - While search space non-empty (low <= high):
     *   - Berechne midpoint
     *   - If match, return index
     *   - If mid < target, search upper half
     *   - If mid > target, search lower half
     * - Gib zurück -1 if not found
     *
     * @param sortedArray Sorted array to search (MUST BE SORTED!)
     * @param target Value to find
     * @return Index where value is found, or -1 if not found
     */
    public int binarySearch(double[] sortedArray, double target) {
        int low = 0;
        int high = sortedArray.length - 1;

        while (low <= high) {
            // Berechne midpoint
            int mid = (low + high) / 2;

            // Check if we found the target
            if (sortedArray[mid] == target) {
                return mid;  // Found!
            }

            // Target is in upper half
            if (sortedArray[mid] < target) {
                low = mid + 1;  // Eliminate lower half
            }
            // Target is in lower half
            else {
                high = mid - 1;  // Eliminate upper half
            }
        }

        return -1;  // Not found (search space exhausted)
    }

    /**
     * SOLUTION TODO 3.4: Demonstrate sort-then-search workflow
     *
     * WHY this demonstration matters:
     * - Shows connection between Lesson 6 (Searching) and Lesson 7 (Sorting)
     * - Illustrates real-world workflow: sort once, search many times
     * - Demonstriert value of preverarbeite data
     *
     * KEY LESSON:
     * - Unsorted data: Must use linear search (slow, checks every element)
     * - Sorted data: Can use binary search (fast, eliminates half each iteration)
     * - For 1000 items: linear=1000 checks, binary=~10 checks (100x faster!)
     */
    public void demonstrateSortThenSearch() {
        System.out.println("Suche for Messwert 43.6...\n");

        // Create unsorted array
        double[] unsortedData = {42.5, 38.1, 45.2, 39.8, 43.6, 40.2};
        double target = 43.6;

        System.out.println("UNSORTED data:");
        displayArray(unsortedData);
        System.out.println("Cannot use binary search - data not sorted!");
        System.out.println("Must use linear search (check each element)...");

        // Linear search simulation
        int linearErgebnis = -1;
        for (int i = 0; i < unsortedData.length; i++) {
            if (unsortedData[i] == target) {
                linearErgebnis = i;
                break;
            }
        }
        System.out.println("Linear search Ergebnis: Found at index " + linearErgebnis);
        System.out.println("Comparisons needed: " + (linearErgebnis + 1) + "\n");

        // Sort the data
        System.out.println("SORTING data using Insertion Sort...");
        insertionSort(unsortedData);
        System.out.println("Sorted:");
        displayArray(unsortedData);
        System.out.println();

        // Binary search on sorted data
        System.out.println("Now we can use BINARY SEARCH:");
        int binaryErgebnis = binarySearch(unsortedData, target);
        System.out.println("Binary search Ergebnis: Found at index " + binaryErgebnis);
        System.out.println("Value: " + unsortedData[binaryErgebnis]);

        System.out.println("\nWHY sorting matters:");
        System.out.println("- Unsorted data: Must use linear search (slow)");
        System.out.println("- Sorted data: Can use binary search (fast)");
        System.out.println("- For 1000 items: linear=1000 checks, binary=~10 checks");
        System.out.println("- Trade-off: Sort cost vs repeated search speed");
        System.out.println("================================================");
    }

    /**
     * SOLUTION TODO 3.5: Compare performance observations
     */
    public void comparePerformanceObservations() {
        System.out.println("\n=== PERFORMANCE OBSERVATIONS ===\n");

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
     * SOLUTION TODO 3.6: Algorithm comparison chart
     */
    public void printAlgorithmComparison() {
        System.out.println("\n=== SORTING ALGORITHM COMPARISON ===\n");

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
    // TEST METHODS
    // ======================================================================

    public void testInsertionSortCorrectness() {
        System.out.println("\n=== TEST 1: Insertion Sort Correctness ===");

        double[] testArray = {42.5, 38.1, 45.2, 39.8, 43.6, 40.2};
        System.out.print("Original: ");
        displayArray(testArray);

        insertionSort(testArray);

        System.out.print("Sorted: ");
        displayArray(testArray);

        boolean isSorted = wahr;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = falsch;
                break;
            }
        }

        System.out.println("Ergebnis: " + (isSorted ? "PASS" : "FAIL"));
    }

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

        System.out.println("Ergebnis: " + (isSorted ? "PASS" : "FAIL"));
    }

    public void testBinarySearchIntegration() {
        System.out.println("\n=== TEST 3: Binary Search Integration ===");

        double[] testArray = {42.5, 38.1, 45.2, 39.8, 43.6, 40.2};
        System.out.print("Original: ");
        displayArray(testArray);

        insertionSort(testArray);
        System.out.print("Sorted: ");
        displayArray(testArray);

        double target = 43.6;
        int Ergebnis = binarySearch(testArray, target);

        System.out.println("Suche for: " + target);
        System.out.println("Ergebnis: " + (Ergebnis != -1 ? "Found at index " + Ergebnis : "Not found"));
        System.out.println("Test: " + (Ergebnis == 4 ? "PASS" : "FAIL"));
    }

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

        System.out.println("Ergebnis: " + (isSorted ? "PASS" : "FAIL"));
    }

    public void runAllTests() {
        System.out.println("=== RUNNING EXERCISE 3 TESTS ===\n");

        testInsertionSortCorrectness();
        testPartiallySorted();
        testBinarySearchIntegration();
        testReverseSorted();

        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }
}
