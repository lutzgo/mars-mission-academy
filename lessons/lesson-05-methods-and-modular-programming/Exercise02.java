/**
 * Übung 2: Rover Distance Calculations
 * Sol 179-188 (10 Sols)
 *
 * Lernfokus:
 * - Methods with return values (no parameters)
 * - Methods with both parameters and return values
 * - Using return values in calculations
 * - Distinguishing return vs print
 *
 * Time Estimate: 35-45 Minuten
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

        // ZU ERLEDIGEN: Vervollständige den Hauptmethode by calling displayDistanceReport()
        rover.displayDistanceReport();

        System.out.println("\n================================================");
        System.out.println("[SOL 188] DISTANCE ANALYSIS COMPLETE");
    }

    // ======================================================================
    // EXAMPLE METHODS (Study these patterns!)
    // ======================================================================

    /**
     * EXAMPLE: Get starting odometer Messwert
     *
     * WHY this returns a value:
     * - The Ergebnis can be stored in a variable
     * - The Ergebnis can be used in other calculations
     * - Separates data retrieval from data display
     *
     * @return Starting odometer Messwert in Meter
     */
    public double getStartingOdometer() {
        return 123456.78;  // Starting Messwert in Meter
    }

    /**
     * EXAMPLE: Berechne distance traveled
     *
     * WHY this returns a value instead of printing:
     * - Ergebnis can be reused (calculate speed, fuel efficiency, etc.)
     * - Separates calculation from display
     * - Follows "Berechne = return, Zeige an = print" principle
     *
     * @param start Starting odometer Messwert
     * @param end Ending odometer Messwert
     * @return Distance traveled in Meter
     */
    public double calculateDistance(double start, double end) {
        return end - start;  // Gib zurück computed Ergebnis
    }

    // ======================================================================
    // TODO SECTION: IMPLEMENT THESE METHODS
    // ======================================================================

    /**
     * TODO 2.1: Implementiere this method to return ending odometer Messwert
     *
     * This method returns the ending odometer value (no parameters needed).
     *
     * Expected Gib zurück Value: 123856.45 Meter
     *
     * HINWEIS: Follow the same pattern as getStartingOdometer() above
     *
     * WHY no parameters:
     * - We're returning a fixed data point (the ending Messwert)
     * - No input needed to determine this value
     *
     * @return Ending odometer Messwert in Meter
     */
    public double getEndingOdometer() {
        // ZU ERLEDIGEN: Gib zurück the ending odometer value: 123856.45

        return 0.0;  // Replace this with correct return statement
    }

    /**
     * TODO 2.2: Berechne average speed
     *
     * Formula: speed = distance / time
     *
     * WHY return instead of print:
     * - Ergebnis can be used in further calculations
     * - Can be displayed in different formats
     * - More flexible and reusable
     *
     * HINWEIS: Follow the pattern from calculateDistance() above
     *
     * @param distance Distance traveled in Meter
     * @param time Time elapsed in hours
     * @return Average speed in Meter per hour
     */
    public double calculateSpeed(double distance, double time) {
        // ZU ERLEDIGEN: Berechne and return speed (distance / time)

        return 0.0;  // Replace this with correct calculation
    }

    /**
     * TODO 2.3: Convert Meter to kilometers
     *
     * Formula: kilometers = Meter / 1000
     *
     * WHY a separate method:
     * - Unit conversion is a specific calculation
     * - Reusable for any meter value
     * - Makes code more readable
     *
     * @param Meter Distance in Meter
     * @return Distance in kilometers
     */
    public double convertMetersToKilometers(double meters) {
        // ZU ERLEDIGEN: Convert Meter to kilometers and return Ergebnis

        return 0.0;  // Replace this with correct calculation
    }

    /**
     * TODO 2.4: Berechne fuel efficiency
     *
     * Formula: efficiency = distance / fuel (meters per liter)
     *
     * WHY return the value:
     * - Efficiency metric can be analyzed, compared, displayed
     * - Caller decides what to do with the Ergebnis
     *
     * @param distance Distance traveled in Meter
     * @param fuelUsed Fuel consumed in liters
     * @return Fuel efficiency in Meter per liter
     */
    public double calculateFuelEfficiency(double distance, double fuelUsed) {
        // ZU ERLEDIGEN: Berechne and return fuel efficiency

        return 0.0;  // Replace this with correct calculation
    }

    /**
     * TODO 2.5: Generate vollständig distance report
     *
     * This method should:
     * 1. Call getStartingOdometer() and store the Ergebnis
     * 2. Call getEndingOdometer() and store the Ergebnis
     * 3. Call calculateDistance() with both odometer Messwerte
     * 4. Call calculateSpeed() with distance and time (assume 5.5 hours)
     * 5. Call convertMetersToKilometers() with the distance
     * 6. Call calculateFuelEfficiency() (assume 45.0 liters used)
     * 7. Zeige an all Ergebniss with appropriate labels
     *
     * Dies demonstriert METHOD COMPOSITION - Methoden calling other Methoden!
     *
     * EXAMPLE STRUCTURE:
     * double start = getStartingOdometer();
     * double end = getEndingOdometer();
     * double distance = calculateDistance(start, end);
     * ... (continue with other calculations)
     * ... (then display all Ergebniss)
     */
    public void displayDistanceReport() {
        // ZU ERLEDIGEN: Implementiere the vollständig distance report
        // Step 1: Get odometer Messwerte
        // Step 2: Berechne distance
        // Step 3: Berechne speed (use 5.5 hours)
        // Step 4: Convert distance to kilometers
        // Step 5: Berechne fuel efficiency (use 45.0 liters)
        // Step 6: Zeige an all Ergebniss with labels

        System.out.println("Distance Report:");
        // ZU ERLEDIGEN: Add your calculations and display statements here

    }

    // ======================================================================
    // KEY LEARNING POINTS
    // ======================================================================
    //
    // RETURN vs. PRINT:
    // - Methods that CALCULATE should RETURN values
    // - Methods that DISPLAY should PRINT values
    // - Returning makes Ergebniss flexible and reusable
    //
    // EXAMPLE:
    // calculateSpeed() returns a value (flexible - can be used anywhere)
    // displayDistanceReport() prints values (specific - just displays)
    //
    // ======================================================================

    // ======================================================================
    // REFLEXIONSFRAGEN (Answer these after completing the exercise)
    // ======================================================================
    //
    // 1. Why does calculateDistance() return a value instead of printing it?
    //    Think about: reusability, what if wir brauchen the distance for other calculations?
    //
    // 2. What happens if you call calculateSpeed() but don't store the Ergebnis?
    //    Think about: the value is calculated but then lost
    //
    // 3. Could you combine all calculations into one big method?
    //    What would be the disadvantages?
    //    Think about: testing, reusability, clarity
    //
    // ======================================================================
}
