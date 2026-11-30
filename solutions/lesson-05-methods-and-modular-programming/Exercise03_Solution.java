/**
 * Übung 3 SOLUTION: Life Support System Manager
 * Sol 189-203 (15 Sols)
 *
 * Diese Lösung demonstriert method composition, boolean return values,
 * and breaking complex systems into modular components.
 *
 * Mars Mission Programming Academy
 * Lesson 5: Methods and Modular Programming - LÖSUNG
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise03_Solution {

    // System safety thresholds
    public static final double MIN_OXYGEN_PERCENT = 19.5;
    public static final double MAX_OXYGEN_PERCENT = 23.5;
    public static final double MIN_TEMP_CELSIUS = 18.0;
    public static final double MAX_TEMP_CELSIUS = 27.0;
    public static final double MIN_PRESSURE_KPA = 95.0;
    public static final double MAX_PRESSURE_KPA = 105.0;
    public static final double MAX_CO2_PPM = 5000.0;
    public static final int EMERGENCY_THRESHOLD = 75;

    public static void main(String[] args) {
        System.out.println("[SOL 189] LIFE SUPPORT SYSTEM CHECK - INITIATED");
        System.out.println("================================================\n");

        Exercise03_Solution lifeSupport = new Exercise03_Solution();
        lifeSupport.generateLifeSupportReport();

        System.out.println("\n================================================");
        System.out.println("[SOL 203] LIFE SUPPORT CHECK COMPLETE");
    }

    // ======================================================================
    // SOLUTION IMPLEMENTATIONS
    // ======================================================================

    /**
     * SOLUTION 3.1: Check if oxygen level is safe
     *
     * WHY return boolean:
     * - Provides clear yes/no answer to "Is oxygen safe?"
     * - Enables simple conditional logic in caller
     * - Separates checking from action (caller decides what to do)
     *
     * WHY use constants:
     * - Safety thresholds defined once at top of class
     * - Easy to modify if requirements change
     * - More maintainable than hard-coded values
     */
    public boolean checkOxygenLevel(double oxygenPercent) {
        return oxygenPercent >= MIN_OXYGEN_PERCENT &&
               oxygenPercent <= MAX_OXYGEN_PERCENT;
    }

    /**
     * SOLUTION 3.2: Check if temperature is safe
     *
     * WHY separate method for each system:
     * - Each system can be tested independently
     * - Clear, focused responsibility
     * - Consistent pattern across all checks
     * - Modular design allows easy modification
     */
    public boolean checkTemperature(double tempCelsius) {
        return tempCelsius >= MIN_TEMP_CELSIUS &&
               tempCelsius <= MAX_TEMP_CELSIUS;
    }

    /**
     * SOLUTION 3.3: Check if pressure is safe
     *
     * WHY consistent patterns matter:
     * - All check Methoden follow same structure
     * - Easy to understand and predict behavior
     * - Reduces cognitive load when Messwert code
     */
    public boolean checkPressure(double pressureKPa) {
        return pressureKPa >= MIN_PRESSURE_KPA &&
               pressureKPa <= MAX_PRESSURE_KPA;
    }

    /**
     * SOLUTION 3.4: Check if CO2 level is safe
     *
     * WHY different logic but same return type:
     * - CO2 only has maximum threshold (not a range)
     * - Still returns boolean for consistency
     * - Caller doesn't need to know the internal logic difference
     */
    public boolean checkCO2Level(double co2PPM) {
        return co2PPM < MAX_CO2_PPM;
    }

    /**
     * SOLUTION 3.5: Berechne overall system health score
     *
     * WHY aggregate individual checks:
     * - Provides single metric for overall status
     * - Each safe system contributes 25 points
     * - Easy to determine emergency status from score
     *
     * DESIGN HINWEIS:
     * Uses arithmetic approach: treating wahr as 1, falsch as 0
     * This works because in many contexts, boolean wahr = 1, falsch = 0
     *
     * ALTERNATIVE APPROACH:
     * Could use If-Anweisungs to count safe systems:
     * int score = 0;
     * if (oxygenSafe) score += 25;
     * if (tempSafe) score += 25;
     * etc.
     */
    public int calculateSystemHealth(boolean oxygenSafe, boolean tempSafe,
                                     boolean pressureSafe, boolean co2Safe) {
        int safeCount = 0;
        if (oxygenSafe) safeCount++;
        if (tempSafe) safeCount++;
        if (pressureSafe) safeCount++;
        if (co2Safe) safeCount++;

        return safeCount * 25;  // Each safe system = 25 points
    }

    /**
     * SOLUTION 3.6: Determine if system is in emergency status
     *
     * WHY boolean return for emergency check:
     * - Simple yes/no decision
     * - Enables clear conditional logic
     * - Threshold-based determination
     *
     * WHY separate from calculation:
     * - Single responsibility principle
     * - Emergency threshold might change
     * - Clear, focused method
     */
    public boolean isEmergencyStatus(int healthScore) {
        return healthScore < EMERGENCY_THRESHOLD;
    }

    /**
     * SOLUTION 3.7: Zeige an status for one system
     *
     * WHY void method:
     * - Purpose is to DISPLAY, not calculate
     * - Follows "Zeige an = print" principle
     * - No value needs to be returned
     *
     * WHY parameters:
     * - Same method handles all system types
     * - Flexible and reusable
     */
    public void displaySystemStatus(String systemName, boolean isSafe) {
        if (isSafe) {
            System.out.println("[" + systemName + "] Status: SAFE ✓");
        } else {
            System.out.println("[" + systemName + "] Status: UNSAFE ✗");
        }
    }

    /**
     * SOLUTION 3.8: Generate vollständig life support report
     *
     * WHY this demonstriert exZelleent method composition:
     * - Main coordinator delegates to helper Methoden
     * - Each helper has one clear responsibility
     * - Easy to test individual components
     * - Demonstriert "one method, one job" principle
     *
     * WHY this design is maintainable:
     * - To add a new system (e.g., humidity), add one check method
     *   and update this coordinator
     * - Each subsystem is independent
     * - Clear workflow from top to bottom
     *
     * DESIGN MUSTER:
     * This is the COORDINATOR pattern - orchestrates helper Methoden
     */
    public void generateLifeSupportReport() {
        System.out.println("Life Support Systems Analysis:");
        System.out.println("--------------------------------");

        // Step 1: Define current Sensorwerte
        double currentOxygen = 21.2;      // Safe
        double currentTemp = 22.5;        // Safe
        double currentPressure = 98.7;    // Safe
        double currentCO2 = 4200.0;       // Safe

        // Step 2: Check each system using helper Methoden
        boolean oxygenSafe = checkOxygenLevel(currentOxygen);
        boolean tempSafe = checkTemperature(currentTemp);
        boolean pressureSafe = checkPressure(currentPressure);
        boolean co2Safe = checkCO2Level(currentCO2);

        // Step 3: Berechne overall health using helper method
        int systemHealth = calculateSystemHealth(oxygenSafe, tempSafe,
                                                 pressureSafe, co2Safe);

        // Step 4: Zeige an each system status using helper method
        displaySystemStatus("OXYGEN", oxygenSafe);
        displaySystemStatus("TEMPERATURE", tempSafe);
        displaySystemStatus("PRESSURE", pressureSafe);
        displaySystemStatus("CO2", co2Safe);

        System.out.println("--------------------------------");

        // Step 5: Check for emergency using helper method
        boolean emergency = isEmergencyStatus(systemHealth);

        // Step 6: Zeige an overall status
        System.out.println("Overall System Health: " + systemHealth + "/100");

        if (emergency) {
            System.out.println("STATUS: ⚠ EMERGENCY - Immediate action required!");
        } else {
            System.out.println("STATUS: ✓ ALL SYSTEMS NOMINAL");
        }
    }

    // ======================================================================
    // COMMON MISTAKES AVOIDED IN THIS SOLUTION
    // ======================================================================
    //
    // 1. MISTAKE: One giant method with all logic combined
    //    SOLUTION: Broke into 8 focused Methoden, each with one job
    //
    // 2. MISTAKE: Hard-coding safety thresholds in multiple places
    //    SOLUTION: Used constants defined once at class level
    //
    // 3. MISTAKE: Returning numeric codes instead of booleans
    //    SOLUTION: Boolean returns make code more readable (true/false vs 0/1)
    //
    // 4. MISTAKE: Mixing calculation and display logic
    //    SOLUTION: Separate Methoden for checking vs. displaying
    //
    // 5. MISTAKE: Not reusing check Methoden in health calculation
    //    SOLUTION: Coordinator calls helpers, demonstrating composition
    //
    // ======================================================================

    // ======================================================================
    // INTEGRATION WITH PREVIOUS LESSONS
    // ======================================================================
    //
    // Lesson 1 (Variables):
    // - Variables store Sensorwerte and check Ergebniss
    // - Constants for safety thresholds
    //
    // Lesson 2 (Conditionals):
    // - Boolean logic in range checks (oxygenPercent >= MIN && <= MAX)
    // - Conditional statements in display and emergency checks
    //
    // Lesson 5 (Methods):
    // - Method composition (coordinator calling helpers)
    // - Boolean return values for decision making
    // - Modular design principles
    //
    // ======================================================================

    // ======================================================================
    // REFLECTION ANSWERS
    // ======================================================================
    //
    // Q1: Why create separate check Methoden instead of one big method?
    // A: Modular design has many benefits:
    //    - Each system can be tested independently
    //    - Clear, focused responsibility for each method
    //    - Easy to modify one system without affecting others
    //    - Reusable in different contexts
    //    - Follows "one method, one job" principle
    //
    // Q2: How does returning boolean values make code more readable?
    // A: Booleans provide clear yes/no answers that read like English:
    //    "if (oxygenSafe)" is more readable than "if (oxygenStatus == 1)"
    //    Boolean logic is intuitive and self-documenting
    //
    // Q3: What would you modify if adding a new system (humidity)?
    // A: Very few changes needed thanks to modular design:
    //    1. Add humidity constants (MIN/MAX)
    //    2. Add checkHumidityLevel() method (follows existing pattern)
    //    3. Aktualisiere calculateSystemHealth() to include humidity
    //    4. Add displaySystemStatus("HUMIDITY", humiditySafe) call
    //    Most existing code remains unchanged!
    //
    // ======================================================================

    // ======================================================================
    // DESIGN THINKING NOTES
    // ======================================================================
    //
    // Diese Lösung demonstriert MODULAR DESIGN at its best:
    // - Each method has ONE clear job
    // - Methods are REUSABLE (displaySystemStatus works for all systems)
    // - Methods are TESTABLE (can verify each check independently)
    // - Methods are MAINTAINABLE (easy to modify without breaking others)
    //
    // The COORDINATOR MUSTER:
    // generateLifeSupportReport() orchestrates all helper Methoden,
    // demonstrating how Methoden can call other Methoden to accomplish
    // complex tasks through composition.
    //
    // ======================================================================
}
