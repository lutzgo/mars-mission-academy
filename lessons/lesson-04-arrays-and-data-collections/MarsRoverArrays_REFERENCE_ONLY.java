/**
 * Mars Rover Arrays - NUR ZUR REFERENZ
 *
 * DIESE DATEI NICHT ÄNDERN - NUR ZU LEHRZWECKEN
 *
 * Diese Datei demonstriert alle Array-Konzepte aus Lektion 4 mit vollständigen,
 * funktionierenden Beispielen. Nutze sie als Referenz beim Bearbeiten der Übungen.
 *
 * Missions-Kontext: Vollständige Referenz für Array-Operationen zur Mars-Rover-Datenanalyse.
 * Du kannst jede Abschnittsmethode einzeln in BlueJ aufrufen, um funktionierende Beispiele zu sehen.
 *
 * Lernfokus:
 * - Alle drei Array-Initialisierungsmuster
 * - Array-Zugriff und Durchlaufmethoden
 * - Häufige Array-Operationen (min, max, Durchschnitt, Suche, Zählen)
 * - Parallele Arrays
 * - Integration mit Bedingungen
 * - Einführung in 2D-Arrays
 * - Vollständige Missionsszenarien
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverArrays_REFERENCE_ONLY {

    // ===================================================================
    // ABSCHNITT 1: ARRAY-DEKLARATION UND -INITIALISIERUNG
    // ===================================================================

    /**
     * Demonstriert alle drei Array-Initialisierungsmuster.
     * Diese Methode zeigt, wann jede Initialisierungsform verwendet wird.
     */
    public void demonstrateArrayInitialization() {
        System.out.println("[REFERENZ] ARRAY-INITIALISIERUNGSMUSTER");
        System.out.println("================================================");

        // MUSTER 1: Literal-Initialisierer (Bequeme Form)
        // WARUM: Verwenden, wenn du alle Werte im Voraus kennst
        // AM BESTEN FÜR: Kleine Datensätze mit vorbestimmten Werten
        double[] temperaturesLiteral = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};
        System.out.println("Muster 1 - Literal-Initialisierer:");
        System.out.println("  double[] temps = {-42.5, -38.7, -45.2, ...};");
        System.out.println("  Array-Länge: " + temperaturesLiteral.length);
        System.out.println("  Erstes Element: " + temperaturesLiteral[0]);
        System.out.println();

        // MUSTER 2: Mit Größe deklarieren, in Schleife befüllen (PRIMÄRES MUSTER)
        // WARUM: Am flexibelsten, verstärkt Schleifenfertigkeiten
        // AM BESTEN FÜR: Dynamische Daten, Berechnungen, Benutzereingabemuster
        System.out.println("Muster 2 - Deklarieren und dann in Schleife befüllen (PRIMÄR):");
        double[] temperaturesLoop = new double[7];
        for (int i = 0; i < temperaturesLoop.length; i++) {
            // Simuliere Sensorwerte mit berechneten Werten
            temperaturesLoop[i] = -45.0 + (i * 1.5);
            System.out.println("  temperaturesLoop[" + i + "] = " + temperaturesLoop[i]);
        }
        System.out.println();

        // MUSTER 3: Mit Größe deklarieren, nach Index befüllen (Explizite Form)
        // WARUM: Zeigt explizite Indizierung zur konzeptionellen Klarheit
        // AM BESTEN FÜR: Spärliche Daten, spezifische Indizes, Lehren von Null-basierter Indizierung
        System.out.println("Muster 3 - Explizite Indexzuweisung:");
        double[] temperaturesExplicit = new double[5];
        temperaturesExplicit[0] = -42.5;
        temperaturesExplicit[1] = -38.7;
        temperaturesExplicit[2] = -45.2;
        temperaturesExplicit[3] = -40.1;
        temperaturesExplicit[4] = -43.8;
        System.out.println("  temperaturesExplicit[0] = " + temperaturesExplicit[0]);
        System.out.println("  temperaturesExplicit[1] = " + temperaturesExplicit[1]);
        System.out.println("  ... (5 Elemente insgesamt)");
        System.out.println();

        System.out.println("================================================");
        System.out.println("[REFERENZ] Wichtigste Erkenntnis: Verwende Muster 2 (Schleife) als deinen");
        System.out.println("            primären Ansatz. Es ist am flexibelsten!");
        System.out.println();
    }

    // ===================================================================
    // ABSCHNITT 2: GRUNDLEGENDE ARRAY-OPERATIONEN
    // ===================================================================

    /**
     * Demonstriert basic Array-Zugriff and the array.length property.
     * Shows null-basierte Indizierung and gültiger Indexbereichs.
     */
    public void demonstrateBasicOperations() {
        System.out.println("[REFERENCE] GRUNDLEGENDE ARRAY-OPERATIONEN");
        System.out.println("================================================");

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        // Array-Längen-Eigenschaft
        // WICHTIG: Use .length (NO parentheses) for arrays
        // This is DIFFERENT from String.length() which has parentheses
        System.out.println("Array-Länge: " + temperatures.length);
        System.out.println("  Remember: array.length (no parentheses)");
        System.out.println("           String.length() (with parentheses)");
        System.out.println();

        // Zero-Based Indexing
        System.out.println("Null-basierte Indizierung demonstration:");
        System.out.println("  Erstes Element (index 0): " + temperatures[0]);
        System.out.println("  Second element (index 1): " + temperatures[1]);
        System.out.println("  Last element (index " + (temperatures.length - 1) + "): " +
                           temperatures[temperatures.length - 1]);
        System.out.println();

        // Valid Index Range
        System.out.println("Gültiger Indexbereich for " + temperatures.length + " elements:");
        System.out.println("  Minimum index: 0");
        System.out.println("  Maximum index: " + (temperatures.length - 1));
        System.out.println("  WARNUNG: Accessing index " + temperatures.length +
                           " would cause ArrayIndexOutOfBoundsException!");
        System.out.println();

        System.out.println("================================================");
        System.out.println();
    }

    // ===================================================================
    // ABSCHNITT 3: ARRAY-DURCHLAUFMETHODEN
    // ===================================================================

    /**
     * Demonstriert both standard For-Schleife and enhanced For-Each-Schleife.
     * Shows when to use each traversal method.
     */
    public void demonstrateTraversalMethods() {
        System.out.println("[REFERENCE] ARRAY-DURCHLAUFMETHODEN");
        System.out.println("================================================");

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        // STANDARD FOR LOOP (when du brauchst the index)
        System.out.println("Method 1: Standard For Loop (use when INDEX needed)");
        for (int i = 0; i < temperatures.length; i++) {
            // WHY use standard for: We need 'i' um zu berechnen Sol number
            System.out.println("  [SOL " + (131 + i) + "] Temperatur: " + temperatures[i] + " °C");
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
            System.out.println("    Temperatur: " + temp + " °C");
        }
        System.out.println();

        // DECISION TABLE
        System.out.println("WHEN TO USE EACH LOOP TYPE:");
        System.out.println("================================================");
        System.out.println("Use STANDARD FOR when:");
        System.out.println("  ✓ Du brauchst the index/position");
        System.out.println("  ✓ Du brauchst to modify array elements");
        System.out.println("  ✓ Du brauchst to skip elements");
        System.out.println("  ✓ Du brauchst reverse traversal");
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
    // ABSCHNITT 4: HÄUFIGE ARRAY-OPERATIONEN
    // ===================================================================

    /**
     * Demonstriert essential Array-Operationen: min, max, average, search, count.
     * These patterns are fundamental to array data Analyse.
     */
    public void demonstrateCommonOperations() {
        System.out.println("[REFERENCE] HÄUFIGE ARRAY-OPERATIONEN");
        System.out.println("================================================");

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        // OPERATION 1: Finding Minimum Value
        // WHY initialize with erstes Element: Ensures min is actually in array
        // COMMON MISTAKE: Initializing to 0 might not work if all values are negative
        double minTemp = temperatures[0];  // Start with erstes Element
        int minIndex = 0;

        for (int i = 1; i < temperatures.length; i++) {  // Start at 1, already checked 0
            if (temperatures[i] < minTemp) {
                minTemp = temperatures[i];
                minIndex = i;
            }
        }
        System.out.println("Minimum Temperatur: " + minTemp + " °C at index " + minIndex);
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
        System.out.println("Maximum Temperatur: " + maxTemp + " °C at index " + maxIndex);
        System.out.println();

        // OPERATION 3: Calculating Average
        // WHY accumulator pattern: Reuse from Lesson 3!
        // Initialisiere before loop, update inside loop, use after loop
        double totalTemp = 0.0;

        for (int i = 0; i < temperatures.length; i++) {
            totalTemp += temperatures[i];  // Accumulate sum
        }

        double averageTemp = totalTemp / temperatures.length;
        System.out.println("Average Temperatur: " + averageTemp + " °C");
        System.out.println("  Total sum: " + totalTemp);
        System.out.println("  Count: " + temperatures.length);
        System.out.println("  Average: " + totalTemp + " / " + temperatures.length + " = " + averageTemp);
        System.out.println();

        // OPERATION 4: Linear Search
        // WHY Boolean-Flag: Track whether we found the value
        // Pattern: Initialisiere to falsch, set to wahr when found
        double searchValue = -40.1;
        boolean found = falsch;
        int foundIndex = -1;  // -1 indicates "not found"

        for (int i = 0; i < temperatures.length; i++) {
            if (temperatures[i] == searchValue) {
                found = wahr;
                foundIndex = i;
                break;  // Stop searching after first occurrence
            }
        }

        System.out.println("Suche for Temperatur: " + searchValue + " °C");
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

        System.out.println("Zähle of temperatures below " + threshold + " °C: " + count);
        System.out.println("  This kombiniert conditionals (Lesson 2) mit Arrays (Lesson 4)!");
        System.out.println();

        System.out.println("================================================");
        System.out.println();
    }

    // ===================================================================
    // ABSCHNITT 5: PARALLELE ARRAYS
    // ===================================================================

    /**
     * Demonstriert working with multiple related arrays simultaneously.
     * Shows synchronized traversal patterns for parallel data.
     */
    public void demonstrateParallelArrays() {
        System.out.println("[REFERENCE] PARALLELE ARRAYS");
        System.out.println("================================================");

        // Two related arrays - same index refers to same Sol
        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8};
        double[] radiationLevels = {0.25, 0.30, 0.28, 0.35, 0.27};

        System.out.println("Parallel Array Concept:");
        System.out.println("  temperatures[0] and radiationLevels[0] both refer to same Sol");
        System.out.println("  Same index = same time point = synchronized data");
        System.out.println();

        // Zeige an synchronized data
        System.out.println("Sol Data (Temperature and Radiation):");
        for (int i = 0; i < temperatures.length; i++) {
            System.out.println("  [SOL " + (131 + i) + "] Temp: " + temperatures[i] +
                               " °C, Radiation: " + radiationLevels[i]);
        }
        System.out.println();

        // Combined Analyse - find Sol with highest combined value
        double maxCombined = temperatures[0] + radiationLevels[0];
        int maxCombinedIndex = 0;

        for (int i = 1; i < temperatures.length; i++) {
            double combined = temperatures[i] + radiationLevels[i];
            if (combined > maxCombined) {
                maxCombined = combined;
                maxCombinedIndex = i;
            }
        }

        System.out.println("Sol with highest combined Messwert:");
        System.out.println("  Sol " + (131 + maxCombinedIndex));
        System.out.println("  Temperatur: " + temperatures[maxCombinedIndex] + " °C");
        System.out.println("  Radiation: " + radiationLevels[maxCombinedIndex]);
        System.out.println("  Combined: " + maxCombined);
        System.out.println();

        System.out.println("================================================");
        System.out.println();
    }

    // ===================================================================
    // ABSCHNITT 6: INTEGRATION MIT BEDINGUNGEN
    // ===================================================================

    /**
     * Demonstriert arrays + conditionals integration.
     * Shows filtering, categorization, and threshold Analyse.
     */
    public void demonstrateConditionalIntegration() {
        System.out.println("[REFERENCE] ARRAYS + CONDITIONALS INTEGRATION");
        System.out.println("================================================");

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        // EXAMPLE 1: Threshold Filtering
        System.out.println("Beispiel 1: Zähle Messwerte by temperature range");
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
        System.out.println("Beispiel 2: Multi-criteria filtering (Lesson 2 + Lesson 4)");
        System.out.println("  Finde Messwerte that are BOTH:");
        System.out.println("    - Below -41°C (very cold)");
        System.out.println("    - In the second half of dataset (i >= length/2)");

        int matchZähle = 0;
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
    // ABSCHNITT 7: 2D-ARRAYS INTRODUCTION
    // ===================================================================

    /**
     * Demonstriert 2D arrays for Raster-based data.
     * Shows declaration, nested loops, and coordinate-based access.
     */
    public void demonstrate2DArrays() {
        System.out.println("[REFERENCE] 2D-ARRAYS - GRID DATA");
        System.out.println("================================================");

        // 2D array: Terrain elevation Raster (4 Zeiles × 5 Spaltes)
        int[][] terrainRaster = {
            {120, 115, 110, 105, 102},
            {125, 130, 120, 115, 110},
            {135, 140, 145, 140, 135},
            {130, 125, 120, 118, 115}
        };

        System.out.println("2D Array Concept:");
        System.out.println("  Think of it as a table or Raster");
        System.out.println("  Access: terrainRaster[Zeile][Spalte]");
        System.out.println("  Zeiles: terrainRaster.length = " + terrainRaster.length);
        System.out.println("  Spaltes: terrainRaster[0].length = " + terrainRaster[0].length);
        System.out.println();

        // Zeige an formatted Raster
        System.out.println("Terrain Elevation Raster (meters):");
        System.out.println("         Col 0  Col 1  Col 2  Col 3  Col 4");
        for (int Zeile = 0; Zeile < terrainRaster.length; Zeile++) {
            System.out.print("  Zeile " + Zeile + ": ");
            for (int col = 0; col < terrainRaster[Zeile].length; col++) {
                System.out.printf("%5d  ", terrainRaster[Zeile][col]);
            }
            System.out.println();
        }
        System.out.println();

        // Finde maximum elevation with coordinates
        // WHY nested loops: Outer loop = Zeiles, inner loop = Spaltes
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
        System.out.println("  (Zeile " + maxZeile + ", Spalte " + maxCol + ")");
        System.out.println();

        // Berechne average elevation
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
        System.out.println("  (4 Zeiles × 5 Spaltes = 20 Zelles)");
        System.out.println();

        System.out.println("KEY MUSTER: Nested loops for 2D arrays");
        System.out.println("  Outer loop: for (int Zeile = 0; Zeile < Raster.length; Zeile++)");
        System.out.println("  Inner loop: for (int col = 0; col < Raster[Zeile].length; col++)");
        System.out.println("================================================");
        System.out.println();
    }

    // ===================================================================
    // ABSCHNITT 8: VOLLSTÄNDIGES MISSIONSSZENARIO
    // ===================================================================

    /**
     * Complete mission scenario integrating all array concepts.
     * Demonstriert real-world application of Array-Operationen.
     */
    public void completeMissionScenario() {
        System.out.println("[SOL 131] COMPLETE MISSION DATA ANALYSIS");
        System.out.println("================================================");

        // Missionsdaten: Week of temperature Messwerte
        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        System.out.println("[SOL 131] Mission Phase: Week-long temperature Analyse");
        System.out.println("[SOL 131] Data points collected: " + temperatures.length);
        System.out.println();

        // Zeige an all Messwerte
        System.out.println("[SOL 131] Daily Temperature Readings:");
        for (int i = 0; i < temperatures.length; i++) {
            System.out.println("  [SOL " + (131 + i) + "] " + temperatures[i] + " °C");
        }
        System.out.println();

        // Finde extremes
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

        // Berechne average
        double total = 0.0;
        for (double temp : temperatures) {
            total += temp;
        }
        double average = total / temperatures.length;

        // Zähle critical Tage
        int criticalDays = 0;
        for (double temp : temperatures) {
            if (temp < -43.0) {
                criticalDays++;
            }
        }

        // Zeige an mission summary
        System.out.println("================================================");
        System.out.println("[SOL 137] MISSION ANALYSIS SUMMARY:");
        System.out.println("  Coldest: " + minTemp + " °C on Sol " + (131 + minDay));
        System.out.println("  Warmest: " + maxTemp + " °C on Sol " + (131 + maxDay));
        System.out.println("  Average: " + String.format("%.2f", average) + " °C");
        System.out.println("  Temperature range: " + String.format("%.2f", maxTemp - minTemp) + " °C");
        System.out.println("  Critical Tage (< -43°C): " + criticalDays);
        System.out.println("================================================");
        System.out.println("[SOL 137] MISSIONSSTATUS: Analysis Complete");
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
 *    - Loop-based: new type[size] + For-Schleife
 *    - Explicit: new type[size] + individual assignment
 *
 * 2. ARRAY ACCESS:
 *    - Null-basierte Indizierung (first = 0)
 *    - Valid range: 0 to length-1
 *    - array.length (NO parentheses)
 *
 * 3. TRAVERSAL:
 *    - Standard for: When index needed
 *    - For-each: When only values needed
 *
 * 4. COMMON OPERATIONS:
 *    - Min/Max: Initialisiere to erstes Element
 *    - Average: Sum accumulator / count
 *    - Search: Boolean flag + break
 *    - Count: Counter + conditional
 *
 * 5. PARALLELE ARRAYS:
 *    - Same index = same data point
 *    - Synchronized traversal
 *
 * 6. 2D-ARRAYS:
 *    - Raster structure: [Zeile][Spalte]
 *    - Nested loops: outer=Zeiles, inner=Spaltes
 *    - Zeiles: Raster.length
 *    - Spaltes: Raster[0].length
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
 * ❌ Forgetting null-basierte Indizierung (first = 0, not 1)
 * ❌ Initializing min/max to 0 instead of erstes Element
 * ❌ Using for-each when du brauchst the index
 * ❌ Trying to change array size after creation
 *
 * ===================================================================
 */
