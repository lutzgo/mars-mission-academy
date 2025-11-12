/**
 * Mars Rover Arrays - REFERENCE IMPLEMENTATION ONLY
 *
 * DO NOT MODIFY THIS FILE - FOR TEACHING REFERENCE ONLY
 *
 * This file demonstrates all array concepts covered in Lesson 4 with complete,
 * working examples. Use this as a reference while completing the exercises.
 *
 * Mission Context: Complete array operations reference for Mars rover data analysis.
 * You can invoke each section method individually in BlueJ to see working examples.
 *
 * Learning Focus:
 * - All three array initialization patterns
 * - Array access and traversal methods
 * - Common array operations (min, max, average, search, count)
 * - Parallel arrays
 * - Integration with conditionals
 * - 2D arrays introduction
 * - Complete mission scenarios
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverArrays_REFERENCE_ONLY {

    // ===================================================================
    // SECTION 1: ARRAY DECLARATION AND INITIALIZATION
    // ===================================================================

    /**
     * Demonstrates all three array initialization patterns.
     * This method shows when to use each initialization form.
     */
    public void demonstrateArrayInitialization() {
        System.out.println("[REFERENCE] ARRAY INITIALIZATION PATTERNS");
        System.out.println("================================================");

        // PATTERN 1: Literal Initializer (Convenience Form)
        // WHY: Use when you know all values upfront
        // BEST FOR: Small datasets with predetermined values
        double[] temperaturesLiteral = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};
        System.out.println("Pattern 1 - Literal Initializer:");
        System.out.println("  double[] temps = {-42.5, -38.7, -45.2, ...};");
        System.out.println("  Array length: " + temperaturesLiteral.length);
        System.out.println("  First element: " + temperaturesLiteral[0]);
        System.out.println();

        // PATTERN 2: Declare with Size, Populate in Loop (PRIMARY PATTERN)
        // WHY: Most flexible, reinforces loop skills
        // BEST FOR: Dynamic data, calculations, user input patterns
        System.out.println("Pattern 2 - Declare then Populate in Loop (PRIMARY):");
        double[] temperaturesLoop = new double[7];
        for (int i = 0; i < temperaturesLoop.length; i++) {
            // Simulating sensor readings with calculated values
            temperaturesLoop[i] = -45.0 + (i * 1.5);
            System.out.println("  temperaturesLoop[" + i + "] = " + temperaturesLoop[i]);
        }
        System.out.println();

        // PATTERN 3: Declare with Size, Populate by Index (Explicit Form)
        // WHY: Shows explicit indexing for conceptual clarity
        // BEST FOR: Sparse data, specific indices, teaching zero-based indexing
        System.out.println("Pattern 3 - Explicit Index Assignment:");
        double[] temperaturesExplicit = new double[5];
        temperaturesExplicit[0] = -42.5;
        temperaturesExplicit[1] = -38.7;
        temperaturesExplicit[2] = -45.2;
        temperaturesExplicit[3] = -40.1;
        temperaturesExplicit[4] = -43.8;
        System.out.println("  temperaturesExplicit[0] = " + temperaturesExplicit[0]);
        System.out.println("  temperaturesExplicit[1] = " + temperaturesExplicit[1]);
        System.out.println("  ... (5 elements total)");
        System.out.println();

        System.out.println("================================================");
        System.out.println("[REFERENCE] Key Takeaway: Use Pattern 2 (loop) as your");
        System.out.println("            primary approach. It's most flexible!");
        System.out.println();
    }

    // ===================================================================
    // SECTION 2: BASIC ARRAY OPERATIONS
    // ===================================================================

    /**
     * Demonstrates basic array access and the array.length property.
     * Shows zero-based indexing and valid index ranges.
     */
    public void demonstrateBasicOperations() {
        System.out.println("[REFERENCE] BASIC ARRAY OPERATIONS");
        System.out.println("================================================");

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        // Array Length Property
        // IMPORTANT: Use .length (NO parentheses) for arrays
        // This is DIFFERENT from String.length() which has parentheses
        System.out.println("Array length: " + temperatures.length);
        System.out.println("  Remember: array.length (no parentheses)");
        System.out.println("           String.length() (with parentheses)");
        System.out.println();

        // Zero-Based Indexing
        System.out.println("Zero-based indexing demonstration:");
        System.out.println("  First element (index 0): " + temperatures[0]);
        System.out.println("  Second element (index 1): " + temperatures[1]);
        System.out.println("  Last element (index " + (temperatures.length - 1) + "): " +
                           temperatures[temperatures.length - 1]);
        System.out.println();

        // Valid Index Range
        System.out.println("Valid index range for " + temperatures.length + " elements:");
        System.out.println("  Minimum index: 0");
        System.out.println("  Maximum index: " + (temperatures.length - 1));
        System.out.println("  WARNING: Accessing index " + temperatures.length +
                           " would cause ArrayIndexOutOfBoundsException!");
        System.out.println();

        System.out.println("================================================");
        System.out.println();
    }

    // ===================================================================
    // SECTION 3: ARRAY TRAVERSAL METHODS
    // ===================================================================

    /**
     * Demonstrates both standard for loop and enhanced for-each loop.
     * Shows when to use each traversal method.
     */
    public void demonstrateTraversalMethods() {
        System.out.println("[REFERENCE] ARRAY TRAVERSAL METHODS");
        System.out.println("================================================");

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        // STANDARD FOR LOOP (when you need the index)
        System.out.println("Method 1: Standard For Loop (use when INDEX needed)");
        for (int i = 0; i < temperatures.length; i++) {
            // WHY use standard for: We need 'i' to calculate Sol number
            System.out.println("  [SOL " + (131 + i) + "] Temperature: " + temperatures[i] + " °C");
        }
        System.out.println();

        // ENHANCED FOR-EACH LOOP (when you only need values)
        System.out.println("Method 2: Enhanced For-Each Loop (use when NO INDEX needed)");
        System.out.println("  Syntax: for (dataType element : arrayName)");
        System.out.println();
        System.out.println("  All temperatures:");
        for (double temp : temperatures) {
            // WHY use for-each: We only care about temperature values
            // Don't need position/index, just want to check each value
            System.out.println("    Temperature: " + temp + " °C");
        }
        System.out.println();

        // DECISION TABLE
        System.out.println("WHEN TO USE EACH LOOP TYPE:");
        System.out.println("================================================");
        System.out.println("Use STANDARD FOR when:");
        System.out.println("  ✓ You need the index/position");
        System.out.println("  ✓ You need to modify array elements");
        System.out.println("  ✓ You need to skip elements");
        System.out.println("  ✓ You need reverse traversal");
        System.out.println();
        System.out.println("Use FOR-EACH when:");
        System.out.println("  ✓ You only need element values");
        System.out.println("  ✓ Read-only traversal");
        System.out.println("  ✓ Process every element");
        System.out.println("  ✓ Forward traversal only");
        System.out.println("================================================");
        System.out.println();
    }

    // ===================================================================
    // SECTION 4: COMMON ARRAY OPERATIONS
    // ===================================================================

    /**
     * Demonstrates essential array operations: min, max, average, search, count.
     * These patterns are fundamental to array data analysis.
     */
    public void demonstrateCommonOperations() {
        System.out.println("[REFERENCE] COMMON ARRAY OPERATIONS");
        System.out.println("================================================");

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        // OPERATION 1: Finding Minimum Value
        // WHY initialize with first element: Ensures min is actually in array
        // COMMON MISTAKE: Initializing to 0 might not work if all values are negative
        double minTemp = temperatures[0];  // Start with first element
        int minIndex = 0;

        for (int i = 1; i < temperatures.length; i++) {  // Start at 1, already checked 0
            if (temperatures[i] < minTemp) {
                minTemp = temperatures[i];
                minIndex = i;
            }
        }
        System.out.println("Minimum temperature: " + minTemp + " °C at index " + minIndex);
        System.out.println("  WHY initialize to temperatures[0]?");
        System.out.println("  Ensures min is an actual array value, not arbitrary!");
        System.out.println();

        // OPERATION 2: Finding Maximum Value
        // Same pattern as minimum, but use > instead of <
        double maxTemp = temperatures[0];
        int maxIndex = 0;

        for (int i = 1; i < temperatures.length; i++) {
            if (temperatures[i] > maxTemp) {
                maxTemp = temperatures[i];
                maxIndex = i;
            }
        }
        System.out.println("Maximum temperature: " + maxTemp + " °C at index " + maxIndex);
        System.out.println();

        // OPERATION 3: Calculating Average
        // WHY accumulator pattern: Reuse from Lesson 3!
        // Initialize before loop, update inside loop, use after loop
        double totalTemp = 0.0;

        for (int i = 0; i < temperatures.length; i++) {
            totalTemp += temperatures[i];  // Accumulate sum
        }

        double averageTemp = totalTemp / temperatures.length;
        System.out.println("Average temperature: " + averageTemp + " °C");
        System.out.println("  Total sum: " + totalTemp);
        System.out.println("  Count: " + temperatures.length);
        System.out.println("  Average: " + totalTemp + " / " + temperatures.length + " = " + averageTemp);
        System.out.println();

        // OPERATION 4: Linear Search
        // WHY boolean flag: Track whether we found the value
        // Pattern: Initialize to false, set to true when found
        double searchValue = -40.1;
        boolean found = false;
        int foundIndex = -1;  // -1 indicates "not found"

        for (int i = 0; i < temperatures.length; i++) {
            if (temperatures[i] == searchValue) {
                found = true;
                foundIndex = i;
                break;  // Stop searching after first occurrence
            }
        }

        System.out.println("Searching for temperature: " + searchValue + " °C");
        if (found) {
            System.out.println("  FOUND at index " + foundIndex);
        } else {
            System.out.println("  NOT FOUND in array");
        }
        System.out.println("  WHY use break? No need to keep searching after found!");
        System.out.println();

        // OPERATION 5: Counting Elements Meeting Criteria
        // Pattern: Counter accumulator + conditional check
        double threshold = -42.0;
        int count = 0;

        for (int i = 0; i < temperatures.length; i++) {
            if (temperatures[i] < threshold) {
                count++;
            }
        }

        System.out.println("Count of temperatures below " + threshold + " °C: " + count);
        System.out.println("  This combines conditionals (Lesson 2) with arrays (Lesson 4)!");
        System.out.println();

        System.out.println("================================================");
        System.out.println();
    }

    // ===================================================================
    // SECTION 5: PARALLEL ARRAYS
    // ===================================================================

    /**
     * Demonstrates working with multiple related arrays simultaneously.
     * Shows synchronized traversal patterns for parallel data.
     */
    public void demonstrateParallelArrays() {
        System.out.println("[REFERENCE] PARALLEL ARRAYS");
        System.out.println("================================================");

        // Two related arrays - same index refers to same Sol
        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8};
        double[] radiationLevels = {0.25, 0.30, 0.28, 0.35, 0.27};

        System.out.println("Parallel Array Concept:");
        System.out.println("  temperatures[0] and radiationLevels[0] both refer to same Sol");
        System.out.println("  Same index = same time point = synchronized data");
        System.out.println();

        // Display synchronized data
        System.out.println("Sol Data (Temperature and Radiation):");
        for (int i = 0; i < temperatures.length; i++) {
            System.out.println("  [SOL " + (131 + i) + "] Temp: " + temperatures[i] +
                               " °C, Radiation: " + radiationLevels[i]);
        }
        System.out.println();

        // Combined analysis - find Sol with highest combined value
        double maxCombined = temperatures[0] + radiationLevels[0];
        int maxCombinedIndex = 0;

        for (int i = 1; i < temperatures.length; i++) {
            double combined = temperatures[i] + radiationLevels[i];
            if (combined > maxCombined) {
                maxCombined = combined;
                maxCombinedIndex = i;
            }
        }

        System.out.println("Sol with highest combined reading:");
        System.out.println("  Sol " + (131 + maxCombinedIndex));
        System.out.println("  Temperature: " + temperatures[maxCombinedIndex] + " °C");
        System.out.println("  Radiation: " + radiationLevels[maxCombinedIndex]);
        System.out.println("  Combined: " + maxCombined);
        System.out.println();

        System.out.println("================================================");
        System.out.println();
    }

    // ===================================================================
    // SECTION 6: INTEGRATION WITH CONDITIONALS
    // ===================================================================

    /**
     * Demonstrates arrays + conditionals integration.
     * Shows filtering, categorization, and threshold analysis.
     */
    public void demonstrateConditionalIntegration() {
        System.out.println("[REFERENCE] ARRAYS + CONDITIONALS INTEGRATION");
        System.out.println("================================================");

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        // EXAMPLE 1: Threshold Filtering
        System.out.println("Example 1: Count readings by temperature range");
        int extremelyCold = 0;  // Below -44°C
        int cold = 0;           // -44°C to -40°C
        int moderate = 0;       // Above -40°C

        for (int i = 0; i < temperatures.length; i++) {
            if (temperatures[i] < -44.0) {
                extremelyCold++;
            } else if (temperatures[i] < -40.0) {
                cold++;
            } else {
                moderate++;
            }
        }

        System.out.println("  Extremely Cold (< -44°C): " + extremelyCold);
        System.out.println("  Cold (-44°C to -40°C): " + cold);
        System.out.println("  Moderate (> -40°C): " + moderate);
        System.out.println();

        // EXAMPLE 2: Multi-Criteria Filtering
        System.out.println("Example 2: Multi-criteria filtering (Lesson 2 + Lesson 4)");
        System.out.println("  Find readings that are BOTH:");
        System.out.println("    - Below -41°C (very cold)");
        System.out.println("    - In the second half of dataset (i >= length/2)");

        int matchCount = 0;
        for (int i = 0; i < temperatures.length; i++) {
            if (temperatures[i] < -41.0 && i >= temperatures.length / 2) {
                System.out.println("    [SOL " + (131 + i) + "] Match: " + temperatures[i] + " °C");
                matchCount++;
            }
        }
        System.out.println("  Total matches: " + matchCount);
        System.out.println();

        System.out.println("================================================");
        System.out.println();
    }

    // ===================================================================
    // SECTION 7: 2D ARRAYS INTRODUCTION
    // ===================================================================

    /**
     * Demonstrates 2D arrays for grid-based data.
     * Shows declaration, nested loops, and coordinate-based access.
     */
    public void demonstrate2DArrays() {
        System.out.println("[REFERENCE] 2D ARRAYS - GRID DATA");
        System.out.println("================================================");

        // 2D array: Terrain elevation grid (4 rows × 5 columns)
        int[][] terrainGrid = {
            {120, 115, 110, 105, 102},
            {125, 130, 120, 115, 110},
            {135, 140, 145, 140, 135},
            {130, 125, 120, 118, 115}
        };

        System.out.println("2D Array Concept:");
        System.out.println("  Think of it as a table or grid");
        System.out.println("  Access: terrainGrid[row][column]");
        System.out.println("  Rows: terrainGrid.length = " + terrainGrid.length);
        System.out.println("  Columns: terrainGrid[0].length = " + terrainGrid[0].length);
        System.out.println();

        // Display formatted grid
        System.out.println("Terrain Elevation Grid (meters):");
        System.out.println("         Col 0  Col 1  Col 2  Col 3  Col 4");
        for (int row = 0; row < terrainGrid.length; row++) {
            System.out.print("  Row " + row + ": ");
            for (int col = 0; col < terrainGrid[row].length; col++) {
                System.out.printf("%5d  ", terrainGrid[row][col]);
            }
            System.out.println();
        }
        System.out.println();

        // Find maximum elevation with coordinates
        // WHY nested loops: Outer loop = rows, inner loop = columns
        int maxElevation = terrainGrid[0][0];
        int maxRow = 0;
        int maxCol = 0;

        for (int row = 0; row < terrainGrid.length; row++) {
            for (int col = 0; col < terrainGrid[row].length; col++) {
                if (terrainGrid[row][col] > maxElevation) {
                    maxElevation = terrainGrid[row][col];
                    maxRow = row;
                    maxCol = col;
                }
            }
        }

        System.out.println("Highest elevation: " + maxElevation + " meters");
        System.out.println("  Located at: [" + maxRow + "," + maxCol + "]");
        System.out.println("  (Row " + maxRow + ", Column " + maxCol + ")");
        System.out.println();

        // Calculate average elevation
        int totalElevation = 0;
        int cellCount = 0;

        for (int row = 0; row < terrainGrid.length; row++) {
            for (int col = 0; col < terrainGrid[row].length; col++) {
                totalElevation += terrainGrid[row][col];
                cellCount++;
            }
        }

        double averageElevation = (double) totalElevation / cellCount;
        System.out.println("Average elevation: " + averageElevation + " meters");
        System.out.println("  Total cells: " + cellCount);
        System.out.println("  (4 rows × 5 columns = 20 cells)");
        System.out.println();

        System.out.println("KEY PATTERN: Nested loops for 2D arrays");
        System.out.println("  Outer loop: for (int row = 0; row < grid.length; row++)");
        System.out.println("  Inner loop: for (int col = 0; col < grid[row].length; col++)");
        System.out.println("================================================");
        System.out.println();
    }

    // ===================================================================
    // SECTION 8: COMPLETE MISSION SCENARIO
    // ===================================================================

    /**
     * Complete mission scenario integrating all array concepts.
     * Demonstrates real-world application of array operations.
     */
    public void completeMissionScenario() {
        System.out.println("[SOL 131] COMPLETE MISSION DATA ANALYSIS");
        System.out.println("================================================");

        // Mission data: Week of temperature readings
        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        System.out.println("[SOL 131] Mission Phase: Week-long temperature analysis");
        System.out.println("[SOL 131] Data points collected: " + temperatures.length);
        System.out.println();

        // Display all readings
        System.out.println("[SOL 131] Daily Temperature Readings:");
        for (int i = 0; i < temperatures.length; i++) {
            System.out.println("  [SOL " + (131 + i) + "] " + temperatures[i] + " °C");
        }
        System.out.println();

        // Find extremes
        double minTemp = temperatures[0];
        double maxTemp = temperatures[0];
        int minDay = 0;
        int maxDay = 0;

        for (int i = 1; i < temperatures.length; i++) {
            if (temperatures[i] < minTemp) {
                minTemp = temperatures[i];
                minDay = i;
            }
            if (temperatures[i] > maxTemp) {
                maxTemp = temperatures[i];
                maxDay = i;
            }
        }

        // Calculate average
        double total = 0.0;
        for (double temp : temperatures) {
            total += temp;
        }
        double average = total / temperatures.length;

        // Count critical days
        int criticalDays = 0;
        for (double temp : temperatures) {
            if (temp < -43.0) {
                criticalDays++;
            }
        }

        // Display mission summary
        System.out.println("================================================");
        System.out.println("[SOL 137] MISSION ANALYSIS SUMMARY:");
        System.out.println("  Coldest: " + minTemp + " °C on Sol " + (131 + minDay));
        System.out.println("  Warmest: " + maxTemp + " °C on Sol " + (131 + maxDay));
        System.out.println("  Average: " + String.format("%.2f", average) + " °C");
        System.out.println("  Temperature range: " + String.format("%.2f", maxTemp - minTemp) + " °C");
        System.out.println("  Critical days (< -43°C): " + criticalDays);
        System.out.println("================================================");
        System.out.println("[SOL 137] MISSION STATUS: Analysis Complete");
        System.out.println();
    }
}

/*
 * ===================================================================
 * KEY CONCEPTS SUMMARY
 * ===================================================================
 *
 * 1. ARRAY INITIALIZATION:
 *    - Literal: {value1, value2, ...}
 *    - Loop-based: new type[size] + for loop
 *    - Explicit: new type[size] + individual assignment
 *
 * 2. ARRAY ACCESS:
 *    - Zero-based indexing (first = 0)
 *    - Valid range: 0 to length-1
 *    - array.length (NO parentheses)
 *
 * 3. TRAVERSAL:
 *    - Standard for: When index needed
 *    - For-each: When only values needed
 *
 * 4. COMMON OPERATIONS:
 *    - Min/Max: Initialize to first element
 *    - Average: Sum accumulator / count
 *    - Search: Boolean flag + break
 *    - Count: Counter + conditional
 *
 * 5. PARALLEL ARRAYS:
 *    - Same index = same data point
 *    - Synchronized traversal
 *
 * 6. 2D ARRAYS:
 *    - Grid structure: [row][column]
 *    - Nested loops: outer=rows, inner=columns
 *    - Rows: grid.length
 *    - Columns: grid[0].length
 *
 * 7. INTEGRATION:
 *    - Arrays + Conditionals = Filtering
 *    - Arrays + Loops = Traversal
 *    - Arrays + Accumulators = Statistics
 *
 * ===================================================================
 * COMMON MISTAKES TO AVOID:
 * ===================================================================
 *
 * ❌ Using array.length() with parentheses (it's a property!)
 * ❌ Accessing index equal to length (causes OutOfBoundsException)
 * ❌ Using i <= array.length (should be i < array.length)
 * ❌ Forgetting zero-based indexing (first = 0, not 1)
 * ❌ Initializing min/max to 0 instead of first element
 * ❌ Using for-each when you need the index
 * ❌ Trying to change array size after creation
 *
 * ===================================================================
 */
