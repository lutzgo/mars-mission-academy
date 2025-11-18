/**
 * Übung 4: Multi-Array Search Tool - Extension Challenge
 * Sol 249-253 (5 Sols)
 *
 * Lernfokus:
 * - Open-ended mission-driven problem solving
 * - Combining search with filtering (Lesson 4 patterns)
 * - Multi-array data management
 * - Creative synthesis of all concepts from Lessons 1-6
 * - Student-designed Lösung architecture
 *
 * Time Estimate: 50-70 Minuten
 * Scaffolding Level: Minimal (10% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 6: Searching Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension {

    public static void main(String[] args) {
        System.out.println("=== ENVIRONMENTAL MONITORING SYSTEM ===\n");

        Exercise04_Extension mission = new Exercise04_Extension();

        // Environmental data (chronologically sorted by Sol number)
        // Sol 0-29: 30 Tage of Mars base environmental Messwerte

        // Temperature Messwerte in Celsius (chronologically sorted)
        double[] temperatures = {
            -35.2, -32.8, -38.5, -30.1, -25.7, -28.3, -33.9, -31.4, -29.6, -27.2,
            -26.8, -24.5, -22.3, -20.1, -18.7, -21.4, -23.6, -25.9, -28.1, -30.5,
            -32.7, -35.1, -37.4, -33.8, -30.2, -27.9, -25.4, -23.1, -21.8, -19.5
        };

        // Radiation levels in mSv/h (chronologically sorted)
        double[] radiation = {
            0.23, 0.25, 0.22, 0.28, 0.31, 0.45, 0.52, 0.48, 0.35, 0.29,
            0.26, 0.24, 0.27, 0.33, 0.38, 0.42, 0.55, 0.61, 0.58, 0.47,
            0.39, 0.32, 0.28, 0.25, 0.23, 0.21, 0.24, 0.29, 0.35, 0.41
        };

        // Power consumption in kWh (chronologically sorted)
        double[] powerConsumption = {
            725, 682, 695, 710, 748, 690, 665, 625, 598, 580,
            605, 640, 675, 710, 745, 780, 765, 730, 695, 660,
            625, 590, 555, 520, 485, 510, 545, 580, 615, 650
        };

        System.out.println("[SOL 249] ENVIRONMENTAL DATA OVERVIEW");
        System.out.println("================================================");
        System.out.println("Monitoring 30 Sols of environmental data:");
        System.out.println("  - Temperature Messwerte (°C)");
        System.out.println("  - Radiation levels (mSv/h)");
        System.out.println("  - Power consumption (kWh)");
        System.out.println("All data chronologically sorted by Sol number");
        System.out.println("================================================\n");

        // TODO 4.1-4.4: Implementiere and call your search Methoden here
        // Design your own tests and demonstrations!

        System.out.println("[SOL 249] MISSION CHALLENGE: Build your search tool!");
        System.out.println("Your mission: Implementiere the Methoden below and test them here\n");

        // Beispiel test structure (customize as needed):
        // mission.findFirstTemperatureAbove(temperatures, -20.0);
        // mission.findAllRadiationSpikes(radiation, 0.5);
        // mission.findLowPowerSols(powerConsumption, 600.0);
        // mission.comprehensiveEnvironmentalReport(temperatures, radiation, powerConsumption);

        System.out.println("\n================================================");
        System.out.println("[SOL 253] ENVIRONMENTAL MONITORING COMPLETE");
        System.out.println("================================================");

        System.out.println("\n=== Übung 4 Extension Challenge Complete ===");
    }

    // ======================================================================
    // TODO SECTION: IMPLEMENT THESE METHODS (YOUR DESIGN!)
    // ======================================================================

    /**
     * TODO 4.1: Finde first Sol with temperature above threshold
     *
     * MISSION OBJECTIVE:
     * Finde the first Sol where temperature exceeds the given threshold.
     * This helps identify when conditions become favorable for certain
     * outdoor activities.
     *
     * APPROACH:
     * - Use linear search (searching by threshold, not by Sol number)
     * - Check each temperature Messwert sequentially
     * - Gib zurück the Sol number (index) when found
     * - Gib zurück -1 if no Sol exceeds threshold
     *
     * YOUR DESIGN CHOICES:
     * - How will you display the Ergebnis?
     * - Will you show the actual temperature value?
     * - Will you provide context about why this matters?
     *
     * HINWEIS: Data is chronologically sorted, but you're searching by
     *       temperature value, so linear search is appropriate
     *
     * @param temps Array von temperature Messwerte
     * @param threshold Temperature threshold to exceed
     * @return Sol number (index) where temperature first exceeds threshold, or -1
     */
    public int findFirstTemperatureAbove(double[] temps, double threshold) {
        System.out.println("[SOL 250] Searching for first temperature above " + threshold + "°C...");

        // ZU ERLEDIGEN: Implementiere your search logic here
        // CREATIVE FREEDOM: Design your own approach!

        System.out.println("  (Method not yet implemented)");
        return -1;  // Placeholder
    }

    /**
     * TODO 4.2: Finde ALL Sols with radiation spikes above threshold
     *
     * MISSION OBJECTIVE:
     * Identify all Sols where radiation exceeded safe levels.
     * This is critical for crew safety and outdoor activity planning.
     *
     * APPROACH:
     * - Combine searching with filtering (Lesson 4 concept!)
     * - Check EVERY element (can't stop at first match)
     * - Collect all Sol numbers that exceed threshold
     * - Zeige an Ergebniss in mission log format
     *
     * YOUR DESIGN CHOICES:
     * - Gib zurück an array of Sol numbers? Or just count and display?
     * - How detailed should the output be?
     * - Will you show radiation values for each spike?
     *
     * HINWEIS: This is more like filtering than searching - du brauchst ALL matches
     *
     * @param rad Array von radiation Messwerte
     * @param threshold Radiation threshold for "spike"
     */
    public void findAllRadiationSpikes(double[] rad, double threshold) {
        System.out.println("[SOL 251] Searching for ALL radiation spikes above " + threshold + " mSv/h...");

        // ZU ERLEDIGEN: Implementiere your search + filter logic here
        // CREATIVE FREEDOM: Design your own output format!

        System.out.println("  (Method not yet implemented)");
    }

    /**
     * TODO 4.3: Finde Sols with low power consumption
     *
     * MISSION OBJECTIVE:
     * Identify Sols where power consumption fell below minimum threshold.
     * This could indicate system issues or opportunities for optimization.
     *
     * APPROACH:
     * - Ähnlich wie TODO 4.2, but checking for BELOW threshold
     * - Zähle and/or list all matching Sols
     * - Provide actionable information
     *
     * YOUR DESIGN CHOICES:
     * - Just count? Or list all Sols?
     * - Show power values?
     * - Provide recommendations based on findings?
     *
     * @param power Array von power consumption Messwerte
     * @param threshold Minimum acceptable power level
     */
    public void findLowPowerSols(double[] power, double threshold) {
        System.out.println("[SOL 252] Searching for Sols with power below " + threshold + " kWh...");

        // ZU ERLEDIGEN: Implementiere your search logic here
        // CREATIVE FREEDOM: Design your own approach!

        System.out.println("  (Method not yet implemented)");
    }

    /**
     * TODO 4.4: Comprehensive environmental report
     *
     * MISSION OBJECTIVE:
     * Combine all three searches into one comprehensive report.
     * This gives mission control a vollständig environmental overview.
     *
     * APPROACH:
     * - Call your other search Methoden
     * - Combine Ergebniss into formatted report
     * - Provide summary statistics
     * - Make recommendations based on findings
     *
     * YOUR DESIGN CHOICES:
     * - What format for the report?
     * - What information is most important?
     * - How to present findings clearly?
     * - What recommendations to make?
     *
     * EXAMPLE REPORT STRUCTURE:
     * - Temperaturanalyse: warmest Sol, coldest Sol, average
     * - Radiation Analysis: total spikes, dates, highest Messwert
     * - Power Analysis: average consumption, low power events
     * - Overall Assessment: safe Tage, warning Tage, critical Tage
     * - Recommendations: when to schedule outdoor activities
     *
     * @param temps Temperature array
     * @param rad Radiation array
     * @param power Power consumption array
     */
    public void comprehensiveEnvironmentalReport(double[] temps, double[] rad, double[] power) {
        System.out.println("\n[SOL 253] COMPREHENSIVE ENVIRONMENTAL REPORT");
        System.out.println("================================================");

        // ZU ERLEDIGEN: Design and implement your comprehensive report
        // CREATIVE FREEDOM: Make this your own!
        // Use the other Methoden you've implemented
        // Add your own Analyse and insights

        System.out.println("(Report not yet implemented)");
        System.out.println("================================================");
    }

    /**
     * TODO 4.5: EXTENSION CHALLENGE (Optional Advanced)
     *
     * Finde Sols where ALL THREE Messwerte are within safe ranges:
     * - Temperatur: between -30°C and -20°C
     * - Radiation: below 0.4 mSv/h
     * - Power: above 600 kWh
     *
     * MISSION OBJECTIVE:
     * Identify optimal Sols for extended outdoor EVA missions where
     * all environmental factors are favorable.
     *
     * APPROACH:
     * - Coordinate search across all three arrays simultaneously
     * - Check Sol index i in ALL arrays
     * - Sol is "safe" only if ALL conditions met
     * - List all safe Sols
     *
     * YOUR DESIGN CHOICES:
     * - How to coordinate the three checks?
     * - How to display Ergebniss?
     * - What additional Analyse to provide?
     *
     * ADVANCED INTEGRATION:
     * - Uses arrays (Lesson 4)
     * - Uses loops (Lesson 3)
     * - Uses complex conditionals with && (Lesson 2)
     * - Uses Methoden (Lesson 5)
     * - Uses searching (Lesson 6)
     * - Synthesizes ALL previous lessons!
     *
     * @param temps Temperature array
     * @param rad Radiation array
     * @param power Power consumption array
     */
    public void findOptimalSols(double[] temps, double[] rad, double[] power) {
        System.out.println("\n[SOL 253] EXTENSION: Finding optimal Sols for EVA missions");
        System.out.println("Safe ranges: Temp [-30, -20]°C, Rad <0.4 mSv/h, Power >600 kWh");
        System.out.println("================================================");

        // ZU ERLEDIGEN: Implementiere coordinated multi-array search
        // HINWEIS: Loop through indices, check ALL conditions for each Sol
        // CREATIVE FREEDOM: Your design!

        System.out.println("(Extension challenge not yet implemented)");
        System.out.println("================================================");
    }

    // ======================================================================
    // UTILITY METHODS (you may add your own!)
    // ======================================================================

    /**
     * Helper to format output consistently
     */
    public void displaySol(int solNumber, String eventType, double value, String unit) {
        System.out.println("  Sol " + solNumber + ": " + eventType + " = " + value + " " + unit);
    }

    // Add any other utility Methoden you find helpful!

    // ======================================================================
    // ERWARTETE AUSGABE (Beispiel - Your Output May Vary!)
    // ======================================================================
    //
    // === ENVIRONMENTAL MONITORING SYSTEM ===
    //
    // [SOL 249] ENVIRONMENTAL DATA OVERVIEW
    // ================================================
    // Monitoring 30 Sols of environmental data:
    //   - Temperature Messwerte (°C)
    //   - Radiation levels (mSv/h)
    //   - Power consumption (kWh)
    // All data chronologically sorted by Sol number
    // ================================================
    //
    // [SOL 250] Searching for first temperature above -20.0°C...
    //   Ergebnis: First occurrence at Sol 13
    //   Temperatur: -20.1°C
    //
    // [SOL 251] Searching for ALL radiation spikes above 0.5 mSv/h...
    //   Ergebniss: 5 radiation spikes detected
    //     Sol 6: Radiation = 0.52 mSv/h
    //     Sol 16: Radiation = 0.55 mSv/h
    //     Sol 17: Radiation = 0.61 mSv/h
    //     Sol 18: Radiation = 0.58 mSv/h
    //   Summary: 5 Sols exceeded radiation safety threshold
    //
    // [SOL 252] Searching for Sols with power below 600.0 kWh...
    //   Ergebniss: 8 low-power Sols detected
    //     Sol 7: Power = 625 kWh
    //     Sol 8: Power = 598 kWh
    //     Sol 9: Power = 580 kWh
    //     (... more Ergebniss ...)
    //   Summary: 8 Sols had power consumption below minimum
    //
    // [SOL 253] COMPREHENSIVE ENVIRONMENTAL REPORT
    // ================================================
    // Temperaturanalyse:
    //   Coldest Sol: Sol 2 (-38.5°C)
    //   Warmest Sol: Sol 29 (-19.5°C)
    //   Average: -27.8°C
    //   Sols above -20°C: 7 Sols
    //
    // Radiation Analysis:
    //   Total radiation spikes (>0.5 mSv/h): 5 Sols
    //   Highest Messwert: Sol 17 (0.61 mSv/h)
    //   Average radiation: 0.34 mSv/h
    //
    // Power Analysis:
    //   Average consumption: 653 kWh
    //   Low power events (<600 kWh): 8 Sols
    //   Highest consumption: Sol 15 (780 kWh)
    //
    // Overall Assessment:
    //   Safe Sols for outdoor activities: 18 Sols
    //   Warning-level Sols: 10 Sols
    //   Critical-level Sols: 2 Sols
    //
    // Recommendations:
    //   - Schedule EVA missions on Sols 13-15, 26-29 (optimal conditions)
    //   - Avoid outdoor activities on Sols 6, 16-18 (radiation spikes)
    //   - Investigate power systems on Sols 22-24 (low consumption)
    // ================================================
    //
    // [SOL 253] EXTENSION: Finding optimal Sols for EVA missions
    // Safe ranges: Temp [-30, -20]°C, Rad <0.4 mSv/h, Power >600 kWh
    // ================================================
    // Optimal Sols identified: 6 Sols
    //   Sol 11: Temp=-24.5°C, Rad=0.24, Power=640 kWh ✓
    //   Sol 12: Temp=-22.3°C, Rad=0.27, Power=675 kWh ✓
    //   Sol 13: Temp=-20.1°C, Rad=0.33, Power=710 kWh ✓
    //   Sol 27: Temp=-23.1°C, Rad=0.29, Power=580 kWh ✗ (power too low)
    //   (... more Analyse ...)
    // Recommendation: Best EVA windows on Sols 11-13
    // ================================================
    //
    // ================================================
    // [SOL 253] ENVIRONMENTAL MONITORING COMPLETE
    // ================================================
    //
    // === Übung 4 Extension Challenge Complete ===
    //
    // (Note: Your output will vary based on your Implementierung choices!)
    //
    // ======================================================================

    // ======================================================================
    // REFLEXIONSFRAGEN (Answer these after completing the exercise)
    // ======================================================================
    //
    // 1. Which search algorithm(s) did you use for each task and why?
    //    Think about: Data characteristics, search criteria
    //
    // 2. How did you combine searching with filtering in TODO 4.2?
    //    Think about: Finding ALL matches vs just first match
    //
    // 3. What design choices did you make for your output format?
    //    Think about: Clarity, completeness, actionable information
    //
    // 4. How does this exercise synthesize concepts from all previous lessons?
    //    Think about: Arrays, loops, conditionals, Methoden, variables
    //
    // 5. What other Mars mission Szenarien could use multi-array searching?
    //    Think about: Real-world applications, data coordination
    //
    // 6. For the extension challenge, how did you coordinate searches across
    //    three arrays simultaneously?
    //    Think about: Algorithm design, efficiency, code organization
    //
    // 7. If you were designing a real environmental monitoring system, what
    //    additional features would you add?
    //    Think about: Alerts, trends, predictions, automation
    //
    // ======================================================================
}
