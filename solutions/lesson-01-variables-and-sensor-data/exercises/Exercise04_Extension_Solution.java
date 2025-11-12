/**
 * Exercise 4: Extension Challenge - SOLUTION (One Possible Approach)
 *
 * Mission Context: Congratulations, engineer! You've mastered the basics of
 * variable declaration, calculations, and output formatting. Mission control
 * is impressed with your work and is assigning you an advanced task: expand
 * the rover's sensor monitoring system with additional capabilities.
 *
 * This solution demonstrates one possible approach to the extension challenge.
 * Remember: There are many valid solutions! This is just one example.
 *
 * Features Implemented in This Solution:
 * 1. Added 4 new sensor types (radiation, wind speed, humidity, solar power)
 * 2. Multi-day reporting for 2 sols (Sol 25 and Sol 26)
 * 3. Calculated day-to-day changes and trends
 * 4. Created enhanced formatted reports with sections
 * 5. Multiple boolean status flags for different sensors
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension_Solution {

    /**
     * Main method - Advanced sensor monitoring system.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // SOL 25 - FIRST DAY OF MONITORING
        // ===================================================================

        // Mission metadata for Sol 25
        int missionDay1 = 25;
        String stationId = "PERSEVERANCE-ENV-STATION";

        // Core environmental sensors (Sol 25)
        double temp1 = -42.8;          // Temperature in Celsius
        double pressure1 = 658.0;      // Atmospheric pressure in Pascals
        double co2Level1 = 95.4;       // CO2 percentage

        // Extended sensors (Sol 25)
        double radiation1 = 0.18;      // Radiation in millisieverts/day
        double windSpeed1 = 15.3;      // Wind speed in m/s
        double humidity1 = 0.05;       // Humidity percentage (Mars is very dry!)
        double solarPower1 = 87.2;     // Battery charge percentage

        // Sensor status flags (Sol 25)
        boolean tempSensorOK1 = true;
        boolean radiationSensorOK1 = true;
        boolean weatherSensorOK1 = true;


        // ===================================================================
        // SOL 26 - SECOND DAY OF MONITORING
        // ===================================================================

        // Mission metadata for Sol 26
        int missionDay2 = 26;

        // Core environmental sensors (Sol 26)
        double temp2 = -39.5;          // Temperature warmed up
        double pressure2 = 662.0;      // Pressure increased slightly
        double co2Level2 = 95.3;       // CO2 level stable

        // Extended sensors (Sol 26)
        double radiation2 = 0.16;      // Radiation decreased slightly
        double windSpeed2 = 22.7;      // Wind picked up significantly
        double humidity2 = 0.04;       // Humidity dropped
        double solarPower2 = 91.5;     // Battery charge improved

        // Sensor status flags (Sol 26)
        boolean tempSensorOK2 = true;
        boolean radiationSensorOK2 = true;
        boolean weatherSensorOK2 = true;


        // ===================================================================
        // CALCULATE DAY-TO-DAY CHANGES
        // ===================================================================

        // Temperature analysis
        double tempChange = temp2 - temp1;
        double avgTemp = (temp1 + temp2) / 2.0;

        // Power analysis
        double powerChange = solarPower2 - solarPower1;
        double avgPower = (solarPower1 + solarPower2) / 2.0;

        // Wind analysis
        double avgWindSpeed = (windSpeed1 + windSpeed2) / 2.0;
        double windChange = windSpeed2 - windSpeed1;

        // Radiation exposure (cumulative over 2 days)
        double totalRadiation = radiation1 + radiation2;


        // ===================================================================
        // FORMATTED OUTPUT - SOL 25 REPORT
        // ===================================================================

        System.out.println("================================================");
        System.out.println("[SOL " + missionDay1 + "] COMPREHENSIVE ENVIRONMENTAL REPORT");
        System.out.println("================================================");
        System.out.println("Station: " + stationId);
        System.out.println("");

        System.out.println("CORE ENVIRONMENTAL SENSORS:");
        System.out.println("  Temperature: " + temp1 + " C");
        System.out.println("  Pressure: " + pressure1 + " Pa");
        System.out.println("  CO2 Level: " + co2Level1 + "%");
        System.out.println("");

        System.out.println("EXTENDED SENSORS:");
        System.out.println("  Radiation: " + radiation1 + " mSv/day");
        System.out.println("  Wind Speed: " + windSpeed1 + " m/s");
        System.out.println("  Humidity: " + humidity1 + "%");
        System.out.println("  Solar Power: " + solarPower1 + "%");
        System.out.println("");

        System.out.println("SYSTEM STATUS:");
        System.out.println("  Temperature Sensor: " + (tempSensorOK1 ? "OPERATIONAL" : "OFFLINE"));
        System.out.println("  Radiation Sensor: " + (radiationSensorOK1 ? "OPERATIONAL" : "OFFLINE"));
        System.out.println("  Weather Station: " + (weatherSensorOK1 ? "OPERATIONAL" : "OFFLINE"));
        System.out.println("================================================");
        System.out.println("");


        // ===================================================================
        // FORMATTED OUTPUT - SOL 26 REPORT
        // ===================================================================

        System.out.println("================================================");
        System.out.println("[SOL " + missionDay2 + "] COMPREHENSIVE ENVIRONMENTAL REPORT");
        System.out.println("================================================");
        System.out.println("Station: " + stationId);
        System.out.println("");

        System.out.println("CORE ENVIRONMENTAL SENSORS:");
        System.out.println("  Temperature: " + temp2 + " C");
        System.out.println("  Pressure: " + pressure2 + " Pa");
        System.out.println("  CO2 Level: " + co2Level2 + "%");
        System.out.println("");

        System.out.println("EXTENDED SENSORS:");
        System.out.println("  Radiation: " + radiation2 + " mSv/day");
        System.out.println("  Wind Speed: " + windSpeed2 + " m/s");
        System.out.println("  Humidity: " + humidity2 + "%");
        System.out.println("  Solar Power: " + solarPower2 + "%");
        System.out.println("");

        System.out.println("SYSTEM STATUS:");
        System.out.println("  Temperature Sensor: " + (tempSensorOK2 ? "OPERATIONAL" : "OFFLINE"));
        System.out.println("  Radiation Sensor: " + (radiationSensorOK2 ? "OPERATIONAL" : "OFFLINE"));
        System.out.println("  Weather Station: " + (weatherSensorOK2 ? "OPERATIONAL" : "OFFLINE"));
        System.out.println("================================================");
        System.out.println("");


        // ===================================================================
        // FORMATTED OUTPUT - MULTI-DAY ANALYSIS
        // ===================================================================

        System.out.println("================================================");
        System.out.println("MULTI-DAY ANALYSIS (SOL " + missionDay1 + "-" + missionDay2 + ")");
        System.out.println("================================================");
        System.out.println("");

        System.out.println("TEMPERATURE TRENDS:");
        System.out.println("  Average Temperature: " + avgTemp + " C");
        System.out.println("  Day-to-Day Change: " + tempChange + " C");
        System.out.println("  Trend: Warming");
        System.out.println("");

        System.out.println("POWER ANALYSIS:");
        System.out.println("  Average Solar Power: " + avgPower + "%");
        System.out.println("  Power Change: +" + powerChange + "%");
        System.out.println("  Status: Battery charging efficiency improved");
        System.out.println("");

        System.out.println("WEATHER PATTERNS:");
        System.out.println("  Average Wind Speed: " + avgWindSpeed + " m/s");
        System.out.println("  Wind Change: +" + windChange + " m/s");
        System.out.println("  Observation: Increased wind activity detected");
        System.out.println("");

        System.out.println("RADIATION EXPOSURE:");
        System.out.println("  Cumulative Radiation (2 days): " + totalRadiation + " mSv");
        System.out.println("  Status: Within safe operational limits");
        System.out.println("");

        System.out.println("================================================");
        System.out.println("Mission Status: ALL SYSTEMS NOMINAL");
        System.out.println("Data Quality: EXCELLENT");
        System.out.println("Next Report: SOL " + (missionDay2 + 1));
        System.out.println("================================================");
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 * This is ONE POSSIBLE solution to the extension challenge. Your solution
 * may be completely different and still be correct!
 *
 * Features Demonstrated:
 * ----------------------
 *
 * 1. EXPANDED SENSOR TYPES:
 *    - Radiation monitoring (0.16-0.18 mSv/day - realistic Mars values)
 *    - Wind speed (15-23 m/s - typical Martian winds)
 *    - Humidity (0.04-0.05% - Mars is extremely dry)
 *    - Solar power (87-91% - battery charge level)
 *
 * 2. MULTI-DAY REPORTING:
 *    - Stored data for two consecutive sols (Sol 25 and Sol 26)
 *    - Used separate variables with numeric suffixes (temp1, temp2)
 *    - Created individual reports for each day
 *
 * 3. ADVANCED CALCULATIONS:
 *    - Temperature change: temp2 - temp1 (warming trend)
 *    - Average calculations: (value1 + value2) / 2.0
 *    - Cumulative totals: radiation1 + radiation2
 *    - Day-to-day comparisons for multiple metrics
 *
 * 4. ENHANCED FORMATTING:
 *    - Section headers with separators (====)
 *    - Grouped related data (Core, Extended, Status, Analysis)
 *    - Indentation for better readability (using spaces)
 *    - Blank lines to separate sections
 *    - Descriptive labels and units
 *
 * 5. MULTIPLE BOOLEAN STATUS FLAGS:
 *    - Separate status for temperature sensor
 *    - Separate status for radiation sensor
 *    - Separate status for weather station
 *    - All sensors operational in this example
 *
 * Alternative Approaches You Could Have Taken:
 * ---------------------------------------------
 * - Different sensor types (UV index, seismic, dust, magnetic field)
 * - More than 2 days of data (Sol 10, 11, 12)
 * - Different calculations (standard deviation, max/min, percentage changes)
 * - More compact formatting (single-line reports)
 * - Simpler or more complex data presentations
 * - Focus on one area (e.g., only weather, only power analysis)
 *
 * Key Programming Principles Applied:
 * ------------------------------------
 * 1. Descriptive Variable Names: radiation1, windSpeed2, etc.
 * 2. Consistent Data Types: double for measurements, int for days, boolean for status
 * 3. Proper Units: Always include units in output (C, Pa, mSv, m/s, %)
 * 4. Code Organization: Clear sections with headers
 * 5. Comments: Explain WHY, not just WHAT
 *
 * Real-World Applications:
 * ------------------------
 * This type of code is similar to what actual Mars missions use:
 * - NASA's Perseverance rover monitors these exact sensor types
 * - Multi-day analysis helps identify trends and anomalies
 * - Formatted reports make it easy for engineers to spot issues
 * - Status flags allow quick health checks of all systems
 *
 * Challenges for Further Exploration:
 * -----------------------------------
 * If you completed this exercise and want more:
 * 1. Add 3-5 days of data instead of 2
 * 2. Calculate weekly averages
 * 3. Add sensor calibration offsets
 * 4. Create a "data quality score" based on sensor status
 * 5. Add more derived metrics (e.g., wind chill, habitability index)
 * 6. Create both summary and detailed report formats
 *
 * Remember: The goal of this exercise is creative application of what
 * you learned in Exercises 1-3. There's no single "right" answer!
 */
