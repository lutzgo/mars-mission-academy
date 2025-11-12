/**
 * Exercise 4 SOLUTION: Multi-Array Search Tool - Extension Challenge
 * Sol 249-253 (5 Sols)
 *
 * This is ONE POSSIBLE SOLUTION with WHY-focused comments.
 * There are many valid approaches - this demonstrates one way.
 *
 * Mars Mission Programming Academy
 * Lesson 6: Searching Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension_Solution {

    public static void main(String[] args) {
        System.out.println("=== ENVIRONMENTAL MONITORING SYSTEM ===\n");

        Exercise04_Extension_Solution mission = new Exercise04_Extension_Solution();

        // Environmental data (chronologically sorted by Sol number)
        // Sol 0-29: 30 days of Mars base environmental readings

        // Temperature readings in Celsius (chronologically sorted)
        double[] temperatures = {
            -35.2, -32.8, -38.5, -30.1, -25.7, -28.3, -33.9, -31.4, -29.6, -27.2,
            -26.8, -24.5, -22.3, -20.1, -18.7, -21.4, -23.6, -25.9, -28.1, -30.5,
            -32.7, -35.1, -37.4, -33.8, -30.2, -27.9, -25.4, -23.1, -21.8, -19.5
        };

        // Radiation levels in mSv/h (chronologically sorted)
        double[] radiation = {
            0.23, 0.25, 0.22, 0.28, 0.31, 0.45, 0.52, 0.48, 0.35, 0.29,
            0.26, 0.24, 0.27, 0.33, 0.38, 0.42, 0.55, 0.61, 0.58, 0.47,
            0.39, 0.32, 0.28, 0.25, 0.23, 0.21, 0.24, 0.29, 0.35, 0.41
        };

        // Power consumption in kWh (chronologically sorted)
        double[] powerConsumption = {
            725, 682, 695, 710, 748, 690, 665, 625, 598, 580,
            605, 640, 675, 710, 745, 780, 765, 730, 695, 660,
            625, 590, 555, 520, 485, 510, 545, 580, 615, 650
        };

        System.out.println("[SOL 249] ENVIRONMENTAL DATA OVERVIEW");
        System.out.println("================================================");
        System.out.println("Monitoring 30 Sols of environmental data:");
        System.out.println("  - Temperature readings (Celsius)");
        System.out.println("  - Radiation levels (mSv/h)");
        System.out.println("  - Power consumption (kWh)");
        System.out.println("All data chronologically sorted by Sol number");
        System.out.println("================================================\n");

        // TODO 4.1: Find first temperature above threshold
        mission.findFirstTemperatureAbove(temperatures, -20.0);
        System.out.println();

        // TODO 4.2: Find all radiation spikes
        mission.findAllRadiationSpikes(radiation, 0.5);
        System.out.println();

        // TODO 4.3: Find low power Sols
        mission.findLowPowerSols(powerConsumption, 600.0);
        System.out.println();

        // TODO 4.4: Comprehensive report
        mission.comprehensiveEnvironmentalReport(temperatures, radiation, powerConsumption);

        // TODO 4.5: Extension challenge
        mission.findOptimalSols(temperatures, radiation, powerConsumption);

        System.out.println("\n================================================");
        System.out.println("[SOL 253] ENVIRONMENTAL MONITORING COMPLETE");
        System.out.println("================================================");

        System.out.println("\n=== Exercise 4 Extension Challenge Complete ===");
    }

    /**
     * TODO 4.1 SOLUTION: Find first Sol with temperature above threshold
     *
     * WHY linear search:
     * - Data is chronologically sorted (by Sol), not by temperature
     * - We're searching by temperature VALUE, not Sol number
     * - Must check each reading sequentially
     * - Binary search won't work here (not sorted by search criteria)
     *
     * Design decisions:
     * - Return Sol number (index) for position information
     * - Display result within method for clear output
     * - Show actual temperature for context
     *
     * Alternative approaches:
     * - Could return index and let caller display
     * - Could return temperature value
     * - This approach balances information and clarity
     *
     * @param temps Array of temperature readings
     * @param threshold Temperature threshold to exceed
     * @return Sol number (index) where temperature first exceeds threshold, or -1
     */
    public int findFirstTemperatureAbove(double[] temps, double threshold) {
        System.out.println("[SOL 250] TEMPERATURE ANALYSIS");
        System.out.println("Searching for first temperature above " + threshold + " degrees C...");

        // WHY linear search: Searching by value, not by chronological order
        for (int sol = 0; sol < temps.length; sol++) {
            // WHY > threshold: Looking for temperatures ABOVE (exceeding) threshold
            if (temps[sol] > threshold) {
                System.out.println("  Result: First occurrence at Sol " + sol);
                System.out.println("  Temperature: " + temps[sol] + " degrees C");
                System.out.println("  Status: Favorable conditions detected");
                return sol;
            }
        }

        // WHY return -1 after loop: No Sol exceeded threshold
        System.out.println("  Result: No Sols exceeded " + threshold + " degrees C");
        System.out.println("  Status: All Sols below threshold");
        return -1;
    }

    /**
     * TODO 4.2 SOLUTION: Find ALL Sols with radiation spikes above threshold
     *
     * WHY this approach:
     * - Combines searching with filtering (Lesson 4 pattern)
     * - Need ALL matches, not just first (can't stop early)
     * - Must check every element in array
     * - Count spikes for summary information
     *
     * Design decisions:
     * - Void return: display results within method
     * - Count spikes for statistical summary
     * - Show each spike with Sol number and value
     * - Provide actionable information for mission planning
     *
     * Alternative approaches:
     * - Could return array of Sol numbers
     * - Could return count only
     * - This approach provides detailed report format
     *
     * Integration:
     * - Uses loop traversal from Lesson 3
     * - Uses conditional filtering from Lesson 2
     * - Uses array access from Lesson 4
     * - Combines with search concept from Lesson 6
     *
     * @param rad Array of radiation readings
     * @param threshold Radiation threshold for "spike"
     */
    public void findAllRadiationSpikes(double[] rad, double threshold) {
        System.out.println("[SOL 251] RADIATION ANALYSIS");
        System.out.println("Searching for ALL radiation spikes above " + threshold + " mSv/h...");

        // WHY counter: Track number of spikes for summary
        int spikeCount = 0;

        // WHY check all elements: Need ALL matches, not just first
        for (int sol = 0; sol < rad.length; sol++) {
            if (rad[sol] > threshold) {
                // WHY display immediately: Show each spike as found
                displaySol(sol, "Radiation spike", rad[sol], "mSv/h");
                spikeCount++;
            }
        }

        // WHY summary: Provide overview for mission planning
        System.out.println("  Summary: " + spikeCount + " radiation spike(s) detected");
        if (spikeCount > 0) {
            System.out.println("  Recommendation: Limit outdoor activities on spike days");
        } else {
            System.out.println("  Status: All radiation levels within safe range");
        }
    }

    /**
     * TODO 4.3 SOLUTION: Find Sols with low power consumption
     *
     * WHY similar to 4.2:
     * - Same pattern as radiation spikes
     * - Looking for values BELOW threshold (instead of above)
     * - Need all matches for complete analysis
     *
     * Design decisions:
     * - Show all low-power Sols for investigation
     * - Count occurrences for trend analysis
     * - Provide recommendations based on findings
     *
     * Real-world application:
     * - Low power could indicate system issues
     * - Or could indicate successful efficiency
     * - Context determines interpretation
     *
     * @param power Array of power consumption readings
     * @param threshold Minimum acceptable power level
     */
    public void findLowPowerSols(double[] power, double threshold) {
        System.out.println("[SOL 252] POWER CONSUMPTION ANALYSIS");
        System.out.println("Searching for Sols with power below " + threshold + " kWh...");

        int lowPowerCount = 0;

        // WHY check all: Need complete picture of power trends
        for (int sol = 0; sol < power.length; sol++) {
            // WHY < threshold: Looking for power BELOW minimum
            if (power[sol] < threshold) {
                displaySol(sol, "Low power", power[sol], "kWh");
                lowPowerCount++;
            }
        }

        System.out.println("  Summary: " + lowPowerCount + " low-power Sol(s) detected");
        if (lowPowerCount > 0) {
            System.out.println("  Recommendation: Investigate power systems for inefficiencies");
        } else {
            System.out.println("  Status: All power levels meet minimum threshold");
        }
    }

    /**
     * TODO 4.4 SOLUTION: Comprehensive environmental report
     *
     * WHY comprehensive approach:
     * - Combines all individual searches
     * - Provides holistic view of environmental conditions
     * - Includes statistical analysis beyond simple searching
     * - Makes actionable recommendations
     *
     * Design decisions:
     * - Reuse previous methods where applicable
     * - Add additional analysis (averages, extremes)
     * - Structured report format
     * - Mission-focused recommendations
     *
     * Additional analysis beyond searching:
     * - Calculate averages (accumulator pattern from Lesson 4)
     * - Find minimum and maximum values
     * - Identify trends and patterns
     * - Correlate findings across arrays
     *
     * @param temps Temperature array
     * @param rad Radiation array
     * @param power Power consumption array
     */
    public void comprehensiveEnvironmentalReport(double[] temps, double[] rad, double[] power) {
        System.out.println("\n[SOL 253] COMPREHENSIVE ENVIRONMENTAL REPORT");
        System.out.println("================================================");

        // TEMPERATURE ANALYSIS
        System.out.println("\nTemperature Analysis:");

        // WHY find extremes: Important for mission planning
        double coldest = temps[0];
        int coldestSol = 0;
        double warmest = temps[0];
        int warmestSol = 0;
        double tempSum = 0;

        for (int sol = 0; sol < temps.length; sol++) {
            // Track extremes
            if (temps[sol] < coldest) {
                coldest = temps[sol];
                coldestSol = sol;
            }
            if (temps[sol] > warmest) {
                warmest = temps[sol];
                warmestSol = sol;
            }
            // Accumulate for average
            tempSum += temps[sol];
        }

        double tempAverage = tempSum / temps.length;

        System.out.println("  Coldest Sol: Sol " + coldestSol + " (" + coldest + " C)");
        System.out.println("  Warmest Sol: Sol " + warmestSol + " (" + warmest + " C)");
        System.out.println("  Average: " + String.format("%.1f", tempAverage) + " C");

        // RADIATION ANALYSIS
        System.out.println("\nRadiation Analysis:");

        double highestRad = 0;
        int highestRadSol = 0;
        double radSum = 0;
        int spikeCount = 0;
        double spikeThreshold = 0.5;

        for (int sol = 0; sol < rad.length; sol++) {
            if (rad[sol] > highestRad) {
                highestRad = rad[sol];
                highestRadSol = sol;
            }
            radSum += rad[sol];

            if (rad[sol] > spikeThreshold) {
                spikeCount++;
            }
        }

        double radAverage = radSum / rad.length;

        System.out.println("  Total radiation spikes (>" + spikeThreshold + " mSv/h): " + spikeCount + " Sols");
        System.out.println("  Highest reading: Sol " + highestRadSol + " (" + highestRad + " mSv/h)");
        System.out.println("  Average radiation: " + String.format("%.2f", radAverage) + " mSv/h");

        // POWER ANALYSIS
        System.out.println("\nPower Analysis:");

        double highestPower = power[0];
        int highestPowerSol = 0;
        double powerSum = 0;
        int lowPowerCount = 0;
        double powerThreshold = 600.0;

        for (int sol = 0; sol < power.length; sol++) {
            if (power[sol] > highestPower) {
                highestPower = power[sol];
                highestPowerSol = sol;
            }
            powerSum += power[sol];

            if (power[sol] < powerThreshold) {
                lowPowerCount++;
            }
        }

        double powerAverage = powerSum / power.length;

        System.out.println("  Average consumption: " + String.format("%.0f", powerAverage) + " kWh");
        System.out.println("  Low power events (<" + powerThreshold + " kWh): " + lowPowerCount + " Sols");
        System.out.println("  Highest consumption: Sol " + highestPowerSol + " (" + String.format("%.0f", highestPower) + " kWh)");

        // OVERALL ASSESSMENT
        System.out.println("\nOverall Assessment:");
        // WHY categorize: Helps prioritize mission activities
        int safeSols = 0;
        int warningSols = 0;
        int criticalSols = 0;

        for (int sol = 0; sol < temps.length; sol++) {
            // WHY multiple criteria: Real conditions involve all factors
            boolean tempSafe = temps[sol] > -35.0 && temps[sol] < -15.0;
            boolean radSafe = rad[sol] < 0.5;
            boolean powerSafe = power[sol] > 500;

            if (tempSafe && radSafe && powerSafe) {
                safeSols++;
            } else if (!tempSafe || rad[sol] > 0.6 || power[sol] < 400) {
                criticalSols++;
            } else {
                warningSols++;
            }
        }

        System.out.println("  Safe Sols for outdoor activities: " + safeSols + " Sols");
        System.out.println("  Warning-level Sols: " + warningSols + " Sols");
        System.out.println("  Critical-level Sols: " + criticalSols + " Sols");

        // RECOMMENDATIONS
        System.out.println("\nRecommendations:");
        System.out.println("  - Schedule EVA missions during warmer periods (Sols " + (warmestSol-2) + "-" + (warmestSol+2) + ")");
        if (spikeCount > 0) {
            System.out.println("  - Avoid outdoor activities on high radiation days");
        }
        if (lowPowerCount > 5) {
            System.out.println("  - Investigate power systems for potential inefficiencies");
        }
        System.out.println("  - Continue monitoring all environmental parameters");

        System.out.println("================================================");
    }

    /**
     * TODO 4.5 SOLUTION: Extension challenge - Find optimal Sols for EVA
     *
     * WHY coordinated search:
     * - Must check ALL THREE conditions simultaneously
     * - A Sol is optimal only if ALL conditions are met
     * - Demonstrates complex multi-criteria filtering
     *
     * Safe ranges:
     * - Temperature: -30 C to -20 C (not too cold, not approaching thaw)
     * - Radiation: below 0.4 mSv/h (safe for extended exposure)
     * - Power: above 600 kWh (sufficient for life support + EVA)
     *
     * Design decisions:
     * - Loop through all Sols once
     * - Check all three conditions with && logic
     * - Display each optimal Sol with all values
     * - Provide summary and best recommendations
     *
     * Integration - synthesizes ALL lessons:
     * - Variables (Lesson 1): boolean flags, thresholds
     * - Conditionals (Lesson 2): multi-criteria with &&
     * - Loops (Lesson 3): iteration through arrays
     * - Arrays (Lesson 4): parallel array access
     * - Methods (Lesson 5): encapsulation
     * - Searching (Lesson 6): finding specific conditions
     *
     * @param temps Temperature array
     * @param rad Radiation array
     * @param power Power consumption array
     */
    public void findOptimalSols(double[] temps, double[] rad, double[] power) {
        System.out.println("\n[SOL 253] EXTENSION: Finding optimal Sols for EVA missions");
        System.out.println("Safe ranges: Temp [-30, -20] C, Rad <0.4 mSv/h, Power >600 kWh");
        System.out.println("================================================");

        int optimalCount = 0;

        // WHY single loop: Efficient - check all arrays in one pass
        for (int sol = 0; sol < temps.length; sol++) {
            // WHY separate boolean variables: Clarity and debugging
            boolean tempOK = (temps[sol] >= -30.0) && (temps[sol] <= -20.0);
            boolean radOK = rad[sol] < 0.4;
            boolean powerOK = power[sol] > 600.0;

            // WHY AND logic: ALL conditions must be true
            if (tempOK && radOK && powerOK) {
                System.out.println("  Sol " + sol + ": OPTIMAL");
                System.out.println("    Temp=" + String.format("%.1f", temps[sol]) + " C, " +
                                   "Rad=" + String.format("%.2f", rad[sol]) + " mSv/h, " +
                                   "Power=" + String.format("%.0f", power[sol]) + " kWh");
                optimalCount++;
            }
        }

        System.out.println("\nSummary:");
        System.out.println("  Total optimal Sols identified: " + optimalCount);

        if (optimalCount > 0) {
            System.out.println("  Recommendation: Schedule extended EVA missions on optimal Sols");
            System.out.println("  These Sols provide the best safety margin for outdoor activities");
        } else {
            System.out.println("  Recommendation: No Sols meet ALL optimal criteria");
            System.out.println("  Consider relaxing one constraint or waiting for better conditions");
        }

        System.out.println("================================================");
    }

    /**
     * Helper to format output consistently.
     *
     * WHY utility method: Consistent formatting across all output
     * WHY String.format: Clean numeric formatting for readability
     */
    public void displaySol(int solNumber, String eventType, double value, String unit) {
        System.out.println("  Sol " + solNumber + ": " + eventType + " = " + String.format("%.2f", value) + " " + unit);
    }
}
