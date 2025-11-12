/**
 * Exercise 1 Solution: Basic Conditionals and Safety Checks
 *
 * This solution demonstrates one correct approach to Exercise 1.
 * Your solution may differ in output wording and still be correct!
 *
 * Key Concepts Demonstrated:
 * - Basic if statement syntax with curly braces
 * - Using comparison operators (<, >, ==, >=) appropriately
 * - Checking single conditions without boolean operators
 * - Proper use of == for equality (not =)
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01_Solution {

    public static void main(String[] args) {

        System.out.println("[SOL 52] SAFETY CHECK INITIATED");
        System.out.println("==================================================");


        // ===================================================================
        // SECTION 1: SENSOR READINGS
        // ===================================================================

        double temperature = -65.3;
        int battery = 8;
        double radiation = 0.35;

        System.out.println("Sensor Data Loaded:");
        System.out.println("  Temperature: " + temperature + " C");
        System.out.println("  Battery: " + battery + "%");
        System.out.println("  Radiation: " + radiation + " mSv/day");
        System.out.println();
        System.out.println("Analyzing safety thresholds...");
        System.out.println();


        // ===================================================================
        // SECTION 2: TEMPERATURE SAFETY CHECKS
        // ===================================================================

        // [Exercise 1.1] Check if temperature < -60
        // WHY: Equipment can be damaged below -60 C. We need early warning.
        // OPERATOR: < means "less than" (strictly less, not equal)
        if (temperature < -60) {
            System.out.println("WARNING: Extreme cold detected - Temperature: " + temperature + " C");
        }

        // [Exercise 1.2] Check if temperature > 20
        // WHY: Mars rarely exceeds 20 C. Higher temperatures indicate unusual conditions.
        // OPERATOR: > means "greater than"
        // NOTE: This won't print with temperature = -65.3 (which is correct!)
        if (temperature > 20) {
            System.out.println("WARNING: Unusual heat detected - Temperature: " + temperature + " C");
        }


        // ===================================================================
        // SECTION 3: BATTERY SAFETY CHECKS
        // ===================================================================

        // [Exercise 1.3] Check if battery < 10
        // WHY: Below 10% risks not reaching charging station before shutdown.
        // OPERATOR: < means "less than"
        if (battery < 10) {
            System.out.println("CRITICAL: Low battery - Battery: " + battery + "%");
        }

        // [Exercise 1.4] Check if battery == 100
        // WHY: Notify when fully charged so we can begin high-energy operations.
        // OPERATOR: == means "equal to" (comparison)
        // IMPORTANT: We use == (two equals) for comparison, NOT = (one equals)!
        // Remember: = assigns a value, == checks if equal
        // NOTE: This won't print with battery = 8 (which is correct!)
        if (battery == 100) {
            System.out.println("STATUS: Battery fully charged - 100%");
        }


        // ===================================================================
        // SECTION 4: RADIATION SAFETY CHECKS
        // ===================================================================

        // [Exercise 1.5] Check if radiation >= 0.3
        // WHY: Above 0.3 mSv/day requires protective protocols for electronics.
        // OPERATOR: >= means "greater than or equal to" (includes boundary)
        // NOTE: This WILL print because 0.35 >= 0.3 is true
        if (radiation >= 0.3) {
            System.out.println("ALERT: Elevated radiation levels - " + radiation + " mSv/day");
        }


        // ===================================================================
        // OUTPUT SECTION (PROVIDED - DO NOT MODIFY)
        // ===================================================================
        System.out.println();
        System.out.println("==================================================");
        System.out.println("[SOL 52] SAFETY CHECK COMPLETE");
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 *
 * Key Points:
 * -----------
 * 1. Always use { } braces even for single statements (best practice)
 * 2. Use == for equality checks, NEVER = (assignment vs comparison!)
 * 3. Choose the right operator: < vs <= matters (strict vs inclusive)
 * 4. Understand when conditions are true/false based on values
 *
 * Why These Conditions Trigger:
 * -----------------------------
 * - temperature < -60: TRUE because -65.3 is less than -60 → prints warning
 * - temperature > 20: FALSE because -65.3 is not greater than 20 → doesn't print
 * - battery < 10: TRUE because 8 is less than 10 → prints critical
 * - battery == 100: FALSE because 8 does not equal 100 → doesn't print
 * - radiation >= 0.3: TRUE because 0.35 is greater than or equal to 0.3 → prints alert
 *
 * Common Mistakes Avoided:
 * ------------------------
 * ❌ if (temperature = -60) // WRONG - This assigns -60 to temperature!
 * ✅ if (temperature == -60) // CORRECT - This checks if equal to -60
 *
 * ❌ if battery < 10 // WRONG - Missing parentheses
 * ✅ if (battery < 10) // CORRECT
 *
 * ❌ if (battery < 10) System.out.println("Low"); // RISKY - No braces
 * ✅ if (battery < 10) { System.out.println("Low"); } // SAFER - With braces
 *
 * Testing Tip:
 * ------------
 * Try changing the sensor values and see which warnings appear/disappear:
 * - Set temperature = 25 to trigger the heat warning
 * - Set battery = 100 to trigger the fully charged message
 * - Set radiation = 0.2 to prevent the radiation alert
 */
