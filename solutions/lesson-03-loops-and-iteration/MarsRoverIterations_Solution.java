/**
 * Mars Rover Iterations - REFERENCE IMPLEMENTATION ONLY
 *
 * ===================================================================
 * THIS FILE IS FOR STUDY AND REFERENCE - DO NOT EDIT
 * ===================================================================
 *
 * This reference implementation demonstrates all loop concepts covered
 * in Lektion 3. Study this code to see working examples of:
 *
 * 1. while loops (countdown sequences)
 * 2. for loops (known iteration counts)
 * 3. do-while loops (syntax introduction only)
 * 4. Nested loops (multi-dimensional operations)
 * 5. Integration with variables (Lektion 1) and conditionals (Lektion 2)
 * 6. Accumulator patterns for data aggregation
 *
 * Mission Context: This program demonstrates various repetitive operations
 * that a Mars rover performs: system initialization, sensor monitoring over
 * multiple Sols, data pattern analysis, and grid scanning for geological surveys.
 *
 * Learning Objectives Demonstrated:
 * - Loop initialization, condition, and increment/decrement
 * - Choosing appropriate loop types for different scenarios
 * - Avoiding common pitfalls (infinite loops, off-by-one errors, scope issues)
 * - Accumulator patterns for running totals and averages
 * - Nested loop execution order
 * - Integration of loops with conditionals and variables
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverIterations_REFERENCE_ONLY {

    public static void main(String[] args) {

        System.out.println("================================================");
        System.out.println("MARS ROVER ITERATIONS - REFERENCE IMPLEMENTATION");
        System.out.println("Demonstrating Loop Concepts (Lektion 3)");
        System.out.println("================================================\n");

        // ===============================================================
        // ABSCHNITT 1: WHILE LOOPS - System Initialization Countdown
        // ===============================================================
        // Demonstrates: while loop with countdown pattern
        // Use Case: When you need condition-based iteration
        // Common Pitfall: Forgetting to modify loop control variable
        //                 (countdown-- is critical!)

        System.out.println("[SOL 90] ABSCHNITT 1: WHILE LOOP DEMONSTRATION");
        System.out.println("================================================");
        System.out.println("[SOL 90] PRIMARY SYSTEMS COUNTDOWN:\n");

        // Initialize countdown variable - this MUST be done before the loop
        int countdown = 10;

        // while loop checks condition BEFORE each iteration
        // Loop will repeat as long as countdown > 0 is true
        while (countdown > 0) {
            System.out.println("[SOL 90] T-minus " + countdown + " seconds...");

            // CRITICAL: Must modify loop control variable
            // Without this line, the loop would run forever (infinite loop!)
            countdown--;
        }

        System.out.println("[SOL 90] PRIMARY SYSTEMS INITIALIZATION COMPLETE\n");

        // Second while loop example: Component activation
        System.out.println("[SOL 90] COMPONENT ACTIVATION SEQUENCE:\n");

        int componentNumber = 5;
        while (componentNumber > 0) {
            System.out.println("[SOL 90] Activating component " + componentNumber + "...");
            componentNumber--;
        }

        System.out.println("[SOL 90] ALL COMPONENTS ACTIVATED\n");
        System.out.println("================================================\n\n");

        // ===============================================================
        // ABSCHNITT 2: FOR LOOPS - Multi-Sol-Sensordatenverarbeitung
        // ===============================================================
        // Demonstrates: for loop with accumulator pattern
        // Use Case: When you know exact number of iterations needed
        // Common Pitfall: Off-by-one errors (< vs <=)

        System.out.println("[SOL 92] ABSCHNITT 2: FOR LOOP DEMONSTRATION");
        System.out.println("================================================");
        System.out.println("Verarbeite Temperaturdaten von Sol 92 to Sol 101...\n");

        // Initialisiere Akkumulatoren BEFORE the loop
        // Why initialize to 0? So we start with empty accumulation
        double temperatureTotal = 0.0;
        int readingsCount = 0;

        // for loop has three parts:
        // 1. Initialization: int sol = 92 (starting value)
        // 2. Condition: sol <= 101 (continue while true)
        // 3. Erhöhe: sol++ (after each iteration)
        //
        // Note: sol <= 101 schließt Sol 101 ein (10 total Sols)
        //       sol < 101 würde bei Sol 100 stoppen (nur 9 Sols) - Off-by-One-Fehler!
        for (int sol = 92; sol <= 101; sol++) {
            // Simuliere Temperaturlesung for this Sol
            double temperature = -45.0 + (sol % 5);

            // Display per-iteration progress
            System.out.println("[SOL " + sol + "] Processing reading " +
                             (readingsCount + 1) + ": " + temperature + " °C");

            // Update accumulators inside loop
            temperatureTotal += temperature;  // Same as: temperatureTotal = temperatureTotal + temperature
            readingsCount++;
        }

        // Calculate statistics AFTER loop completes
        // Using accumulators to compute average
        double averageTemperature = temperatureTotal / readingsCount;

        System.out.println("\n================================================");
        System.out.println("[SOL 101] STATUS: Datenverarbeitung abgeschlossen");
        System.out.println("Gesamtlesevorgänge verarbeitet: " + readingsCount);
        System.out.println("Gesamtakkumulierte Temperatur: " + temperatureTotal + " °C");
        System.out.println("Durchschnittstemperatur: " + averageTemperature + " °C");
        System.out.println("================================================\n\n");

        // ===============================================================
        // ABSCHNITT 3: DO-WHILE LOOPS - Syntax Introduction
        // ===============================================================
        // Demonstrates: do-while loop syntax
        // Use Case: When loop must execute at least once
        // Key Difference: Checks condition AFTER each iteration
        //
        // NOTE: Students should understand syntax but won't implement
        //       in exercises. Included for awareness only.

        System.out.println("[SOL 103] ABSCHNITT 3: DO-WHILE LOOP (SYNTAX ONLY)");
        System.out.println("================================================");
        System.out.println("Communication link retry sequence:\n");

        int attempt = 1;

        // do-while executes body first, THEN checks condition
        // Guarantees at least one execution even if condition is false
        do {
            System.out.println("[SOL 103] Attempt " + attempt + " to establish communication link");
            attempt++;
        } while (attempt <= 3);

        System.out.println("[SOL 103] Communication link established");
        System.out.println("================================================\n\n");

        // ===============================================================
        // ABSCHNITT 4: FOR LOOPS + CONDITIONALS - Data Pattern Analysis
        // ===============================================================
        // Demonstrates: Integration of loops (Lektion 3) with conditionals (Lektion 2)
        // Use Case: Analyzing data patterns with multiple categories
        // Common Pitfall: Not initializing all counters before loop

        System.out.println("[SOL 105] ABSCHNITT 4: FOR LOOP + CONDITIONAL LOGIC");
        System.out.println("================================================");
        System.out.println("Analyzing 20 Sols of sensor data (Sol 105-124)...\n");

        // Initialize category counters - all start at 0
        // Why 0? We haven't counted anything yet!
        int extremeColdCount = 0;
        int lowBatteryCount = 0;
        int highRadiationCount = 0;
        int normalOpsCount = 0;

        // Process 20 Sols of data
        for (int sol = 105; sol <= 124; sol++) {
            // Simulate sensor readings (using formulas for variety)
            double temperature = -50.0 + ((sol % 10) - 5) * 3;
            int battery = 30 + (sol % 40);
            double radiation = 0.15 + (sol % 8) * 0.03;

            // Classify this Sol based on conditions (integrating Lektion 2!)
            String status;
            if (temperature < -60) {
                extremeColdCount++;
                status = "EXTREME COLD EVENT";
            } else if (battery < 20) {
                lowBatteryCount++;
                status = "LOW BATTERY EVENT";
            } else if (radiation >= 0.3) {
                highRadiationCount++;
                status = "HIGH RADIATION EVENT";
            } else {
                normalOpsCount++;
                status = "NORMAL OPERATIONS";
            }

            // Display per-Sol classification
            System.out.println("[SOL " + sol + "] Temp: " + temperature + "°C | " +
                             "Battery: " + battery + "% | " +
                             "Radiation: " + radiation + " | " +
                             "Status: " + status);
        }

        // Calculate percentages (20 Sols total)
        // Using 20.0 (not 20) for double division to get decimal results
        double extremeColdPercent = (extremeColdCount / 20.0) * 100;
        double lowBatteryPercent = (lowBatteryCount / 20.0) * 100;
        double highRadiationPercent = (highRadiationCount / 20.0) * 100;
        double normalOpsPercent = (normalOpsCount / 20.0) * 100;

        System.out.println("\n================================================");
        System.out.println("[SOL 124] PATTERN ANALYSIS SUMMARY:");
        System.out.println("Total Sols analyzed: 20");
        System.out.println("Extreme cold events: " + extremeColdCount + " (" + extremeColdPercent + "%)");
        System.out.println("Low battery events: " + lowBatteryCount + " (" + lowBatteryPercent + "%)");
        System.out.println("High radiation events: " + highRadiationCount + " (" + highRadiationPercent + "%)");
        System.out.println("Normal operations: " + normalOpsCount + " (" + normalOpsPercent + "%)");
        System.out.println("================================================\n\n");

        // ===============================================================
        // ABSCHNITT 5: NESTED LOOPS - Grid Scanning
        // ===============================================================
        // Demonstrates: Nested loop structure and execution order
        // Use Case: Multi-dimensional operations (rows and columns)
        // Common Pitfall: Using same variable name for both loops (scope issue)
        // Key Concept: Inner loop completes fully for each outer loop iteration

        System.out.println("[SOL 126] ABSCHNITT 5: NESTED LOOPS - GRID SCANNING");
        System.out.println("================================================");
        System.out.println("Geological grid survey: 4 rows x 5 columns\n");

        int totalScans = 0;

        // Outer loop: iterates through rows
        // Using descriptive name 'row' (not 'i') for clarity
        for (int row = 1; row <= 4; row++) {

            // Inner loop: iterates through columns
            // MUST use different variable name than outer loop!
            // Using descriptive name 'col' (not 'j') for clarity
            for (int col = 1; col <= 5; col++) {

                // Simulate terrain classification
                String terrainType;
                if ((row + col) % 3 == 0) {
                    terrainType = "Rocky";
                } else if ((row + col) % 3 == 1) {
                    terrainType = "Sandy";
                } else {
                    terrainType = "Mixed";
                }

                System.out.println("[SOL 126] Scanning position [" + row + "," + col + "]: " +
                                 terrainType + " terrain detected");

                totalScans++;
            }
        }

        // How many times did the innermost code execute?
        // outer iterations × inner iterations = 4 rows × 5 columns = 20 total scans
        System.out.println("\n[SOL 126] Grid scan complete.");
        System.out.println("Total positions scanned: " + totalScans);
        System.out.println("Expected: 4 rows × 5 columns = 20 positions");
        System.out.println("================================================\n\n");

        // ===============================================================
        // ABSCHNITT 6: NESTED LOOPS - Multi-Day Multi-Sensor Collection
        // ===============================================================
        // Demonstrates: Nested loops with conditional logic
        // Use Case: Collecting multiple sensor readings per Sol over multiple Sols

        System.out.println("[SOL 127] ABSCHNITT 6: MULTI-DAY DATA COLLECTION");
        System.out.println("================================================");
        System.out.println("Collecting 3 sensor readings per Sol for 4 Sols (Sol 127-130)...\n");

        int totalReadings = 0;
        int interestingFindings = 0;

        // Outer loop: iterate through Sols
        for (int sol = 127; sol <= 130; sol++) {
            System.out.println("[SOL " + sol + "] Daily sensor collection:");

            // Inner loop: collect readings from 3 sensors each Sol
            for (int sensor = 1; sensor <= 3; sensor++) {

                // Simulate sensor reading
                double reading = 25.0 + (sol * sensor % 15);

                // Apply conditional logic to identify interesting findings
                String classification;
                if (reading > 35.0) {
                    classification = "INTERESTING";
                    interestingFindings++;
                } else {
                    classification = "NORMAL";
                }

                System.out.println("  [SOL " + sol + "] Sensor " + sensor + ": " +
                                 reading + " (" + classification + ")");

                totalReadings++;
            }
            System.out.println();
        }

        // Calculate summary statistics
        // Total readings = 4 Sols × 3 sensors = 12 readings
        double interestingPercent = (interestingFindings / (double)totalReadings) * 100;

        System.out.println("================================================");
        System.out.println("[SOL 130] COLLECTION SUMMARY:");
        System.out.println("Total Sols monitored: 4");
        System.out.println("Total readings collected: " + totalReadings);
        System.out.println("Expected: 4 Sols × 3 sensors = 12 readings");
        System.out.println("Interesting findings: " + interestingFindings +
                         " (" + String.format("%.1f", interestingPercent) + "%)");
        System.out.println("================================================\n\n");

        // ===============================================================
        // MISSION COMPLETE
        // ===============================================================

        System.out.println("================================================");
        System.out.println("[SOL 130] REFERENCE IMPLEMENTATION COMPLETE");
        System.out.println("================================================");
        System.out.println("You have seen demonstrations of:");
        System.out.println("✓ while loops (countdown sequences)");
        System.out.println("✓ for loops (known iteration counts)");
        System.out.println("✓ do-while loops (syntax awareness)");
        System.out.println("✓ Nested loops (multi-dimensional operations)");
        System.out.println("✓ Accumulators (running totals and averages)");
        System.out.println("✓ Integration with conditionals and variables");
        System.out.println("\nNow practice these concepts in Exercises 01-04!");
        System.out.println("================================================");
    }
}

/*
 * KEY CONCEPTS DEMONSTRATED:
 *
 * 1. WHILE LOOPS
 *    - Use when condition-based iteration needed
 *    - Check condition BEFORE each iteration
 *    - Must modify control variable um Endlosschleifen zu vermeiden
 *
 * 2. FOR LOOPS
 *    - Use when you know exact number of iterations
 *    - Three parts: Initialisierung; Bedingung; Erhöhung
 *    - Natural choice for counting through ranges
 *
 * 3. DO-WHILE LOOPS
 *    - Execute body first, check condition after
 *    - Guarantees at least one execution
 *    - Less common than while/for but useful for specific cases
 *
 * 4. NESTED LOOPS
 *    - Loop inside another loop
 *    - Inner loop completes fully for each outer loop iteration
 *    - Total iterations = outer count × inner count
 *    - Use different variable names for outer and inner loops!
 *
 * 5. ACCUMULATOR PATTERN
 *    - Initialize before loop (usually to 0)
 *    - Update inside loop (add/count each iteration)
 *    - Use after loop (calculate averages, display totals)
 *
 * 6. COMMON PITFALLS TO AVOID
 *    - Infinite loops: Always modify loop control variable
 *    - Off-by-one errors: Be careful with < vs <=
 *    - Scope issues: Loop variables only exist inside loop
 *    - Wrong loop choice: Use for when count is known, while otherwise
 *    - Modifying loop variable incorrectly: Let for loop handle increment
 *    - Not resetting accumulators: Initialize before each new use
 */
