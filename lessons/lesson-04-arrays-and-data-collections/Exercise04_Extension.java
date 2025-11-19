/**
 * Übung 4: 2D Raster Analysis (EXTENSION EXERCISE)
 *
 * FORTSCHRITT: This is Übung 4 of 4 (FINAL EXERCISE). Complete after Exercise03.java.
 *
 * Missions-Kontext: Sol 165-171 geological survey generated a terrain elevation
 * map of the mission zone. The rover scanned a 4×5 Raster area, recording elevation
 * data at each coordinate. Analyze this 2D dataset to identify geological features,
 * elevation patterns, and coordinates of interest.
 *
 * Lernfokus:
 * - Introduction to 2D arrays (Raster-based data)
 * - Nested loops for Raster traversal (Zeile × Spalte)
 * - Coordinate-based data access (Raster[Zeile][col])
 * - Integration of all previous lessons
 * - Real-world Raster applications
 *
 * Geschätzte Zeit: 55-70 Minuten
 *
 * ===================================================================
 * NEW CONCEPT: 2D-ARRAYS (GRIDS)
 * ===================================================================
 * 1D Array: Single Zeile of data
 *   int[] Zeile = {120, 115, 110, 105};
 *
 * 2D Array: Raster/table of data (Zeiles and Spaltes)
 *   int[][] Raster = {
 *       {120, 115, 110, 105},  // Zeile 0
 *       {125, 130, 120, 115},  // Zeile 1
 *       {135, 140, 145, 140}   // Zeile 2
 *   };
 *
 * ACCESSING 2D-ARRAYS:
 *   Raster[Zeile][Spalte]
 *   Raster[0][0] = 120 (top-left)
 *   Raster[2][3] = 140 (bottom-right of this Beispiel)
 *
 * DIMENSIONS:
 *   Zeiles: Raster.length (number of Zeiles)
 *   Spaltes: Raster[0].length or Raster[Zeile].length
 *
 * NESTED LOOP MUSTER:
 *   for (int Zeile = 0; Zeile < Raster.length; Zeile++) {
 *       for (int col = 0; col < Raster[Zeile].length; col++) {
 *           // Access Raster[Zeile][col]
 *       }
 *   }
 *
 * WHY NESTED LOOPS?
 *   Outer loop: Process each Zeile
 *   Inner loop: Process each Spalte in that Zeile
 *   Ergebnis: Visit every Zelle in the Raster!
 *
 * ===================================================================
 * INTEGRATION EXERCISE - ALL LESSONS COMBINED!
 * ===================================================================
 * This exercise requires:
 * - Variables (Lesson 1): Multiple accumulators, coordinates
 * - Conditionals (Lesson 2): Threshold checks, comparisons
 * - Loops (Lesson 3): Nested loops, accumulator patterns
 * - Arrays (Lesson 4): 2D arrays, Raster traversal
 *
 * Dies demonstriert comprehensive programming skills!
 * ===================================================================
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension {

    /**
     * Hauptmethode - Analyze 2D terrain elevation Raster.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSIONS-HEADER AND GRID INITIALIZATION
        // ===================================================================

        System.out.println("[SOL 165] TERRAIN GRID ANALYSIS - Geological Survey");
        System.out.println("================================================");

        // 2D Array: Terrain elevation Raster (4 Zeiles × 5 Spaltes)
        // Jeder Wert repräsentiert elevation in Meter an dieser Koordinate
        int[][] terrainRaster = {
            {120, 115, 110, 105, 102},  // Zeile 0
            {125, 130, 120, 115, 110},  // Zeile 1
            {135, 140, 145, 140, 135},  // Zeile 2
            {130, 125, 120, 118, 115}   // Zeile 3
        };

        // Raster dimensions
        int numZeiles = terrainRaster.length;           // Number of Zeiles
        int numCols = terrainRaster[0].length;        // Number of Spaltes
        int totalZelles = numZeiles * numCols;         // Total Raster Zelles

        System.out.println("[SOL 165] Verarbeite " + numZeiles + "×" + numCols +
                           " Raster (" + totalZelles + " coordinates)...");
        System.out.println();

        // ===================================================================
        // ABSCHNITT 2: DISPLAY FORMATTED GRID
        // ===================================================================
        // Deine Aufgabe: Zeige an the terrain Raster in a formatted table layout
        // This requires NESTED LOOPS!

        System.out.println("[SOL 165] TERRAIN ELEVATION MAP (meters):");

        // ZU ERLEDIGEN: [Übung 4.1] Zeige an formatted Raster with Spalte headers
        //       SCHRITT 1: Zeige an Spalte header Zeile
        //         System.out.println("         Col 0  Col 1  Col 2  Col 3  Col 4");
        //
        //       SCHRITT 2: Use nested loops to display Raster
        //         OUTER LOOP: for (int Zeile = 0; Zeile < terrainRaster.length; Zeile++)
        //           - Zeige an Zeile label: "Zeile X: "
        //
        //           INNER LOOP: for (int col = 0; col < terrainRaster[Zeile].length; col++)
        //             - Zeige an each value: terrainRaster[Zeile][col]
        //             - Use printf for formatting: System.out.printf("%5d  ", value);
        //
        //           - After inner loop completes, println() for new line
        //
        //       WHY nested loops? Outer processes Zeiles, inner processes Spaltes!
        //       This visits every Zelle: Zeile 0 col 0, Zeile 0 col 1, ..., Zeile 3 col 4
        //
        //       MUSTER:
        //         System.out.println("         Col 0  Col 1  Col 2  Col 3  Col 4");
        //         for (int Zeile = 0; Zeile < terrainRaster.length; Zeile++) {
        //             System.out.print("  Zeile " + Zeile + ": ");
        //             for (int col = 0; col < terrainRaster[Zeile].length; col++) {
        //                 System.out.printf("%5d  ", terrainRaster[Zeile][col]);
        //             }
        //             System.out.println();
        //         }
        //
        //       HINWEIS: printf formats numbers with specific width for alignment
        //       HINWEIS: %5d means "integer with width 5 characters"
        //
        //       Integration: NESTED LOOPS (Lesson 3) + 2D-ARRAYS (Lesson 4)!





































        System.out.println();

        // ===================================================================
        // ABSCHNITT 3: FIND HIGHEST ELEVATION WITH COORDINATES
        // ===================================================================
        // Deine Aufgabe: Finde maximum elevation and record its [Zeile,col] coordinates

        // ZU ERLEDIGEN: [Übung 4.2] Finde highest elevation point
        //       SCHRITT 1: Initialisiere with erstes Element (top-left corner)
        //         int maxElevation = terrainRaster[0][0];
        //         int maxZeile = 0;
        //         int maxCol = 0;
        //
        //       SCHRITT 2: Use nested loops to check all Zelles
        //         OUTER: for (int Zeile = 0; Zeile < terrainRaster.length; Zeile++)
        //         INNER: for (int col = 0; col < terrainRaster[Zeile].length; col++)
        //
        //       SCHRITT 3: Check if current Zelle > maxElevation
        //         if (terrainRaster[Zeile][col] > maxElevation) {
        //             maxElevation = terrainRaster[Zeile][col];
        //             maxZeile = Zeile;
        //             maxCol = col;
        //         }
        //
        //       SCHRITT 4: After loops, display Ergebniss
        //         System.out.println("Highest elevation: " + maxElevation + " Meter");
        //         System.out.println("  Located at: [" + maxZeile + "," + maxCol + "]");
        //
        //       WHY track Zeile and col? To report WHERE highest point is located!
        //       This is coordinate-based Analyse!
        //
        //       MUSTER:
        //         int maxElevation = terrainRaster[0][0];
        //         int maxZeile = 0;
        //         int maxCol = 0;
        //
        //         for (int Zeile = 0; Zeile < terrainRaster.length; Zeile++) {
        //             for (int col = 0; col < terrainRaster[Zeile].length; col++) {
        //                 if (terrainRaster[Zeile][col] > maxElevation) {
        //                     maxElevation = terrainRaster[Zeile][col];
        //                     maxZeile = Zeile;
        //                     maxCol = col;
        //                 }
        //             }
        //         }
        //
        //         System.out.println("Highest elevation: " + maxElevation + " Meter");
        //         System.out.println("  Located at: [" + maxZeile + "," + maxCol + "]");
        //
        //       Integration: CONDITIONALS (Lesson 2) + NESTED LOOPS + 2D-ARRAYS!
















































        // ===================================================================
        // ABSCHNITT 4: FIND LOWEST ELEVATION WITH COORDINATES
        // ===================================================================
        // Deine Aufgabe: Finde minimum elevation and record its coordinates

        // ZU ERLEDIGEN: [Übung 4.3] Finde lowest elevation point
        //       HINWEIS: Same pattern as maximum, but use < instead of >
        //       HINWEIS: Initialisiere: int minElevation = terrainRaster[0][0];
        //       HINWEIS: Track: int minZeile = 0; int minCol = 0;
        //       HINWEIS: Zeige an format gleich wie above
        //
        //       Integration: Gleich wie 4.2, demonstriert pattern mastery!












































        // ===================================================================
        // ABSCHNITT 5: CALCULATE AVERAGE ELEVATION
        // ===================================================================
        // Deine Aufgabe: Berechne average elevation across entire Raster

        // ZU ERLEDIGEN: [Übung 4.4] Berechne average elevation
        //       SCHRITT 1: Deklariere accumulators
        //         int totalElevation = 0;
        //         int ZelleZähle = 0;
        //
        //       SCHRITT 2: Use nested loops to sum all elevations
        //         for (int Zeile = 0; Zeile < terrainRaster.length; Zeile++)
        //           for (int col = 0; col < terrainRaster[Zeile].length; col++)
        //             totalElevation += terrainRaster[Zeile][col];
        //             ZelleCount++;
        //
        //       SCHRITT 3: Berechne average (use double for decimal Ergebnis)
        //         double averageElevation = (double) totalElevation / ZelleCount;
        //
        //       SCHRITT 4: Zeige an Ergebniss
        //         System.out.println("Average elevation: " + averageElevation + " Meter");
        //         System.out.println("  Total Zelles: " + ZelleCount);
        //
        //       WHY (double) cast? Convert int to double for precise division!
        //       WHY count Zelles? Could use numZeiles * numCols, but counting
        //       demonstriert accumulator pattern!
        //
        //       MUSTER:
        //         int totalElevation = 0;
        //         int ZelleZähle = 0;
        //
        //         for (int Zeile = 0; Zeile < terrainRaster.length; Zeile++) {
        //             for (int col = 0; col < terrainRaster[Zeile].length; col++) {
        //                 totalElevation += terrainRaster[Zeile][col];
        //                 ZelleCount++;
        //             }
        //         }
        //
        //         double averageElevation = (double) totalElevation / ZelleCount;
        //         System.out.println("Average elevation: " + averageElevation + " Meter");
        //
        //       Integration: ACCUMULATOR PATTERN (Lesson 3) + 2D-ARRAYS!









































        // ===================================================================
        // ABSCHNITT 6: COUNT CELLS MEETING CRITERIA
        // ===================================================================
        // Deine Aufgabe: Zähle how many Raster Zelles have elevation > 130 Meter

        // ZU ERLEDIGEN: [Übung 4.5] Zähle high elevation Zelles
        //       SCHRITT 1: Deklariere counter: int highElevationZähle = 0;
        //
        //       SCHRITT 2: Use nested loops to check all Zelles
        //
        //       SCHRITT 3: Check if terrainRaster[Zeile][col] > 130
        //
        //       SCHRITT 4: If wahr, increment counter
        //
        //       SCHRITT 5: Zeige an Ergebniss with percentage
        //         percentage = (count / totalZelles) * 100
        //
        //       MUSTER:
        //         int highElevationZähle = 0;
        //
        //         for (int Zeile = 0; Zeile < terrainRaster.length; Zeile++) {
        //             for (int col = 0; col < terrainRaster[Zeile].length; col++) {
        //                 if (terrainRaster[Zeile][col] > 130) {
        //                     highElevationCount++;
        //                 }
        //             }
        //         }
        //
        //         double percentage = (highElevationZähle * 100.0) / totalZelles;
        //         System.out.println("Zelles above 130 Meter: " + highElevationZähle +
        //                            " (" + (int)percentage + "%)");
        //
        //       Integration: CONDITIONALS + COUNTERS + NESTED LOOPS + 2D-ARRAYS!
        //       Combines Lessons 2, 3, and 4!






































        // ===================================================================
        // ABSCHNITT 7: COMPREHENSIVE TERRAIN ANALYSIS REPORT
        // ===================================================================
        // Deine Aufgabe: Generate final mission report with all statistics

        // ZU ERLEDIGEN: [Übung 4.6] Zeige an comprehensive Analyse report
        //       Format all calculated statistics in professional output
        //
        //       Expected Format:
        //         ================================================
        //         [SOL 171] TERRAIN ANALYSIS SUMMARY:
        //         Raster dimensions: 4 Zeiles × 5 Spaltes (20 total points)
        //         Highest elevation: XXX Meter at coordinates [X,X]
        //         Lowest elevation: XXX Meter at coordinates [X,X]
        //         Average elevation: XXX.X Meter
        //         Zelles above 130 Meter: X (XX%)
        //         Elevation range: XXX Meter (max - min)
        //         ================================================
        //
        //       HINWEIS: Use all variables you calculated in previous sections
        //       HINWEIS: Elevation range = maxElevation - minElevation
        //       HINWEIS: This synthesizes ALL your work into final report!
        //
        //       Integration: VARIABLES (Lesson 1) + OUTPUT FORMATTING!
        //       Demonstriert professional data presentation!
        //
        //       MUSTER:
        //         System.out.println("================================================");
        //         System.out.println("[SOL 171] TERRAIN ANALYSIS SUMMARY:");
        //         System.out.println("  Raster dimensions: " + numZeiles + " Zeiles × " +
        //                            numCols + " Spaltes (" + totalZelles + " total points)");
        //         System.out.println("  Highest elevation: " + maxElevation +
        //                            " Meter at coordinates [" + maxZeile + "," + maxCol + "]");
        //         // ... continue with other statistics
        //         System.out.println("  Elevation range: " +
        //                            (maxElevation - minElevation) + " Meter");
        //         System.out.println("================================================");


































        System.out.println("[SOL 171] MISSIONSSTATUS: Geological survey vollständig");
    }
}

/*
 * ERWARTETE AUSGABE (when all TODOs are completed):
 * ================================================
 * [SOL 165] TERRAIN GRID ANALYSIS - Geological Survey
 * ================================================
 * [SOL 165] Verarbeite 4×5 Raster (20 coordinates)...
 *
 * [SOL 165] TERRAIN ELEVATION MAP (meters):
 *          Col 0  Col 1  Col 2  Col 3  Col 4
 *   Zeile 0:   120    115    110    105    102
 *   Zeile 1:   125    130    120    115    110
 *   Zeile 2:   135    140    145    140    135
 *   Zeile 3:   130    125    120    118    115
 *
 * Highest elevation: 145 Meter
 *   Located at: [2,2]
 * Lowest elevation: 102 Meter
 *   Located at: [0,4]
 * Average elevation: 122.5 Meter
 *   Total Zelles: 20
 * Zelles above 130 Meter: 7 (35%)
 * ================================================
 * [SOL 171] TERRAIN ANALYSIS SUMMARY:
 *   Raster dimensions: 4 Zeiles × 5 Spaltes (20 total points)
 *   Highest elevation: 145 Meter at coordinates [2,2]
 *   Lowest elevation: 102 Meter at coordinates [0,4]
 *   Average elevation: 122.5 Meter
 *   Zelles above 130 Meter: 7 (35%)
 *   Elevation range: 43 Meter
 * ================================================
 * [SOL 171] MISSIONSSTATUS: Geological survey vollständig
 *
 *
 * REFLEXIONSFRAGEN:
 * =====================
 * Nach Abschluss hiervon exercise, think about these questions:
 *
 * 1. How do nested loops relate to 2D array structure?
 *    Why does the outer loop process Zeiles and the inner loop process Spaltes?
 *
 * 2. Why do wir brauchen both Zeile and Spalte variables in 2D Array-Durchlauf?
 *    What would happen if you used the same variable for both loops?
 *
 * 3. How is finding max in a 2D array verschieden von finding max in a 1D array?
 *    What additional information do you track?
 *
 * 4. What would happen if you used terrainRaster[col][Zeile] instead of
 *    terrainRaster[Zeile][col]? Why is the order important?
 *
 * 5. How many times does the innermost code execute in your nested loops?
 *    Can you calculate this? (Hint: Zeiles × Spaltes)
 *
 * 6. Could you use For-Each-Schleifes for 2D arrays? Why or why not?
 *    What would you lose by using for-each?
 *
 * 7. This exercise combined ALL four lessons. Identify specific Beispiels where
 *    you used:
 *    - Variables (Lesson 1)
 *    - Conditionals (Lesson 2)
 *    - Loops (Lesson 3)
 *    - Arrays (Lesson 4)
 *
 * 8. How would you modify this code to work with a 10×10 Raster instead?
 *    What would need to change? What would stay the same?
 *
 * 9. Real-world application: Where else might you use 2D arrays?
 *    (Think: game boards, image verarbeite, seating charts, etc.)
 */
