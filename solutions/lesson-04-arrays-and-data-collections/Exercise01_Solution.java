/**
 * Übung 1: Week-Long Temperature Log - LÖSUNG
 *
 * Diese Lösung demonstriert one correct approach to implementing basic array
 * operations. Your Lösung may vary slightly in variable names or formatting
 * while still being completely correct.
 *
 * Schlüsselkonzepte Demonstrated:
 * - Array literal initialization
 * - Array traversal with For-Schleife
 * - array.length property usage (no parentheses)
 * - Finding minimum and maximum values
 * - Calculating average with accumulator pattern
 * - Null-basierte Indizierung
 *
 * @author Mars Mission Programming Academy - Lösung
 * @version 1.0
 */
public class Exercise01_Solution {

    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSIONS-HEADER
        // ===================================================================

        System.out.println("[SOL 131] TEMPERATURANALYSE - Week of Sol 131-137");
        System.out.println("================================================");

        // ===================================================================
        // ABSCHNITT 2: ARRAY INITIALIZATION
        // ===================================================================

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        System.out.println("[SOL 131] Verarbeite " + temperatures.length + " Tage of Temperaturdaten...");
        System.out.println();

        // ===================================================================
        // ABSCHNITT 3: DISPLAY ALL TEMPERATURES
        // ===================================================================

        System.out.println("[SOL 131] Daily Temperatures:");

        // [Übung 1.1] Zeige an all temperatures using For-Schleife
        // WARUM: Standard For-Schleife gives us index (i) um zu berechnen Sol number
        // Sol number = 131 + i because Sol 131 is at index 0
        for (int i = 0; i < temperatures.length; i++) {
            System.out.println("[SOL " + (131 + i) + "] Temperatur: " + temperatures[i] + " °C");
        }

        System.out.println();

        // ===================================================================
        // ABSCHNITT 4: FIND COLDEST TEMPERATURE
        // ===================================================================

        // [Übung 1.2] Finde coldest temperature
        // WHY initialize to temperatures[0]? Ensures coldest is an actual array value
        // COMMON MISTAKE: Initializing to 0 wouldn't work - all Mars temps are negative!
        double coldestTemp = temperatures[0];

        // WHY start at i = 1? Already checked index 0 as starting point
        for (int i = 1; i < temperatures.length; i++) {
            if (temperatures[i] < coldestTemp) {
                coldestTemp = temperatures[i];
            }
        }

        // [Übung 1.3] Zeige an coldest temperature
        System.out.println("Coldest Temperatur: " + coldestTemp + " °C");

        // ===================================================================
        // ABSCHNITT 5: FIND WARMEST TEMPERATURE
        // ===================================================================

        // [Übung 1.4] Finde warmest temperature
        // WARUM: Same pattern as coldest, but use > instead of <
        // Dies demonstriert the flexibility of min/max pattern
        double warmestTemp = temperatures[0];

        for (int i = 1; i < temperatures.length; i++) {
            if (temperatures[i] > warmestTemp) {
                warmestTemp = temperatures[i];
            }
        }

        // [Übung 1.5] Zeige an warmest temperature
        System.out.println("Warmest Temperatur: " + warmestTemp + " °C");

        // ===================================================================
        // ABSCHNITT 6: CALCULATE AVERAGE TEMPERATURE
        // ===================================================================

        // [Übung 1.6] Berechne average temperature
        // WARUM: This reuses the ACCUMULATOR PATTERN from Lesson 3!
        // Pattern: Initialisiere → Accumulate in Loop → Use After Loop
        double totalTemperature = 0.0;

        for (int i = 0; i < temperatures.length; i++) {
            totalTemperature += temperatures[i];
        }

        // WHY divide by temperatures.length? That's the count of values!
        // WHY use .length not .length()? Arrays use property, Strings use method!
        double averageTemp = totalTemperature / temperatures.length;

        // [Übung 1.7] Zeige an average temperature
        // Using String.format for cleaner decimal display (1 decimal place)
        System.out.println("Average Temperatur: " + String.format("%.1f", averageTemp) + " °C");

        // ===================================================================
        // ABSCHNITT 7: MISSION SUMMARY
        // ===================================================================

        System.out.println("================================================");
        System.out.println("[SOL 137] MISSIONSSTATUS: Temperature Analyse vollständig");
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 *
 * Algorithm Traces:
 * -----------------
 *
 * Finding Coldest Temperatur:
 * 1. coldestTemp = temperatures[0] = -42.5 (start)
 * 2. Check temperatures[1] = -38.7 → NOT < -42.5 → no change
 * 3. Check temperatures[2] = -45.2 → IS < -42.5 → coldestTemp = -45.2
 * 4. Check temperatures[3] = -40.1 → NOT < -45.2 → no change
 * 5. Check temperatures[4] = -43.8 → NOT < -45.2 → no change
 * 6. Check temperatures[5] = -39.5 → NOT < -45.2 → no change
 * 7. Check temperatures[6] = -41.2 → NOT < -45.2 → no change
 * Final: coldestTemp = -45.2 ✓
 *
 * Calculating Average:
 * 1. totalTemperature = 0.0 (start)
 * 2. Add temperatures[0]: 0.0 + (-42.5) = -42.5
 * 3. Add temperatures[1]: -42.5 + (-38.7) = -81.2
 * 4. Add temperatures[2]: -81.2 + (-45.2) = -126.4
 * 5. Add temperatures[3]: -126.4 + (-40.1) = -166.5
 * 6. Add temperatures[4]: -166.5 + (-43.8) = -210.3
 * 7. Add temperatures[5]: -210.3 + (-39.5) = -249.8
 * 8. Add temperatures[6]: -249.8 + (-41.2) = -291.0
 * Average: -291.0 / 7 = -41.57... ≈ -41.6 °C ✓
 *
 * Häufige Fehler Avoided:
 * ------------------------
 * ✅ Used i < temperatures.length (NOT i <= temperatures.length)
 *    - i <= would cause ArrayIndexOutOfBoundsException at temperatures[7]
 *
 * ✅ Initialisiered min/max to temperatures[0] (NOT to 0)
 *    - Initializing to 0 would fail for all-negative data
 *    - Starting with erstes Element guarantees a valid comparison
 *
 * ✅ Used .length without parentheses (NOT .length())
 *    - Arrays use property: temperatures.length
 *    - Strings use method: mission.length()
 *
 * ✅ Started min/max loops at i = 1 (already checked index 0)
 *    - Slight optimization, avoids redundant comparison
 *
 * ✅ Used temperatures.length instead of hardcoded 7
 *    - More flexible - works if array size changes
 *    - Demonstriert proper array programming
 *
 * Integration with Previous Lessons:
 * ----------------------------------
 * LESSON 1 (Variables):
 *   - Multiple variables: coldestTemp, warmestTemp, totalTemperature
 *   - Proper data types: double for temperatures, int for index
 *
 * LESSON 2 (Conditionals):
 *   - Comparison operators: < for coldest, > for warmest
 *   - If-Anweisungs to update min/max values
 *
 * LESSON 3 (Loops):
 *   - For-Schleifes for Array-Durchlauf
 *   - Accumulator pattern for calculating average
 *   - Schleifenkontrolle: initialization, condition, increment
 *
 * LESSON 4 (Arrays):
 *   - Array declaration and initialization
 *   - Index-based access: temperatures[i]
 *   - array.length property
 *   - Null-basierte Indizierung
 *
 * Alternative Approaches:
 * -----------------------
 * Could use For-Each-Schleife for average calculation:
 *   for (double temp : temperatures) {
 *       totalTemperature += temp;
 *   }
 * This is cleaner when index not needed!
 *
 * Could track index of min/max for more detailed reporting:
 *   int coldestIndex = 0;
 *   // Then report: "Coldest on Sol " + (131 + coldestIndex)
 *
 * Why This Lösung Works:
 * ------------------------
 * 1. Follows established patterns from previous lessons
 * 2. Uses proper array syntax and conventions
 * 3. Avoids all common array pitfalls
 * 4. Produces correct output matching expected format
 * 5. Code is readable and well-structured
 *
 * Connection to Learning Objectives:
 * ----------------------------------
 * ✓ Objective 1: Array declaration and initialization (literal form)
 * ✓ Objective 2: Element access with proper bounds checking
 * ✓ Objective 3: Array traversal with standard For-Schleife
 * ✓ Objective 4: Correct use of array.length property
 * ✓ Objective 5: Common operations (min, max, average)
 * ✓ Objective 6: Accumulator pattern applied to arrays
 * ✓ Objective 10: Avoided common pitfalls (bounds, .length, initialization)
 */
