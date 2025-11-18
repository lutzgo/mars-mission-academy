/**
 * Übung 3: Merge Sort - Divide and Conquer - LÖSUNG
 * Sol 342-351 (10 Sols)
 *
 * Lernfokus:
 * - Divide-and-conquer strategy with recursion
 * - Understanding split phase vs merge phase
 * - Recursive sorting on subarrays
 * - Merging two sorted subarrays into one
 * - Conceptual "n log n" efficiency
 * - Integration: sort with Merge Sort, search with binary search
 *
 * Time Estimate: 70-90 Minuten
 * Scaffolding Level: Light (20% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 8: Recursion (Cave Networks)
 *
 * @author Mars Mission Programming Academy
 * @version 1.0 - LÖSUNG
 */
public class Exercise03_Lösung {

    // Track recursion depth for visualization
    private int visualizationDepth = 0;

    public static void main(String[] args) {
        System.out.println("[SOL 342] CAVERN ARCHIVES - Merge Sort");
        System.out.println("================================================");

        Exercise03_Lösung mission = new Exercise03_Lösung();

        // Original mineral sample IDs (unsorted)
        int[] mineralSamples = {305, 102, 458, 201, 389, 156, 273, 412};

        System.out.println("Original mineral sample IDs:");
        mission.displayArray(mineralSamples);

        System.out.println("\n[SOL 344] MERGE SORT VISUALIZATION:");
        System.out.println("================================================");

        // Perform Merge Sort with visualization
        mission.mergeSort(mineralSamples, 0, mineralSamples.length - 1);

        System.out.println("\nSorted mineral sample IDs:");
        mission.displayArray(mineralSamples);

        // Integration: Sort + Search
        System.out.println("\n[SOL 347] INTEGRATION: SORT + SEARCH");
        System.out.println("================================================");
        System.out.println("Using binary search to locate sample 273...");
        int searchErgebnis = mission.binarySearch(mineralSamples, 273);
        if (searchErgebnis != -1) {
            System.out.println("Found at index " + searchErgebnis + ": " + mineralSamples[searchErgebnis]);
        } else {
            System.out.println("Not found");
        }

        // Efficiency explanation
        System.out.println("\n[SOL 349] WHY Merge Sort is faster:");
        mission.explainEfficiency();

        System.out.println("\n================================================");
        System.out.println("[SOL 351] MISSIONSSTATUS: Archives sorted efficiently");
        System.out.println("================================================");

        System.out.println("\n=== Übung 3 Complete ===");
    }

    // ======================================================================
    // SOLUTION: MERGE SORT IMPLEMENTATION
    // ======================================================================

    /**
     * SOLUTION TODO 3.1-3.3: Merge Sort (recursive)
     *
     * Dies demonstriert the divide-and-conquer paradigm:
     * 1. DIVIDE: Split problem into smaller subproblems
     * 2. CONQUER: Solve subproblems recursively
     * 3. COMBINE: Merge Lösungs to get final Ergebnis
     *
     * MERGE SORT RECURSION TREE (for 8 elements):
     *
     *                    [305,102,458,201,389,156,273,412]
     *                                 |
     *                    ┌────────────┴────────────┐
     *              [305,102,458,201]          [389,156,273,412]
     *                     |                          |
     *              ┌──────┴──────┐            ┌──────┴──────┐
     *          [305,102]    [458,201]     [389,156]    [273,412]
     *             |            |              |            |
     *          ┌──┴──┐     ┌──┴──┐        ┌──┴──┐     ┌──┴──┐
     *        [305][102]  [458][201]     [389][156]  [273][412]
     *             ↓            ↓              ↓            ↓
     *          [102,305]  [201,458]     [156,389]  [273,412]  ← MERGE phase
     *             └────┬──────┘              └────┬──────┘
     *           [102,201,305,458]          [156,273,389,412]
     *                     └──────────┬────────────┘
     *               [102,156,201,273,305,389,412,458]  ← Final Ergebnis
     *
     * WHY THIS IS EFFICIENT:
     * - Tree height = log₂(n) levels (halving each time)
     * - Each level processes n Elemente insgesamt
     * - Total work = n × log₂(n) operations
     * - Compare to n² for bubble/selection/insertion
     *
     * EXAMPLE: For 1000 elements
     * - Bubble Sort: ~1,000,000 operations (n²)
     * - Merge Sort: ~10,000 operations (n log n)
     * - ~100× faster!
     *
     * @param array Array to sort
     * @param left Left boundary (inclusive)
     * @param right Right boundary (inclusive)
     */
    public void mergeSort(int[] array, int left, int right) {
        // SOLUTION TODO 3.1: Base case
        // WARUM: Array von 0 or 1 element is already sorted
        // This prevents infinite recursion by defining smallest subproblem
        if (left >= right) {
            return;
        }

        // Zeige an split visualization
        displayMergeSortTree(array, left, right, visualizationDepth, "SPLITTING");
        visualizationDepth++;

        // SOLUTION TODO 3.2: Berechne midpoint (split phase)
        // WARUM: Divide array into two roughly equal halves
        // This ensures balanced recursion tree (log n depth)
        int mid = (left + right) / 2;

        // SOLUTION TODO 3.3: Recursive calls on each half
        // WARUM: Sort each half independently before merging
        // Left half gets sorted completely before right half starts
        mergeSort(array, left, mid);        // Sort left half
        mergeSort(array, mid + 1, right);   // Sort right half

        // SOLUTION TODO 3.4: Merge the sorted halves
        // WARUM: Combine two sorted arrays into one sorted array
        // This is the "conquer" step after "divide"
        merge(array, left, mid, right);

        visualizationDepth--;
        displayMergeSortTree(array, left, right, visualizationDepth, "MERGED");
    }

    /**
     * SOLUTION TODO 3.4: Merge helper method
     *
     * Merges two sorted subarrays into one sorted array.
     * This is the CRITICAL operation that makes Merge Sort work!
     *
     * TWO-POINTER MERGE ALGORITHM:
     * ┌──────────────────────────────────────────────┐
     * │ Left array:  [102, 305]    Right array: [201, 458] │
     * │              ↑i                         ↑j          │
     * │                                                     │
     * │ Compare: 102 < 201, so copy 102 to Ergebnis          │
     * │ Ergebnis: [102, _, _, _]                              │
     * │         ↑k                                          │
     * │                                                     │
     * │ Left array:  [102, 305]    Right array: [201, 458] │
     * │                    ↑i                   ↑j          │
     * │                                                     │
     * │ Compare: 305 > 201, so copy 201 to Ergebnis          │
     * │ Ergebnis: [102, 201, _, _]                            │
     * │              ↑k                                     │
     * │                                                     │
     * │ Left array:  [102, 305]    Right array: [201, 458] │
     * │                    ↑i                         ↑j    │
     * │                                                     │
     * │ Compare: 305 < 458, so copy 305 to Ergebnis          │
     * │ Ergebnis: [102, 201, 305, _]                          │
     * │                   ↑k                                │
     * │                                                     │
     * │ Left exhausted, copy remaining: 458                 │
     * │ Ergebnis: [102, 201, 305, 458]  ← Sorted!            │
     * └──────────────────────────────────────────────┘
     *
     * TIME COMPLEXITY: O(n) where n = right - left + 1
     * Each element copied exactly once.
     *
     * @param array Array containing both sorted subarrays
     * @param left Start of left subarray
     * @param mid End of left subarray (start of right is mid+1)
     * @param right End of right subarray
     */
    private void merge(int[] array, int left, int mid, int right) {
        // Berechne sizes of temporary arrays
        int leftSize = mid - left + 1;
        int rightSize = right - mid;

        // SOLUTION TODO 3.4: Create temporary arrays
        // WARUM: Need to store sorted halves while merging
        // Can't merge in-place without overwriting unprocessed elements
        int[] leftArray = new int[leftSize];
        int[] rightArray = new int[rightSize];

        // SOLUTION TODO 3.4: Copy data to temporary arrays
        // WARUM: Preserve original data during merge process
        for (int i = 0; i < leftSize; i++) {
            leftArray[i] = array[left + i];
        }
        for (int j = 0; j < rightSize; j++) {
            rightArray[j] = array[mid + 1 + j];
        }

        // SOLUTION TODO 3.4: Merge temporary arrays back into original
        // WARUM: Combine two sorted arrays into one sorted array
        // Use two-pointer technique for efficient O(n) merge
        int i = 0;  // Index for leftArray
        int j = 0;  // Index for rightArray
        int k = left;  // Index for merged array

        // Compare elements from both arrays, copy smaller one
        while (i < leftSize && j < rightSize) {
            if (leftArray[i] <= rightArray[j]) {
                array[k] = leftArray[i];
                i++;
            } else {
                array[k] = rightArray[j];
                j++;
            }
            k++;
        }

        // SOLUTION TODO 3.4: Copy remaining elements (if any)
        // WARUM: One array may finish before the other
        // Remaining elements are already sorted, just copy them

        // Copy remaining elements from leftArray (if any)
        while (i < leftSize) {
            array[k] = leftArray[i];
            i++;
            k++;
        }

        // Copy remaining elements from rightArray (if any)
        while (j < rightSize) {
            array[k] = rightArray[j];
            j++;
            k++;
        }
    }

    /**
     * SOLUTION TODO 3.7: Binary search integration
     *
     * Demonstriert why sorting is important: enables fast searching!
     * - Unsorted array: Linear search O(n)
     * - Sorted array: Binary search O(log n)
     *
     * WORKFLOW:
     * 1. Sort data with Merge Sort: O(n log n)
     * 2. Search with binary search: O(log n)
     * 3. Total: O(n log n) - worthwhile if searching multiple times!
     *
     * BINARY SEARCH CONCEPT:
     * Like finding a word in a dictionary:
     * - Open to middle
     * - If word is before middle, search left half
     * - If word is after middle, search right half
     * - Repeat until found or no more pages
     *
     * @param array SORTED array to search
     * @param target Value to find
     * @return Index of target, or -1 if not found
     */
    public int binarySearch(int[] array, int target) {
        return binarySearchHelper(array, target, 0, array.length - 1);
    }

    /**
     * Helper method for binary search recursion.
     *
     * RECURSIVE BINARY SEARCH:
     * Base case: left > right (search space exhausted, not found)
     * Recursive cases:
     *   - Target found at mid: return mid
     *   - Target < mid: search left half
     *   - Target > mid: search right half
     *
     * @param array Array to search
     * @param target Value to find
     * @param left Left boundary
     * @param right Right boundary
     * @return Index of target, or -1 if not found
     */
    private int binarySearchHelper(int[] array, int target, int left, int right) {
        // Base case: search space exhausted
        if (left > right) {
            return -1;
        }

        // Berechne midpoint
        int mid = (left + right) / 2;

        // Check if target found
        if (array[mid] == target) {
            return mid;
        }

        // Recurse on appropriate half
        if (target < array[mid]) {
            // Target is in left half
            return binarySearchHelper(array, target, left, mid - 1);
        } else {
            // Target is in right half
            return binarySearchHelper(array, target, mid + 1, right);
        }
    }

    // ======================================================================
    // VISUALIZATION AND EXPLANATION METHODS
    // ======================================================================

    /**
     * Zeige an recursion tree for Merge Sort.
     * Shows split and merge phases visually.
     *
     * @param array Array being sorted
     * @param left Left boundary
     * @param right Right boundary
     * @param depth Recursion depth
     * @param phase "SPLITTING" or "MERGED"
     */
    private void displayMergeSortTree(int[] array, int left, int right, int depth, String phase) {
        String indent = "";
        for (int i = 0; i < depth; i++) {
            indent += "  ";
        }

        if (phase.equals("SPLITTING")) {
            System.out.print(indent + "Splitting ");
            displaySubarray(array, left, right);
        } else if (phase.equals("MERGED")) {
            System.out.print(indent + "Merged → ");
            displaySubarray(array, left, right);
        }
    }

    /**
     * Zeige an a subarray (portion of array).
     *
     * @param array Full array
     * @param left Start index
     * @param right End index
     */
    private void displaySubarray(int[] array, int left, int right) {
        System.out.print("[");
        for (int i = left; i <= right; i++) {
            System.out.print(array[i]);
            if (i < right) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    /**
     * SOLUTION TODO 3.6: Explain efficiency conceptually
     *
     * Explains why Merge Sort is faster than quadratic sorts
     * using intuitive language (no formal Big O notation yet).
     */
    private void explainEfficiency() {
        System.out.println("- Bubble/Selection/Insertion: ~n² operations (quadratic)");
        System.out.println("  - For every element, compare with every other element");
        System.out.println("  - Nested loops: outer n × inner n = n²");
        System.out.println();
        System.out.println("- Merge Sort: ~n log n operations (divide-and-conquer)");
        System.out.println("  - Divides problem in half each time (log n divisions)");
        System.out.println("  - Each division level processes all n elements");
        System.out.println("  - Total: n × log n");
        System.out.println();
        System.out.println("WHY DIVIDING REPEATEDLY IS EFFICIENT:");
        System.out.println("  - Like finding a page in a 1000-page book:");
        System.out.println("    • Linear: Check every page (1000 checks)");
        System.out.println("    • Divide by 2: Only ~10 checks (2^10 = 1024)");
        System.out.println("  - Each division eliminates half the work!");
        System.out.println();
        System.out.println("CONCRETE EXAMPLE:");
        System.out.println("  For 1,000 elements:");
        System.out.println("    - Quadratic: ~1,000,000 operations");
        System.out.println("    - n log n: ~10,000 operations");
        System.out.println("    - Merge Sort is ~100× faster!");
        System.out.println();
        System.out.println("  For 1,000,000 elements:");
        System.out.println("    - Quadratic: ~1,000,000,000,000 operations (trillion!)");
        System.out.println("    - n log n: ~20,000,000 operations (20 million)");
        System.out.println("    - Merge Sort is ~50,000× faster!");
        System.out.println();
        System.out.println("TRADEOFF:");
        System.out.println("  - Merge Sort requires extra memory (temporary arrays)");
        System.out.println("  - For small arrays (<50 elements), overhead may not be worth it");
        System.out.println("  - For large arrays, speed improvement is dramatic!");
    }

    // ======================================================================
    // UTILITY METHODS (provided)
    // ======================================================================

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
    // TEST METHODS (for verification)
    // ======================================================================

    /**
     * Test 1: Unsorted array
     */
    public void testUnsortedArray() {
        System.out.println("\n=== TEST 1: Unsorted Array ===");

        int[] testArray = {305, 102, 458, 201, 389, 156, 273, 412};
        System.out.print("Original: ");
        displayArray(testArray);

        mergeSort(testArray, 0, testArray.length - 1);

        System.out.print("Sorted: ");
        displayArray(testArray);

        boolean isSorted = checkSorted(testArray);
        System.out.println("Status: " + (isSorted ? "PASS - Correctly sorted" : "FAIL"));
    }

    /**
     * Test 2: Reverse-sorted array
     */
    public void testReverseSorted() {
        System.out.println("\n=== TEST 2: Reverse-Sorted Array ===");

        int[] testArray = {500, 400, 300, 200, 100};
        System.out.print("Original: ");
        displayArray(testArray);

        mergeSort(testArray, 0, testArray.length - 1);

        System.out.print("Sorted: ");
        displayArray(testArray);

        boolean isSorted = checkSorted(testArray);
        System.out.println("Status: " + (isSorted ? "PASS - Correctly sorted" : "FAIL"));
    }

    /**
     * Test 3: Already-sorted array
     */
    public void testAlreadySorted() {
        System.out.println("\n=== TEST 3: Already-Sorted Array ===");

        int[] testArray = {100, 200, 300, 400, 500};
        System.out.print("Original: ");
        displayArray(testArray);

        mergeSort(testArray, 0, testArray.length - 1);

        System.out.print("Sorted: ");
        displayArray(testArray);

        boolean isSorted = checkSorted(testArray);
        System.out.println("Status: " + (isSorted ? "PASS - Remains sorted" : "FAIL"));
    }

    /**
     * Test 4: Single element
     */
    public void testSingleElement() {
        System.out.println("\n=== TEST 4: Single Element ===");

        int[] testArray = {42};
        System.out.print("Original: ");
        displayArray(testArray);

        mergeSort(testArray, 0, testArray.length - 1);

        System.out.print("Sorted: ");
        displayArray(testArray);

        boolean isSorted = checkSorted(testArray);
        System.out.println("Status: " + (isSorted ? "PASS - Base case handled" : "FAIL"));
    }

    /**
     * Test 5: Two elements
     */
    public void testTwoElements() {
        System.out.println("\n=== TEST 5: Two Elements ===");

        int[] testArray = {89, 42};
        System.out.print("Original: ");
        displayArray(testArray);

        mergeSort(testArray, 0, testArray.length - 1);

        System.out.print("Sorted: ");
        displayArray(testArray);

        boolean isSorted = checkSorted(testArray);
        System.out.println("Status: " + (isSorted ? "PASS - Two elements sorted" : "FAIL"));
    }

    /**
     * Test 6: Empty array (edge case)
     */
    public void testEmptyArray() {
        System.out.println("\n=== TEST 6: Empty Array ===");

        int[] testArray = {};
        System.out.print("Original: ");
        displayArray(testArray);

        if (testArray.length > 0) {
            mergeSort(testArray, 0, testArray.length - 1);
        }

        System.out.print("Sorted: ");
        displayArray(testArray);

        System.out.println("Status: PASS - Empty array handled (no crash)");
    }

    /**
     * Test 7: Binary search integration
     */
    public void testBinarySearchIntegration() {
        System.out.println("\n=== TEST 7: Binary Search Integration ===");

        int[] testArray = {305, 102, 458, 201, 389, 156, 273, 412};
        System.out.print("Original (unsorted): ");
        displayArray(testArray);

        mergeSort(testArray, 0, testArray.length - 1);

        System.out.print("After Merge Sort: ");
        displayArray(testArray);

        int target = 273;
        int index = binarySearch(testArray, target);

        System.out.println("Suche for " + target + ": Found at index " + index);
        boolean pass = (index != -1 && testArray[index] == target);
        System.out.println("Status: " + (pass ? "PASS - Search found correct element" : "FAIL"));
    }

    /**
     * Test 8: Duplicates handling
     */
    public void testDuplicates() {
        System.out.println("\n=== TEST 8: Array with Duplicates ===");

        int[] testArray = {50, 30, 50, 20, 30, 40};
        System.out.print("Original: ");
        displayArray(testArray);

        mergeSort(testArray, 0, testArray.length - 1);

        System.out.print("Sorted: ");
        displayArray(testArray);

        boolean isSorted = checkSorted(testArray);
        System.out.println("Status: " + (isSorted ? "PASS - Duplicates handled" : "FAIL"));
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
     * Runs all Übung 3 tests
     */
    public void runAllTests() {
        System.out.println("=== RUNNING EXERCISE 3 TESTS ===\n");

        testUnsortedArray();
        testReverseSorted();
        testAlreadySorted();
        testSingleElement();
        testTwoElements();
        testEmptyArray();
        testBinarySearchIntegration();
        testDuplicates();

        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }

    // ======================================================================
    // SOLUTION NOTES
    // ======================================================================
    //
    // KEY CONCEPTS DEMONSTRATED:
    // ==========================
    //
    // 1. DIVIDE-AND-CONQUER PARADIGM:
    //    - Divide: Split problem into smaller subproblems
    //    - Conquer: Solve subproblems recursively
    //    - Combine: Merge Lösungs to get final Ergebnis
    //    - Fundamental algorithmic technique
    //
    // 2. RECURSION TREE STRUCTURE:
    //    - Height: log₂(n) levels (halving repeatedly)
    //    - Width: n elements processed at each level
    //    - Total work: height × width = n log n
    //    - Visualize to understand efficiency
    //
    // 3. MERGE OPERATION:
    //    - Two-pointer technique for O(n) merge
    //    - Requires temporary arrays (space complexity)
    //    - Critical for combining sorted subarrays
    //    - Must handle remaining elements correctly
    //
    // 4. STABILITY:
    //    - Merge Sort is STABLE (preserves relative order of equal elements)
    //    - Important for sorting objects with multiple fields
    //    - Beispiel: Sort by name, then by date - names stay ordered
    //
    // 5. SPACE vs TIME TRADEOFF:
    //    - Merge Sort: Fast (n log n) but needs extra memory (O(n))
    //    - Quick Sort: Fast (n log n average) and in-place (O(log n))
    //    - Choose based on constraints
    //
    // EFFICIENCY INTUITION:
    // =====================
    //
    // Why "n log n" is fast:
    //
    // log₂(1000) ≈ 10:
    //   Dividing 1000 by 2 repeatedly reaches 1 in ~10 steps
    //
    // 1000 × 10 = 10,000 operations (Merge Sort)
    // vs
    // 1000 × 1000 = 1,000,000 operations (Bubble Sort)
    //
    // 100× faster!
    //
    // WHEN TO USE MERGE SORT:
    // =======================
    //
    // Good choice:
    // - Need guaranteed O(n log n) performance
    // - Stability is required
    // - Sorting linked lists (no random access needed)
    // - Large datasets where speed matters
    //
    // Consider alternatives:
    // - Very small arrays (<50 elements): Insertion Sort may be faster
    // - Memory constrained: Quick Sort (in-place)
    // - Already mostly sorted: Insertion Sort
    //
    // COMPARISON TO LESSON 7 SORTS:
    // ==============================
    //
    // Bubble Sort: O(n²) - Simple but slow, good for teaching
    // Selection Sort: O(n²) - Simple but slow, minimal swaps
    // Insertion Sort: O(n²) - Fast for small/nearly sorted arrays
    // Merge Sort: O(n log n) - Fast, stable, needs extra memory
    //
    // For production code on large data: Use Merge Sort or Quick Sort!
    //
    // INTEGRATION WITH BINARY SEARCH:
    // ================================
    //
    // Sorting enables fast searching:
    // - Unsorted: Linear search O(n)
    // - Sorted: Binary search O(log n)
    //
    // Workflow for searchable database:
    // 1. Sort once: O(n log n)
    // 2. Search many times: O(log n) each
    // 3. Much faster than searching unsorted data repeatedly!
    //
    // ======================================================================
}
