/**
 * Übung 3: Algorithm Selection and Integration
 * Sol 234-248 (15 Sols)
 *
 * Lernfokus:
 * - Conditional algorithm selection (if sorted use binary, else use linear)
 * - Comparing performance characteristics
 * - Understanding when to use which algorithm
 * - Why index-based returns are most flexible
 * - Integration with Lesson 2 (conditionals) and Lesson 5 (Methoden)
 *
 * Time Estimate: 45-60 Minuten
 * Scaffolding Level: Light (20% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 6: Searching Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise03 {

    public static void main(String[] args) {
        System.out.println("=== EQUIPMENT TRACKING SYSTEM ===\n");

        Exercise03 mission = new Exercise03();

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

        System.out.println("\n=== Übung 3 Complete ===");
    }

    // ======================================================================
    // TODO SECTION: IMPLEMENT THESE METHODS
    // ======================================================================

    /**
     * TODO 3.1: Search sorted Equipment IDs using binary search
     *
     * Equipment IDs are sorted (assigned sequentially), so binary search
     * is the best choice.
     *
     * IMPLEMENTATION:
     * - Use binary search algorithm (from Übung 2)
     * - low = 0, high = array.length - 1
     * - while (low <= high): calculate mid, compare, update boundaries
     * - Gib zurück index if found, -1 if not found
     *
     * WHY binary search:
     * - IDs are SORTED
     * - Binary search is much faster for sorted data
     * - Takes advantage of the sorted property
     *
     * @param sortedIDs Array von equipment IDs (SORTED)
     * @param targetID ID to find
     * @return Index where ID is found, or -1 if not found
     */
    public int searchByEquipmentID(int[] sortedIDs, int targetID) {
        System.out.println("  Algorithm: BINARY SEARCH (data is sorted)");

        // ZU ERLEDIGEN: Implementiere binary search here
        // Copy your Implementierung from Übung 2

        return -1;  // Placeholder
    }

    /**
     * TODO 3.2: Search unsorted Equipment Codes using linear search
     *
     * Equipment codes are NOT sorted (assigned as needed), so linear search
     * is the only option.
     *
     * IMPLEMENTATION:
     * - Use linear search algorithm (from Übung 1)
     * - for (int i = 0; i < array.length; i++)
     * - if (array[i] == target) return i
     * - Gib zurück -1 if not found
     *
     * WHY linear search:
     * - Codes are UNSORTED
     * - Binary search won't work on unsorted data
     * - Must check each element sequentially
     *
     * @param unsortedCodes Array von equipment codes (UNSORTED)
     * @param targetCode Code to find
     * @return Index where code is found, or -1 if not found
     */
    public int searchByEquipmentCode(int[] unsortedCodes, int targetCode) {
        System.out.println("  Algorithm: LINEAR SEARCH (data is unsorted)");

        // ZU ERLEDIGEN: Implementiere linear search here
        // Copy your Implementierung from Übung 1

        return -1;  // Placeholder
    }

    /**
     * TODO 3.3: Smart search with conditional algorithm selection
     *
     * This method chooses the appropriate search algorithm based on
     * whether the data is sorted or not.
     *
     * DECISION LOGIC:
     * - IF data is sorted → use binary search (faster)
     * - ELSE data is unsorted → use linear search (only option)
     *
     * IMPLEMENTATION:
     * if (isSorted) {
     *     // Use binary search algorithm
     * } else {
     *     // Use linear search algorithm
     * }
     *
     * WHY conditional selection:
     * - Different data characteristics require different algorithms
     * - Binary search only works on sorted data
     * - Smart code adapts to the situation
     *
     * INTEGRATION:
     * - Uses conditionals from Lesson 2
     * - Uses Methoden/algorithms from Lesson 5/6
     * - Demonstriert decision-making in programming
     *
     * @param array Array to search
     * @param target Value to find
     * @param isSorted Whether the array is sorted
     * @return Index where value is found, or -1 if not found
     */
    public int smartSearch(int[] array, int target, boolean isSorted) {
        // ZU ERLEDIGEN: Implementiere conditional algorithm selection
        // HINWEIS: if (isSorted) {
        //           System.out.println("  Algorithm: BINARY SEARCH (data is sorted)");
        //           // binary search logic here
        //       } else {
        //           System.out.println("  Algorithm: LINEAR SEARCH (data is unsorted)");
        //           // linear search logic here
        //       }

        return -1;  // Placeholder
    }

    /**
     * TODO 3.4: Demonstrate why index-based returns are most flexible
     *
     * This method should demonstrate that returning an index gives you:
     * 1. The POSITION (index itself)
     * 2. The VALUE (can access array[index])
     * 3. CONTEXT (can access nearby elements)
     * 4. EXISTENCE check (index != -1)
     *
     * Compare this to:
     * - Boolean return: only tells you if it exists (true/false)
     * - Value return: gives you the value (but you already knew it!)
     *
     * IMPLEMENTATION:
     * 1. Pick a target value (e.g., 1089)
     * 2. Search for it and get the index
     * 3. If found, demonstrate what du kannst do with the index:
     *    - Drucke the position
     *    - Access the value at that position
     *    - Access previous element (if not at start)
     *    - Access next element (if not at end)
     *    - Explain why this is more flexible than boolean/value returns
     *
     * @param sortedIDs Array to search and demonstrate with
     */
    public void demonstrateIndexFlexibility(int[] sortedIDs) {
        System.out.println("================================================");

        // ZU ERLEDIGEN: Pick a target that exists in the array
        // int target = 1089;

        // ZU ERLEDIGEN: Search for it using binary search
        // int index = searchByEquipmentID(sortedIDs, target);

        // ZU ERLEDIGEN: If found (index != -1), demonstrate flexibility:
        // System.out.println("Found Equipment ID " + target + " at index " + index);
        // System.out.println("\nWhat we can do with the INDEX:");
        // System.out.println("  1. Know the POSITION: index " + index);
        // System.out.println("  2. Access the VALUE: sortedIDs[" + index + "] = " + sortedIDs[index]);
        // System.out.println("  3. Check EXISTENCE: index != -1 is wahr");

        // ZU ERLEDIGEN: If not at start, show previous element
        // if (index > 0) {
        //     System.out.println("  4. Access PREVIOUS: sortedIDs[" + (index-1) + "] = " + sortedIDs[index-1]);
        // }

        // ZU ERLEDIGEN: If not at end, show next element
        // if (index < sortedIDs.length - 1) {
        //     System.out.println("  5. Access NEXT: sortedIDs[" + (index+1) + "] = " + sortedIDs[index+1]);
        // }

        // ZU ERLEDIGEN: Compare with other return patterns
        // System.out.println("\nComparison with other return patterns:");
        // System.out.println("  - Boolean return: Would only tell us 'true' (exists)");
        // System.out.println("    → Can't access the item or know its position");
        // System.out.println("  - Value return: Would return " + target + " (the value itself)");
        // System.out.println("    → We already knew the value (we searched for it!)");
        // System.out.println("  - Index return: Gives position, access, AND context");
        // System.out.println("    → MOST FLEXIBLE AND USEFUL!");

        System.out.println("\n(Index flexibility demonstration placeholder - implement this method)");
        System.out.println("================================================");
    }

    // ======================================================================
    // UTILITY METHOD (provided)
    // ======================================================================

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
    // REFLEXIONSFRAGEN (Answer these after completing the exercise)
    // ======================================================================
    //
    // 1. When would you choose linear search over binary search?
    //    Think about: What are the requirements and trade-offs for each?
    //
    // 2. What are the "setup costs" for binary search?
    //    Think about: What must be wahr about the data first?
    //
    // 3. Why is index-based return more flexible than boolean or value?
    //    Think about: What additional information does an index provide?
    //
    // 4. How does this exercise integrate concepts from previous lessons?
    //    Think about: Lesson 1 (variables), 2 (conditionals), 3 (loops),
    //                 4 (arrays), 5 (Methoden)
    //
    // 5. If you search the same unsorted dataset 100 times, would it be
    //    worth sorting it first to use binary search?
    //    Think about: Trade-off between sort cost and search efficiency
    //
    // 6. Same database, different fields - why different algorithms?
    //    Think about: How data characteristics determine algorithm choice
    //
    // ======================================================================
}
