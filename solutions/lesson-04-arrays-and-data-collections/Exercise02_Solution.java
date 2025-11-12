/**
 * Exercise 2: Parallel Sensor Data - SOLUTION
 *
 * This solution demonstrates working with multiple related arrays and introduces
 * the enhanced for-each loop. Your solution may vary in implementation details
 * while still being completely correct.
 *
 * Key Concepts Demonstrated:
 * - Parallel array declaration and initialization
 * - Loop-based array population
 * - Enhanced for-each loop vs standard for loop
 * - Multiple accumulator variables
 * - Synchronized parallel array traversal
 * - Combined data analysis
 *
 * @author Mars Mission Programming Academy - Solution
 * @version 1.0
 */
public class Exercise02_Solution {

    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION HEADER
        // ===================================================================

        System.out.println("[SOL 138] PARALLEL SENSOR ANALYSIS - Sol 138-144");
        System.out.println("================================================");

        // ===================================================================
        // SECTION 2: INITIALIZE PARALLEL ARRAYS
        // ===================================================================

        // [Exercise 2.1] Declare two parallel arrays
        // WHY same size? Parallel arrays must stay synchronized!
        // Same index in both arrays refers to same Sol
        double[] temperatures = new double[7];
        double[] radiationLevels = new double[7];

        // [Exercise 2.2] Populate temperatures array
        // WHY loop-based? Demonstrates PRIMARY initialization pattern!
        // Formula creates gradual warming trend: -45.0, -43.5, -42.0, ...
        for (int i = 0; i < temperatures.length; i++) {
            temperatures[i] = -45.0 + (i * 1.5);
        }

        // [Exercise 2.3] Populate radiation levels array
        // Same loop pattern, different formula
        // Creates gradual increase: 0.20, 0.23, 0.26, ...
        for (int i = 0; i < radiationLevels.length; i++) {
            radiationLevels[i] = 0.20 + (i * 0.03);
        }

        System.out.println("[SOL 138] Initialized dual sensor arrays:");
        System.out.println("  Temperature readings: 7 Sols");
        System.out.println("  Radiation readings: 7 Sols");
        System.out.println();

        // ===================================================================
        // SECTION 3: CALCULATE AVERAGE TEMPERATURE (Using FOR-EACH)
        // ===================================================================

        System.out.println("[SOL 138] Calculating average temperature...");

        // [Exercise 2.4] Calculate average using FOR-EACH loop
        // WHY for-each? We only need values, not indices!
        // CLEANER than: for (int i = 0; i < temperatures.length; i++)
        double totalTemp = 0.0;

        for (double temp : temperatures) {
            totalTemp += temp;
        }

        double avgTemp = totalTemp / temperatures.length;
        System.out.println("Average temperature: " + String.format("%.1f", avgTemp) + " °C");

        // ===================================================================
        // SECTION 4: CALCULATE AVERAGE RADIATION (Using STANDARD FOR)
        // ===================================================================

        System.out.println("[SOL 138] Calculating average radiation...");

        // [Exercise 2.5] Calculate average using STANDARD for loop
        // WHY standard for? To demonstrate comparison with for-each!
        // Both work for averages - this shows the choice is yours
        double totalRad = 0.0;

        for (int i = 0; i < radiationLevels.length; i++) {
            totalRad += radiationLevels[i];
        }

        double avgRad = totalRad / radiationLevels.length;
        System.out.println("Average radiation: " + String.format("%.2f", avgRad));

        System.out.println();

        // ===================================================================
        // SECTION 5: FIND SOL WITH HIGHEST COMBINED READING
        // ===================================================================

        // [Exercise 2.6] Find Sol with highest combined reading
        // WHY standard for? MUST have index to identify Sol number!
        // This is PARALLEL ARRAY SYNCHRONIZATION: same i for both arrays
        double maxCombined = temperatures[0] + radiationLevels[0];
        int maxSolIndex = 0;

        for (int i = 1; i < temperatures.length; i++) {
            double currentCombined = temperatures[i] + radiationLevels[i];
            if (currentCombined > maxCombined) {
                maxCombined = currentCombined;
                maxSolIndex = i;
            }
        }

        System.out.println("Sol with highest combined reading: Sol " + (138 + maxSolIndex));
        System.out.println("  Temperature: " + temperatures[maxSolIndex] + " °C");
        System.out.println("  Radiation: " + radiationLevels[maxSolIndex]);
        System.out.println("  Combined value: " + String.format("%.2f", maxCombined));

        System.out.println();

        // ===================================================================
        // SECTION 6: COUNT SOLS EXCEEDING THRESHOLDS
        // ===================================================================

        // [Exercise 2.7] Count Sols where BOTH thresholds exceeded
        // WHY standard for? Need parallel array access with same index!
        // Integration: ARRAYS + CONDITIONALS (Lesson 2) with && operator
        int highReadingCount = 0;

        for (int i = 0; i < temperatures.length; i++) {
            if (temperatures[i] > -40.0 && radiationLevels[i] > 0.30) {
                highReadingCount++;
            }
        }

        System.out.println("Sols exceeding safety thresholds: " + highReadingCount);

        // ===================================================================
        // SECTION 7: MISSION SUMMARY
        // ===================================================================

        System.out.println("================================================");
        System.out.println("[SOL 144] MISSION STATUS: Parallel sensor analysis complete");
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 *
 * For-Each vs Standard For Decision Rationale:
 * ---------------------------------------------
 *
 * USED FOR-EACH (Exercise 2.4 - Temperature Average):
 * - Only need temperature values, not indices
 * - Read-only operation (not modifying array)
 * - Cleaner syntax: for (double temp : temperatures)
 * - No risk of index errors
 *
 * USED STANDARD FOR (Exercise 2.5 - Radiation Average):
 * - Demonstrated for comparison purposes
 * - Could use for-each here too! Both valid
 * - Shows that standard for still works for averages
 *
 * MUST USE STANDARD FOR (Exercise 2.6, 2.7):
 * - Exercise 2.6: Need index to calculate Sol number (138 + i)
 * - Exercise 2.7: Need parallel access to both arrays with same index
 * - For-each cannot provide index information
 * - For-each cannot synchronize multiple arrays
 *
 * Parallel Array Synchronization Explained:
 * ------------------------------------------
 * temperatures[0] and radiationLevels[0] → Sol 138
 * temperatures[1] and radiationLevels[1] → Sol 139
 * temperatures[2] and radiationLevels[2] → Sol 140
 * ...
 * Same index = same time point = synchronized data!
 *
 * CRITICAL: Both arrays MUST have same length!
 * If lengths differ, synchronization breaks!
 *
 * Combined Reading Calculation Trace (Exercise 2.6):
 * ---------------------------------------------------
 * i=0: -45.0 + 0.20 = -44.80
 * i=1: -43.5 + 0.23 = -43.27
 * i=2: -42.0 + 0.26 = -41.74
 * i=3: -40.5 + 0.29 = -40.21
 * i=4: -39.0 + 0.32 = -38.68
 * i=5: -37.5 + 0.35 = -37.15
 * i=6: -36.0 + 0.38 = -35.62 ← MAXIMUM
 *
 * Common Mistakes Avoided:
 * ------------------------
 * ✅ Used same size for both arrays (synchronization requirement)
 * ✅ Chose appropriate loop style for each task
 * ✅ Used same index i for both arrays in parallel operations
 * ✅ Initialized accumulators before loops
 * ✅ Divided by correct array.length for averages
 *
 * Alternative Approaches:
 * -----------------------
 * Could use for-each for radiation average too:
 *   for (double rad : radiationLevels) {
 *       totalRad += rad;
 *   }
 *
 * Could track all matching Sols in Exercise 2.7:
 *   Instead of just counting, store indices of matches
 *   Requires ArrayList or additional array
 *
 * Integration with Previous Lessons:
 * ----------------------------------
 * LESSON 1 (Variables): Multiple parallel arrays, accumulators
 * LESSON 2 (Conditionals): Multi-criteria check with &&
 * LESSON 3 (Loops): For loops, accumulator pattern
 * LESSON 4 (Arrays): Parallel arrays, for-each introduction
 *
 * Connection to Learning Objectives:
 * ----------------------------------
 * ✓ Objective 3: Enhanced for-each loop demonstrated
 * ✓ Objective 7: Parallel arrays for related data
 * ✓ Objective 11: When to use for vs for-each explained
 * ✓ Objective 6: Accumulator pattern with arrays
 * ✓ Objective 8: Integration with conditionals (&&)
 */
