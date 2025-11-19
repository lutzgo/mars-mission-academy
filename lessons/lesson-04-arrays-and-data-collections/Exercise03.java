/**
 * Übung 3: Search and Filter Mission Data
 *
 * FORTSCHRITT: This is Übung 3 of 4. Vervollständige dies nach Exercise02.java.
 *              Nach Abschluss hiervon, weiter zu Exercise04_Extension.java.
 *
 * Missions-Kontext: Extended mission phase Sol 145-164 generated a large dataset
 * requiring comprehensive Analyse. Your task is to search for anomalies, count
 * threshold crossings, identify patterns, and generate diagnostic reports
 * integrating all programming skills learned so far.
 *
 * Lernfokus:
 * - Integration of arrays (Lesson 4) with conditionals (Lesson 2) and loops (Lesson 3)
 * - Linear search patterns with Boolean-Flags
 * - Filtering data based on multiple criteria
 * - Multiple accumulator variables
 * - Complex conditional logic within Array-Durchlauf
 *
 * Geschätzte Zeit: 45-60 Minuten
 *
 * ===================================================================
 * INTEGRATION EXERCISE - COMBINING ALL LESSONS!
 * ===================================================================
 * This exercise explicitly kombiniert concepts from:
 *
 * LESSON 1 (Variables): Multiple accumulators, Boolean-Flags
 * LESSON 2 (Conditionals): Threshold checks, multi-criteria filtering (&&, ||)
 * LESSON 3 (Loops): Array traversal, accumulator pattern, nested logic
 * LESSON 4 (Arrays): Collection verarbeite, indexed access, search operations
 *
 * You'll implement complex logic by combining these fundamental concepts!
 * ===================================================================
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise03 {

    /**
     * Hauptmethode - Search and filter extended Missionsdaten.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSIONS-HEADER AND DATA INITIALIZATION
        // ===================================================================

        System.out.println("[SOL 145] EXTENDED MISSION DATA ANALYSIS - Sol 145-164");
        System.out.println("================================================");

        // Extended dataset: 20 Sols of Sensorwerte
        double[] sensorReadings = {
            -55.2, -42.1, -48.7, -39.3, -44.5,
            -41.2, -36.8, -50.1, -43.6, -38.9,
            -46.3, -40.7, -52.4, -37.5, -45.8,
            -42.9, -49.2, -41.5, -44.1, -39.8
        };

        System.out.println("[SOL 145] Verarbeite " + sensorReadings.length + " Sols of Sensordaten...");
        System.out.println();

        // ===================================================================
        // ABSCHNITT 2: COUNT READINGS ABOVE HIGH THRESHOLD
        // ===================================================================
        // Deine Aufgabe: Zähle how many Messwerte exceeded -35°C (high temperature)
        // This kombiniert arrays (Lesson 4) with conditionals (Lesson 2)

        // ZU ERLEDIGEN: [Übung 3.1] Zähle Messwerte above -35°C
        //       SCHRITT 1: Deklariere counter variable: int highTempZähle = 0;
        //
        //       SCHRITT 2: Loop through sensorReadings array
        //         for (int i = 0; i < sensorReadings.length; i++)
        //
        //       SCHRITT 3: Check if Messwert exceeds -35°C
        //         if (sensorReadings[i] > -35.0)
        //
        //       SCHRITT 4: If wahr, increment counter: highTempCount++;
        //
        //       SCHRITT 5: After loop, display Ergebniss
        //         System.out.println("Readings above -35°C: " + highTempCount);
        //         Berechne and display percentage: (count / total) * 100
        //
        //       Dies demonstriert: ARRAYS + CONDITIONALS integration!



















        // ===================================================================
        // ABSCHNITT 3: COUNT READINGS BELOW LOW THRESHOLD
        // ===================================================================
        // Deine Aufgabe: Zähle how many Messwerte were below -50°C (extreme cold)

        // ZU ERLEDIGEN: [Übung 3.2] Zähle Messwerte below -50°C
        //       HINWEIS: Similar pattern to above, but check if Messwert < -50.0
        //       HINWEIS: Zeige an Format: "Readings below -50°C: X (Y%)"
        //       HINWEIS: Percentage = (extremeColdZähle / sensorReadings.length) * 100



















        // ===================================================================
        // ABSCHNITT 4: LINEAR SEARCH FOR CRITICAL READING
        // ===================================================================
        // Deine Aufgabe: Finde the FIRST Sol where Messwert exceeded -33°C
        // Dies verwendet the LINEAR SEARCH pattern with Boolean-Flag

        // ZU ERLEDIGEN: [Übung 3.3] Finde first occurrence of Messwert > -33°C
        //       SCHRITT 1: Deklariere Boolean-Flag and index tracker
        //         boolean found = falsch;
        //         int foundIndex = -1;  // -1 means "not found"
        //
        //       SCHRITT 2: Loop through array
        //
        //       SCHRITT 3: Check if sensorReadings[i] > -33.0
        //
        //       SCHRITT 4: If wahr:
        //         - Set found = wahr
        //         - Set foundIndex = i
        //         - BREAK out of loop (no need to keep searching!)
        //
        //       SCHRITT 5: After loop, check found flag
        //         if (found) {
        //             System.out.println("First critical Messwert at Sol " + (145 + foundIndex));
        //             System.out.println("  Reading: " + sensorReadings[foundIndex] + " °C");
        //         } else {
        //             System.out.println("No critical Messwerte found");
        //         }
        //
        //       WHY Boolean-Flag? Need to distinguish "found" vs "not found"!
        //       WHY break? Efficiency - stop as soon as first occurrence found!
        //
        //       Dies demonstriert: LINEAR SEARCH pattern!
        //
        //       MUSTER:
        //         boolean found = falsch;
        //         int foundIndex = -1;
        //
        //         for (int i = 0; i < sensorReadings.length; i++) {
        //             if (sensorReadings[i] > -33.0) {
        //                 found = wahr;
        //                 foundIndex = i;
        //                 break;
        //             }
        //         }
        //
        //         if (found) {
        //             System.out.println("First critical Messwert at Sol " + (145 + foundIndex));
        //             System.out.println("  Reading: " + sensorReadings[foundIndex] + " °C");
        //         } else {
        //             System.out.println("No critical Messwerte found");
        //         }
        //
        //       Integration: ARRAYS + CONDITIONALS + BOOLEAN FLAGS (Lesson 1)!





































        System.out.println();

        // ===================================================================
        // ABSCHNITT 5: FILTERED AVERAGE CALCULATION
        // ===================================================================
        // Deine Aufgabe: Berechne average of ONLY Messwerte between -45°C and -40°C
        // This is a FILTERED accumulator - kombiniert conditionals with averaging!

        // ZU ERLEDIGEN: [Übung 3.4] Berechne average of filtered Messwerte
        //       SCHRITT 1: Deklariere two variables:
        //         double filteredSum = 0.0;
        //         int filteredZähle = 0;
        //
        //       WHY two variables? We need BOTH sum and count for filtered average!
        //       Can't use sensorReadings.length because we're filtering!
        //
        //       SCHRITT 2: Loop through array
        //
        //       SCHRITT 3: Check if Messwert is in range
        //         if (sensorReadings[i] >= -45.0 && sensorReadings[i] <= -40.0)
        //
        //       SCHRITT 4: If in range:
        //         - Add to filteredSum
        //         - Increment filteredCount
        //
        //       SCHRITT 5: After loop, calculate and display average
        //         if (filteredZähle > 0) {
        //             double filteredAvg = filteredSum / filteredCount;
        //             System.out.println("Average of filtered Messwerte (-45 to -40): " + filteredAvg);
        //             System.out.println("  (Based on " + filteredZähle + " Messwerte)");
        //         } else {
        //             System.out.println("No Messwerte in filtered range");
        //         }
        //
        //       WHY check filteredZähle > 0? Avoid division by zero!
        //
        //       Integration: ARRAYS + CONDITIONALS + ACCUMULATOR PATTERN (Lesson 3)!
        //
        //       MUSTER:
        //         double filteredSum = 0.0;
        //         int filteredZähle = 0;
        //
        //         for (int i = 0; i < sensorReadings.length; i++) {
        //             if (sensorReadings[i] >= -45.0 && sensorReadings[i] <= -40.0) {
        //                 filteredSum += sensorReadings[i];
        //                 filteredCount++;
        //             }
        //         }
        //
        //         if (filteredZähle > 0) {
        //             double filteredAvg = filteredSum / filteredCount;
        //             System.out.println("Average of filtered Messwerte (-45 to -40): " + filteredAvg + " °C");
        //             System.out.println("  (Based on " + filteredZähle + " Messwerte)");
        //         }












































        // ===================================================================
        // ABSCHNITT 6: MULTI-CRITERIA ANALYSIS
        // ===================================================================
        // Deine Aufgabe: Finde Messwerte that meet MULTIPLE criteria
        // Criteria: Temperature < -48°C AND position in first half of dataset

        // ZU ERLEDIGEN: [Übung 3.5] Multi-criteria filtering
        //       SCHRITT 1: Deklariere counter: int multiCriteriaZähle = 0;
        //
        //       SCHRITT 2: Loop through array
        //
        //       SCHRITT 3: Check BOTH conditions using &&
        //         Condition 1: sensorReadings[i] < -48.0
        //         Condition 2: i < sensorReadings.length / 2  (first half)
        //
        //       SCHRITT 4: If both wahr, increment counter
        //
        //       SCHRITT 5: Zeige an count
        //
        //       Integration: ARRAYS + MULTI-CRITERIA CONDITIONALS (Lesson 2)!
        //       Shows how to combine position (index) with value criteria!
        //
        //       MUSTER:
        //         int multiCriteriaZähle = 0;
        //
        //         for (int i = 0; i < sensorReadings.length; i++) {
        //             if (sensorReadings[i] < -48.0 && i < sensorReadings.length / 2) {
        //                 multiCriteriaCount++;
        //             }
        //         }
        //
        //         System.out.println("Multi-criteria matches (< -48°C AND first half): " +
        //                            multiCriteriaZähle + " Sols");






















        // ===================================================================
        // ABSCHNITT 7: COMPREHENSIVE DIAGNOSTIC REPORT
        // ===================================================================
        // Deine Aufgabe: Generate final mission report with all statistics

        // ZU ERLEDIGEN: [Übung 3.6] Zeige an comprehensive report
        //       Zeige an separator line and summary header
        //       Format all your calculated statistics in organized output
        //
        //       Expected Format:
        //         ================================================
        //         [SOL 164] DIAGNOSTIC REPORT:
        //         Total Messwerte processed: 20
        //         Readings above -35°C: X (Y%)
        //         Readings below -50°C: X (Y%)
        //         First critical Messwert: Sol XXX
        //         Average of filtered Messwerte (-45 to -40): X.X °C
        //         Multi-criteria matches: X Sols
        //         ================================================
        //
        //       Dies demonstriert professional output formatting!
        //       Combines all Ergebniss into coherent mission report!
        //
        //       HINWEIS: Use variables you calculated in previous sections
        //       HINWEIS: You've already done the hard work - just format output!
























        System.out.println("[SOL 164] MISSIONSSTATUS: Extended Analyse vollständig");
    }
}

/*
 * ERWARTETE AUSGABE (when all TODOs are completed):
 * ================================================
 * [SOL 145] EXTENDED MISSION DATA ANALYSIS - Sol 145-164
 * ================================================
 * [SOL 145] Verarbeite 20 Sols of Sensordaten...
 *
 * Readings above -35°C: 0 (0%)
 * Readings below -50°C: 3 (15%)
 * First critical Messwert at Sol 151
 *   Reading: -36.8 °C
 *
 * Average of filtered Messwerte (-45 to -40): -42.6 °C
 *   (Based on 9 Messwerte)
 * Multi-criteria matches (< -48°C AND first half): 4 Sols
 * ================================================
 * [SOL 164] DIAGNOSTIC REPORT:
 * Total Messwerte processed: 20
 * Readings above -35°C: 0 (0%)
 * Readings below -50°C: 3 (15%)
 * First critical Messwert: Sol 151
 * Average of filtered Messwerte (-45 to -40): -42.6 °C
 * Multi-criteria matches: 4 Sols
 * ================================================
 * [SOL 164] MISSIONSSTATUS: Extended Analyse vollständig
 *
 *
 * REFLEXIONSFRAGEN:
 * =====================
 * Nach Abschluss hiervon exercise, think about these questions:
 *
 * 1. How did you integrate conditionals with Array-Durchlauf in this exercise?
 *    Give three specific Beispiels from your code.
 *
 * 2. Explain your linear search strategy - why use a Boolean-Flag?
 *    What would happen if you forgot the break statement?
 *
 * 3. How is a filtered average verschieden von a regular average?
 *    Why do du brauchst separate sum and count variables for filtered averaging?
 *
 * 4. Why is it important to initialize accumulators before the loop?
 *    What would happen if you declared them inside the loop?
 *
 * 5. In the multi-criteria Analyse, you checked both value AND position.
 *    Can you think of other Szenarien where checking array index is useful?
 *
 * 6. This exercise combined Lessons 1-4. Identify where you used:
 *    - Variables (Lesson 1)
 *    - Conditionals (Lesson 2)
 *    - Loops (Lesson 3)
 *    - Arrays (Lesson 4)
 *
 * 7. Could you solve any of these tasks with For-Each-Schleifes instead?
 *    Why or why not? When would for-each be inappropriate?
 */
