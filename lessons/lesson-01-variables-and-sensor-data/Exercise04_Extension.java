/**
 * Exercise 4: Extension Challenge (Optional)
 *
 * PROGRESSION: This is Exercise 4 of 4 - the final challenge!
 *              Complete Exercises 1-3 before attempting this optional extension.
 *
 * Mission Context: Congratulations, engineer! You've mastered the basics of
 * variable declaration, calculations, and output formatting. Mission control
 * is impressed with your work and is assigning you an advanced task: expand
 * the rover's sensor monitoring system with additional capabilities.
 *
 * This is an open-ended challenge with minimal scaffolding. Use your creativity
 * and apply what you've learned to build a more comprehensive monitoring system.
 *
 * Challenge Tasks (choose 2-3 or attempt all):
 * 1. Add 3+ new sensor types (e.g., radiation, humidity, wind speed, UV index)
 * 2. Implement multi-day reporting (store data for 2-3 different sols)
 * 3. Add more complex calculations (e.g., daily trends, differences between days)
 * 4. Create a more elaborate formatted report with sections and headers
 * 5. Add boolean status flags for multiple sensors
 * 6. Calculate derived metrics (e.g., habitability score from multiple sensors)
 *
 * Learning Focus:
 * - Independent application of learned concepts
 * - Creative problem-solving
 * - Planning and organizing code
 * - Experimentation and exploration
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension {

    /**
     * Main method - Apply your knowledge creatively!
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // YOUR EXTENSION CODE STARTS HERE
        // ===================================================================
        // Guidelines and suggestions:
        //
        // NEW SENSOR TYPES TO CONSIDER:
        // - Radiation level (double): 0.0 to 0.3 millisieverts/day
        // - Humidity (double): 0.0 to 0.1% (Mars is very dry!)
        // - Wind speed (double): 0 to 30 m/s
        // - UV index (double): 1.0 to 9.0
        // - Dust concentration (double): 0.0 to 100.0 micrograms/m³
        // - Solar power (double): 0.0 to 100.0% battery charge
        // - Seismic activity (double): 0.0 to 5.0 magnitude
        //
        // MULTI-DAY REPORTING IDEAS:
        // - Store sensor readings for Sol 10, Sol 11, Sol 12
        // - Calculate how readings changed between days
        // - Find the warmest/coldest day
        // - Calculate multi-day averages
        //
        // ADVANCED CALCULATIONS:
        // - Temperature trend: Is it warming or cooling?
        // - Pressure stability: How much does it vary?
        // - Habitability score: Combine multiple factors
        // - Power efficiency: Solar power vs temperature correlation
        //
        // FORMATTING CHALLENGES:
        // - Create a multi-section report with headers
        // - Add separator lines (====== or ------)
        // - Group related sensors together
        // - Add timestamps or detailed sensor status
        //
        // Remember: Stay within the lesson scope!
        // - Use only variables (no arrays yet)
        // - Use only basic arithmetic (no conditionals or loops)
        // - Use only data types covered: int, double, String, boolean


        // TODO: [Extension Challenge] Implement your advanced sensor monitoring system
        // Plan your approach, declare your variables, perform calculations,
        // and create formatted output. Be creative!













        // ===================================================================
        // STRETCH GOALS (for advanced students)
        // ===================================================================
        // If you've completed the main challenges, try these:
        //
        // 1. Create a "data quality report" showing which sensors are operational
        // 2. Calculate percentage changes between days (e.g., "Temperature +5.2%")
        // 3. Build a comprehensive "mission summary" combining multiple sols
        // 4. Add sensor calibration data (offset values, accuracy ratings)
        // 5. Create multiple report formats (summary vs detailed)


    }
}

/*
 * NOTE: This exercise has no "expected output" because it's open-ended!
 * Your output should demonstrate:
 * - Creative use of variables and data types
 * - Correct arithmetic calculations
 * - Professional, readable formatting
 * - Application of concepts from Exercises 1-3
 *
 * Example output might look like:
 * ================================================
 * [SOL 10] COMPREHENSIVE ENVIRONMENTAL REPORT
 * ================================================
 * Temperature: -45.3 C | Pressure: 650 Pa | CO2: 95.2%
 * Radiation: 0.15 mSv/day | UV Index: 4.5
 * Wind Speed: 12.3 m/s | Humidity: 0.03%
 * Solar Power: 78.5% | All Sensors: OPERATIONAL
 * ================================================
 * [SOL 11] COMPREHENSIVE ENVIRONMENTAL REPORT
 * ================================================
 * Temperature: -43.1 C | Pressure: 655 Pa | CO2: 95.3%
 * Radiation: 0.14 mSv/day | UV Index: 4.8
 * Wind Speed: 8.7 m/s | Humidity: 0.04%
 * Solar Power: 82.1% | All Sensors: OPERATIONAL
 * ================================================
 * MULTI-DAY ANALYSIS:
 * Temperature Change: +2.2 C (warming trend)
 * Average Solar Power: 80.3%
 * ================================================
 */
