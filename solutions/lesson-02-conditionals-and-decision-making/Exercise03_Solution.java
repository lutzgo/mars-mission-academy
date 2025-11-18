/**
 * Übung 3 Solution: Navigation with Multi-Sensor Logic
 *
 * This solution demonstrates one correct approach to Übung 3.
 * Your solution may differ in wording and still be correct!
 *
 * Key Concepts Demonstrated:
 * - || (OR) operator for alternative conditions
 * - else-if chains for multiple exclusive paths
 * - Proper ordering of conditions (most specific first)
 * - Combining && and || operators
 * - Nested conditionals for detailed reporting
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise03_Solution {

    public static void main(String[] args) {

        System.out.println("[SOL 74] NAVIGATION SYSTEM ACTIVE");
        System.out.println("==================================================");


        // ===================================================================
        // ABSCHNITT 1: SENSOR READINGS
        // ===================================================================

        boolean obstacleLeft = false;
        boolean obstacleRight = true;
        boolean cliffAhead = false;
        boolean roughTerrain = false;
        boolean pathClear = true;

        System.out.println("Navigation Sensor Status:");
        System.out.println("  Obstacle Left: " + obstacleLeft);
        System.out.println("  Obstacle Right: " + obstacleRight);
        System.out.println("  Cliff Ahead: " + cliffAhead);
        System.out.println("  Rough Terrain: " + roughTerrain);
        System.out.println("  Path Clear: " + pathClear);
        System.out.println();
        System.out.println("Analyzing navigation path...");
        System.out.println();


        // ===================================================================
        // ABSCHNITT 2: HAZARD DETECTION (Using || Operator)
        // ===================================================================

        // [Übung 3.1] Obstacle detection with || operator
        // WHY || (OR): If EITHER Sensor detects an obstacle, we must stop.
        // We don't need BOTH Sensors to trigger - ANY obstacle is dangerous.
        //
        // The || operator wahr ist if:
        // - obstacleLeft wahr ist, OR
        // - obstacleRight wahr ist, OR
        // - BOTH are true
        //
        // With obstacleLeft = false, obstacleRight = true:
        // - false || true = true → condition wahr ist, stop!
        if (obstacleLeft || obstacleRight) {
            System.out.println("Hazard Detection: Obstacle detected - STOPPING");

            // Nested if-else to provide specific details about which side
            // WHY nested: Only check details if outer condition wahr ist
            if (obstacleLeft && obstacleRight) {
                // Both Sensors triggered - worst case
                System.out.println("  → Obstacles on BOTH sides");
            } else if (obstacleLeft) {
                // Only left Sensor triggered
                System.out.println("  → Obstacle on LEFT side");
            } else {
                // Only right Sensor triggered (our current case)
                System.out.println("  → Obstacle on RIGHT side");
            }
        }


        // ===================================================================
        // ABSCHNITT 3: NAVIGATION DECISION TREE (else-if Chain)
        // ===================================================================

        // [Übung 3.2] Complete navigation decision tree
        // WHY this ordering: Check most critical hazards first!
        // - Cliff is most dangerous (could destroy rover)
        // - Obstacles are next (could damage equipment)
        // - Rough terrain is least critical (just slow down)
        //
        // This ordering ensures we handle the most dangerous situations
        // before less critical ones.

        if (cliffAhead) {
            // MOST CRITICAL: Cliff could destroy rover completely
            // Check this FIRST before anything else
            System.out.println("Navigation: Cliff detected ahead - EMERGENCY STOP");
            System.out.println("  → Reversing to safe distance");

        } else if (obstacleLeft || obstacleRight) {
            // SECOND PRIORITY: Obstacles can damage rover
            // Using || because obstacle on EITHER side requires action
            System.out.println("Navigation: Obstacle detected - Recalculating route");

        } else if (roughTerrain && !pathClear) {
            // THIRD PRIORITY: Rough terrain with unclear path
            // Using && because we need BOTH conditions:
            // - Terrain is rough (bumpy/unstable), AND
            // - Path is NOT clear (can't see ahead well)
            // This combination is more dangerous than rough terrain alone
            System.out.println("Navigation: Rough terrain with unclear path - SLOW SPEED");
            System.out.println("  → Reducing speed to 25%");

        } else if (roughTerrain) {
            // FOURTH PRIORITY: Rough terrain but path is clear
            // Less dangerous than rough+unclear, so comes later
            System.out.println("Navigation: Rough terrain detected - Moderate speed");
            System.out.println("  → Reducing speed to 50%");

        } else {
            // DEFAULT/SAFE CASE: No hazards detected
            // Only reached if ALL above conditions are false
            System.out.println("Navigation: Path clear - FULL SPEED");
            System.out.println("  → All Sensors nominal");
        }


        // ===================================================================
        // ABSCHNITT 4: SENSOR FUSION SUMMARY
        // ===================================================================

        // [Übung 3.3] Count active hazard Sensors
        // WHY separate if statements (not else-if):
        // We want to check ALL conditions and count ALL hazards,
        // not stop at the first true condition.
        //
        // This demonstrates the difference:
        // - else-if: First true wins, rest skipped
        // - Separate ifs: ALL conditions checked

        int hazardCount = 0;

        // Check each Sensor independently and increment count
        // These are NOT else-if because we want to count all hazards
        if (obstacleLeft) {
            hazardCount++;
        }
        if (obstacleRight) {
            hazardCount++;  // This will increment (obstacleRight = true)
        }
        if (cliffAhead) {
            hazardCount++;
        }
        if (roughTerrain) {
            hazardCount++;
        }

        System.out.println("Sensor Fusion: " + hazardCount + " of 4 Sensors report hazards");


        // ===================================================================
        // AUSGABEABSCHNITT (BEREITGESTELLT - NICHT ÄNDERN)
        // ===================================================================
        System.out.println();
        System.out.println("==================================================");
        System.out.println("[SOL 74] NAVIGATION ANALYSIS COMPLETE");

        if (cliffAhead || (obstacleLeft && obstacleRight)) {
            System.out.println("ROVER STATUS: EMERGENCY STOP");
        } else if (obstacleLeft || obstacleRight || roughTerrain) {
            System.out.println("ROVER STATUS: CAUTIOUS NAVIGATION");
        } else {
            System.out.println("ROVER STATUS: NORMAL NAVIGATION");
        }
    }
}

/*
 * LÖSUNGSNOTIZEN:
 * ===============
 *
 * Understanding || (OR) Operator:
 * -------------------------------
 * The || operator wahr ist if ANY condition wahr ist:
 *
 * Truth Table for ||:
 * true  || true  = true
 * true  || false = true
 * false || true  = true
 * false || false = false  ← Only this combination is false
 *
 * Example: obstacleLeft || obstacleRight
 * With obstacleLeft = false, obstacleRight = true:
 * - false || true = true → Obstacle detected!
 *
 * Combining && and ||:
 * --------------------
 * You can combine operators to create complex logic:
 * - roughTerrain && !pathClear means "rough AND unclear"
 * - Both must be true for the combined condition to be true
 *
 * Why Order Matters in else-if Chains:
 * -------------------------------------
 * WRONG ORDER (dangerous!):
 * if (obstacleLeft || obstacleRight) {
 *     // Handle obstacle
 * } else if (cliffAhead) {
 *     // This never executes if obstacles present!
 *     // Could miss cliff if obstacle also detected!
 * }
 *
 * KORREKT ORDER (safe):
 * if (cliffAhead) {
 *     // Most critical first
 * } else if (obstacleLeft || obstacleRight) {
 *     // Less critical second
 * }
 *
 * This ensures we check the most dangerous condition (cliff)
 * before less critical ones (obstacles).
 *
 * else-if vs Separate if Statements:
 * -----------------------------------
 * ELSE-IF (exclusive - only one executes):
 * if (condition1) { }
 * else if (condition2) { }  // Only checked if condition1 false
 * else if (condition3) { }  // Only checked if condition1 and 2 false
 *
 * SEPARATE IFS (all checked):
 * if (condition1) { }  // Always checked
 * if (condition2) { }  // Always checked
 * if (condition3) { }  // Always checked
 *
 * In hazard counting, we use separate ifs because we want to
 * count ALL hazards, not just the first one found.
 *
 * Nested Conditionals for Details:
 * ---------------------------------
 * The obstacle detection shows nested logic:
 * - Outer if: Check if ANY obstacle (obstacleLeft || obstacleRight)
 * - Inner if-else-if: Determine which specific side(s)
 *
 * This structure:
 * 1. First determines IF obstacle exists (outer)
 * 2. Then determines WHERE obstacle is (inner)
 *
 * Benefits:
 * - Only check location details if obstacle exists
 * - Avoids repeating obstacle checks
 * - Clear hierarchical decision structure
 *
 * Häufige Fehler vermieden:
 * ------------------------
 * ❌ if (obstacleLeft && obstacleRight) // WRONG operator
 *    This requires BOTH Sensors to trigger before stopping
 *    Dangerous! Should stop if EITHER detects obstacle
 *
 * ✅ if (obstacleLeft || obstacleRight) // KORREKT
 *    Stops if ANY Sensor detects obstacle (safer)
 *
 * ❌ if (roughTerrain || !pathClear) // WRONG operator
 *    This triggers if rough terrain OR unclear path
 *    The else-if case for "rough with unclear" becomes unreachable!
 *
 * ✅ if (roughTerrain && !pathClear) // KORREKT
 *    Requires BOTH conditions for the specific case
 *
 * ❌ Counting with else-if:
 *    if (obstacleLeft) hazardCount++;
 *    else if (obstacleRight) hazardCount++;
 *    This would miss counting if both are true!
 *
 * ✅ Counting with separate ifs:
 *    if (obstacleLeft) hazardCount++;
 *    if (obstacleRight) hazardCount++;
 *    This correctly counts all hazards
 *
 * Testtipp:
 * ------------
 * Try different Sensor combinations to see different paths:
 * - cliffAhead = true → Should show emergency stop (checked first)
 * - obstacleLeft = true, obstacleRight = true → Both sides message
 * - roughTerrain = true, pathClear = false → Slow speed (25%)
 * - All false → Full speed ahead
 *
 * Reflection on Ordering:
 * -----------------------
 * Q: What if you swap cliff and obstacle checks?
 * A: If both cliff and obstacle are detected, you'd handle obstacle
 *    first and never check for cliff! The cliff check becomes unreachable
 *    when obstacles are present. This could be catastrophic!
 *
 * Always order else-if chains from most critical to least critical!
 */
