/**
 * Exercise 1: Basic Conditionals and Safety Checks
 *
 * PROGRESSION: This is Exercise 1 of 4. Complete this exercise first before
 *              moving to Exercise02.java.
 *
 * Mission Context: As a Mars mission safety engineer, you must implement
 * automated safety checks that monitor critical sensor readings. The rover
 * needs to detect when temperature, battery, or radiation levels cross
 * safety thresholds and issue appropriate warnings automatically.
 *
 * Task: Implement basic if statements to check sensor readings against safety
 * thresholds. Each condition should trigger an appropriate warning message.
 *
 * ⚠️ CRITICAL: Watch out for = vs ==
 * - = is ASSIGNMENT (battery = 50 stores a value)
 * - == is COMPARISON (battery == 50 checks if equal)
 * - Using = in a condition is a common mistake that causes errors!
 *
 * Learning Focus:
 * - Basic if statement syntax
 * - Single-condition decisions
 * - Comparison operators (<, >, <=, >=, ==, !=)
 * - Understanding = vs == pitfall
 *
 * Estimated Time: 15-20 minutes
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01 {

    public static void main(String[] args) {

        System.out.println("[SOL 52] SAFETY CHECK INITIATED");
        System.out.println("==================================================");


        // ===================================================================
        // SECTION 1: SENSOR READINGS
        // ===================================================================
        // These sensor variables are the same types you worked with in
        // Lesson 1. Now you'll use them to make safety decisions.

        double temperature = -65.3;    // Celsius (extremely cold!)
        int battery = 8;               // Percentage (critically low!)
        double radiation = 0.35;       // mSv/day (elevated levels!)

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
        // Mars temperatures can range from -125 C to 20 C. Equipment has
        // operating limits that must be monitored to prevent damage.

        // TODO: [Exercise 1.1] Write an if statement to check if temperature < -60
        // If true, print: "WARNING: Extreme cold detected - Temperature: " + temperature + " C"
        // Hint: Use the < operator for "less than"




        // TODO: [Exercise 1.2] Write an if statement to check if temperature > 20
        // If true, print: "WARNING: Unusual heat detected - Temperature: " + temperature + " C"
        // Hint: Use the > operator for "greater than"




        // ===================================================================
        // SECTION 3: BATTERY SAFETY CHECKS
        // ===================================================================
        // The rover's battery level must stay above critical thresholds.
        // Below 10% risks losing power before returning to charging station.

        // TODO: [Exercise 1.3] Write an if statement to check if battery < 10
        // If true, print: "CRITICAL: Low battery - Battery: " + battery + "%"
        // Hint: Battery is an int, so no decimal point needed in comparison




        // TODO: [Exercise 1.4] Write an if statement to check if battery == 100
        // If true, print: "STATUS: Battery fully charged - 100%"
        // IMPORTANT: Use == (two equals signs) for comparison, not = (one equals sign)
        // Remember: = assigns a value, == checks if equal!




        // ===================================================================
        // SECTION 4: RADIATION SAFETY CHECKS
        // ===================================================================
        // Radiation levels above 0.3 mSv/day require protective protocols
        // to ensure sensitive electronics aren't damaged.

        // TODO: [Exercise 1.5] Write an if statement to check if radiation >= 0.3
        // If true, print: "ALERT: Elevated radiation levels - " + radiation + " mSv/day"
        // Hint: >= means "greater than or equal to" (includes the boundary value)




        // ===================================================================
        // OUTPUT SECTION (PROVIDED - DO NOT MODIFY)
        // ===================================================================
        System.out.println();
        System.out.println("==================================================");
        System.out.println("[SOL 52] SAFETY CHECK COMPLETE");
    }
}

/*
 * EXPECTED OUTPUT (when all TODOs are completed correctly):
 * ==========================================================
 * [SOL 52] SAFETY CHECK INITIATED
 * ==================================================
 * Sensor Data Loaded:
 *   Temperature: -65.3 C
 *   Battery: 8%
 *   Radiation: 0.35 mSv/day
 *
 * Analyzing safety thresholds...
 *
 * WARNING: Extreme cold detected - Temperature: -65.3 C
 * CRITICAL: Low battery - Battery: 8%
 * ALERT: Elevated radiation levels - 0.35 mSv/day
 *
 * ==================================================
 * [SOL 52] SAFETY CHECK COMPLETE
 *
 * NOTE: The "Unusual heat" warning won't appear because temperature
 *       is -65.3 (not > 20). The "fully charged" status won't appear
 *       because battery is 8 (not == 100). This is correct!
 */
