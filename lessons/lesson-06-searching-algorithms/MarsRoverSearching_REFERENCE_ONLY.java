/**
 * Mars Rover Searching - Reference Implementierung
 * Sol 213-253
 *
 * REFERENCE ONLY: Complete Implementierung showing all searching concepts.
 * Study this file to understand how search algorithms work.
 *
 * Schlüsselkonzepte Demonstrated:
 * - Linear search (unsorted data)
 * - Binary search (sorted data)
 * - Three return patterns (index, boolean, value)
 * - Algorithm selection logic
 * - Edge case handling
 * - Integration with Lessons 1-5
 *
 * Mars Mission Programming Academy
 * Lesson 6: Searching Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverSearching_REFERENCE_ONLY {

    public static void main(String[] args) {
        System.out.println("=== MARS ROVER SEARCHING - REFERENCE IMPLEMENTATION ===\n");

        MarsRoverSearching_REFERENCE_ONLY mission = new MarsRoverSearching_REFERENCE_ONLY();
        mission.demonstrateAllSearchConcepts();

        System.out.println("\n=== Reference Implementierung Complete ===");
    }

    /**
     * Comprehensive demonstration of all searching concepts.
     *
     * WHY this method exists: Educational demonstration of vollständig functionality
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

        System.out.println("\n================================================");
    }

    // ======================================================================
    // LINEAR SEARCH DEMONSTRATIONS
    // ======================================================================

    /**
     * Demonstriert linear search on unsorted data.
     *
     * WHY linear search: Works on any data, checks each element sequentially
     */
    public void demonstrateLinearSearch() {
        System.out.println("[SOL 213-220] LINEAR SEARCH DEMONSTRATION");
        System.out.println("Scenario: Rover activity log search (unsorted chronological data)\n");

        // WHY unsorted: Activity logs recorded as events happen, not organized by type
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
        System.out.println();

        // Demonstrate not found case
        int target3 = 999;
        System.out.println("Search Test 3: Finde activity code " + target3 + " (not in array)");
        int index3 = linearSearchIndex(activityCodes, target3);
        System.out.println("  Ergebnis: " + (index3 == -1 ? "NOT FOUND (returned -1)" : "Found at " + index3));
    }

    /**
     * Linear search returning index.
     *
     * WHY index-based: Most flexible - tells WHERE item is located
     *
     * @param array Array to search (can be unsorted)
     * @param target Value to find
     * @return Index of first occurrence, or -1 if not found
     */
    public int linearSearchIndex(int[] array, int target) {
        // WHY For-Schleife: Check each element from left to right
        for (int i = 0; i < array.length; i++) {
            // WHY ==: Compare current element with target
            if (array[i] == target) {
                // WHY return i: Found at index i, stop searching
                return i;
            }
        }

        // WHY return -1: Checked all elements, target not found
        // -1 is sentinel value (not a valid index)
        return -1;
    }

    /**
     * Linear search returning boolean.
     *
     * WHY boolean: Simple existence check, clearer intent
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

        // WHY return falsch: Not found
        return falsch;
    }

    // ======================================================================
    // BINARY SEARCH DEMONSTRATIONS
    // ======================================================================

    /**
     * Demonstriert binary search on sorted data.
     *
     * WHY binary search: Much faster for large sorted datasets
     * CRITICAL: Requires sorted data!
     */
    public void demonstrateBinarySearch() {
        System.out.println("[SOL 221-233] BINARY SEARCH DEMONSTRATION");
        System.out.println("Scenario: Resource manifest search (sorted by ID)\n");

        // WHY sorted: Resource IDs assigned sequentially, manifest maintained in order
        int[] sortedResourceIDs = {1012, 1045, 1203, 1507, 1850, 2001, 2145, 2403, 2756, 3001};

        System.out.println("Resource IDs (sorted ascending):");
        printArray(sortedResourceIDs);
        System.out.println();

        // Demonstrate successful search with tracing
        int target1 = 1507;
        System.out.println("Search Test 1: Finde Resource ID " + target1 + " (with trace)");
        int index1 = binarySearchWithTrace(sortedResourceIDs, target1);
        System.out.println("  Final Ergebnis: " + (index1 != -1 ? "Found at index " + index1 : "Not found"));
        System.out.println();

        // Demonstrate not found case
        int target2 = 1999;
        System.out.println("Search Test 2: Finde Resource ID " + target2 + " (not in array)");
        int index2 = binarySearchWithTrace(sortedResourceIDs, target2);
        System.out.println("  Final Ergebnis: " + (index2 != -1 ? "Found at index " + index2 : "Not found"));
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
     * WHY binary search: Eliminates half the possibilities each step
     *
     * @param array Array to search (MUST be sorted!)
     * @param target Value to find
     * @return Index of target, or -1 if not found
     */
    public int binarySearch(int[] array, int target) {
        // WHY low and high: Define boundaries of current search space
        int low = 0;
        int high = array.length - 1;

        // WHY low <= high: Continue while search space is non-empty
        while (low <= high) {
            // WHY (low + high) / 2: Finde middle element
            // Java integer division automatically truncates
            int mid = (low + high) / 2;

            // Check if middle element matches target
            if (array[mid] == target) {
                // WHY return mid: Found the target at middle index
                return mid;
            }

            // If middle is too small, target must be in upper half
            else if (array[mid] < target) {
                // WHY mid + 1: Already checked mid, exclude it from next search
                // Search upper half: [mid+1, high]
                low = mid + 1;
            }

            // If middle is too large, target must be in lower half
            else {
                // WHY mid - 1: Already checked mid, exclude it from next search
                // Search lower half: [low, mid-1]
                high = mid - 1;
            }
        }

        // WHY return -1: Exited loop without finding target
        return -1;
    }

    /**
     * Binary search with educational trace output.
     *
     * WHY trace: Shows algorithm working step-by-step for learning
     *
     * @param array Sorted array to search
     * @param target Value to find
     * @return Index of target, or -1 if not found
     */
    public int binarySearchWithTrace(int[] array, int target) {
        int low = 0;
        int high = array.length - 1;
        int iteration = 0;

        while (low <= high) {
            iteration++;
            int mid = (low + high) / 2;

            // WHY trace output: Educational visualization
            System.out.println("    Iteration " + iteration + ":");
            System.out.println("      low=" + low + ", high=" + high + ", mid=" + mid);
            System.out.println("      array[mid]=" + array[mid] + ", comparing with target=" + target);

            if (array[mid] == target) {
                System.out.println("      → FOUND! Returning index " + mid);
                return mid;
            }
            else if (array[mid] < target) {
                System.out.println("      → array[mid] < target, search UPPER half");
                low = mid + 1;
            }
            else {
                System.out.println("      → array[mid] > target, search LOWER half");
                high = mid - 1;
            }
        }

        System.out.println("    Loop terminated: low=" + low + ", high=" + high + " (low > high)");
        return -1;
    }

    /**
     * Demonstriert why binary search fails on unsorted data.
     *
     * WHY this demonstration: Critical pitfall #1 - binary search requires sorted data
     */
    public void demonstrateBinarySearchFailure() {
        System.out.println("IMPORTANT DEMONSTRATION: Binary search on UNSORTED data");
        System.out.println("WARNUNG: This zeigt why binary search REQUIRES sorted data!\n");

        // WHY unsorted: Deliberately unsorted to show failure
        int[] unsortedData = {1507, 1012, 2403, 1045, 3001, 1203, 2145};

        System.out.println("Unsorted array:");
        printArray(unsortedData);
        System.out.println();

        int target = 1045;
        System.out.println("Suche for " + target + " (which IS in the array at index 3)");
        int Ergebnis = binarySearch(unsortedData, target);

        if (Ergebnis == -1) {
            System.out.println("  Ergebnis: NOT FOUND (returned -1)");
            System.out.println("  WHY IT FAILED: Binary search assumes sorted order");
            System.out.println("  The comparison logic breaks down when data is unsorted");
            System.out.println("  LESSON: Always verify data is sorted before using binary search!");
        } else {
            System.out.println("  Ergebnis: Found at index " + Ergebnis + " (got lucky this time!)");
            System.out.println("  WARNUNG: Ergebnis is unreliable on unsorted data");
        }
    }

    // ======================================================================
    // ALGORITHM SELECTION DEMONSTRATION
    // ======================================================================

    /**
     * Demonstriert choosing between algorithms based on data characteristics.
     *
     * WHY conditional selection: Different algorithms for different situations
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
     * WHY conditional: Binary search only works on sorted data
     *
     * @param array Array to search
     * @param target Value to find
     * @param isSorted Whether array is sorted
     * @return Index of target, or -1 if not found
     */
    public int smartSearch(int[] array, int target, boolean isSorted) {
        // WHY check sorted: Binary search requires sorted data
        if (isSorted) {
            System.out.println("  → Data is SORTED: Using BINARY search (efficient)");
            return binarySearch(array, target);
        } else {
            System.out.println("  → Data is UNSORTED: Using LINEAR search (only option)");
            return linearSearchIndex(array, target);
        }
    }

    /**
     * Demonstriert why index-based returns are most flexible.
     *
     * WHY index is best: Provides position, allows value access, enables further verarbeite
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
            System.out.println("    → Can't access the item or know where it is");
            System.out.println("  - Value return: Would return " + target + " (the value itself)");
            System.out.println("    → We already knew the value (that's what we searched for!)");
            System.out.println("  - Index return: Gives us position, access, and context");
            System.out.println("    → MOST FLEXIBLE AND USEFUL");
        }
    }

    // ======================================================================
    // UTILITY METHODS
    // ======================================================================

    /**
     * Helper method to print array contents.
     *
     * WHY utility method: Avoid repeating print code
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
