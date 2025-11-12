/**
 * Exercise 1: System Startup Countdown Sequence - SOLUTION
 *
 * This solution demonstrates one correct approach to implementing while loops
 * for countdown sequences. Your solution may vary slightly in formatting or
 * variable names while still being completely correct.
 *
 * Key Concepts Demonstrated:
 * - while loop syntax with proper condition
 * - Loop control variable initialization before loop
 * - Decrement operator (countdown--) to avoid infinite loops
 * - Proper termination conditions
 * - Mission-style output formatting
 *
 * @author Mars Mission Programming Academy - Solution
 * @version 1.0
 */
public class Exercise01_Solution {

    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION HEADER
        // ===================================================================

        System.out.println("[SOL 90] ROVER SYSTEM INITIALIZATION SEQUENCE");
        System.out.println("================================================");

        // ===================================================================
        // SECTION 2: PRIMARY COUNTDOWN SEQUENCE
        // ===================================================================

        System.out.println("[SOL 90] PRIMARY SYSTEMS COUNTDOWN:");

        // [Exercise 1.1] Initialize countdown variable
        // WHY: Loop control variable must be initialized before while loop starts
        // Starting at 10 to count down from 10 to 1
        int countdown = 10;

        // [Exercise 1.2] while loop condition
        // WHY: countdown > 0 means "continue while countdown is greater than 0"
        // This will execute for countdown values: 10, 9, 8, 7, 6, 5, 4, 3, 2, 1
        // Stops when countdown reaches 0 (condition becomes false)
        while (countdown > 0) {

            // [Exercise 1.3] Display countdown message
            // Shows current countdown value for each iteration
            System.out.println("[SOL 90] T-minus " + countdown + " seconds...");

            // [Exercise 1.4] Decrement countdown variable
            // CRITICAL: Without this line, countdown stays 10 forever (infinite loop!)
            // countdown-- decreases value by 1 each iteration
            // This moves countdown toward the termination condition (0)
            countdown--;
        }

        // [Exercise 1.5] Display completion message
        // Executes after loop terminates (countdown is now 0)
        System.out.println("[SOL 90] PRIMARY SYSTEMS INITIALIZATION COMPLETE");
        System.out.println();

        // ===================================================================
        // SECTION 3: COMPONENT ACTIVATION COUNTDOWN
        // ===================================================================

        System.out.println("[SOL 90] COMPONENT ACTIVATION SEQUENCE:");

        // [Exercise 1.6] Initialize component counter
        // WHY: Activating 5 components in reverse order (5, 4, 3, 2, 1)
        int component = 5;

        // [Exercise 1.7] while loop for component activation
        // Same pattern as above: while component > 0, keep looping
        while (component > 0) {

            // [Exercise 1.8] Display activation message
            System.out.println("[SOL 90] Activating component " + component + "...");

            // Decrement component counter
            // IMPORTANT: Must modify loop control variable to avoid infinite loop
            component--;
        }

        System.out.println("[SOL 90] ALL COMPONENTS ACTIVATED");
        System.out.println();

        // ===================================================================
        // SECTION 4: MISSION STATUS SUMMARY
        // ===================================================================

        System.out.println("================================================");
        System.out.println("[SOL 90] MISSION STATUS: ROVER OPERATIONAL");
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 *
 * Loop Execution Trace (Primary Countdown):
 * 1. countdown = 10, check 10 > 0 → TRUE, print "T-minus 10", decrement to 9
 * 2. countdown = 9, check 9 > 0 → TRUE, print "T-minus 9", decrement to 8
 * 3. countdown = 8, check 8 > 0 → TRUE, print "T-minus 8", decrement to 7
 * 4. countdown = 7, check 7 > 0 → TRUE, print "T-minus 7", decrement to 6
 * 5. countdown = 6, check 6 > 0 → TRUE, print "T-minus 6", decrement to 5
 * 6. countdown = 5, check 5 > 0 → TRUE, print "T-minus 5", decrement to 4
 * 7. countdown = 4, check 4 > 0 → TRUE, print "T-minus 4", decrement to 3
 * 8. countdown = 3, check 3 > 0 → TRUE, print "T-minus 3", decrement to 2
 * 9. countdown = 2, check 2 > 0 → TRUE, print "T-minus 2", decrement to 1
 * 10. countdown = 1, check 1 > 0 → TRUE, print "T-minus 1", decrement to 0
 * 11. countdown = 0, check 0 > 0 → FALSE, exit loop
 *
 * Total iterations: 10 (exactly as expected)
 *
 * Why countdown > 0 instead of countdown >= 0?
 * - countdown > 0 stops at 1 and counts: 10, 9, 8, 7, 6, 5, 4, 3, 2, 1 (10 iterations)
 * - countdown >= 0 would include 0 and count: 10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 0 (11 iterations)
 * - We want "T-minus 1" to be the last message, not "T-minus 0"
 *
 * Common Mistakes Avoided:
 * 1. ✅ Initialized countdown BEFORE loop (not inside)
 * 2. ✅ Used countdown-- to modify control variable (prevents infinite loop)
 * 3. ✅ Used countdown > 0 condition (not >= 0, which would run 11 times)
 * 4. ✅ Decremented AFTER printing (so "T-minus 10" appears first, not "T-minus 9")
 * 5. ✅ Used separate variable names for two loops (countdown and component)
 * 6. ✅ Displayed completion message AFTER loop ends (outside loop body)
 *
 * Alternative Approaches:
 * - Could use for loop: for (int countdown = 10; countdown > 0; countdown--)
 * - while loop feels more natural for countdown sequences
 * - Both approaches are valid; this solution uses while as specified
 */
