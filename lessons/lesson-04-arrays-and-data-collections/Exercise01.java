/**
 * Exercise 1: Week-Long Temperature Log
 *
 * PROGRESSION: This is Exercise 1 of 4. Complete this exercise first.
 *              After completing this, move on to Exercise02.java.
 *
 * Mission Context: As a Mars mission data analyst, you need to process a week
 * of temperature readings from Sol 131-137. The rover's primary temperature
 * sensor has collected daily readings that must be analyzed to identify
 * temperature trends, extreme values, and average conditions.
 *
 * Learning Focus:
 * - Array declaration and initialization (literal initializer provided)
 * - Accessing individual elements by index
 * - Using array.length property correctly (NO parentheses!)
 * - Basic array traversal with standard for loop
 * - Simple accumulator patterns with arrays
 *
 * Estimated Time: 30-40 minutes
 *
 * ===================================================================
 * CRITICAL ARRAY CONCEPTS:
 * ===================================================================
 * 1. ZERO-BASED INDEXING: First element is at index 0, not 1!
 *    - For 7 elements: valid indices are 0, 1, 2, 3, 4, 5, 6
 *    - Index 7 would cause ArrayIndexOutOfBoundsException!
 *
 * 2. ARRAY.LENGTH PROPERTY: Use .length WITHOUT parentheses
 *    - Arrays: temperatures.length (NO parentheses)
 *    - Strings: mission.length() (WITH parentheses)
 *    - Don't mix them up!
 *
 * 3. VALID INDEX RANGE: Always 0 to array.length - 1
 *    - Loop condition: i < array.length (NOT i <= array.length)
 *
 * ===================================================================
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01 {

    /**
     * Main method - Analyze week of temperature data from Sol 131-137.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION HEADER
        // ===================================================================
        // This section is provided - displays mission information

        System.out.println("[SOL 131] TEMPERATURE ANALYSIS - Week of Sol 131-137");
        System.out.println("================================================");

        // ===================================================================
        // SECTION 2: ARRAY INITIALIZATION
        // ===================================================================
        // Array of temperature readings for 7 Sols (one week)
        // This uses LITERAL INITIALIZER syntax - values provided directly

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        System.out.println("[SOL 131] Processing " + temperatures.length + " days of temperature data...");
        System.out.println();

        // ===================================================================
        // SECTION 3: DISPLAY ALL TEMPERATURES
        // ===================================================================
        // Your task: Use a for loop to display each temperature reading

        System.out.println("[SOL 131] Daily Temperatures:");

        // TODO: [Exercise 1.1] Write a for loop to display all temperatures
        //       STRUCTURE:
        //         for (int i = 0; i < temperatures.length; i++) {
        //             // Display message
        //         }
        //
        //       HINT: Loop from i = 0 to i < temperatures.length
        //       HINT: Display format: "[SOL XXX] Temperature: " + temperatures[i] + " °C"
        //       HINT: Sol number = 131 + i (Sol 131 is index 0, Sol 132 is index 1, etc.)
        //
        //       IMPORTANT: Use i < temperatures.length (NOT i <= temperatures.length)
        //                  Using <= would try to access temperatures[7] which doesn't exist!







        System.out.println();

        // ===================================================================
        // SECTION 4: FIND COLDEST TEMPERATURE
        // ===================================================================
        // Your task: Find the minimum (coldest) temperature in the array

        // TODO: [Exercise 1.2] Find the coldest temperature
        //       STEP 1: Declare a variable 'coldestTemp' and initialize it to temperatures[0]
        //               WHY first element? Ensures coldest is an actual array value!
        //               DON'T initialize to 0 - what if all temperatures are negative?
        //
        //       STEP 2: Write a for loop starting at i = 1 (already checked index 0)
        //               Loop from i = 1 to i < temperatures.length
        //
        //       STEP 3: Inside loop, check if temperatures[i] < coldestTemp
        //               If true, update coldestTemp = temperatures[i]
        //
        //       PATTERN:
        //         double coldestTemp = temperatures[0];
        //         for (int i = 1; i < temperatures.length; i++) {
        //             if (temperatures[i] < coldestTemp) {
        //                 coldestTemp = temperatures[i];
        //             }
        //         }









        // TODO: [Exercise 1.3] Display the coldest temperature
        //       Format: "Coldest temperature: " + coldestTemp + " °C"



        // ===================================================================
        // SECTION 5: FIND WARMEST TEMPERATURE
        // ===================================================================
        // Your task: Find the maximum (warmest) temperature in the array

        // TODO: [Exercise 1.4] Find the warmest temperature
        //       HINT: Same pattern as coldest, but use > instead of <
        //       HINT: Declare 'warmestTemp' and initialize to temperatures[0]
        //       HINT: Loop from i = 1 to i < temperatures.length
        //       HINT: Check if temperatures[i] > warmestTemp










        // TODO: [Exercise 1.5] Display the warmest temperature
        //       Format: "Warmest temperature: " + warmestTemp + " °C"



        // ===================================================================
        // SECTION 6: CALCULATE AVERAGE TEMPERATURE
        // ===================================================================
        // Your task: Calculate the average of all temperatures
        // REMEMBER: Average = sum of all values / count of values

        // TODO: [Exercise 1.6] Calculate average temperature
        //       STEP 1: Declare a variable 'totalTemperature' and initialize to 0.0
        //               This is an ACCUMULATOR from Lesson 3!
        //
        //       STEP 2: Write a for loop from i = 0 to i < temperatures.length
        //
        //       STEP 3: Inside loop, add each temperature to totalTemperature
        //               totalTemperature += temperatures[i];
        //
        //       STEP 4: After loop, calculate average
        //               double averageTemp = totalTemperature / temperatures.length
        //
        //       PATTERN:
        //         double totalTemperature = 0.0;
        //         for (int i = 0; i < temperatures.length; i++) {
        //             totalTemperature += temperatures[i];
        //         }
        //         double averageTemp = totalTemperature / temperatures.length;
        //
        //       WHY divide by temperatures.length? That's the count of values!
        //       WHY use .length not .length()? Arrays use property, not method!













        // TODO: [Exercise 1.7] Display the average temperature
        //       Format: "Average temperature: " + averageTemp + " °C"
        //       HINT: You can use String.format("%.1f", averageTemp) for 1 decimal place



        // ===================================================================
        // SECTION 7: MISSION SUMMARY
        // ===================================================================
        // This section is provided - displays final status

        System.out.println("================================================");
        System.out.println("[SOL 137] MISSION STATUS: Temperature analysis complete");
    }
}

/*
 * EXPECTED OUTPUT (when all TODOs are completed):
 * ================================================
 * [SOL 131] TEMPERATURE ANALYSIS - Week of Sol 131-137
 * ================================================
 * [SOL 131] Processing 7 days of temperature data...
 *
 * [SOL 131] Daily Temperatures:
 * [SOL 131] Temperature: -42.5 °C
 * [SOL 132] Temperature: -38.7 °C
 * [SOL 133] Temperature: -45.2 °C
 * [SOL 134] Temperature: -40.1 °C
 * [SOL 135] Temperature: -43.8 °C
 * [SOL 136] Temperature: -39.5 °C
 * [SOL 137] Temperature: -41.2 °C
 *
 * Coldest temperature: -45.2 °C
 * Warmest temperature: -38.7 °C
 * Average temperature: -41.6 °C
 * ================================================
 * [SOL 137] MISSION STATUS: Temperature analysis complete
 *
 *
 * REFLECTION QUESTIONS:
 * =====================
 * After completing this exercise, think about these questions:
 *
 * 1. Why does the array use index 0-6 instead of 1-7 for 7 elements?
 *    What would happen if you tried to access temperatures[7]?
 *
 * 2. Explain the difference between array.length and String.length().
 *    Why does one have parentheses and the other doesn't?
 *
 * 3. Why did we initialize coldestTemp and warmestTemp to temperatures[0]
 *    instead of to 0? What problem would initializing to 0 cause?
 *
 * 4. In the average calculation, why do we divide by temperatures.length
 *    instead of dividing by 7? What's the advantage of using .length?
 *
 * 5. Could you use a while loop instead of a for loop for these operations?
 *    Would that be better or worse? Why?
 *
 * 6. What would happen if you used i <= temperatures.length in your loop
 *    condition instead of i < temperatures.length? Try it and see!
 *    (Remember: You can terminate with Ctrl+C or BlueJ's Terminate button)
 */
