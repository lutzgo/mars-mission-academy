/**
 * Mars Rover Sensors - REFERENCE IMPLEMENTATION
 * Lesson 1: Variables and Sensor Data
 *
 * NOTE: This is a teaching example. Study this code to learn concepts,
 * then complete the exercise files (Exercise01-04.java) to practice!
 *
 * This program demonstrates how to declare and use variables to store
 * sensor readings from a Mars rover. As a mission engineer, you'll learn
 * to track temperature, pressure, and atmospheric composition data that
 * keeps the crew safe on the Red Planet.
 *
 * Learning Objectives:
 * - Declare and initialize variables
 * - Use different data types appropriately
 * - Perform basic arithmetic operations
 * - Format output for readability
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverSensors_REFERENCE_ONLY {

    /**
     * Main method - Entry point for the Mars sensor monitoring program.
     * Demonstrates variable declaration, initialization, and formatted output.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION METADATA
        // ===================================================================
        // The mission day (Sol) tells us which day of the mission we're on.
        // Mars days are called "Sols" and are slightly longer than Earth days.
        // We use 'int' because mission days are whole numbers (no decimals).
        int missionDay = 42;

        // Each sensor on the rover has a unique identifier (ID) for tracking.
        // We use 'String' to store text data like names and labels.
        String sensorId = "ROVER-TEMP-01";


        // ===================================================================
        // SECTION 2: ENVIRONMENTAL SENSOR READINGS
        // ===================================================================
        // Mars surface temperature varies dramatically between day and night.
        // Temperature can range from -60°C to 20°C depending on location and time.
        // We use 'double' for precise decimal measurements.
        double temperatureCelsius = -45.3;

        // Mars atmosphere is very thin - about 0.6% of Earth's pressure.
        // Atmospheric pressure on Mars ranges from 600 to 700 Pascals (Pa).
        // Compare this to Earth's ~101,000 Pa at sea level!
        double pressurePascals = 650.0;

        // Mars atmosphere is mostly carbon dioxide (CO₂).
        // CO₂ makes up about 95-96% of the Martian atmosphere.
        // We use 'double' for percentage values that need decimal precision.
        double co2LevelPercent = 95.2;


        // ===================================================================
        // SECTION 3: SENSOR OPERATIONAL STATUS
        // ===================================================================
        // We track whether each sensor is working correctly.
        // A 'boolean' can only be true or false - perfect for yes/no status.
        // true = sensor is operational, false = sensor is offline
        boolean sensorOperational = true;


        // ===================================================================
        // SECTION 4: TEMPERATURE CALCULATIONS
        // ===================================================================
        // Mars temperature changes throughout the day.
        // Let's calculate the average temperature from morning and afternoon readings.

        // Morning temperature reading (just after sunrise)
        double morningTemp = -48.5;

        // Afternoon temperature reading (warmest part of the day)
        double afternoonTemp = -42.1;

        // Calculate the average (mean) temperature for the day
        // IMPORTANT: We divide by 2.0 (not 2) to keep decimal precision!
        // Using 2.0 ensures the result is a double, not an integer.
        double avgTemperature = (morningTemp + afternoonTemp) / 2.0;


        // ===================================================================
        // SECTION 5: MISSION STATUS REPORT OUTPUT
        // ===================================================================
        // Display a comprehensive sensor report in mission control format.
        // This combines all our variables into one readable status line.

        System.out.println("[SOL " + missionDay + "] SENSOR REPORT: " +
                           "Temperature " + temperatureCelsius + " C | " +
                           "Pressure " + pressurePascals + " Pa | " +
                           "CO₂ " + co2LevelPercent + "% | " +
                           "Status: " + (sensorOperational ? "OPERATIONAL" : "OFFLINE"));

        // The ternary operator (? :) above works like this:
        // If sensorOperational is true, print "OPERATIONAL"
        // If sensorOperational is false, print "OFFLINE"

        // Display the calculated daily average temperature
        System.out.println("Daily Average Temperature: " + avgTemperature + " C");
    }
}
