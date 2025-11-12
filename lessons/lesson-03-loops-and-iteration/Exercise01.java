/**
 * Exercise 1: System Startup Countdown Sequence
 *
 * PROGRESSION: This is Exercise 1 of 4. Complete this exercise first.
 *              After completing this, move on to Exercise02.java.
 *
 * Mission Context: As a Mars mission systems engineer, you must implement
 * the rover's startup countdown sequence. Before daily operations begin,
 * critical systems initialize with countdown timers to ensure proper
 * sequencing. Your task is to implement countdown sequences that announce
 * each step and confirm completion.
 *
 * Learning Focus:
 * - while loop syntax and structure
 * - Loop control variable initialization
 * - Decrement operator and countdown patterns
 * - Loop termination conditions
 * - Avoiding infinite loops
 *
 * Estimated Time: 15-20 minutes
 *
 * ===================================================================
 * CRITICAL: Avoid Infinite Loops!
 * ===================================================================
 * An infinite loop runs forever because the loop condition never becomes
 * false. This happens when you forget to modify the loop control variable.
 *
 * For COUNTDOWN: You MUST use countdown-- to decrease the value
 * For COUNT-UP: You MUST use counter++ to increase the value
 *
 * Without this, your loop will never stop!
 *
 * If your program gets stuck:
 * - In BlueJ, click the "Terminate" button in the Terminal window
 * - Or close the Terminal window to stop the program
 * ===================================================================
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01 {

    /**
     * Main method - Implement rover system initialization countdown.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // SECTION 1: MISSION HEADER
        // ===================================================================
        // This section is provided - displays mission information

        System.out.println("[SOL 90] ROVER SYSTEM INITIALIZATION SEQUENCE");
        System.out.println("================================================");

        // ===================================================================
        // SECTION 2: PRIMARY COUNTDOWN SEQUENCE
        // ===================================================================
        // Your task: Implement a countdown from 10 to 1 using a while loop.
        // Each iteration should display the current countdown value.

        System.out.println("[SOL 90] PRIMARY SYSTEMS COUNTDOWN:");

        // TODO: [Exercise 1.1] Declare and initialize an int variable named 'countdown'
        //       Set it to 10 (the starting countdown value)


        // TODO: [Exercise 1.2] Write a while loop that continues as long as countdown > 0
        //       HINT: while (condition) { ... }
        //       The condition should be: countdown > 0


            // TODO: [Exercise 1.3] Inside the loop, display the countdown message
            //       Format: "[SOL 90] T-minus " + countdown + " seconds..."
            //       HINT: Use System.out.println()


            // TODO: [Exercise 1.4] Decrement the countdown variable
            //       IMPORTANT: Without this line, the loop will run FOREVER!
            //       HINT: Use countdown-- to decrease the value by 1


        // End of while loop

        // TODO: [Exercise 1.5] After the loop completes, display completion message
        //       Message: "[SOL 90] PRIMARY SYSTEMS INITIALIZATION COMPLETE"
        //       Add a blank line after (use System.out.println();)



        // ===================================================================
        // SECTION 3: COMPONENT ACTIVATION COUNTDOWN
        // ===================================================================
        // Your task: Implement another countdown from 5 to 1 for component activation.

        System.out.println("[SOL 90] COMPONENT ACTIVATION SEQUENCE:");

        // TODO: [Exercise 1.6] Declare and initialize an int variable named 'component'
        //       Set it to 5 (activating 5 components in reverse order)


        // TODO: [Exercise 1.7] Write a while loop that continues as long as component > 0
        //       This is similar to the previous loop but with a different variable


            // TODO: [Exercise 1.8] Inside the loop, display activation message
            //       Format: "[SOL 90] Activating component " + component + "..."


            // Don't forget to decrement! (component--)


        // End of while loop

        System.out.println("[SOL 90] ALL COMPONENTS ACTIVATED");
        System.out.println();

        // ===================================================================
        // SECTION 4: MISSION STATUS SUMMARY
        // ===================================================================
        // This section is provided - displays final status

        System.out.println("================================================");
        System.out.println("[SOL 90] MISSION STATUS: ROVER OPERATIONAL");
    }
}

/*
 * EXPECTED OUTPUT (when all TODOs are completed):
 * ================================================
 * [SOL 90] ROVER SYSTEM INITIALIZATION SEQUENCE
 * ================================================
 * [SOL 90] PRIMARY SYSTEMS COUNTDOWN:
 * [SOL 90] T-minus 10 seconds...
 * [SOL 90] T-minus 9 seconds...
 * [SOL 90] T-minus 8 seconds...
 * [SOL 90] T-minus 7 seconds...
 * [SOL 90] T-minus 6 seconds...
 * [SOL 90] T-minus 5 seconds...
 * [SOL 90] T-minus 4 seconds...
 * [SOL 90] T-minus 3 seconds...
 * [SOL 90] T-minus 2 seconds...
 * [SOL 90] T-minus 1 seconds...
 * [SOL 90] PRIMARY SYSTEMS INITIALIZATION COMPLETE
 *
 * [SOL 90] COMPONENT ACTIVATION SEQUENCE:
 * [SOL 90] Activating component 5...
 * [SOL 90] Activating component 4...
 * [SOL 90] Activating component 3...
 * [SOL 90] Activating component 2...
 * [SOL 90] Activating component 1...
 * [SOL 90] ALL COMPONENTS ACTIVATED
 *
 * ================================================
 * [SOL 90] MISSION STATUS: ROVER OPERATIONAL
 *
 *
 * REFLECTION QUESTIONS:
 * =====================
 * After completing this exercise, think about these questions:
 *
 * 1. What would happen if you forgot the countdown-- statement inside the
 *    while loop? Why is this dangerous?
 *
 * 2. Why do we use countdown > 0 instead of countdown >= 0 as the loop
 *    condition? What difference does it make?
 *    HINT: Try changing it and see what happens!
 *
 * 3. How many times does the while loop execute? Can you predict this
 *    before running the program?
 *    HINT: The countdown starts at 10 and goes while countdown > 0
 *
 * 4. What would you need to change to count down from 20 instead of 10?
 *
 * 5. Could you use a for loop instead of a while loop for this countdown?
 *    Would that be better or worse? Why?
 */
