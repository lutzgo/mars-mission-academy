/**
 * Exercise 4: Grid Scan and Multi-Dimensional Data Collection - SOLUTION
 *
 * This solution demonstrates nested loops for multi-dimensional operations.
 * Nested loops are essential for processing grid data, multi-day multi-sensor
 * collections, and any scenario requiring iteration across two dimensions.
 *
 * Key Concepts Demonstrated:
 * - Nested for loops (outer and inner loops)
 * - Execution order: inner loop completes fully for each outer iteration
 * - Total iterations calculation: outer count × inner count
 * - Different variable names for outer and inner loops (row/col, sol/sensor)
 * - Accumulators in nested loop contexts
 * - Integration of all three lessons (variables, conditionals, loops)
 *
 * @author Mars Mission Programming Academy - Solution
 * @version 1.0
 */
public class Exercise04_Extension_Solution {

    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION HEADER
        // ===================================================================

        System.out.println("[SOL 122] GEOLOGICAL SURVEY SYSTEM INITIATED");
        System.out.println("================================================");
        System.out.println("Mission: Systematic grid scanning and multi-day data collection");
        System.out.println();

        // ===================================================================
        // PART A: GRID AREA SCAN
        // ===================================================================

        System.out.println("[SOL 122] PART A: GRID AREA SCAN");
        System.out.println("------------------------------------------------");
        System.out.println("Scanning geological grid: 4 rows × 5 columns\n");

        // [Exercise 4.1] Initialize counter for total scans
        // WHY: Track how many grid positions we scan
        int totalScans = 0;

        // [Exercise 4.2] Outer loop for rows
        // WHY: Use descriptive name 'row' (not 'i') for clarity
        // This outer loop iterates 4 times (rows 1-4)
        for (int row = 1; row <= 4; row++) {

            // [Exercise 4.3] Inner loop for columns
            // WHY: Must use different variable name from outer loop!
            // Using 'col' (not 'row', not same as outer)
            // This inner loop iterates 5 times (columns 1-5) for EACH row
            for (int col = 1; col <= 5; col++) {

                // [Exercise 4.4] Classify terrain and display scan message
                // Simulate terrain detection based on position
                String terrainType;
                if ((row + col) % 3 == 0) {
                    terrainType = "Rocky";
                } else if ((row + col) % 3 == 1) {
                    terrainType = "Sandy";
                } else {
                    terrainType = "Mixed";
                }

                System.out.println("[SOL 122] Scanning position [" + row + "," + col + "]: " +
                                 terrainType + " terrain detected");

                // [Exercise 4.5] Increment total scans counter
                // WHY: Each position scanned increases the count
                // This executes 20 times total (4 rows × 5 columns)
                totalScans++;
            }
            // End of inner loop (columns)
            // Inner loop has completed all 5 columns for this row
        }
        // End of outer loop (rows)
        // Outer loop has completed all 4 rows

        // [Exercise 4.6] Display grid scan summary
        // Verify nested loop worked correctly
        System.out.println("\n[SOL 122] Grid scan complete.");
        System.out.println("Total positions scanned: " + totalScans);
        System.out.println("Expected: 4 rows × 5 columns = 20 positions");
        System.out.println("------------------------------------------------\n");

        // ===================================================================
        // PART B: MULTI-DAY MULTI-SENSOR DATA COLLECTION
        // ===================================================================

        System.out.println("[SOL 123] PART B: MULTI-DAY DATA COLLECTION");
        System.out.println("------------------------------------------------");
        System.out.println("Collecting 3 sensor readings per Sol for 7 Sols (Sol 123-129)...\n");

        // [Exercise 4.7] Initialize counters for data collection
        // WHY: Track total readings and interesting findings across all iterations
        int totalReadings = 0;
        int interestingFindings = 0;

        // [Exercise 4.8] Outer loop for Sols (7 Sols: 123-129)
        // WHY: Process multiple days of data collection
        for (int sol = 123; sol <= 129; sol++) {

            // Display daily header for this Sol
            System.out.println("[SOL " + sol + "] Daily sensor collection:");

            // [Exercise 4.9] Inner loop for sensors (3 sensors per Sol)
            // WHY: Collect from multiple sensors each day
            // Must use different variable name from outer ('sensor', not 'sol')
            for (int sensor = 1; sensor <= 3; sensor++) {

                // [Exercise 4.10] Generate sensor reading
                // Formula creates varied realistic readings
                double reading = 25.0 + (sol * sensor % 15);

                // [Exercise 4.11] Apply conditional logic to classify reading
                // WHY: Identify which readings are interesting for follow-up
                // This integrates Lesson 2 conditionals inside Lesson 3 nested loops!
                String classification;
                if (reading > 35.0) {
                    classification = "INTERESTING";
                    // [Exercise 4.12] Track interesting findings
                    interestingFindings++;
                } else {
                    classification = "NORMAL";
                }

                // [Exercise 4.13] Display per-sensor message with indentation
                // Two spaces for visual hierarchy (indent under daily header)
                System.out.println("  [SOL " + sol + "] Sensor " + sensor + ": " +
                                 reading + " (" + classification + ")");

                // [Exercise 4.13] Increment total readings counter
                // WHY: Track total across all Sols and all sensors
                // This executes 21 times total (7 Sols × 3 sensors)
                totalReadings++;
            }
            // End of inner loop (sensors)
            // All 3 sensors processed for this Sol

            // Add blank line after each Sol's readings for readability
            System.out.println();
        }
        // End of outer loop (Sols)
        // All 7 Sols processed

        // ===================================================================
        // SECTION 4: COMPREHENSIVE MISSION REPORT
        // ===================================================================

        System.out.println("================================================");
        System.out.println("[SOL 129] COMPREHENSIVE MISSION REPORT");
        System.out.println("================================================");
        System.out.println();

        // [Exercise 4.14] Display PART A statistics
        System.out.println("PART A - Grid Survey Results:");
        System.out.println("  Total positions scanned: " + totalScans);
        System.out.println("  Grid dimensions: 4 rows × 5 columns");
        System.out.println();

        // [Exercise 4.15] Display PART B statistics and calculate percentage
        // Calculate what percentage of readings were interesting
        // WHY: Use (double)totalReadings to force double division
        double interestingPercent = (interestingFindings / (double)totalReadings) * 100;

        System.out.println("PART B - Multi-Day Collection Results:");
        System.out.println("  Total Sols monitored: 7");
        System.out.println("  Total readings collected: " + totalReadings);
        System.out.println("  Expected: 7 Sols × 3 sensors = 21 readings");
        System.out.println("  Interesting findings: " + interestingFindings +
                         " (" + String.format("%.1f", interestingPercent) + "%)");
        System.out.println();

        // [Exercise 4.16] Generate mission recommendations
        // Based on data analysis, provide actionable recommendations
        if (interestingPercent > 30.0) {
            System.out.println("RECOMMENDATION: High percentage of interesting findings");
            System.out.println("                Recommend extended monitoring in this area");
        } else if (interestingPercent > 10.0) {
            System.out.println("RECOMMENDATION: Moderate interesting findings detected");
            System.out.println("                Continue standard monitoring protocols");
        } else {
            System.out.println("RECOMMENDATION: Low interesting findings");
            System.out.println("                Area suitable for routine operations");
        }

        // ===================================================================
        // SECTION 5: MISSION STATUS
        // ===================================================================

        System.out.println();
        System.out.println("================================================");
        System.out.println("[SOL 129] MISSION STATUS: GEOLOGICAL SURVEY COMPLETE");
        System.out.println("All systems nominal. Rover ready for next mission phase.");
        System.out.println("================================================");
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 *
 * Nested Loop Execution Order (Part A - Grid Scan):
 *
 * Outer loop iteration 1: row = 1
 *   Inner loop iteration 1: col = 1 → scan [1,1]
 *   Inner loop iteration 2: col = 2 → scan [1,2]
 *   Inner loop iteration 3: col = 3 → scan [1,3]
 *   Inner loop iteration 4: col = 4 → scan [1,4]
 *   Inner loop iteration 5: col = 5 → scan [1,5]
 *   (Inner loop completes, back to outer)
 *
 * Outer loop iteration 2: row = 2
 *   Inner loop iteration 1: col = 1 → scan [2,1]
 *   Inner loop iteration 2: col = 2 → scan [2,2]
 *   Inner loop iteration 3: col = 3 → scan [2,3]
 *   Inner loop iteration 4: col = 4 → scan [2,4]
 *   Inner loop iteration 5: col = 5 → scan [2,5]
 *   (Inner loop completes, back to outer)
 *
 * Outer loop iteration 3: row = 3
 *   [Inner loop runs 5 times again: col 1-5]
 *
 * Outer loop iteration 4: row = 4
 *   [Inner loop runs 5 times again: col 1-5]
 *
 * Total executions of innermost code: 4 rows × 5 columns = 20 times
 *
 * Nested Loop Execution Order (Part B - Multi-Day Collection):
 *
 * Outer loop: 7 iterations (Sol 123-129)
 * Inner loop: 3 iterations per outer (sensors 1-3)
 * Total executions of innermost code: 7 Sols × 3 sensors = 21 times
 *
 * Key Nested Loop Concepts:
 *
 * 1. EXECUTION ORDER:
 *    - For EACH outer loop iteration, inner loop completes ALL its iterations
 *    - Outer: once → Inner: all → Outer: once → Inner: all → repeat
 *    - NOT parallel, NOT alternating - fully nested execution
 *
 * 2. TOTAL ITERATIONS:
 *    - Formula: outer count × inner count
 *    - Part A: 4 × 5 = 20 grid positions
 *    - Part B: 7 × 3 = 21 total readings
 *
 * 3. VARIABLE NAMES:
 *    - MUST use different names for outer and inner loop variables
 *    - ✅ Good: row/col, sol/sensor, day/hour
 *    - ❌ Bad: i/i, row/row, x/x (causes scope conflict!)
 *
 * 4. ACCUMULATOR PATTERN IN NESTED LOOPS:
 *    - Initialize before outermost loop
 *    - Update inside innermost loop body
 *    - Use after all loops complete
 *    - Example: totalReadings accumulates across both dimensions
 *
 * 5. CONDITIONAL LOGIC IN NESTED LOOPS:
 *    - Can integrate conditionals at any level
 *    - Part B: if statement inside inner loop
 *    - Classifies each individual reading
 *    - Increments interestingFindings counter conditionally
 *
 * Common Mistakes Avoided:
 *
 * 1. ✅ Used different variable names (row/col, sol/sensor)
 * 2. ✅ Calculated total iterations correctly (outer × inner)
 * 3. ✅ Initialized accumulators before outermost loop
 * 4. ✅ Updated counters in correct loop level (totalScans in inner body)
 * 5. ✅ Used (double)totalReadings for percentage calculation
 * 6. ✅ Displayed progress messages showing current iteration values
 * 7. ✅ Verified total counts match expected (20 positions, 21 readings)
 *
 * Integration of All Three Lessons:
 *
 * Lesson 1 (Variables):
 * - int totalScans, totalReadings, interestingFindings (counters)
 * - double reading, interestingPercent (sensor data and statistics)
 * - String terrainType, classification (categorization)
 *
 * Lesson 2 (Conditionals):
 * - if/else-if/else to classify terrain types
 * - if/else to classify sensor readings as interesting
 * - if/else-if/else for recommendations based on percentage
 *
 * Lesson 3 (Loops):
 * - Outer and inner for loops in Part A
 * - Nested for loops with different iteration counts in Part B
 * - Accumulator pattern across multiple dimensions
 * - Counter variables tracking iterations
 *
 * Verification:
 * - Part A: totalScans should equal 20 (4 × 5)
 * - Part B: totalReadings should equal 21 (7 × 3)
 * - Percentage calculation should be accurate
 * - All loops should terminate properly
 *
 * Alternative Approaches:
 * - Could use 0-based indexing (row: 0-3, col: 0-4)
 * - Could separate Parts A and B into different methods (future lesson)
 * - Could use different terrain classification logic
 * - This solution balances clarity and completeness
 *
 * Real-World Application:
 * Nested loops like these are used in:
 * - Image processing (iterate through pixels: rows × columns)
 * - Game development (grid-based games: x × y positions)
 * - Scientific data analysis (time series: days × measurements per day)
 * - Robotics (sensor arrays: locations × sensors per location)
 * - Mars rover actual operations (systematic survey patterns)
 */
