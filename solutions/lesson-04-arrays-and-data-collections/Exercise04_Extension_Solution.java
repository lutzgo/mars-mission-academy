/**
 * Übung 4: 2D Raster Analysis - LÖSUNG
 *
 * Diese Lösung demonstriert 2D Array-Operationen and comprehensive integration
 * of all lessons. This is the culminating exercise of Lesson 4.
 *
 * Schlüsselkonzepte Demonstrated:
 * - 2D Array-Durchlauf with nested loops
 * - Coordinate-based data access [Zeile][col]
 * - Finding min/max with coordinate tracking
 * - Raster-based calculations
 * - Complete integration of Lessons 1-4
 *
 * @author Mars Mission Programming Academy - Lösung
 * @version 1.0
 */
public class Exercise04_Extension_Lösung {

    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSIONS-HEADER AND GRID INITIALIZATION
        // ===================================================================

        System.out.println("[SOL 165] TERRAIN GRID ANALYSIS - Geological Survey");
        System.out.println("================================================");

        int[][] terrainRaster = {
            {120, 115, 110, 105, 102},
            {125, 130, 120, 115, 110},
            {135, 140, 145, 140, 135},
            {130, 125, 120, 118, 115}
        };

        int numZeiles = terrainRaster.length;
        int numCols = terrainRaster[0].length;
        int totalZelles = numZeiles * numCols;

        System.out.println("[SOL 165] Verarbeite " + numZeiles + "×" + numCols +
                           " Raster (" + totalZelles + " coordinates)...");
        System.out.println();

        // ===================================================================
        // ABSCHNITT 2: DISPLAY FORMATTED GRID
        // ===================================================================

        // [Übung 4.1] Zeige an Raster with nested loops
        // WHY nested loops? Outer=Zeiles, inner=Spaltes visits every Zelle
        System.out.println("[SOL 165] TERRAIN ELEVATION MAP (meters):");
        System.out.println("         Col 0  Col 1  Col 2  Col 3  Col 4");

        for (int Zeile = 0; Zeile < terrainRaster.length; Zeile++) {
            System.out.print("  Zeile " + Zeile + ": ");
            for (int col = 0; col < terrainRaster[Zeile].length; col++) {
                System.out.printf("%5d  ", terrainRaster[Zeile][col]);
            }
            System.out.println();
        }

        System.out.println();

        // ===================================================================
        // ABSCHNITT 3: FIND HIGHEST ELEVATION WITH COORDINATES
        // ===================================================================

        // [Übung 4.2] Finde max elevation
        // WHY track Zeile AND col? To report exact location!
        int maxElevation = terrainRaster[0][0];
        int maxZeile = 0;
        int maxCol = 0;

        for (int Zeile = 0; Zeile < terrainRaster.length; Zeile++) {
            for (int col = 0; col < terrainRaster[Zeile].length; col++) {
                if (terrainRaster[Zeile][col] > maxElevation) {
                    maxElevation = terrainRaster[Zeile][col];
                    maxZeile = Zeile;
                    maxCol = col;
                }
            }
        }

        System.out.println("Highest elevation: " + maxElevation + " Meter");
        System.out.println("  Located at: [" + maxZeile + "," + maxCol + "]");

        // ===================================================================
        // ABSCHNITT 4: FIND LOWEST ELEVATION WITH COORDINATES
        // ===================================================================

        // [Übung 4.3] Finde min elevation
        // WARUM: Same pattern as max, but with < comparison
        int minElevation = terrainRaster[0][0];
        int minZeile = 0;
        int minCol = 0;

        for (int Zeile = 0; Zeile < terrainRaster.length; Zeile++) {
            for (int col = 0; col < terrainRaster[Zeile].length; col++) {
                if (terrainRaster[Zeile][col] < minElevation) {
                    minElevation = terrainRaster[Zeile][col];
                    minZeile = Zeile;
                    minCol = col;
                }
            }
        }

        System.out.println("Lowest elevation: " + minElevation + " Meter");
        System.out.println("  Located at: [" + minZeile + "," + minCol + "]");

        // ===================================================================
        // ABSCHNITT 5: CALCULATE AVERAGE ELEVATION
        // ===================================================================

        // [Übung 4.4] Berechne Raster average
        // WHY count Zelles? Demonstriert accumulator pattern!
        int totalElevation = 0;
        int ZelleZähle = 0;

        for (int Zeile = 0; Zeile < terrainRaster.length; Zeile++) {
            for (int col = 0; col < terrainRaster[Zeile].length; col++) {
                totalElevation += terrainRaster[Zeile][col];
                ZelleCount++;
            }
        }

        double averageElevation = (double) totalElevation / ZelleCount;
        System.out.println("Average elevation: " + averageElevation + " Meter");
        System.out.println("  Total Zelles: " + ZelleCount);

        // ===================================================================
        // ABSCHNITT 6: COUNT CELLS MEETING CRITERIA
        // ===================================================================

        // [Übung 4.5] Zähle high elevation Zelles
        // WARUM: Combines conditionals with nested loops!
        int highElevationZähle = 0;

        for (int Zeile = 0; Zeile < terrainRaster.length; Zeile++) {
            for (int col = 0; col < terrainRaster[Zeile].length; col++) {
                if (terrainRaster[Zeile][col] > 130) {
                    highElevationCount++;
                }
            }
        }

        double percentage = (highElevationZähle * 100.0) / totalZelles;
        System.out.println("Zelles above 130 Meter: " + highElevationZähle +
                           " (" + (int)percentage + "%)");

        // ===================================================================
        // ABSCHNITT 7: COMPREHENSIVE TERRAIN ANALYSIS REPORT
        // ===================================================================

        // [Übung 4.6] Final comprehensive report
        // WARUM: Synthesizes all calculations into professional output
        System.out.println("================================================");
        System.out.println("[SOL 171] TERRAIN ANALYSIS SUMMARY:");
        System.out.println("  Raster dimensions: " + numZeiles + " Zeiles × " + numCols +
                           " Spaltes (" + totalZelles + " total points)");
        System.out.println("  Highest elevation: " + maxElevation +
                           " Meter at coordinates [" + maxZeile + "," + maxCol + "]");
        System.out.println("  Lowest elevation: " + minElevation +
                           " Meter at coordinates [" + minZeile + "," + minCol + "]");
        System.out.println("  Average elevation: " + averageElevation + " Meter");
        System.out.println("  Zelles above 130 Meter: " + highElevationZähle +
                           " (" + (int)percentage + "%)");
        System.out.println("  Elevation range: " + (maxElevation - minElevation) + " Meter");
        System.out.println("================================================");
        System.out.println("[SOL 171] MISSIONSSTATUS: Geological survey vollständig");
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 *
 * Nested Loop Execution Pattern:
 * -------------------------------
 * for (Zeile = 0; Zeile < 4; Zeile++)           ← OUTER: Processes each Zeile
 *   for (col = 0; col < 5; col++)         ← INNER: Processes each Spalte in that Zeile
 *     Access: terrainRaster[Zeile][col]
 *
 * Execution order:
 * [0,0] [0,1] [0,2] [0,3] [0,4]  ← Zeile 0 vollständig
 * [1,0] [1,1] [1,2] [1,3] [1,4]  ← Zeile 1 vollständig
 * [2,0] [2,1] [2,2] [2,3] [2,4]  ← Zeile 2 vollständig
 * [3,0] [3,1] [3,2] [3,3] [3,4]  ← Zeile 3 vollständig
 *
 * Total iterations: 4 Zeiles × 5 Spaltes = 20 Zelles
 *
 * Finding Maximum with Coordinates Trace:
 * ----------------------------------------
 * Start: maxElevation = 120, maxZeile = 0, maxCol = 0
 * [0,0]: 120 > 120? NO
 * [0,1]: 115 > 120? NO
 * ... (skip non-maximums)
 * [1,1]: 130 > 120? YES → max=130, Zeile=1, col=1
 * [2,0]: 135 > 130? YES → max=135, Zeile=2, col=0
 * [2,1]: 140 > 135? YES → max=140, Zeile=2, col=1
 * [2,2]: 145 > 140? YES → max=145, Zeile=2, col=2 ← FINAL
 * Ergebnis: 145 Meter at [2,2]
 *
 * 2D Array Dimensions Explained:
 * -------------------------------
 * terrainRaster.length = 4 (number of Zeiles)
 * terrainRaster[0].length = 5 (number of Spaltes in Zeile 0)
 * terrainRaster[Zeile].length = 5 (number of Spaltes in any Zeile)
 *
 * WHY terrainRaster[Zeile].length instead of terrainRaster[0].length?
 * - More flexible for jagged arrays (different Zeile lengths)
 * - Current Raster is rectangular, so all Zeiles have length 5
 *
 * Integration with Previous Lessons:
 * ----------------------------------
 * LESSON 1 (Variables):
 * - Coordinate tracking: maxZeile, maxCol, minZeile, minCol
 * - Multiple accumulators: totalElevation, ZelleCount
 * - Raster dimensions: numZeiles, numCols, totalZelles
 *
 * LESSON 2 (Conditionals):
 * - Comparison for min/max: > and <
 * - Threshold checking: > 130
 * - Percentage calculations with conditions
 *
 * LESSON 3 (Loops):
 * - Nested loops: outer for Zeiles, inner for Spaltes
 * - Accumulator pattern: sum and count
 * - Schleifenkontrolle with proper bounds
 *
 * LESSON 4 (Arrays):
 * - 2D array declaration and access
 * - Raster traversal patterns
 * - Coordinate-based operations
 * - array.length for dimensions
 *
 * Häufige Fehler Avoided:
 * ------------------------
 * ✅ Used terrainRaster[Zeile][col] (NOT [col][Zeile])
 * ✅ Used different variable names for nested loops (Zeile/col, NOT i/i)
 * ✅ Initialisiered min/max to [0][0] (NOT to 0)
 * ✅ Cast to double for precise average: (double) total / count
 * ✅ Tracked coordinates separately (maxZeile, maxCol)
 * ✅ Used proper dimensions (Raster.length for Zeiles, Raster[0].length for cols)
 *
 * Alternative Approaches:
 * -----------------------
 * Could use enhanced for-each for some operations:
 *   for (int[] Zeile : terrainRaster) {
 *       for (int elevation : Zeile) {
 *           // Process elevation
 *       }
 *   }
 * But LOSES coordinate information! Standard for better for Rasters.
 *
 * Could combine multiple operations in single nested loop:
 * - Finde min, max, sum, count all in one pass
 * - More efficient but less readable
 * - Current approach prioritizes learning clarity
 *
 * Real-World Applications:
 * ------------------------
 * 2D arrays used for:
 * - Game boards (chess, tic-tac-toe)
 * - Image verarbeite (pixels in Raster)
 * - Spreadsheets (Zeiles and Spaltes)
 * - Seating charts
 * - Geographic data (elevation maps, heat maps)
 * - Matrices in mathematics
 *
 * Connection to Learning Objectives:
 * ----------------------------------
 * ✓ Objective 12: 2D arrays for Raster-based data
 * ✓ Objective 3: Nested loops for 2D traversal
 * ✓ Objective 2: Coordinate-based access
 * ✓ Objective 5: Min/max operations extended to 2D
 * ✓ All objectives combined in comprehensive final exercise
 *
 * Performance Note:
 * -----------------
 * Time complexity: O(Zeiles × Spaltes)
 * For 4×5 Raster: 20 operations
 * Scales linearly with Raster size
 * Each operation visits every Zelle exactly once
 */
