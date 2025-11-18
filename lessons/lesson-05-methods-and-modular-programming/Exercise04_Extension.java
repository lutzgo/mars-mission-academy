/**
 * Übung 4: Mission Data Analyzer (Extension Challenge)
 * Sol 204-212 (9 Sols)
 *
 * Lernfokus:
 * - Full integration of Lessons 1-5
 * - Arrays (Lesson 4) processed with Methoden (Lesson 5)
 * - Student-designed modular Lösung
 * - Comprehensive application of all concepts
 *
 * Time Estimate: 55-70 Minuten
 * Scaffolding Level: Minimal (10% provided)
 *
 * THIS IS YOUR CHANCE TO DESIGN THE MODULAR ARCHITECTURE!
 *
 * Mars Mission Programming Academy
 * Lesson 5: Methods and Modular Programming
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension {

    public static void main(String[] args) {
        System.out.println("[SOL 204] MISSION DATA ANALYSIS - INITIATED");
        System.out.println("================================================\n");

        // Missionsdaten collected over Sol 204-212 (9 Sols)

        // Temperature Messwerte (Celsius) for each Sol
        double[] temperatures = {-42.5, -38.9, -45.1, -40.3, -43.2,
                                 -39.7, -44.5, -41.8, -42.9};

        // Radiation levels (mSv/h) for each Sol
        double[] radiationLevels = {0.22, 0.19, 0.25, 0.21, 0.23,
                                    0.20, 0.24, 0.22, 0.21};

        // Pressure Messwerte (kPa) for each Sol
        double[] pressureReadings = {98.5, 99.2, 97.8, 98.9, 99.5,
                                     98.3, 99.1, 98.7, 99.0};

        // ZU ERLEDIGEN: Design and implement your modular Lösung!
        // Create Methoden to analyze this data
        // Call your Methoden here to generate a vollständig Analyse report

        System.out.println("\n================================================");
        System.out.println("[SOL 212] DATA ANALYSIS COMPLETE");
    }

    // ======================================================================
    // ZU ERLEDIGEN: CREATE YOUR METHODS BELOW THIS LINE
    // ======================================================================

    // Design your modular Lösung here!
    //
    // SUGGESTED METHODS (these are just ideas - design your own!):
    //
    // Calculation Methoden (return values):
    // - calculateAverage(double[] data) - returns double
    // - findMinimum(double[] data) - returns double
    // - findMaximum(double[] data) - returns double
    // - countAboveThreshold(double[] data, double threshold) - returns int
    // - countBelowThreshold(double[] data, double threshold) - returns int
    //
    // Zeige an Methoden (void):
    // - displayStatistics(String dataType, double min, double max, double avg)
    // - displaySeparator()
    //
    // Main coordinator (void):
    // - generateAnalysisReport() - calls all other Methoden to create comprehensive report
    //
    // Remember: These are SUGGESTIONS, not requirements!
    // Design the Lösung that makes sense to YOU.

    // ======================================================================
    // REQUIRED ANALYSIS OPERATIONS
    // ======================================================================
    //
    // Your Lösung should analyze all three data types:
    //
    // 1. TEMPERATURANALYSE:
    //    - Berechne average temperature
    //    - Finde coldest temperature (minimum)
    //    - Finde warmest temperature (maximum)
    //    - Zähle Messwerte below -43°C
    //
    // 2. RADIATION ANALYSIS:
    //    - Berechne average radiation
    //    - Finde lowest radiation
    //    - Finde highest radiation
    //    - Zähle Messwerte above 0.23 mSv/h
    //
    // 3. PRESSURE ANALYSIS:
    //    - Berechne average pressure
    //    - Finde minimum pressure
    //    - Finde maximum pressure
    //    - Zähle Messwerte in safe range (98.0-99.5 kPa)
    //
    // 4. OVERALL MISSION SUMMARY:
    //    - Zeige an all statistics in organized format
    //    - Identify any concerning trends
    //    - Generate comprehensive report
    //
    // ======================================================================

    // ======================================================================
    // DESIGN GUIDANCE
    // ======================================================================
    //
    // THINK ABOUT:
    // - Which Methoden can be reused for all three data types?
    //   (Hint: calculateAverage, findMinimum, findMaximum work for any array!)
    //
    // - Which Methoden need to be data-specific?
    //   (Hint: threshold values differ for each sensor type)
    //
    // - Should Methoden that CALCULATE return values or print?
    //   (Remember: "Berechne = return, Zeige an = print")
    //
    // - How can you break the problem into 6-10 Methoden?
    //   (Think: one method, one job)
    //
    // INTEGRATION REMINDERS:
    // - Lesson 1 (Variables): Store calculated Ergebniss
    // - Lesson 2 (Conditionals): Filter data based on thresholds
    // - Lesson 3 (Loops): Process array elements
    // - Lesson 4 (Arrays): Data structures holding Sensorwerte
    // - Lesson 5 (Methods): Modular organization of all logic
    //
    // ======================================================================

    // ======================================================================
    // EXAMPLE METHOD TO GET YOU STARTED
    // ======================================================================
    //
    // Here's how you might implement calculateAverage():
    //
    // public double calculateAverage(double[] data) {
    //     // Handle edge case
    //     if (data.length == 0) {
    //         return 0.0;
    //     }
    //
    //     // Accumulator pattern from Lesson 3
    //     double sum = 0.0;
    //     for (double value : data) {
    //         sum += value;
    //     }
    //
    //     return sum / data.length;
    // }
    //
    // Now YOU design and implement the rest!
    //
    // ======================================================================

    // ======================================================================
    // YOUR METHODS GO HERE
    // ======================================================================

    // ZU ERLEDIGEN: Design and implement your Methoden below









    // ======================================================================
    // END OF YOUR METHOD IMPLEMENTATIONS
    // ======================================================================

    // ======================================================================
    // REFLEXIONSFRAGEN (Answer these after completing the exercise)
    // ======================================================================
    //
    // 1. How did you decide which Methoden to create?
    //    Think about: breaking down the problem, identifying repeated operations
    //
    // 2. Which Methoden could be reused for all three data types (temperature,
    //    radiation, pressure)?
    //    Think about: generic vs. specific Methoden
    //
    // 3. How does breaking the problem into Methoden make debugging easier?
    //    Think about: testing individual Methoden, isolating problems
    //
    // 4. If you needed to add a fourth data type (battery levels), how many
    //    new Methoden would du brauchst to write?
    //    Think about: reusability of your design
    //
    // 5. What did you learn about modular design from this exercise?
    //    Think about: separation of concerns, one method one job
    //
    // ======================================================================
}
