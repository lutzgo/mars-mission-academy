/**
 * Exercise 2: Simple Calculations - SOLUTION
 *
 * Mission Context: Mars temperatures fluctuate dramatically throughout the day.
 * Mission control needs you to analyze temperature data by calculating averages
 * and ranges. These calculations help scientists understand the harsh Martian
 * climate and plan crew activities for optimal times.
 *
 * Task: Complete the calculations to process multiple temperature readings.
 * Pay special attention to using 2.0 (not 2) for division to maintain precision.
 *
 * Learning Focus:
 * - Arithmetic operations on numeric variables
 * - Calculating averages and ranges
 * - Understanding decimal precision in division
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise02_Solution {

    /**
     * Main method - Practice performing calculations with variables.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: TEMPERATURE READINGS (PROVIDED)
        // ===================================================================
        // Three temperature readings taken at different times during Sol 22

        double morningTemp = -58.4;      // Early morning reading (coldest)
        double noonTemp = -35.2;         // Midday reading (warmest)
        double eveningTemp = -47.9;      // Evening reading (cooling down)


        // ===================================================================
        // SECTION 2: CALCULATE AVERAGE TEMPERATURE
        // ===================================================================
        // The average (mean) is calculated by adding all values and dividing
        // by the number of values.
        //
        // Formula: average = (value1 + value2 + value3) / 3.0
        //
        // IMPORTANT: Use 3.0 (not 3) to ensure the result keeps decimal precision!

        // SOLUTION [Exercise 2.1]: Calculate the average of the three temperature readings
        // Declare a double variable named 'avgTemperature' and set it to the average
        // of morningTemp, noonTemp, and eveningTemp
        double avgTemperature = (morningTemp + noonTemp + eveningTemp) / 3.0;


        // ===================================================================
        // SECTION 3: CALCULATE TEMPERATURE RANGE
        // ===================================================================
        // The temperature range shows how much the temperature varies.
        // Range = highest temperature - lowest temperature
        //
        // Hint: Look at the three temperature values to determine which is
        // the maximum (warmest) and which is the minimum (coldest).

        // SOLUTION [Exercise 2.2]: Calculate the temperature range (difference between warmest and coldest)
        // Declare a double variable named 'tempRange' and set it to the difference
        // between the maximum and minimum temperatures
        // Hint: noonTemp is the warmest, morningTemp is the coldest
        double tempRange = noonTemp - morningTemp;


        // ===================================================================
        // OUTPUT SECTION (PROVIDED - DO NOT MODIFY)
        // ===================================================================
        // Display all temperature readings and calculated values

        System.out.println("[SOL 22] TEMPERATURE ANALYSIS");
        System.out.println("Morning Temperature: " + morningTemp + " C");
        System.out.println("Noon Temperature: " + noonTemp + " C");
        System.out.println("Evening Temperature: " + eveningTemp + " C");
        System.out.println("---");
        System.out.println("Average Temperature: " + avgTemperature + " C");
        System.out.println("Temperature Range: " + tempRange + " C");
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 * This exercise demonstrates basic arithmetic operations and the importance
 * of decimal precision in scientific calculations.
 *
 * Key Concepts Demonstrated:
 * 1. Average calculation: Sum all values and divide by count
 *    avgTemperature = (morningTemp + noonTemp + eveningTemp) / 3.0
 *    Result: (-58.4 + -35.2 + -47.9) / 3.0 = -141.5 / 3.0 = -47.166666...
 *
 * 2. Range calculation: Maximum value minus minimum value
 *    tempRange = noonTemp - morningTemp
 *    Result: -35.2 - (-58.4) = -35.2 + 58.4 = 23.2
 *
 * Why 3.0 instead of 3?
 * - Using 3.0 (a double) ensures the division produces a double result
 * - Using 3 (an int) could cause integer division, losing decimal precision
 * - This is critical in scientific computing where precision matters!
 *
 * Understanding Negative Numbers:
 * - On Mars, temperatures are often below 0°C (freezing point of water)
 * - -58.4°C is colder (lower) than -35.2°C
 * - When subtracting negatives: -35.2 - (-58.4) = -35.2 + 58.4
 *
 * Common Mistakes to Avoid:
 * - Dividing by 3 instead of 3.0 (loses precision)
 * - Subtracting in wrong order (min - max gives negative range)
 * - Forgetting parentheses in average calculation
 *
 * EXPECTED OUTPUT:
 * ================
 * [SOL 22] TEMPERATURE ANALYSIS
 * Morning Temperature: -58.4 C
 * Noon Temperature: -35.2 C
 * Evening Temperature: -47.9 C
 * ---
 * Average Temperature: -47.166666666666664 C
 * Temperature Range: 23.200000000000003 C
 *
 * NOTE: The decimal places may vary slightly due to how computers
 * handle floating-point arithmetic. This is normal!
 */
