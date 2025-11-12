/**
 * Exercise 2: Simple Calculations
 *
 * PROGRESSION: This is Exercise 2 of 4. Complete Exercise01.java first.
 *              After completing this, move on to Exercise03.java.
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
public class Exercise02 {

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

        // TODO: [Exercise 2.1] Calculate the average of the three temperature readings
        // Declare a double variable named 'avgTemperature' and set it to the average
        // of morningTemp, noonTemp, and eveningTemp



        // ===================================================================
        // SECTION 3: CALCULATE TEMPERATURE RANGE
        // ===================================================================
        // The temperature range shows how much the temperature varies.
        // Range = highest temperature - lowest temperature
        //
        // Hint: Look at the three temperature values to determine which is
        // the maximum (warmest) and which is the minimum (coldest).

        // TODO: [Exercise 2.2] Calculate the temperature range (difference between warmest and coldest)
        // Declare a double variable named 'tempRange' and set it to the difference
        // between the maximum and minimum temperatures
        // Hint: noonTemp is the warmest, morningTemp is the coldest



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
 * EXPECTED OUTPUT (when all TODOs are completed):
 * ================================================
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
