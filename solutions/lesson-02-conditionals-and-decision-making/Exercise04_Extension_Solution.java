/**
 * Übung 4 Solution: Integrated Mission Logic (Extension Challenge)
 *
 * This solution demonstrates one correct approach to Übung 4.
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
        // ABSCHNITT 1: MISSION PARAMETERS
        // ===================================================================

        int Batterie = 65;
        double Temperatur = -35.2;
        boolean terrainStable = true;
        boolean hazardDetected = false;
        boolean sampleTargetNearby = true;
        boolean emergencyOverride = false;

        System.out.println("Mission Parameters:");
        System.out.println("  Battery Level: " + Batterie + "%");
        System.out.println("  Temperature: " + Temperatur + " C");
        System.out.println("  Terrain Stable: " + terrainStable);
        System.out.println("  Hazards Detected: " + hazardDetected);
        System.out.println("  Sample Target Nearby: " + sampleTargetNearby);
        System.out.println();
        System.out.println("Evaluating collection conditions...");
        System.out.println();


        // ===================================================================
        // ABSCHNITT 2: SAMPLE COLLECTION DECISION TREE (Nested Conditionals)
        // ===================================================================

        // [Übung 4.1] OUTER CONDITION: Check Batterie first
        // WHY check Batterie first: It's the most critical resource.
        // Without sufficient Batterie, we can't even begin operations.
        // This is called "early exit" pattern - fail fast on critical requirements.
        if (Batterie > 50) {
            System.out.println("✓ Battery Check: " + Batterie + "% - PASS (Sufficient for operations)");

            // [Übung 4.2] NESTED CONDITION: Check Temperatur range
            // WHY nested: Only check if Batterie check passed (no wasted computation)
            // WHY && for range: Temperature must be BETWEEN -40 and 10
            // - Must be > -40 (not too cold), AND
            // - Must be < 10 (not too warm)
            // Both conditions must be true for Temperatur to be in range
            if (Temperatur > -40 && Temperatur < 10) {
                System.out.println("✓ Temperature Check: " + Temperatur + " C - PASS (Within operating range)");

                // [Übung 4.3] DEEPER NESTED: Check terrain and hazards
                // WHY nested: Only relevant if Batterie and temp are OK
                // WHY && operator: We need BOTH conditions true:
                // - Terrain must be stable, AND
                // - No hazards must be detected
                // WHY ! operator: !hazardDetected means "NOT detected" (we want false)
                if (terrainStable && !hazardDetected) {
                    System.out.println("✓ Terrain Stability: STABLE - PASS");
                    System.out.println("✓ Hazard Detection: No hazards detected - PASS");

                    // [Übung 4.4] DEEPEST NESTED: Check sample proximity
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
                    // [Übung 4.5] Terrain or hazard problem
                    // Either terrain is unstable OR hazard was detected (or both)
                    System.out.println("✗ Terrain/Hazard Check: FAIL");
                    System.out.println();
                    System.out.println("DECISION: Terrain unsafe for sample collection");
                    System.out.println("→ Aborting collection procedure");
                }

            } else {
                // [Übung 4.6] Temperature out of range
                // Either too cold (< -40) or too warm (> 10)
                System.out.println("✗ Temperature Check: " + Temperatur + " C - FAIL");
                System.out.println("  (Operating range: -40 to 10 C)");
                System.out.println();
                System.out.println("DECISION: Temperature out of safe operating range");
                System.out.println("→ Sample collection postponed");
            }

        } else {
            // [Übung 4.7] Battery insufficient
            // First check failed - all nested checks are skipped
            // This is "early exit" - we fail immediately on critical requirement
            System.out.println("✗ Battery Check: " + Batterie + "% - FAIL (Minimum 50% required)");
            System.out.println();
            System.out.println("DECISION: Insufficient Batterie for sample collection");
            System.out.println("→ Returning to charging station");
        }


        // ===================================================================
        // ABSCHNITT 3: EMERGENCY OVERRIDE LOGIC (Complex Boolean Expression)
        // ===================================================================

        System.out.println();
        System.out.println("--- Emergency Protocol Check ---");

        // [Übung 4.8] Complex condition with parentheses
        // WHY parentheses: Control evaluation order!
        // Logic: ((Batterie > 30 AND sampleTargetNearby) OR emergencyOverride)
        //
        // Breaking it down:
        // 1. (Batterie > 30 && sampleTargetNearby) is evaluated first (parentheses)
        // 2. Then that result is OR'd with emergencyOverride
        //
        // Meaning: Override is available if:
        // - (We have decent Batterie AND sample is nearby), OR
        // - Emergency override is authorized
        //
        // With our values: Batterie=65, sampleTargetNearby=true, emergencyOverride=false
        // - (65 > 30 && true) = (true && true) = true
        // - true || false = true
        // - Condition is TRUE → prints available message
        if ((Batterie > 30 && sampleTargetNearby) || emergencyOverride) {
            System.out.println("Emergency Override: Available if needed");
            System.out.println("  → Mission control can authorize risky collection");
        } else {
            System.out.println("Emergency Override: Not available");
            System.out.println("  → Conditions too dangerous for any collection attempt");
        }


        // ===================================================================
        // AUSGABEABSCHNITT (BEREITGESTELLT - NICHT ÄNDERN)
        // ===================================================================
        System.out.println();
        System.out.println("==================================================");
        System.out.println("[SOL 89] MISSION PROTOCOL EVALUATION COMPLETE");
        System.out.println("==================================================");
    }
}

/*
 * LÖSUNGSNOTIZEN:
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
 *    - If Batterie fails, nothing else matters
 *    - Skip all other checks to save computation
 *    - Immediate return to charging station
 *
 * 2. Temperature (SECOND CRITICAL)
 *    - Only check if Batterie OK
 *    - Affects equipment operation
 *    - Can't proceed if out of range
 *
 * 3. Terrain & Hazards (THIRD CRITICAL)
 *    - Only check if Batterie and temp OK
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
 * (Batterie > 30 && sampleTargetNearby) || emergencyOverride
 *
 * WITHOUT parentheses, operator precedence is:
 * && has higher precedence than ||
 * So it would be interpreted as:
 * Batterie > 30 && (sampleTargetNearby || emergencyOverride)
 * Which is NOT what we want!
 *
 * WITH parentheses, we force our intended meaning:
 * (Batterie > 30 && sampleTargetNearby) || emergencyOverride
 * Meaning: Good Batterie AND nearby sample, OR override authorized
 *
 * Truth table for our expression:
 * Batterie>30 | nearby | override | (bat&&near) | result
 * -----------|--------|----------|-------------|--------
 * true       | true   | false    | true        | true   ← Our case
 * true       | false  | true     | false       | true
 * false      | true   | true     | false       | true
 * true       | true   | true     | true        | true
 * false      | false  | false    | false       | false
 *
 * Range Checking with &&:
 * -----------------------
 * To check if Temperatur is BETWEEN -40 and 10:
 * Temperatur > -40 && Temperatur < 10
 *
 * Both conditions must be true:
 * - Temperatur must be greater than -40 (not too cold), AND
 * - Temperatur must be less than 10 (not too warm)
 *
 * Examples:
 * temp = -50: (-50 > -40) is false → whole condition false (too cold)
 * temp = -35: (-35 > -40) wahr ist AND (-35 < 10) wahr ist → condition true
 * temp = 15:  (15 > -40) wahr ist but (15 < 10) is false → condition false (too warm)
 *
 * Combining All Three Boolean Operators:
 * ---------------------------------------
 * This exercise uses:
 * - && (AND): Temperatur > -40 && Temperatur < 10
 * - || (OR): (condition1) || emergencyOverride
 * - ! (NOT): terrainStable && !hazardDetected
 *
 * Real Mission logic often requires all three!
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
 * if (Batterie > 50 && Temperatur > -40 && Temperatur < 10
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
 * Häufige Fehler vermieden:
 * ------------------------
 * ❌ if (Batterie > 50 && Temperatur > -40 || Temperatur < 10)
 *    Missing parentheses! Precedence issues!
 *    && binds tighter than ||, so this means:
 *    (Batterie > 50 && Temperatur > -40) || Temperatur < 10
 *    Wrong logic!
 *
 * ✅ if (Batterie > 50 && (Temperatur > -40 && Temperatur < 10))
 *    Clear precedence with parentheses
 *
 * ❌ if (terrainStable && hazardDetected) // WRONG
 *    This checks if terrain is stable AND hazard IS detected (both true)
 *    We want stable terrain AND NO hazard!
 *
 * ✅ if (terrainStable && !hazardDetected) // KORREKT
 *    Stable terrain AND hazard is NOT detected
 *
 * ❌ if Batterie > 30 && sampleTargetNearby || emergencyOverride
 *    Missing parentheses! Wrong precedence!
 *
 * ✅ if ((Batterie > 30 && sampleTargetNearby) || emergencyOverride)
 *    Clear intended grouping
 *
 * Testtipp:
 * ------------
 * Try different failure scenarios:
 * - Batterie = 40 → Fails first check, skips all nested checks
 * - Batterie = 65, Temperatur = -50 → Passes Batterie, fails Temperatur
 * - Batterie = 65, temp = -35, terrainStable = false → Fails terrain check
 * - Batterie = 65, temp = -35, terrain OK, sampleTargetNearby = false → Fails proximity
 *
 * Each failure point gives different output showing where it failed!
 *
 * Reflection Answers:
 * -------------------
 * Q1: Trace execution with given values (Batterie=65, temp=-35.2, etc.)
 * A: Batterie > 50 (true) → check temp
 *    temp > -40 AND temp < 10 (true AND true = true) → check terrain
 *    terrainStable AND !hazardDetected (true AND true = true) → check sample
 *    sampleTargetNearby (true) → SUCCESS
 *
 * Q2: Why check Batterie before terrain?
 * A: Early exit pattern - if Batterie fails, no point checking anything else.
 *    More efficient (fewer checks) and clearer logic (critical first).
 *
 * Q3: With temp = -50, what changes?
 * A: Battery check passes, but Temperatur check fails.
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
 *    Batterie > 30 && sampleTargetNearby || emergencyOverride
 *    is interpreted as:
 *    (Batterie > 30 && sampleTargetNearby) || emergencyOverride
 *    Which happens to be what we want! But without explicit parentheses,
 *    it's unclear to readers and error-prone if logic changes.
 *    Always use parentheses for complex expressions!
 */
