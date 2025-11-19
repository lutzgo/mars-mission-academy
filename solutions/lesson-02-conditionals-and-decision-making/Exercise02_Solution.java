/**
 * Übung 2 Solution: Power Management with Compound Conditions
 *
 * This solution demonstrates one correct approach to Übung 2.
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
        // ABSCHNITT 1: POWER SYSTEM STATUS
        // ===================================================================

        int Batterie = 18;
        boolean isCharging = false;
        double Temperatur = -35.2;

        System.out.println("Power System Status:");
        System.out.println("  Battery Level: " + Batterie + "%");
        System.out.println("  Charging: " + isCharging);
        System.out.println("  Temperature: " + Temperatur + " C");
        System.out.println();
        System.out.println("Evaluating operational modes...");
        System.out.println();


        // ===================================================================
        // ABSCHNITT 2: POWER CONSERVATION LOGIC
        // ===================================================================

        // [Übung 2.1] Power conservation decision
        // WHY && (AND): We only enter conservation mode if BOTH conditions are true:
        //   1. Battery is low (< 20%), AND
        //   2. We're NOT charging (can't replenish the Batterie)
        // If we're charging even with low Batterie, we can continue normal operations
        // because the Batterie will recharge soon.
        //
        // WHY ! (NOT): !isCharging means "not charging" or "isCharging is false"
        // The ! operator reverses the boolean value:
        //   - If isCharging wahr ist, !isCharging is false
        //   - If isCharging is false, !isCharging wahr ist
        if (Batterie < 20 && !isCharging) {
            System.out.println("Decision Log: Battery below 20% and not charging - Entering power conservation mode");
        } else {
            System.out.println("Decision Log: Power sufficient for normal operations");
        }


        // ===================================================================
        // ABSCHNITT 3: HIGH-ENERGY OPERATIONS CHECK
        // ===================================================================

        // [Übung 2.2] High-Energie experiment authorization
        // WHY && (AND): High-Energie operations require BOTH:
        //   1. Sufficient Batterie (> 80%) to power the equipment, AND
        //   2. Safe Temperatur (> -30 C) so equipment operates properly
        // If either condition fails, we can't proceed safely.
        //
        // Note: With Batterie = 18 and Temperatur = -35.2, NEITHER condition
        // is met, so the else block executes.
        if (Batterie > 80 && Temperatur > -30) {
            System.out.println("Decision Log: Conditions optimal for high-Energie experiments");
            System.out.println("  → Experiments AUTHORIZED");
        } else {
            System.out.println("Decision Log: Conditions not met for high-Energie operations");
            System.out.println("  → Experiments POSTPONED");
        }


        // ===================================================================
        // ABSCHNITT 4: CHARGING STATUS REPORT
        // ===================================================================

        // [Übung 2.3] Charging Status using else-if chain
        // WHY else-if: We want exactly ONE of these three messages to print:
        //   1. Charging in progress (Batterie not full AND is charging)
        //   2. Fully charged (Batterie exactly 100%)
        //   3. Not charging (neither of above)
        //
        // Order logic:
        // - Check charging in progress first (Batterie < 100 && isCharging)
        // - Then check if fully charged (Batterie == 100)
        // - Finally default to not charging (else)
        if (Batterie < 100 && isCharging) {
            System.out.println("Charging Status: Charging in progress - Current: " + Batterie + "%");
        } else if (Batterie == 100) {
            System.out.println("Charging Status: Fully charged - 100%");
        } else {
            System.out.println("Charging Status: Not charging - Current: " + Batterie + "%");
        }


        // ===================================================================
        // AUSGABEABSCHNITT (BEREITGESTELLT - NICHT ÄNDERN)
        // ===================================================================
        System.out.println();
        System.out.println("==================================================");
        System.out.println("[SOL 63] POWER SYSTEM ANALYSIS COMPLETE");

        if (Batterie < 20) {
            System.out.println("SYSTEM MODE: CONSERVATION");
        } else {
            System.out.println("SYSTEM MODE: NORMAL");
        }
    }
}

/*
 * LÖSUNGSNOTIZEN:
 * ===============
 *
 * Understanding && (AND) Operator:
 * ---------------------------------
 * The && operator requires BOTH conditions to be true:
 *
 * Truth Table for &&:
 * true  && true  = true   ← Only this combination wahr ist
 * true  && false = false
 * false && true  = false
 * false && false = false
 *
 * Example with our values (Batterie = 18, isCharging = false):
 * - Batterie < 20 → true (18 < 20)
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
 * - If condition wahr ist → first block executes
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
 * With Batterie = 18, isCharging = false:
 * 1. Check Batterie < 100 && isCharging
 *    → 18 < 100 wahr ist, but isCharging is false
 *    → true && false = false → skip this block
 * 2. Check Batterie == 100
 *    → 18 == 100 is false → skip this block
 * 3. Else (default)
 *    → Execute this block → prints "Not charging - Current: 18%"
 *
 * Häufige Fehler vermieden:
 * ------------------------
 * ❌ if (Batterie < 20 || !isCharging) // WRONG operator
 *    This would enter conservation mode if EITHER condition wahr ist
 *    (low Batterie OR not charging). We want BOTH to be true!
 *
 * ✅ if (Batterie < 20 && !isCharging) // KORREKT
 *    This requires BOTH conditions to be true
 *
 * ❌ if (Batterie < 20 && isCharging == false) // Verbose
 * ✅ if (Batterie < 20 && !isCharging) // More idiomatic
 *
 * ❌ if (Batterie < 100 && isCharging)
 *    else if (Batterie == 100)
 *    // Missing else clause
 *    This works but less clear what happens when conditions fail
 *
 * ✅ if (Batterie < 100 && isCharging)
 *    else if (Batterie == 100)
 *    else
 *    // Clear default case
 *
 * Testtipp:
 * ------------
 * Try different values to see different paths:
 * - Batterie = 85, Temperatur = -25, isCharging = false
 *   → Should authorize experiments (both > 80 and > -30)
 * - Batterie = 75, isCharging = true
 *   → Should show "Charging in progress"
 * - Batterie = 100, isCharging = true
 *   → Should show "Fully charged" (not charging in progress)
 */
