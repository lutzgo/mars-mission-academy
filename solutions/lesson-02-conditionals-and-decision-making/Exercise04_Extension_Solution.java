/**
 * Exercise 4 Solution: Integrated Mission Logic (Extension Challenge)
 *
 * This solution demonstrates one correct approach to Exercise 4.
 * Your solution may differ in structure and wording and still be correct!
 *
 * Key Concepts Demonstrated:
 * - Nested conditionals (conditions within conditions)
 * - All three boolean operators (&&, ||, !) combined
 * - Complex decision trees with multiple levels
 * - "Early exit" pattern (check critical resources first)
 * - Parentheses for controlling operator precedence
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension_Solution {

    public static void main(String[] args) {

        System.out.println("[SOL 89] SAMPLE COLLECTION PROTOCOL INITIATED");
        System.out.println("==================================================");


        // ===================================================================
        // SECTION 1: MISSION PARAMETERS
        // ===================================================================

        int battery = 65;
        double temperature = -35.2;
        boolean terrainStable = true;
        boolean hazardDetected = false;
        boolean sampleTargetNearby = true;
        boolean emergencyOverride = false;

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

        // [Exercise 4.1] OUTER CONDITION: Check battery first
        // WHY check battery first: It's the most critical resource.
        // Without sufficient battery, we can't even begin operations.
        // This is called "early exit" pattern - fail fast on critical requirements.
        if (battery > 50) {
            System.out.println("✓ Battery Check: " + battery + "% - PASS (Sufficient for operations)");

            // [Exercise 4.2] NESTED CONDITION: Check temperature range
            // WHY nested: Only check if battery check passed (no wasted computation)
            // WHY && for range: Temperature must be BETWEEN -40 and 10
            // - Must be > -40 (not too cold), AND
            // - Must be < 10 (not too warm)
            // Both conditions must be true for temperature to be in range
            if (temperature > -40 && temperature < 10) {
                System.out.println("✓ Temperature Check: " + temperature + " C - PASS (Within operating range)");

                // [Exercise 4.3] DEEPER NESTED: Check terrain and hazards
                // WHY nested: Only relevant if battery and temp are OK
                // WHY && operator: We need BOTH conditions true:
                // - Terrain must be stable, AND
                // - No hazards must be detected
                // WHY ! operator: !hazardDetected means "NOT detected" (we want false)
                if (terrainStable && !hazardDetected) {
                    System.out.println("✓ Terrain Stability: STABLE - PASS");
                    System.out.println("✓ Hazard Detection: No hazards detected - PASS");

                    // [Exercise 4.4] DEEPEST NESTED: Check sample proximity
                    // WHY deepest: Final check - only if all else passed
                    // Simple boolean check - is sample target nearby?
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
                        // Sample not nearby (but all other conditions OK)
                        System.out.println("✗ Sample Proximity: Target not in range - FAIL");
                        System.out.println();
                        System.out.println("DECISION: Sample target too far");
                        System.out.println("→ Navigation to sample location required");
                    }

                } else {
                    // [Exercise 4.5] Terrain or hazard problem
                    // Either terrain is unstable OR hazard was detected (or both)
                    System.out.println("✗ Terrain/Hazard Check: FAIL");
                    System.out.println();
                    System.out.println("DECISION: Terrain unsafe for sample collection");
                    System.out.println("→ Aborting collection procedure");
                }

            } else {
                // [Exercise 4.6] Temperature out of range
                // Either too cold (< -40) or too warm (> 10)
                System.out.println("✗ Temperature Check: " + temperature + " C - FAIL");
                System.out.println("  (Operating range: -40 to 10 C)");
                System.out.println();
                System.out.println("DECISION: Temperature out of safe operating range");
                System.out.println("→ Sample collection postponed");
            }

        } else {
            // [Exercise 4.7] Battery insufficient
            // First check failed - all nested checks are skipped
            // This is "early exit" - we fail immediately on critical requirement
            System.out.println("✗ Battery Check: " + battery + "% - FAIL (Minimum 50% required)");
            System.out.println();
            System.out.println("DECISION: Insufficient battery for sample collection");
            System.out.println("→ Returning to charging station");
        }


        // ===================================================================
        // SECTION 3: EMERGENCY OVERRIDE LOGIC (Complex Boolean Expression)
        // ===================================================================

        System.out.println();
        System.out.println("--- Emergency Protocol Check ---");

        // [Exercise 4.8] Complex condition with parentheses
        // WHY parentheses: Control evaluation order!
        // Logic: ((battery > 30 AND sampleTargetNearby) OR emergencyOverride)
        //
        // Breaking it down:
        // 1. (battery > 30 && sampleTargetNearby) is evaluated first (parentheses)
        // 2. Then that result is OR'd with emergencyOverride
        //
        // Meaning: Override is available if:
        // - (We have decent battery AND sample is nearby), OR
        // - Emergency override is authorized
        //
        // With our values: battery=65, sampleTargetNearby=true, emergencyOverride=false
        // - (65 > 30 && true) = (true && true) = true
        // - true || false = true
        // - Condition is TRUE → prints available message
        if ((battery > 30 && sampleTargetNearby) || emergencyOverride) {
            System.out.println("Emergency Override: Available if needed");
            System.out.println("  → Mission control can authorize risky collection");
        } else {
            System.out.println("Emergency Override: Not available");
            System.out.println("  → Conditions too dangerous for any collection attempt");
        }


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
 * SOLUTION NOTES:
 * ===============
 *
 * Understanding Nested Conditionals:
 * ----------------------------------
 * Nested conditionals create a DECISION TREE structure:
 *
 *                    Battery > 50?
 *                   /           \
 *                 YES            NO
 *                 /               \
 *         Temp in range?       Return to base
 *        /            \
 *      YES             NO
 *      /                \
 * Terrain OK?      Too cold/warm
 *  /      \
 * YES      NO
 *  |        |
 * Sample? Terrain
 * nearby? unsafe
 *
 * Each level only executes if the parent level passed!
 *
 * Why This Nesting Order (Early Exit Pattern):
 * ---------------------------------------------
 * 1. Battery (MOST CRITICAL)
 *    - If battery fails, nothing else matters
 *    - Skip all other checks to save computation
 *    - Immediate return to charging station
 *
 * 2. Temperature (SECOND CRITICAL)
 *    - Only check if battery OK
 *    - Affects equipment operation
 *    - Can't proceed if out of range
 *
 * 3. Terrain & Hazards (THIRD CRITICAL)
 *    - Only check if battery and temp OK
 *    - Safety concern but less critical than power/temp
 *
 * 4. Sample Proximity (LEAST CRITICAL)
 *    - Only check if everything else passed
 *    - Can navigate if needed
 *    - Not a safety concern, just efficiency
 *
 * This ordering provides:
 * - Efficiency: Don't check details if basics fail
 * - Safety: Most critical checks first
 * - Clarity: Hierarchical decision structure
 *
 * Understanding the Complex Boolean Expression:
 * ---------------------------------------------
 * (battery > 30 && sampleTargetNearby) || emergencyOverride
 *
 * WITHOUT parentheses, operator precedence is:
 * && has higher precedence than ||
 * So it would be interpreted as:
 * battery > 30 && (sampleTargetNearby || emergencyOverride)
 * Which is NOT what we want!
 *
 * WITH parentheses, we force our intended meaning:
 * (battery > 30 && sampleTargetNearby) || emergencyOverride
 * Meaning: Good battery AND nearby sample, OR override authorized
 *
 * Truth table for our expression:
 * battery>30 | nearby | override | (bat&&near) | result
 * -----------|--------|----------|-------------|--------
 * true       | true   | false    | true        | true   ← Our case
 * true       | false  | true     | false       | true
 * false      | true   | true     | false       | true
 * true       | true   | true     | true        | true
 * false      | false  | false    | false       | false
 *
 * Range Checking with &&:
 * -----------------------
 * To check if temperature is BETWEEN -40 and 10:
 * temperature > -40 && temperature < 10
 *
 * Both conditions must be true:
 * - temperature must be greater than -40 (not too cold), AND
 * - temperature must be less than 10 (not too warm)
 *
 * Examples:
 * temp = -50: (-50 > -40) is false → whole condition false (too cold)
 * temp = -35: (-35 > -40) is true AND (-35 < 10) is true → condition true
 * temp = 15:  (15 > -40) is true but (15 < 10) is false → condition false (too warm)
 *
 * Combining All Three Boolean Operators:
 * ---------------------------------------
 * This exercise uses:
 * - && (AND): temperature > -40 && temperature < 10
 * - || (OR): (condition1) || emergencyOverride
 * - ! (NOT): terrainStable && !hazardDetected
 *
 * Real mission logic often requires all three!
 *
 * Alternative Approaches (Both Valid):
 * ------------------------------------
 * Nested conditionals (our approach):
 * + Clear hierarchical structure
 * + Early exit on critical failures
 * + Easy to read top-to-bottom
 * - Can become deeply nested
 *
 * Flat conditionals with multiple &&:
 * if (battery > 50 && temperature > -40 && temperature < 10
 *     && terrainStable && !hazardDetected && sampleTargetNearby) {
 *     // All conditions in one line
 * }
 * + Concise
 * + All conditions visible at once
 * - Hard to read with many conditions
 * - Difficult to provide specific failure messages
 * - No early exit optimization
 *
 * For complex protocols, nested is usually better for readability!
 *
 * Common Mistakes Avoided:
 * ------------------------
 * ❌ if (battery > 50 && temperature > -40 || temperature < 10)
 *    Missing parentheses! Precedence issues!
 *    && binds tighter than ||, so this means:
 *    (battery > 50 && temperature > -40) || temperature < 10
 *    Wrong logic!
 *
 * ✅ if (battery > 50 && (temperature > -40 && temperature < 10))
 *    Clear precedence with parentheses
 *
 * ❌ if (terrainStable && hazardDetected) // WRONG
 *    This checks if terrain is stable AND hazard IS detected (both true)
 *    We want stable terrain AND NO hazard!
 *
 * ✅ if (terrainStable && !hazardDetected) // CORRECT
 *    Stable terrain AND hazard is NOT detected
 *
 * ❌ if battery > 30 && sampleTargetNearby || emergencyOverride
 *    Missing parentheses! Wrong precedence!
 *
 * ✅ if ((battery > 30 && sampleTargetNearby) || emergencyOverride)
 *    Clear intended grouping
 *
 * Testing Tip:
 * ------------
 * Try different failure scenarios:
 * - battery = 40 → Fails first check, skips all nested checks
 * - battery = 65, temperature = -50 → Passes battery, fails temperature
 * - battery = 65, temp = -35, terrainStable = false → Fails terrain check
 * - battery = 65, temp = -35, terrain OK, sampleTargetNearby = false → Fails proximity
 *
 * Each failure point gives different output showing where it failed!
 *
 * Reflection Answers:
 * -------------------
 * Q1: Trace execution with given values (battery=65, temp=-35.2, etc.)
 * A: battery > 50 (true) → check temp
 *    temp > -40 AND temp < 10 (true AND true = true) → check terrain
 *    terrainStable AND !hazardDetected (true AND true = true) → check sample
 *    sampleTargetNearby (true) → SUCCESS
 *
 * Q2: Why check battery before terrain?
 * A: Early exit pattern - if battery fails, no point checking anything else.
 *    More efficient (fewer checks) and clearer logic (critical first).
 *
 * Q3: With temp = -50, what changes?
 * A: Battery check passes, but temperature check fails.
 *    Inner nested checks (terrain, hazard, sample) are NEVER evaluated.
 *    Shows efficiency of early exit pattern!
 *
 * Q4: Refactoring nested conditionals?
 * A: Advanced patterns include:
 *    - Guard clauses (early returns)
 *    - Extracting checks into separate methods
 *    - Using helper boolean variables
 *    These make code more maintainable for complex logic.
 *
 * Q5: Removing parentheses from emergency override?
 * A: Precedence changes! && binds before ||, so:
 *    battery > 30 && sampleTargetNearby || emergencyOverride
 *    is interpreted as:
 *    (battery > 30 && sampleTargetNearby) || emergencyOverride
 *    Which happens to be what we want! But without explicit parentheses,
 *    it's unclear to readers and error-prone if logic changes.
 *    Always use parentheses for complex expressions!
 */
