/**
 * Exercise 3: Navigation with Multi-Sensor Logic
 *
 * PROGRESSION: Complete Exercise02.java before starting this exercise.
 *              This is Exercise 3 of 4.
 *
 * Mission Context: The rover's navigation system uses multiple sensors
 * (proximity sensors, cliff detectors, terrain analyzers) to choose safe
 * paths. You'll implement decision logic that responds to various sensor
 * combinations, where ANY sensor detecting a hazard should trigger protective
 * actions.
 *
 * Task: Build else-if chains and use the || (OR) operator to create
 * multi-sensor navigation logic that prioritizes safety checks appropriately.
 *
 * Learning Focus:
 * - else-if chains for multiple exclusive paths
 * - Logical OR operator (||) for alternative conditions
 * - Multi-sensor decision making
 * - Importance of proper else-if ordering
 *
 * New Concept: || (OR) Operator
 * - ANY condition being true makes the combined condition true
 * - Example: if (obstacleLeft || obstacleRight) means
 *   "if there's an obstacle on the left OR on the right (or both)"
 * - Only false if ALL conditions are false
 *
 * Important: Order of else-if statements matters! Put most critical/specific
 * conditions first to ensure they're checked before more general ones.
 *
 * Estimated Time: 25-30 minutes
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise03 {

    public static void main(String[] args) {

        System.out.println("[SOL 74] NAVIGATION SYSTEM ACTIVE");
        System.out.println("==================================================");


        // ===================================================================
        // SECTION 1: SENSOR READINGS
        // ===================================================================
        // These boolean sensors represent navigation hazard detection.
        // true = hazard detected, false = no hazard

        boolean obstacleLeft = false;       // Left proximity sensor
        boolean obstacleRight = true;       // Right proximity sensor (DETECTED!)
        boolean cliffAhead = false;         // Cliff detection sensor
        boolean roughTerrain = false;       // Terrain stability sensor
        boolean pathClear = true;           // Path analysis result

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
        // SECTION 2: HAZARD DETECTION (Using || Operator)
        // ===================================================================
        // If ANY proximity sensor detects an obstacle, the rover must stop
        // immediately. This is a perfect use case for the || (OR) operator.

        // TODO: [Exercise 3.1] Write an if statement:
        // IF obstacleLeft OR obstacleRight (either one being true triggers this):
        //   Print: "Hazard Detection: Obstacle detected - STOPPING"
        //   Then write nested if-else to specify which side:
        //     IF obstacleLeft AND obstacleRight:
        //       Print: "  → Obstacles on BOTH sides"
        //     ELSE IF obstacleLeft:
        //       Print: "  → Obstacle on LEFT side"
        //     ELSE:
        //       Print: "  → Obstacle on RIGHT side"
        //
        // Hint: Use || for the outer condition. The nested if-else-if provides details.
        // This shows how you can combine || in the outer check with && in nested checks.













        // ===================================================================
        // SECTION 3: NAVIGATION DECISION TREE (else-if Chain)
        // ===================================================================
        // Build a comprehensive navigation decision tree using else-if.
        // IMPORTANT: Order matters! Check most critical hazards first.

        // TODO: [Exercise 3.2] Write a complete if-else-if-else chain:
        //
        // IF cliffAhead (most critical - check first):
        //   Print: "Navigation: Cliff detected ahead - EMERGENCY STOP"
        //   Print: "  → Reversing to safe distance"
        //
        // ELSE IF obstacleLeft OR obstacleRight (already checked above, but for chain):
        //   Print: "Navigation: Obstacle detected - Recalculating route"
        //
        // ELSE IF roughTerrain AND !pathClear (both conditions needed):
        //   Print: "Navigation: Rough terrain with unclear path - SLOW SPEED"
        //   Print: "  → Reducing speed to 25%"
        //
        // ELSE IF roughTerrain (rough terrain but path is clear):
        //   Print: "Navigation: Rough terrain detected - Moderate speed"
        //   Print: "  → Reducing speed to 50%"
        //
        // ELSE (all checks passed - safe to proceed):
        //   Print: "Navigation: Path clear - FULL SPEED"
        //   Print: "  → All sensors nominal"
        //
        // Hint: Notice the ordering - we check cliff first (most dangerous),
        // then obstacles, then terrain conditions, then default to clear path.
        // This ordering ensures critical hazards aren't missed.























        // ===================================================================
        // SECTION 4: SENSOR FUSION SUMMARY
        // ===================================================================
        // Count how many sensors report hazards (demonstrates complex logic)

        // TODO: [Exercise 3.3] Count and report active hazard sensors
        // Create an int variable called hazardCount and set it to 0
        // Use separate if statements (NOT else-if) to increment count for each:
        //   if obstacleLeft: hazardCount++
        //   if obstacleRight: hazardCount++
        //   if cliffAhead: hazardCount++
        //   if roughTerrain: hazardCount++
        // Then print: "Sensor Fusion: " + hazardCount + " of 4 sensors report hazards"
        //
        // Hint: We use separate if statements (not else-if) because we want to
        // check ALL conditions, not stop at the first true one.













        // ===================================================================
        // OUTPUT SECTION (PROVIDED - DO NOT MODIFY)
        // ===================================================================
        System.out.println();
        System.out.println("==================================================");
        System.out.println("[SOL 74] NAVIGATION ANALYSIS COMPLETE");

        // Determine final rover status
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
 * EXPECTED OUTPUT (when all TODOs are completed correctly):
 * ==========================================================
 * [SOL 74] NAVIGATION SYSTEM ACTIVE
 * ==================================================
 * Navigation Sensor Status:
 *   Obstacle Left: false
 *   Obstacle Right: true
 *   Cliff Ahead: false
 *   Rough Terrain: false
 *   Path Clear: true
 *
 * Analyzing navigation path...
 *
 * Hazard Detection: Obstacle detected - STOPPING
 *   → Obstacle on RIGHT side
 * Navigation: Obstacle detected - Recalculating route
 * Sensor Fusion: 1 of 4 sensors report hazards
 *
 * ==================================================
 * [SOL 74] NAVIGATION ANALYSIS COMPLETE
 * ROVER STATUS: CAUTIOUS NAVIGATION
 *
 * REFLECTION QUESTION:
 * What would happen if you swapped the order of the cliff detection and
 * obstacle detection in the else-if chain? Why does the order of else-if
 * statements matter? Can some conditions become unreachable if ordered wrong?
 *
 * Think about: If you put a very general condition (like checking any obstacle)
 * before a specific condition (like cliff ahead), the specific condition might
 * never execute because the general one catches it first!
 */
