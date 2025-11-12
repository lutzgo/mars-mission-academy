/**
 * Exercise 4: 2D Grid Analysis (EXTENSION EXERCISE)
 *
 * PROGRESSION: This is Exercise 4 of 4 (FINAL EXERCISE). Complete after Exercise03.java.
 *
 * Mission Context: Sol 165-171 geological survey generated a terrain elevation
 * map of the mission zone. The rover scanned a 4×5 grid area, recording elevation
 * data at each coordinate. Analyze this 2D dataset to identify geological features,
 * elevation patterns, and coordinates of interest.
 *
 * Learning Focus:
 * - Introduction to 2D arrays (grid-based data)
 * - Nested loops for grid traversal (row × column)
 * - Coordinate-based data access (grid[row][col])
 * - Integration of all previous lessons
 * - Real-world grid applications
 *
 * Estimated Time: 55-70 minutes
 *
 * ===================================================================
 * NEW CONCEPT: 2D ARRAYS (GRIDS)
 * ===================================================================
 * 1D Array: Single row of data
 *   int[] row = {120, 115, 110, 105};
 *
 * 2D Array: Grid/table of data (rows and columns)
 *   int[][] grid = {
 *       {120, 115, 110, 105},  // Row 0
 *       {125, 130, 120, 115},  // Row 1
 *       {135, 140, 145, 140}   // Row 2
 *   };
 *
 * ACCESSING 2D ARRAYS:
 *   grid[row][column]
 *   grid[0][0] = 120 (top-left)
 *   grid[2][3] = 140 (bottom-right of this example)
 *
 * DIMENSIONS:
 *   Rows: grid.length (number of rows)
 *   Columns: grid[0].length or grid[row].length
 *
 * NESTED LOOP PATTERN:
 *   for (int row = 0; row < grid.length; row++) {
 *       for (int col = 0; col < grid[row].length; col++) {
 *           // Access grid[row][col]
 *       }
 *   }
 *
 * WHY NESTED LOOPS?
 *   Outer loop: Process each row
 *   Inner loop: Process each column in that row
 *   Result: Visit every cell in the grid!
 *
 * ===================================================================
 * INTEGRATION EXERCISE - ALL LESSONS COMBINED!
 * ===================================================================
 * This exercise requires:
 * - Variables (Lesson 1): Multiple accumulators, coordinates
 * - Conditionals (Lesson 2): Threshold checks, comparisons
 * - Loops (Lesson 3): Nested loops, accumulator patterns
 * - Arrays (Lesson 4): 2D arrays, grid traversal
 *
 * This demonstrates comprehensive programming skills!
 * ===================================================================
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension {

    /**
     * Main method - Analyze 2D terrain elevation grid.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION HEADER AND GRID INITIALIZATION
        // ===================================================================

        System.out.println("[SOL 165] TERRAIN GRID ANALYSIS - Geological Survey");
        System.out.println("================================================");

        // 2D Array: Terrain elevation grid (4 rows × 5 columns)
        // Each value represents elevation in meters at that coordinate
        int[][] terrainGrid = {
            {120, 115, 110, 105, 102},  // Row 0
            {125, 130, 120, 115, 110},  // Row 1
            {135, 140, 145, 140, 135},  // Row 2
            {130, 125, 120, 118, 115}   // Row 3
        };

        // Grid dimensions
        int numRows = terrainGrid.length;           // Number of rows
        int numCols = terrainGrid[0].length;        // Number of columns
        int totalCells = numRows * numCols;         // Total grid cells

        System.out.println("[SOL 165] Processing " + numRows + "×" + numCols +
                           " grid (" + totalCells + " coordinates)...");
        System.out.println();

        // ===================================================================
        // SECTION 2: DISPLAY FORMATTED GRID
        // ===================================================================
        // Your task: Display the terrain grid in a formatted table layout
        // This requires NESTED LOOPS!

        System.out.println("[SOL 165] TERRAIN ELEVATION MAP (meters):");

        // TODO: [Exercise 4.1] Display formatted grid with column headers
        //       STEP 1: Display column header row
        //         System.out.println("         Col 0  Col 1  Col 2  Col 3  Col 4");
        //
        //       STEP 2: Use nested loops to display grid
        //         OUTER LOOP: for (int row = 0; row < terrainGrid.length; row++)
        //           - Display row label: "Row X: "
        //
        //           INNER LOOP: for (int col = 0; col < terrainGrid[row].length; col++)
        //             - Display each value: terrainGrid[row][col]
        //             - Use printf for formatting: System.out.printf("%5d  ", value);
        //
        //           - After inner loop completes, println() for new line
        //
        //       WHY nested loops? Outer processes rows, inner processes columns!
        //       This visits every cell: row 0 col 0, row 0 col 1, ..., row 3 col 4
        //
        //       PATTERN:
        //         System.out.println("         Col 0  Col 1  Col 2  Col 3  Col 4");
        //         for (int row = 0; row < terrainGrid.length; row++) {
        //             System.out.print("  Row " + row + ": ");
        //             for (int col = 0; col < terrainGrid[row].length; col++) {
        //                 System.out.printf("%5d  ", terrainGrid[row][col]);
        //             }
        //             System.out.println();
        //         }
        //
        //       HINT: printf formats numbers with specific width for alignment
        //       HINT: %5d means "integer with width 5 characters"
        //
        //       Integration: NESTED LOOPS (Lesson 3) + 2D ARRAYS (Lesson 4)!





































        System.out.println();

        // ===================================================================
        // SECTION 3: FIND HIGHEST ELEVATION WITH COORDINATES
        // ===================================================================
        // Your task: Find maximum elevation and record its [row,col] coordinates

        // TODO: [Exercise 4.2] Find highest elevation point
        //       STEP 1: Initialize with first element (top-left corner)
        //         int maxElevation = terrainGrid[0][0];
        //         int maxRow = 0;
        //         int maxCol = 0;
        //
        //       STEP 2: Use nested loops to check all cells
        //         OUTER: for (int row = 0; row < terrainGrid.length; row++)
        //         INNER: for (int col = 0; col < terrainGrid[row].length; col++)
        //
        //       STEP 3: Check if current cell > maxElevation
        //         if (terrainGrid[row][col] > maxElevation) {
        //             maxElevation = terrainGrid[row][col];
        //             maxRow = row;
        //             maxCol = col;
        //         }
        //
        //       STEP 4: After loops, display results
        //         System.out.println("Highest elevation: " + maxElevation + " meters");
        //         System.out.println("  Located at: [" + maxRow + "," + maxCol + "]");
        //
        //       WHY track row and col? To report WHERE highest point is located!
        //       This is coordinate-based analysis!
        //
        //       PATTERN:
        //         int maxElevation = terrainGrid[0][0];
        //         int maxRow = 0;
        //         int maxCol = 0;
        //
        //         for (int row = 0; row < terrainGrid.length; row++) {
        //             for (int col = 0; col < terrainGrid[row].length; col++) {
        //                 if (terrainGrid[row][col] > maxElevation) {
        //                     maxElevation = terrainGrid[row][col];
        //                     maxRow = row;
        //                     maxCol = col;
        //                 }
        //             }
        //         }
        //
        //         System.out.println("Highest elevation: " + maxElevation + " meters");
        //         System.out.println("  Located at: [" + maxRow + "," + maxCol + "]");
        //
        //       Integration: CONDITIONALS (Lesson 2) + NESTED LOOPS + 2D ARRAYS!
















































        // ===================================================================
        // SECTION 4: FIND LOWEST ELEVATION WITH COORDINATES
        // ===================================================================
        // Your task: Find minimum elevation and record its coordinates

        // TODO: [Exercise 4.3] Find lowest elevation point
        //       HINT: Same pattern as maximum, but use < instead of >
        //       HINT: Initialize: int minElevation = terrainGrid[0][0];
        //       HINT: Track: int minRow = 0; int minCol = 0;
        //       HINT: Display format same as above
        //
        //       Integration: Same as 4.2, demonstrates pattern mastery!












































        // ===================================================================
        // SECTION 5: CALCULATE AVERAGE ELEVATION
        // ===================================================================
        // Your task: Calculate average elevation across entire grid

        // TODO: [Exercise 4.4] Calculate average elevation
        //       STEP 1: Declare accumulators
        //         int totalElevation = 0;
        //         int cellCount = 0;
        //
        //       STEP 2: Use nested loops to sum all elevations
        //         for (int row = 0; row < terrainGrid.length; row++)
        //           for (int col = 0; col < terrainGrid[row].length; col++)
        //             totalElevation += terrainGrid[row][col];
        //             cellCount++;
        //
        //       STEP 3: Calculate average (use double for decimal result)
        //         double averageElevation = (double) totalElevation / cellCount;
        //
        //       STEP 4: Display results
        //         System.out.println("Average elevation: " + averageElevation + " meters");
        //         System.out.println("  Total cells: " + cellCount);
        //
        //       WHY (double) cast? Convert int to double for precise division!
        //       WHY count cells? Could use numRows * numCols, but counting
        //       demonstrates accumulator pattern!
        //
        //       PATTERN:
        //         int totalElevation = 0;
        //         int cellCount = 0;
        //
        //         for (int row = 0; row < terrainGrid.length; row++) {
        //             for (int col = 0; col < terrainGrid[row].length; col++) {
        //                 totalElevation += terrainGrid[row][col];
        //                 cellCount++;
        //             }
        //         }
        //
        //         double averageElevation = (double) totalElevation / cellCount;
        //         System.out.println("Average elevation: " + averageElevation + " meters");
        //
        //       Integration: ACCUMULATOR PATTERN (Lesson 3) + 2D ARRAYS!









































        // ===================================================================
        // SECTION 6: COUNT CELLS MEETING CRITERIA
        // ===================================================================
        // Your task: Count how many grid cells have elevation > 130 meters

        // TODO: [Exercise 4.5] Count high elevation cells
        //       STEP 1: Declare counter: int highElevationCount = 0;
        //
        //       STEP 2: Use nested loops to check all cells
        //
        //       STEP 3: Check if terrainGrid[row][col] > 130
        //
        //       STEP 4: If true, increment counter
        //
        //       STEP 5: Display results with percentage
        //         percentage = (count / totalCells) * 100
        //
        //       PATTERN:
        //         int highElevationCount = 0;
        //
        //         for (int row = 0; row < terrainGrid.length; row++) {
        //             for (int col = 0; col < terrainGrid[row].length; col++) {
        //                 if (terrainGrid[row][col] > 130) {
        //                     highElevationCount++;
        //                 }
        //             }
        //         }
        //
        //         double percentage = (highElevationCount * 100.0) / totalCells;
        //         System.out.println("Cells above 130 meters: " + highElevationCount +
        //                            " (" + (int)percentage + "%)");
        //
        //       Integration: CONDITIONALS + COUNTERS + NESTED LOOPS + 2D ARRAYS!
        //       Combines Lessons 2, 3, and 4!






































        // ===================================================================
        // SECTION 7: COMPREHENSIVE TERRAIN ANALYSIS REPORT
        // ===================================================================
        // Your task: Generate final mission report with all statistics

        // TODO: [Exercise 4.6] Display comprehensive analysis report
        //       Format all calculated statistics in professional output
        //
        //       Expected format:
        //         ================================================
        //         [SOL 171] TERRAIN ANALYSIS SUMMARY:
        //         Grid dimensions: 4 rows × 5 columns (20 total points)
        //         Highest elevation: XXX meters at coordinates [X,X]
        //         Lowest elevation: XXX meters at coordinates [X,X]
        //         Average elevation: XXX.X meters
        //         Cells above 130 meters: X (XX%)
        //         Elevation range: XXX meters (max - min)
        //         ================================================
        //
        //       HINT: Use all variables you calculated in previous sections
        //       HINT: Elevation range = maxElevation - minElevation
        //       HINT: This synthesizes ALL your work into final report!
        //
        //       Integration: VARIABLES (Lesson 1) + OUTPUT FORMATTING!
        //       Demonstrates professional data presentation!
        //
        //       PATTERN:
        //         System.out.println("================================================");
        //         System.out.println("[SOL 171] TERRAIN ANALYSIS SUMMARY:");
        //         System.out.println("  Grid dimensions: " + numRows + " rows × " +
        //                            numCols + " columns (" + totalCells + " total points)");
        //         System.out.println("  Highest elevation: " + maxElevation +
        //                            " meters at coordinates [" + maxRow + "," + maxCol + "]");
        //         // ... continue with other statistics
        //         System.out.println("  Elevation range: " +
        //                            (maxElevation - minElevation) + " meters");
        //         System.out.println("================================================");


































        System.out.println("[SOL 171] MISSION STATUS: Geological survey complete");
    }
}

/*
 * EXPECTED OUTPUT (when all TODOs are completed):
 * ================================================
 * [SOL 165] TERRAIN GRID ANALYSIS - Geological Survey
 * ================================================
 * [SOL 165] Processing 4×5 grid (20 coordinates)...
 *
 * [SOL 165] TERRAIN ELEVATION MAP (meters):
 *          Col 0  Col 1  Col 2  Col 3  Col 4
 *   Row 0:   120    115    110    105    102
 *   Row 1:   125    130    120    115    110
 *   Row 2:   135    140    145    140    135
 *   Row 3:   130    125    120    118    115
 *
 * Highest elevation: 145 meters
 *   Located at: [2,2]
 * Lowest elevation: 102 meters
 *   Located at: [0,4]
 * Average elevation: 122.5 meters
 *   Total cells: 20
 * Cells above 130 meters: 7 (35%)
 * ================================================
 * [SOL 171] TERRAIN ANALYSIS SUMMARY:
 *   Grid dimensions: 4 rows × 5 columns (20 total points)
 *   Highest elevation: 145 meters at coordinates [2,2]
 *   Lowest elevation: 102 meters at coordinates [0,4]
 *   Average elevation: 122.5 meters
 *   Cells above 130 meters: 7 (35%)
 *   Elevation range: 43 meters
 * ================================================
 * [SOL 171] MISSION STATUS: Geological survey complete
 *
 *
 * REFLECTION QUESTIONS:
 * =====================
 * After completing this exercise, think about these questions:
 *
 * 1. How do nested loops relate to 2D array structure?
 *    Why does the outer loop process rows and the inner loop process columns?
 *
 * 2. Why do we need both row and column variables in 2D array traversal?
 *    What would happen if you used the same variable for both loops?
 *
 * 3. How is finding max in a 2D array different from finding max in a 1D array?
 *    What additional information do you track?
 *
 * 4. What would happen if you used terrainGrid[col][row] instead of
 *    terrainGrid[row][col]? Why is the order important?
 *
 * 5. How many times does the innermost code execute in your nested loops?
 *    Can you calculate this? (Hint: rows × columns)
 *
 * 6. Could you use for-each loops for 2D arrays? Why or why not?
 *    What would you lose by using for-each?
 *
 * 7. This exercise combined ALL four lessons. Identify specific examples where
 *    you used:
 *    - Variables (Lesson 1)
 *    - Conditionals (Lesson 2)
 *    - Loops (Lesson 3)
 *    - Arrays (Lesson 4)
 *
 * 8. How would you modify this code to work with a 10×10 grid instead?
 *    What would need to change? What would stay the same?
 *
 * 9. Real-world application: Where else might you use 2D arrays?
 *    (Think: game boards, image processing, seating charts, etc.)
 */
