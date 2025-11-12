/**
 * Exercise 2: Binary Search Implementation
 * Sol 221-233 (12-13 Sols)
 *
 * Learning Focus:
 * - Divide-and-conquer algorithm pattern
 * - Mid-point calculation: mid = (low + high) / 2
 * - Boundary updates: low = mid + 1, high = mid - 1
 * - While loop condition: low <= high
 * - Sorted data requirement (CRITICAL!)
 * - Algorithm tracing for educational understanding
 *
 * Time Estimate: 45-60 minutes
 * Scaffolding Level: Moderate (40% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 6: Searching Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise02 {

    public static void main(String[] args) {
        System.out.println("=== RESOURCE COORDINATE LOOKUP ===\n");

        Exercise02 mission = new Exercise02();

        // Test data: Resource IDs (SORTED in ascending order)
        // WHY sorted: Manifest organized by ID for efficient lookup
        int[] sortedResourceIDs = {1012, 1045, 1203, 1507, 1850, 2001, 2145, 2403, 2756, 3001};

        System.out.println("[SOL 221] RESOURCE MANIFEST - BINARY SEARCH");
        System.out.println("================================================");
        System.out.println("Resource IDs (SORTED ascending):");
        mission.displayArray(sortedResourceIDs);
        System.out.println("Total resources: " + sortedResourceIDs.length);
        System.out.println("================================================\n");

        // Test TODO 2.1: Basic binary search
        System.out.println("[SOL 223] Test 1: Find Resource ID 1507");
        int result1 = mission.findResourceID(sortedResourceIDs, 1507);
        if (result1 != -1) {
            System.out.println("  Result: Found at index " + result1);
            System.out.println("  Resource ID: " + sortedResourceIDs[result1]);
        } else {
            System.out.println("  Result: Not found");
        }
        System.out.println();

        // Test TODO 2.2: Binary search with trace
        System.out.println("[SOL 225] Test 2: Find Resource ID 2145 (with trace)");
        int result2 = mission.findResourceIDWithTrace(sortedResourceIDs, 2145);
        if (result2 != -1) {
            System.out.println("  Final Result: Found at index " + result2);
        } else {
            System.out.println("  Final Result: Not found");
        }
        System.out.println();

        // Test not found case
        System.out.println("[SOL 227] Test 3: Find non-existent Resource ID 1999");
        int result3 = mission.findResourceIDWithTrace(sortedResourceIDs, 1999);
        if (result3 != -1) {
            System.out.println("  Final Result: Found at index " + result3);
        } else {
            System.out.println("  Final Result: Not found (exhausted search space)");
        }
        System.out.println();

        // Test edge cases
        System.out.println("[SOL 229] Test 4: Edge case - First element (ID 1012)");
        int result4 = mission.findResourceID(sortedResourceIDs, 1012);
        System.out.println("  Result: " + (result4 != -1 ? "Found at index " + result4 : "Not found"));
        System.out.println();

        System.out.println("[SOL 231] Test 5: Edge case - Last element (ID 3001)");
        int result5 = mission.findResourceID(sortedResourceIDs, 3001);
        System.out.println("  Result: " + (result5 != -1 ? "Found at index " + result5 : "Not found"));
        System.out.println();

        // Test TODO 2.3: Demonstrate failure on unsorted data
        System.out.println("[SOL 233] Test 6: CRITICAL DEMONSTRATION - Binary search on UNSORTED data");
        mission.demonstrateSortedRequirement();

        System.out.println("\n================================================");
        System.out.println("[SOL 233] BINARY SEARCH TESTING COMPLETE");
        System.out.println("================================================");

        System.out.println("\n=== Exercise 2 Complete ===");
    }

    // ======================================================================
    // TODO SECTION: IMPLEMENT THESE METHODS
    // ======================================================================

    /**
     * TODO 2.1: Implement binary search returning index
     *
     * Binary search uses "divide and conquer":
     * 1. Check middle element
     * 2. If match, return its index
     * 3. If middle < target, search upper half
     * 4. If middle > target, search lower half
     * 5. Repeat until found or no elements left
     *
     * CRITICAL: Array MUST be sorted!
     *
     * STEPS:
     * 1. Initialize low = 0 and high = array.length - 1
     * 2. Loop while low <= high:
     *    a. Calculate mid = (low + high) / 2
     *    b. If array[mid] == target, return mid (found!)
     *    c. If array[mid] < target, set low = mid + 1 (search upper half)
     *    d. If array[mid] > target, set high = mid - 1 (search lower half)
     * 3. After loop, return -1 (not found)
     *
     * WHY binary search:
     * - Much faster than linear search for large sorted data
     * - Eliminates half the possibilities each iteration
     * - 1000 items: linear=1000 checks max, binary=~10 checks max
     *
     * WHY mid + 1 and mid - 1:
     * - We already checked array[mid]
     * - Must exclude it from next search
     * - Using just mid (without +1/-1) can cause infinite loop!
     *
     * WHY low <= high:
     * - Continues while search space is non-empty
     * - When low > high, we've eliminated all possibilities
     *
     * EXPECTED BEHAVIOR:
     * - On sorted [1012, 1045, 1203, 1507, 1850], find 1203 → returns 2
     * - On sorted [1012, 1045, 1203, 1507, 1850], find 1999 → returns -1
     *
     * @param sortedArray Array to search (MUST BE SORTED!)
     * @param target Value to find
     * @return Index where value is found, or -1 if not found
     */
    public int findResourceID(int[] sortedArray, int target) {
        // TODO: Implement binary search here
        // HINT: int low = 0;
        // HINT: int high = sortedArray.length - 1;
        // HINT: while (low <= high) { ... }
        // HINT: int mid = (low + high) / 2;
        // HINT: Compare sortedArray[mid] with target
        // HINT: Update low or high based on comparison
        // HINT: Don't forget to return -1 after the loop!

        return -1;  // Placeholder - replace with your implementation
    }

    /**
     * TODO 2.2: Implement binary search with trace output
     *
     * This method is the SAME algorithm as TODO 2.1, but with added
     * print statements to show how the algorithm works step-by-step.
     *
     * Add these trace outputs INSIDE the while loop:
     * - Print iteration number
     * - Print low, high, mid values
     * - Print array[mid] value
     * - Print which half we're searching next
     *
     * WHY tracing:
     * - Educational: see algorithm working in real-time
     * - Debugging: identify where logic goes wrong
     * - Understanding: visualize how search space shrinks
     *
     * EXAMPLE TRACE OUTPUT:
     * Iteration 1: low=0, high=9, mid=4
     *   array[mid]=1850, target=2145
     *   → 1850 < 2145, search UPPER half
     * Iteration 2: low=5, high=9, mid=7
     *   array[mid]=2403, target=2145
     *   → 2403 > 2145, search LOWER half
     * Iteration 3: low=5, high=6, mid=5
     *   array[mid]=2001, target=2145
     *   → 2001 < 2145, search UPPER half
     * Iteration 4: low=6, high=6, mid=6
     *   array[mid]=2145, target=2145
     *   → FOUND at index 6
     *
     * @param sortedArray Array to search (MUST BE SORTED!)
     * @param target Value to find
     * @return Index where value is found, or -1 if not found
     */
    public int findResourceIDWithTrace(int[] sortedArray, int target) {
        // TODO: Implement binary search with trace output
        // HINT: Same as TODO 2.1, but add print statements inside the loop
        // HINT: Track iteration count: int iteration = 0; then iteration++
        // HINT: Print iteration, low, high, mid, array[mid] each iteration
        // HINT: Print which direction you're searching (upper/lower half)

        return -1;  // Placeholder
    }

    /**
     * TODO 2.3: Demonstrate why binary search requires sorted data
     *
     * This method shows what happens when you use binary search on
     * UNSORTED data. It should:
     *
     * 1. Create an UNSORTED array (mix up the order)
     * 2. Try to find a value that IS in the array using binary search
     * 3. Show that it returns -1 (not found) even though the value exists
     * 4. Explain WHY it failed
     *
     * STEPS:
     * 1. Create unsorted array: {1507, 1012, 2403, 1045, 3001, 1203, 2145}
     * 2. Pick a target that IS in the array (e.g., 1045 at index 3)
     * 3. Call findResourceID() on the unsorted array
     * 4. Print the result
     * 5. Explain that binary search REQUIRES sorted data
     *
     * WHY this matters:
     * - Pitfall #1: Using binary search on unsorted data
     * - Binary search assumes order for comparison logic
     * - If data isn't sorted, comparisons are meaningless
     * - Result: Wrong answers or false negatives
     *
     * KEY LESSON:
     * Always verify data is sorted before using binary search!
     * If unsorted, either:
     * - Use linear search, or
     * - Sort first (you'll learn sorting in Lesson 7)
     */
    public void demonstrateSortedRequirement() {
        System.out.println("================================================");
        System.out.println("IMPORTANT: Why binary search REQUIRES sorted data");
        System.out.println("================================================\n");

        // TODO: Create an UNSORTED array
        // HINT: int[] unsortedIDs = {1507, 1012, 2403, 1045, 3001, 1203, 2145};

        // TODO: Print the unsorted array
        // HINT: System.out.println("Unsorted Resource IDs:");
        // HINT: displayArray(unsortedIDs);

        // TODO: Pick a target that IS in the array (e.g., 1045)
        // HINT: int target = 1045;
        // HINT: System.out.println("Searching for: " + target + " (which IS at index 3)");

        // TODO: Try binary search on unsorted data
        // HINT: int result = findResourceID(unsortedIDs, target);

        // TODO: Show the result and explain
        // HINT: if (result == -1) {
        //           System.out.println("Result: NOT FOUND (even though value exists!)");
        //           System.out.println("WHY: Binary search assumes sorted order");
        //           System.out.println("  The comparison logic breaks down on unsorted data");
        //           System.out.println("LESSON: ALWAYS verify data is sorted first!");
        //       }

        System.out.println("\n(Demonstration placeholder - implement this method)");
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
        System.out.print("  [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    // ======================================================================
    // EXPECTED OUTPUT (partial - yours may vary based on trace implementation)
    // ======================================================================
    //
    // === RESOURCE COORDINATE LOOKUP ===
    //
    // [SOL 221] RESOURCE MANIFEST - BINARY SEARCH
    // ================================================
    // Resource IDs (SORTED ascending):
    //   [1012, 1045, 1203, 1507, 1850, 2001, 2145, 2403, 2756, 3001]
    // Total resources: 10
    // ================================================
    //
    // [SOL 223] Test 1: Find Resource ID 1507
    //   Result: Found at index 3
    //   Resource ID: 1507
    //
    // [SOL 225] Test 2: Find Resource ID 2145 (with trace)
    // Iteration 1: low=0, high=9, mid=4
    //   array[mid]=1850, target=2145
    //   → 1850 < 2145, search UPPER half
    // Iteration 2: low=5, high=9, mid=7
    //   array[mid]=2403, target=2145
    //   → 2403 > 2145, search LOWER half
    // Iteration 3: low=5, high=6, mid=5
    //   array[mid]=2001, target=2145
    //   → 2001 < 2145, search UPPER half
    // Iteration 4: low=6, high=6, mid=6
    //   array[mid]=2145, target=2145
    //   → FOUND at index 6
    //   Final Result: Found at index 6
    //
    // [SOL 227] Test 3: Find non-existent Resource ID 1999
    // Iteration 1: low=0, high=9, mid=4
    //   array[mid]=1850, target=1999
    //   → 1850 < 1999, search UPPER half
    // Iteration 2: low=5, high=9, mid=7
    //   array[mid]=2403, target=1999
    //   → 2403 > 1999, search LOWER half
    // Iteration 3: low=5, high=6, mid=5
    //   array[mid]=2001, target=1999
    //   → 2001 > 1999, search LOWER half
    // Iteration 4: low=5, high=4
    //   → Loop terminates (low > high)
    //   Final Result: Not found (exhausted search space)
    //
    // [SOL 229] Test 4: Edge case - First element (ID 1012)
    //   Result: Found at index 0
    //
    // [SOL 231] Test 5: Edge case - Last element (ID 3001)
    //   Result: Found at index 9
    //
    // [SOL 233] Test 6: CRITICAL DEMONSTRATION - Binary search on UNSORTED data
    // ================================================
    // IMPORTANT: Why binary search REQUIRES sorted data
    // ================================================
    //
    // (Your demonstration output here)
    //
    // ================================================
    // [SOL 233] BINARY SEARCH TESTING COMPLETE
    // ================================================
    //
    // === Exercise 2 Complete ===
    //
    // ======================================================================

    // ======================================================================
    // REFLECTION QUESTIONS (Answer these after completing the exercise)
    // ======================================================================
    //
    // 1. Why does binary search require sorted data?
    //    Think about: How does the algorithm decide which half to search?
    //
    // 2. What happens if you use low = mid or high = mid (without +1/-1)?
    //    Think about: Can the search space shrink? Can you get stuck?
    //
    // 3. Why is binary search faster than linear search for large arrays?
    //    Think about: How many elements are eliminated each iteration?
    //
    // 4. For an array of 1000 items, how many iterations does binary search need (worst case)?
    //    Think about: Each iteration cuts the search space in half
    //    Hint: 2^10 = 1024, so about 10 iterations
    //
    // 5. When would linear search be better than binary search?
    //    Think about: What are the requirements and trade-offs?
    //
    // 6. What does it mean when low > high in binary search?
    //    Think about: What does this say about the search space?
    //
    // 7. How does the trace output help you understand the algorithm?
    //    Think about: What patterns do you notice in how low/high change?
    //
    // ======================================================================
}
