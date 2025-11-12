/**
 * Exercise 2: Rover Distance Calculations
 * Sol 179-188 (10 Sols)
 *
 * Learning Focus:
 * - Methods with return values (no parameters)
 * - Methods with both parameters and return values
 * - Using return values in calculations
 * - Distinguishing return vs print
 *
 * Time Estimate: 35-45 minutes
 * Scaffolding Level: Moderate (40% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 5: Methods and Modular Programming
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise02 {

    public static void main(String[] args) {
        System.out.println("[SOL 179] ROVER DISTANCE ANALYSIS - INITIATED");
        System.out.println("================================================\n");

        Exercise02 rover = new Exercise02();

        // TODO: Complete the main method by calling displayDistanceReport()
        rover.displayDistanceReport();

        System.out.println("\n================================================");
        System.out.println("[SOL 188] DISTANCE ANALYSIS COMPLETE");
    }

    // ======================================================================
    // EXAMPLE METHODS (Study these patterns!)
    // ======================================================================

    /**
     * EXAMPLE: Get starting odometer reading
     *
     * WHY this returns a value:
     * - The result can be stored in a variable
     * - The result can be used in other calculations
     * - Separates data retrieval from data display
     *
     * @return Starting odometer reading in meters
     */
    public double getStartingOdometer() {
        return 123456.78;  // Starting reading in meters
    }

    /**
     * EXAMPLE: Calculate distance traveled
     *
     * WHY this returns a value instead of printing:
     * - Result can be reused (calculate speed, fuel efficiency, etc.)
     * - Separates calculation from display
     * - Follows "Calculate = return, Display = print" principle
     *
     * @param start Starting odometer reading
     * @param end Ending odometer reading
     * @return Distance traveled in meters
     */
    public double calculateDistance(double start, double end) {
        return end - start;  // Return computed result
    }

    // ======================================================================
    // TODO SECTION: IMPLEMENT THESE METHODS
    // ======================================================================

    /**
     * TODO 2.1: Implement this method to return ending odometer reading
     *
     * This method returns the ending odometer value (no parameters needed).
     *
     * Expected Return Value: 123856.45 meters
     *
     * HINT: Follow the same pattern as getStartingOdometer() above
     *
     * WHY no parameters:
     * - We're returning a fixed data point (the ending reading)
     * - No input needed to determine this value
     *
     * @return Ending odometer reading in meters
     */
    public double getEndingOdometer() {
        // TODO: Return the ending odometer value: 123856.45

        return 0.0;  // Replace this with correct return statement
    }

    /**
     * TODO 2.2: Calculate average speed
     *
     * Formula: speed = distance / time
     *
     * WHY return instead of print:
     * - Result can be used in further calculations
     * - Can be displayed in different formats
     * - More flexible and reusable
     *
     * HINT: Follow the pattern from calculateDistance() above
     *
     * @param distance Distance traveled in meters
     * @param time Time elapsed in hours
     * @return Average speed in meters per hour
     */
    public double calculateSpeed(double distance, double time) {
        // TODO: Calculate and return speed (distance / time)

        return 0.0;  // Replace this with correct calculation
    }

    /**
     * TODO 2.3: Convert meters to kilometers
     *
     * Formula: kilometers = meters / 1000
     *
     * WHY a separate method:
     * - Unit conversion is a specific calculation
     * - Reusable for any meter value
     * - Makes code more readable
     *
     * @param meters Distance in meters
     * @return Distance in kilometers
     */
    public double convertMetersToKilometers(double meters) {
        // TODO: Convert meters to kilometers and return result

        return 0.0;  // Replace this with correct calculation
    }

    /**
     * TODO 2.4: Calculate fuel efficiency
     *
     * Formula: efficiency = distance / fuel (meters per liter)
     *
     * WHY return the value:
     * - Efficiency metric can be analyzed, compared, displayed
     * - Caller decides what to do with the result
     *
     * @param distance Distance traveled in meters
     * @param fuelUsed Fuel consumed in liters
     * @return Fuel efficiency in meters per liter
     */
    public double calculateFuelEfficiency(double distance, double fuelUsed) {
        // TODO: Calculate and return fuel efficiency

        return 0.0;  // Replace this with correct calculation
    }

    /**
     * TODO 2.5: Generate complete distance report
     *
     * This method should:
     * 1. Call getStartingOdometer() and store the result
     * 2. Call getEndingOdometer() and store the result
     * 3. Call calculateDistance() with both odometer readings
     * 4. Call calculateSpeed() with distance and time (assume 5.5 hours)
     * 5. Call convertMetersToKilometers() with the distance
     * 6. Call calculateFuelEfficiency() (assume 45.0 liters used)
     * 7. Display all results with appropriate labels
     *
     * This demonstrates METHOD COMPOSITION - methods calling other methods!
     *
     * EXAMPLE STRUCTURE:
     * double start = getStartingOdometer();
     * double end = getEndingOdometer();
     * double distance = calculateDistance(start, end);
     * ... (continue with other calculations)
     * ... (then display all results)
     */
    public void displayDistanceReport() {
        // TODO: Implement the complete distance report
        // Step 1: Get odometer readings
        // Step 2: Calculate distance
        // Step 3: Calculate speed (use 5.5 hours)
        // Step 4: Convert distance to kilometers
        // Step 5: Calculate fuel efficiency (use 45.0 liters)
        // Step 6: Display all results with labels

        System.out.println("Distance Report:");
        // TODO: Add your calculations and display statements here

    }

    // ======================================================================
    // KEY LEARNING POINTS
    // ======================================================================
    //
    // RETURN vs. PRINT:
    // - Methods that CALCULATE should RETURN values
    // - Methods that DISPLAY should PRINT values
    // - Returning makes results flexible and reusable
    //
    // EXAMPLE:
    // calculateSpeed() returns a value (flexible - can be used anywhere)
    // displayDistanceReport() prints values (specific - just displays)
    //
    // ======================================================================

    // ======================================================================
    // REFLECTION QUESTIONS (Answer these after completing the exercise)
    // ======================================================================
    //
    // 1. Why does calculateDistance() return a value instead of printing it?
    //    Think about: reusability, what if we need the distance for other calculations?
    //
    // 2. What happens if you call calculateSpeed() but don't store the result?
    //    Think about: the value is calculated but then lost
    //
    // 3. Could you combine all calculations into one big method?
    //    What would be the disadvantages?
    //    Think about: testing, reusability, clarity
    //
    // ======================================================================
}
