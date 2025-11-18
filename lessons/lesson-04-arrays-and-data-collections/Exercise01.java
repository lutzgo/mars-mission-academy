/**
 * Übung 1: Week-Long Temperature Log
 *
 * FORTSCHRITT: This is Übung 1 of 4. Vervollständige zuerst diese Übung.
 *              Nach Abschluss hiervon, weiter zu Exercise02.java.
 *
 * Missions-Kontext: As a Mars Missionsdaten analyst, du brauchst to process a Woche
 * of temperature Messwerte from Sol 131-137. The rover's primary temperature
 * sensor has collected daily Messwerte that must be analyzed to identify
 * temperature trends, extreme values, and average conditions.
 *
 * Lernfokus:
 * - Array declaration and initialization (literal initializer provided)
 * - Accessing individual elements by index
 * - Using array.length property correctly (NO parentheses!)
 * - Basic Array-Durchlauf with standard For-Schleife
 * - Simple accumulator patterns mit Arrays
 *
 * Geschätzte Zeit: 30-40 Minuten
 *
 * ===================================================================
 * CRITICAL ARRAY CONCEPTS:
 * ===================================================================
 * 1. ZERO-BASED INDEXING: Erstes Element is at index 0, not 1!
 *    - For 7 elements: valid indices are 0, 1, 2, 3, 4, 5, 6
 *    - Index 7 would cause ArrayIndexOutOfBoundsException!
 *
 * 2. ARRAY.LENGTH PROPERTY: Use .length WITHOUT parentheses
 *    - Arrays: temperatures.length (NO parentheses)
 *    - Strings: mission.length() (WITH parentheses)
 *    - Don't mix them up!
 *
 * 3. VALID INDEX RANGE: Always 0 to array.length - 1
 *    - Loop condition: i < array.length (NOT i <= array.length)
 *
 * ===================================================================
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01 {

    /**
     * Hauptmethode - Analyze Woche of Temperaturdaten from Sol 131-137.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSIONS-HEADER
        // ===================================================================
        // Dieser Abschnitt ist provided - zeigt Missionsinformationen

        System.out.println("[SOL 131] TEMPERATURANALYSE - Week of Sol 131-137");
        System.out.println("================================================");

        // ===================================================================
        // ABSCHNITT 2: ARRAY INITIALIZATION
        // ===================================================================
        // Array von temperature Messwerte for 7 Sols (eine Woche)
        // Dies verwendet LITERAL INITIALIZER syntax - Werte direkt bereitgestellt

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        System.out.println("[SOL 131] Verarbeite " + temperatures.length + " Tage of Temperaturdaten...");
        System.out.println();

        // ===================================================================
        // ABSCHNITT 3: DISPLAY ALL TEMPERATURES
        // ===================================================================
        // Deine Aufgabe: Use a For-Schleife um jede anzuzeigen temperature Messwert

        System.out.println("[SOL 131] Daily Temperatures:");

        // ZU ERLEDIGEN: [Übung 1.1] Schreibe eine For-Schleife um alle anzuzeigen temperatures
        //       STRUCTURE:
        //         for (int i = 0; i < temperatures.length; i++) {
        //             // Zeige Nachricht an
        //         }
        //
        //       HINWEIS: Schleife von i = 0 to i < temperatures.length
        //       HINWEIS: Zeige an Format: "[SOL XXX] Temperatur: " + temperatures[i] + " °C"
        //       HINWEIS: Sol number = 131 + i (Sol 131 is index 0, Sol 132 is index 1, etc.)
        //
        //       WICHTIG: Use i < temperatures.length (NOT i <= temperatures.length)
        //                  Using <= would try to access temperatures[7] which doesn't exist!







        System.out.println();

        // ===================================================================
        // ABSCHNITT 4: FIND COLDEST TEMPERATURE
        // ===================================================================
        // Deine Aufgabe: Finde the minimum (coldest) temperature in the array

        // ZU ERLEDIGEN: [Übung 1.2] Finde the coldest temperature
        //       SCHRITT 1: Deklariere a variable 'coldestTemp' and initialize it to temperatures[0]
        //               WHY erstes Element? Ensures coldest is an actual array value!
        //               DON'T initialize to 0 - what if all temperatures are negative?
        //
        //       SCHRITT 2: Schreibe eine For-Schleife starting at i = 1 (already checked index 0)
        //               Schleife von i = 1 to i < temperatures.length
        //
        //       SCHRITT 3: Inside loop, check if temperatures[i] < coldestTemp
        //               If wahr, update coldestTemp = temperatures[i]
        //
        //       MUSTER:
        //         double coldestTemp = temperatures[0];
        //         for (int i = 1; i < temperatures.length; i++) {
        //             if (temperatures[i] < coldestTemp) {
        //                 coldestTemp = temperatures[i];
        //             }
        //         }









        // ZU ERLEDIGEN: [Übung 1.3] Zeige an the coldest temperature
        //       Format: "Coldest Temperatur: " + coldestTemp + " °C"



        // ===================================================================
        // ABSCHNITT 5: FIND WARMEST TEMPERATURE
        // ===================================================================
        // Deine Aufgabe: Finde the maximum (warmest) temperature in the array

        // ZU ERLEDIGEN: [Übung 1.4] Finde the warmest temperature
        //       HINWEIS: Same pattern as coldest, but use > instead of <
        //       HINWEIS: Deklariere 'warmestTemp' and initialize to temperatures[0]
        //       HINWEIS: Schleife von i = 1 to i < temperatures.length
        //       HINWEIS: Check if temperatures[i] > warmestTemp










        // ZU ERLEDIGEN: [Übung 1.5] Zeige an the warmest temperature
        //       Format: "Warmest Temperatur: " + warmestTemp + " °C"



        // ===================================================================
        // ABSCHNITT 6: CALCULATE AVERAGE TEMPERATURE
        // ===================================================================
        // Deine Aufgabe: Berechne the average of all temperatures
        // REMEMBER: Average = sum of all values / count of values

        // ZU ERLEDIGEN: [Übung 1.6] Berechne average temperature
        //       SCHRITT 1: Deklariere a variable 'totalTemperature' and initialize to 0.0
        //               This is an ACCUMULATOR from Lesson 3!
        //
        //       SCHRITT 2: Schreibe eine For-Schleife from i = 0 to i < temperatures.length
        //
        //       SCHRITT 3: Inside loop, add each temperature to totalTemperature
        //               totalTemperature += temperatures[i];
        //
        //       SCHRITT 4: After loop, calculate average
        //               double averageTemp = totalTemperature / temperatures.length
        //
        //       MUSTER:
        //         double totalTemperature = 0.0;
        //         for (int i = 0; i < temperatures.length; i++) {
        //             totalTemperature += temperatures[i];
        //         }
        //         double averageTemp = totalTemperature / temperatures.length;
        //
        //       WHY divide by temperatures.length? That's the count of values!
        //       WHY use .length not .length()? Arrays use property, not method!













        // ZU ERLEDIGEN: [Übung 1.7] Zeige an the average temperature
        //       Format: "Average Temperatur: " + averageTemp + " °C"
        //       HINWEIS: Du kannst use String.format("%.1f", averageTemp) for 1 decimal place



        // ===================================================================
        // ABSCHNITT 7: MISSION SUMMARY
        // ===================================================================
        // Dieser Abschnitt ist provided - displays final status

        System.out.println("================================================");
        System.out.println("[SOL 137] MISSIONSSTATUS: Temperature Analyse vollständig");
    }
}

/*
 * ERWARTETE AUSGABE (when all TODOs are completed):
 * ================================================
 * [SOL 131] TEMPERATURANALYSE - Week of Sol 131-137
 * ================================================
 * [SOL 131] Verarbeite 7 Tage of Temperaturdaten...
 *
 * [SOL 131] Daily Temperatures:
 * [SOL 131] Temperatur: -42.5 °C
 * [SOL 132] Temperatur: -38.7 °C
 * [SOL 133] Temperatur: -45.2 °C
 * [SOL 134] Temperatur: -40.1 °C
 * [SOL 135] Temperatur: -43.8 °C
 * [SOL 136] Temperatur: -39.5 °C
 * [SOL 137] Temperatur: -41.2 °C
 *
 * Coldest Temperatur: -45.2 °C
 * Warmest Temperatur: -38.7 °C
 * Average Temperatur: -41.6 °C
 * ================================================
 * [SOL 137] MISSIONSSTATUS: Temperature Analyse vollständig
 *
 *
 * REFLEXIONSFRAGEN:
 * =====================
 * Nach Abschluss hiervon exercise, think about these questions:
 *
 * 1. Why does the array use index 0-6 instead of 1-7 for 7 elements?
 *    What would happen if you tried to access temperatures[7]?
 *
 * 2. Explain the difference between array.length and String.length().
 *    Why does one have parentheses and the other doesn't?
 *
 * 3. Why did we initialize coldestTemp and warmestTemp to temperatures[0]
 *    instead of to 0? What problem would initializing to 0 cause?
 *
 * 4. In the average calculation, why do we divide by temperatures.length
 *    instead of dividing by 7? What's the advantage of using .length?
 *
 * 5. Could you use a While-Schleife instead of a For-Schleife for these operations?
 *    Would that be better or worse? Why?
 *
 * 6. What would happen if you used i <= temperatures.length in your loop
 *    condition instead of i < temperatures.length? Try it and see!
 *    (Remember: Du kannst terminate with Ctrl+C or BlueJ's Terminate button)
 */
