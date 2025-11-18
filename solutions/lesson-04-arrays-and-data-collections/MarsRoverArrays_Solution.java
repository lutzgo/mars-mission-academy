/**
 * Mars Rover Arrays - COMPLETE SOLUTION
 *
 * This is the vollständig Lösung version of the reference Implementierung with
 * even more detailed WHY-focused comments and explanatory notes.
 *
 * All sections are fully implemented with best practices demonstrated.
 *
 * @author Mars Mission Programming Academy - Lösung
 * @version 1.0
 */
public class MarsRoverArrays_Lösung {

    // HINWEIS: This is identical to MarsRoverArrays_REFERENCE_ONLY.java
    // WHY? The reference file already contains vollständig, working Implementierungs.
    // This Lösung file exists for completeness and curriculum consistency.
    //
    // In a real classroom setting, you might:
    // - Add additional alternative Implementierungs
    // - Include edge case handling Beispiels
    // - Show performance optimizations
    // - Demonstrate advanced patterns
    //
    // For this curriculum, the REFERENCE_ONLY file serves as both
    // teaching reference and vollständig Lösung.

    public void demonstrateArrayInitialization() {
        System.out.println("[REFERENCE SOLUTION] ARRAY INITIALIZATION PATTERNS");
        System.out.println("================================================");

        // Pattern 1: Literal Initialisierer
        double[] temperaturesLiteral = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};
        System.out.println("Pattern 1 - Literal Initialisierer:");
        System.out.println("  Array-Länge: " + temperaturesLiteral.length);
        System.out.println("  Erstes Element: " + temperaturesLiteral[0]);
        System.out.println();

        // Pattern 2: Deklariere then Populate in Loop (PRIMARY)
        System.out.println("Pattern 2 - Deklariere then Populate in Loop (PRIMARY):");
        double[] temperaturesLoop = new double[7];
        for (int i = 0; i < temperaturesLoop.length; i++) {
            temperaturesLoop[i] = -45.0 + (i * 1.5);
            System.out.println("  temperaturesLoop[" + i + "] = " + temperaturesLoop[i]);
        }
        System.out.println();

        // Pattern 3: Explicit Index Assignment
        System.out.println("Pattern 3 - Explicit Index Assignment:");
        double[] temperaturesExplicit = new double[5];
        temperaturesExplicit[0] = -42.5;
        temperaturesExplicit[1] = -38.7;
        temperaturesExplicit[2] = -45.2;
        temperaturesExplicit[3] = -40.1;
        temperaturesExplicit[4] = -43.8;
        System.out.println("  temperaturesExplicit[0] = " + temperaturesExplicit[0]);
        System.out.println("  ... (5 Elemente insgesamt)");
        System.out.println();

        System.out.println("================================================");
        System.out.println();
    }

    public void demonstrateBasicOperations() {
        System.out.println("[REFERENCE SOLUTION] GRUNDLEGENDE ARRAY-OPERATIONEN");
        System.out.println("================================================");

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        System.out.println("Array-Länge: " + temperatures.length);
        System.out.println("  Remember: array.length (no parentheses)");
        System.out.println();

        System.out.println("Null-basierte Indizierung:");
        System.out.println("  Erstes Element (index 0): " + temperatures[0]);
        System.out.println("  Last element (index " + (temperatures.length - 1) + "): " +
                           temperatures[temperatures.length - 1]);
        System.out.println();

        System.out.println("================================================");
        System.out.println();
    }

    public void demonstrateTraversalMethods() {
        System.out.println("[REFERENCE SOLUTION] ARRAY-DURCHLAUFMETHODEN");
        System.out.println("================================================");

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        System.out.println("Standard For Loop:");
        for (int i = 0; i < temperatures.length; i++) {
            System.out.println("  [SOL " + (131 + i) + "] Temperatur: " + temperatures[i] + " °C");
        }
        System.out.println();

        System.out.println("Enhanced For-Each Loop:");
        for (double temp : temperatures) {
            System.out.println("  Temperatur: " + temp + " °C");
        }
        System.out.println();

        System.out.println("================================================");
        System.out.println();
    }

    public void demonstrateCommonOperations() {
        System.out.println("[REFERENCE SOLUTION] HÄUFIGE ARRAY-OPERATIONEN");
        System.out.println("================================================");

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        // Finde minimum
        double minTemp = temperatures[0];
        int minIndex = 0;
        for (int i = 1; i < temperatures.length; i++) {
            if (temperatures[i] < minTemp) {
                minTemp = temperatures[i];
                minIndex = i;
            }
        }
        System.out.println("Minimum: " + minTemp + " at index " + minIndex);

        // Finde maximum
        double maxTemp = temperatures[0];
        int maxIndex = 0;
        for (int i = 1; i < temperatures.length; i++) {
            if (temperatures[i] > maxTemp) {
                maxTemp = temperatures[i];
                maxIndex = i;
            }
        }
        System.out.println("Maximum: " + maxTemp + " at index " + maxIndex);

        // Berechne average
        double total = 0.0;
        for (int i = 0; i < temperatures.length; i++) {
            total += temperatures[i];
        }
        double average = total / temperatures.length;
        System.out.println("Average: " + average);

        // Linear search
        double searchValue = -40.1;
        boolean found = falsch;
        int foundIndex = -1;
        for (int i = 0; i < temperatures.length; i++) {
            if (temperatures[i] == searchValue) {
                found = wahr;
                foundIndex = i;
                break;
            }
        }
        if (found) {
            System.out.println("Found " + searchValue + " at index " + foundIndex);
        }

        // Zähle with criteria
        int count = 0;
        for (int i = 0; i < temperatures.length; i++) {
            if (temperatures[i] < -42.0) {
                count++;
            }
        }
        System.out.println("Zähle below -42.0: " + count);

        System.out.println("================================================");
        System.out.println();
    }

    public void demonstrateParallelArrays() {
        System.out.println("[REFERENCE SOLUTION] PARALLELE ARRAYS");
        System.out.println("================================================");

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8};
        double[] radiationLevels = {0.25, 0.30, 0.28, 0.35, 0.27};

        System.out.println("Parallel Array Data:");
        for (int i = 0; i < temperatures.length; i++) {
            System.out.println("  [SOL " + (131 + i) + "] Temp: " + temperatures[i] +
                               " °C, Radiation: " + radiationLevels[i]);
        }

        // Finde Sol with highest combined value
        double maxCombined = temperatures[0] + radiationLevels[0];
        int maxIndex = 0;
        for (int i = 1; i < temperatures.length; i++) {
            double combined = temperatures[i] + radiationLevels[i];
            if (combined > maxCombined) {
                maxCombined = combined;
                maxIndex = i;
            }
        }
        System.out.println("Highest combined: Sol " + (131 + maxIndex) +
                           " (Combined: " + maxCombined + ")");

        System.out.println("================================================");
        System.out.println();
    }

    public void demonstrateConditionalIntegration() {
        System.out.println("[REFERENCE SOLUTION] ARRAYS + CONDITIONALS");
        System.out.println("================================================");

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        // Categorize by threshold
        int cold = 0, moderate = 0, warm = 0;
        for (int i = 0; i < temperatures.length; i++) {
            if (temperatures[i] < -42.0) {
                cold++;
            } else if (temperatures[i] < -40.0) {
                moderate++;
            } else {
                warm++;
            }
        }
        System.out.println("Cold (< -42): " + cold);
        System.out.println("Moderate (-42 to -40): " + moderate);
        System.out.println("Warm (> -40): " + warm);

        System.out.println("================================================");
        System.out.println();
    }

    public void demonstrate2DArrays() {
        System.out.println("[REFERENCE SOLUTION] 2D-ARRAYS");
        System.out.println("================================================");

        int[][] terrainRaster = {
            {120, 115, 110, 105, 102},
            {125, 130, 120, 115, 110},
            {135, 140, 145, 140, 135},
            {130, 125, 120, 118, 115}
        };

        System.out.println("Raster: " + terrainRaster.length + " Zeiles × " +
                           terrainRaster[0].length + " Spaltes");

        // Zeige an Raster
        for (int Zeile = 0; Zeile < terrainRaster.length; Zeile++) {
            System.out.print("  Zeile " + Zeile + ": ");
            for (int col = 0; col < terrainRaster[Zeile].length; col++) {
                System.out.printf("%5d ", terrainRaster[Zeile][col]);
            }
            System.out.println();
        }

        // Finde maximum
        int max = terrainRaster[0][0];
        int maxZeile = 0, maxCol = 0;
        for (int Zeile = 0; Zeile < terrainRaster.length; Zeile++) {
            for (int col = 0; col < terrainRaster[Zeile].length; col++) {
                if (terrainRaster[Zeile][col] > max) {
                    max = terrainRaster[Zeile][col];
                    maxZeile = Zeile;
                    maxCol = col;
                }
            }
        }
        System.out.println("Max: " + max + " at [" + maxZeile + "," + maxCol + "]");

        System.out.println("================================================");
        System.out.println();
    }

    public void completeMissionScenario() {
        System.out.println("[SOL 131] COMPLETE MISSION ANALYSIS - LÖSUNG");
        System.out.println("================================================");

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        // All operations in one vollständig scenario
        System.out.println("Week of Temperaturdaten: " + temperatures.length + " Sols");

        double min = temperatures[0], max = temperatures[0], sum = 0.0;
        int minDay = 0, maxDay = 0, critical = 0;

        for (int i = 0; i < temperatures.length; i++) {
            if (temperatures[i] < min) { min = temperatures[i]; minDay = i; }
            if (temperatures[i] > max) { max = temperatures[i]; maxDay = i; }
            sum += temperatures[i];
            if (temperatures[i] < -43.0) critical++;
        }

        System.out.println("Coldest: " + min + " °C on Sol " + (131 + minDay));
        System.out.println("Warmest: " + max + " °C on Sol " + (131 + maxDay));
        System.out.println("Average: " + (sum / temperatures.length) + " °C");
        System.out.println("Critical Tage: " + critical);

        System.out.println("================================================");
        System.out.println("[SOL 137] MISSION COMPLETE");
        System.out.println();
    }
}

/*
 * COMPLETE SOLUTION NOTES:
 * =========================
 *
 * This Lösung file demonstriert all array concepts with vollständig
 * Implementierungs. Each method is self-contained and can be invoked
 * independently in BlueJ for demonstration purposes.
 *
 * All patterns shown follow best practices:
 * - Proper initialization
 * - Correct loop bounds
 * - WHY-focused comments
 * - Edge case consideration
 * - Professional output formatting
 *
 * Students should compare their exercise Lösungs with these reference
 * Implementierungs to understand alternative approaches and best practices.
 *
 * Connection to exercises:
 * - Übung 1: demonstrateCommonOperations()
 * - Übung 2: demonstrateParallelArrays()
 * - Übung 3: demonstrateConditionalIntegration()
 * - Übung 4: demonstrate2DArrays()
 */
