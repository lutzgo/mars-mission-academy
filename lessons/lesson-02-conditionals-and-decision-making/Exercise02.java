/**
 * Exercise 2: Power Management with Compound Conditions
 *
 * PROGRESSION: Complete Exercise01.java before starting this exercise.
 *              This is Exercise 2 of 4.
 *
 * Mission Context: The rover's power management system must make intelligent
 * decisions about operational modes based on battery level AND charging status.
 * Your task is to implement the logic that determines whether to enter power
 * conservation mode, continue normal operations, or enable high-energy experiments.
 *
 * Task: Implement if-else statements and compound conditions using the &&
 * (AND) operator to make power management decisions based on multiple factors.
 *
 * Learning Focus:
 * - if-else statements for binary decisions
 * - Logical AND operator (&&) for combining conditions
 * - Boolean variables in conditionals
 * - Negation operator (!) for reversing boolean values
 *
 * New Concept: && (AND) Operator
 * - BOTH conditions must be true for the combined condition to be true
 * - Example: if (battery < 20 && !isCharging) means
 *   "if battery is low AND rover is NOT charging"
 * - If either condition is false, the whole condition is false
 *
 * Estimated Time: 20-25 minutes
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise02 {

    public static void main(String[] args) {

        System.out.println("[SOL 63] POWER MANAGEMENT SYSTEM");
        System.out.println("==================================================");


        // ===================================================================
        // SECTION 1: POWER SYSTEM STATUS
        // ===================================================================
        // These variables represent the rover's current power state.

        int battery = 18;                 // Percentage (low!)
        boolean isCharging = false;       // Solar panels not charging
        double temperature = -35.2;       // Celsius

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
        // The rover should enter power conservation mode if the battery is
        // low (< 20%) AND it's not currently charging. If the battery is
        // sufficient OR it's charging, normal operations can continue.

        // TODO: [Exercise 2.1] Write an if-else statement:
        // IF battery < 20 AND !isCharging (both conditions must be true):
        //   Print: "Decision Log: Battery below 20% and not charging - Entering power conservation mode"
        // ELSE:
        //   Print: "Decision Log: Power sufficient for normal operations"
        //
        // Hint: Use && to combine conditions. Use ! before isCharging to negate it.
        // The ! operator means NOT, so !isCharging means "not charging"







        // ===================================================================
        // SECTION 3: HIGH-ENERGY OPERATIONS CHECK
        // ===================================================================
        // High-energy experiments (like drilling or spectrometer analysis)
        // require BOTH sufficient battery (> 80%) AND safe temperature (> -30 C).

        // TODO: [Exercise 2.2] Write an if-else statement:
        // IF battery > 80 AND temperature > -30 (both must be true):
        //   Print: "Decision Log: Conditions optimal for high-energy experiments"
        //   Print: "  → Experiments AUTHORIZED"
        // ELSE:
        //   Print: "Decision Log: Conditions not met for high-energy operations"
        //   Print: "  → Experiments POSTPONED"
        //
        // Hint: Both conditions must be satisfied for experiments to proceed







        // ===================================================================
        // SECTION 4: CHARGING STATUS REPORT
        // ===================================================================
        // Provide detailed charging status based on battery level and
        // charging state. This introduces the else-if structure.

        // TODO: [Exercise 2.3] Write an if-else-if-else chain:
        // IF battery < 100 AND isCharging:
        //   Print: "Charging Status: Charging in progress - Current: " + battery + "%"
        // ELSE IF battery == 100:
        //   Print: "Charging Status: Fully charged - 100%"
        // ELSE:
        //   Print: "Charging Status: Not charging - Current: " + battery + "%"
        //
        // Hint: This creates three exclusive paths. Only ONE will execute.
        // Notice how else-if allows checking multiple specific conditions.









        // ===================================================================
        // OUTPUT SECTION (PROVIDED - DO NOT MODIFY)
        // ===================================================================
        System.out.println();
        System.out.println("==================================================");
        System.out.println("[SOL 63] POWER SYSTEM ANALYSIS COMPLETE");

        // Summary based on current values
        if (battery < 20) {
            System.out.println("SYSTEM MODE: CONSERVATION");
        } else {
            System.out.println("SYSTEM MODE: NORMAL");
        }
    }
}

/*
 * EXPECTED OUTPUT (when all TODOs are completed correctly):
 * ==========================================================
 * [SOL 63] POWER MANAGEMENT SYSTEM
 * ==================================================
 * Power System Status:
 *   Battery Level: 18%
 *   Charging: false
 *   Temperature: -35.2 C
 *
 * Evaluating operational modes...
 *
 * Decision Log: Battery below 20% and not charging - Entering power conservation mode
 * Decision Log: Conditions not met for high-energy operations
 *   → Experiments POSTPONED
 * Charging Status: Not charging - Current: 18%
 *
 * ==================================================
 * [SOL 63] POWER SYSTEM ANALYSIS COMPLETE
 * SYSTEM MODE: CONSERVATION
 *
 * UNDERSTANDING THE OUTPUT:
 * - Conservation mode activated because battery < 20 AND not charging (both true)
 * - Experiments postponed because battery is NOT > 80 (only 18%)
 * - Not charging status shown because battery ≠ 100 and isCharging = false
 */
