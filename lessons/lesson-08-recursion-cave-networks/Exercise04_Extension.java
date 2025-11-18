/**
 * Übung 4: Quick Sort Challenge
 * Sol 352-358 (6 Sols)
 *
 * Lernfokus:
 * - Pivot-based partitioning strategy
 * - In-place recursive sorting
 * - Algorithmic design decisions (pivot selection)
 * - Comparing recursive sorting algorithms
 * - Open-ended problem solving
 * - Creative application of recursion
 *
 * Time Estimate: 80-100 Minuten
 * Scaffolding Level: Minimal (10% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 8: Recursion (Cave Networks)
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension {

    // Pivot strategy selection
    private String pivotStrategy = "MIDDLE";  // Options: FIRST, LAST, MIDDLE, RANDOM

    public static void main(String[] args) {
        System.out.println("[SOL 352] RESOURCE PRIORITIZATION - Quick Sort");
        System.out.println("================================================");

        Exercise04_Extension mission = new Exercise04_Extension();

        // Resource priorities (unsorted)
        int[] resourcePriorities = {42, 89, 15, 73, 28, 91, 55, 34, 67};

        System.out.println("Resource priorities (unsorted):");
        mission.displayArray(resourcePriorities);

        System.out.println("\n[SOL 354] QUICK SORT IN PROGRESS...");
        System.out.println("Pivot strategy chosen: " + mission.pivotStrategy);
        mission.explainPivotStrategy();

        // Perform Quick Sort
        mission.quickSort(resourcePriorities, 0, resourcePriorities.length - 1);

        System.out.println("\nSorted resource priorities:");
        mission.displayArray(resourcePriorities);

        // Algorithm comparison
        System.out.println("\n[SOL 356] ALGORITHM COMPARISON:");
        System.out.println("================================================");
        mission.compareAlgorithms();

        System.out.println("\n================================================");
        System.out.println("[SOL 358] MISSIONSSTATUS: All recursive algorithms mastered");
        System.out.println("================================================");

        System.out.println("\n=== Übung 4 Complete ===");
    }

    // ======================================================================
    // TODO SECTION: IMPLEMENT THESE RECURSIVE METHODS
    // ======================================================================

    /**
     * TODO 4.3, 4.4: Implementiere Quick Sort (recursive)
     *
     * QUICK SORT CONCEPT:
     * 1. Choose a "pivot" element
     * 2. PARTITION: Rearrange array so:
     *    - All elements ≤ pivot are on the left
     *    - All elements > pivot are on the right
     *    - Pivot is now in its final sorted position
     * 3. Recursively sort left partition
     * 4. Recursively sort right partition
     *
     * CAVE METAPHOR:
     * - Organizing resource crates by priority
     * - Pick a pivot crate as reference point
     * - Move lower-priority crates to left, higher to right
     * - Pivot crate is now in correct position
     * - Repeat for each partition
     *
     * TODO 4.3: Implementiere Quick Sort structure
     * - Base case: low >= high (0 or 1 element)
     * - Call partition to get pivot's final position
     * - Recursively sort left partition: quickSort(array, low, pivotIndex - 1)
     * - Recursively sort right partition: quickSort(array, pivotIndex + 1, high)
     *
     * WHY Quick Sort is efficient:
     * - Average case: O(n log n) like Merge Sort
     * - In-place: No extra memory needed (unlike Merge Sort)
     * - Worst case: O(n²) if pivot always smallest/largest (rare with good pivot choice)
     *
     * @param array Array to sort
     * @param low Starting index
     * @param high Ending index
     */
    public void quickSort(int[] array, int low, int high) {
        // TODO 4.3: Implementiere base case
        // HINWEIS: if (low >= high) return;
        // YOUR CODE HERE

        // TODO 4.3: Call partition to get pivot index
        // HINWEIS: int pivotIndex = partition(array, low, high);
        // YOUR CODE HERE

        // TODO 4.3: Recursively sort left partition
        // HINWEIS: quickSort(array, low, pivotIndex - 1);
        // YOUR CODE HERE

        // TODO 4.3: Recursively sort right partition
        // HINWEIS: quickSort(array, pivotIndex + 1, high);
        // YOUR CODE HERE
    }

    /**
     * TODO 4.4, 4.5: Implementiere partition helper method
     *
     * PARTITION ALGORITHM (Lomuto partition scheme):
     * 1. Choose pivot (based on strategy)
     * 2. Initialisiere partition index i = low - 1
     * 3. For each element from low to high-1:
     *    - If element ≤ pivot:
     *      - Increment i
     *      - Swap array[i] with current element
     * 4. Place pivot in correct position: swap array[i+1] with pivot
     * 5. Gib zurück pivot's final index (i+1)
     *
     * VISUALIZATION EXAMPLE:
     * Before partition (pivot = 28):
     *   [42, 89, 15, 73, 28, 91, 55, 34, 67]
     *                    ^pivot
     *
     * During partition:
     *   - 42 > 28: skip
     *   - 89 > 28: skip
     *   - 15 ≤ 28: swap to partition boundary
     *   - 73 > 28: skip
     *   - 28: pivot (skip)
     *   - 91 > 28: skip
     *   - 55 > 28: skip
     *   - 34 > 28: skip
     *   - 67 > 28: skip
     *
     * After partition:
     *   [15, 28, 42, 89, 73, 91, 55, 34, 67]
     *        ^pivot in final position
     *
     * TODO 4.4: Choose and implement pivot selection strategy
     * - FIRST: pivot = array[low]
     * - LAST: pivot = array[high]
     * - MIDDLE: pivot = array[(low + high) / 2]
     * - RANDOM: pivot = array[random index between low and high]
     *
     * TODO 4.5: Implementiere partitioning logic
     * - Swap pivot to end (for easier verarbeite)
     * - Partition elements around pivot value
     * - Place pivot in final sorted position
     * - Gib zurück pivot's final index
     *
     * @param array Array to partition
     * @param low Starting index
     * @param high Ending index
     * @return Final index of pivot element
     */
    private int partition(int[] array, int low, int high) {
        // TODO 4.4: Choose pivot based on strategy
        // HINWEIS: int pivotIndex = choosePivotIndex(low, high);
        // HINWEIS: Swap pivot to end for easier verarbeite
        // YOUR CODE HERE

        // TODO 4.5: Implementiere partition logic
        // HINWEIS: Use partition index i = low - 1
        // HINWEIS: Loop through array from low to high-1
        // HINWEIS: If element ≤ pivot, increment i and swap
        // HINWEIS: After loop, place pivot in correct position
        // HINWEIS: Gib zurück final pivot index
        // YOUR CODE HERE

        // Placeholder - replace with your Implementierung
        return low;
    }

    /**
     * TODO 4.6: Choose pivot index based on strategy
     *
     * Different pivot strategies have different performance characteristics:
     * - FIRST: Simple, but worst-case if array already sorted
     * - LAST: Simple, but worst-case if array reverse-sorted
     * - MIDDLE: Better for partially-sorted data
     * - RANDOM: Best average case, unpredictable
     *
     * @param low Starting index
     * @param high Ending index
     * @return Index of chosen pivot
     */
    private int choosePivotIndex(int low, int high) {
        // TODO 4.6: Implementiere pivot selection
        // HINWEIS: switch (pivotStrategy) case FIRST/LAST/MIDDLE/RANDOM
        // YOUR CODE HERE

        // Placeholder
        return (low + high) / 2;
    }

    /**
     * Helper method to swap two elements in array.
     *
     * @param array Array containing elements
     * @param i First index
     * @param j Second index
     */
    private void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    // ======================================================================
    // EXPLANATION AND COMPARISON METHODS
    // ======================================================================

    /**
     * Explain the chosen pivot strategy and why it was selected.
     */
    private void explainPivotStrategy() {
        System.out.println("Reason: ");
        switch (pivotStrategy) {
            case "FIRST":
                System.out.println("  Simple Implementierung, good for random data");
                System.out.println("  Warning: Worst-case O(n²) on already-sorted data");
                break;
            case "LAST":
                System.out.println("  Simple Implementierung, traditional approach");
                System.out.println("  Warning: Worst-case O(n²) on reverse-sorted data");
                break;
            case "MIDDLE":
                System.out.println("  Balanced partitioning for partially-sorted data");
                System.out.println("  Good compromise between simplicity and performance");
                break;
            case "RANDOM":
                System.out.println("  Best average-case performance");
                System.out.println("  Avoids worst-case on any specific input pattern");
                break;
            default:
                System.out.println("  Unknown strategy");
        }
    }

    /**
     * Compare Merge Sort vs Quick Sort in detail.
     */
    private void compareAlgorithms() {
        System.out.println("MERGE SORT:");
        System.out.println("  Time Complexity:");
        System.out.println("    - Best case: O(n log n)");
        System.out.println("    - Average case: O(n log n)");
        System.out.println("    - Worst case: O(n log n)");
        System.out.println("  Space Complexity: O(n) - requires temporary arrays");
        System.out.println("  Stability: STABLE - preserves order of equal elements");
        System.out.println("  Best for:");
        System.out.println("    - Guaranteed performance needed");
        System.out.println("    - Linked lists (no random access needed)");
        System.out.println("    - Stable sorting required");
        System.out.println();

        System.out.println("QUICK SORT:");
        System.out.println("  Time Complexity:");
        System.out.println("    - Best case: O(n log n)");
        System.out.println("    - Average case: O(n log n)");
        System.out.println("    - Worst case: O(n²) - rare with good pivot choice");
        System.out.println("  Space Complexity: O(log n) - in-place, only recursion stack");
        System.out.println("  Stability: NOT STABLE - may rearrange equal elements");
        System.out.println("  Best for:");
        System.out.println("    - Arrays (efficient random access)");
        System.out.println("    - Memory-constrained systems (in-place)");
        System.out.println("    - Average-case performance priority");
        System.out.println();

        System.out.println("WHEN TO USE EACH:");
        System.out.println("  Use Merge Sort when:");
        System.out.println("    - Du brauchst guaranteed O(n log n) performance");
        System.out.println("    - Stability is important");
        System.out.println("    - Sorting linked lists");
        System.out.println();
        System.out.println("  Use Quick Sort when:");
        System.out.println("    - Sorting arrays in memory-constrained systems");
        System.out.println("    - Average-case performance is acceptable");
        System.out.println("    - In-place sorting is required");
        System.out.println();

        System.out.println("COMPARISON TO ITERATIVE SORTS (Lesson 7):");
        System.out.println("  Bubble/Selection/Insertion: O(n²)");
        System.out.println("  Merge/Quick Sort: O(n log n)");
        System.out.println();
        System.out.println("  For 10,000 elements:");
        System.out.println("    - Iterative: ~100,000,000 operations");
        System.out.println("    - Recursive: ~130,000 operations");
        System.out.println("    - Recursive sorts are ~750× faster!");
    }

    /**
     * Zeige an array contents.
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
    // EXTENSION CHALLENGE METHODS
    // ======================================================================

    /**
     * TODO 4.8 (EXTENSION): Implementiere alternative pivot strategy and compare
     *
     * Try implementing multiple pivot strategies and comparing their performance
     * on different types of input data.
     *
     * Challenge ideas:
     * 1. Implementiere all 4 pivot strategies (FIRST, LAST, MIDDLE, RANDOM)
     * 2. Test each on: random, sorted, reverse-sorted, partially-sorted data
     * 3. Zähle comparisons/swaps for each strategy
     * 4. Analyze which strategy performs best on which data type
     */
    public void extensionChallenge() {
        System.out.println("\n=== EXTENSION CHALLENGE ===");
        System.out.println("Comparing different pivot strategies on various data types:\n");

        // Test data sets
        int[] randomData = {42, 89, 15, 73, 28, 91, 55, 34, 67};
        int[] sortedData = {10, 20, 30, 40, 50, 60, 70, 80, 90};
        int[] reverseData = {90, 80, 70, 60, 50, 40, 30, 20, 10};

        // TODO 4.8: Implementiere comparison of strategies
        // Test each strategy on each data type
        // Measure performance characteristics
        // Analyze Ergebniss

        System.out.println("ZU ERLEDIGEN: Implementiere strategy comparison");
        System.out.println("Consider tracking:");
        System.out.println("  - Number of comparisons");
        System.out.println("  - Number of swaps");
        System.out.println("  - Recursion depth");
        System.out.println("  - Best/worst case Szenarien");
    }

    // ======================================================================
    // TEST METHODS (for verification)
    // ======================================================================

    /**
     * Test 1: Random unsorted array
     */
    public void testRandomArray() {
        System.out.println("\n=== TEST 1: Random Unsorted Array ===");

        int[] testArray = {42, 89, 15, 73, 28, 91, 55, 34, 67};
        System.out.print("Original: ");
        displayArray(testArray);

        quickSort(testArray, 0, testArray.length - 1);

        System.out.print("Sorted: ");
        displayArray(testArray);

        boolean isSorted = checkSorted(testArray);
        System.out.println("Status: " + (isSorted ? "PASS - Correctly sorted" : "FAIL"));
    }

    /**
     * Test 2: Reverse-sorted (worst-case for some pivots)
     */
    public void testReverseSorted() {
        System.out.println("\n=== TEST 2: Reverse-Sorted Array (Worst Case) ===");

        int[] testArray = {100, 90, 80, 70, 60, 50};
        System.out.print("Original: ");
        displayArray(testArray);

        quickSort(testArray, 0, testArray.length - 1);

        System.out.print("Sorted: ");
        displayArray(testArray);

        boolean isSorted = checkSorted(testArray);
        System.out.println("Status: " + (isSorted ? "PASS - Handled worst case" : "FAIL"));
    }

    /**
     * Test 3: Already-sorted array
     */
    public void testAlreadySorted() {
        System.out.println("\n=== TEST 3: Already-Sorted Array ===");

        int[] testArray = {10, 20, 30, 40, 50, 60};
        System.out.print("Original: ");
        displayArray(testArray);

        quickSort(testArray, 0, testArray.length - 1);

        System.out.print("Sorted: ");
        displayArray(testArray);

        boolean isSorted = checkSorted(testArray);
        System.out.println("Status: " + (isSorted ? "PASS - Remains sorted" : "FAIL"));
    }

    /**
     * Test 4: All duplicates
     */
    public void testAllDuplicates() {
        System.out.println("\n=== TEST 4: All Duplicates ===");

        int[] testArray = {42, 42, 42, 42, 42};
        System.out.print("Original: ");
        displayArray(testArray);

        quickSort(testArray, 0, testArray.length - 1);

        System.out.print("Sorted: ");
        displayArray(testArray);

        boolean isSorted = checkSorted(testArray);
        System.out.println("Status: " + (isSorted ? "PASS - Duplicates handled" : "FAIL"));
    }

    /**
     * Test 5: Alternating values
     */
    public void testAlternating() {
        System.out.println("\n=== TEST 5: Alternating Values ===");

        int[] testArray = {5, 95, 15, 85, 25, 75};
        System.out.print("Original: ");
        displayArray(testArray);

        quickSort(testArray, 0, testArray.length - 1);

        System.out.print("Sorted: ");
        displayArray(testArray);

        boolean isSorted = checkSorted(testArray);
        System.out.println("Status: " + (isSorted ? "PASS - Alternating sorted" : "FAIL"));
    }

    /**
     * Test 6: Single element
     */
    public void testSingleElement() {
        System.out.println("\n=== TEST 6: Single Element ===");

        int[] testArray = {42};
        System.out.print("Original: ");
        displayArray(testArray);

        quickSort(testArray, 0, testArray.length - 1);

        System.out.print("Sorted: ");
        displayArray(testArray);

        boolean isSorted = checkSorted(testArray);
        System.out.println("Status: " + (isSorted ? "PASS - Base case handled" : "FAIL"));
    }

    /**
     * Test 7: Two elements
     */
    public void testTwoElements() {
        System.out.println("\n=== TEST 7: Two Elements ===");

        int[] testArray = {89, 42};
        System.out.print("Original: ");
        displayArray(testArray);

        quickSort(testArray, 0, testArray.length - 1);

        System.out.print("Sorted: ");
        displayArray(testArray);

        boolean isSorted = checkSorted(testArray);
        System.out.println("Status: " + (isSorted ? "PASS - Two elements sorted" : "FAIL"));
    }

    /**
     * Test 8: Large array (stress test)
     */
    public void testLargeArray() {
        System.out.println("\n=== TEST 8: Large Array (100 elements) ===");

        // Generate array with values 100 down to 1 (reverse order)
        int[] testArray = new int[100];
        for (int i = 0; i < 100; i++) {
            testArray[i] = 100 - i;
        }

        System.out.println("Original: [100, 99, 98, ..., 3, 2, 1]");

        quickSort(testArray, 0, testArray.length - 1);

        System.out.println("Sorted: [1, 2, 3, ..., 98, 99, 100]");

        boolean isSorted = checkSorted(testArray);
        System.out.println("Status: " + (isSorted ? "PASS - Large array sorted" : "FAIL"));
    }

    /**
     * Helper to check if array is sorted.
     *
     * @param array Array to check
     * @return wahr if sorted in ascending order
     */
    private boolean checkSorted(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] > array[i + 1]) {
                return falsch;
            }
        }
        return wahr;
    }

    /**
     * Runs all Übung 4 tests
     */
    public void runAllTests() {
        System.out.println("=== RUNNING EXERCISE 4 TESTS ===\n");

        testRandomArray();
        testReverseSorted();
        testAlreadySorted();
        testAllDuplicates();
        testAlternating();
        testSingleElement();
        testTwoElements();
        testLargeArray();

        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }

    // ======================================================================
    // ERWARTETE AUSGABE
    // ======================================================================
    //
    // [SOL 352] RESOURCE PRIORITIZATION - Quick Sort
    // ================================================
    // Resource priorities (unsorted):
    // [42, 89, 15, 73, 28, 91, 55, 34, 67]
    //
    // [SOL 354] QUICK SORT IN PROGRESS...
    // Pivot strategy chosen: MIDDLE
    // Reason:
    //   Balanced partitioning for partially-sorted data
    //   Good compromise between simplicity and performance
    //
    // Sorted resource priorities:
    // [15, 28, 34, 42, 55, 67, 73, 89, 91]
    //
    // [SOL 356] ALGORITHM COMPARISON:
    // ================================================
    // MERGE SORT:
    //   Time Complexity:
    //     - Best case: O(n log n)
    //     - Average case: O(n log n)
    //     - Worst case: O(n log n)
    //   Space Complexity: O(n) - requires temporary arrays
    //   Stability: STABLE - preserves order of equal elements
    //   Best for:
    //     - Guaranteed performance needed
    //     - Linked lists (no random access needed)
    //     - Stable sorting required
    //
    // QUICK SORT:
    //   Time Complexity:
    //     - Best case: O(n log n)
    //     - Average case: O(n log n)
    //     - Worst case: O(n²) - rare with good pivot choice
    //   Space Complexity: O(log n) - in-place, only recursion stack
    //   Stability: NOT STABLE - may rearrange equal elements
    //   Best for:
    //     - Arrays (efficient random access)
    //     - Memory-constrained systems (in-place)
    //     - Average-case performance priority
    //
    // ================================================
    // [SOL 358] MISSIONSSTATUS: All recursive algorithms mastered
    // ================================================
    //
    // === Übung 4 Complete ===
    //
    // ======================================================================

    // ======================================================================
    // REFLEXIONSFRAGEN (Answer these after completing the exercise)
    // ======================================================================
    //
    // TODO 4.7: Algorithm Comparison Reflection
    //
    // 1. When would you choose Merge Sort over Quick Sort?
    //    Consider: Stability, guaranteed performance, memory constraints
    //
    // 2. When would you choose Quick Sort over Merge Sort?
    //    Consider: In-place sorting, average-case performance, memory usage
    //
    // 3. Why does pivot choice matter for Quick Sort performance?
    //    Think about: Balanced vs unbalanced partitions
    //
    // 4. What happens if you always choose the erstes Element as pivot
    //    on an already-sorted array?
    //    Think about: Worst-case O(n²) behavior
    //
    // 5. How does Quick Sort achieve in-place sorting?
    //    Think about: No temporary arrays, just element swapping
    //
    // 6. Why is Quick Sort called "Quick" if it can be O(n²)?
    //    Think about: Average-case performance, practical usage
    //
    // 7. Compare all four sorting algorithms you've learned:
    //    - Bubble Sort (Lesson 7)
    //    - Selection Sort (Lesson 7)
    //    - Insertion Sort (Lesson 7)
    //    - Merge Sort (Lesson 8)
    //    - Quick Sort (Lesson 8)
    //    When would you use each?
    //
    // 8. How has learning recursion changed your understanding of algorithms?
    //    Reflect on: Problem decomposition, divide-and-conquer, efficiency
    //
    // ======================================================================
}
