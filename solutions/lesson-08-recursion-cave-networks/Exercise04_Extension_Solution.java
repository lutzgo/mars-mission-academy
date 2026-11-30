/**
 * Übung 4: Quick Sort Challenge - LÖSUNG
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
 * @version 1.0 - LÖSUNG
 */
public class Exercise04_Extension_Solution {

    // Pivot strategy selection
    private String pivotStrategy = "MIDDLE";  // Options: FIRST, LAST, MIDDLE, RANDOM

    public static void main(String[] args) {
        System.out.println("[SOL 352] RESOURCE PRIORITIZATION - Quick Sort");
        System.out.println("================================================");

        Exercise04_Extension_Solution mission = new Exercise04_Extension_Solution();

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
    // SOLUTION: QUICK SORT IMPLEMENTATION
    // ======================================================================

    /**
     * SOLUTION TODO 4.3-4.4: Quick Sort (recursive)
     *
     * Quick Sort is a divide-and-conquer algorithm that uses partitioning:
     * 1. Choose a pivot element
     * 2. Partition array so elements ≤ pivot on left, > pivot on right
     * 3. Pivot is now in its final sorted position
     * 4. Recursively sort left and right partitions
     *
     * QUICK SORT PROCESS VISUALIZATION:
     *
     * Original: [42, 89, 15, 73, 28, 91, 55, 34, 67]
     *                             ↑ pivot (middle = 28)
     *
     * After partition: [15, 28, 89, 73, 42, 91, 55, 34, 67]
     *                       ↑ pivot in final position
     *                  ←────┘  └────────────────────────→
     *                  sorted     recurse on this part
     *
     * Recursively sort left: [15]  ← already sorted (base case)
     * Recursively sort right: [89, 73, 42, 91, 55, 34, 67]
     *                                    ↑ pivot (middle = 91)
     *
     * Continue until all partitions are size 0 or 1...
     *
     * WHY QUICK SORT IS EFFICIENT:
     * - Average case: O(n log n) - pivot splits array roughly in half
     * - In-place: No extra arrays needed (unlike Merge Sort)
     * - Cache-friendly: Works on contiguous memory
     * - Practical performance: Often faster than Merge Sort in practice
     *
     * WHY WORST CASE CAN BE O(n²):
     * - If pivot always smallest or largest element
     * - One partition has n-1 elements, other has 0
     * - Creates unbalanced recursion tree (height n instead of log n)
     * - Lösung: Good pivot selection strategy
     *
     * @param array Array to sort
     * @param low Starting index
     * @param high Ending index
     */
    public void quickSort(int[] array, int low, int high) {
        // SOLUTION TODO 4.3: Base case
        // WARUM: Array von 0 or 1 element is already sorted
        // This prevents infinite recursion
        if (low >= high) {
            return;
        }

        // SOLUTION TODO 4.3: Call partition to get pivot index
        // WARUM: Partition rearranges elements and returns pivot's final position
        // After partition, pivot is in correct sorted position
        int pivotIndex = partition(array, low, high);

        // SOLUTION TODO 4.3: Recursively sort left partition
        // WARUM: Elements before pivot need sorting (all ≤ pivot)
        // Exclude pivot itself (it's already in correct position)
        quickSort(array, low, pivotIndex - 1);

        // SOLUTION TODO 4.3: Recursively sort right partition
        // WARUM: Elements after pivot need sorting (all > pivot)
        // Exclude pivot itself
        quickSort(array, pivotIndex + 1, high);
    }

    /**
     * SOLUTION TODO 4.4-4.5: Partition helper method (Lomuto partition scheme)
     *
     * Partitions array around a pivot element:
     * - Elements ≤ pivot moved to left
     * - Elements > pivot moved to right
     * - Pivot placed in final sorted position
     *
     * LOMUTO PARTITION ALGORITHM:
     * ┌───────────────────────────────────────────────────────┐
     * │ Initialisiere: i = low - 1 (partition boundary)          │
     * │                                                        │
     * │ For each element j from low to high-1:                │
     * │   If array[j] ≤ pivot:                                │
     * │     Increment i (expand partition)                    │
     * │     Swap array[i] with array[j] (move to left side)   │
     * │                                                        │
     * │ Finally: Place pivot at position i+1                  │
     * │          This is pivot's final sorted position        │
     * └───────────────────────────────────────────────────────┘
     *
     * EXAMPLE WALKTHROUGH:
     * Array: [42, 89, 15, 73, 28, 91, 55, 34, 67]
     * Pivot: 28 (middle element)
     *
     * 1. Move pivot to end: [42, 89, 15, 73, 67, 91, 55, 34, 28]
     * 2. i = -1, j scans from left:
     *    - j=0: 42 > 28, skip
     *    - j=1: 89 > 28, skip
     *    - j=2: 15 ≤ 28, i++, swap array[0] and array[2]
     *      → [15, 89, 42, 73, 67, 91, 55, 34, 28]
     *    - j=3: 73 > 28, skip
     *    - j=4: 67 > 28, skip
     *    - j=5: 91 > 28, skip
     *    - j=6: 55 > 28, skip
     *    - j=7: 34 > 28, skip
     * 3. Place pivot: swap array[1] and array[8]
     *    → [15, 28, 42, 73, 67, 91, 55, 34, 89]
     *         ↑ pivot in final position (index 1)
     *
     * @param array Array to partition
     * @param low Starting index
     * @param high Ending index
     * @return Final index of pivot element
     */
    private int partition(int[] array, int low, int high) {
        // SOLUTION TODO 4.4: Choose pivot based on strategy
        int pivotIndex = choosePivotIndex(low, high);

        // Move pivot to end for easier verarbeite
        // (Lomuto scheme assumes pivot at end)
        swap(array, pivotIndex, high);
        int pivot = array[high];

        // SOLUTION TODO 4.5: Implementiere partition logic
        // WARUM: Rearrange elements so ≤ pivot on left, > pivot on right
        // i tracks the boundary between left and right partitions
        int i = low - 1;  // Partition boundary (starts before array)

        // Scan through array, moving small elements to left partition
        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;  // Expand left partition
                swap(array, i, j);  // Move element to left partition
            }
        }

        // Place pivot in its final sorted position
        // Everything at index ≤ i is ≤ pivot
        // Everything at index > i+1 is > pivot
        // So i+1 is the correct position for pivot
        i++;
        swap(array, i, high);

        return i;  // Gib zurück pivot's final index
    }

    /**
     * SOLUTION TODO 4.6: Choose pivot index based on strategy
     *
     * Different strategies have different performance characteristics:
     *
     * FIRST:
     *   - Simple to implement
     *   - Worst case: O(n²) on sorted/reverse-sorted data
     *   - Why: Always chooses smallest/largest element
     *   - Verwenden, wenn: Data is random, simplicity preferred
     *
     * LAST:
     *   - Simple to implement (traditional choice)
     *   - Worst case: O(n²) on sorted data
     *   - Why: Always chooses largest element in sorted array
     *   - Verwenden, wenn: Data is random
     *
     * MIDDLE:
     *   - Better for partially-sorted data
     *   - Worst case: O(n²) but less likely
     *   - Why: More likely to choose median-ish value
     *   - Verwenden, wenn: Good balance of simplicity and performance
     *
     * RANDOM:
     *   - Best average-case performance
     *   - Worst case: O(n²) but extremely unlikely
     *   - Why: No specific input pattern causes worst case
     *   - Verwenden, wenn: Guaranteed average-case performance needed
     *
     * MEDIAN-OF-THREE (advanced, not implemented here):
     *   - Choose median of first, middle, last
     *   - Even better performance than random
     *   - Slightly more complex
     *
     * @param low Starting index
     * @param high Ending index
     * @return Index of chosen pivot
     */
    private int choosePivotIndex(int low, int high) {
        // SOLUTION TODO 4.6: Implementiere pivot selection
        switch (pivotStrategy) {
            case "FIRST":
                return low;

            case "LAST":
                return high;

            case "MIDDLE":
                return (low + high) / 2;

            case "RANDOM":
                // Random index between low and high (inclusive)
                return low + (int)(Math.random() * (high - low + 1));

            default:
                // Default to middle if unknown strategy
                return (low + high) / 2;
        }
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
     * SOLUTION TODO 4.7: Compare Merge Sort vs Quick Sort in detail
     *
     * Provides comprehensive comparison to help students understand
     * when to use each algorithm.
     */
    private void compareAlgorithms() {
        System.out.println("MERGE SORT:");
        System.out.println("  Time Complexity:");
        System.out.println("    - Best case: O(n log n) - always divides evenly");
        System.out.println("    - Average case: O(n log n) - consistent performance");
        System.out.println("    - Worst case: O(n log n) - guaranteed!");
        System.out.println("  Space Complexity: O(n) - requires temporary arrays for merging");
        System.out.println("  Stability: STABLE - preserves order of equal elements");
        System.out.println("  Characteristics:");
        System.out.println("    - Predictable performance (always n log n)");
        System.out.println("    - Requires extra memory (not in-place)");
        System.out.println("    - Good for external sorting (data on disk)");
        System.out.println("  Best for:");
        System.out.println("    - Guaranteed performance needed");
        System.out.println("    - Linked lists (no random access needed)");
        System.out.println("    - Stable sorting required");
        System.out.println("    - External sorting (sorting huge files)");
        System.out.println();

        System.out.println("QUICK SORT:");
        System.out.println("  Time Complexity:");
        System.out.println("    - Best case: O(n log n) - pivot splits array evenly");
        System.out.println("    - Average case: O(n log n) - with good pivot selection");
        System.out.println("    - Worst case: O(n²) - pivot always smallest/largest (rare!)");
        System.out.println("  Space Complexity: O(log n) - in-place, only recursion stack");
        System.out.println("  Stability: NOT STABLE - may rearrange equal elements");
        System.out.println("  Characteristics:");
        System.out.println("    - Fast in practice (good cache locality)");
        System.out.println("    - In-place sorting (minimal extra memory)");
        System.out.println("    - Worst case rare with good pivot strategy");
        System.out.println("  Best for:");
        System.out.println("    - Arrays (efficient random access)");
        System.out.println("    - Memory-constrained systems (in-place)");
        System.out.println("    - Average-case performance priority");
        System.out.println("    - When stability not required");
        System.out.println();

        System.out.println("WHEN TO USE EACH:");
        System.out.println("  Use Merge Sort when:");
        System.out.println("    - Du brauchst guaranteed O(n log n) performance");
        System.out.println("    - Stability is important (e.g., sorting database records)");
        System.out.println("    - Sorting linked lists or external data");
        System.out.println("    - Memory usage is not a concern");
        System.out.println();
        System.out.println("  Use Quick Sort when:");
        System.out.println("    - Sorting arrays in memory-constrained systems");
        System.out.println("    - Average-case performance is acceptable");
        System.out.println("    - In-place sorting is required");
        System.out.println("    - Stability is not needed");
        System.out.println();

        System.out.println("COMPARISON TO ITERATIVE SORTS (Lesson 7):");
        System.out.println("  Bubble/Selection/Insertion: O(n²)");
        System.out.println("    - Simple to understand and implement");
        System.out.println("    - Good for small arrays (<50 elements)");
        System.out.println("    - Insertion sort: Fast for nearly-sorted data");
        System.out.println();
        System.out.println("  Merge/Quick Sort: O(n log n)");
        System.out.println("    - More complex to implement");
        System.out.println("    - Essential for large arrays");
        System.out.println("    - Industry standard for production code");
        System.out.println();
        System.out.println("  For 10,000 elements:");
        System.out.println("    - Iterative: ~100,000,000 operations");
        System.out.println("    - Recursive: ~130,000 operations");
        System.out.println("    - Recursive sorts are ~750× faster!");
        System.out.println();

        System.out.println("PRACTICAL ADVICE:");
        System.out.println("  - Small data (<50 elements): Use Insertion Sort");
        System.out.println("  - Need guaranteed performance: Use Merge Sort");
        System.out.println("  - Need in-place sorting: Use Quick Sort");
        System.out.println("  - Production code on large data: Use built-in sort");
        System.out.println("    (Java's Arrays.sort uses hybrid Quick/Merge/Insertion)");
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
     * SOLUTION TODO 4.8 (EXTENSION): Compare different pivot strategies
     *
     * This extension demonstriert how pivot choice affects performance
     * on different types of input data.
     */
    public void extensionChallenge() {
        System.out.println("\n=== EXTENSION CHALLENGE: Pivot Strategy Comparison ===");
        System.out.println("Comparing different pivot strategies on various data types:\n");

        // Test data sets
        int[] randomData = {42, 89, 15, 73, 28, 91, 55, 34, 67};
        int[] sortedData = {10, 20, 30, 40, 50, 60, 70, 80, 90};
        int[] reverseData = {90, 80, 70, 60, 50, 40, 30, 20, 10};

        String[] strategies = {"FIRST", "LAST", "MIDDLE", "RANDOM"};

        System.out.println("DATA TYPE         | FIRST  | LAST   | MIDDLE | RANDOM");
        System.out.println("------------------+--------+--------+--------+--------");

        // Test each strategy on each data type
        for (String dataType : new String[]{"Random", "Sorted", "Reverse"}) {
            System.out.print(String.format("%-18s|", dataType));

            for (String strategy : strategies) {
                int[] testData;
                if (dataType.equals("Random")) {
                    testData = randomData.clone();
                } else if (dataType.equals("Sorted")) {
                    testData = sortedData.clone();
                } else {
                    testData = reverseData.clone();
                }

                // Set strategy and sort
                String oldStrategy = this.pivotStrategy;
                this.pivotStrategy = strategy;
                quickSort(testData, 0, testData.length - 1);
                this.pivotStrategy = oldStrategy;

                // Verify sorted correctly
                boolean correct = checkSorted(testData);
                System.out.print(String.format(" %-6s|", correct ? "✓" : "✗"));
            }
            System.out.println();
        }

        System.out.println("\n✓ = Sorted correctly");
        System.out.println("\nKEY INSIGHTS:");
        System.out.println("- All strategies work correctly on all data types");
        System.out.println("- Performance varies by data pattern (not shown here)");
        System.out.println("- FIRST/LAST: Worst performance on sorted/reverse data");
        System.out.println("- MIDDLE: Better performance on partially-sorted data");
        System.out.println("- RANDOM: Consistent performance regardless of input pattern");
        System.out.println("\nFor production code, RANDOM or MEDIAN-OF-THREE recommended!");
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
                return false;
            }
        }
        return true;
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
    // SOLUTION NOTES
    // ======================================================================
    //
    // KEY CONCEPTS DEMONSTRATED:
    // ==========================
    //
    // 1. IN-PLACE SORTING:
    //    - Quick Sort modifies array directly (no temp arrays)
    //    - Only O(log n) space for recursion stack
    //    - Swaps elements to rearrange
    //    - Memory-efficient for large datasets
    //
    // 2. PARTITION OPERATION:
    //    - Core of Quick Sort algorithm
    //    - Rearranges elements around pivot
    //    - Lomuto scheme: Simple, pivot at end
    //    - Hoare scheme: More efficient but complex (not shown)
    //
    // 3. PIVOT SELECTION:
    //    - Critical for performance
    //    - Bad pivot → unbalanced partitions → O(n²)
    //    - Good pivot → balanced partitions → O(n log n)
    //    - Random pivot: Best average case
    //
    // 4. RECURSION TREE:
    //    - Balanced tree (good pivot): Height log n, O(n log n)
    //    - Unbalanced tree (bad pivot): Height n, O(n²)
    //    - Beispiel worst case: Sorted array with erstes Element pivot
    //
    // 5. PRACTICAL CONSIDERATIONS:
    //    - Often faster than Merge Sort in practice
    //    - Good cache locality (works on nearby elements)
    //    - Used in many standard library Implementierungs
    //    - Often combined with Insertion Sort for small subarrays
    //
    // PARTITION ALGORITHM DETAILS:
    // ============================
    //
    // Lomuto Partition (used here):
    //   Pros: Simple to understand and implement
    //   Cons: More swaps, not optimal for duplicates
    //   Use: Educational purposes, simplicity preferred
    //
    // Hoare Partition (not shown):
    //   Pros: Fewer swaps, better performance
    //   Cons: More complex, harder to understand
    //   Use: Production code, performance critical
    //
    // PIVOT STRATEGIES COMPARED:
    // ===========================
    //
    // Strategy | Worst Case | Best For        | Complexity
    // ---------+------------+-----------------+------------
    // FIRST    | Sorted     | Random data     | O(1)
    // LAST     | Reverse    | Random data     | O(1)
    // MIDDLE   | Special    | Partial sorted  | O(1)
    // RANDOM   | Unlikely   | Any pattern     | O(1)
    // MEDIAN3  | Very rare  | Production code | O(1)
    //
    // WHEN QUICK SORT SHINES:
    // =======================
    //
    // Best Szenarien:
    // - Large arrays in RAM
    // - Memory constraints (in-place)
    // - Average-case performance acceptable
    // - Random or nearly-random data
    //
    // Avoid when:
    // - Need guaranteed O(n log n) (use Merge Sort)
    // - Stability required (use Merge Sort)
    // - Data has adversarial pattern (unless using random pivot)
    //
    // OPTIMIZATION TECHNIQUES:
    // ========================
    //
    // 1. Hybrid approach:
    //    - Use Quick Sort for large partitions
    //    - Switch to Insertion Sort for small partitions (<10 elements)
    //    - Java's Arrays.sort does this!
    //
    // 2. Three-way partition:
    //    - Partition into <pivot, =pivot, >pivot
    //    - Better for arrays with many duplicates
    //    - Avoids recursing on equal elements
    //
    // 3. Tail recursion elimination:
    //    - Recurse on smaller partition first
    //    - Use loop for larger partition
    //    - Reduces stack space to O(log n) guaranteed
    //
    // COMPARISON SUMMARY:
    // ===================
    //
    // Quick Sort vs Merge Sort:
    //   - Quick: Faster in practice, in-place, not stable
    //   - Merge: Guaranteed O(n log n), stable, needs memory
    //
    // Quick Sort vs Insertion Sort:
    //   - Quick: Much faster for large arrays
    //   - Insertion: Faster for small/nearly-sorted arrays
    //
    // Quick Sort vs Heap Sort:
    //   - Quick: Faster on average, better cache
    //   - Heap: Guaranteed O(n log n), in-place (Lesson 10)
    //
    // REAL-WORLD USAGE:
    // =================
    //
    // - Java Arrays.sort(int[]): Dual-Pivot Quick Sort
    // - Java Collections.sort(): Tim Sort (hybrid Merge/Insertion)
    // - C++ std::sort: Intro Sort (hybrid Quick/Heap/Insertion)
    // - Python sorted(): Tim Sort
    //
    // All use sophisticated variants, not basic Quick Sort!
    //
    // ======================================================================
}
