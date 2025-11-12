/**
 * Exercise 4: Grid Scan and Multi-Dimensional Data Collection
 *
 * EXTENSION CHALLENGE - OPTIONAL
 *
 * PROGRESSION: Complete Exercises 01-03 first. This is an OPTIONAL extension
 *              exercise for students who want additional challenge.
 *
 * Mission Context: The rover must conduct systematic geological surveys by
 * scanning grid areas and collecting multi-day, multi-sensor datasets. This
 * requires nested loops to iterate through rows and columns, or days and
 * sensors. This represents real-world complexity in autonomous rover operations.
 *
 * INTEGRATION NOTE: This exercise uses ALL concepts from the curriculum!
 * - Lesson 1: Variables (sensor data, counters, accumulators)
 * - Lesson 2: Conditionals (classifying findings)
 * - Lesson 3: Loops (nested loops for multi-dimensional operations)
 *
 * Learning Focus:
 * - Nested loop structure (loop inside another loop)
 * - Nested loop execution order understanding
 * - Multi-dimensional iteration patterns
 * - Calculating total iterations (outer × inner)
 * - Integration of all programming concepts learned so far
 *
 * Estimated Time: 30-45 minutes
 *
 * ===================================================================
 * Understanding Nested Loop Execution Order
 * ===================================================================
 * A nested loop has an outer loop and an inner loop.
 *
 * Key concept: For EACH iteration of the outer loop, the inner loop
 * completes ALL of its iterations.
 *
 * Example:
 *   for (int row = 1; row <= 3; row++) {      // Outer: 3 iterations
 *       for (int col = 1; col <= 4; col++) {  // Inner: 4 iterations
 *           // This code runs 3 × 4 = 12 times total
 *       }
 *   }
 *
 * Total iterations = outer iterations × inner iterations
 *
 * IMPORTANT: Use different variable names for outer and inner loops!
 * - Good: row and col, day and sensor, sol and reading
 * - Bad: i and i (scope conflict!), x and x
 * ===================================================================
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension {

    /**
     * Main method - Implement grid scanning and multi-day data collection.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION HEADER
        // ===================================================================
        // This section is provided - displays mission information

        System.out.println("[SOL 122] GEOLOGICAL SURVEY SYSTEM INITIATED");
        System.out.println("================================================");
        System.out.println("Mission: Systematic grid scanning and multi-day data collection");
        System.out.println();

        // ===================================================================
        // PART A: GRID AREA SCAN
        // ===================================================================
        // Your task: Scan a 4×5 grid area (4 rows, 5 columns per row)
        // using nested loops.

        System.out.println("[SOL 122] PART A: GRID AREA SCAN");
        System.out.println("------------------------------------------------");
        System.out.println("Scanning geological grid: 4 rows × 5 columns\n");

        // TODO: [Exercise 4.1] Initialize a counter for total scans
        //       Declare int totalScans = 0
        //       This will track how many grid positions we scan


        // TODO: [Exercise 4.2] Implement the OUTER loop for rows
        //       This loop should iterate through rows 1 to 4
        //       Use a descriptive variable name: 'row' (not 'i')
        //
        //       for (int row = 1; row <= 4; row++) {


            // TODO: [Exercise 4.3] Implement the INNER loop for columns
            //       This loop should iterate through columns 1 to 5
            //       Use a descriptive variable name: 'col' (not 'j')
            //       IMPORTANT: Must be different from outer loop variable!
            //
            //       for (int col = 1; col <= 5; col++) {


                // Simulate terrain detection for this grid position
                // (This formula creates varied terrain types)

                // TODO: [Exercise 4.4] Classify terrain and display scan message
                //       Use this conditional logic:
                //
                //       String terrainType;
                //       if ((row + col) % 3 == 0) {
                //           terrainType = "Rocky";
                //       } else if ((row + col) % 3 == 1) {
                //           terrainType = "Sandy";
                //       } else {
                //           terrainType = "Mixed";
                //       }
                //
                //       Then display:
                //       "[SOL 122] Scanning position [" + row + "," + col + "]: " + terrainType + " terrain detected"






                // TODO: [Exercise 4.5] Increment the totalScans counter
                //       Each position scanned increases the count


            // End of inner loop (columns)

        // End of outer loop (rows)

        // TODO: [Exercise 4.6] Display grid scan summary
        //       After both loops complete, display:
        //       - Blank line
        //       - "[SOL 122] Grid scan complete."
        //       - "Total positions scanned: " + totalScans
        //       - "Expected: 4 rows × 5 columns = 20 positions"
        //       - Separator line (48 dashes)
        //
        //       This helps verify your nested loops worked correctly!






        System.out.println();

        // ===================================================================
        // PART B: MULTI-DAY MULTI-SENSOR DATA COLLECTION
        // ===================================================================
        // Your task: Collect 3 sensor readings per Sol for 7 Sols (Sol 123-129)
        // using nested loops with conditional logic.

        System.out.println("[SOL 123] PART B: MULTI-DAY DATA COLLECTION");
        System.out.println("------------------------------------------------");
        System.out.println("Collecting 3 sensor readings per Sol for 7 Sols (Sol 123-129)...\n");

        // TODO: [Exercise 4.7] Initialize counters for data collection
        //       Declare and initialize:
        //       - int totalReadings = 0 (count all readings)
        //       - int interestingFindings = 0 (count readings above threshold)



        // TODO: [Exercise 4.8] Implement the OUTER loop for Sols
        //       This loop should iterate through Sol 123 to Sol 129 (7 Sols)
        //       Use variable name: 'sol'
        //
        //       for (int sol = 123; sol <= 129; sol++) {


            // Display daily header
            System.out.println("[SOL " + sol + "] Daily sensor collection:");

            // TODO: [Exercise 4.9] Implement the INNER loop for sensors
            //       This loop should iterate through sensors 1 to 3
            //       Use variable name: 'sensor' (different from 'sol'!)
            //
            //       for (int sensor = 1; sensor <= 3; sensor++) {


                // Simulate a sensor reading for this Sol and sensor

                // TODO: [Exercise 4.10] Generate sensor reading
                //       Declare: double reading = 25.0 + (sol * sensor % 15);
                //       This formula creates varied realistic readings


                // TODO: [Exercise 4.11] Apply conditional logic to classify reading
                //       Declare String classification
                //
                //       if (reading > 35.0) {
                //           classification = "INTERESTING";
                //           // Also increment interestingFindings here
                //       } else {
                //           classification = "NORMAL";
                //       }






                // TODO: [Exercise 4.12] Display per-sensor message with indentation
                //       Format: "  [SOL " + sol + "] Sensor " + sensor + ": " + reading + " (" + classification + ")"
                //       Note the two spaces at the start for indentation


                // TODO: [Exercise 4.13] Increment totalReadings counter


            // End of inner loop (sensors)

            // Add blank line after each Sol's readings
            System.out.println();

        // End of outer loop (Sols)

        // ===================================================================
        // SECTION 4: COMPREHENSIVE MISSION REPORT
        // ===================================================================
        // Display overall statistics from both parts

        System.out.println("================================================");
        System.out.println("[SOL 129] COMPREHENSIVE MISSION REPORT");
        System.out.println("================================================");
        System.out.println();

        // TODO: [Exercise 4.14] Display PART A statistics
        //       Display:
        //       "PART A - Grid Survey Results:"
        //       "  Total positions scanned: " + totalScans
        //       "  Grid dimensions: 4 rows × 5 columns"
        //       Blank line




        // TODO: [Exercise 4.15] Display PART B statistics and calculate percentage
        //       Declare: double interestingPercent = (interestingFindings / (double)totalReadings) * 100;
        //
        //       Display:
        //       "PART B - Multi-Day Collection Results:"
        //       "  Total Sols monitored: 7"
        //       "  Total readings collected: " + totalReadings
        //       "  Expected: 7 Sols × 3 sensors = 21 readings"
        //       "  Interesting findings: " + interestingFindings + " (" + interestingPercent + "%)"
        //       Blank line








        // TODO: [Exercise 4.16] Generate mission recommendations
        //       Based on the data, provide recommendations. For example:
        //
        //       if (interestingPercent > 30.0) {
        //           System.out.println("RECOMMENDATION: High percentage of interesting findings");
        //           System.out.println("                Recommend extended monitoring in this area");
        //       } else if (interestingPercent > 10.0) {
        //           System.out.println("RECOMMENDATION: Moderate interesting findings detected");
        //           System.out.println("                Continue standard monitoring protocols");
        //       } else {
        //           System.out.println("RECOMMENDATION: Low interesting findings");
        //           System.out.println("                Area suitable for routine operations");
        //       }








        // ===================================================================
        // SECTION 5: MISSION STATUS
        // ===================================================================
        // This section is provided - displays final status

        System.out.println();
        System.out.println("================================================");
        System.out.println("[SOL 129] MISSION STATUS: GEOLOGICAL SURVEY COMPLETE");
        System.out.println("All systems nominal. Rover ready for next mission phase.");
        System.out.println("================================================");
    }
}

/*
 * EXPECTED OUTPUT (when all TODOs are completed):
 * ================================================
 * [SOL 122] GEOLOGICAL SURVEY SYSTEM INITIATED
 * ================================================
 * Mission: Systematic grid scanning and multi-day data collection
 *
 * [SOL 122] PART A: GRID AREA SCAN
 * ------------------------------------------------
 * Scanning geological grid: 4 rows × 5 columns
 *
 * [SOL 122] Scanning position [1,1]: Sandy terrain detected
 * [SOL 122] Scanning position [1,2]: Rocky terrain detected
 * [SOL 122] Scanning position [1,3]: Mixed terrain detected
 * [SOL 122] Scanning position [1,4]: Sandy terrain detected
 * [SOL 122] Scanning position [1,5]: Rocky terrain detected
 * [SOL 122] Scanning position [2,1]: Rocky terrain detected
 * [SOL 122] Scanning position [2,2]: Mixed terrain detected
 * ... (continues for all 20 positions)
 * [SOL 122] Scanning position [4,5]: Mixed terrain detected
 *
 * [SOL 122] Grid scan complete.
 * Total positions scanned: 20
 * Expected: 4 rows × 5 columns = 20 positions
 * ------------------------------------------------
 *
 * [SOL 123] PART B: MULTI-DAY DATA COLLECTION
 * ------------------------------------------------
 * Collecting 3 sensor readings per Sol for 7 Sols (Sol 123-129)...
 *
 * [SOL 123] Daily sensor collection:
 *   [SOL 123] Sensor 1: 28.0 (NORMAL)
 *   [SOL 123] Sensor 2: 31.0 (NORMAL)
 *   [SOL 123] Sensor 3: 34.0 (NORMAL)
 *
 * [SOL 124] Daily sensor collection:
 *   [SOL 124] Sensor 1: 29.0 (NORMAL)
 *   [SOL 124] Sensor 2: 33.0 (NORMAL)
 *   [SOL 124] Sensor 3: 37.0 (INTERESTING)
 *
 * ... (continues for all 7 Sols)
 *
 * [SOL 129] Daily sensor collection:
 *   [SOL 129] Sensor 1: 34.0 (NORMAL)
 *   [SOL 129] Sensor 2: 38.0 (INTERESTING)
 *   [SOL 129] Sensor 3: 27.0 (NORMAL)
 *
 * ================================================
 * [SOL 129] COMPREHENSIVE MISSION REPORT
 * ================================================
 *
 * PART A - Grid Survey Results:
 *   Total positions scanned: 20
 *   Grid dimensions: 4 rows × 5 columns
 *
 * PART B - Multi-Day Collection Results:
 *   Total Sols monitored: 7
 *   Total readings collected: 21
 *   Expected: 7 Sols × 3 sensors = 21 readings
 *   Interesting findings: 8 (38.095238095238095%)
 *
 * RECOMMENDATION: High percentage of interesting findings
 *                 Recommend extended monitoring in this area
 *
 * ================================================
 * [SOL 129] MISSION STATUS: GEOLOGICAL SURVEY COMPLETE
 * All systems nominal. Rover ready for next mission phase.
 * ================================================
 *
 *
 * REFLECTION QUESTIONS:
 * =====================
 * After completing this exercise, think about these questions:
 *
 * 1. Trace the execution: When the outer loop is at row=2, what values
 *    does the inner loop variable (col) take? List them in order.
 *
 * 2. How many total times does the innermost loop body execute in Part A
 *    (grid scan)? Can you predict this BEFORE running the program?
 *    HINT: outer iterations × inner iterations
 *
 * 3. What would happen if you used the same variable name for both the
 *    outer and inner loops (e.g., both named 'i')? Why is this a problem?
 *    HINT: Think about variable scope
 *
 * 4. In Part B, how many total readings are collected? Show your calculation.
 *    Does the totalReadings counter match your prediction?
 *
 * 5. How does this exercise combine concepts from all three lessons?
 *    Give specific examples of:
 *    - Lesson 1 concepts (variables)
 *    - Lesson 2 concepts (conditionals)
 *    - Lesson 3 concepts (loops)
 *
 * 6. If you wanted to scan a 10×10 grid instead of 4×5, what would you
 *    need to change? How many total positions would be scanned?
 *
 * 7. Challenge: Can you calculate the average sensor reading from Part B?
 *    What additional variable(s) would you need?
 *    HINT: Think about the accumulator pattern from Exercise 2
 *
 * 8. Why is it important to use descriptive variable names like 'row' and 'col'
 *    instead of generic names like 'i' and 'j' in nested loops?
 */
