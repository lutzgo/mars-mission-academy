/**
 * Übung 1 SOLUTION: Mission Control Communications
 * Sol 172-178 (7 Sols)
 *
 * Diese Lösung demonstriert void Methoden with and without parameters.
 *
 * Mars Mission Programming Academy
 * Lesson 5: Methods and Modular Programming - LÖSUNG
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01_Solution {

    public static void main(String[] args) {
        System.out.println("=== MISSION CONTROL COMMUNICATIONS TEST ===\n");

        Exercise01_Solution mission = new Exercise01_Solution();

        mission.displayMissionBanner();
        mission.displaySeparator();

        mission.displaySolStatus(172, "COMMUNICATIONS ONLINE");
        mission.displaySensorAlert("Temperature", -42.5, "°C");
        mission.displaySensorAlert("Radiation", 0.23, "mSv/h");

        mission.displaySeparator();
        mission.displaySolStatus(173, "ALL SYSTEMS NOMINAL");

        mission.displaySeparator();
        mission.displaySolStatus(174, "DATA TRANSMISSION IN PROGRESS");
        mission.displaySensorAlert("Battery", 87.5, "%");

        mission.displaySeparator();
        mission.displaySolStatus(175, "COMMUNICATION CHECK PASSED");

        mission.displaySeparator();
        mission.displaySolStatus(178, "COMMUNICATIONS TEST COMPLETE");
        mission.displaySeparator();

        System.out.println("\n=== Mission Control Communications Complete ===");
    }

    // ======================================================================
    // SOLUTION IMPLEMENTATIONS
    // ======================================================================

    /**
     * SOLUTION 1.1: Zeige an mission banner
     *
     * WHY this method exists:
     * - Encapsulates the banner display into reusable code
     * - If wir brauchen to change the banner format, we only change it here
     * - Makes code more maintainable and organized
     *
     * WHY void with no parameters:
     * - The banner is always the same (no customization needed)
     * - We're performing an action (display), not calculating a value
     * - No data needs to be returned
     */
    public void displayMissionBanner() {
        System.out.println("[SOL 172] MISSION CONTROL - COMMUNICATIONS SYSTEM");
    }

    /**
     * SOLUTION 1.2: Zeige an separator line
     *
     * WHY this is a separate method:
     * - Used multiple times throughout the program
     * - Ensures consistent formatting (all separators identical)
     * - Easy to modify separator style in one place
     * - Beispiel of Don't Repeat Yourself (DRY) principle
     *
     * WHY void with no parameters:
     * - Separator is always the same
     * - Just performs an action, doesn't compute anything
     */
    public void displaySeparator() {
        System.out.println("================================================");
    }

    /**
     * SOLUTION 1.3: Zeige an Sol-specific status message
     *
     * WHY parameters are needed:
     * - Different Sols have different numbers (172, 173, 174, etc.)
     * - Different status messages for each situation
     * - ONE method handles ALL Sols instead of separate Methoden for each
     *
     * WHY this design is better than multiple println statements:
     * - Ensures consistent format across all status messages
     * - Format defined in one place (easy to change)
     * - Parameters make the method flexible and reusable
     *
     * @param solNumber The Sol (Martian day) number
     * @param status The status message to display
     */
    public void displaySolStatus(int solNumber, String status) {
        System.out.println("[SOL " + solNumber + "] STATUS: " + status);
    }

    /**
     * SOLUTION 1.4: Zeige an sensor alert with name, value, and unit
     *
     * WHY three parameters:
     * - Different sensors have different names (Temperature, Battery, Radiation)
     * - Values vary with each Messwert
     * - Units differ based on sensor type (°C, %, mSv/h)
     * - ONE method handles ALL sensor types!
     *
     * WHY this is good modular design:
     * - Single responsibility: format and display sensor alerts
     * - Reusable for any sensor type
     * - Consistent alert format across all sensors
     * - Parameters provide flexibility without code duplication
     *
     * ALTERNATIVE APPROACH (worse):
     * We could have separate Methoden: displayTemperatureAlert(),
     * displayBatteryAlert(), displayRadiationAlert()
     * But that would be repetitive and harder to maintain!
     *
     * @param sensorName Name of the sensor
     * @param value The numeric Messwert
     * @param unit The unit of measurement
     */
    public void displaySensorAlert(String sensorName, double value, String unit) {
        System.out.println("[ALERT] " + sensorName + ": " + value + " " + unit);
    }

    // ======================================================================
    // COMMON MISTAKES AVOIDED IN THIS SOLUTION
    // ======================================================================
    //
    // 1. MISTAKE: Repeating System.out.println() with similar text
    //    SOLUTION: Created Methoden to encapsulate repeated patterns
    //
    // 2. MISTAKE: Hard-coding values instead of using parameters
    //    SOLUTION: Used parameters to make Methoden flexible
    //
    // 3. MISTAKE: Creating separate Methoden for each Sol or sensor
    //    SOLUTION: One method with parameters handles all cases
    //
    // 4. MISTAKE: Inconsistent formatting across different outputs
    //    SOLUTION: Methods ensure consistent format
    //
    // 5. MISTAKE: Not understanding when to use void vs. return
    //    SOLUTION: These Methoden display information (action),
    //              so void is appropriate
    //
    // ======================================================================

    // ======================================================================
    // INTEGRATION WITH PREVIOUS LESSONS
    // ======================================================================
    //
    // Lesson 1 (Variables and Data Types):
    // - Parameters are typed variables (int solNumber, String status, etc.)
    // - String concatenation used to build output messages
    //
    // This exercise focuses on Lesson 5 (Methods) - future exercises will
    // integrate conditionals, loops, and arrays inside Methoden.
    //
    // ======================================================================

    // ======================================================================
    // REFLECTION ANSWERS
    // ======================================================================
    //
    // Q1: Why use Methoden instead of repeating System.out.println()?
    // A: Methods provide reusability, consistency, and maintainability.
    //    If wir brauchen to change the format, we change it in ONE place.
    //    Methods also make code more organized and readable.
    //
    // Q2: What's the benefit of using parameters in displaySolStatus()?
    // A: Parameters make the method flexible - ONE method works for ALL Sols.
    //    Without parameters, we'd need a separate method for each Sol number,
    //    which would be repetitive and hard to maintain.
    //
    // Q3: Could you call displaySeparator() from inside displayMissionBanner()?
    // A: Yes! Methods can call other Methoden. This is called method composition.
    //    For Beispiel, displayMissionBanner() could call displaySeparator()
    //    to add a separator after the banner. Dies demonstriert modular design.
    //
    // ======================================================================
}
