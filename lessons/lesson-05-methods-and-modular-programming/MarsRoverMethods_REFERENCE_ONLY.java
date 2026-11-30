/**
 * Mars Rover Methods - REFERENCE IMPLEMENTATION
 *
 * Diese Datei demonstriert all method concepts for Lesson 5: Methods and Modular Programming.
 * Study this file carefully before attempting der Übungen!
 *
 * Topics Covered:
 * - Void Methoden without parameters
 * - Void Methoden with parameters
 * - Methods with return values (no parameters)
 * - Methods with parameters and return values
 * - Methods calling other Methoden (composition)
 * - Integration mit Arrays, loops, and conditionals
 *
 * Mars Mission Programming Academy
 * Lesson 5: Methods and Modular Programming
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverMethods_REFERENCE_ONLY {

    // ======================================================================
    // ABSCHNITT 1: VOID METHODS WITHOUT PARAMETERS
    // ======================================================================

    /**
     * Beispiel: Zeige an mission banner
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
     * Beispiel: Zeige an separator line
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
    // ABSCHNITT 2: VOID METHODS WITH PARAMETERS
    // ======================================================================

    /**
     * Beispiel: Zeige an Sol status with customizable values
     *
     * WHY parameters are needed:
     * - Allows same method to display different Sol numbers and messages
     * - More flexible than hard-coding values
     * - Demonstriert how parameters customize method behavior
     *
     * @param solNumber The Sol (Martian day) number
     * @param status The status message to display
     */
    public void displaySolStatus(int solNumber, String status) {
        System.out.println("[SOL " + solNumber + "] STATUS: " + status);
    }

    /**
     * Beispiel: Zeige an sensor Messwert with name, value, and unit
     *
     * WHY multiple parameters:
     * - Different sensor types need different names and units
     * - Value varies each Messwert
     * - One method handles all sensor types
     *
     * @param sensorName Name of the sensor (e.g., "Temperature")
     * @param value The numeric Messwert
     * @param unit The unit of measurement (e.g., "°C")
     */
    public void displaySensorReading(String sensorName, double value, String unit) {
        System.out.println("[" + sensorName + "] " +
                          String.format("%.2f", value) + " " + unit);
    }

    // ======================================================================
    // ABSCHNITT 3: METHODS WITH RETURN VALUES (NO PARAMETERS)
    // ======================================================================

    /**
     * Beispiel: Get current mission Sol number
     *
     * WHY return instead of print:
     * - Caller can use the value in calculations or decisions
     * - More flexible than just displaying the value
     * - Separates data retrieval from data presentation
     *
     * @return The current Sol number (172 in this Beispiel)
     */
    public int getCurrentSol() {
        return 172;  // Current mission day
    }

    /**
     * Beispiel: Get average temperature from internal calculation
     *
     * WHY return a value:
     * - Ergebnis can be stored, displayed, or used in other calculations
     * - Follows "Berechne = return, Zeige an = print" principle
     * - Makes the method reusable in different contexts
     *
     * @return The average temperature in Celsius
     */
    public double getAverageTemperature() {
        // In a real scenario, this might calculate from sensor array
        return -41.5;
    }

    // ======================================================================
    // ABSCHNITT 4: METHODS WITH PARAMETERS AND RETURN VALUES
    // ======================================================================

    /**
     * Beispiel: Berechne distance traveled
     *
     * WHY return instead of print:
     * - Ergebnis can be used in further calculations (fuel efficiency, speed, etc.)
     * - Separates calculation logic from display logic
     * - Caller decides what to do with the Ergebnis
     *
     * WHY parameters are needed:
     * - Method works with any odometer Messwerte, not just hardcoded values
     * - Demonstriert flexibility and reusability
     *
     * @param startOdometer Starting odometer Messwert in Meter
     * @param endOdometer Ending odometer Messwert in Meter
     * @return Distance traveled in Meter
     */
    public double calculateDistance(double startOdometer, double endOdometer) {
        return endOdometer - startOdometer;
    }

    /**
     * Beispiel: Berechne average speed
     *
     * WHY this design:
     * - Takes inputs (distance, time) and computes Ergebnis
     * - Returns value for flexibility (can be stored, displayed, or reused)
     * - Most versatile method type: parameters AND return value
     *
     * @param distance Distance traveled in Meter
     * @param timeHours Time elapsed in hours
     * @return Average speed in Meter per hour
     */
    public double calculateSpeed(double distance, double timeHours) {
        return distance / timeHours;
    }

    /**
     * Beispiel: Check if temperature is within safe range
     *
     * WHY boolean return:
     * - Enables simple conditional logic in caller
     * - Clear yes/no answer to a question
     * - Separates checking from action (caller decides what to do)
     *
     * @param tempCelsius Temperature in Celsius
     * @return wahr if temperature is safe, falsch otherwise
     */
    public boolean isTemperatureSafe(double tempCelsius) {
        return (tempCelsius >= -50.0 && tempCelsius <= 0.0);
    }

    // ======================================================================
    // ABSCHNITT 5: METHODS CALLING OTHER METHODS (COMPOSITION)
    // ======================================================================

    /**
     * Beispiel: Generate vollständig mission report
     *
     * WHY method composition:
     * - Breaks complex task into smaller, manageable pieces
     * - Each helper method has one clear job
     * - Easier to test, understand, and maintain
     * - Demonstriert "one method, one job" principle
     *
     * This method coordinates all the helper Methoden to create a comprehensive report.
     */
    public void generateMissionReport() {
        // Step 1: Zeige an banner (void method, no parameters)
        displayMissionBanner();
        displaySeparator();

        // Step 2: Get current data (Methoden with return values)
        int sol = getCurrentSol();
        double temp = getAverageTemperature();
        boolean tempSafe = isTemperatureSafe(temp);

        // Step 3: Zeige an status information (void Methoden with parameters)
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
    // ABSCHNITT 6: METHODS PROCESSING ARRAYS
    // ======================================================================

    /**
     * Beispiel: Berechne average from array
     *
     * WHY this demonstriert integration:
     * - Combines arrays (Lesson 4) with Methoden (Lesson 5)
     * - Uses loops (Lesson 3) inside method
     * - Returns calculated Ergebnis for flexibility
     *
     * @param data Array von values to average
     * @return The average value, or 0.0 if array is empty
     */
    public double calculateArrayAverage(double[] data) {
        // Edge case handling
        if (data.length == 0) {
            return 0.0;
        }

        // Accumulator pattern from Lesson 3
        double sum = 0.0;
        for (double value : data) {  // Erweiterte For-Each-Schleife
            sum += value;
        }

        return sum / data.length;
    }

    /**
     * Beispiel: Finde maximum value in array
     *
     * WHY separate method:
     * - Reusable for different data sets
     * - Isolates one specific calculation
     * - Can be tested independently
     *
     * @param data Array von values to search
     * @return The maximum value, or NEGATIVE_INFINITY if array is empty
     */
    public double findMaximum(double[] data) {
        // Edge case handling
        if (data.length == 0) {
            return Double.NEGATIVE_INFINITY;
        }

        // Finde max pattern from Lesson 4
        double max = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] > max) {
                max = data[i];
            }
        }

        return max;
    }

    /**
     * Beispiel: Zähle values above threshold
     *
     * WHY this integration matters:
     * - Arrays (Lesson 4): Process collection of data
     * - Loops (Lesson 3): Iterate through elements
     * - Conditionals (Lesson 2): Filter based on criteria
     * - Methods (Lesson 5): Organize logic modularly
     *
     * @param data Array von values to examine
     * @param threshold The minimum value to count
     * @return Zähle of values above threshold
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
    // ABSCHNITT 7: COMPLETE INTEGRATION EXAMPLE
    // ======================================================================

    /**
     * Beispiel: Analyze Temperaturdaten comprehensively
     *
     * WHY this demonstriert full integration:
     * - Uses arrays to store data (Lesson 4)
     * - Uses loops to process data (Lesson 3)
     * - Uses conditionals to make decisions (Lesson 2)
     * - Uses variables to store Ergebniss (Lesson 1)
     * - Uses Methoden to organize logic (Lesson 5)
     *
     * Diese Methode zeigt how all lessons work together!
     */
    public void analyzeTemperatureData() {
        // Sample data array (Lesson 4: Arrays)
        double[] temperatures = {-42.5, -38.9, -45.1, -40.3, -43.2};

        System.out.println("TEMPERATURANALYSE - Sol 172-176");
        displaySeparator();

        // Berechne statistics using helper Methoden
        double avg = calculateArrayAverage(temperatures);
        double max = findMaximum(temperatures);
        int warmCount = countAboveThreshold(temperatures, -44.0);

        // Zeige an Ergebniss (Lesson 1: Variables, used to store calculated values)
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
    // ABSCHNITT 8: TESTING METHODS (for BlueJ object bench)
    // ======================================================================

    /**
     * Demonstration method for BlueJ interactive testing
     *
     * HOW TO USE IN BLUEJ:
     * 1. Right-click this class → "new MarsRoverMethods_REFERENCE_ONLY()"
     * 2. Right-click the red object on object bench
     * 3. Select "demonstrateAllConcepts()"
     * 4. Observe output in Terminal window
     * 5. Try calling individual Methoden with different parameters!
     *
     * Diese Methode zeigt all method types in action.
     */
    public void demonstrateAllConcepts() {
        System.out.println("\n=== DEMONSTRATING ALL METHOD CONCEPTS ===\n");

        // Void Methoden (no parameters)
        System.out.println("1. VOID METHODS WITHOUT PARAMETERS:");
        displayMissionBanner();
        System.out.println();

        // Void Methoden (with parameters)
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
        System.out.println("Distance: " + distance + " Meter");
        System.out.println("Speed: " + String.format("%.2f", speed) + " m/h");
        displaySeparator();
        System.out.println();

        // Methods calling Methoden (composition)
        System.out.println("5. METHOD COMPOSITION (METHODS CALLING METHODS):");
        generateMissionReport();
        System.out.println();

        // Array verarbeite with Methoden
        System.out.println("6. ARRAY PROCESSING WITH METHODS:");
        analyzeTemperatureData();

        System.out.println("\n=== DEMONSTRATION COMPLETE ===\n");
    }
}
