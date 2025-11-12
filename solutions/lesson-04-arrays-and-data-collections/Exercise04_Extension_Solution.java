/**
 * Exercise 4: 2D Grid Analysis - SOLUTION
 *
 * This solution demonstrates 2D array operations and comprehensive integration
 * of all lessons. This is the culminating exercise of Lesson 4.
 *
 * Key Concepts Demonstrated:
 * - 2D array traversal with nested loops
 * - Coordinate-based data access [row][col]
 * - Finding min/max with coordinate tracking
 * - Grid-based calculations
 * - Complete integration of Lessons 1-4
 *
 * @author Mars Mission Programming Academy - Solution
 * @version 1.0
 */
public class Exercise04_Extension_Solution {

    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION HEADER AND GRID INITIALIZATION
        // ===================================================================

        System.out.println("[SOL 165] TERRAIN GRID ANALYSIS - Geological Survey");
        System.out.println("================================================");

        int[][] terrainGrid = {
            {120, 115, 110, 105, 102},
            {125, 130, 120, 115, 110},
            {135, 140, 145, 140, 135},
            {130, 125, 120, 118, 115}
        };

        int numRows = terrainGrid.length;
        int numCols = terrainGrid[0].length;
        int totalCells = numRows * numCols;

        System.out.println("[SOL 165] Processing " + numRows + "×" + numCols +
                           " grid (" + totalCells + " coordinates)...");
        System.out.println();

        // ===================================================================
        // SECTION 2: DISPLAY FORMATTED GRID
        // ===================================================================

        // [Exercise 4.1] Display grid with nested loops
        // WHY nested loops? Outer=rows, inner=columns visits every cell
        System.out.println("[SOL 165] TERRAIN ELEVATION MAP (meters):");
        System.out.println("         Col 0  Col 1  Col 2  Col 3  Col 4");

        for (int row = 0; row < terrainGrid.length; row++) {
            System.out.print("  Row " + row + ": ");
            for (int col = 0; col < terrainGrid[row].length; col++) {
                System.out.printf("%5d  ", terrainGrid[row][col]);
            }
            System.out.println();
        }

        System.out.println();

        // ===================================================================
        // SECTION 3: FIND HIGHEST ELEVATION WITH COORDINATES
        // ===================================================================

        // [Exercise 4.2] Find max elevation
        // WHY track row AND col? To report exact location!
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

        // ===================================================================
        // SECTION 4: FIND LOWEST ELEVATION WITH COORDINATES
        // ===================================================================

        // [Exercise 4.3] Find min elevation
        // WHY: Same pattern as max, but with < comparison
        int minElevation = terrainGrid[0][0];
        int minRow = 0;
        int minCol = 0;

        for (int row = 0; row < terrainGrid.length; row++) {
            for (int col = 0; col < terrainGrid[row].length; col++) {
                if (terrainGrid[row][col] < minElevation) {
                    minElevation = terrainGrid[row][col];
                    minRow = row;
                    minCol = col;
                }
            }
        }

        System.out.println("Lowest elevation: " + minElevation + " meters");
        System.out.println("  Located at: [" + minRow + "," + minCol + "]");

        // ===================================================================
        // SECTION 5: CALCULATE AVERAGE ELEVATION
        // ===================================================================

        // [Exercise 4.4] Calculate grid average
        // WHY count cells? Demonstrates accumulator pattern!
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

        // ===================================================================
        // SECTION 6: COUNT CELLS MEETING CRITERIA
        // ===================================================================

        // [Exercise 4.5] Count high elevation cells
        // WHY: Combines conditionals with nested loops!
        int highElevationCount = 0;

        for (int row = 0; row < terrainGrid.length; row++) {
            for (int col = 0; col < terrainGrid[row].length; col++) {
                if (terrainGrid[row][col] > 130) {
                    highElevationCount++;
                }
            }
        }

        double percentage = (highElevationCount * 100.0) / totalCells;
        System.out.println("Cells above 130 meters: " + highElevationCount +
                           " (" + (int)percentage + "%)");

        // ===================================================================
        // SECTION 7: COMPREHENSIVE TERRAIN ANALYSIS REPORT
        // ===================================================================

        // [Exercise 4.6] Final comprehensive report
        // WHY: Synthesizes all calculations into professional output
        System.out.println("================================================");
        System.out.println("[SOL 171] TERRAIN ANALYSIS SUMMARY:");
        System.out.println("  Grid dimensions: " + numRows + " rows × " + numCols +
                           " columns (" + totalCells + " total points)");
        System.out.println("  Highest elevation: " + maxElevation +
                           " meters at coordinates [" + maxRow + "," + maxCol + "]");
        System.out.println("  Lowest elevation: " + minElevation +
                           " meters at coordinates [" + minRow + "," + minCol + "]");
        System.out.println("  Average elevation: " + averageElevation + " meters");
        System.out.println("  Cells above 130 meters: " + highElevationCount +
                           " (" + (int)percentage + "%)");
        System.out.println("  Elevation range: " + (maxElevation - minElevation) + " meters");
        System.out.println("================================================");
        System.out.println("[SOL 171] MISSION STATUS: Geological survey complete");
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 *
 * Nested Loop Execution Pattern:
 * -------------------------------
 * for (row = 0; row < 4; row++)           ← OUTER: Processes each row
 *   for (col = 0; col < 5; col++)         ← INNER: Processes each column in that row
 *     Access: terrainGrid[row][col]
 *
 * Execution order:
 * [0,0] [0,1] [0,2] [0,3] [0,4]  ← Row 0 complete
 * [1,0] [1,1] [1,2] [1,3] [1,4]  ← Row 1 complete
 * [2,0] [2,1] [2,2] [2,3] [2,4]  ← Row 2 complete
 * [3,0] [3,1] [3,2] [3,3] [3,4]  ← Row 3 complete
 *
 * Total iterations: 4 rows × 5 columns = 20 cells
 *
 * Finding Maximum with Coordinates Trace:
 * ----------------------------------------
 * Start: maxElevation = 120, maxRow = 0, maxCol = 0
 * [0,0]: 120 > 120? NO
 * [0,1]: 115 > 120? NO
 * ... (skip non-maximums)
 * [1,1]: 130 > 120? YES → max=130, row=1, col=1
 * [2,0]: 135 > 130? YES → max=135, row=2, col=0
 * [2,1]: 140 > 135? YES → max=140, row=2, col=1
 * [2,2]: 145 > 140? YES → max=145, row=2, col=2 ← FINAL
 * Result: 145 meters at [2,2]
 *
 * 2D Array Dimensions Explained:
 * -------------------------------
 * terrainGrid.length = 4 (number of rows)
 * terrainGrid[0].length = 5 (number of columns in row 0)
 * terrainGrid[row].length = 5 (number of columns in any row)
 *
 * WHY terrainGrid[row].length instead of terrainGrid[0].length?
 * - More flexible for jagged arrays (different row lengths)
 * - Current grid is rectangular, so all rows have length 5
 *
 * Integration with Previous Lessons:
 * ----------------------------------
 * LESSON 1 (Variables):
 * - Coordinate tracking: maxRow, maxCol, minRow, minCol
 * - Multiple accumulators: totalElevation, cellCount
 * - Grid dimensions: numRows, numCols, totalCells
 *
 * LESSON 2 (Conditionals):
 * - Comparison for min/max: > and <
 * - Threshold checking: > 130
 * - Percentage calculations with conditions
 *
 * LESSON 3 (Loops):
 * - Nested loops: outer for rows, inner for columns
 * - Accumulator pattern: sum and count
 * - Loop control with proper bounds
 *
 * LESSON 4 (Arrays):
 * - 2D array declaration and access
 * - Grid traversal patterns
 * - Coordinate-based operations
 * - array.length for dimensions
 *
 * Common Mistakes Avoided:
 * ------------------------
 * ✅ Used terrainGrid[row][col] (NOT [col][row])
 * ✅ Used different variable names for nested loops (row/col, NOT i/i)
 * ✅ Initialized min/max to [0][0] (NOT to 0)
 * ✅ Cast to double for precise average: (double) total / count
 * ✅ Tracked coordinates separately (maxRow, maxCol)
 * ✅ Used proper dimensions (grid.length for rows, grid[0].length for cols)
 *
 * Alternative Approaches:
 * -----------------------
 * Could use enhanced for-each for some operations:
 *   for (int[] row : terrainGrid) {
 *       for (int elevation : row) {
 *           // Process elevation
 *       }
 *   }
 * But LOSES coordinate information! Standard for better for grids.
 *
 * Could combine multiple operations in single nested loop:
 * - Find min, max, sum, count all in one pass
 * - More efficient but less readable
 * - Current approach prioritizes learning clarity
 *
 * Real-World Applications:
 * ------------------------
 * 2D arrays used for:
 * - Game boards (chess, tic-tac-toe)
 * - Image processing (pixels in grid)
 * - Spreadsheets (rows and columns)
 * - Seating charts
 * - Geographic data (elevation maps, heat maps)
 * - Matrices in mathematics
 *
 * Connection to Learning Objectives:
 * ----------------------------------
 * ✓ Objective 12: 2D arrays for grid-based data
 * ✓ Objective 3: Nested loops for 2D traversal
 * ✓ Objective 2: Coordinate-based access
 * ✓ Objective 5: Min/max operations extended to 2D
 * ✓ All objectives combined in comprehensive final exercise
 *
 * Performance Note:
 * -----------------
 * Time complexity: O(rows × columns)
 * For 4×5 grid: 20 operations
 * Scales linearly with grid size
 * Each operation visits every cell exactly once
 */
