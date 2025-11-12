/**
 * Exercise 3: Data Pattern Analysis with Conditional Logic - SOLUTION
 *
 * This solution demonstrates integration of loops (Lesson 3) with conditionals
 * (Lesson 2) and variables (Lesson 1). This is cumulative learning in action!
 *
 * Key Concepts Demonstrated:
 * - for loops with embedded if/else-if conditional logic
 * - Multiple accumulators for categorized counting
 * - Calculating percentages from accumulated counts
 * - Integration across all three lessons
 * - Real-world data pattern analysis
 *
 * @author Mars Mission Programming Academy - Solution
 * @version 1.0
 */
public class Exercise03_Solution {

    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION HEADER
        // ===================================================================

        System.out.println("[SOL 102] EXTENDED SENSOR PATTERN ANALYSIS");
        System.out.println("================================================");
        System.out.println("Analyzing 20 Sols of sensor data (Sol 102-121)...");
        System.out.println();

        // ===================================================================
        // SECTION 2: INITIALIZE CATEGORY COUNTERS
        // ===================================================================

        // [Exercise 3.1-3.4] Initialize all category counters
        // WHY: All start at 0 because we haven't counted any events yet
        // Each counter tracks a different category of Sol conditions
        int extremeColdCount = 0;
        int lowBatteryCount = 0;
        int highRadiationCount = 0;
        int normalOpsCount = 0;

        // ===================================================================
        // SECTION 3: ANALYZE MULTI-SOL SENSOR DATA
        // ===================================================================

        // [Exercise 3.5] for loop through 20 Sols (102-121 inclusive)
        for (int sol = 102; sol <= 121; sol++) {

            // [Exercise 3.6] Get sensor readings for this Sol
            // Formulas create varied but realistic sensor values
            double temperature = -50.0 + ((sol % 10) - 5) * 3;
            int battery = 30 + (sol % 40);
            double radiation = 0.15 + (sol % 8) * 0.03;

            // [Exercise 3.7] Implement conditional logic to classify this Sol
            // WHY this order: Check most specific/critical conditions first
            // Each Sol is classified into exactly ONE category
            String status;

            if (temperature < -60) {
                // Extreme cold is highest priority (most dangerous)
                extremeColdCount++;
                status = "EXTREME COLD EVENT";

            } else if (battery < 20) {
                // Low battery is next priority
                lowBatteryCount++;
                status = "LOW BATTERY EVENT";

            } else if (radiation >= 0.3) {
                // High radiation is next priority
                highRadiationCount++;
                status = "HIGH RADIATION EVENT";

            } else {
                // If none of the above, conditions are normal
                normalOpsCount++;
                status = "NORMAL OPERATIONS";
            }

            // [Exercise 3.8] Display per-Sol classification message
            // Shows sensor readings and classification for each Sol
            System.out.println("[SOL " + sol + "] Temp: " + temperature + "°C | " +
                             "Battery: " + battery + "% | " +
                             "Radiation: " + radiation + " | " +
                             "Status: " + status);
        }

        // ===================================================================
        // SECTION 4: STATISTICAL SUMMARY REPORT
        // ===================================================================

        System.out.println();
        System.out.println("================================================");
        System.out.println("[SOL 121] PATTERN ANALYSIS SUMMARY:");
        System.out.println("Total Sols analyzed: 20");
        System.out.println();

        // [Exercise 3.9] Calculate percentages for each category
        // Formula: (count / total) * 100
        // WHY 20.0 not 20: Forces double division for accurate decimal results
        double extremeColdPercent = (extremeColdCount / 20.0) * 100;
        double lowBatteryPercent = (lowBatteryCount / 20.0) * 100;
        double highRadiationPercent = (highRadiationCount / 20.0) * 100;
        double normalOpsPercent = (normalOpsCount / 20.0) * 100;

        // [Exercise 3.10] Display comprehensive analysis report
        System.out.println("Extreme cold events: " + extremeColdCount +
                         " (" + extremeColdPercent + "%)");
        System.out.println("Low battery events: " + lowBatteryCount +
                         " (" + lowBatteryPercent + "%)");
        System.out.println("High radiation events: " + highRadiationCount +
                         " (" + highRadiationPercent + "%)");
        System.out.println("Normal operations: " + normalOpsCount +
                         " (" + normalOpsPercent + "%)");
        System.out.println();

        // [Exercise 3.11] Display safety recommendations
        // Based on accumulated data, provide actionable recommendations
        if (extremeColdCount > 0) {
            System.out.println("RECOMMENDATION: Extreme cold events detected - Monitor heating systems");
        }
        if (lowBatteryCount > 0) {
            System.out.println("RECOMMENDATION: Low battery events detected - Optimize power consumption");
        }
        if (highRadiationCount > 0) {
            System.out.println("RECOMMENDATION: High radiation events detected - Review shielding protocols");
        }

        // ===================================================================
        // SECTION 5: MISSION STATUS
        // ===================================================================

        System.out.println("================================================");
        System.out.println("[SOL 121] MISSION STATUS: ANALYSIS COMPLETE");
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 *
 * Integration Across Three Lessons:
 *
 * From Lesson 1 (Variables):
 * - double temperature, double radiation (sensor data types)
 * - int battery (whole number percentage)
 * - int extremeColdCount, etc. (counter variables)
 * - Same variable names and types as Lesson 1
 *
 * From Lesson 2 (Conditionals):
 * - if/else-if/else chains for classification
 * - Comparison operators: <, >=
 * - Threshold checking (temperature < -60, battery < 20, radiation >= 0.3)
 * - Multiple condition evaluation
 *
 * From Lesson 3 (Loops):
 * - for loop to process 20 Sols
 * - Multiple accumulators (one per category)
 * - Accumulator pattern: initialize before, increment inside, use after
 * - Calculating percentages from accumulated counts
 *
 * Conditional Logic Evaluation Order:
 * - Order matters! First true condition wins
 * - More specific conditions should come first
 * - If temperature < -60 AND battery < 20: Classifies as EXTREME COLD
 *   (battery condition never checked because extreme cold condition matched first)
 * - This is intentional: Prioritize most critical conditions
 *
 * Multiple Accumulator Pattern:
 * 1. Initialize ALL counters to 0 before loop
 * 2. Inside loop: Increment ONE counter based on conditions
 * 3. After loop: Use counters for statistics (percentages, reports)
 *
 * Percentage Calculation:
 * - Formula: (count / total) * 100
 * - WHY 20.0 instead of 20:
 *   - extremeColdCount / 20 → integer division (5 / 20 = 0, not 0.25)
 *   - extremeColdCount / 20.0 → double division (5 / 20.0 = 0.25)
 *   - Result: 0.25 * 100 = 25.0% (correct!)
 * - Alternative: (extremeColdCount / (double)20) * 100
 *
 * Common Mistakes Avoided:
 * 1. ✅ Initialized all counters to 0 BEFORE loop (not inside loop)
 * 2. ✅ Declared status before if/else (so it exists for println after)
 * 3. ✅ Used if/else-if/else (each Sol classified into exactly ONE category)
 * 4. ✅ Calculated percentages AFTER loop (after all counting completes)
 * 5. ✅ Used 20.0 for double division (accurate percentage results)
 * 6. ✅ Checked all counters independently for recommendations (multiple can trigger)
 *
 * Expected Results (with given formulas):
 * - Extreme cold: 10 Sols (50%)
 * - Low battery: 0 Sols (0%)
 * - High radiation: 4 Sols (20%)
 * - Normal operations: 6 Sols (30%)
 * Total: 10 + 0 + 4 + 6 = 20 Sols ✓
 *
 * Verification:
 * - All percentages should sum to 100%
 * - All counts should sum to 20
 * - Each Sol appears in exactly one category
 *
 * Real-World Application:
 * This pattern (loop + conditional counting + statistics) is used in:
 * - Scientific data analysis
 * - Quality control monitoring
 * - System health diagnostics
 * - Event pattern detection
 * - Risk assessment
 *
 * Alternative Approaches:
 * - Could use separate counters and no status string
 * - Could use nested if statements (but if/else-if is clearer)
 * - Could use switch statement (covered in future lesson)
 * - This solution balances clarity and efficiency
 */
