/**
 * Exercise 1: Week-Long Temperature Log - SOLUTION
 *
 * This solution demonstrates one correct approach to implementing basic array
 * operations. Your solution may vary slightly in variable names or formatting
 * while still being completely correct.
 *
 * Key Concepts Demonstrated:
 * - Array literal initialization
 * - Array traversal with for loop
 * - array.length property usage (no parentheses)
 * - Finding minimum and maximum values
 * - Calculating average with accumulator pattern
 * - Zero-based indexing
 *
 * @author Mars Mission Programming Academy - Solution
 * @version 1.0
 */
public class Exercise01_Solution {

    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION HEADER
        // ===================================================================

        System.out.println("[SOL 131] TEMPERATURE ANALYSIS - Week of Sol 131-137");
        System.out.println("================================================");

        // ===================================================================
        // SECTION 2: ARRAY INITIALIZATION
        // ===================================================================

        double[] temperatures = {-42.5, -38.7, -45.2, -40.1, -43.8, -39.5, -41.2};

        System.out.println("[SOL 131] Processing " + temperatures.length + " days of temperature data...");
        System.out.println();

        // ===================================================================
        // SECTION 3: DISPLAY ALL TEMPERATURES
        // ===================================================================

        System.out.println("[SOL 131] Daily Temperatures:");

        // [Exercise 1.1] Display all temperatures using for loop
        // WHY: Standard for loop gives us index (i) to calculate Sol number
        // Sol number = 131 + i because Sol 131 is at index 0
        for (int i = 0; i < temperatures.length; i++) {
            System.out.println("[SOL " + (131 + i) + "] Temperature: " + temperatures[i] + " °C");
        }

        System.out.println();

        // ===================================================================
        // SECTION 4: FIND COLDEST TEMPERATURE
        // ===================================================================

        // [Exercise 1.2] Find coldest temperature
        // WHY initialize to temperatures[0]? Ensures coldest is an actual array value
        // COMMON MISTAKE: Initializing to 0 wouldn't work - all Mars temps are negative!
        double coldestTemp = temperatures[0];

        // WHY start at i = 1? Already checked index 0 as starting point
        for (int i = 1; i < temperatures.length; i++) {
            if (temperatures[i] < coldestTemp) {
                coldestTemp = temperatures[i];
            }
        }

        // [Exercise 1.3] Display coldest temperature
        System.out.println("Coldest temperature: " + coldestTemp + " °C");

        // ===================================================================
        // SECTION 5: FIND WARMEST TEMPERATURE
        // ===================================================================

        // [Exercise 1.4] Find warmest temperature
        // WHY: Same pattern as coldest, but use > instead of <
        // This demonstrates the flexibility of min/max pattern
        double warmestTemp = temperatures[0];

        for (int i = 1; i < temperatures.length; i++) {
            if (temperatures[i] > warmestTemp) {
                warmestTemp = temperatures[i];
            }
        }

        // [Exercise 1.5] Display warmest temperature
        System.out.println("Warmest temperature: " + warmestTemp + " °C");

        // ===================================================================
        // SECTION 6: CALCULATE AVERAGE TEMPERATURE
        // ===================================================================

        // [Exercise 1.6] Calculate average temperature
        // WHY: This reuses the ACCUMULATOR PATTERN from Lesson 3!
        // Pattern: Initialize → Accumulate in Loop → Use After Loop
        double totalTemperature = 0.0;

        for (int i = 0; i < temperatures.length; i++) {
            totalTemperature += temperatures[i];
        }

        // WHY divide by temperatures.length? That's the count of values!
        // WHY use .length not .length()? Arrays use property, Strings use method!
        double averageTemp = totalTemperature / temperatures.length;

        // [Exercise 1.7] Display average temperature
        // Using String.format for cleaner decimal display (1 decimal place)
        System.out.println("Average temperature: " + String.format("%.1f", averageTemp) + " °C");

        // ===================================================================
        // SECTION 7: MISSION SUMMARY
        // ===================================================================

        System.out.println("================================================");
        System.out.println("[SOL 137] MISSION STATUS: Temperature analysis complete");
    }
}

/*
 * SOLUTION NOTES:
 * ===============
 *
 * Algorithm Traces:
 * -----------------
 *
 * Finding Coldest Temperature:
 * 1. coldestTemp = temperatures[0] = -42.5 (start)
 * 2. Check temperatures[1] = -38.7 → NOT < -42.5 → no change
 * 3. Check temperatures[2] = -45.2 → IS < -42.5 → coldestTemp = -45.2
 * 4. Check temperatures[3] = -40.1 → NOT < -45.2 → no change
 * 5. Check temperatures[4] = -43.8 → NOT < -45.2 → no change
 * 6. Check temperatures[5] = -39.5 → NOT < -45.2 → no change
 * 7. Check temperatures[6] = -41.2 → NOT < -45.2 → no change
 * Final: coldestTemp = -45.2 ✓
 *
 * Calculating Average:
 * 1. totalTemperature = 0.0 (start)
 * 2. Add temperatures[0]: 0.0 + (-42.5) = -42.5
 * 3. Add temperatures[1]: -42.5 + (-38.7) = -81.2
 * 4. Add temperatures[2]: -81.2 + (-45.2) = -126.4
 * 5. Add temperatures[3]: -126.4 + (-40.1) = -166.5
 * 6. Add temperatures[4]: -166.5 + (-43.8) = -210.3
 * 7. Add temperatures[5]: -210.3 + (-39.5) = -249.8
 * 8. Add temperatures[6]: -249.8 + (-41.2) = -291.0
 * Average: -291.0 / 7 = -41.57... ≈ -41.6 °C ✓
 *
 * Common Mistakes Avoided:
 * ------------------------
 * ✅ Used i < temperatures.length (NOT i <= temperatures.length)
 *    - i <= would cause ArrayIndexOutOfBoundsException at temperatures[7]
 *
 * ✅ Initialized min/max to temperatures[0] (NOT to 0)
 *    - Initializing to 0 would fail for all-negative data
 *    - Starting with first element guarantees a valid comparison
 *
 * ✅ Used .length without parentheses (NOT .length())
 *    - Arrays use property: temperatures.length
 *    - Strings use method: mission.length()
 *
 * ✅ Started min/max loops at i = 1 (already checked index 0)
 *    - Slight optimization, avoids redundant comparison
 *
 * ✅ Used temperatures.length instead of hardcoded 7
 *    - More flexible - works if array size changes
 *    - Demonstrates proper array programming
 *
 * Integration with Previous Lessons:
 * ----------------------------------
 * LESSON 1 (Variables):
 *   - Multiple variables: coldestTemp, warmestTemp, totalTemperature
 *   - Proper data types: double for temperatures, int for index
 *
 * LESSON 2 (Conditionals):
 *   - Comparison operators: < for coldest, > for warmest
 *   - If statements to update min/max values
 *
 * LESSON 3 (Loops):
 *   - For loops for array traversal
 *   - Accumulator pattern for calculating average
 *   - Loop control: initialization, condition, increment
 *
 * LESSON 4 (Arrays):
 *   - Array declaration and initialization
 *   - Index-based access: temperatures[i]
 *   - array.length property
 *   - Zero-based indexing
 *
 * Alternative Approaches:
 * -----------------------
 * Could use for-each loop for average calculation:
 *   for (double temp : temperatures) {
 *       totalTemperature += temp;
 *   }
 * This is cleaner when index not needed!
 *
 * Could track index of min/max for more detailed reporting:
 *   int coldestIndex = 0;
 *   // Then report: "Coldest on Sol " + (131 + coldestIndex)
 *
 * Why This Solution Works:
 * ------------------------
 * 1. Follows established patterns from previous lessons
 * 2. Uses proper array syntax and conventions
 * 3. Avoids all common array pitfalls
 * 4. Produces correct output matching expected format
 * 5. Code is readable and well-structured
 *
 * Connection to Learning Objectives:
 * ----------------------------------
 * ✓ Objective 1: Array declaration and initialization (literal form)
 * ✓ Objective 2: Element access with proper bounds checking
 * ✓ Objective 3: Array traversal with standard for loop
 * ✓ Objective 4: Correct use of array.length property
 * ✓ Objective 5: Common operations (min, max, average)
 * ✓ Objective 6: Accumulator pattern applied to arrays
 * ✓ Objective 10: Avoided common pitfalls (bounds, .length, initialization)
 */
