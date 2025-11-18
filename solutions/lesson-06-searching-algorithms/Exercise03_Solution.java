/**
 * Ãœbung 3 SOLUTION: Algorithm Selection and Integration
 * Sol 234-248 (15 Sols)
 *
 * This is a COMPLETE SOLUTION with WHY-focused comments.
 * Compare your Implementierung with this to understand design decisions.
 *
 * Mars Mission Programming Academy
 * Lesson 6: Searching Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise03_LÃ¶sung {

    public static void main(String[] args) {
        System.out.println("=== EQUIPMENT TRACKING SYSTEM ===\n");

        Exercise03_LÃ¶sung mission = new Exercise03_LÃ¶sung();

        // Equipment database with mixed data characteristics
        // IDs: SORTED (assigned sequentially)
        int[] sortedEquipmentIDs = {1001, 1005, 1012, 1034, 1067, 1089, 1102, 1156, 1203, 1245};

        // Codes: UNSORTED (assigned as needed, not sequential)
        int[] unsortedEquipmentCodes = {5023, 2301, 7845, 3421, 9012, 1234, 6789, 4567, 8901, 2345};

        System.out.println("[SOL 234] EQUIPMENT DATABASE OVERVIEW");
        System.out.println("================================================");
        System.out.println("Equipment IDs (SORTED by assignment order):");
        mission.displayArray(sortedEquipmentIDs);
        System.out.println("\nEquipment Codes (UNSORTED, assigned as needed):");
        mission.displayArray(unsortedEquipmentCodes);
        System.out.println("================================================\n");

        // Test TODO 3.1: Search sorted IDs using binary search
        System.out.println("[SOL 237] Test 1: Search by Equipment ID (sorted data)");
        int targetID = 1067;
        int Ergebnis1 = mission.searchByEquipmentID(sortedEquipmentIDs, targetID);
        System.out.println("  Searching for ID: " + targetID);
        if (Ergebnis1 != -1) {
            System.out.println("  Ergebnis: Found at index " + Ergebnis1);
            System.out.println("  Equipment ID: " + sortedEquipmentIDs[Ergebnis1]);
        } else {
            System.out.println("  Ergebnis: Not found");
        }
        System.out.println();

        // Test TODO 3.2: Search unsorted codes using linear search
        System.out.println("[SOL 240] Test 2: Search by Equipment Code (unsorted data)");
        int targetCode = 6789;
        int Ergebnis2 = mission.searchByEquipmentCode(unsortedEquipmentCodes, targetCode);
        System.out.println("  Searching for Code: " + targetCode);
        if (Ergebnis2 != -1) {
            System.out.println("  Ergebnis: Found at index " + Ergebnis2);
            System.out.println("  Equipment Code: " + unsortedEquipmentCodes[Ergebnis2]);
        } else {
            System.out.println("  Ergebnis: Not found");
        }
        System.out.println();

        // Test TODO 3.3: Smart search with conditional logic
        System.out.println("[SOL 243] Test 3: Smart Search (automatic algorithm selection)");
        System.out.println("  Test 3a: Search sorted IDs");
        int Ergebnis3a = mission.smartSearch(sortedEquipmentIDs, 1156, wahr);
        System.out.println("  Ergebnis: " + (Ergebnis3a != -1 ? "Found at index " + Ergebnis3a : "Not found"));
        System.out.println();

        System.out.println("  Test 3b: Search unsorted codes");
        int Ergebnis3b = mission.smartSearch(unsortedEquipmentCodes, 3421, falsch);
        System.out.println("  Ergebnis: " + (Ergebnis3b != -1 ? "Found at index " + Ergebnis3b : "Not found"));
        System.out.println();

        // TODO 3.4: Demonstrate index return flexibility
        System.out.println("[SOL 246] ANALYSIS: Why index-based returns are most flexible");
        mission.demonstrateIndexFlexibility(sortedEquipmentIDs);

        System.out.println("\n================================================");
        System.out.println("[SOL 248] EQUIPMENT TRACKING COMPLETE");
        System.out.println("================================================");

        System.out.println("\n=== Ãœbung 3 Complete ===");
    }

    /**
     * TODO 3.1 SOLUTION: Search sorted Equipment IDs using binary search
     *
     * WHY binary search:
     * - Equipment IDs are SORTED (assigned sequentially)
     * - Binary search is O(log n) - much faster for sorted data
     * - 1000 IDs: linear=1000 checks max, binary=~10 checks max
     *
     * WHY this is the right choice:
     * - Take advantage of sorted property
     * - Efficient for large equipment databases
     * - Standard practice for sorted data
     *
     * Design decision:
     * - Reuse binary search algorithm from Ãœbung 2
     * - Same Implementierung, different context
     * - Shows algorithm reusability
     *
     * @param sortedIDs Array von equipment IDs (SORTED)
     * @param targetID ID to find
     * @return Index where ID is found, or -1 if not found
     */
    public int searchByEquipmentID(int[] sortedIDs, int targetID) {
        System.out.println("  Algorithm: BINARY SEARCH (data is sorted)");

        // WHY binary search: Data is sorted, can use divide-and-conquer
        int low = 0;
        int high = sortedIDs.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (sortedIDs[mid] == targetID) {
                return mid;
            }
            else if (sortedIDs[mid] < targetID) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        return -1;
    }

    /**
     * TODO 3.2 SOLUTION: Search unsorted Equipment Codes using linear search
     *
     * WHY linear search:
     * - Equipment codes are UNSORTED (assigned as needed)
     * - Binary search REQUIRES sorted data
     * - Linear search is the ONLY option for unsorted data
     *
     * WHY codes are unsorted:
     * - Codes assigned based on equipment type, not sequentially
     * - No natural ordering maintained
     * - Would need sorting first (Lesson 7) to use binary search
     *
     * Trade-off Analyse:
     * - Linear search is O(n) - slower than binary
     * - But it's the only algorithm that works on unsorted data
     * - For small datasets, performance difference is negligible
     *
     * @param unsortedCodes Array von equipment codes (UNSORTED)
     * @param targetCode Code to find
     * @return Index where code is found, or -1 if not found
     */
    public int searchByEquipmentCode(int[] unsortedCodes, int targetCode) {
        System.out.println("  Algorithm: LINEAR SEARCH (data is unsorted)");

        // WHY linear search: Data is unsorted, must check each element
        // WHY For-Schleife: Sequential traversal from start to end
        for (int i = 0; i < unsortedCodes.length; i++) {
            if (unsortedCodes[i] == targetCode) {
                // WHY return i: Found at this index, exit immediately
                return i;
            }
        }

        // WHY return -1: Checked all elements, not found
        return -1;
    }

    /**
     * TODO 3.3 SOLUTION: Smart search with conditional algorithm selection
     *
     * WHY conditional selection:
     * - Different data characteristics require different algorithms
     * - Binary search only works on sorted data
     * - Smart code adapts to the situation
     *
     * Decision logic:
     * - IF data is sorted ’ use binary search (efficient)
     * - ELSE data is unsorted ’ use linear search (only option)
     *
     * Integration with previous lessons:
     * - Uses conditionals from Lesson 2 (if-else)
     * - Uses Methoden from Lesson 5 (encapsulation)
     * - Uses algorithms from Lesson 6 (search)
     * - Demonstriert real-world decision-making
     *
     * WHY boolean parameter:
     * - Caller knows data characteristics
     * - Method adapts based on parameter
     * - Flexible, reusable design
     *
     * Alternative approach:
     * - Could check if array is sorted programmatically
     * - But that check would be O(n) - defeats binary search advantage!
     * - Better to trust caller's knowledge of data
     *
     * @param array Array to search
     * @param target Value to find
     * @param isSorted Whether the array is sorted
     * @return Index where value is found, or -1 if not found
     */
    public int smartSearch(int[] array, int target, boolean isSorted) {
        // WHY check sorted status: Determines algorithm choice
        if (isSorted) {
            // Data is sorted: use efficient binary search
            System.out.println("  Algorithm: BINARY SEARCH (data is sorted)");

            // WHY binary search: Take advantage of sorted property
            int low = 0;
            int high = array.length - 1;

            while (low <= high) {
                int mid = (low + high) / 2;

                if (array[mid] == target) {
                    return mid;
                }
                else if (array[mid] < target) {
                    low = mid + 1;
                }
                else {
                    high = mid - 1;
                }
            }

            return -1;

        } else {
            // Data is unsorted: must use linear search
            System.out.println("  Algorithm: LINEAR SEARCH (data is unsorted)");

            // WHY linear search: Only option for unsorted data
            for (int i = 0; i < array.length; i++) {
                if (array[i] == target) {
                    return i;
                }
            }

            return -1;
        }
    }

    /**
     * TODO 3.4 SOLUTION: Demonstrate why index-based returns are most flexible
     *
     * WHY index is best:
     * - Provides POSITION (index itself)
     * - Enables VALUE access (array[index])
     * - Enables CONTEXT (access nearby elements)
     * - Enables EXISTENCE check (index != -1)
     *
     * Comparison with other return patterns:
     * - Boolean: Only tells existence (true/false) - minimal information
     * - Value: Returns the value (but we already knew it!) - redundant
     * - Index: Enables all of the above - maximum flexibility
     *
     * Real-world use cases for index:
     * - Aktualisiere element in-place: array[index] = newValue
     * - Zeige an context: show previous/next elements
     * - Position-based logic: if first/letztes Element, handle specially
     * - Sequential verarbeite: process elements starting from found index
     *
     * @param sortedIDs Array to search and demonstrate with
     */
    public void demonstrateIndexFlexibility(int[] sortedIDs) {
        System.out.println("================================================");

        // WHY pick 1089: Exists in middle of array (not edge case)
        int target = 1089;
        System.out.println("Demonstration: Searching for Equipment ID " + target);
        System.out.println();

        // WHY use our own method: Shows method reuse
        int index = searchByEquipmentID(sortedIDs, target);
        System.out.println();

        if (index != -1) {
            // Found the target - demonstrate what we can do with the index
            System.out.println("Found Equipment ID " + target + " at index " + index);
            System.out.println();
            System.out.println("What we can do with the INDEX:");

            // 1. Know the position
            System.out.println("  1. Know the POSITION: index " + index);
            System.out.println("     ’ Useful for: position-based logic, ordering, relationships");

            // 2. Access the value
            System.out.println("  2. Access the VALUE: sortedIDs[" + index + "] = " + sortedIDs[index]);
            System.out.println("     ’ Useful for: verification, display, verarbeite");

            // 3. Check existence
            System.out.println("  3. Check EXISTENCE: index != -1 evaluates to wahr");
            System.out.println("     ’ Useful for: validation, conditional logic");

            // 4. Access previous element (if not at start)
            if (index > 0) {
                System.out.println("  4. Access PREVIOUS: sortedIDs[" + (index-1) + "] = " + sortedIDs[index-1]);
                System.out.println("     ’ Useful for: context, comparisons, sequential verarbeite");
            }

            // 5. Access next element (if not at end)
            if (index < sortedIDs.length - 1) {
                System.out.println("  5. Access NEXT: sortedIDs[" + (index+1) + "] = " + sortedIDs[index+1]);
                System.out.println("     ’ Useful for: context, comparisons, sequential verarbeite");
            }

            System.out.println();
            System.out.println("Comparison with other return patterns:");

            // Boolean return comparison
            System.out.println("  - Boolean return: Would only tell us 'true' (exists)");
            System.out.println("    ’ Can't access the item or know its position");
            System.out.println("    ’ Can't access surrounding context");
            System.out.println("    ’ Limited to yes/no questions");

            // Value return comparison
            System.out.println("  - Value return: Would return " + target + " (the value itself)");
            System.out.println("    ’ We already knew the value (that's what we searched for!)");
            System.out.println("    ’ Redundant information in most cases");
            System.out.println("    ’ Can't determine position or access neighbors");

            // Index return advantage
            System.out.println("  - Index return: Gives position, access, AND context");
            System.out.println("    ’ MOST FLEXIBLE AND USEFUL!");
            System.out.println("    ’ Can derive existence (index != -1)");
            System.out.println("    ’ Can access value (array[index])");
            System.out.println("    ’ Can navigate to neighbors");
            System.out.println("    ’ Industry standard for search Methoden");

        } else {
            // Not found case
            System.out.println("Equipment ID " + target + " not found (index = -1)");
            System.out.println();
            System.out.println("Even in 'not found' case, index return is clear:");
            System.out.println("  - -1 is unambiguous (never a valid index)");
            System.out.println("  - Easy to check: if (index != -1) { ... }");
            System.out.println("  - Industry standard convention");
        }

        System.out.println("================================================");
    }

    /**
     * Helper method to display array contents.
     *
     * WHY utility method: Code reuse, consistent formatting
     * Same pattern as Exercises 1 and 2 for consistency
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
}
