/**
 * Exercise 3: Data Pattern Analysis with Conditional Logic
 *
 * PROGRESSION: Complete Exercise02.java before starting. This is Exercise 3 of 4.
 *              After completing this, optionally move on to Exercise04_Extension.java.
 *
 * Mission Context: The rover must analyze extended sensor data to identify
 * concerning patterns over time: dangerous temperatures, low battery periods,
 * and high radiation events. This requires combining loop iteration with
 * conditional decision-making to categorize and count different event types.
 *
 * INTEGRATION NOTE: This exercise combines concepts from all three lessons!
 * - Lesson 1: Variables (temperature, battery, radiation)
 * - Lesson 2: Conditionals (if/else-if chains, thresholds)
 * - Lesson 3: Loops (for loop with multiple accumulators)
 *
 * Learning Focus:
 * - Integrating for loops with if/else conditionals
 * - Multiple accumulators for different categories
 * - Conditional counting and classification
 * - Calculating percentages and statistics
 * - Comprehensive data reporting
 *
 * Estimated Time: 25-30 minutes
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise03 {

    /**
     * Main method - Analyze sensor data patterns over extended time period.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION HEADER
        // ===================================================================
        // This section is provided - displays mission information

        System.out.println("[SOL 102] EXTENDED SENSOR PATTERN ANALYSIS");
        System.out.println("================================================");
        System.out.println("Analyzing 20 Sols of sensor data (Sol 102-121)...");
        System.out.println();

        // ===================================================================
        // SECTION 2: INITIALIZE CATEGORY COUNTERS
        // ===================================================================
        // You'll need separate counters for each category of event.
        // All counters must be initialized to 0 before the loop starts.

        // TODO: [Exercise 3.1] Declare and initialize an int variable named
        //       'extremeColdCount' and set it to 0
        //       This counts Sols with temperature < -60°C


        // TODO: [Exercise 3.2] Declare and initialize an int variable named
        //       'lowBatteryCount' and set it to 0
        //       This counts Sols with battery < 20%


        // TODO: [Exercise 3.3] Declare and initialize an int variable named
        //       'highRadiationCount' and set it to 0
        //       This counts Sols with radiation >= 0.3


        // TODO: [Exercise 3.4] Declare and initialize an int variable named
        //       'normalOpsCount' and set it to 0
        //       This counts Sols with normal conditions


        // ===================================================================
        // SECTION 3: ANALYZE MULTI-SOL SENSOR DATA
        // ===================================================================
        // Your task: Process 20 Sols of data (Sol 102 to 121) and classify each
        // Sol based on sensor readings.

        // TODO: [Exercise 3.5] Write a for loop to process Sol 102 through Sol 121
        //       Initialization: int sol = 102
        //       Condition: sol <= 121
        //       Increment: sol++


            // Simulate sensor readings for this Sol
            // (These formulas create varied but realistic values)

            // TODO: [Exercise 3.6] Get sensor readings for this Sol:
            //       Declare these three variables with these formulas:
            //
            //       double temperature = -50.0 + ((sol % 10) - 5) * 3;
            //       int battery = 30 + (sol % 40);
            //       double radiation = 0.15 + (sol % 8) * 0.03;
            //
            //       (Copy these three lines - these simulate realistic sensor data)




            // Now classify this Sol based on the sensor readings
            // Use Lesson 2 conditional logic with if/else-if chain!

            // TODO: [Exercise 3.7] Implement conditional logic to classify this Sol
            //       Use an if/else-if/else chain to check conditions IN THIS ORDER:
            //
            //       1. if temperature < -60
            //          - Increment extremeColdCount
            //          - Set String status = "EXTREME COLD EVENT"
            //
            //       2. else if battery < 20
            //          - Increment lowBatteryCount
            //          - Set String status = "LOW BATTERY EVENT"
            //
            //       3. else if radiation >= 0.3
            //          - Increment highRadiationCount
            //          - Set String status = "HIGH RADIATION EVENT"
            //
            //       4. else
            //          - Increment normalOpsCount
            //          - Set String status = "NORMAL OPERATIONS"
            //
            //       HINT: Declare String status before the if statement, then
            //             assign it inside each branch

            String status;  // Declare here, assign in if/else blocks








            // TODO: [Exercise 3.8] Display per-Sol classification message
            //       Format: "[SOL " + sol + "] Temp: " + temperature + "°C | Battery: " + battery + "% | Radiation: " + radiation + " | Status: " + status
            //       This shows the sensor readings and classification for each Sol


        // End of for loop

        // ===================================================================
        // SECTION 4: STATISTICAL SUMMARY REPORT
        // ===================================================================
        // Now calculate statistics from the accumulated category counts.

        System.out.println();
        System.out.println("================================================");
        System.out.println("[SOL 121] PATTERN ANALYSIS SUMMARY:");
        System.out.println("Total Sols analyzed: 20");
        System.out.println();

        // TODO: [Exercise 3.9] Calculate percentages for each category
        //       For each category, calculate: (count / 20.0) * 100
        //
        //       IMPORTANT: Use 20.0 (not 20) for double division!
        //
        //       Declare these four double variables:
        //       - extremeColdPercent
        //       - lowBatteryPercent
        //       - highRadiationPercent
        //       - normalOpsPercent
        //
        //       Calculate each using the formula above





        // TODO: [Exercise 3.10] Display the comprehensive analysis report
        //       Display four lines showing count and percentage for each category:
        //
        //       "Extreme cold events: " + extremeColdCount + " (" + extremeColdPercent + "%)"
        //       "Low battery events: " + lowBatteryCount + " (" + lowBatteryPercent + "%)"
        //       "High radiation events: " + highRadiationCount + " (" + highRadiationPercent + "%)"
        //       "Normal operations: " + normalOpsCount + " (" + normalOpsPercent + "%)"





        System.out.println();

        // TODO: [Exercise 3.11] Display safety recommendations based on the data
        //       Add some conditional recommendations. For example:
        //
        //       if (extremeColdCount > 0) {
        //           System.out.println("RECOMMENDATION: Extreme cold events detected - Monitor heating systems");
        //       }
        //
        //       Add similar recommendations for lowBatteryCount and highRadiationCount





        // ===================================================================
        // SECTION 5: MISSION STATUS
        // ===================================================================
        // This section is provided - displays final status

        System.out.println("================================================");
        System.out.println("[SOL 121] MISSION STATUS: ANALYSIS COMPLETE");
    }
}

/*
 * EXPECTED OUTPUT (when all TODOs are completed):
 * ================================================
 * [SOL 102] EXTENDED SENSOR PATTERN ANALYSIS
 * ================================================
 * Analyzing 20 Sols of sensor data (Sol 102-121)...
 *
 * [SOL 102] Temp: -56.0°C | Battery: 32% | Radiation: 0.21 | Status: NORMAL OPERATIONS
 * [SOL 103] Temp: -59.0°C | Battery: 33% | Radiation: 0.24 | Status: NORMAL OPERATIONS
 * [SOL 104] Temp: -62.0°C | Battery: 34% | Radiation: 0.27 | Status: EXTREME COLD EVENT
 * [SOL 105] Temp: -65.0°C | Battery: 35% | Radiation: 0.3 | Status: EXTREME COLD EVENT
 * [SOL 106] Temp: -68.0°C | Battery: 36% | Radiation: 0.33 | Status: EXTREME COLD EVENT
 * [SOL 107] Temp: -65.0°C | Battery: 37% | Radiation: 0.36 | Status: EXTREME COLD EVENT
 * [SOL 108] Temp: -62.0°C | Battery: 38% | Radiation: 0.39 | Status: EXTREME COLD EVENT
 * [SOL 109] Temp: -59.0°C | Battery: 39% | Radiation: 0.27 | Status: NORMAL OPERATIONS
 * [SOL 110] Temp: -56.0°C | Battery: 30% | Radiation: 0.3 | Status: HIGH RADIATION EVENT
 * [SOL 111] Temp: -53.0°C | Battery: 31% | Radiation: 0.33 | Status: HIGH RADIATION EVENT
 * [SOL 112] Temp: -56.0°C | Battery: 32% | Radiation: 0.21 | Status: NORMAL OPERATIONS
 * [SOL 113] Temp: -59.0°C | Battery: 33% | Radiation: 0.24 | Status: NORMAL OPERATIONS
 * [SOL 114] Temp: -62.0°C | Battery: 34% | Radiation: 0.27 | Status: EXTREME COLD EVENT
 * [SOL 115] Temp: -65.0°C | Battery: 35% | Radiation: 0.3 | Status: EXTREME COLD EVENT
 * [SOL 116] Temp: -68.0°C | Battery: 36% | Radiation: 0.33 | Status: EXTREME COLD EVENT
 * [SOL 117] Temp: -65.0°C | Battery: 37% | Radiation: 0.36 | Status: EXTREME COLD EVENT
 * [SOL 118] Temp: -62.0°C | Battery: 38% | Radiation: 0.39 | Status: EXTREME COLD EVENT
 * [SOL 119] Temp: -59.0°C | Battery: 39% | Radiation: 0.27 | Status: NORMAL OPERATIONS
 * [SOL 120] Temp: -56.0°C | Battery: 30% | Radiation: 0.3 | Status: HIGH RADIATION EVENT
 * [SOL 121] Temp: -53.0°C | Battery: 31% | Radiation: 0.33 | Status: HIGH RADIATION EVENT
 *
 * ================================================
 * [SOL 121] PATTERN ANALYSIS SUMMARY:
 * Total Sols analyzed: 20
 *
 * Extreme cold events: 10 (50.0%)
 * Low battery events: 0 (0.0%)
 * High radiation events: 4 (20.0%)
 * Normal operations: 6 (30.0%)
 *
 * RECOMMENDATION: Extreme cold events detected - Monitor heating systems
 * RECOMMENDATION: High radiation events detected - Review shielding protocols
 * ================================================
 * [SOL 121] MISSION STATUS: ANALYSIS COMPLETE
 *
 *
 * REFLECTION QUESTIONS:
 * =====================
 * After completing this exercise, think about these questions:
 *
 * 1. Why do we initialize all category counters to 0 before the loop starts?
 *    What would happen if you forgot to initialize one of them?
 *
 * 2. What would happen if you changed the order of the if/else-if conditions?
 *    For example, what if you checked battery first, then temperature?
 *    Would any Sols be classified differently?
 *
 * 3. How does this exercise combine concepts from all three lessons?
 *    - What did you use from Lesson 1 (Variables)?
 *    - What did you use from Lesson 2 (Conditionals)?
 *    - What did you use from Lesson 3 (Loops)?
 *
 * 4. If you wanted to track the TOTAL temperature across all 20 Sols
 *    (to calculate an average), what would you need to add?
 *    HINT: Think about Exercise 2's accumulator pattern
 *
 * 5. Why calculate percentages after the loop completes, not inside the loop?
 *
 * 6. The formula (count / 20.0) * 100 calculates percentages.
 *    Why use 20.0 instead of 20? What's the difference?
 *    HINT: This relates to integer vs. double division
 */
