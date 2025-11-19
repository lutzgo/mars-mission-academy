/**
 * Übung 2: Parallel Sensor Data
 *
 * FORTSCHRITT: This is Übung 2 of 4. Vervollständige dies nach Exercise01.java.
 *              Nach Abschluss hiervon, weiter zu Exercise03.java.
 *
 * Missions-Kontext: Sol 138-144 mission phase requires simultaneous monitoring
 * of temperature and radiation levels. Two sensors collect parallel datasets
 * that must be analyzed together to identify Sols with extreme combined Messwerte
 * and calculate overall mission statistics.
 *
 * Lernfokus:
 * - Working with multiple related arrays (parallele Arrays)
 * - Synchronized traversal (same index across arrays)
 * - Erweiterte For-Each-Schleife Einführung
 * - Multiple accumulator variables
 * - Combined data Analyse
 *
 * Geschätzte Zeit: 35-45 Minuten
 *
 * ===================================================================
 * NEW CONCEPT: ENHANCED FOR-EACH LOOPS
 * ===================================================================
 * Standard For-Schleife:
 *   for (int i = 0; i < array.length; i++) {
 *       double value = array[i];
 *   }
 *
 * Erweiterte For-Each-Schleife:
 *   for (double value : array) {
 *       // Use value directly - NO index needed!
 *   }
 *
 * WHEN TO USE FOR-EACH:
 * - You only need element values (not position/index)
 * - Read-only traversal (not modifying array)
 * - Verarbeite every element (not skipping any)
 * - Cleaner, simpler syntax
 *
 * WHEN TO USE STANDARD FOR:
 * - Du brauchst the index/position
 * - Du brauchst to modify array elements
 * - Du brauchst to skip elements
 * - Parallel array synchronization
 *
 * ===================================================================
 * PARALLELE ARRAYS CONCEPT:
 * ===================================================================
 * Parallele Arrays store related data using the same index:
 *   temperatures[0] and radiation[0] both refer to Sol 138
 *   temperatures[1] and radiation[1] both refer to Sol 139
 *   Same index = same time point!
 *
 * WICHTIG: Both arrays MUST have the same length to stay synchronized!
 * ===================================================================
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise02 {

    /**
     * Hauptmethode - Analyze parallel temperature and radiation data.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSIONS-HEADER
        // ===================================================================

        System.out.println("[SOL 138] PARALLELSENSOR ANALYSIS - Sol 138-144");
        System.out.println("================================================");

        // ===================================================================
        // ABSCHNITT 2: INITIALIZE PARALLELE ARRAYS
        // ===================================================================
        // Deine Aufgabe: Create and populate two parallele Arrays for Sensordaten

        // ZU ERLEDIGEN: [Übung 2.1] Deklariere two arrays (both size 7 for 7 Sols)
        //       ARRAY 1: double[] temperatures = new double[7];
        //       ARRAY 2: double[] radiationLevels = new double[7];
        //
        //       WHY size 7? One Woche of data (Sol 138-144 = 7 Tage)




        // ZU ERLEDIGEN: [Übung 2.2] Populate the temperatures array using a For-Schleife
        //       Use this formula: temperatures[i] = -45.0 + (i * 1.5);
        //
        //       This creates Messwerte: -45.0, -43.5, -42.0, -40.5, -39.0, -37.5, -36.0
        //
        //       MUSTER:
        //         for (int i = 0; i < temperatures.length; i++) {
        //             temperatures[i] = -45.0 + (i * 1.5);
        //         }
        //
        //       WHY use formula? Demonstriert loop-based initialization pattern!








        // ZU ERLEDIGEN: [Übung 2.3] Populate the radiationLevels array using a For-Schleife
        //       Use this formula: radiationLevels[i] = 0.20 + (i * 0.03);
        //
        //       This creates Messwerte: 0.20, 0.23, 0.26, 0.29, 0.32, 0.35, 0.38
        //
        //       HINWEIS: Same loop pattern as temperatures








        System.out.println("[SOL 138] Initialisiered dual sensor arrays:");
        System.out.println("  Temperature Messwerte: 7 Sols");
        System.out.println("  Radiation Messwerte: 7 Sols");
        System.out.println();

        // ===================================================================
        // ABSCHNITT 3: CALCULATE AVERAGE TEMPERATURE (Using FOR-EACH)
        // ===================================================================
        // Deine Aufgabe: Berechne average temperature using ENHANCED FOR-EACH loop
        // Dies demonstriert when for-each is cleaner than standard For-Schleife

        System.out.println("[SOL 138] Calculating average temperature...");

        // ZU ERLEDIGEN: [Übung 2.4] Berechne average temperature using FOR-EACH loop
        //       SCHRITT 1: Deklariere totalTemp variable and initialize to 0.0
        //
        //       SCHRITT 2: Use FOR-EACH loop to sum all temperatures
        //         Syntax: for (double temp : temperatures) {
        //                     totalTemp += temp;
        //                 }
        //
        //       WHY for-each here? We only need values, not indices!
        //       No need for i, no need for temperatures[i], just temp directly!
        //
        //       SCHRITT 3: Berechne average: totalTemp / temperatures.length
        //
        //       SCHRITT 4: Zeige an Ergebnis: "Average Temperatur: " + avgTemp + " °C"
        //
        //       MUSTER:
        //         double totalTemp = 0.0;
        //         for (double temp : temperatures) {
        //             totalTemp += temp;
        //         }
        //         double avgTemp = totalTemp / temperatures.length;
        //         System.out.println("Average Temperatur: " + avgTemp + " °C");















        // ===================================================================
        // ABSCHNITT 4: CALCULATE AVERAGE RADIATION (Using STANDARD FOR)
        // ===================================================================
        // Deine Aufgabe: Berechne average radiation using STANDARD For-Schleife
        // Compare this with the for-each approach above!

        System.out.println("[SOL 138] Calculating average radiation...");

        // ZU ERLEDIGEN: [Übung 2.5] Berechne average radiation using STANDARD For-Schleife
        //       HINWEIS: Same accumulator pattern, but use standard For-Schleife
        //       HINWEIS: Schleife von i = 0 to i < radiationLevels.length
        //       HINWEIS: totalRad += radiationLevels[i];
        //       HINWEIS: Zeige an Format: "Average radiation: " + avgRad
        //
        //       MUSTER:
        //         double totalRad = 0.0;
        //         for (int i = 0; i < radiationLevels.length; i++) {
        //             totalRad += radiationLevels[i];
        //         }
        //         double avgRad = totalRad / radiationLevels.length;
        //         System.out.println("Average radiation: " + avgRad);
        //
        //       REFLECTION: Could you use for-each here too? Yes! Both work for averages.
        //                   Standard for shown here for comparison.















        System.out.println();

        // ===================================================================
        // ABSCHNITT 5: FIND SOL WITH HIGHEST COMBINED READING
        // ===================================================================
        // Deine Aufgabe: Finde which Sol had highest temperature + radiation combined
        // This REQUIRES standard For-Schleife (need index for Sol number!)

        // ZU ERLEDIGEN: [Übung 2.6] Finde Sol with highest combined sensor Messwert
        //       SCHRITT 1: Berechne first combined value as starting point
        //         double maxCombined = temperatures[0] + radiationLevels[0];
        //         int maxSolIndex = 0;
        //
        //       SCHRITT 2: Schleife von i = 1 to i < temperatures.length
        //
        //       SCHRITT 3: Berechne current combined value
        //         double currentCombined = temperatures[i] + radiationLevels[i];
        //
        //       SCHRITT 4: If currentCombined > maxCombined, update both variables
        //         maxCombined = currentCombined;
        //         maxSolIndex = i;
        //
        //       SCHRITT 5: After loop, display Ergebniss
        //         Sol number = 138 + maxSolIndex
        //
        //       WHY can't use for-each? We need index to determine Sol number!
        //       This zeigt parallel array synchronization: same i for both arrays!
        //
        //       MUSTER:
        //         double maxCombined = temperatures[0] + radiationLevels[0];
        //         int maxSolIndex = 0;
        //
        //         for (int i = 1; i < temperatures.length; i++) {
        //             double currentCombined = temperatures[i] + radiationLevels[i];
        //             if (currentCombined > maxCombined) {
        //                 maxCombined = currentCombined;
        //                 maxSolIndex = i;
        //             }
        //         }
        //
        //         System.out.println("Sol with highest combined Messwert: Sol " + (138 + maxSolIndex));
        //         System.out.println("  Temperatur: " + temperatures[maxSolIndex] + " °C");
        //         System.out.println("  Radiation: " + radiationLevels[maxSolIndex]);
        //         System.out.println("  Combined value: " + maxCombined);
































        System.out.println();

        // ===================================================================
        // ABSCHNITT 6: COUNT SOLS EXCEEDING THRESHOLDS
        // ===================================================================
        // Deine Aufgabe: Zähle how many Sols BOTH sensors exceeded safety thresholds
        // Temperature > -40°C AND Radiation > 0.30

        // ZU ERLEDIGEN: [Übung 2.7] Zähle Sols where BOTH thresholds exceeded
        //       SCHRITT 1: Deklariere counter variable: int highReadingZähle = 0;
        //
        //       SCHRITT 2: Loop through arrays (use standard for - need parallel access)
        //
        //       SCHRITT 3: Check if BOTH conditions wahr (use &&)
        //         if (temperatures[i] > -40.0 && radiationLevels[i] > 0.30)
        //
        //       SCHRITT 4: If wahr, increment counter
        //
        //       SCHRITT 5: Zeige an count after loop
        //
        //       WHY standard for? Need to check SAME index in both arrays!
        //       This is parallel array synchronization in action!
        //
        //       MUSTER:
        //         int highReadingZähle = 0;
        //         for (int i = 0; i < temperatures.length; i++) {
        //             if (temperatures[i] > -40.0 && radiationLevels[i] > 0.30) {
        //                 highReadingCount++;
        //             }
        //         }
        //         System.out.println("Sols exceeding safety thresholds: " + highReadingCount);



















        // ===================================================================
        // ABSCHNITT 7: MISSION SUMMARY
        // ===================================================================

        System.out.println("================================================");
        System.out.println("[SOL 144] MISSIONSSTATUS: Parallel sensor Analyse vollständig");
    }
}

/*
 * ERWARTETE AUSGABE (when all TODOs are completed):
 * ================================================
 * [SOL 138] PARALLELSENSOR ANALYSIS - Sol 138-144
 * ================================================
 * [SOL 138] Initialisiered dual sensor arrays:
 *   Temperature Messwerte: 7 Sols
 *   Radiation Messwerte: 7 Sols
 *
 * [SOL 138] Calculating average temperature...
 * Average Temperatur: -41.0 °C
 * [SOL 138] Calculating average radiation...
 * Average radiation: 0.29
 *
 * Sol with highest combined Messwert: Sol 144
 *   Temperatur: -36.0 °C
 *   Radiation: 0.38
 *   Combined value: -35.62
 *
 * Sols exceeding safety thresholds: 3
 * ================================================
 * [SOL 144] MISSIONSSTATUS: Parallel sensor Analyse vollständig
 *
 *
 * REFLEXIONSFRAGEN:
 * =====================
 * Nach Abschluss hiervon exercise, think about these questions:
 *
 * 1. When would you choose a For-Each-Schleife over a standard For-Schleife?
 *    Give two Beispiels from this exercise where each was appropriate.
 *
 * 2. How do parallele Arrays maintain synchronization between related data?
 *    What would happen if one array had 7 elements and the other had 8?
 *
 * 3. Why can't you use a For-Each-Schleife when du brauchst to know the Sol number?
 *    What information does for-each "hide" from you?
 *
 * 4. In Übung 2.6, why did we use temperatures[i] + radiationLevels[i]
 *    with the SAME index 'i' for both arrays? What does this represent?
 *
 * 5. Compare the For-Each-Schleife (Übung 2.4) with the standard For-Schleife
 *    (Übung 2.5). Which is easier to read? When would you prefer each?
 *
 * 6. Could you solve Übung 2.7 (counting thresholds) with For-Each-Schleifes?
 *    Why or why not? Try to explain the limitation.
 */
