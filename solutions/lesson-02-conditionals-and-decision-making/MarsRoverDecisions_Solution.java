/**
 * Mars Rover Decision System - SOLUTION VERSION
 *
 * This is the solution version of the reference implementation.
 * It demonstrates all conditional logic concepts from Lesson 2 in a
 * complete, working program.
 *
 * Concepts Demonstrated:
 * - Basic if statements (Section 2)
 * - if-else statements with && operator (Section 3)
 * - else-if chains with || operator (Section 4)
 * - Nested conditionals (Section 5)
 * - Complex boolean expressions (Section 6)
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverDecisions_Solution {

    public static void main(String[] args) {

        System.out.println("[SOL 55] MARS ROVER AUTONOMOUS DECISION SYSTEM");
        System.out.println("==================================================");


        // ===================================================================
        // SECTION 1: SENSOR DATA AND MISSION PARAMETERS
        // ===================================================================

        double temperature = -45.8;
        double pressure = 610.2;
        double radiation = 0.28;

        int battery = 65;
        boolean isCharging = false;

        boolean obstacleLeft = false;
        boolean obstacleRight = true;
        boolean cliffAhead = false;
        boolean terrainStable = true;

        boolean hazardDetected = false;
        boolean sampleTargetNearby = true;

        System.out.println("Sensor Data Loaded - Beginning Decision Analysis");
        System.out.println();


        // ===================================================================
        // SECTION 2: BASIC IF STATEMENTS (Single Conditions)
        // ===================================================================

        System.out.println("--- SAFETY CHECKS (Basic If Statements) ---");

        if (temperature < -60) {
            System.out.println("WARNING: Extreme cold detected - Temperature: " + temperature + " C");
            System.out.println("  → Risk of equipment damage. Activating heaters.");
        }

        if (temperature > 20) {
            System.out.println("WARNING: Unusual heat detected - Temperature: " + temperature + " C");
        }

        if (battery < 10) {
            System.out.println("CRITICAL: Battery critically low - " + battery + "%");
            System.out.println("  → Entering safe mode immediately");
        }

        if (battery == 100) {
            System.out.println("STATUS: Battery fully charged - 100%");
        }

        if (radiation >= 0.3) {
            System.out.println("ALERT: Elevated radiation levels - " + radiation + " mSv/day");
        }

        System.out.println();


        // ===================================================================
        // SECTION 3: IF-ELSE STATEMENTS (Binary Decisions)
        // ===================================================================

        System.out.println("--- POWER MANAGEMENT (if-else with &&) ---");

        if (battery < 20 && !isCharging) {
            System.out.println("Decision Log: Battery below 20% and not charging");
            System.out.println("  → ENTERING POWER CONSERVATION MODE");
        } else {
            System.out.println("Decision Log: Power systems normal - " + battery + "%");
            System.out.println("  → Normal operations continuing");
        }

        if (battery > 80 && temperature > -30) {
            System.out.println("Decision Log: Battery and temperature optimal");
            System.out.println("  → HIGH-ENERGY EXPERIMENTS AUTHORIZED");
        } else {
            System.out.println("Decision Log: Conditions not met for high-energy operations");
            System.out.println("  → Experiments postponed");
        }

        System.out.println();


        // ===================================================================
        // SECTION 4: ELSE-IF CHAINS (Multiple Exclusive Paths)
        // ===================================================================

        System.out.println("--- NAVIGATION SYSTEM (else-if with ||) ---");

        if (obstacleLeft || obstacleRight) {
            System.out.println("Hazard Detection: Obstacle detected");
            if (obstacleLeft && obstacleRight) {
                System.out.println("  → Obstacles on BOTH sides - FULL STOP");
            } else if (obstacleLeft) {
                System.out.println("  → Obstacle on LEFT side - Steering right");
            } else {
                System.out.println("  → Obstacle on RIGHT side - Steering left");
            }
        } else if (cliffAhead) {
            System.out.println("Hazard Detection: Cliff detected ahead");
            System.out.println("  → EMERGENCY STOP - Reversing");
        } else if (!terrainStable) {
            System.out.println("Terrain Analysis: Unstable ground detected");
            System.out.println("  → Reducing speed to 25%");
        } else {
            System.out.println("Navigation: Path clear - All sensors nominal");
            System.out.println("  → Proceeding at full speed");
        }

        System.out.println();
        System.out.println("Temperature Classification:");
        if (temperature < -60) {
            System.out.println("  → EXTREME COLD (< -60 C)");
        } else if (temperature < -40) {
            System.out.println("  → Very Cold (-60 to -40 C) - Current: " + temperature + " C");
        } else if (temperature < -20) {
            System.out.println("  → Cold (-40 to -20 C) - Current: " + temperature + " C");
        } else if (temperature < 0) {
            System.out.println("  → Moderate Cold (-20 to 0 C)");
        } else {
            System.out.println("  → Above Freezing (> 0 C)");
        }

        System.out.println();


        // ===================================================================
        // SECTION 5: NESTED CONDITIONALS (Complex Decision Trees)
        // ===================================================================

        System.out.println("--- SAMPLE COLLECTION PROTOCOL (Nested Conditionals) ---");
        System.out.println("Evaluating conditions for geological sample collection...");
        System.out.println();

        if (battery > 50) {
            System.out.println("✓ Battery Check: " + battery + "% - PASS (Sufficient for operations)");

            if (temperature > -40 && temperature < 10) {
                System.out.println("✓ Temperature Check: " + temperature + " C - PASS (Within operating range)");

                if (terrainStable && !hazardDetected) {
                    System.out.println("✓ Terrain Stability: STABLE - PASS");
                    System.out.println("✓ Hazard Detection: No hazards detected - PASS");

                    if (sampleTargetNearby) {
                        System.out.println("✓ Sample Proximity: Target within 5m - PASS");
                        System.out.println();
                        System.out.println("==================================================");
                        System.out.println("DECISION: ALL CONDITIONS MET");
                        System.out.println("==================================================");
                        System.out.println("→ Initiating sample collection sequence");
                        System.out.println("→ Deploying collection arm");
                        System.out.println("→ Sample secured - Collection successful");
                    } else {
                        System.out.println("✗ Sample Proximity: Target not in range - FAIL");
                        System.out.println();
                        System.out.println("DECISION: Sample target too far");
                        System.out.println("→ Navigation to sample location required");
                    }

                } else {
                    if (!terrainStable) {
                        System.out.println("✗ Terrain Stability: UNSTABLE - FAIL");
                    }
                    if (hazardDetected) {
                        System.out.println("✗ Hazard Detection: Hazard present - FAIL");
                    }
                    System.out.println();
                    System.out.println("DECISION: Terrain unsafe for sample collection");
                    System.out.println("→ Aborting collection procedure");
                }

            } else {
                System.out.println("✗ Temperature Check: " + temperature + " C - FAIL");
                System.out.println("  (Operating range: -40 to 10 C)");
                System.out.println();
                System.out.println("DECISION: Temperature out of safe operating range");
                System.out.println("→ Sample collection postponed");
            }

        } else {
            System.out.println("✗ Battery Check: " + battery + "% - FAIL (Minimum 50% required)");
            System.out.println();
            System.out.println("DECISION: Insufficient battery for sample collection");
            System.out.println("→ Returning to charging station");
        }

        System.out.println();


        // ===================================================================
        // SECTION 6: COMPLEX BOOLEAN EXPRESSIONS (All Operators Combined)
        // ===================================================================

        System.out.println("--- MISSION READINESS ASSESSMENT (Complex Logic) ---");

        if ((battery > 30 && temperature > -50) || (isCharging && !hazardDetected)) {
            System.out.println("Mission Status: OPERATIONAL");
            System.out.println("  → Rover systems ready for mission tasks");
        } else {
            System.out.println("Mission Status: STANDBY");
            System.out.println("  → Waiting for improved conditions");
        }

        boolean emergencyMode = false;
        if (battery < 15 || radiation > 0.5 || temperature < -70) {
            emergencyMode = true;
            System.out.println("⚠️  EMERGENCY PROTOCOLS ACTIVATED");
            System.out.println("  → Returning to safe location");
        }

        System.out.println();
        System.out.println("==================================================");
        System.out.println("[SOL 55] DECISION ANALYSIS COMPLETE");
        System.out.println("==================================================");
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 *
 * This solution integrates ALL concepts from Lesson 2:
 *
 * 1. Basic if statements - Simple single-condition checks
 * 2. if-else statements - Binary decision paths
 * 3. else-if chains - Multiple exclusive paths with proper ordering
 * 4. Nested conditionals - Complex hierarchical decision trees
 * 5. All six comparison operators - ==, !=, <, >, <=, >=
 * 6. Boolean AND (&&) - Both conditions must be true
 * 7. Boolean OR (||) - Any condition can be true
 * 8. Boolean NOT (!) - Reverses true/false
 * 9. Complex expressions - Combining operators with parentheses
 * 10. Best practices - Braces, indentation, clear logic
 *
 * The code demonstrates real Mars rover decision-making systems:
 * - Safety monitoring (automatic threshold detection)
 * - Power management (battery-based operational modes)
 * - Navigation (multi-sensor hazard detection)
 * - Mission protocols (complex nested decision trees)
 *
 * Students should study this to understand:
 * - When to use each conditional structure
 * - How to combine boolean operators effectively
 * - Proper ordering in else-if chains
 * - Early exit patterns in nested logic
 * - Clear, readable conditional code
 */
