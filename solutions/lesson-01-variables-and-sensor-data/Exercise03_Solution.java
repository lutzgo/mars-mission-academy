/**
 * Exercise 3: Output Formatting - SOLUTION
 *
 * Mission Context: Mission control receives hundreds of sensor reports daily.
 * To make data analysis efficient, all reports must follow a standardized
 * format. Your task is to format the sensor readings into a professional
 * mission-style status report that engineers can quickly read and understand.
 *
 * Task: Create a comprehensive formatted sensor report using string concatenation.
 * Pay close attention to spacing, symbols (pipes |, brackets []), and units.
 *
 * Learning Focus:
 * - String concatenation using the + operator
 * - Creating formatted output strings
 * - Attention to detail in spacing and symbols
 * - Building professional-looking reports
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise03_Solution {

    /**
     * Main method - Practice formatting output strings.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: SENSOR DATA (PROVIDED)
        // ===================================================================
        // All sensor readings have been collected and stored in variables.
        // Your task is to format them into a professional report.

        int missionDay = 38;
        String sensorId = "ROVER-ENV-01";
        double temperature = -43.7;
        double pressure = 665.0;
        double co2Level = 95.8;
        boolean sensorOperational = true;


        // ===================================================================
        // SECTION 2: FORMAT MISSION-STYLE STATUS REPORT
        // ===================================================================
        // Mission control requires this specific format:
        //
        // [SOL 38] SENSOR REPORT: Temperature -43.7 C | Pressure 665.0 Pa | CO2 95.8% | Status: OPERATIONAL
        //
        // Key formatting requirements:
        // - Sol number in brackets: [SOL 38]
        // - Section label: SENSOR REPORT:
        // - Data fields separated by pipes with spaces: " | "
        // - Each field format: Label Value Unit
        // - Status displays "OPERATIONAL" or "OFFLINE" based on boolean
        //
        // Use the ternary operator for status: (sensorOperational ? "OPERATIONAL" : "OFFLINE")
        // This checks if the boolean is true (OPERATIONAL) or false (OFFLINE)

        // SOLUTION [Exercise 3.1]: Create a formatted sensor report using System.out.println()
        // Combine all the variables above into one output line matching the format shown
        System.out.println("[SOL " + missionDay + "] SENSOR REPORT: " +
                           "Temperature " + temperature + " C | " +
                           "Pressure " + pressure + " Pa | " +
                           "CO2 " + co2Level + "% | " +
                           "Status: " + (sensorOperational ? "OPERATIONAL" : "OFFLINE"));


        // ===================================================================
        // SECTION 3: FORMAT SENSOR IDENTIFICATION LINE
        // ===================================================================
        // Add a second line that shows the sensor ID for record-keeping
        //
        // Expected format: Sensor ID: ROVER-ENV-01

        // SOLUTION [Exercise 3.2]: Create a formatted sensor ID line
        // Use System.out.println() to display "Sensor ID: " followed by the sensorId variable
        System.out.println("Sensor ID: " + sensorId);

    }
}

/*
 * SOLUTION NOTES:
 * ===============
 * This exercise focuses on string concatenation and attention to formatting details.
 *
 * Key Concepts Demonstrated:
 * 1. String Concatenation with the + operator
 *    - Combines strings and variables into one output line
 *    - Java automatically converts numbers to strings when concatenating
 *    - Example: "Temperature " + temperature + " C" becomes "Temperature -43.7 C"
 *
 * 2. Ternary Operator (? :) for conditional output
 *    - Syntax: condition ? valueIfTrue : valueIfFalse
 *    - (sensorOperational ? "OPERATIONAL" : "OFFLINE")
 *    - If sensorOperational is true, outputs "OPERATIONAL"
 *    - If sensorOperational is false, outputs "OFFLINE"
 *
 * 3. Attention to Detail in Formatting
 *    - Spacing around pipes: " | " (space before and after)
 *    - Spacing in brackets: "[SOL " + missionDay + "]" produces "[SOL 38]"
 *    - Consistent label format: "Temperature" not "Temp"
 *    - Units immediately after values: temperature + " C"
 *
 * Breaking Down the Solution:
 * Line 1 builds from left to right:
 * "[SOL " + missionDay          → "[SOL 38"
 * + "] SENSOR REPORT: "          → "[SOL 38] SENSOR REPORT: "
 * + "Temperature " + temperature → "[SOL 38] SENSOR REPORT: Temperature -43.7"
 * + " C | "                      → "[SOL 38] SENSOR REPORT: Temperature -43.7 C | "
 * ... (continues for all sensors)
 *
 * Why Split Across Multiple Lines in Code?
 * - Improves readability of long concatenation statements
 * - Makes it easier to find and fix formatting issues
 * - Professional code style for maintainability
 * - The output is still one continuous line
 *
 * Common Mistakes to Avoid:
 * - Forgetting spaces around pipes: "|" instead of " | "
 * - Missing space after SOL: "[SOL" + missionDay instead of "[SOL " + missionDay
 * - Wrong capitalization: "operational" instead of "OPERATIONAL"
 * - Forgetting units: temperature instead of temperature + " C"
 *
 * EXPECTED OUTPUT:
 * ================
 * [SOL 38] SENSOR REPORT: Temperature -43.7 C | Pressure 665.0 Pa | CO2 95.8% | Status: OPERATIONAL
 * Sensor ID: ROVER-ENV-01
 *
 * IMPORTANT: Make sure your output exactly matches the format above!
 * - Check spacing around pipes: " | " (space, pipe, space)
 * - Check spacing in brackets: [SOL 38] not [SOL38]
 * - Check labels: "Temperature" not "Temp", "CO2" not "CO₂"
 * - Check Status spelling: "OPERATIONAL" not "Operational"
 */
