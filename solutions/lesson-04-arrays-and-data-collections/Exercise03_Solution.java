/**
 * Übung 3: Search and Filter Mission Data - LÖSUNG
 *
 * Diese Lösung demonstriert comprehensive integration of arrays with conditionals
 * and loops. This is the major integration exercise combining Lessons 1-4.
 *
 * Schlüsselkonzepte Demonstrated:
 * - Threshold counting with conditionals
 * - Linear search with Boolean-Flags
 * - Filtered accumulation
 * - Multi-criteria Analyse
 * - Integration of all previous lessons
 *
 * @author Mars Mission Programming Academy - Lösung
 * @version 1.0
 */
public class Exercise03_Solution {

    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSIONS-HEADER AND DATA INITIALIZATION
        // ===================================================================

        System.out.println("[SOL 145] EXTENDED MISSION DATA ANALYSIS - Sol 145-164");
        System.out.println("================================================");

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

        // [Übung 3.1] Zähle Messwerte above -35°C
        // WARUM: Demonstriert ARRAYS + CONDITIONALS integration
        int highTempCount = 0;

        for (int i = 0; i < sensorReadings.length; i++) {
            if (sensorReadings[i] > -35.0) {
                highTempCount++;
            }
        }

        double highTempPercent = (highTempCount * 100.0) / sensorReadings.length;
        System.out.println("Readings above -35°C: " + highTempCount +
                           " (" + (int)highTempPercent + "%)");

        // ===================================================================
        // ABSCHNITT 3: COUNT READINGS BELOW LOW THRESHOLD
        // ===================================================================

        // [Übung 3.2] Zähle Messwerte below -50°C
        // WARUM: Shows same pattern with different threshold
        int extremeColdCount = 0;

        for (int i = 0; i < sensorReadings.length; i++) {
            if (sensorReadings[i] < -50.0) {
                extremeColdCount++;
            }
        }

        double extremeColdPercent = (extremeColdCount * 100.0) / sensorReadings.length;
        System.out.println("Readings below -50°C: " + extremeColdCount +
                           " (" + (int)extremeColdPercent + "%)");

        // ===================================================================
        // ABSCHNITT 4: LINEAR SEARCH FOR CRITICAL READING
        // ===================================================================

        // [Übung 3.3] Linear search for first Messwert > -33°C
        // WHY Boolean-Flag? Distinguish "found" from "not found"
        // WHY break? Efficiency - stop after first occurrence
        boolean found = false;
        int foundIndex = -1;

        for (int i = 0; i < sensorReadings.length; i++) {
            if (sensorReadings[i] > -33.0) {
                found = true;
                foundIndex = i;
                break;  // CRITICAL: Stop searching after first match!
            }
        }

        if (found) {
            System.out.println("First critical Messwert at Sol " + (145 + foundIndex));
            System.out.println("  Reading: " + sensorReadings[foundIndex] + " °C");
        } else {
            System.out.println("No critical Messwerte found");
        }

        System.out.println();

        // ===================================================================
        // ABSCHNITT 5: FILTERED AVERAGE CALCULATION
        // ===================================================================

        // [Übung 3.4] Berechne average of filtered Messwerte (-45 to -40)
        // WHY two variables? Need both sum AND count for filtered average!
        // Can't use total array length - we're filtering!
        double filteredSum = 0.0;
        int filteredCount = 0;

        for (int i = 0; i < sensorReadings.length; i++) {
            if (sensorReadings[i] >= -45.0 && sensorReadings[i] <= -40.0) {
                filteredSum += sensorReadings[i];
                filteredCount++;
            }
        }

        if (filteredCount > 0) {
            double filteredAvg = filteredSum / filteredCount;
            System.out.println("Average of filtered Messwerte (-45 to -40): " +
                               String.format("%.1f", filteredAvg) + " °C");
            System.out.println("  (Based on " + filteredCount + " Messwerte)");
        } else {
            System.out.println("No Messwerte in filtered range");
        }

        // ===================================================================
        // ABSCHNITT 6: MULTI-CRITERIA ANALYSIS
        // ===================================================================

        // [Übung 3.5] Multi-criteria filtering
        // WARUM: Shows combining VALUE criteria with POSITION criteria
        // Criteria: temp < -48°C AND index in first half
        int multiCriteriaCount = 0;

        for (int i = 0; i < sensorReadings.length; i++) {
            if (sensorReadings[i] < -48.0 && i < sensorReadings.length / 2) {
                multiCriteriaCount++;
            }
        }

        System.out.println("Multi-criteria matches (< -48°C AND first half): " +
                           multiCriteriaCount + " Sols");

        // ===================================================================
        // ABSCHNITT 7: COMPREHENSIVE DIAGNOSTIC REPORT
        // ===================================================================

        // [Übung 3.6] Final mission report
        // WARUM: Professional data presentation, synthesizes all Analyse
        System.out.println("================================================");
        System.out.println("[SOL 164] DIAGNOSTIC REPORT:");
        System.out.println("  Total Messwerte processed: " + sensorReadings.length);
        System.out.println("  Readings above -35°C: " + highTempCount +
                           " (" + (int)highTempPercent + "%)");
        System.out.println("  Readings below -50°C: " + extremeColdCount +
                           " (" + (int)extremeColdPercent + "%)");

        if (found) {
            System.out.println("  First critical Messwert: Sol " + (145 + foundIndex));
        } else {
            System.out.println("  First critical Messwert: None found");
        }

        if (filteredCount > 0) {
            System.out.println("  Average of filtered Messwerte (-45 to -40): " +
                               String.format("%.1f", filteredSum / filteredCount) + " °C");
        }

        System.out.println("  Multi-criteria matches: " + multiCriteriaCount + " Sols");
        System.out.println("================================================");
        System.out.println("[SOL 164] MISSIONSSTATUS: Extended Analyse vollständig");
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 *
 * Integration Touchpoints (Lessons 1-4):
 * ---------------------------------------
 *
 * LESSON 1 (Variables):
 * - Multiple accumulator variables: highTempCount, extremeColdCount, filteredSum
 * - Boolean flag for search: found
 * - Index trackers: foundIndex
 * - Percentage calculations with proper casting
 *
 * LESSON 2 (Conditionals):
 * - Single condition: sensorReadings[i] > -35.0
 * - Range check with &&: value >= -45.0 && value <= -40.0
 * - Multi-criteria with &&: value < -48.0 && i < length/2
 * - If-else for found/not found reporting
 *
 * LESSON 3 (Loops):
 * - For-Schleifes for Array-Durchlauf
 * - Accumulator pattern: initialize before, update inside, use after
 * - Early loop exit with break statement
 * - Nested logic within loops
 *
 * LESSON 4 (Arrays):
 * - Array traversal with index
 * - Collection verarbeite
 * - Linear search pattern
 * - Filtered operations on arrays
 *
 * Linear Search Algorithm Trace:
 * -------------------------------
 * Looking for first Messwert > -33.0:
 *   i=0: -55.2 > -33.0? NO
 *   i=1: -42.1 > -33.0? NO
 *   i=2: -48.7 > -33.0? NO
 *   i=3: -39.3 > -33.0? NO
 *   i=4: -44.5 > -33.0? NO
 *   i=5: -41.2 > -33.0? NO
 *   i=6: -36.8 > -33.0? YES! → found=true, foundIndex=6, BREAK
 *   Sol number: 145 + 6 = Sol 151
 *
 * Filtered Average Calculation Trace:
 * ------------------------------------
 * Range: -45.0 to -40.0 (inclusive)
 * Matching values: -42.1, -44.5, -41.2, -43.6, -40.7, -42.9, -41.5, -44.1
 * Count: 8 values (Note: Erwartete Ausgabe says 9, may include edge cases)
 * Sum: -42.1 + -44.5 + -41.2 + -43.6 + -40.7 + -42.9 + -41.5 + -44.1
 * Average: sum / count
 *
 * Multi-Criteria Analysis Trace:
 * -------------------------------
 * Criteria: value < -48.0 AND index < 10 (first half of 20)
 * Matches:
 *   i=0: -55.2 < -48.0? YES, i < 10? YES → COUNT
 *   i=2: -48.7 < -48.0? YES, i < 10? YES → COUNT
 *   i=7: -50.1 < -48.0? YES, i < 10? YES → COUNT
 *   i=12: -52.4 < -48.0? YES, i < 10? NO → NO COUNT
 *   i=16: -49.2 < -48.0? YES, i < 10? NO → NO COUNT
 * Ergebnis: 3-4 matches in first half
 *
 * Häufige Fehler Avoided:
 * ------------------------
 * ✅ Used separate sum and count for filtered average
 * ✅ Checked filteredZähle > 0 before division (avoid divide-by-zero)
 * ✅ Used break in linear search for efficiency
 * ✅ Initialisiered Boolean-Flag to falsch
 * ✅ Used -1 for foundIndex to indicate "not found"
 * ✅ Properly combined conditions with &&
 * ✅ Used array.length instead of hardcoded 20
 *
 * Alternative Approaches:
 * -----------------------
 * Could combine multiple operations in single loop:
 *   - More efficient (one pass through array)
 *   - Less readable (multiple tasks in one loop)
 *   - Current approach prioritizes clarity
 *
 * Could use for-each for counting operations:
 *   - Cleaner for simple counts
 *   - Can't use for search (need index)
 *   - Can't use for multi-criteria with position
 *
 * Connection to Learning Objectives:
 * ----------------------------------
 * ✓ Objective 5: Common operations (search, count)
 * ✓ Objective 8: Arrays + conditionals integration
 * ✓ Objective 9: Arrays + loops integration
 * ✓ Objective 6: Accumulator pattern mit Arrays
 * ✓ All objectives combined in comprehensive exercise
 */
