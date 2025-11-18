/**
 * Übung 4: Extension Challenge - Mission Timeline Optimization
 * Sol 302-305 (4 Sols)
 *
 * Lernfokus:
 * - Open-ended mission-driven problem solving
 * - Choosing appropriate sorting algorithm for scenario
 * - Combining multiple sorts or applying to multi-field data
 * - Creative synthesis of all sorting concepts
 * - Student-designed Lösung architecture
 *
 * Time Estimate: 60-80 Minuten
 * Scaffolding Level: Minimal (10% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 7: Sorting Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension {

    public static void main(String[] args) {
        System.out.println("=== MISSION TIMELINE OPTIMIZATION ===\n");

        Exercise04_Extension mission = new Exercise04_Extension();

        System.out.println("[SOL 302] MISSION TIMELINE OPTIMIZATION");
        System.out.println("================================================");

        // Zeige an unsorted timeline
        mission.displayUnsortedTimeline();

        System.out.println("\n[SOL 303] SORTING TIMELINE...");
        // TODO 4.2, 4.3: Choose algorithm and implement
        mission.sortTimeline();

        System.out.println("\n================================================");
        System.out.println("[SOL 305] MISSIONSSTATUS: Timeline optimized and ready");
        System.out.println("================================================");

        System.out.println("\n=== Übung 4 Complete ===");
    }

    // ======================================================================
    // DATA STRUCTURE: Mission Event
    // ======================================================================

    /**
     * TODO 4.1: Analyze this mission timeline data structure
     *
     * Each event has:
     * - Sol number (day on Mars)
     * - Time of day (24-hour format as string)
     * - Event description
     *
     * CHALLENGE: Sort chronologically by Sol, then by time of day
     *
     * QUESTIONS TO CONSIDER:
     * 1. How do you compare two events?
     * 2. Can you use parallele Arrays (one for Sol, one for time, one for description)?
     * 3. Or create a simple Event class? (OOP preview - Lesson 9)
     * 4. Which sorting algorithm is best for this scenario?
     * 5. Do du brauchst to sort twice (once by Sol, once by time)?
     *
     * This is YOUR design decision!
     */

    // Parallele Arrays approach (one option):
    private int[] eventSols;
    private String[] eventTimes;
    private String[] eventDescriptions;

    /**
     * Initialisiere mission timeline data (unsorted chronologically)
     */
    public void initializeTimeline() {
        // TODO 4.1: Understand this data structure
        // Mixed chronological order - YOUR JOB: Sort it!

        eventSols = new int[]{256, 254, 256, 255, 254};
        eventTimes = new String[]{"14:30", "08:00", "09:15", "16:45", "20:00"};
        eventDescriptions = new String[]{
            "Rover maintenance scheduled",
            "Supply delivery expected",
            "Solar panel inspection",
            "Crew meeting - mission review",
            "System diagnostics"
        };
    }

    /**
     * TODO 4.2: Choose appropriate sorting algorithm (justify in comments)
     *
     * DECISION CRITERIA:
     * - Timeline data is likely logged chronologically (partially ordered)
     * - Small dataset (5 events in Beispiel, might be more in real system)
     * - Multi-field sorting required (Sol + Time)
     * - Need stable sort? (preserve order of events at same time)
     *
     * ALGORITHM CHOICES:
     * - Bubble Sort: Simple, but many swaps
     * - Selection Sort: Fewer swaps, but not adaptive
     * - Insertion Sort: Adaptive, good for partial order, stable
     *
     * YOUR CHOICE: _________________ (fill this in)
     *
     * JUSTIFICATION (write your reasoning here):
     * -
     * -
     * -
     *
     * CHALLENGE: How do you handle two-field sorting?
     * Option 1: Sort by Sol, then stable-sort by time
     * Option 2: Create comparison that checks Sol first, then time
     * Option 3: Convert to single comparable value (Sol*10000 + timeInMinutes)
     */

    /**
     * TODO 4.3: Implementiere chosen sort for chronological ordering
     *
     * MINIMAL SCAFFOLDING - You design the Lösung!
     *
     * Requirements:
     * 1. Sort events chronologically (Sol first, time second)
     * 2. Handle parallele Arrays or create your own data structure
     * 3. Zeige an intermediate steps (like previous exercises)
     * 4. Explain your approach in comments
     *
     * HINWEIS: For parallele Arrays, swap all three arrays at same indices
     * HINWEIS: For comparison, check Sol first:
     *       if (sol1 < sol2) → event1 comes first
     *       if (sol1 == sol2) → compare times
     *       if (sol1 > sol2) → event2 comes first
     *
     * EXTENSION: Could you implement multiple algorithms and compare?
     */
    public void sortTimeline() {
        // TODO 4.3: Implementiere your chosen sorting Lösung

        initializeTimeline();

        System.out.println("Algorithm chosen: (ZU ERLEDIGEN: fill in your choice)");
        System.out.println("Reason: (ZU ERLEDIGEN: explain why you chose this algorithm)");
        System.out.println();

        // ZU ERLEDIGEN: Implementiere sorting logic here
        // Remember to handle multi-field sorting (Sol + Time)

        System.out.println("\n[SOL 304] SORTED TIMELINE:");
        displaySortedTimeline();
    }

    /**
     * TODO 4.4: Zeige an sorted timeline with event descriptions
     *
     * Format each event clearly showing:
     * - Sol number
     * - Time of day
     * - Event description
     *
     * Beispiel Format:
     * [SOL 254 08:00] Supply delivery expected
     * [SOL 254 20:00] System diagnostics
     * [SOL 255 16:45] Crew meeting - mission review
     * etc.
     */
    public void displaySortedTimeline() {
        // TODO 4.4: Zeige an sorted timeline
        // Make sure events are in chronological order
        // Format clearly for mission planning purposes

        System.out.println("Sorted mission timeline:");
        // Your display code here
    }

    /**
     * Zeige an unsorted timeline (provided)
     */
    public void displayUnsortedTimeline() {
        initializeTimeline();

        System.out.println("Mission events (unsorted):");
        for (int i = 0; i < eventSols.length; i++) {
            System.out.println("  [SOL " + eventSols[i] + " " + eventTimes[i] + "] " + eventDescriptions[i]);
        }
    }

    /**
     * TODO 4.5: (EXTENSION) Handle multi-field sorting or use multiple algorithms
     *
     * ADVANCED CHALLENGES:
     *
     * Challenge 1: Implementiere TWO different sorting algorithms
     * - Sort timeline using Insertion Sort
     * - Sort timeline using Selection Sort
     * - Compare which feels more natural for this problem
     *
     * Challenge 2: Handle events with identical timestamps
     * - What if two events happen at [SOL 256 14:30]?
     * - Should order be preserved (stability)?
     * - How does your algorithm handle this?
     *
     * Challenge 3: Sort by different criteria
     * - Primary sort: By Sol (ascending)
     * - Secondary sort: By time (ascending)
     * - Tertiary sort: By description (alphabetically)
     *
     * Challenge 4: Erstelle eine MissionEvent class (OOP preview)
     * - Instead of parallele Arrays, create Event objects
     * - Implementiere comparison logic within the class
     * - Sort array of Event objects
     */
    public void extendedChallenges() {
        System.out.println("\n=== EXTENDED CHALLENGES ===\n");

        // TODO 4.5: Implementiere one or more extension challenges
        // This is completely optional but great practice!

        System.out.println("Extension challenges not yet implemented.");
        System.out.println("Consider implementing:");
        System.out.println("- Multiple algorithm comparison");
        System.out.println("- Stability testing with duplicate timestamps");
        System.out.println("- Multi-criteria sorting");
        System.out.println("- Object-oriented approach");
    }

    /**
     * TODO 4.6: Reflection - Why this algorithm? Would another work better?
     *
     * After implementing your Lösung, reflect:
     * - Did your chosen algorithm work well? Why or why not?
     * - Would a different algorithm have been better?
     * - What trade-offs did you consider?
     * - How would your choice change for 1000 events vs 5 events?
     * - What did you learn from this open-ended challenge?
     */
    public void reflectOnChoice() {
        System.out.println("\n=== REFLECTION ===\n");

        // TODO 4.6: Fill in your reflection
        System.out.println("Algorithm chosen: (your choice)");
        System.out.println();
        System.out.println("Why it worked well:");
        System.out.println("- (your reflection)");
        System.out.println();
        System.out.println("Potential improvements:");
        System.out.println("- (your ideas)");
        System.out.println();
        System.out.println("What I learned:");
        System.out.println("- (your insights)");
    }

    // ======================================================================
    // HELPER METHODS (implement as needed)
    // ======================================================================

    /**
     * Helper: Swap elements in parallele Arrays
     * (If you use parallele Arrays approach)
     *
     * @param i First index
     * @param j Second index
     */
    public void swapEvents(int i, int j) {
        // ZU ERLEDIGEN: Implementiere swap for all three parallele Arrays
        // Swap eventSols[i] with eventSols[j]
        // Swap eventTimes[i] with eventTimes[j]
        // Swap eventDescriptions[i] with eventDescriptions[j]
    }

    /**
     * Helper: Compare two events chronologically
     * (You might find this useful for sorting logic)
     *
     * @param index1 First event index
     * @param index2 Second event index
     * @return negative if event1 < event2, 0 if equal, positive if event1 > event2
     */
    public int compareEvents(int index1, int index2) {
        // ZU ERLEDIGEN: Implementiere comparison logic
        // Compare Sol numbers first
        // If same Sol, compare times
        // Gib zurück appropriate comparison value

        return 0;  // Placeholder
    }

    /**
     * Helper: Convert time string to minutes (if needed)
     * Beispiel: "14:30" → 14*60 + 30 = 870 minutes
     *
     * @param time Time string in "HH:MM" format
     * @return Total minutes since midnight
     */
    public int timeToMinutes(String time) {
        // ZU ERLEDIGEN: Parse time string and convert to minutes
        // HINWEIS: time.split(":") gives you hours and minutes
        // HINWEIS: Integer.parseInt() converts string to int

        return 0;  // Placeholder
    }

    // ======================================================================
    // TEST METHODS (for verification)
    // ======================================================================

    /**
     * Test 1: Basic chronological sorting
     */
    public void testChronologicalOrder() {
        System.out.println("\n=== TEST 1: Chronological Order ===");

        initializeTimeline();
        sortTimeline();

        // Verify Sol order
        boolean solsCorrect = wahr;
        for (int i = 0; i < eventSols.length - 1; i++) {
            if (eventSols[i] > eventSols[i + 1]) {
                solsCorrect = falsch;
                break;
            }
        }

        System.out.println("Ergebnis: " + (solsCorrect ? "PASS - Events sorted by Sol" : "FAIL"));
    }

    /**
     * Test 2: Same-Sol time ordering
     */
    public void testSameSolOrdering() {
        System.out.println("\n=== TEST 2: Same-Sol Time Ordering ===");

        // Override timeline with same-Sol events
        eventSols = new int[]{256, 256, 256, 256};
        eventTimes = new String[]{"14:30", "09:15", "20:00", "06:45"};
        eventDescriptions = new String[]{"Event A", "Event B", "Event C", "Event D"};

        sortTimeline();

        // Verify time order for same Sol
        boolean timesCorrect = wahr;
        for (int i = 0; i < eventTimes.length - 1; i++) {
            int time1 = timeToMinutes(eventTimes[i]);
            int time2 = timeToMinutes(eventTimes[i + 1]);
            if (time1 > time2) {
                timesCorrect = falsch;
                break;
            }
        }

        System.out.println("Ergebnis: " + (timesCorrect ? "PASS - Same-Sol events sorted by time" : "FAIL"));
    }

    /**
     * Test 3: Identical timestamps (stability test)
     */
    public void testIdenticalTimestamps() {
        System.out.println("\n=== TEST 3: Identical Timestamps (Stability) ===");

        // Override timeline with identical timestamps
        eventSols = new int[]{256, 256, 256};
        eventTimes = new String[]{"14:30", "14:30", "14:30"};
        eventDescriptions = new String[]{"First", "Second", "Third"};

        System.out.println("Before sort:");
        for (int i = 0; i < eventDescriptions.length; i++) {
            System.out.println("  " + eventDescriptions[i]);
        }

        sortTimeline();

        System.out.println("\nAfter sort:");
        for (int i = 0; i < eventDescriptions.length; i++) {
            System.out.println("  " + eventDescriptions[i]);
        }

        System.out.println("\nStability: Order preserved for equal elements?");
        System.out.println("(Depends on algorithm - Insertion Sort is stable, Selection is not)");
    }

    /**
     * Test 4: Large timeline (scalability)
     */
    public void testLargeTimeline() {
        System.out.println("\n=== TEST 4: Larger Timeline ===");

        // Create larger timeline (10 events)
        eventSols = new int[]{258, 256, 259, 254, 257, 255, 260, 256, 254, 259};
        eventTimes = new String[]{"10:00", "14:00", "08:30", "16:00", "11:45", "09:00", "07:15", "20:30", "12:00", "18:00"};
        eventDescriptions = new String[]{
            "Event 1", "Event 2", "Event 3", "Event 4", "Event 5",
            "Event 6", "Event 7", "Event 8", "Event 9", "Event 10"
        };

        sortTimeline();

        System.out.println("Larger timeline sorted successfully");
        System.out.println("Your algorithm should handle this scale well");
    }

    /**
     * Runs all Übung 4 tests
     */
    public void runAllTests() {
        System.out.println("=== RUNNING EXERCISE 4 TESTS ===\n");

        testChronologicalOrder();
        testSameSolOrdering();
        testIdenticalTimestamps();
        testLargeTimeline();

        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }

    // ======================================================================
    // ERWARTETE AUSGABE (Beispiel - yours may vary based on approach)
    // ======================================================================
    //
    // === MISSION TIMELINE OPTIMIZATION ===
    //
    // [SOL 302] MISSION TIMELINE OPTIMIZATION
    // ================================================
    // Mission events (unsorted):
    //   [SOL 256 14:30] Rover maintenance scheduled
    //   [SOL 254 08:00] Supply delivery expected
    //   [SOL 256 09:15] Solar panel inspection
    //   [SOL 255 16:45] Crew meeting - mission review
    //   [SOL 254 20:00] System diagnostics
    //
    // [SOL 303] SORTING TIMELINE...
    // Algorithm chosen: Insertion Sort
    // Reason: Timeline data likely partially ordered as events are logged
    //         Insertion Sort is adaptive and stable, good for this scenario
    //
    // [SOL 304] SORTED TIMELINE:
    // Sorted mission timeline:
    //   [SOL 254 08:00] Supply delivery expected
    //   [SOL 254 20:00] System diagnostics
    //   [SOL 255 16:45] Crew meeting - mission review
    //   [SOL 256 09:15] Solar panel inspection
    //   [SOL 256 14:30] Rover maintenance scheduled
    //
    // ================================================
    // [SOL 305] MISSIONSSTATUS: Timeline optimized and ready
    // ================================================
    //
    // === Übung 4 Complete ===
    //
    // ======================================================================

    // ======================================================================
    // ADDITIONAL TEST CASES (try these after completing the TODOs)
    // ======================================================================
    //
    // Test Case 1: Mixed chronological order (provided)
    // Expected: Sorted by Sol first, then by time
    //
    // Test Case 2: All events on same Sol (sort by time of day)
    // Sols: {256, 256, 256, 256}
    // Times: {"14:30", "09:15", "20:00", "06:45"}
    // Expected: Sorted chronologically by time
    //
    // Test Case 3: Events with identical timestamps (stability test)
    // Sols: {256, 256, 256}
    // Times: {"14:30", "14:30", "14:30"}
    // Expected: Original order preserved (if using stable sort)
    //
    // ======================================================================

    // ======================================================================
    // DESIGN QUESTIONS (Consider these before implementing)
    // ======================================================================
    //
    // 1. Data structure choice:
    //    - Parallele Arrays (simple, uses existing knowledge)
    //    - Custom Event class (cleaner, OOP preview)
    //    - Which feels more natural for this problem?
    //
    // 2. Algorithm choice:
    //    - Bubble Sort: Simple but inefficient
    //    - Selection Sort: Fewer swaps, but not stable
    //    - Insertion Sort: Adaptive, stable, good for partial order
    //    - Which matches the problem characteristics?
    //
    // 3. Multi-field sorting approach:
    //    - Sort twice (by time, then by Sol with stable sort)
    //    - Compare composite key (Sol*10000 + minutes)
    //    - Custom comparison function
    //    - Which is most elegant?
    //
    // 4. Scalability:
    //    - Would your Lösung work for 1000 events?
    //    - Would you choose differently for larger scale?
    //    - When would du brauchst a more efficient algorithm?
    //
    // 5. Real-world considerations:
    //    - Should original timeline be preserved?
    //    - Do du brauchst to sort in-place or create new array?
    //    - How would you handle invalid data (missing Sol/time)?
    //
    // ======================================================================

    // ======================================================================
    // REFLEXIONSFRAGEN (Answer these after completing the exercise)
    // ======================================================================
    //
    // 1. Why did you choose your specific sorting algorithm?
    //    Think about: Problem characteristics, algorithm strengths
    //
    // 2. How did you handle multi-field sorting (Sol + Time)?
    //    Think about: Your approach, alternatives, trade-offs
    //
    // 3. What challenges did you face in this open-ended problem?
    //    Think about: Design decisions, Implementierung difficulties
    //
    // 4. Would you choose differently for 1000 events vs 5 events?
    //    Think about: Scalability, efficiency, algorithm choice
    //
    // 5. How does this compare to Exercises 1-3 with more scaffolding?
    //    Think about: Learning experience, confidence, challenges
    //
    // 6. What did you learn about algorithm selection?
    //    Think about: Matching algorithms to problem characteristics
    //
    // 7. If you implemented extensions, what did you discover?
    //    Think about: Multiple algorithms, stability, OOP approach
    //
    // 8. How would you explain your Lösung to another student?
    //    Think about: Key decisions, rationale, lessons learned
    //
    // ======================================================================
}
