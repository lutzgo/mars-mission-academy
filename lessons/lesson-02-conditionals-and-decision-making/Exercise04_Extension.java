/**
 * Exercise 4: Integrated Mission Logic (Extension Challenge)
 *
 * PROGRESSION: Complete Exercises 01-03 before attempting this exercise.
 *              This is Exercise 4 of 4 - OPTIONAL EXTENSION.
 *
 * ⭐ EXTENSION CHALLENGE: This exercise is optional and more challenging.
 * It integrates all concepts from Exercises 1-3 into a real-world mission
 * scenario. Take your time and use the reference implementation as a guide!
 *
 * Mission Context: You are implementing the rover's sample collection system,
 * which requires verification of multiple complex conditions before proceeding.
 * The rover must check battery level (outer condition), then temperature range
 * (nested), then terrain stability and hazard status (deeply nested) before
 * determining if sample collection is safe.
 *
 * Task: Build a complete nested conditional decision tree that combines all
 * boolean operators (&&, ||, !) to implement a professional mission protocol.
 *
 * Learning Focus:
 * - Nested conditionals (conditions within conditions)
 * - Combining all boolean operators (&&, ||, !)
 * - Complex decision trees
 * - Order of evaluation understanding
 * - Real-world integrated scenarios
 *
 * Integration: Uses ALL operators learned in Exercises 1-3
 * - Comparison operators: ==, !=, <, >, <=, >= (Exercise 1)
 * - AND operator && (Exercise 2)
 * - OR operator || (Exercise 3)
 * - NOT operator ! (Exercise 2-3)
 *
 * Estimated Time: 30-45 minutes
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension {

    public static void main(String[] args) {

        System.out.println("[SOL 89] SAMPLE COLLECTION PROTOCOL INITIATED");
        System.out.println("==================================================");


        // ===================================================================
        // SECTION 1: MISSION PARAMETERS
        // ===================================================================
        // These variables represent all the conditions needed for safe
        // sample collection. Values are set to allow successful collection.

        int battery = 65;                      // Percentage
        double temperature = -35.2;            // Celsius
        boolean terrainStable = true;          // Terrain analysis result
        boolean hazardDetected = false;        // Hazard detection status
        boolean sampleTargetNearby = true;     // Sample proximity
        boolean emergencyOverride = false;     // Emergency protocol

        System.out.println("Mission Parameters:");
        System.out.println("  Battery Level: " + battery + "%");
        System.out.println("  Temperature: " + temperature + " C");
        System.out.println("  Terrain Stable: " + terrainStable);
        System.out.println("  Hazards Detected: " + hazardDetected);
        System.out.println("  Sample Target Nearby: " + sampleTargetNearby);
        System.out.println();
        System.out.println("Evaluating collection conditions...");
        System.out.println();


        // ===================================================================
        // SECTION 2: SAMPLE COLLECTION DECISION TREE (Nested Conditionals)
        // ===================================================================
        // This is a complex nested decision tree. Each inner condition is
        // only checked if the outer condition passes. This creates efficient
        // logic that checks critical resources first.
        //
        // Structure Overview:
        // IF battery sufficient
        //   IF temperature in range
        //     IF terrain safe AND no hazards
        //       IF sample nearby
        //         → Proceed with collection
        //       ELSE → Sample too far
        //     ELSE → Terrain unsafe
        //   ELSE → Temperature out of range
        // ELSE → Battery insufficient

        // TODO: [Exercise 4.1] Write the OUTER condition checking battery:
        // IF battery > 50:
        //   Print: "✓ Battery Check: " + battery + "% - PASS (Sufficient for operations)"
        //
        // This is the first check because battery is the most critical resource.
        // No point checking other conditions if we don't have power!


            // TODO: [Exercise 4.2] Write NESTED condition checking temperature range:
            // IF temperature > -40 AND temperature < 10:
            //   Print: "✓ Temperature Check: " + temperature + " C - PASS (Within operating range)"
            //
            // This checks if temperature is in the safe range between -40 and 10.
            // Note: We need BOTH conditions to be true (temperature in the range).


                // TODO: [Exercise 4.3] Write DEEPER NESTED condition for terrain and hazards:
                // IF terrainStable AND !hazardDetected:
                //   Print: "✓ Terrain Stability: STABLE - PASS"
                //   Print: "✓ Hazard Detection: No hazards detected - PASS"
                //
                // Both terrain must be stable AND no hazards detected.
                // The ! operator reverses hazardDetected (we want it to be false/not detected).


                    // TODO: [Exercise 4.4] Write DEEPEST NESTED condition for sample proximity:
                    // IF sampleTargetNearby:
                    //   Print: "✓ Sample Proximity: Target within 5m - PASS"
                    //   Print: ""  (blank line)
                    //   Print: "=================================================="
                    //   Print: "DECISION: ALL CONDITIONS MET"
                    //   Print: "=================================================="
                    //   Print: "→ Initiating sample collection sequence"
                    //   Print: "→ Deploying collection arm"
                    //   Print: "→ Sample secured - Collection successful"
                    //
                    // ELSE (sample not nearby):
                    //   Print: "✗ Sample Proximity: Target not in range - FAIL"
                    //   Print: ""  (blank line)
                    //   Print: "DECISION: Sample target too far"
                    //   Print: "→ Navigation to sample location required"
                    //
                    // This is the innermost check - only reached if all outer conditions passed.




                // TODO: [Exercise 4.5] Write ELSE for terrain/hazard failure:
                // ELSE (terrain or hazard problem):
                //   Print: "✗ Terrain/Hazard Check: FAIL"
                //   Print: ""  (blank line)
                //   Print: "DECISION: Terrain unsafe for sample collection"
                //   Print: "→ Aborting collection procedure"
                //
                // This handles the case where terrain is unstable OR hazard detected.




            // TODO: [Exercise 4.6] Write ELSE for temperature failure:
            // ELSE (temperature out of range):
            //   Print: "✗ Temperature Check: " + temperature + " C - FAIL"
            //   Print: "  (Operating range: -40 to 10 C)"
            //   Print: ""  (blank line)
            //   Print: "DECISION: Temperature out of safe operating range"
            //   Print: "→ Sample collection postponed"
            //
            // This handles temperature being too cold (< -40) or too warm (> 10).




        // TODO: [Exercise 4.7] Write ELSE for battery failure:
        // ELSE (battery insufficient):
        //   Print: "✗ Battery Check: " + battery + "% - FAIL (Minimum 50% required)"
        //   Print: ""  (blank line)
        //   Print: "DECISION: Insufficient battery for sample collection"
        //   Print: "→ Returning to charging station"
        //
        // This is the outermost else - battery too low to even consider collection.




        // ===================================================================
        // SECTION 3: EMERGENCY OVERRIDE LOGIC (Complex Boolean Expression)
        // ===================================================================
        // Sometimes mission control can override normal protocols in
        // emergencies. This demonstrates complex boolean expressions.

        System.out.println();
        System.out.println("--- Emergency Protocol Check ---");

        // TODO: [Exercise 4.8] Write a complex condition using parentheses:
        // IF (battery > 30 AND sampleTargetNearby) OR emergencyOverride:
        //   Print: "Emergency Override: Available if needed"
        //   Print: "  → Mission control can authorize risky collection"
        // ELSE:
        //   Print: "Emergency Override: Not available"
        //   Print: "  → Conditions too dangerous for any collection attempt"
        //
        // Hint: Use parentheses to group the AND conditions before the OR.
        // The logic is: (good battery AND target nearby) OR override authorized
        // This shows how to combine && and || with proper precedence.








        // ===================================================================
        // OUTPUT SECTION (PROVIDED - DO NOT MODIFY)
        // ===================================================================
        System.out.println();
        System.out.println("==================================================");
        System.out.println("[SOL 89] MISSION PROTOCOL EVALUATION COMPLETE");
        System.out.println("==================================================");
    }
}

/*
 * EXPECTED OUTPUT (when all TODOs are completed correctly with default values):
 * ==============================================================================
 * [SOL 89] SAMPLE COLLECTION PROTOCOL INITIATED
 * ==================================================
 * Mission Parameters:
 *   Battery Level: 65%
 *   Temperature: -35.2 C
 *   Terrain Stable: true
 *   Hazards Detected: false
 *   Sample Target Nearby: true
 *
 * Evaluating collection conditions...
 *
 * ✓ Battery Check: 65% - PASS (Sufficient for operations)
 * ✓ Temperature Check: -35.2 C - PASS (Within operating range)
 * ✓ Terrain Stability: STABLE - PASS
 * ✓ Hazard Detection: No hazards detected - PASS
 * ✓ Sample Proximity: Target within 5m - PASS
 *
 * ==================================================
 * DECISION: ALL CONDITIONS MET
 * ==================================================
 * → Initiating sample collection sequence
 * → Deploying collection arm
 * → Sample secured - Collection successful
 *
 * --- Emergency Protocol Check ---
 * Emergency Override: Available if needed
 *   → Mission control can authorize risky collection
 *
 * ==================================================
 * [SOL 89] MISSION PROTOCOL EVALUATION COMPLETE
 * ==================================================
 *
 * REFLECTION QUESTIONS:
 * =====================
 * 1. Trace the execution path with the given values. Which conditions are
 *    evaluated in what order? Draw a tree diagram showing the path taken.
 *
 * 2. Why is it important to check battery level BEFORE checking more detailed
 *    conditions like terrain stability? (Hint: efficiency and early exit logic)
 *
 * 3. Change temperature to -50. What output changes? Which nested conditions
 *    are never evaluated? Why?
 *
 * 4. How would you refactor deeply nested conditionals to make the code more
 *    readable? (Advanced: research "guard clauses" or "early return" patterns)
 *
 * 5. What happens if you remove the parentheses from the emergency override
 *    condition? Does operator precedence matter?
 *
 * CONGRATULATIONS! 🎉
 * You've completed all 4 exercises and mastered conditional logic in Java!
 * You can now make the Mars rover autonomous intelligent decisions based on
 * complex sensor data and mission constraints.
 */
