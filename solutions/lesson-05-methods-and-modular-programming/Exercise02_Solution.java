/**
 * Exercise 2 SOLUTION: Rover Distance Calculations
 * Sol 179-188 (10 Sols)
 *
 * This solution demonstrates methods with return values and the distinction
 * between returning and printing values.
 *
 * Mars Mission Programming Academy
 * Lesson 5: Methods and Modular Programming - SOLUTION
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise02_Solution {

    public static void main(String[] args) {
        System.out.println("[SOL 179] ROVER DISTANCE ANALYSIS - INITIATED");
        System.out.println("================================================\n");

        Exercise02_Solution rover = new Exercise02_Solution();
        rover.displayDistanceReport();

        System.out.println("\n================================================");
        System.out.println("[SOL 188] DISTANCE ANALYSIS COMPLETE");
    }

    // ======================================================================
    // EXAMPLE METHODS (from exercise)
    // ======================================================================

    public double getStartingOdometer() {
        return 123456.78;
    }

    public double calculateDistance(double start, double end) {
        return end - start;
    }

    // ======================================================================
    // SOLUTION IMPLEMENTATIONS
    // ======================================================================

    /**
     * SOLUTION 2.1: Get ending odometer reading
     *
     * WHY return a value:
     * - The result can be stored in a variable for later use
     * - The result can be used in other calculations (like distance)
     * - Separates data retrieval from data presentation
     *
     * WHY no parameters:
     * - We're returning a fixed data point (the ending reading)
     * - No input needed to determine this value
     *
     * @return Ending odometer reading in meters
     */
    public double getEndingOdometer() {
        return 123856.45;
    }

    /**
     * SOLUTION 2.2: Calculate average speed
     *
     * WHY return instead of print:
     * - Result can be used in further calculations
     * - Can be displayed in different formats
     * - Follows "Calculate = return, Display = print" principle
     * - Makes the method more flexible and reusable
     *
     * WHY parameters are needed:
     * - Method works with any distance and time values
     * - Not tied to specific hardcoded values
     * - Demonstrates flexibility
     *
     * DESIGN NOTE:
     * This is the most versatile method type - parameters AND return value
     *
     * @param distance Distance traveled in meters
     * @param time Time elapsed in hours
     * @return Average speed in meters per hour
     */
    public double calculateSpeed(double distance, double time) {
        return distance / time;
    }

    /**
     * SOLUTION 2.3: Convert meters to kilometers
     *
     * WHY a separate method:
     * - Unit conversion is a specific, reusable operation
     * - Works for any meter value
     * - Makes code more readable (explicit conversion)
     * - Could be reused throughout the program
     *
     * WHY return the value:
     * - Caller can use result in display or further calculations
     * - Separation of calculation from presentation
     *
     * @param meters Distance in meters
     * @return Distance in kilometers
     */
    public double convertMetersToKilometers(double meters) {
        return meters / 1000.0;
    }

    /**
     * SOLUTION 2.4: Calculate fuel efficiency
     *
     * WHY return the value:
     * - Efficiency metric can be analyzed, compared, or displayed
     * - Caller decides what to do with the result
     * - Result might be used in optimization calculations
     *
     * WHY this design is better than printing:
     * - More flexible (can display, store, or use in calculations)
     * - Reusable in different contexts
     * - Testable (can verify the calculation independently)
     *
     * @param distance Distance traveled in meters
     * @param fuelUsed Fuel consumed in liters
     * @return Fuel efficiency in meters per liter
     */
    public double calculateFuelEfficiency(double distance, double fuelUsed) {
        return distance / fuelUsed;
    }

    /**
     * SOLUTION 2.5: Generate complete distance report
     *
     * WHY this method is void:
     * - Primary purpose is to DISPLAY information
     * - Coordinates all the calculation methods
     * - Demonstrates METHOD COMPOSITION (methods calling other methods)
     *
     * WHY this design demonstrates good modular programming:
     * - Delegates calculations to helper methods
     * - Each helper has one clear job
     * - Main method coordinates the workflow
     * - Easy to test individual calculations
     * - Easy to modify display format without changing calculations
     *
     * DESIGN NOTE:
     * This method shows the power of methods calling methods!
     * Each calculation is isolated in its own method, making the
     * code more maintainable and testable.
     */
    public void displayDistanceReport() {
        System.out.println("Distance Report:");
        System.out.println("----------------");

        // Step 1: Get odometer readings using methods
        double startOdometer = getStartingOdometer();
        double endOdometer = getEndingOdometer();

        // Step 2: Calculate distance using method
        double distanceMeters = calculateDistance(startOdometer, endOdometer);

        // Step 3: Calculate speed (using 5.5 hours as specified)
        double timeHours = 5.5;
        double speedMPH = calculateSpeed(distanceMeters, timeHours);

        // Step 4: Convert distance to kilometers using method
        double distanceKM = convertMetersToKilometers(distanceMeters);

        // Step 5: Calculate fuel efficiency (using 45.0 liters as specified)
        double fuelLiters = 45.0;
        double efficiency = calculateFuelEfficiency(distanceMeters, fuelLiters);

        // Step 6: Display all results with appropriate labels
        System.out.println("Starting Odometer: " + String.format("%.2f", startOdometer) + " m");
        System.out.println("Ending Odometer: " + String.format("%.2f", endOdometer) + " m");
        System.out.println("Distance Traveled: " + String.format("%.2f", distanceMeters) + " m");
        System.out.println("Distance Traveled: " + String.format("%.3f", distanceKM) + " km");
        System.out.println("Time Elapsed: " + timeHours + " hours");
        System.out.println("Average Speed: " + String.format("%.2f", speedMPH) + " m/h");
        System.out.println("Fuel Used: " + fuelLiters + " liters");
        System.out.println("Fuel Efficiency: " + String.format("%.2f", efficiency) + " m/L");
    }

    // ======================================================================
    // COMMON MISTAKES AVOIDED IN THIS SOLUTION
    // ======================================================================
    //
    // 1. MISTAKE: Printing values instead of returning them in calculation methods
    //    SOLUTION: All calculation methods return values for flexibility
    //
    // 2. MISTAKE: Calling methods but not storing/using the returned values
    //    SOLUTION: Stored all return values in variables before using them
    //
    // 3. MISTAKE: Hard-coding calculations instead of using methods
    //    SOLUTION: Each calculation is in its own method (reusable, testable)
    //
    // 4. MISTAKE: Putting all logic in one big method
    //    SOLUTION: Broke problem into smaller methods (modular design)
    //
    // 5. MISTAKE: Forgetting return statements in non-void methods
    //    SOLUTION: Every method with a return type has a return statement
    //
    // ======================================================================

    // ======================================================================
    // INTEGRATION WITH PREVIOUS LESSONS
    // ======================================================================
    //
    // Lesson 1 (Variables and Data Types):
    // - Variables used to store method return values
    // - Appropriate data types (double for measurements)
    // - Arithmetic operations in calculation methods
    //
    // Lesson 5 (Methods):
    // - Methods with return values demonstrated
    // - Methods with parameters and return values
    // - Method composition (displayDistanceReport calls helper methods)
    //
    // ======================================================================

    // ======================================================================
    // REFLECTION ANSWERS
    // ======================================================================
    //
    // Q1: Why does calculateDistance() return a value instead of printing it?
    // A: Returning the value makes it flexible - we can use it in other
    //    calculations (speed, fuel efficiency), display it in different
    //    formats, or store it for later. Printing would limit its usefulness.
    //    This follows "Calculate = return, Display = print" principle.
    //
    // Q2: What happens if you call calculateSpeed() but don't store the result?
    // A: The calculation is performed, but the result is immediately lost.
    //    It's like doing math in your head but not writing down the answer.
    //    Always store return values in variables or use them directly!
    //
    // Q3: Could you combine all calculations into one big method? Disadvantages?
    // A: Yes, you could, but it would have many disadvantages:
    //    - Hard to test individual calculations
    //    - Can't reuse calculations (e.g., calculateSpeed in other contexts)
    //    - Less readable (one giant method vs. clear, named methods)
    //    - Harder to debug (which part is wrong?)
    //    - Violates "one method, one job" principle
    //
    // ======================================================================

    // ======================================================================
    // DESIGN THINKING NOTES
    // ======================================================================
    //
    // SEPARATION OF CONCERNS:
    // - Calculation methods: return values (flexible, reusable)
    // - Display method: prints formatted output (specific purpose)
    // - Coordinator method: calls helpers and combines results
    //
    // This demonstrates modular design where each method has ONE clear job!
    //
    // ======================================================================
}
