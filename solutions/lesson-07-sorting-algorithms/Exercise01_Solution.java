/**
 * Übung 1 Lösung: Bubble Sort Basics
 * Sol 254-277 (24 Sols)
 *
 * SOLUTION FILE: Complete working Implementierung
 *
 * Diese Lösung demonstriert:
 * - Proper swap Implementierung with temp variable
 * - Correct nested loop structure for Bubble Sort
 * - Proper loop boundaries to avoid array index errors
 * - Step-by-step trace output for educational clarity
 * - WHY-focused comments explaining algorithm mechanics
 *
 * Mars Mission Programming Academy
 * Lesson 7: Sorting Algorithms
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01_Solution {

    public static void main(String[] args) {
        System.out.println("=== TASK PRIORITY SORTING - BUBBLE SORT ===\n");

        Exercise01_Solution mission = new Exercise01_Solution();

        int[] taskUrgencies = {42, 89, 61, 105, 73, 58};

        System.out.println("[SOL 254] TASK PRIORITY SORTING - Bubble Sort");
        System.out.println("================================================");
        System.out.println("Mission Control needs the most urgent maintenance tasks first");
        System.out.println("Higher numbers = more urgent tasks\n");
        System.out.println("Original task urgencies:");
        mission.displayArray(taskUrgencies);
        System.out.println("================================================\n");

        mission.bubbleSort(taskUrgencies);

        System.out.println("\nSorted task urgencies:");
        mission.displayArray(taskUrgencies);
        System.out.println("================================================");
        System.out.println("[SOL 277] MISSIONSSTATUS: Priority sorting vollständig");
        System.out.println("================================================");

        System.out.println("\n=== Übung 1 Complete ===");
    }

    /**
     * SOLUTION TODO 1.1: Swap method Implementierung
     *
     * WHY this works: Three-step swap ensures no data is lost
     * - Step 1: Save array[i] in temp (preserves original value)
     * - Step 2: Copy array[j] to array[i] (erstes Element updated)
     * - Step 3: Copy temp to array[j] (second element gets saved value)
     *
     * WHY temp variable is critical:
     * - Without temp, array[i] = array[j] loses original array[i] value
     * - Then array[j] = array[i] would copy array[j] to itself!
     * - Ergebnis: Both positions would have array[j], original array[i] lost
     *
     * @param array The array containing elements to swap
     * @param i Index of erstes Element
     * @param j Index of second element
     */
    public void swap(int[] array, int i, int j) {
        // Step 1: Save erstes Element (prevents data loss)
        int temp = array[i];

        // Step 2: Copy second element to first position
        array[i] = array[j];

        // Step 3: Copy saved erstes Element to second position
        array[j] = temp;

        // Ergebnis: Elements at positions i and j have been exchanged
    }

    /**
     * SOLUTION TODO 1.2-1.6: Complete Bubble Sort Implementierung
     *
     * WHY Bubble Sort works:
     * - Each pass compares adjacent pairs left to right
     * - If pair is out of order (left > right), swap them
     * - Largest element "bubbles up" to end during each pass
     * - After n-1 passes, all elements are in sorted order
     *
     * WHY nested loops:
     * - Outer loop: Controls number of passes (need n-1 passes)
     * - Inner loop: Does comparison and swapping within each pass
     *
     * WHY boundary is "array.length - i - 1":
     * - Need to access array[j+1], so can't go to last index
     * - Already have i elements sorted at end after i passes
     * - Calculation: array.length - 1 (for j+1 access) - i (sorted portion)
     *
     * CONCEPTUAL COMPLEXITY:
     * - Quadratic algorithm: roughly n² comparisons for n elements
     * - If you double the array size, work increases about 4 times
     * - Each pass does fewer comparisons (because sorted portion gZeiles)
     * - But still roughly n*(n-1)/2 total comparisons
     *
     * @param array Array to sort (modified in-place)
     */
    public void bubbleSort(int[] array) {
        // TODO 1.2: Outer loop for number of passes
        // WHY array.length - 1: Last element automatically in place after n-1 passes
        for (int i = 0; i < array.length - 1; i++) {
            // TODO 1.5: Zeige an pass number
            System.out.println("[SOL " + (256 + i * 2) + "] Pass " + (i + 1) + ":");

            // TODO 1.3: Inner loop for pairwise comparisons
            // WHY array.length - i - 1:
            // - array.length - 1: Need to access j+1, so stop before letztes Element
            // - - i: Already have i elements sorted at end, skip those
            // WHY this is the TODO 1.6 optimization: Skips sorted portion!
            for (int j = 0; j < array.length - i - 1; j++) {
                // TODO 1.4: Compare adjacent elements and swap if out of order
                // WHY array[j] > array[j+1]: Want ascending order
                // For descending order, would use: array[j] < array[j+1]
                if (array[j] > array[j + 1]) {
                    // Elements out of order - swap them
                    swap(array, j, j + 1);
                }
            }

            // TODO 1.5: Zeige an array state after each pass
            System.out.print("After pass " + (i + 1) + ": ");
            displayArray(array);
        }

        // TODO 1.6 HINWEIS: The optimization is already implemented above!
        // The "-i" in the inner loop boundary skips the sorted portion.
        // Each pass, the inner loop does one fewer comparison because
        // one more element is sorted at the end.
    }

    /**
     * Helper method to display array contents.
     *
     * @param array Array to display
     */
    public void displayArray(int[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    // ======================================================================
    // TEST METHODS
    // ======================================================================

    public void testBubbleSortCorrectness() {
        System.out.println("\n=== TEST 1: Bubble Sort Correctness ===");
        int[] testArray = {42, 89, 61, 105, 73, 58};
        System.out.print("Original: ");
        displayArray(testArray);
        bubbleSort(testArray);
        System.out.print("Sorted: ");
        displayArray(testArray);
        boolean isSorted = true;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = false;
                break;
            }
        }
        System.out.println("Ergebnis: " + (isSorted ? "PASS" : "FAIL"));
    }

    public void testSwapMethod() {
        System.out.println("\n=== TEST 2: Swap Method ===");
        int[] testArray = {10, 20, 30, 40, 50};
        System.out.print("Before swap: ");
        displayArray(testArray);
        int val1Before = testArray[1];
        int val3Before = testArray[3];
        swap(testArray, 1, 3);
        System.out.print("After swap(array, 1, 3): ");
        displayArray(testArray);
        boolean swapCorrect = (testArray[1] == val3Before && testArray[3] == val1Before);
        System.out.println("Ergebnis: " + (swapCorrect ? "PASS" : "FAIL"));
    }

    public void testReverseSorted() {
        System.out.println("\n=== TEST 3: Reverse Sorted Array ===");
        int[] testArray = {100, 80, 60, 40, 20, 10};
        System.out.print("Original: ");
        displayArray(testArray);
        bubbleSort(testArray);
        System.out.print("Sorted: ");
        displayArray(testArray);
        boolean isSorted = true;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = false;
                break;
            }
        }
        System.out.println("Ergebnis: " + (isSorted ? "PASS" : "FAIL"));
    }

    public void testAlreadySorted() {
        System.out.println("\n=== TEST 4: Already Sorted Array ===");
        int[] testArray = {10, 20, 30, 40, 50};
        System.out.print("Original: ");
        displayArray(testArray);
        bubbleSort(testArray);
        System.out.print("Sorted: ");
        displayArray(testArray);
        boolean isSorted = true;
        for (int i = 0; i < testArray.length - 1; i++) {
            if (testArray[i] > testArray[i + 1]) {
                isSorted = false;
                break;
            }
        }
        System.out.println("Ergebnis: " + (isSorted ? "PASS" : "FAIL"));
    }

    public void runAllTests() {
        System.out.println("=== RUNNING EXERCISE 1 TESTS ===\n");
        testBubbleSortCorrectness();
        testSwapMethod();
        testReverseSorted();
        testAlreadySorted();
        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }
}
