/**
 * Exercise 1: Basic Variable Declaration - SOLUTION
 *
 * Mission Context: As a Mars mission engineer, you need to store critical
 * sensor readings for monitoring the rover's environment. This exercise
 * practices the fundamental skill of declaring and initializing variables
 * to hold different types of data.
 *
 * Task: Complete the variable declarations below to store Mars sensor data.
 * Follow the TODO instructions carefully and pay attention to data types.
 *
 * Learning Focus:
 * - Variable declaration syntax
 * - Choosing appropriate data types
 * - Initializing variables with values
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01_Solution {

    /**
     * Main method - Practice declaring and initializing variables.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION METADATA
        // ===================================================================
        // Mission days are whole numbers (no decimals needed).
        // Use 'int' for whole numbers.

        // SOLUTION [Exercise 1.1]: Declare an int variable named 'missionDay' and set it to 15
        int missionDay = 15;

        // Sensor IDs are text labels used to identify equipment.
        // Use 'String' for text data.

        // SOLUTION [Exercise 1.2]: Declare a String variable named 'sensorId' and set it to "TEMP-ALPHA"
        String sensorId = "TEMP-ALPHA";


        // ===================================================================
        // SECTION 2: ENVIRONMENTAL SENSOR READINGS
        // ===================================================================
        // Temperature measurements need decimal precision.
        // Use 'double' for numbers with decimal places.

        // SOLUTION [Exercise 1.3]: Declare a double variable named 'temperature' and set it to -52.7
        double temperature = -52.7;

        // Atmospheric pressure also requires decimal precision.

        // SOLUTION [Exercise 1.4]: Declare a double variable named 'pressure' and set it to 620.5
        double pressure = 620.5;

        // CO₂ levels are measured as percentages with decimal precision.

        // SOLUTION [Exercise 1.5]: Declare a double variable named 'co2Level' and set it to 96.1
        double co2Level = 96.1;


        // ===================================================================
        // OUTPUT SECTION (PROVIDED - DO NOT MODIFY)
        // ===================================================================
        // This section prints your variables to verify they're declared correctly.
        // Once you complete the TODOs above, this will display the sensor readings.

        System.out.println("Mission Day: " + missionDay);
        System.out.println("Sensor ID: " + sensorId);
        System.out.println("Temperature: " + temperature + " C");
        System.out.println("Pressure: " + pressure + " Pa");
        System.out.println("CO2 Level: " + co2Level + "%");
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 * This exercise focuses on the basic syntax of variable declaration and initialization.
 *
 * Key Concepts Demonstrated:
 * 1. int is used for whole numbers (missionDay = 15)
 * 2. String is used for text data (sensorId = "TEMP-ALPHA")
 * 3. double is used for decimal numbers (temperature, pressure, co2Level)
 *
 * Common Mistakes to Avoid:
 * - Forgetting the semicolon at the end of each line
 * - Using quotes around numbers (e.g., "15" instead of 15)
 * - Not using quotes around strings (e.g., TEMP-ALPHA instead of "TEMP-ALPHA")
 * - Misspelling variable names (remember: case-sensitive!)
 *
 * EXPECTED OUTPUT:
 * ================
 * Mission Day: 15
 * Sensor ID: TEMP-ALPHA
 * Temperature: -52.7 C
 * Pressure: 620.5 Pa
 * CO2 Level: 96.1%
 */
