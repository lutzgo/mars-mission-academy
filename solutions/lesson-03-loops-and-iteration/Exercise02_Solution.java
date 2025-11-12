/**
 * Exercise 2: Multi-Sol Sensor Data Processing - SOLUTION
 *
 * This solution demonstrates the accumulator pattern for processing multiple
 * data points and calculating statistics. This is a fundamental pattern used
 * throughout data processing and scientific computing.
 *
 * Key Concepts Demonstrated:
 * - for loop syntax with three parts (initialization; condition; increment)
 * - Accumulator pattern: initialize before, update inside, use after
 * - Calculating running totals and averages
 * - Off-by-one awareness (sol <= 101 includes Sol 101)
 * - Double division for accurate averages
 *
 * @author Mars Mission Programming Academy - Solution
 * @version 1.0
 */
public class Exercise02_Solution {

    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION HEADER
        // ===================================================================

        System.out.println("[SOL 92] MULTI-SOL TEMPERATURE ANALYSIS INITIATED");
        System.out.println("================================================");
        System.out.println("Processing temperature data from Sol 92 to Sol 101...");
        System.out.println();

        // ===================================================================
        // SECTION 2: INITIALIZE ACCUMULATORS
        // ===================================================================

        // [Exercise 2.1] Initialize temperature total accumulator
        // WHY: Start at 0.0 because we haven't accumulated any temperatures yet
        // Using double for decimal precision in temperature values
        double temperatureTotal = 0.0;

        // [Exercise 2.2] Initialize readings counter
        // WHY: Start at 0 because we haven't processed any readings yet
        // This tracks how many readings we process
        int readingsCount = 0;

        // ===================================================================
        // SECTION 3: PROCESS MULTI-SOL TEMPERATURE DATA
        // ===================================================================

        // [Exercise 2.3] for loop with three parts
        // Part 1 (initialization): int sol = 92 → Start at Sol 92
        // Part 2 (condition): sol <= 101 → Continue through Sol 101 (inclusive!)
        // Part 3 (increment): sol++ → Increment Sol by 1 each iteration
        //
        // WHY <= instead of <:
        // - sol <= 101 processes Sol 92, 93, 94, 95, 96, 97, 98, 99, 100, 101 (10 Sols)
        // - sol < 101 would stop at Sol 100 (only 9 Sols) - off-by-one error!
        for (int sol = 92; sol <= 101; sol++) {

            // [Exercise 2.4] Simulate temperature reading
            // Formula creates varied but realistic Mars temperatures
            // Result ranges from -45.0 to -41.0 °C
            double temperature = -45.0 + (sol % 5);

            // [Exercise 2.5] Display per-Sol processing message
            // Shows real-time progress as each Sol is processed
            // readingsCount + 1 shows "reading 1" (not "reading 0")
            System.out.println("[SOL " + sol + "] Processing reading " +
                             (readingsCount + 1) + ": " + temperature + " °C");

            // [Exercise 2.6] Add temperature to accumulator
            // WHY: Accumulate sum of all temperatures to calculate average later
            // += means: temperatureTotal = temperatureTotal + temperature
            temperatureTotal += temperature;

            // [Exercise 2.7] Increment readings counter
            // WHY: Track how many readings we've processed for average calculation
            readingsCount++;
        }

        // End of for loop - we've processed all 10 Sols

        // ===================================================================
        // SECTION 4: CALCULATE AND DISPLAY STATISTICS
        // ===================================================================

        System.out.println();
        System.out.println("================================================");
        System.out.println("[SOL 101] STATUS: Data processing complete");

        // [Exercise 2.8] Calculate average temperature
        // WHY AFTER loop: Need all temperatures accumulated first
        // Formula: average = total sum / count of items
        // temperatureTotal is double, readingsCount is int
        // Division automatically uses double division (no cast needed)
        double averageTemperature = temperatureTotal / readingsCount;

        // [Exercise 2.9] Display comprehensive summary report
        // Shows accumulated statistics from all processed Sols
        System.out.println("Total readings processed: " + readingsCount);
        System.out.println("Total accumulated temperature: " + temperatureTotal + " °C");
        System.out.println("Average temperature: " + averageTemperature + " °C");

        // ===================================================================
        // SECTION 5: MISSION STATUS
        // ===================================================================

        System.out.println("================================================");
        System.out.println("[SOL 101] MISSION STATUS: ANALYSIS COMPLETE");
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 *
 * For Loop Execution Trace:
 * 1. Initialize: sol = 92
 * 2. Check: 92 <= 101 → TRUE, execute body (temp = -43.0, total = -43.0, count = 1)
 * 3. Increment: sol++ → sol = 93
 * 4. Check: 93 <= 101 → TRUE, execute body (temp = -42.0, total = -85.0, count = 2)
 * 5. Increment: sol++ → sol = 94
 * 6. Check: 94 <= 101 → TRUE, execute body (temp = -41.0, total = -126.0, count = 3)
 * 7. Increment: sol++ → sol = 95
 * 8. Check: 95 <= 101 → TRUE, execute body (temp = -45.0, total = -171.0, count = 4)
 * 9. Increment: sol++ → sol = 96
 * 10. Check: 96 <= 101 → TRUE, execute body (temp = -44.0, total = -215.0, count = 5)
 * 11. Increment: sol++ → sol = 97
 * 12. Check: 97 <= 101 → TRUE, execute body (temp = -43.0, total = -258.0, count = 6)
 * 13. Increment: sol++ → sol = 98
 * 14. Check: 98 <= 101 → TRUE, execute body (temp = -42.0, total = -300.0, count = 7)
 * 15. Increment: sol++ → sol = 99
 * 16. Check: 99 <= 101 → TRUE, execute body (temp = -41.0, total = -341.0, count = 8)
 * 17. Increment: sol++ → sol = 100
 * 18. Check: 100 <= 101 → TRUE, execute body (temp = -45.0, total = -386.0, count = 9)
 * 19. Increment: sol++ → sol = 101
 * 20. Check: 101 <= 101 → TRUE, execute body (temp = -44.0, total = -430.0, count = 10)
 * 21. Increment: sol++ → sol = 102
 * 22. Check: 102 <= 101 → FALSE, exit loop
 *
 * Final values:
 * - temperatureTotal = -430.0
 * - readingsCount = 10
 * - averageTemperature = -430.0 / 10 = -43.0 °C
 *
 * Total iterations: 10 (Sol 92 through 101 inclusive)
 *
 * Accumulator Pattern Three Steps:
 * 1. INITIALIZE before loop: temperatureTotal = 0.0, readingsCount = 0
 * 2. UPDATE inside loop: temperatureTotal += temperature, readingsCount++
 * 3. USE after loop: averageTemperature = temperatureTotal / readingsCount
 *
 * Common Mistakes Avoided:
 * 1. ✅ Used sol <= 101 (not sol < 101) to include Sol 101 (10 Sols total)
 * 2. ✅ Initialized accumulators to 0 BEFORE loop (not inside loop)
 * 3. ✅ Updated accumulators INSIDE loop body
 * 4. ✅ Calculated average AFTER loop completes (not inside loop)
 * 5. ✅ Used double division (temperatureTotal is double, result is double)
 * 6. ✅ Incremented readingsCount after displaying message (correct numbering)
 *
 * Why Double Division Works:
 * - temperatureTotal is double type
 * - readingsCount is int type
 * - When dividing double / int, Java automatically converts int to double
 * - Result: double / double = double (accurate decimal result)
 * - If both were int: 430 / 10 = 43 (integer division, loses decimals)
 *
 * Off-By-One Prevention:
 * - Question: "Should Sol 101 be included?"
 * - Answer: YES (exercise says "Sol 92 to Sol 101")
 * - Therefore: Use <= (sol <= 101), not < (sol < 101)
 * - Test: Count on fingers: 92,93,94,95,96,97,98,99,100,101 = 10 Sols ✓
 *
 * Alternative Approaches:
 * - Could use while loop, but for loop is clearer for known range
 * - Could calculate average inside loop, but wasteful (recalculates every iteration)
 * - Could use separate variable for each Sol's temperature, but accumulator pattern is standard
 */
