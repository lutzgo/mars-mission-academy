/**
 * Übung 1: Mission Control Communications
 * Sol 172-178 (7 Sols)
 *
 * Lernfokus:
 * - Void Methoden without parameters
 * - Void Methoden with parameters
 * - Method invocation
 * - Organizing actions into named Methoden
 *
 * Time Estimate: 30-40 Minuten
 * Scaffolding Level: Heavy (60% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 5: Methods and Modular Programming
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01 {

    public static void main(String[] args) {
        System.out.println("=== MISSION CONTROL COMMUNICATIONS TEST ===\n");

        // Mission communication sequence (Sol 172-178)
        Exercise01 mission = new Exercise01();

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
    // TODO SECTION: IMPLEMENT THESE METHODS
    // ======================================================================

    /**
     * TODO 1.1: Complete this void method (no parameters)
     *
     * This method should display a mission banner header.
     *
     * Expected Ausgabe:
     * [SOL 172] MISSION CONTROL - COMMUNICATIONS SYSTEM
     *
     * HINWEIS: Use System.out.println() to print the text above
     *
     * WHY void and no parameters:
     * - The banner is always the same, no customization needed
     * - We just want to perform an action (display), not calculate a value
     */
    public void displayMissionBanner() {
        // ZU ERLEDIGEN: Drucke the mission banner
        // Format: "[SOL 172] MISSION CONTROL - COMMUNICATIONS SYSTEM"

    }

    /**
     * TODO 1.2: Complete this void method (no parameters)
     *
     * This method should display a separator line for formatting.
     *
     * Expected Ausgabe:
     * ================================================
     *
     * HINWEIS: Drucke 48 equals signs (=)
     *
     * WHY this is a separate method:
     * - Used multiple times in the program
     * - Ensures consistent formatting
     * - Easy to change if we want a different separator style
     */
    public void displaySeparator() {
        // ZU ERLEDIGEN: Drucke a line of 48 equals signs
        // Beispiel: "================================================"

    }

    /**
     * TODO 1.3: Complete this void method (with parameters)
     *
     * This method displays a Sol-specific status message.
     *
     * Expected Output (Beispiel):
     * [SOL 172] STATUS: COMMUNICATIONS ONLINE
     *
     * WHY parameters are needed:
     * - Different Sols need different numbers and messages
     * - Parameters make the method flexible and reusable
     *
     * @param solNumber The Sol (Martian day) number (e.g., 172)
     * @param status The status message (e.g., "COMMUNICATIONS ONLINE")
     */
    public void displaySolStatus(int solNumber, String status) {
        // ZU ERLEDIGEN: Drucke status in Format: "[SOL " + solNumber + "] STATUS: " + status
        // Beispiel: [SOL 172] STATUS: COMMUNICATIONS ONLINE

    }

    /**
     * TODO 1.4: Complete this void method (with multiple parameters)
     *
     * This method displays a sensor alert with name, value, and unit.
     *
     * Expected Output (Beispiel):
     * [ALERT] Temperatur: -42.5 °C
     *
     * WHY three parameters:
     * - Different sensors have different names (Temperature, Battery, etc.)
     * - Values vary with each Messwert
     * - Units differ (°C, %, mSv/h)
     * - One method handles all sensor types!
     *
     * @param sensorName Name of the sensor (e.g., "Temperature")
     * @param value The numeric Messwert (e.g., -42.5)
     * @param unit The unit of measurement (e.g., "°C")
     */
    public void displaySensorAlert(String sensorName, double value, String unit) {
        // ZU ERLEDIGEN: Drucke alert in Format: "[ALERT] " + sensorName + ": " + value + " " + unit
        // Beispiel: [ALERT] Temperatur: -42.5 °C

    }

    // ======================================================================
    // REFLEXIONSFRAGEN (Answer these after completing the exercise)
    // ======================================================================
    //
    // 1. Why use Methoden instead of repeating System.out.println() multiple times?
    //    Think about: code organization, reusability, maintenance
    //
    // 2. What's the benefit of using parameters in displaySolStatus()?
    //    Think about: flexibility, how many Sols wir brauchen to handle
    //
    // 3. Could you call displaySeparator() from inside displayMissionBanner()?
    //    Think about: Methoden calling other Methoden
    //
    // ======================================================================
}
