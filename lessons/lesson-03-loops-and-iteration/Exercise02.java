/**
 * Exercise 2: Multi-Sol Sensor Data Processing
 *
 * PROGRESSION: Complete Exercise01.java before starting. This is Exercise 2 of 4.
 *              After completing this, move on to Exercise03.java.
 *
 * Mission Context: The rover collects temperature data each Sol for scientific
 * analysis. Your task is to process temperature readings from 10 consecutive Sols,
 * calculate running statistics (totals, averages), and generate comprehensive
 * reports. This is critical for understanding Mars climate patterns over time.
 *
 * Learning Focus:
 * - for loop syntax and structure (initialization; condition; increment)
 * - Count-controlled iteration with known bounds
 * - Accumulator pattern for running totals
 * - Calculating averages from accumulated data
 * - Per-iteration output vs. summary reporting
 *
 * Estimated Time: 20-25 minutes
 *
 * ===================================================================
 * Watch Out for Off-By-One Errors!
 * ===================================================================
 * Off-by-one errors occur when your loop runs one too many or one too few
 * times. This usually happens with the loop condition.
 *
 * The difference between < and <= matters:
 * - sol < 101 means "while sol is less than 101" (stops at 100)
 * - sol <= 101 means "while sol is less than or equal to 101" (includes 101)
 *
 * Ask yourself: "Should the ending value be included?"
 * - Processing Sol 92 to Sol 101 inclusive = use sol <= 101 (10 Sols)
 * - Processing Sol 92 to Sol 101 exclusive = use sol < 101 (9 Sols)
 * ===================================================================
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise02 {

    /**
     * Main method - Process multi-Sol temperature data.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION HEADER
        // ===================================================================
        // This section is provided - displays mission information

        System.out.println("[SOL 92] MULTI-SOL TEMPERATURE ANALYSIS INITIATED");
        System.out.println("================================================");
        System.out.println("Processing temperature data from Sol 92 to Sol 101...");
        System.out.println();

        // ===================================================================
        // SECTION 2: INITIALIZE ACCUMULATORS
        // ===================================================================
        // Accumulators are variables that accumulate (gather) values over time.
        // They must be initialized BEFORE the loop starts.
        //
        // Why start at 0? Because we haven't accumulated anything yet!

        // TODO: [Exercise 2.1] Declare and initialize a double variable named
        //       'temperatureTotal' and set it to 0.0
        //       This will accumulate the sum of all temperature readings


        // TODO: [Exercise 2.2] Declare and initialize an int variable named
        //       'readingsCount' and set it to 0
        //       This will count how many readings we've processed


        // ===================================================================
        // SECTION 3: PROCESS MULTI-SOL TEMPERATURE DATA
        // ===================================================================
        // Your task: Use a for loop to process data from Sol 92 to Sol 101
        // (10 Sols total, inclusive of both endpoints)

        // TODO: [Exercise 2.3] Write a for loop with three parts:
        //       1. Initialization: int sol = 92  (starting Sol)
        //       2. Condition: sol <= 101  (continue through Sol 101)
        //       3. Increment: sol++  (move to next Sol)
        //
        //       HINT: for (initialization; condition; increment) { ... }
        //       IMPORTANT: Use <= to INCLUDE Sol 101 (otherwise only 9 Sols!)


            // Inside the loop, you'll process each Sol's temperature reading

            // TODO: [Exercise 2.4] Simulate a temperature reading for this Sol
            //       Declare a double variable named 'temperature'
            //       Use this formula: -45.0 + (sol % 5)
            //       (This simulates realistic Mars temperatures between -45 and -41 °C)


            // TODO: [Exercise 2.5] Display a per-Sol processing message
            //       Format: "[SOL " + sol + "] Processing reading " + readingsCount + ": " + temperature + " °C"
            //       NOTE: readingsCount hasn't been incremented yet, so add 1 for display
            //       Example: "[SOL 92] Processing reading 1: -45.0 °C"


            // TODO: [Exercise 2.6] Add the current temperature to the temperatureTotal accumulator
            //       HINT: temperatureTotal += temperature;
            //       This is the same as: temperatureTotal = temperatureTotal + temperature


            // TODO: [Exercise 2.7] Increment the readingsCount variable
            //       HINT: readingsCount++;


        // End of for loop

        // ===================================================================
        // SECTION 4: CALCULATE AND DISPLAY STATISTICS
        // ===================================================================
        // Now that we've accumulated all the data, calculate summary statistics.
        // This happens AFTER the loop completes.

        System.out.println();
        System.out.println("================================================");
        System.out.println("[SOL 101] STATUS: Data processing complete");

        // TODO: [Exercise 2.8] Calculate the average temperature
        //       Declare a double variable named 'averageTemperature'
        //       Calculate: temperatureTotal / readingsCount
        //
        //       IMPORTANT: Make sure to use double division!
        //       Since readingsCount is an int, you might need: (double)readingsCount
        //       Or since temperatureTotal is already double, division will be automatic


        // TODO: [Exercise 2.9] Display the comprehensive summary report
        //       Display these three lines:
        //       1. "Total readings processed: " + readingsCount
        //       2. "Total accumulated temperature: " + temperatureTotal + " °C"
        //       3. "Average temperature: " + averageTemperature + " °C"




        // ===================================================================
        // SECTION 5: MISSION STATUS
        // ===================================================================
        // This section is provided - displays final status

        System.out.println("================================================");
        System.out.println("[SOL 101] MISSION STATUS: ANALYSIS COMPLETE");
    }
}

/*
 * EXPECTED OUTPUT (when all TODOs are completed):
 * ================================================
 * [SOL 92] MULTI-SOL TEMPERATURE ANALYSIS INITIATED
 * ================================================
 * Processing temperature data from Sol 92 to Sol 101...
 *
 * [SOL 92] Processing reading 1: -43.0 °C
 * [SOL 93] Processing reading 2: -42.0 °C
 * [SOL 94] Processing reading 3: -41.0 °C
 * [SOL 95] Processing reading 4: -45.0 °C
 * [SOL 96] Processing reading 5: -44.0 °C
 * [SOL 97] Processing reading 6: -43.0 °C
 * [SOL 98] Processing reading 7: -42.0 °C
 * [SOL 99] Processing reading 8: -41.0 °C
 * [SOL 100] Processing reading 9: -45.0 °C
 * [SOL 101] Processing reading 10: -44.0 °C
 *
 * ================================================
 * [SOL 101] STATUS: Data processing complete
 * Total readings processed: 10
 * Total accumulated temperature: -430.0 °C
 * Average temperature: -43.0 °C
 * ================================================
 * [SOL 101] MISSION STATUS: ANALYSIS COMPLETE
 *
 *
 * REFLECTION QUESTIONS:
 * =====================
 * After completing this exercise, think about these questions:
 *
 * 1. What are the three parts of a for loop (inside the parentheses)?
 *    What does each part do?
 *    HINT: initialization; condition; increment
 *
 * 2. Why do we initialize temperatureTotal to 0.0 before the loop starts?
 *    What would happen if we initialized it inside the loop?
 *
 * 3. What would happen if you calculated the average INSIDE the loop body
 *    instead of after the loop completes? Would the result be correct?
 *
 * 4. If you change the loop condition to sol < 101 instead of sol <= 101,
 *    how many readings would be processed? Would the Sol numbers be different?
 *    HINT: Try it and compare the output!
 *
 * 5. Why do we use a for loop instead of a while loop for this task?
 *    Could you rewrite this using a while loop? Which is clearer?
 *
 * 6. The accumulator pattern has three steps:
 *    a) Initialize before the loop
 *    b) Update inside the loop
 *    c) Use after the loop
 *    Can you identify where each step happens in your code?
 */
