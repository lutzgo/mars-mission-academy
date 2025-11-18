/**
 * Mars Rover Searching - Complete SOLUTION
 * Sol 213-253
 *
 * This is a COMPLETE SOLUTION with comprehensive WHY-focused comments.
 * Study this file to understand all searching concepts and best practices.
 *
 * Schlüsselkonzepte Demonstrated:
 * - Linear search (unsorted data)
 * - Binary search (sorted data)
 * - Three return patterns (index, boolean, value)
 * - Algorithm selection logic
 * - Edge case handling
 * - Integration with Lessons 1-5
 * - Performance considerations
 * - Real-world Mars mission applications
 *
 * Mars Mission Programming Academy
 * Lesson 6: Searching Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverSearching_Lösung {

    public static void main(String[] args) {
        System.out.println("=== MARS ROVER SEARCHING - COMPLETE SOLUTION ===\n");

        MarsRoverSearching_Lösung mission = new MarsRoverSearching_Lösung();
        mission.demonstrateAllSearchConcepts();

        System.out.println("\n=== Complete Lösung Implementierung Finished ===");
    }

    /**
     * Comprehensive demonstration of all searching concepts.
     *
     * WHY this method exists:
     * - Educational demonstration of vollständig functionality
     * - Shows all search algorithms in action
     * - Provides real-world Mars mission context
     * - Demonstriert integration of all concepts
     *
     * Structure:
     * 1. Linear search demonstrations
     * 2. Binary search demonstrations
     * 3. Algorithm selection demonstrations
     * 4. Multi-array search demonstrations
     */
    public void demonstrateAllSearchConcepts() {
        System.out.println("[SOL 213] COMPREHENSIVE SEARCH DEMONSTRATION");
        System.out.println("================================================\n");

        // Demonstrate linear search
        demonstrateLinearSearch();

        System.out.println("\n================================================\n");

        // Demonstrate binary search
        demonstrateBinarySearch();

        System.out.println("\n================================================\n");

        // Demonstrate algorithm selection
        demonstrateAlgorithmSelection();

        System.out.println("\n================================================\n");

        // Demonstrate multi-array search
        demonstrateMultiArraySearch();

        System.out.println("\n================================================");
    }

    // ======================================================================
    // LINEAR SEARCH DEMONSTRATIONS
    // ======================================================================

    /**
     * Demonstriert linear search on unsorted data.
     *
     * WHY linear search:
     * - Works on ANY data (sorted or unsorted)
     * - Checks each element sequentially from left to right
     * - Simple to understand and implement
     * - Only option for unsorted data
     *
     * Performance characteristics:
     * - Best case: O(1) - target at first position
     * - Worst case: O(n) - target at last position or not found
     * - Average case: O(n/2) - on average check half the elements
     *
     * When to use:
     * - Data is unsorted
     * - Small datasets (performance difference negligible)
     * - Simplicity preferred over performance
     */
    public void demonstrateLinearSearch() {
        System.out.println("[SOL 213-220] LINEAR SEARCH DEMONSTRATION");
        System.out.println("Scenario: Rover activity log search (unsorted chronological data)\n");

        // WHY unsorted: Activity logs recorded as events happen, not organized by type
        // Real-world: chronological data is naturally unsorted by event code
        int[] activityCodes = {101, 205, 142, 308, 142, 456, 789, 142, 923, 104};

        System.out.println("Activity log codes (chronological, unsorted):");
        printArray(activityCodes);
        System.out.println();

        // Demonstrate index-based return (primary pattern)
        int target1 = 142;
        System.out.println("Search Test 1: Finde activity code " + target1 + " (index-based)");
        int index1 = linearSearchIndex(activityCodes, target1);
        if (index1 != -1) {
            System.out.println("  Ergebnis: Found at index " + index1);
            System.out.println("  Activity code: " + activityCodes[index1]);
            System.out.println("  Note: Returns FIRST occurrence (multiple exist at 2, 4, 7)");
        } else {
            System.out.println("  Ergebnis: Not found");
        }
        System.out.println();

        // Demonstrate boolean return (secondary pattern)
        int target2 = 789;
        System.out.println("Search Test 2: Check if activity code " + target2 + " exists (boolean)");
        boolean exists = linearSearchBoolean(activityCodes, target2);
        System.out.println("  Ergebnis: " + (exists ? "EXISTS" : "DOES NOT EXIST"));
        System.out.println("  Use case: Simple existence checks, validation");
        System.out.println();

        // Demonstrate not found case
        int target3 = 999;
        System.out.println("Search Test 3: Finde activity code " + target3 + " (not in array)");
        int index3 = linearSearchIndex(activityCodes, target3);
        System.out.println("  Ergebnis: " + (index3 == -1 ? "NOT FOUND (returned -1)" : "Found at " + index3));
        System.out.println("  Edge case: Demonstriert proper 'not found' handling");
    }

    /**
     * Linear search returning index.
     *
     * WHY index-based return:
     * - Most flexible pattern
     * - Provides position information
     * - Enables value access via array[index]
     * - Enables existence check via index != -1
     * - Industry standard convention
     *
     * Algorithm steps:
     * 1. Start at index 0
     * 2. Check if current element matches target
     * 3. If match, return current index (early termination)
     * 4. If no match, move to next element
     * 5. Repeat until end of array
     * 6. If reached end without finding, return -1
     *
     * WHY -1 for not found:
     * - Never a valid array index (arrays start at 0)
     * - Unambiguous sentinel value
     * - Industry convention
     * - Easy to check: if (index != -1)
     *
     * @param array Array to search (can be unsorted)
     * @param target Value to find
     * @return Index of first occurrence, or -1 if not found
     */
    public int linearSearchIndex(int[] array, int target) {
        // WHY For-Schleife: Need to check each element from start to end
        // i represents current position in sequential traversal
        for (int i = 0; i < array.length; i++) {
            // WHY ==: Compare current element with target
            if (array[i] == target) {
                // WHY return i immediately: Found at index i, stop searching
                // This is early termination - no need to check remaining elements
                return i;
            }
        }

        // WHY return -1 after loop: Checked all elements, target not found
        // Only reached if loop completes without finding target
        // -1 is sentinel value meaning "not found"
        return -1;
    }

    /**
     * Linear search returning boolean.
     *
     * WHY boolean return:
     * - Simpler conceptually: "does it exist?"
     * - Clearer intent in If-Anweisungs: if (exists(array, target))
     * - Less information than index (doesn't tell WHERE)
     * - Appropriate when you only need existence, not location
     *
     * When to use boolean vs index:
     * - Boolean: Validation checks, simple yes/no questions
     * - Index: Need location, need to access element, need flexibility
     *
     * @param array Array to search
     * @param target Value to find
     * @return wahr if found, falsch if not found
     */
    public boolean linearSearchBoolean(int[] array, int target) {
        // WHY same algorithm: Just different return type
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                // WHY return wahr: Found it, existence confirmed
                return wahr;
            }
        }

        // WHY return falsch: Not found after checking all elements
        return falsch;
    }

    /**
     * Linear search returning value (tertiary pattern).
     *
     * WHY value return (rarely used for primitive arrays):
     * - Returns the actual value if found
     * - More useful with object arrays (can return whole object)
     * - Less useful with primitives (you already have the search target!)
     *
     * When value return makes sense:
     * - Searching array of objects, want to return the whole object
     * - Searching with partial criteria (e.g., find person by ID, return person)
     * - Not as useful for primitive arrays
     *
     * WHY 0 for not found (problematic):
     * - 0 might be a valid value in the array!
     * - Ambiguous: can't distinguish "found 0" from "not found"
     * - Better to use Integer wrapper and return null
     * - Included here for completeness, but index-based is preferred
     *
     * @param array Array to search
     * @param target Value to find
     * @return The value if found, or 0 if not found (problematic!)
     */
    public int linearSearchValue(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                // WHY return array[i]: Gib zurück the value itself
                // For primitives, this is redundant (we already knew target!)
                // More useful for object arrays
                return array[i];
            }
        }

        // WHY 0 problematic: What if 0 is actually in the array?
        // Can't distinguish "found 0" from "not found"
        // This is why index-based is preferred
        return 0;  // Problematic sentinel value
    }

    // ======================================================================
    // BINARY SEARCH DEMONSTRATIONS
    // ======================================================================

    /**
     * Demonstriert binary search on sorted data.
     *
     * WHY binary search:
     * - Much faster for large sorted datasets
     * - O(log n) vs O(n) for linear search
     * - Beispiel: 1000 items - linear: up to 1000 checks, binary: ~10 checks
     *
     * CRITICAL REQUIREMENT:
     * - Array MUST be sorted in ascending order
     * - Binary search assumes order for comparison logic
     * - On unsorted data: produces wrong Ergebniss (silent failure!)
     *
     * How it works:
     * - Divide and conquer approach
     * - Check middle element
     * - Eliminate half the search space each iteration
     * - Repeat until found or search space empty
     */
    public void demonstrateBinarySearch() {
        System.out.println("[SOL 221-233] BINARY SEARCH DEMONSTRATION");
        System.out.println("Scenario: Resource manifest search (sorted by ID)\n");

        // WHY sorted: Resource IDs assigned sequentially, manifest maintained in order
        // Real-world: warehouse systems, databases maintain sorted indices
        int[] sortedResourceIDs = {1012, 1045, 1203, 1507, 1850, 2001, 2145, 2403, 2756, 3001};

        System.out.println("Resource IDs (sorted ascending):");
        printArray(sortedResourceIDs);
        System.out.println();

        // Demonstrate successful search with tracing
        int target1 = 1507;
        System.out.println("Search Test 1: Finde Resource ID " + target1 + " (with trace)");
        int index1 = binarySearchWithTrace(sortedResourceIDs, target1);
        System.out.println("  Final Ergebnis: " + (index1 != -1 ? "Found at index " + index1 : "Not found"));
        System.out.println("  Note: Only needed a few iterations for 10 elements");
        System.out.println();

        // Demonstrate not found case
        int target2 = 1999;
        System.out.println("Search Test 2: Finde Resource ID " + target2 + " (not in array)");
        int index2 = binarySearchWithTrace(sortedResourceIDs, target2);
        System.out.println("  Final Ergebnis: " + (index2 != -1 ? "Found at index " + index2 : "Not found"));
        System.out.println("  Note: Search space narZeileed to empty, confirmed not found");
        System.out.println();

        // Demonstrate edge cases
        System.out.println("Search Test 3: Edge case - Erstes Element");
        int index3 = binarySearch(sortedResourceIDs, 1012);
        System.out.println("  Ergebnis: " + (index3 != -1 ? "Found at index " + index3 : "Not found"));
        System.out.println();

        System.out.println("Search Test 4: Edge case - Last element");
        int index4 = binarySearch(sortedResourceIDs, 3001);
        System.out.println("  Ergebnis: " + (index4 != -1 ? "Found at index " + index4 : "Not found"));
        System.out.println();

        // Demonstrate failure on unsorted data
        demonstrateBinarySearchFailure();
    }

    /**
     * Binary search returning index (standard Implementierung).
     *
     * REQUIRES: array must be sorted in ascending order
     *
     * WHY binary search is faster:
     * - Eliminates half the possibilities each step
     * - Logarithmic time complexity: O(log n)
     * - For 1024 elements: max 10 iterations (2^10 = 1024)
     * - For 1,000,000 elements: max 20 iterations (2^20 = 1,048,576)
     *
     * Algorithm steps:
     * 1. Set low = 0, high = length - 1 (search entire array)
     * 2. While search space non-empty (low <= high):
     *    a. Berechne mid = (low + high) / 2
     *    b. If array[mid] == target: return mid (found!)
     *    c. If array[mid] < target: search upper half (low = mid + 1)
     *    d. If array[mid] > target: search lower half (high = mid - 1)
     * 3. If loop exits: return -1 (not found)
     *
     * Critical details:
     * - WHY low <= high: Continue while search space non-empty
     * - WHY mid + 1 and mid - 1: Must exclude mid or risk infinite loop
     * - WHY works: Sorted array guarantees target is in chosen half
     *
     * @param array Array to search (MUST be sorted!)
     * @param target Value to find
     * @return Index of target, or -1 if not found
     */
    public int binarySearch(int[] array, int target) {
        // WHY low and high: Define boundaries of current search space
        int low = 0;                    // Start at beginning
        int high = array.length - 1;    // Start at end (zero-indexed)

        // WHY low <= high: Continue while search space is non-empty
        // When low > high, we've exhausted all possibilities
        while (low <= high) {
            // WHY (low + high) / 2: Finde middle element of current search space
            // Java integer division automatically truncates (floor)
            int mid = (low + high) / 2;

            // Check if middle element matches target
            if (array[mid] == target) {
                // WHY return mid: Found the target at index mid
                return mid;
            }

            // If middle is too small, target must be in upper half
            else if (array[mid] < target) {
                // WHY mid + 1: Already checked mid, exclude it
                // Search upper half: [mid+1, high]
                // Excluding mid prevents infinite loop
                low = mid + 1;
            }

            // If middle is too large, target must be in lower half
            else {
                // WHY mid - 1: Already checked mid, exclude it
                // Search lower half: [low, mid-1]
                // Excluding mid prevents infinite loop
                high = mid - 1;
            }
        }

        // WHY return -1: Exited loop without finding target
        // low > high means search space is empty
        // Confirmed target doesn't exist in array
        return -1;
    }

    /**
     * Binary search with educational trace output.
     *
     * WHY trace:
     * - Shows algorithm working step-by-step for learning
     * - Visualizes how search space shrinks
     * - Demonstriert efficiency (few iterations needed)
     * - Helps debug logic errors
     *
     * Same algorithm as binarySearch(), with added print statements
     * to show each iteration's state.
     *
     * @param array Sorted array to search
     * @param target Value to find
     * @return Index of target, or -1 if not found
     */
    public int binarySearchWithTrace(int[] array, int target) {
        int low = 0;
        int high = array.length - 1;

        // WHY iteration counter: Show how few steps binary search needs
        int iteration = 0;

        while (low <= high) {
            iteration++;
            int mid = (low + high) / 2;

            // TRACE OUTPUT: Educational visualization
            System.out.println("    Iteration " + iteration + ":");
            System.out.println("      low=" + low + ", high=" + high + ", mid=" + mid);
            System.out.println("      array[mid]=" + array[mid] + ", comparing with target=" + target);

            if (array[mid] == target) {
                System.out.println("      FOUND! Returning index " + mid);
                return mid;
            }
            else if (array[mid] < target) {
                System.out.println("      array[mid] < target, search UPPER half");
                low = mid + 1;
            }
            else {
                System.out.println("      array[mid] > target, search LOWER half");
                high = mid - 1;
            }
        }

        System.out.println("    Loop terminated: low=" + low + ", high=" + high + " (low > high)");
        System.out.println("    Search space exhausted, target not found");
        return -1;
    }

    /**
     * Demonstriert why binary search fails on unsorted data.
     *
     * WHY this demonstration is critical:
     * - Pitfall #1: Using binary search on unsorted data
     * - Binary search can FAIL SILENTLY (no error, wrong Ergebnis)
     * - Shows that assumptions about data are critical
     * - Reinforces SORTED DATA requirement
     *
     * What goes wrong:
     * - Binary search assumes: if mid < target, target must be in upper half
     * - On unsorted data: this assumption is FALSE
     * - Binary search eliminates sections that might contain target
     * - Ergebnis: falsch negatives (says "not found" when item exists)
     *
     * Teaching moment:
     * - Algorithm correctness depends on preconditions
     * - Always verify/document data requirements
     * - Silent failures are more dangerous than errors
     */
    public void demonstrateBinarySearchFailure() {
        System.out.println("CRITICAL DEMONSTRATION: Binary search on UNSORTED data");
        System.out.println("WARNUNG: This zeigt why binary search REQUIRES sorted data!\n");

        // WHY unsorted: Deliberately shuffle order to show failure
        int[] unsortedData = {1507, 1012, 2403, 1045, 3001, 1203, 2145};

        System.out.println("Unsorted array:");
        printArray(unsortedData);
        System.out.println();

        int target = 1045;
        System.out.println("Suche for " + target + " (which IS in the array at index 3)");
        int Ergebnis = binarySearch(unsortedData, target);

        if (Ergebnis == -1) {
            System.out.println("  Ergebnis: NOT FOUND (returned -1)");
            System.out.println();
            System.out.println("WHY IT FAILED:");
            System.out.println("  - Binary search ASSUMES sorted order for comparison logic");
            System.out.println("  - When array[mid] < target, it assumes target is in UPPER half");
            System.out.println("  - But in unsorted data, this assumption is WRONG");
            System.out.println("  - Binary search eliminated the section containing " + target);
            System.out.println();
            System.out.println("CRITICAL LESSON:");
            System.out.println("  NEVER use binary search on unsorted data!");
            System.out.println("  ALWAYS verify data is sorted first");
            System.out.println("  If unsorted, use linear search instead");
            System.out.println("  Or sort the data first (Lesson 7)");
        } else {
            System.out.println("  Ergebnis: Found at index " + Ergebnis + " (got lucky this time!)");
            System.out.println("  WARNUNG: Ergebnis is unreliable on unsorted data");
            System.out.println("  Different targets may produce different (wrong) Ergebniss");
        }
    }

    // ======================================================================
    // ALGORITHM SELECTION DEMONSTRATION
    // ======================================================================

    /**
     * Demonstriert choosing between algorithms based on data characteristics.
     *
     * WHY conditional selection:
     * - Different algorithms for different situations
     * - Binary search only works on sorted data
     * - Linear search works on any data but slower
     * - Smart code adapts to context
     *
     * Decision criteria:
     * - IF data is sorted AND performance matters: use binary search
     * - IF data is unsorted OR dataset is small: use linear search
     * - Trade-offs: setup cost vs search efficiency
     */
    public void demonstrateAlgorithmSelection() {
        System.out.println("[SOL 234-248] ALGORITHM SELECTION DEMONSTRATION");
        System.out.println("Scenario: Equipment database with mixed data\n");

        // Equipment IDs: sorted (numerical, assigned sequentially)
        int[] sortedEquipmentIDs = {1001, 1005, 1012, 1034, 1067, 1089, 1102, 1156, 1203, 1245};

        // Equipment codes: unsorted (assigned as needed, not sequential)
        int[] unsortedEquipmentCodes = {5023, 2301, 7845, 3421, 9012, 1234, 6789, 4567, 8901, 2345};

        System.out.println("Equipment IDs (SORTED):");
        printArray(sortedEquipmentIDs);
        System.out.println();

        System.out.println("Equipment codes (UNSORTED):");
        printArray(unsortedEquipmentCodes);
        System.out.println();

        // Demonstrate smart search with sorted data
        System.out.println("Test 1: Search sorted IDs for 1067");
        int Ergebnis1 = smartSearch(sortedEquipmentIDs, 1067, wahr);
        System.out.println("  Ergebnis: " + (Ergebnis1 != -1 ? "Found at index " + Ergebnis1 : "Not found"));
        System.out.println();

        // Demonstrate smart search with unsorted data
        System.out.println("Test 2: Search unsorted codes for 6789");
        int Ergebnis2 = smartSearch(unsortedEquipmentCodes, 6789, falsch);
        System.out.println("  Ergebnis: " + (Ergebnis2 != -1 ? "Found at index " + Ergebnis2 : "Not found"));
        System.out.println();

        // Demonstrate why index-based returns are most flexible
        demonstrateIndexFlexibility(sortedEquipmentIDs);
    }

    /**
     * Smart search that selects algorithm based on data characteristics.
     *
     * WHY conditional selection:
     * - Binary search only works on sorted data
     * - Different data requires different algorithms
     * - Encapsulates decision logic in one place
     * - Reusable pattern for real-world code
     *
     * Design decisions:
     * - WHY boolean parameter: Caller knows data characteristics
     * - Could check if sorted programmatically, but that's O(n)
     * - Better to trust caller's knowledge
     * - Documents the requirement explicitly
     *
     * Integration:
     * - Uses conditionals from Lesson 2
     * - Uses Methoden from Lesson 5
     * - Uses algorithms from Lesson 6
     * - Shows real-world decision-making
     *
     * @param array Array to search
     * @param target Value to find
     * @param isSorted Whether array is sorted
     * @return Index of target, or -1 if not found
     */
    public int smartSearch(int[] array, int target, boolean isSorted) {
        // WHY check sorted: Determines algorithm choice
        if (isSorted) {
            System.out.println("  Data is SORTED: Using BINARY search (efficient)");
            return binarySearch(array, target);
        } else {
            System.out.println("  Data is UNSORTED: Using LINEAR search (only option)");
            return linearSearchIndex(array, target);
        }
    }

    /**
     * Demonstriert why index-based returns are most flexible.
     *
     * WHY index is best return pattern:
     * - Provides POSITION (the index value itself)
     * - Enables VALUE access (array[index])
     * - Enables CONTEXT (access nearby elements)
     * - Enables EXISTENCE check (index != -1)
     * - Most versatile and informative
     *
     * Comparison with alternatives:
     * - Boolean: Only existence, no position or value
     * - Value: Returns what we searched for (redundant)
     * - Index: Provides all of the above
     */
    public void demonstrateIndexFlexibility(int[] equipmentIDs) {
        System.out.println("DEMONSTRATION: Why index-based returns are most flexible\n");

        int target = 1089;
        int index = binarySearch(equipmentIDs, target);

        if (index != -1) {
            System.out.println("Found Equipment ID " + target + " at index " + index);
            System.out.println("\nWhat we can do with the INDEX:");
            System.out.println("  1. Know the POSITION: index " + index);
            System.out.println("  2. Access the VALUE: equipmentIDs[" + index + "] = " + equipmentIDs[index]);
            System.out.println("  3. Check if FOUND: index != -1 evaluates to wahr");

            if (index > 0) {
                System.out.println("  4. Access PREVIOUS item: equipmentIDs[" + (index-1) + "] = " + equipmentIDs[index-1]);
            }

            if (index < equipmentIDs.length - 1) {
                System.out.println("  5. Access NEXT item: equipmentIDs[" + (index+1) + "] = " + equipmentIDs[index+1]);
            }

            System.out.println("\nComparison with other return patterns:");
            System.out.println("  - Boolean return: Would only tell us 'true' (exists)");
            System.out.println("    Can't access the item or know where it is");
            System.out.println("  - Value return: Would return " + target + " (the value itself)");
            System.out.println("    We already knew the value (that's what we searched for!)");
            System.out.println("  - Index return: Gives us position, access, and context");
            System.out.println("    MOST FLEXIBLE AND USEFUL");
        }
    }

    // ======================================================================
    // MULTI-ARRAY SEARCH DEMONSTRATION
    // ======================================================================

    /**
     * Demonstriert coordinated search across multiple arrays.
     *
     * WHY multi-array search:
     * - Real-world data often split across related arrays
     * - Need to find items meeting criteria in multiple datasets
     * - Combines searching with filtering
     * - Synthesizes concepts from all previous lessons
     */
    public void demonstrateMultiArraySearch() {
        System.out.println("[SOL 249-253] MULTI-ARRAY SEARCH DEMONSTRATION");
        System.out.println("Scenario: Environmental monitoring across three parameters\n");

        // Simulated environmental data
        double[] temperatures = {-35.2, -32.8, -25.7, -20.1, -18.7, -28.3, -30.1, -33.8, -27.2, -19.5};
        double[] radiation = {0.23, 0.25, 0.31, 0.52, 0.48, 0.45, 0.28, 0.25, 0.29, 0.41};
        double[] power = {725, 682, 748, 625, 598, 690, 710, 520, 580, 650};

        System.out.println("Finde Sols meeting multiple criteria:");
        System.out.println("  - Temperature above -25 C");
        System.out.println("  - Radiation below 0.4 mSv/h");
        System.out.println("  - Power above 600 kWh\n");

        int safeSolZähle = 0;

        // WHY single loop: Efficient - check all arrays in one pass
        for (int sol = 0; sol < temperatures.length; sol++) {
            // WHY separate conditions: Clarity and debugging
            boolean tempOK = temperatures[sol] > -25.0;
            boolean radOK = radiation[sol] < 0.4;
            boolean powerOK = power[sol] > 600.0;

            // WHY AND logic: ALL conditions must be wahr
            if (tempOK && radOK && powerOK) {
                System.out.println("  Sol " + sol + ": SAFE for outdoor activities");
                System.out.println("    Temp=" + temperatures[sol] + " C, " +
                                   "Rad=" + radiation[sol] + " mSv/h, " +
                                   "Power=" + power[sol] + " kWh");
                safeSolCount++;
            }
        }

        System.out.println("\nTotal safe Sols identified: " + safeSolCount);
        System.out.println("\nDies demonstriert:");
        System.out.println("  - Parallel Array-Durchlauf");
        System.out.println("  - Multi-criteria filtering");
        System.out.println("  - Combining search with conditional logic");
        System.out.println("  - Real-world application synthesis");
    }

    // ======================================================================
    // UTILITY METHODS
    // ======================================================================

    /**
     * Helper method to print array contents.
     *
     * WHY utility method:
     * - Avoid repeating print code
     * - Consistent formatting across demonstrations
     * - Code reuse principle
     *
     * @param array Array to print
     */
    public void printArray(int[] array) {
        System.out.print("  [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
