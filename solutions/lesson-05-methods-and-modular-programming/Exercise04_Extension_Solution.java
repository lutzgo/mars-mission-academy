/**
 * Exercise 4 SOLUTION: Mission Data Analyzer (Extension Challenge)
 * Sol 204-212 (9 Sols)
 *
 * This solution demonstrates full integration of Lessons 1-5:
 * - Variables (Lesson 1): Storing results
 * - Conditionals (Lesson 2): Filtering and counting
 * - Loops (Lesson 3): Processing arrays
 * - Arrays (Lesson 4): Data structures
 * - Methods (Lesson 5): Modular organization
 *
 * Mars Mission Programming Academy
 * Lesson 5: Methods and Modular Programming - SOLUTION
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension_Solution {

    public static void main(String[] args) {
        System.out.println("[SOL 204] MISSION DATA ANALYSIS - INITIATED");
        System.out.println("================================================\n");

        // Mission data collected over Sol 204-212 (9 Sols)
        double[] temperatures = {-42.5, -38.9, -45.1, -40.3, -43.2,
                                 -39.7, -44.5, -41.8, -42.9};

        double[] radiationLevels = {0.22, 0.19, 0.25, 0.21, 0.23,
                                    0.20, 0.24, 0.22, 0.21};

        double[] pressureReadings = {98.5, 99.2, 97.8, 98.9, 99.5,
                                     98.3, 99.1, 98.7, 99.0};

        Exercise04_Extension_Solution analyzer = new Exercise04_Extension_Solution();
        analyzer.generateAnalysisReport(temperatures, radiationLevels, pressureReadings);

        System.out.println("\n================================================");
        System.out.println("[SOL 212] DATA ANALYSIS COMPLETE");
    }

    // ======================================================================
    // REUSABLE CALCULATION METHODS
    // ======================================================================
    // These methods work for ANY data type - they're generic!

    /**
     * Calculate average of array values
     *
     * WHY this method is reusable:
     * - Works for temperature, radiation, pressure, or any double array
     * - Demonstrates power of generic methods
     * - Used three times in this solution (once per data type)
     *
     * INTEGRATION:
     * - Lesson 3 (Loops): Enhanced for-each loop to process array
     * - Lesson 4 (Arrays): Parameter is array, accesses array.length
     * - Lesson 5 (Methods): Returns calculated value for flexibility
     */
    public double calculateAverage(double[] data) {
        if (data.length == 0) {
            return 0.0;
        }

        double sum = 0.0;
        for (double value : data) {  // Lesson 3: Enhanced for-each loop
            sum += value;            // Lesson 3: Accumulator pattern
        }

        return sum / data.length;
    }

    /**
     * Find minimum value in array
     *
     * WHY return value instead of print:
     * - Result can be stored, compared, or displayed
     * - Separation of calculation from presentation
     * - More flexible and reusable
     *
     * INTEGRATION:
     * - Lesson 2 (Conditionals): Comparison to find minimum
     * - Lesson 3 (Loops): Iterate through array
     * - Lesson 4 (Arrays): Process array elements
     */
    public double findMinimum(double[] data) {
        if (data.length == 0) {
            return Double.POSITIVE_INFINITY;
        }

        double min = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] < min) {  // Lesson 2: Conditional comparison
                min = data[i];
            }
        }

        return min;
    }

    /**
     * Find maximum value in array
     *
     * WHY separate from minimum:
     * - Clear, focused responsibility
     * - Easier to understand than combined method
     * - Each method does one thing well
     */
    public double findMaximum(double[] data) {
        if (data.length == 0) {
            return Double.NEGATIVE_INFINITY;
        }

        double max = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] > max) {  // Lesson 2: Conditional comparison
                max = data[i];
            }
        }

        return max;
    }

    /**
     * Count values above threshold
     *
     * WHY this demonstrates full integration:
     * - Arrays (Lesson 4): Parameter is array
     * - Loops (Lesson 3): Enhanced for-each to process elements
     * - Conditionals (Lesson 2): Filter based on threshold
     * - Variables (Lesson 1): Count variable
     * - Methods (Lesson 5): Returns result for flexibility
     *
     * WHY threshold parameter:
     * - Same method works for different thresholds
     * - Flexible and reusable
     * - Don't need separate methods for each threshold
     */
    public int countAboveThreshold(double[] data, double threshold) {
        int count = 0;

        for (double value : data) {
            if (value > threshold) {  // Lesson 2: Conditional filtering
                count++;
            }
        }

        return count;
    }

    /**
     * Count values below threshold
     *
     * WHY separate from countAbove:
     * - Clear, semantic method name
     * - Consistent with "one method, one job"
     * - Could be combined with countAbove using a comparison parameter,
     *   but separate methods are clearer
     */
    public int countBelowThreshold(double[] data, double threshold) {
        int count = 0;

        for (double value : data) {
            if (value < threshold) {  // Lesson 2: Conditional filtering
                count++;
            }
        }

        return count;
    }

    /**
     * Count values within range (inclusive)
     *
     * WHY this method:
     * - Pressure analysis needs range counting
     * - Demonstrates more complex conditional logic
     * - Reusable for any range-based analysis
     */
    public int countInRange(double[] data, double min, double max) {
        int count = 0;

        for (double value : data) {
            if (value >= min && value <= max) {  // Lesson 2: Compound conditional
                count++;
            }
        }

        return count;
    }

    // ======================================================================
    // DISPLAY METHODS
    // ======================================================================

    /**
     * Display statistics for one data type
     *
     * WHY void method:
     * - Purpose is to DISPLAY, not calculate
     * - Follows "Display = print" principle
     *
     * WHY parameters:
     * - Same method handles all three data types
     * - Flexible and reusable
     * - Demonstrates parameterization
     */
    public void displayStatistics(String dataType, double min, double max, double avg) {
        System.out.println(dataType + " Statistics:");
        System.out.println("  Minimum: " + String.format("%.2f", min));
        System.out.println("  Maximum: " + String.format("%.2f", max));
        System.out.println("  Average: " + String.format("%.2f", avg));
    }

    /**
     * Display separator line
     *
     * WHY separate method:
     * - Reusable formatting element
     * - Consistent visual separation
     * - Easy to change separator style in one place
     */
    public void displaySeparator() {
        System.out.println("--------------------------------");
    }

    // ======================================================================
    // MAIN COORDINATOR METHOD
    // ======================================================================

    /**
     * Generate comprehensive analysis report
     *
     * WHY this demonstrates excellent modular design:
     * - Coordinator delegates to helper methods
     * - Helper methods are reused multiple times (calculateAverage used 3 times!)
     * - Clear workflow from data input to report output
     * - Easy to add new data types (just call same helper methods)
     *
     * WHY array parameters:
     * - Main method provides data, this method processes it
     * - Separation of data from logic
     * - Could work with different data sets
     *
     * DESIGN PATTERN:
     * This is the COORDINATOR pattern - orchestrates helper methods
     * to accomplish a complex task through composition.
     *
     * @param temperatures Array of temperature readings
     * @param radiation Array of radiation readings
     * @param pressure Array of pressure readings
     */
    public void generateAnalysisReport(double[] temperatures, double[] radiation,
                                      double[] pressure) {
        // TEMPERATURE ANALYSIS
        System.out.println("TEMPERATURE ANALYSIS:");
        displaySeparator();

        // Calculate statistics using reusable methods
        double tempAvg = calculateAverage(temperatures);
        double tempMin = findMinimum(temperatures);
        double tempMax = findMaximum(temperatures);

        // Display statistics
        displayStatistics("Temperature (°C)", tempMin, tempMax, tempAvg);

        // Count specific conditions
        int coldDays = countBelowThreshold(temperatures, -43.0);
        System.out.println("  Readings below -43°C: " + coldDays);

        displaySeparator();
        System.out.println();

        // RADIATION ANALYSIS
        System.out.println("RADIATION ANALYSIS:");
        displaySeparator();

        // Calculate statistics using SAME methods (reusability!)
        double radAvg = calculateAverage(radiation);
        double radMin = findMinimum(radiation);
        double radMax = findMaximum(radiation);

        // Display statistics
        displayStatistics("Radiation (mSv/h)", radMin, radMax, radAvg);

        // Count specific conditions
        int highRadiation = countAboveThreshold(radiation, 0.23);
        System.out.println("  Readings above 0.23 mSv/h: " + highRadiation);

        displaySeparator();
        System.out.println();

        // PRESSURE ANALYSIS
        System.out.println("PRESSURE ANALYSIS:");
        displaySeparator();

        // Calculate statistics using SAME methods (reusability!)
        double pressAvg = calculateAverage(pressure);
        double pressMin = findMinimum(pressure);
        double pressMax = findMaximum(pressure);

        // Display statistics
        displayStatistics("Pressure (kPa)", pressMin, pressMax, pressAvg);

        // Count specific conditions
        int safeRange = countInRange(pressure, 98.0, 99.5);
        System.out.println("  Readings in safe range (98.0-99.5 kPa): " + safeRange);

        displaySeparator();
        System.out.println();

        // OVERALL MISSION SUMMARY
        System.out.println("OVERALL MISSION SUMMARY:");
        displaySeparator();
        System.out.println("Sol 204-212 Data Collection Complete");
        System.out.println("Total measurements per sensor: " + temperatures.length);
        System.out.println("All data analyzed successfully");

        // Integration demonstration
        System.out.println("\nThis analysis demonstrates:");
        System.out.println("✓ Modular method design (reusable calculations)");
        System.out.println("✓ Method composition (coordinator + helpers)");
        System.out.println("✓ Integration of Lessons 1-5");
    }

    // ======================================================================
    // COMMON MISTAKES AVOIDED IN THIS SOLUTION
    // ======================================================================
    //
    // 1. MISTAKE: Repeating code for each data type
    //    SOLUTION: Created reusable methods (calculateAverage works for all!)
    //
    // 2. MISTAKE: One giant method with all logic
    //    SOLUTION: Broke into ~10 focused methods, each with clear purpose
    //
    // 3. MISTAKE: Printing from calculation methods
    //    SOLUTION: Calculation methods return values, display methods print
    //
    // 4. MISTAKE: Not using arrays effectively
    //    SOLUTION: Methods accept arrays as parameters, process with loops
    //
    // 5. MISTAKE: Hard-coding thresholds everywhere
    //    SOLUTION: Passed thresholds as parameters for flexibility
    //
    // ======================================================================

    // ======================================================================
    // INTEGRATION WITH ALL PREVIOUS LESSONS
    // ======================================================================
    //
    // Lesson 1 (Variables and Data Types):
    // - Variables store calculated results (tempAvg, coldDays, etc.)
    // - Appropriate data types (double for measurements, int for counts)
    //
    // Lesson 2 (Conditionals):
    // - Threshold comparisons in counting methods
    // - Range checks (value >= min && value <= max)
    // - Decision logic throughout
    //
    // Lesson 3 (Loops):
    // - Enhanced for-each loops process arrays
    // - Standard for loops with index access
    // - Accumulator pattern in calculateAverage
    //
    // Lesson 4 (Arrays):
    // - Arrays as method parameters
    // - Array length property used
    // - Processing collections of sensor data
    //
    // Lesson 5 (Methods):
    // - Modular design (10 methods, each with one job)
    // - Method composition (coordinator calling helpers)
    // - Return values for flexibility
    // - Parameters for reusability
    // - Separation of calculation and display
    //
    // ======================================================================

    // ======================================================================
    // REFLECTION ANSWERS
    // ======================================================================
    //
    // Q1: How did you decide which methods to create?
    // A: Identified repeated operations (calculate average, find min/max,
    //    count thresholds) and made them separate methods. Followed
    //    "one method, one job" principle. Created reusable methods that
    //    work for any data type.
    //
    // Q2: Which methods are reusable for all three data types?
    // A: calculateAverage(), findMinimum(), findMaximum(),
    //    countAboveThreshold(), countBelowThreshold(), countInRange(),
    //    displayStatistics(), displaySeparator()
    //    - Most methods! This demonstrates good modular design.
    //
    // Q3: How does modular design make debugging easier?
    // A: Each method can be tested independently. If average is wrong,
    //    test calculateAverage() in isolation. If a threshold count is
    //    wrong, test just that counting method. Isolates problems!
    //
    // Q4: If adding battery data, how many new methods needed?
    // A: ZERO new calculation methods! Just call existing methods:
    //    batteryAvg = calculateAverage(batteryLevels)
    //    batteryMin = findMinimum(batteryLevels)
    //    etc.
    //    This demonstrates the power of reusable modular design!
    //
    // Q5: What did you learn about modular design?
    // A: - Break problems into small, focused methods
    //    - Create generic, reusable methods when possible
    //    - Separate calculation from display
    //    - Use method composition (coordinator + helpers)
    //    - "One method, one job" makes code maintainable
    //    - Modular design reduces code duplication
    //
    // ======================================================================

    // ======================================================================
    // DESIGN THINKING NOTES
    // ======================================================================
    //
    // This solution showcases MODULAR DESIGN PRINCIPLES:
    //
    // 1. REUSABILITY:
    //    calculateAverage() called 3 times (once per data type)
    //    Same pattern for findMinimum(), findMaximum(), etc.
    //
    // 2. SEPARATION OF CONCERNS:
    //    - Calculation methods: return values
    //    - Display methods: print formatted output
    //    - Coordinator: orchestrates workflow
    //
    // 3. ONE METHOD, ONE JOB:
    //    Each method has clear, focused responsibility
    //
    // 4. DRY (Don't Repeat Yourself):
    //    No duplicate code - reuse methods instead
    //
    // 5. COMPOSITION:
    //    generateAnalysisReport() accomplishes complex task
    //    by calling simpler helper methods
    //
    // This is PROFESSIONAL software design!
    //
    // ======================================================================
}
