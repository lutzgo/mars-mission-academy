/**
 * Übung 3: Merge Sort - Divide and Conquer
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
 * @version 1.0
 */
public class Exercise03 {

    // Track recursion depth for visualization
    private int visualizationDepth = 0;

    public static void main(String[] args) {
        System.out.println("[SOL 342] CAVERN ARCHIVES - Merge Sort");
        System.out.println("================================================");

        Exercise03 mission = new Exercise03();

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
    // TODO SECTION: IMPLEMENT THESE RECURSIVE METHODS
    // ======================================================================

    /**
     * TODO 3.1, 3.2, 3.3: Implementiere Merge Sort (recursive)
     *
     * DIVIDE-AND-CONQUER CONCEPT:
     * 1. DIVIDE: Split array into two halves
     * 2. CONQUER: Recursively sort each half
     * 3. COMBINE: Merge the two sorted halves
     *
     * CAVE METAPHOR:
     * - Sorting cavern archive by dividing piles repeatedly
     * - Each split makes problem smaller
     * - Base case: pile of 1 (already sorted)
     * - Merge: combine two sorted piles into one sorted pile
     *
     * TODO 3.1: Implementiere base case
     * - If left >= right, array segment has 0 or 1 element
     * - Already sorted! Just return
     * - This prevents infinite recursion
     *
     * TODO 3.2: Implementiere split phase
     * - Berechne midpoint: mid = (left + right) / 2
     * - This divides problem in half
     *
     * TODO 3.3: Implementiere recursive calls
     * - Sort left half: mergeSort(array, left, mid)
     * - Sort right half: mergeSort(array, mid + 1, right)
     * - After both calls return, both halves are sorted
     * - Then call merge to combine them
     *
     * VISUALIZATION:
     * Splitting [305, 102, 458, 201, 389, 156, 273, 412]
     *   Splitting [305, 102, 458, 201]
     *     Splitting [305, 102]
     *       Split to [305] and [102]
     *       Merging → [102, 305]
     *     Splitting [458, 201]
     *       Split to [458] and [201]
     *       Merging → [201, 458]
     *     Merging [102, 305] and [201, 458] → [102, 201, 305, 458]
     *   ...continues for right half...
     *
     * EXPECTED BEHAVIOR:
     * Input:  [305, 102, 458, 201, 389, 156, 273, 412]
     * Ausgabe: [102, 156, 201, 273, 305, 389, 412, 458]
     *
     * @param array Array to sort
     * @param left Left boundary (inclusive)
     * @param right Right boundary (inclusive)
     */
    public void mergeSort(int[] array, int left, int right) {
        // TODO 3.1: Implementiere base case
        // HINWEIS: if (left >= right) return;
        // HINWEIS: This means 0 or 1 element (already sorted)
        // YOUR CODE HERE

        // Zeige an split visualization
        displayMergeSortTree(array, left, right, visualizationDepth, "SPLITTING");
        visualizationDepth++;

        // TODO 3.2: Implementiere split phase (calculate midpoint)
        // HINWEIS: int mid = (left + right) / 2;
        // YOUR CODE HERE

        // TODO 3.3: Implementiere recursive calls on each half
        // HINWEIS: mergeSort(array, left, mid);        // Sort left half
        // HINWEIS: mergeSort(array, mid + 1, right);   // Sort right half
        // YOUR CODE HERE

        // TODO 3.4: Call merge to combine sorted halves
        // HINWEIS: merge(array, left, mid, right);
        // YOUR CODE HERE

        visualizationDepth--;
        displayMergeSortTree(array, left, right, visualizationDepth, "MERGED");
    }

    /**
     * TODO 3.4: Implementiere merge helper method
     *
     * MERGE CONCEPT:
     * Combines two sorted subarrays into one sorted array.
     * - Left subarray: array[left...mid]
     * - Right subarray: array[mid+1...right]
     * - Ergebnis: array[left...right] is sorted
     *
     * ALGORITHM:
     * 1. Create temporary arrays for left and right halves
     * 2. Use two pointers (one for each half)
     * 3. Compare elements, copy smaller one to original array
     * 4. Advance pointer of array we copied from
     * 5. Copy any remaining elements from either half
     *
     * CAVE METAPHOR:
     * Two sorted piles of mineral samples merged into one sorted pile
     * - Compare top samples from each pile
     * - Take smaller one and place in final pile
     * - Repeat until both piles empty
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

        // TODO 3.4: Create temporary arrays
        // HINWEIS: int[] leftArray = new int[leftSize];
        // HINWEIS: int[] rightArray = new int[rightSize];
        // YOUR CODE HERE

        // TODO 3.4: Copy data to temporary arrays
        // HINWEIS: Use loops to copy array[left...mid] to leftArray
        // HINWEIS: and array[mid+1...right] to rightArray
        // YOUR CODE HERE

        // TODO 3.4: Merge temporary arrays back into original
        // HINWEIS: Use three index variables: i (left array), j (right array), k (merged array)
        // HINWEIS: Compare leftArray[i] and rightArray[j]
        // HINWEIS: Copy smaller one to array[k]
        // HINWEIS: Increment appropriate indices
        // YOUR CODE HERE

        // TODO 3.4: Copy remaining elements (if any)
        // HINWEIS: One of the arrays might have leftover elements
        // HINWEIS: Copy all remaining from leftArray
        // HINWEIS: Copy all remaining from rightArray
        // YOUR CODE HERE
    }

    /**
     * TODO 3.7: Integrate with binary search from Lesson 6
     *
     * Binary search only works on SORTED arrays.
     * Dies demonstriert why sorting is important!
     *
     * BINARY SEARCH REMINDER:
     * - Divide array in half repeatedly
     * - Check if target is in left or right half
     * - Continue until found or search space exhausted
     * - O(log n) efficiency - very fast!
     *
     * @param array SORTED array to search
     * @param target Value to find
     * @return Index of target, or -1 if not found
     */
    public int binarySearch(int[] array, int target) {
        // TODO 3.7: Implementiere binary search (recursive version)
        // HINWEIS: Du kannst copy from Lesson 6 or implement fresh
        // HINWEIS: Base case: left > right (not found)
        // HINWEIS: Berechne mid, check if target found
        // HINWEIS: Recurse on left or right half
        // YOUR CODE HERE

        return binarySearchHelper(array, target, 0, array.length - 1);
    }

    /**
     * Helper method for binary search recursion.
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
            return binarySearchHelper(array, target, left, mid - 1);
        } else {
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
     * Explain why Merge Sort is more efficient than quadratic sorts.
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

        mergeSort(testArray, 0, testArray.length - 1);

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
    // ERWARTETE AUSGABE
    // ======================================================================
    //
    // [SOL 342] CAVERN ARCHIVES - Merge Sort
    // ================================================
    // Original mineral sample IDs:
    // [305, 102, 458, 201, 389, 156, 273, 412]
    //
    // [SOL 344] MERGE SORT VISUALIZATION:
    // ================================================
    // Splitting [305, 102, 458, 201, 389, 156, 273, 412]
    //   Splitting [305, 102, 458, 201]
    //     Splitting [305, 102]
    //       Splitting [305]
    //       Merged → [305]
    //       Splitting [102]
    //       Merged → [102]
    //     Merged → [102, 305]
    //     Splitting [458, 201]
    //       Splitting [458]
    //       Merged → [458]
    //       Splitting [201]
    //       Merged → [201]
    //     Merged → [201, 458]
    //   Merged → [102, 201, 305, 458]
    //   Splitting [389, 156, 273, 412]
    //     Splitting [389, 156]
    //       Splitting [389]
    //       Merged → [389]
    //       Splitting [156]
    //       Merged → [156]
    //     Merged → [156, 389]
    //     Splitting [273, 412]
    //       Splitting [273]
    //       Merged → [273]
    //       Splitting [412]
    //       Merged → [412]
    //     Merged → [273, 412]
    //   Merged → [156, 273, 389, 412]
    // Merged → [102, 156, 201, 273, 305, 389, 412, 458]
    //
    // Sorted mineral sample IDs:
    // [102, 156, 201, 273, 305, 389, 412, 458]
    //
    // [SOL 347] INTEGRATION: SORT + SEARCH
    // ================================================
    // Using binary search to locate sample 273...
    // Found at index 3: 273
    //
    // [SOL 349] WHY Merge Sort is faster:
    // - Bubble/Selection/Insertion: ~n² operations (quadratic)
    //   - For every element, compare with every other element
    //   - Nested loops: outer n × inner n = n²
    //
    // - Merge Sort: ~n log n operations (divide-and-conquer)
    //   - Divides problem in half each time (log n divisions)
    //   - Each division level processes all n elements
    //   - Total: n × log n
    //
    // CONCRETE EXAMPLE:
    //   For 1,000 elements:
    //     - Quadratic: ~1,000,000 operations
    //     - n log n: ~10,000 operations
    //     - Merge Sort is ~100× faster!
    //
    // ================================================
    // [SOL 351] MISSIONSSTATUS: Archives sorted efficiently
    // ================================================
    //
    // === Übung 3 Complete ===
    //
    // ======================================================================

    // ======================================================================
    // REFLEXIONSFRAGEN (Answer these after completing the exercise)
    // ======================================================================
    //
    // 1. Why is the base case "left >= right" instead of just "array.length == 1"?
    //    Think about: Working with array segments, not whole arrays
    //
    // 2. How many times is the array split before reaching base case?
    //    Think about: log₂(n) - halving repeatedly
    //
    // 3. Why does the merge operation need temporary arrays?
    //    Think about: Can't overwrite elements we haven't processed yet
    //
    // 4. What happens if you forget to copy remaining elements after merge loop?
    //    Think about: One array might finish before the other
    //
    // 5. How does "n log n" relate to the recursion tree depth and width?
    //    Think about: Depth = log n, each level processes n elements
    //
    // 6. Why is Merge Sort faster than Bubble Sort for large arrays?
    //    Think about: 1,000,000 vs 10,000 operations for 1000 elements
    //
    // 7. When might you prefer NOT to use Merge Sort?
    //    Think about: Memory usage (temporary arrays), very small arrays
    //
    // 8. How does sorting enable efficient binary search?
    //    Think about: Can't divide search space without knowing order
    //
    // ======================================================================
}
