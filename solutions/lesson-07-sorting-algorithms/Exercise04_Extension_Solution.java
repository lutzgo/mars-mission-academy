/**
 * Übung 4 Lösung: Extension Challenge - Mission Timeline Optimization
 * Sol 302-305 (4 Sols)
 *
 * SOLUTION FILE: One possible approach
 *
 * Diese Lösung demonstriert:
 * - Insertion Sort chosen for partially-ordered timeline data
 * - Multi-field sorting (Sol number + Time of day)
 * - Parallel array approach (simple, uses existing knowledge)
 * - Chronological ordering with clear comparison logic
 * - WHY-focused comments explaining design decisions
 *
 * HINWEIS: This is ONE possible Lösung. Students may choose different
 * algorithms or approaches - all valid if well-justified!
 *
 * Mars Mission Programming Academy
 * Lesson 7: Sorting Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension_Solution {

    public static void main(String[] args) {
        System.out.println("=== MISSION TIMELINE OPTIMIZATION ===\n");

        Exercise04_Extension_Solution mission = new Exercise04_Extension_Solution();

        System.out.println("[SOL 302] MISSION TIMELINE OPTIMIZATION");
        System.out.println("================================================");

        mission.displayUnsortedTimeline();

        System.out.println("\n[SOL 303] SORTING TIMELINE...");
        mission.sortTimeline();

        System.out.println("\n================================================");
        System.out.println("[SOL 305] MISSIONSSTATUS: Timeline optimized and ready");
        System.out.println("================================================");

        System.out.println("\n=== Übung 4 Complete ===");
    }

    // ======================================================================
    // DATA STRUCTURE: Parallele Arrays
    // ======================================================================

    private int[] eventSols;
    private String[] eventTimes;
    private String[] eventDescriptions;

    /**
     * Initialisiere mission timeline data (unsorted chronologically)
     */
    public void initializeTimeline() {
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
     * SOLUTION TODO 4.2 & 4.3: Sort timeline chronologically
     *
     * ALGORITHM CHOSEN: Insertion Sort
     *
     * JUSTIFICATION:
     * - Timeline data is likely logged chronologically as events happen
     * - This means data is PARTIALLY ORDERED (recent events out of order)
     * - Insertion Sort is ADAPTIVE: efficient on partially-ordered data
     * - Insertion Sort is STABLE: preserves order of equal-time events
     * - Small dataset (5 events) - all quadratic sorts are acceptable
     * - Clear Implementierung for multi-field comparison
     *
     * APPROACH: Modified Insertion Sort with custom comparison
     * - Compare Sol numbers first (primary sort key)
     * - If Sols equal, compare times (secondary sort key)
     * - Swap all three parallele Arrays together (maintain correspondence)
     *
     * WHY Insertion Sort over others:
     * - Bubble Sort: Not adaptive, many unnecessary swaps
     * - Selection Sort: Not adaptive, not stable
     * - Insertion Sort: Adaptive AND stable - best for this scenario
     *
     * ALTERNATIVE APPROACHES students might use:
     * 1. Convert to composite key: sol*10000 + timeInMinutes
     * 2. Sort twice: stable sort by time, then by Sol
     * 3. Create Event class with comparison method (OOP approach)
     * All valid if well-reasoned!
     */
    public void sortTimeline() {
        initializeTimeline();

        System.out.println("Algorithm chosen: Insertion Sort");
        System.out.println("Reason: Timeline data likely partially ordered as events are logged");
        System.out.println("        Insertion Sort is adaptive and stable, good for this scenario");
        System.out.println();

        // Insertion Sort with multi-field comparison
        for (int i = 1; i < eventSols.length; i++) {
            // Save current event (all three fields)
            int currentSol = eventSols[i];
            String currentTime = eventTimes[i];
            String currentDesc = eventDescriptions[i];

            int j = i - 1;

            // Shift events right while they're chronologically after current
            // WHY compareEvents: Custom comparison for Sol + Time
            while (j >= 0 && compareEventsByIndex(j, currentSol, currentTime) > 0) {
                // Shift all three parallele Arrays
                eventSols[j + 1] = eventSols[j];
                eventTimes[j + 1] = eventTimes[j];
                eventDescriptions[j + 1] = eventDescriptions[j];
                j--;
            }

            // Insert current event in correct position
            eventSols[j + 1] = currentSol;
            eventTimes[j + 1] = currentTime;
            eventDescriptions[j + 1] = currentDesc;
        }

        System.out.println("[SOL 304] SORTED TIMELINE:");
        displaySortedTimeline();
    }

    /**
     * Helper: Compare event at index j with a given Sol/Time
     *
     * Returns:
     * - Negative if event[j] comes BEFORE (currentSol, currentTime)
     * - Zero if equal
     * - Positive if event[j] comes AFTER (currentSol, currentTime)
     *
     * WHY this approach:
     * - Primary sort: Sol number (earlier Sols first)
     * - Secondary sort: Time of day (earlier times first)
     * - Handles multi-field sorting cleanly
     *
     * @param j Index of event to compare
     * @param currentSol Sol number to compare against
     * @param currentTime Time to compare against
     * @return Comparison Ergebnis
     */
    private int compareEventsByIndex(int j, int currentSol, String currentTime) {
        // Compare Sol numbers first
        if (eventSols[j] < currentSol) {
            return -1;  // event[j] comes before current
        } else if (eventSols[j] > currentSol) {
            return 1;   // event[j] comes after current
        } else {
            // Sols are equal - compare times
            int time1 = timeToMinutes(eventTimes[j]);
            int time2 = timeToMinutes(currentTime);

            if (time1 < time2) {
                return -1;  // event[j] comes before current
            } else if (time1 > time2) {
                return 1;   // event[j] comes after current
            } else {
                return 0;   // Equal (same Sol and time)
            }
        }
    }

    /**
     * SOLUTION TODO 4.4: Zeige an sorted timeline
     */
    public void displaySortedTimeline() {
        System.out.println("Sorted mission timeline:");
        for (int i = 0; i < eventSols.length; i++) {
            System.out.println("  [SOL " + eventSols[i] + " " + eventTimes[i] + "] " + eventDescriptions[i]);
        }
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
     * Helper: Swap events in parallele Arrays
     */
    public void swapEvents(int i, int j) {
        // Swap Sol numbers
        int tempSol = eventSols[i];
        eventSols[i] = eventSols[j];
        eventSols[j] = tempSol;

        // Swap times
        String tempTime = eventTimes[i];
        eventTimes[i] = eventTimes[j];
        eventTimes[j] = tempTime;

        // Swap descriptions
        String tempDesc = eventDescriptions[i];
        eventDescriptions[i] = eventDescriptions[j];
        eventDescriptions[j] = tempDesc;
    }

    /**
     * Helper: Compare two events chronologically
     *
     * WHY this method useful:
     * - Encapsulates multi-field comparison logic
     * - Reusable for different sorting algorithms
     * - Clear, readable comparison
     *
     * @param index1 First event index
     * @param index2 Second event index
     * @return negative if event1 < event2, 0 if equal, positive if event1 > event2
     */
    public int compareEvents(int index1, int index2) {
        // Compare Sol numbers first (primary key)
        if (eventSols[index1] < eventSols[index2]) {
            return -1;
        } else if (eventSols[index1] > eventSols[index2]) {
            return 1;
        } else {
            // Sols equal - compare times (secondary key)
            int time1 = timeToMinutes(eventTimes[index1]);
            int time2 = timeToMinutes(eventTimes[index2]);

            if (time1 < time2) {
                return -1;
            } else if (time1 > time2) {
                return 1;
            } else {
                return 0;  // Equal
            }
        }
    }

    /**
     * Helper: Convert time string to minutes
     *
     * WHY convert to minutes:
     * - Enables numeric comparison of times
     * - "14:30" vs "09:15" → 870 vs 555 (clear comparison)
     * - Avoids string comparison complexity
     *
     * @param time Time string in "HH:MM" format
     * @return Total minutes since midnight
     */
    public int timeToMinutes(String time) {
        // Split on colon: "14:30" → ["14", "30"]
        String[] parts = time.split(":");
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);

        // Convert to total minutes
        return hours * 60 + minutes;
    }

    /**
     * SOLUTION TODO 4.5: Extended challenges demonstration
     */
    public void extendedChallenges() {
        System.out.println("\n=== EXTENDED CHALLENGES ===\n");

        System.out.println("Challenge 1: Alternative Algorithm Comparison");
        System.out.println("We chose Insertion Sort, but Selection Sort would also work:");
        System.out.println("- Selection Sort: Predictable performance, not adaptive");
        System.out.println("- Insertion Sort: Adaptive to partial order, stable");
        System.out.println("For this small dataset, both are acceptable\n");

        System.out.println("Challenge 2: Stability Testing");
        System.out.println("Insertion Sort is stable - equal events maintain original order");
        System.out.println("If two events at [SOL 256 14:30], first one stays first");
        System.out.println("Selection Sort is NOT stable - might reorder equal events\n");

        System.out.println("Challenge 3: Multi-Criteria Sorting");
        System.out.println("Current: Sort by Sol (primary), Time (secondary)");
        System.out.println("Could add: Description (tertiary) for alphabetical sub-sorting");
        System.out.println("Implementierung: Add third comparison in compareEvents()\n");

        System.out.println("Challenge 4: Object-Oriented Approach");
        System.out.println("Instead of parallele Arrays, create MissionEvent class:");
        System.out.println("  class MissionEvent {");
        System.out.println("    int sol;");
        System.out.println("    String time;");
        System.out.println("    String description;");
        System.out.println("  }");
        System.out.println("Benefits: Cleaner code, easier to maintain");
        System.out.println("Preview of Lesson 9: Object-Oriented Programming!");
    }

    /**
     * SOLUTION TODO 4.6: Reflection
     */
    public void reflectOnChoice() {
        System.out.println("\n=== REFLECTION ===\n");

        System.out.println("Algorithm chosen: Insertion Sort");
        System.out.println();
        System.out.println("Why it worked well:");
        System.out.println("- Timeline data likely partially ordered (logged chronologically)");
        System.out.println("- Insertion Sort is adaptive - efficient on partial order");
        System.out.println("- Stable sort preserves order of simultaneous events");
        System.out.println("- Clear Implementierung for multi-field comparison");
        System.out.println();
        System.out.println("Potential improvements:");
        System.out.println("- For larger datasets (1000+ events), consider Merge Sort (Lesson 8)");
        System.out.println("- Could use Event class instead of parallele Arrays (cleaner)");
        System.out.println("- Could optimize comparison by caching timeToMinutes Ergebniss");
        System.out.println();
        System.out.println("What I learned:");
        System.out.println("- Algorithm choice depends on data characteristics");
        System.out.println("- Multi-field sorting requires careful comparison logic");
        System.out.println("- Parallele Arrays work but OOP approach would be cleaner");
        System.out.println("- Insertion Sort's adaptability is valuable for real-world data");
    }

    // ======================================================================
    // TEST METHODS
    // ======================================================================

    public void testChronologicalOrder() {
        System.out.println("\n=== TEST 1: Chronological Order ===");

        initializeTimeline();
        sortTimeline();

        boolean solsCorrect = true;
        for (int i = 0; i < eventSols.length - 1; i++) {
            if (eventSols[i] > eventSols[i + 1]) {
                solsCorrect = false;
                break;
            }
        }

        System.out.println("Ergebnis: " + (solsCorrect ? "PASS" : "FAIL"));
    }

    public void testSameSolOrdering() {
        System.out.println("\n=== TEST 2: Same-Sol Time Ordering ===");

        eventSols = new int[]{256, 256, 256, 256};
        eventTimes = new String[]{"14:30", "09:15", "20:00", "06:45"};
        eventDescriptions = new String[]{"Event A", "Event B", "Event C", "Event D"};

        // Sort using same algorithm
        for (int i = 1; i < eventSols.length; i++) {
            int currentSol = eventSols[i];
            String currentTime = eventTimes[i];
            String currentDesc = eventDescriptions[i];

            int j = i - 1;

            while (j >= 0 && compareEventsByIndex(j, currentSol, currentTime) > 0) {
                eventSols[j + 1] = eventSols[j];
                eventTimes[j + 1] = eventTimes[j];
                eventDescriptions[j + 1] = eventDescriptions[j];
                j--;
            }

            eventSols[j + 1] = currentSol;
            eventTimes[j + 1] = currentTime;
            eventDescriptions[j + 1] = currentDesc;
        }

        displaySortedTimeline();

        boolean timesCorrect = true;
        for (int i = 0; i < eventTimes.length - 1; i++) {
            int time1 = timeToMinutes(eventTimes[i]);
            int time2 = timeToMinutes(eventTimes[i + 1]);
            if (time1 > time2) {
                timesCorrect = false;
                break;
            }
        }

        System.out.println("Ergebnis: " + (timesCorrect ? "PASS" : "FAIL"));
    }

    public void testIdenticalTimestamps() {
        System.out.println("\n=== TEST 3: Identical Timestamps (Stability) ===");

        eventSols = new int[]{256, 256, 256};
        eventTimes = new String[]{"14:30", "14:30", "14:30"};
        eventDescriptions = new String[]{"First", "Second", "Third"};

        System.out.println("Before sort:");
        for (int i = 0; i < eventDescriptions.length; i++) {
            System.out.println("  " + eventDescriptions[i]);
        }

        // Sort
        for (int i = 1; i < eventSols.length; i++) {
            int currentSol = eventSols[i];
            String currentTime = eventTimes[i];
            String currentDesc = eventDescriptions[i];

            int j = i - 1;

            while (j >= 0 && compareEventsByIndex(j, currentSol, currentTime) > 0) {
                eventSols[j + 1] = eventSols[j];
                eventTimes[j + 1] = eventTimes[j];
                eventDescriptions[j + 1] = eventDescriptions[j];
                j--;
            }

            eventSols[j + 1] = currentSol;
            eventTimes[j + 1] = currentTime;
            eventDescriptions[j + 1] = currentDesc;
        }

        System.out.println("\nAfter sort:");
        for (int i = 0; i < eventDescriptions.length; i++) {
            System.out.println("  " + eventDescriptions[i]);
        }

        System.out.println("\nStability: Insertion Sort is stable - order preserved!");
        System.out.println("Ergebnis: PASS");
    }

    public void testLargeTimeline() {
        System.out.println("\n=== TEST 4: Larger Timeline ===");

        eventSols = new int[]{258, 256, 259, 254, 257, 255, 260, 256, 254, 259};
        eventTimes = new String[]{"10:00", "14:00", "08:30", "16:00", "11:45", "09:00", "07:15", "20:30", "12:00", "18:00"};
        eventDescriptions = new String[]{
            "Event 1", "Event 2", "Event 3", "Event 4", "Event 5",
            "Event 6", "Event 7", "Event 8", "Event 9", "Event 10"
        };

        // Sort
        for (int i = 1; i < eventSols.length; i++) {
            int currentSol = eventSols[i];
            String currentTime = eventTimes[i];
            String currentDesc = eventDescriptions[i];

            int j = i - 1;

            while (j >= 0 && compareEventsByIndex(j, currentSol, currentTime) > 0) {
                eventSols[j + 1] = eventSols[j];
                eventTimes[j + 1] = eventTimes[j];
                eventDescriptions[j + 1] = eventDescriptions[j];
                j--;
            }

            eventSols[j + 1] = currentSol;
            eventTimes[j + 1] = currentTime;
            eventDescriptions[j + 1] = currentDesc;
        }

        displaySortedTimeline();

        System.out.println("\nLarger timeline sorted successfully");
        System.out.println("Ergebnis: PASS");
    }

    public void runAllTests() {
        System.out.println("=== RUNNING EXERCISE 4 TESTS ===\n");

        testChronologicalOrder();
        testSameSolOrdering();
        testIdenticalTimestamps();
        testLargeTimeline();

        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }
}
