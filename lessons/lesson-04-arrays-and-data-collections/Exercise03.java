/**
 * Exercise 3: Search and Filter Mission Data
 *
 * PROGRESSION: This is Exercise 3 of 4. Complete this after Exercise02.java.
 *              After completing this, move on to Exercise04_Extension.java.
 *
 * Mission Context: Extended mission phase Sol 145-164 generated a large dataset
 * requiring comprehensive analysis. Your task is to search for anomalies, count
 * threshold crossings, identify patterns, and generate diagnostic reports
 * integrating all programming skills learned so far.
 *
 * Learning Focus:
 * - Integration of arrays (Lesson 4) with conditionals (Lesson 2) and loops (Lesson 3)
 * - Linear search patterns with boolean flags
 * - Filtering data based on multiple criteria
 * - Multiple accumulator variables
 * - Complex conditional logic within array traversal
 *
 * Estimated Time: 45-60 minutes
 *
 * ===================================================================
 * INTEGRATION EXERCISE - COMBINING ALL LESSONS!
 * ===================================================================
 * This exercise explicitly combines concepts from:
 *
 * LESSON 1 (Variables): Multiple accumulators, boolean flags
 * LESSON 2 (Conditionals): Threshold checks, multi-criteria filtering (&&, ||)
 * LESSON 3 (Loops): Array traversal, accumulator pattern, nested logic
 * LESSON 4 (Arrays): Collection processing, indexed access, search operations
 *
 * You'll implement complex logic by combining these fundamental concepts!
 * ===================================================================
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise03 {

    /**
     * Main method - Search and filter extended mission data.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION HEADER AND DATA INITIALIZATION
        // ===================================================================

        System.out.println("[SOL 145] EXTENDED MISSION DATA ANALYSIS - Sol 145-164");
        System.out.println("================================================");

        // Extended dataset: 20 Sols of sensor readings
        double[] sensorReadings = {
            -55.2, -42.1, -48.7, -39.3, -44.5,
            -41.2, -36.8, -50.1, -43.6, -38.9,
            -46.3, -40.7, -52.4, -37.5, -45.8,
            -42.9, -49.2, -41.5, -44.1, -39.8
        };

        System.out.println("[SOL 145] Processing " + sensorReadings.length + " Sols of sensor data...");
        System.out.println();

        // ===================================================================
        // SECTION 2: COUNT READINGS ABOVE HIGH THRESHOLD
        // ===================================================================
        // Your task: Count how many readings exceeded -35°C (high temperature)
        // This combines arrays (Lesson 4) with conditionals (Lesson 2)

        // TODO: [Exercise 3.1] Count readings above -35°C
        //       STEP 1: Declare counter variable: int highTempCount = 0;
        //
        //       STEP 2: Loop through sensorReadings array
        //         for (int i = 0; i < sensorReadings.length; i++)
        //
        //       STEP 3: Check if reading exceeds -35°C
        //         if (sensorReadings[i] > -35.0)
        //
        //       STEP 4: If true, increment counter: highTempCount++;
        //
        //       STEP 5: After loop, display results
        //         System.out.println("Readings above -35°C: " + highTempCount);
        //         Calculate and display percentage: (count / total) * 100
        //
        //       This demonstrates: ARRAYS + CONDITIONALS integration!



















        // ===================================================================
        // SECTION 3: COUNT READINGS BELOW LOW THRESHOLD
        // ===================================================================
        // Your task: Count how many readings were below -50°C (extreme cold)

        // TODO: [Exercise 3.2] Count readings below -50°C
        //       HINT: Similar pattern to above, but check if reading < -50.0
        //       HINT: Display format: "Readings below -50°C: X (Y%)"
        //       HINT: Percentage = (extremeColdCount / sensorReadings.length) * 100



















        // ===================================================================
        // SECTION 4: LINEAR SEARCH FOR CRITICAL READING
        // ===================================================================
        // Your task: Find the FIRST Sol where reading exceeded -33°C
        // This uses the LINEAR SEARCH pattern with boolean flag

        // TODO: [Exercise 3.3] Find first occurrence of reading > -33°C
        //       STEP 1: Declare boolean flag and index tracker
        //         boolean found = false;
        //         int foundIndex = -1;  // -1 means "not found"
        //
        //       STEP 2: Loop through array
        //
        //       STEP 3: Check if sensorReadings[i] > -33.0
        //
        //       STEP 4: If true:
        //         - Set found = true
        //         - Set foundIndex = i
        //         - BREAK out of loop (no need to keep searching!)
        //
        //       STEP 5: After loop, check found flag
        //         if (found) {
        //             System.out.println("First critical reading at Sol " + (145 + foundIndex));
        //             System.out.println("  Reading: " + sensorReadings[foundIndex] + " °C");
        //         } else {
        //             System.out.println("No critical readings found");
        //         }
        //
        //       WHY boolean flag? Need to distinguish "found" vs "not found"!
        //       WHY break? Efficiency - stop as soon as first occurrence found!
        //
        //       This demonstrates: LINEAR SEARCH pattern!
        //
        //       PATTERN:
        //         boolean found = false;
        //         int foundIndex = -1;
        //
        //         for (int i = 0; i < sensorReadings.length; i++) {
        //             if (sensorReadings[i] > -33.0) {
        //                 found = true;
        //                 foundIndex = i;
        //                 break;
        //             }
        //         }
        //
        //         if (found) {
        //             System.out.println("First critical reading at Sol " + (145 + foundIndex));
        //             System.out.println("  Reading: " + sensorReadings[foundIndex] + " °C");
        //         } else {
        //             System.out.println("No critical readings found");
        //         }
        //
        //       Integration: ARRAYS + CONDITIONALS + BOOLEAN FLAGS (Lesson 1)!





































        System.out.println();

        // ===================================================================
        // SECTION 5: FILTERED AVERAGE CALCULATION
        // ===================================================================
        // Your task: Calculate average of ONLY readings between -45°C and -40°C
        // This is a FILTERED accumulator - combines conditionals with averaging!

        // TODO: [Exercise 3.4] Calculate average of filtered readings
        //       STEP 1: Declare two variables:
        //         double filteredSum = 0.0;
        //         int filteredCount = 0;
        //
        //       WHY two variables? We need BOTH sum and count for filtered average!
        //       Can't use sensorReadings.length because we're filtering!
        //
        //       STEP 2: Loop through array
        //
        //       STEP 3: Check if reading is in range
        //         if (sensorReadings[i] >= -45.0 && sensorReadings[i] <= -40.0)
        //
        //       STEP 4: If in range:
        //         - Add to filteredSum
        //         - Increment filteredCount
        //
        //       STEP 5: After loop, calculate and display average
        //         if (filteredCount > 0) {
        //             double filteredAvg = filteredSum / filteredCount;
        //             System.out.println("Average of filtered readings (-45 to -40): " + filteredAvg);
        //             System.out.println("  (Based on " + filteredCount + " readings)");
        //         } else {
        //             System.out.println("No readings in filtered range");
        //         }
        //
        //       WHY check filteredCount > 0? Avoid division by zero!
        //
        //       Integration: ARRAYS + CONDITIONALS + ACCUMULATOR PATTERN (Lesson 3)!
        //
        //       PATTERN:
        //         double filteredSum = 0.0;
        //         int filteredCount = 0;
        //
        //         for (int i = 0; i < sensorReadings.length; i++) {
        //             if (sensorReadings[i] >= -45.0 && sensorReadings[i] <= -40.0) {
        //                 filteredSum += sensorReadings[i];
        //                 filteredCount++;
        //             }
        //         }
        //
        //         if (filteredCount > 0) {
        //             double filteredAvg = filteredSum / filteredCount;
        //             System.out.println("Average of filtered readings (-45 to -40): " + filteredAvg + " °C");
        //             System.out.println("  (Based on " + filteredCount + " readings)");
        //         }












































        // ===================================================================
        // SECTION 6: MULTI-CRITERIA ANALYSIS
        // ===================================================================
        // Your task: Find readings that meet MULTIPLE criteria
        // Criteria: Temperature < -48°C AND position in first half of dataset

        // TODO: [Exercise 3.5] Multi-criteria filtering
        //       STEP 1: Declare counter: int multiCriteriaCount = 0;
        //
        //       STEP 2: Loop through array
        //
        //       STEP 3: Check BOTH conditions using &&
        //         Condition 1: sensorReadings[i] < -48.0
        //         Condition 2: i < sensorReadings.length / 2  (first half)
        //
        //       STEP 4: If both true, increment counter
        //
        //       STEP 5: Display count
        //
        //       Integration: ARRAYS + MULTI-CRITERIA CONDITIONALS (Lesson 2)!
        //       Shows how to combine position (index) with value criteria!
        //
        //       PATTERN:
        //         int multiCriteriaCount = 0;
        //
        //         for (int i = 0; i < sensorReadings.length; i++) {
        //             if (sensorReadings[i] < -48.0 && i < sensorReadings.length / 2) {
        //                 multiCriteriaCount++;
        //             }
        //         }
        //
        //         System.out.println("Multi-criteria matches (< -48°C AND first half): " +
        //                            multiCriteriaCount + " Sols");






















        // ===================================================================
        // SECTION 7: COMPREHENSIVE DIAGNOSTIC REPORT
        // ===================================================================
        // Your task: Generate final mission report with all statistics

        // TODO: [Exercise 3.6] Display comprehensive report
        //       Display separator line and summary header
        //       Format all your calculated statistics in organized output
        //
        //       Expected format:
        //         ================================================
        //         [SOL 164] DIAGNOSTIC REPORT:
        //         Total readings processed: 20
        //         Readings above -35°C: X (Y%)
        //         Readings below -50°C: X (Y%)
        //         First critical reading: Sol XXX
        //         Average of filtered readings (-45 to -40): X.X °C
        //         Multi-criteria matches: X Sols
        //         ================================================
        //
        //       This demonstrates professional output formatting!
        //       Combines all results into coherent mission report!
        //
        //       HINT: Use variables you calculated in previous sections
        //       HINT: You've already done the hard work - just format output!
























        System.out.println("[SOL 164] MISSION STATUS: Extended analysis complete");
    }
}

/*
 * EXPECTED OUTPUT (when all TODOs are completed):
 * ================================================
 * [SOL 145] EXTENDED MISSION DATA ANALYSIS - Sol 145-164
 * ================================================
 * [SOL 145] Processing 20 Sols of sensor data...
 *
 * Readings above -35°C: 0 (0%)
 * Readings below -50°C: 3 (15%)
 * First critical reading at Sol 151
 *   Reading: -36.8 °C
 *
 * Average of filtered readings (-45 to -40): -42.6 °C
 *   (Based on 9 readings)
 * Multi-criteria matches (< -48°C AND first half): 4 Sols
 * ================================================
 * [SOL 164] DIAGNOSTIC REPORT:
 * Total readings processed: 20
 * Readings above -35°C: 0 (0%)
 * Readings below -50°C: 3 (15%)
 * First critical reading: Sol 151
 * Average of filtered readings (-45 to -40): -42.6 °C
 * Multi-criteria matches: 4 Sols
 * ================================================
 * [SOL 164] MISSION STATUS: Extended analysis complete
 *
 *
 * REFLECTION QUESTIONS:
 * =====================
 * After completing this exercise, think about these questions:
 *
 * 1. How did you integrate conditionals with array traversal in this exercise?
 *    Give three specific examples from your code.
 *
 * 2. Explain your linear search strategy - why use a boolean flag?
 *    What would happen if you forgot the break statement?
 *
 * 3. How is a filtered average different from a regular average?
 *    Why do you need separate sum and count variables for filtered averaging?
 *
 * 4. Why is it important to initialize accumulators before the loop?
 *    What would happen if you declared them inside the loop?
 *
 * 5. In the multi-criteria analysis, you checked both value AND position.
 *    Can you think of other scenarios where checking array index is useful?
 *
 * 6. This exercise combined Lessons 1-4. Identify where you used:
 *    - Variables (Lesson 1)
 *    - Conditionals (Lesson 2)
 *    - Loops (Lesson 3)
 *    - Arrays (Lesson 4)
 *
 * 7. Could you solve any of these tasks with for-each loops instead?
 *    Why or why not? When would for-each be inappropriate?
 */
