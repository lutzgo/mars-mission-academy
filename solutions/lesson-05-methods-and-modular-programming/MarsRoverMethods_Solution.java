/**
 * Mars Rover Methods - SOLUTION - Complete Teaching Reference
 *
 * This file demonstrates all method concepts for Lesson 5: Methods and Modular Programming.
 * Study this file carefully before attempting the exercises!
 *
 * Topics Covered:
 * - Void methods without parameters
 * - Void methods with parameters
 * - Methods with return values (no parameters)
 * - Methods with parameters and return values
 * - Methods calling other methods (composition)
 * - Integration with arrays, loops, and conditionals
 *
 * Mars Mission Programming Academy
 * Lesson 5: Methods and Modular Programming
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverMethods_Solution {

    // ======================================================================
    // SECTION 1: VOID METHODS WITHOUT PARAMETERS
    // ======================================================================

    /**
     * Example: Display mission banner
     *
     * WHY this method exists:
     * - Encapsulates repeated banner display into reusable code
     * - Ensures consistency across all mission reports
     * - Makes code more maintainable (change banner in one place)
     *
     * No parameters, no return value - just performs an action
     */
    public void displayMissionBanner() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   MARS ROVER - MISSION CONTROL SYSTEM  ║");
        System.out.println("╚════════════════════════════════════════╝");
    }

    /**
     * Example: Display separator line
     *
     * WHY this method exists:
     * - Creates consistent visual separation in output
     * - Reusable across multiple reports
     * - Simple action, but used frequently
     */
    public void displaySeparator() {
        System.out.println("================================================");
    }

    // ======================================================================
    // SECTION 2: VOID METHODS WITH PARAMETERS
    // ======================================================================

    /**
     * Example: Display Sol status with customizable values
     *
     * WHY parameters are needed:
     * - Allows same method to display different Sol numbers and messages
     * - More flexible than hard-coding values
     * - Demonstrates how parameters customize method behavior
     *
     * @param solNumber The Sol (Martian day) number
     * @param status The status message to display
     */
    public void displaySolStatus(int solNumber, String status) {
        System.out.println("[SOL " + solNumber + "] STATUS: " + status);
    }

    /**
     * Example: Display sensor reading with name, value, and unit
     *
     * WHY multiple parameters:
     * - Different sensor types need different names and units
     * - Value varies each reading
     * - One method handles all sensor types
     *
     * @param sensorName Name of the sensor (e.g., "Temperature")
     * @param value The numeric reading
     * @param unit The unit of measurement (e.g., "°C")
     */
    public void displaySensorReading(String sensorName, double value, String unit) {
        System.out.println("[" + sensorName + "] " +
                          String.format("%.2f", value) + " " + unit);
    }

    // ======================================================================
    // SECTION 3: METHODS WITH RETURN VALUES (NO PARAMETERS)
    // ======================================================================

    /**
     * Example: Get current mission Sol number
     *
     * WHY return instead of print:
     * - Caller can use the value in calculations or decisions
     * - More flexible than just displaying the value
     * - Separates data retrieval from data presentation
     *
     * @return The current Sol number (172 in this example)
     */
    public int getCurrentSol() {
        return 172;  // Current mission day
    }

    /**
     * Example: Get average temperature from internal calculation
     *
     * WHY return a value:
     * - Result can be stored, displayed, or used in other calculations
     * - Follows "Calculate = return, Display = print" principle
     * - Makes the method reusable in different contexts
     *
     * @return The average temperature in Celsius
     */
    public double getAverageTemperature() {
        // In a real scenario, this might calculate from sensor array
        return -41.5;
    }

    // ======================================================================
    // SECTION 4: METHODS WITH PARAMETERS AND RETURN VALUES
    // ======================================================================

    /**
     * Example: Calculate distance traveled
     *
     * WHY return instead of print:
     * - Result can be used in further calculations (fuel efficiency, speed, etc.)
     * - Separates calculation logic from display logic
     * - Caller decides what to do with the result
     *
     * WHY parameters are needed:
     * - Method works with any odometer readings, not just hardcoded values
     * - Demonstrates flexibility and reusability
     *
     * @param startOdometer Starting odometer reading in meters
     * @param endOdometer Ending odometer reading in meters
     * @return Distance traveled in meters
     */
    public double calculateDistance(double startOdometer, double endOdometer) {
        return endOdometer - startOdometer;
    }

    /**
     * Example: Calculate average speed
     *
     * WHY this design:
     * - Takes inputs (distance, time) and computes result
     * - Returns value for flexibility (can be stored, displayed, or reused)
     * - Most versatile method type: parameters AND return value
     *
     * @param distance Distance traveled in meters
     * @param timeHours Time elapsed in hours
     * @return Average speed in meters per hour
     */
    public double calculateSpeed(double distance, double timeHours) {
        return distance / timeHours;
    }

    /**
     * Example: Check if temperature is within safe range
     *
     * WHY boolean return:
     * - Enables simple conditional logic in caller
     * - Clear yes/no answer to a question
     * - Separates checking from action (caller decides what to do)
     *
     * @param tempCelsius Temperature in Celsius
     * @return true if temperature is safe, false otherwise
     */
    public boolean isTemperatureSafe(double tempCelsius) {
        return (tempCelsius >= -50.0 && tempCelsius <= 0.0);
    }

    // ======================================================================
    // SECTION 5: METHODS CALLING OTHER METHODS (COMPOSITION)
    // ======================================================================

    /**
     * Example: Generate complete mission report
     *
     * WHY method composition:
     * - Breaks complex task into smaller, manageable pieces
     * - Each helper method has one clear job
     * - Easier to test, understand, and maintain
     * - Demonstrates "one method, one job" principle
     *
     * This method coordinates all the helper methods to create a comprehensive report.
     */
    public void generateMissionReport() {
        // Step 1: Display banner (void method, no parameters)
        displayMissionBanner();
        displaySeparator();

        // Step 2: Get current data (methods with return values)
        int sol = getCurrentSol();
        double temp = getAverageTemperature();
        boolean tempSafe = isTemperatureSafe(temp);

        // Step 3: Display status information (void methods with parameters)
        displaySolStatus(sol, "NOMINAL");
        displaySensorReading("Temperature", temp, "°C");

        // Step 4: Make decisions based on data (integration with Lesson 2: Conditionals)
        if (tempSafe) {
            System.out.println("[STATUS] All systems nominal");
        } else {
            System.out.println("[ALERT] Temperature out of range!");
        }

        displaySeparator();
    }

    // ======================================================================
    // SECTION 6: METHODS PROCESSING ARRAYS
    // ======================================================================

    /**
     * Example: Calculate average from array
     *
     * WHY this demonstrates integration:
     * - Combines arrays (Lesson 4) with methods (Lesson 5)
     * - Uses loops (Lesson 3) inside method
     * - Returns calculated result for flexibility
     *
     * @param data Array of values to average
     * @return The average value, or 0.0 if array is empty
     */
    public double calculateArrayAverage(double[] data) {
        // Edge case handling
        if (data.length == 0) {
            return 0.0;
        }

        // Accumulator pattern from Lesson 3
        double sum = 0.0;
        for (double value : data) {  // Enhanced for-each loop
            sum += value;
        }

        return sum / data.length;
    }

    /**
     * Example: Find maximum value in array
     *
     * WHY separate method:
     * - Reusable for different data sets
     * - Isolates one specific calculation
     * - Can be tested independently
     *
     * @param data Array of values to search
     * @return The maximum value, or NEGATIVE_INFINITY if array is empty
     */
    public double findMaximum(double[] data) {
        // Edge case handling
        if (data.length == 0) {
            return Double.NEGATIVE_INFINITY;
        }

        // Find max pattern from Lesson 4
        double max = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] > max) {
                max = data[i];
            }
        }

        return max;
    }

    /**
     * Example: Count values above threshold
     *
     * WHY this integration matters:
     * - Arrays (Lesson 4): Process collection of data
     * - Loops (Lesson 3): Iterate through elements
     * - Conditionals (Lesson 2): Filter based on criteria
     * - Methods (Lesson 5): Organize logic modularly
     *
     * @param data Array of values to examine
     * @param threshold The minimum value to count
     * @return Count of values above threshold
     */
    public int countAboveThreshold(double[] data, double threshold) {
        int count = 0;

        for (double value : data) {
            if (value > threshold) {  // Conditional from Lesson 2
                count++;
            }
        }

        return count;
    }

    // ======================================================================
    // SECTION 7: COMPLETE INTEGRATION EXAMPLE
    // ======================================================================

    /**
     * Example: Analyze temperature data comprehensively
     *
     * WHY this demonstrates full integration:
     * - Uses arrays to store data (Lesson 4)
     * - Uses loops to process data (Lesson 3)
     * - Uses conditionals to make decisions (Lesson 2)
     * - Uses variables to store results (Lesson 1)
     * - Uses methods to organize logic (Lesson 5)
     *
     * This method shows how all lessons work together!
     */
    public void analyzeTemperatureData() {
        // Sample data array (Lesson 4: Arrays)
        double[] temperatures = {-42.5, -38.9, -45.1, -40.3, -43.2};

        System.out.println("TEMPERATURE ANALYSIS - Sol 172-176");
        displaySeparator();

        // Calculate statistics using helper methods
        double avg = calculateArrayAverage(temperatures);
        double max = findMaximum(temperatures);
        int warmCount = countAboveThreshold(temperatures, -44.0);

        // Display results (Lesson 1: Variables, used to store calculated values)
        System.out.println("Average: " + String.format("%.1f", avg) + " °C");
        System.out.println("Warmest: " + max + " °C");
        System.out.println("Readings warmer than -44°C: " + warmCount);

        // Decision logic (Lesson 2: Conditionals)
        if (isTemperatureSafe(avg)) {
            System.out.println("Average temperature is SAFE");
        } else {
            System.out.println("Average temperature is OUT OF RANGE");
        }

        displaySeparator();
    }

    // ======================================================================
    // SECTION 8: TESTING METHODS (for BlueJ object bench)
    // ======================================================================

    /**
     * Demonstration method for BlueJ interactive testing
     *
     * HOW TO USE IN BLUEJ:
     * 1. Right-click this class → "new MarsRoverMethods_Solution()"
     * 2. Right-click the red object on object bench
     * 3. Select "demonstrateAllConcepts()"
     * 4. Observe output in Terminal window
     * 5. Try calling individual methods with different parameters!
     *
     * This method shows all method types in action.
     */
    public void demonstrateAllConcepts() {
        System.out.println("\n=== DEMONSTRATING ALL METHOD CONCEPTS ===\n");

        // Void methods (no parameters)
        System.out.println("1. VOID METHODS WITHOUT PARAMETERS:");
        displayMissionBanner();
        System.out.println();

        // Void methods (with parameters)
        System.out.println("2. VOID METHODS WITH PARAMETERS:");
        displaySolStatus(172, "ALL SYSTEMS OPERATIONAL");
        displaySeparator();
        System.out.println();

        // Methods with return values (no parameters)
        System.out.println("3. METHODS WITH RETURN VALUES (NO PARAMETERS):");
        int sol = getCurrentSol();
        double temp = getAverageTemperature();
        System.out.println("Current Sol: " + sol);
        System.out.println("Average Temp: " + temp + " °C");
        System.out.println();

        // Methods with parameters and returns
        System.out.println("4. METHODS WITH PARAMETERS AND RETURN VALUES:");
        double distance = calculateDistance(1000.0, 1250.5);
        double speed = calculateSpeed(distance, 2.5);
        System.out.println("Distance: " + distance + " meters");
        System.out.println("Speed: " + String.format("%.2f", speed) + " m/h");
        displaySeparator();
        System.out.println();

        // Methods calling methods (composition)
        System.out.println("5. METHOD COMPOSITION (METHODS CALLING METHODS):");
        generateMissionReport();
        System.out.println();

        // Array processing with methods
        System.out.println("6. ARRAY PROCESSING WITH METHODS:");
        analyzeTemperatureData();

        System.out.println("\n=== DEMONSTRATION COMPLETE ===\n");
    }
}
