/**
 * Exercise 3: Life Support System Manager
 * Sol 189-203 (15 Sols)
 *
 * Learning Focus:
 * - Breaking complex systems into multiple methods
 * - Methods calling other methods (composition)
 * - Coordinating multiple subsystems
 * - Integration with conditionals and loops from previous lessons
 *
 * Time Estimate: 45-60 minutes
 * Scaffolding Level: Light (20% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 5: Methods and Modular Programming
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise03 {

    // ======================================================================
    // SYSTEM SAFETY THRESHOLDS (Constants provided)
    // ======================================================================

    // Oxygen safety range (percentage)
    public static final double MIN_OXYGEN_PERCENT = 19.5;
    public static final double MAX_OXYGEN_PERCENT = 23.5;

    // Temperature safety range (Celsius)
    public static final double MIN_TEMP_CELSIUS = 18.0;
    public static final double MAX_TEMP_CELSIUS = 27.0;

    // Pressure safety range (kilopascals)
    public static final double MIN_PRESSURE_KPA = 95.0;
    public static final double MAX_PRESSURE_KPA = 105.0;

    // CO2 maximum safe level (parts per million)
    public static final double MAX_CO2_PPM = 5000.0;

    // Emergency threshold (health score below this triggers emergency)
    public static final int EMERGENCY_THRESHOLD = 75;

    // ======================================================================

    public static void main(String[] args) {
        System.out.println("[SOL 189] LIFE SUPPORT SYSTEM CHECK - INITIATED");
        System.out.println("================================================\n");

        Exercise03 lifeSupport = new Exercise03();

        // Generate comprehensive life support report
        lifeSupport.generateLifeSupportReport();

        System.out.println("\n================================================");
        System.out.println("[SOL 203] LIFE SUPPORT CHECK COMPLETE");
    }

    // ======================================================================
    // TODO SECTION: IMPLEMENT THESE METHODS
    // ======================================================================

    /**
     * TODO 3.1: Check if oxygen level is safe
     *
     * WHY return boolean:
     * - Provides clear yes/no answer
     * - Enables simple conditional logic in caller
     * - Separates checking from action
     *
     * HINT: Use conditional with && operator (Lesson 2: Conditionals)
     * Safe if: oxygenPercent >= MIN_OXYGEN_PERCENT && oxygenPercent <= MAX_OXYGEN_PERCENT
     *
     * @param oxygenPercent Current oxygen percentage
     * @return true if safe (between MIN and MAX), false otherwise
     */
    public boolean checkOxygenLevel(double oxygenPercent) {
        // TODO: Return true if oxygen level is in safe range, false otherwise

        return false;  // Replace with correct logic
    }

    /**
     * TODO 3.2: Check if temperature is safe
     *
     * WHY separate method:
     * - Each subsystem check is independent
     * - Can test each system separately
     * - Consistent pattern across all checks
     *
     * HINT: Follow same pattern as checkOxygenLevel()
     * Safe if temperature is between MIN_TEMP_CELSIUS and MAX_TEMP_CELSIUS
     *
     * @param tempCelsius Current temperature in Celsius
     * @return true if safe, false otherwise
     */
    public boolean checkTemperature(double tempCelsius) {
        // TODO: Return true if temperature is in safe range, false otherwise

        return false;  // Replace with correct logic
    }

    /**
     * TODO 3.3: Check if pressure is safe
     *
     * WHY modular design:
     * - Easy to modify individual system checks
     * - Clear separation of concerns
     * - Each method has one job
     *
     * HINT: Apply the established pattern
     * Safe if pressure is between MIN_PRESSURE_KPA and MAX_PRESSURE_KPA
     *
     * @param pressureKPa Current pressure in kilopascals
     * @return true if safe, false otherwise
     */
    public boolean checkPressure(double pressureKPa) {
        // TODO: Return true if pressure is in safe range, false otherwise

        return false;  // Replace with correct logic
    }

    /**
     * TODO 3.4: Check if CO2 level is safe
     *
     * NOTE: Different logic - CO2 is safe if BELOW maximum (not between two values)
     *
     * WHY consistent return type:
     * - All check methods return boolean
     * - Predictable behavior
     * - Easy to use in coordinator method
     *
     * HINT: Safe if co2PPM < MAX_CO2_PPM
     *
     * @param co2PPM Current CO2 level in parts per million
     * @return true if safe (below maximum), false otherwise
     */
    public boolean checkCO2Level(double co2PPM) {
        // TODO: Return true if CO2 is below maximum safe level, false otherwise

        return false;  // Replace with correct logic
    }

    /**
     * TODO 3.5: Calculate overall system health score
     *
     * WHY this method:
     * - Aggregates individual checks into single metric
     * - Provides overall status at a glance
     * - Each safe system contributes 25 points (4 systems = 100 points max)
     *
     * CALCULATION:
     * - Each safe system (true) = 25 points
     * - All safe (4 × 25) = 100 points
     * - 3 safe = 75 points
     * - 2 safe = 50 points, etc.
     *
     * HINT: Use conditionals to count how many systems are safe, multiply by 25
     * OR use arithmetic: treat true as 1, false as 0
     *
     * @param oxygenSafe Is oxygen level safe?
     * @param tempSafe Is temperature safe?
     * @param pressureSafe Is pressure safe?
     * @param co2Safe Is CO2 level safe?
     * @return Health score from 0 to 100
     */
    public int calculateSystemHealth(boolean oxygenSafe, boolean tempSafe,
                                     boolean pressureSafe, boolean co2Safe) {
        // TODO: Calculate and return health score (0-100)
        // Each safe system = 25 points

        return 0;  // Replace with correct calculation
    }

    /**
     * TODO 3.6: Determine if system is in emergency status
     *
     * WHY boolean return:
     * - Simple yes/no decision
     * - Enables clear conditional logic
     * - Threshold-based determination
     *
     * HINT: Emergency if healthScore < EMERGENCY_THRESHOLD (75)
     *
     * @param healthScore Current system health score (0-100)
     * @return true if emergency (health < 75), false otherwise
     */
    public boolean isEmergencyStatus(int healthScore) {
        // TODO: Return true if health score indicates emergency, false otherwise

        return false;  // Replace with correct logic
    }

    /**
     * TODO 3.7: Display status for one system
     *
     * WHY void method:
     * - This method displays, doesn't calculate
     * - Follows "Display = print" principle
     *
     * OUTPUT FORMAT:
     * If safe: [OXYGEN] Status: SAFE ✓
     * If unsafe: [OXYGEN] Status: UNSAFE ✗
     *
     * HINT: Use conditional to choose which message to print
     *
     * @param systemName Name of system (e.g., "OXYGEN", "TEMPERATURE")
     * @param isSafe Is the system safe?
     */
    public void displaySystemStatus(String systemName, boolean isSafe) {
        // TODO: Print system status with visual indicator
        // Use if-else to print SAFE ✓ or UNSAFE ✗

    }

    /**
     * TODO 3.8: Generate complete life support report
     *
     * This is the MAIN COORDINATOR method that demonstrates METHOD COMPOSITION.
     * It should call ALL the helper methods you implemented above!
     *
     * SUGGESTED STRUCTURE:
     *
     * Step 1: Define current sensor readings (use these sample values):
     *   - Current oxygen: 21.2%
     *   - Current temperature: 22.5°C
     *   - Current pressure: 98.7 kPa
     *   - Current CO2: 4200.0 PPM
     *
     * Step 2: Check each system (call check methods, store results)
     *   - Call checkOxygenLevel(), store result
     *   - Call checkTemperature(), store result
     *   - Call checkPressure(), store result
     *   - Call checkCO2Level(), store result
     *
     * Step 3: Calculate overall health
     *   - Call calculateSystemHealth() with all four boolean results
     *
     * Step 4: Display each system status
     *   - Call displaySystemStatus() for each of the four systems
     *
     * Step 5: Check for emergency
     *   - Call isEmergencyStatus() with health score
     *
     * Step 6: Display overall status
     *   - Print health score
     *   - Print emergency or normal status message
     *
     * WHY this design:
     * - Main method delegates to helpers (separation of concerns)
     * - Each helper has one clear responsibility
     * - Easy to test each component independently
     * - Demonstrates "one method, one job" principle
     */
    public void generateLifeSupportReport() {
        // TODO: Implement complete life support report following structure above

        System.out.println("Life Support Systems Analysis:");
        System.out.println("--------------------------------");

        // TODO: Step 1 - Define sensor readings

        // TODO: Step 2 - Check each system

        // TODO: Step 3 - Calculate overall health

        // TODO: Step 4 - Display each system status

        // TODO: Step 5 - Check for emergency

        // TODO: Step 6 - Display overall status

    }

    // ======================================================================
    // INTEGRATION NOTES
    // ======================================================================
    //
    // This exercise integrates concepts from previous lessons:
    // - Lesson 1 (Variables): Store sensor readings and check results
    // - Lesson 2 (Conditionals): Safety range checks, decision logic
    // - Lesson 5 (Methods): Modular design, method composition
    //
    // This demonstrates how methods organize complex logic into manageable pieces!
    //
    // ======================================================================

    // ======================================================================
    // REFLECTION QUESTIONS (Answer these after completing the exercise)
    // ======================================================================
    //
    // 1. Why create separate check methods for each system instead of one big method?
    //    Think about: testing, clarity, maintainability
    //
    // 2. How does returning boolean values make the code more readable?
    //    Think about: true/false vs. numeric codes, conditional logic
    //
    // 3. What would you need to modify if adding a new system (e.g., humidity)?
    //    Think about: how modular design makes changes easier
    //
    // ======================================================================
}
