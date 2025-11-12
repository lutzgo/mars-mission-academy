/**
 * Exercise 2 Solution: Power Management with Compound Conditions
 *
 * This solution demonstrates one correct approach to Exercise 2.
 * Your solution may differ in wording and still be correct!
 *
 * Key Concepts Demonstrated:
 * - if-else statements for binary (either/or) decisions
 * - && (AND) operator to combine conditions
 * - ! (NOT) operator to negate boolean values
 * - Introduction to else-if chains
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise02_Solution {

    public static void main(String[] args) {

        System.out.println("[SOL 63] POWER MANAGEMENT SYSTEM");
        System.out.println("==================================================");


        // ===================================================================
        // SECTION 1: POWER SYSTEM STATUS
        // ===================================================================

        int battery = 18;
        boolean isCharging = false;
        double temperature = -35.2;

        System.out.println("Power System Status:");
        System.out.println("  Battery Level: " + battery + "%");
        System.out.println("  Charging: " + isCharging);
        System.out.println("  Temperature: " + temperature + " C");
        System.out.println();
        System.out.println("Evaluating operational modes...");
        System.out.println();


        // ===================================================================
        // SECTION 2: POWER CONSERVATION LOGIC
        // ===================================================================

        // [Exercise 2.1] Power conservation decision
        // WHY && (AND): We only enter conservation mode if BOTH conditions are true:
        //   1. Battery is low (< 20%), AND
        //   2. We're NOT charging (can't replenish the battery)
        // If we're charging even with low battery, we can continue normal operations
        // because the battery will recharge soon.
        //
        // WHY ! (NOT): !isCharging means "not charging" or "isCharging is false"
        // The ! operator reverses the boolean value:
        //   - If isCharging is true, !isCharging is false
        //   - If isCharging is false, !isCharging is true
        if (battery < 20 && !isCharging) {
            System.out.println("Decision Log: Battery below 20% and not charging - Entering power conservation mode");
        } else {
            System.out.println("Decision Log: Power sufficient for normal operations");
        }


        // ===================================================================
        // SECTION 3: HIGH-ENERGY OPERATIONS CHECK
        // ===================================================================

        // [Exercise 2.2] High-energy experiment authorization
        // WHY && (AND): High-energy operations require BOTH:
        //   1. Sufficient battery (> 80%) to power the equipment, AND
        //   2. Safe temperature (> -30 C) so equipment operates properly
        // If either condition fails, we can't proceed safely.
        //
        // Note: With battery = 18 and temperature = -35.2, NEITHER condition
        // is met, so the else block executes.
        if (battery > 80 && temperature > -30) {
            System.out.println("Decision Log: Conditions optimal for high-energy experiments");
            System.out.println("  → Experiments AUTHORIZED");
        } else {
            System.out.println("Decision Log: Conditions not met for high-energy operations");
            System.out.println("  → Experiments POSTPONED");
        }


        // ===================================================================
        // SECTION 4: CHARGING STATUS REPORT
        // ===================================================================

        // [Exercise 2.3] Charging status using else-if chain
        // WHY else-if: We want exactly ONE of these three messages to print:
        //   1. Charging in progress (battery not full AND is charging)
        //   2. Fully charged (battery exactly 100%)
        //   3. Not charging (neither of above)
        //
        // Order logic:
        // - Check charging in progress first (battery < 100 && isCharging)
        // - Then check if fully charged (battery == 100)
        // - Finally default to not charging (else)
        if (battery < 100 && isCharging) {
            System.out.println("Charging Status: Charging in progress - Current: " + battery + "%");
        } else if (battery == 100) {
            System.out.println("Charging Status: Fully charged - 100%");
        } else {
            System.out.println("Charging Status: Not charging - Current: " + battery + "%");
        }


        // ===================================================================
        // OUTPUT SECTION (PROVIDED - DO NOT MODIFY)
        // ===================================================================
        System.out.println();
        System.out.println("==================================================");
        System.out.println("[SOL 63] POWER SYSTEM ANALYSIS COMPLETE");

        if (battery < 20) {
            System.out.println("SYSTEM MODE: CONSERVATION");
        } else {
            System.out.println("SYSTEM MODE: NORMAL");
        }
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 *
 * Understanding && (AND) Operator:
 * ---------------------------------
 * The && operator requires BOTH conditions to be true:
 *
 * Truth Table for &&:
 * true  && true  = true   ← Only this combination is true
 * true  && false = false
 * false && true  = false
 * false && false = false
 *
 * Example with our values (battery = 18, isCharging = false):
 * - battery < 20 → true (18 < 20)
 * - !isCharging → true (not false = true)
 * - true && true = true → prints conservation mode message
 *
 * Understanding ! (NOT) Operator:
 * --------------------------------
 * The ! operator reverses boolean values:
 * - !true = false
 * - !false = true
 *
 * In our case:
 * - isCharging = false
 * - !isCharging = true (reverses false to true)
 *
 * Why Use !isCharging Instead of isCharging == false?
 * Both work, but !isCharging is more readable and idiomatic in Java.
 *
 * Understanding if-else:
 * ----------------------
 * if-else provides exactly TWO paths:
 * - If condition is true → first block executes
 * - If condition is false → else block executes
 * - Exactly ONE block always executes (never both, never neither)
 *
 * Understanding else-if Chains:
 * -----------------------------
 * else-if allows multiple exclusive conditions:
 * - Checks conditions top to bottom
 * - First TRUE condition executes its block
 * - All remaining conditions are skipped
 * - Exactly ONE block executes (or else if all are false)
 *
 * With battery = 18, isCharging = false:
 * 1. Check battery < 100 && isCharging
 *    → 18 < 100 is true, but isCharging is false
 *    → true && false = false → skip this block
 * 2. Check battery == 100
 *    → 18 == 100 is false → skip this block
 * 3. Else (default)
 *    → Execute this block → prints "Not charging - Current: 18%"
 *
 * Common Mistakes Avoided:
 * ------------------------
 * ❌ if (battery < 20 || !isCharging) // WRONG operator
 *    This would enter conservation mode if EITHER condition is true
 *    (low battery OR not charging). We want BOTH to be true!
 *
 * ✅ if (battery < 20 && !isCharging) // CORRECT
 *    This requires BOTH conditions to be true
 *
 * ❌ if (battery < 20 && isCharging == false) // Verbose
 * ✅ if (battery < 20 && !isCharging) // More idiomatic
 *
 * ❌ if (battery < 100 && isCharging)
 *    else if (battery == 100)
 *    // Missing else clause
 *    This works but less clear what happens when conditions fail
 *
 * ✅ if (battery < 100 && isCharging)
 *    else if (battery == 100)
 *    else
 *    // Clear default case
 *
 * Testing Tip:
 * ------------
 * Try different values to see different paths:
 * - battery = 85, temperature = -25, isCharging = false
 *   → Should authorize experiments (both > 80 and > -30)
 * - battery = 75, isCharging = true
 *   → Should show "Charging in progress"
 * - battery = 100, isCharging = true
 *   → Should show "Fully charged" (not charging in progress)
 */
