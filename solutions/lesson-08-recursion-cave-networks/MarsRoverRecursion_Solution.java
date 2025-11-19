import java.util.ArrayList;
import java.util.List;

/**
 * Mars Rover Recursion - Comprehensive Lösung Reference
 * Sol 306-358 (52 Sols vollständig)
 *
 * This file kombiniert ALL recursive patterns from Lesson 8:
 * - Basic recursion (factorial, Fibonacci)
 * - Recursive traversal (depth-first cave exploration)
 * - Merge Sort (divide-and-conquer sorting)
 * - Quick Sort (pivot-based partitioning)
 *
 * PURPOSE: Master reference showing all techniques integrated together
 * NOT intended for student modification - reference only!
 *
 * Mars Mission Programming Academy
 * Lesson 8: Recursion (Cave Networks)
 *
 * @author Mars Mission Programming Academy
 * @version 1.0 - COMPREHENSIVE SOLUTION
 */
public class MarsRoverRecursion_Lösung {

    // Tracking variables for visualizations
    private static int callDepth = 0;
    private int maxDepthReached = 0;
    private int visualizationDepth = 0;
    private String pivotStrategy = "MIDDLE";

    public static void main(String[] args) {
        System.out.println("======================================================");
        System.out.println("  MARS ROVER RECURSION - Comprehensive Demonstration");
        System.out.println("  Sol 306-358: All Recursive Algorithms Mastered");
        System.out.println("======================================================\n");

        MarsRoverRecursion_Lösung mission = new MarsRoverRecursion_Lösung();

        // Demonstrate all four exercise areas
        mission.demonstrateBasicRecursion();
        mission.demonstrateRecursiveTraversal();
        mission.demonstrateMergeSort();
        mission.demonstrateQuickSort();
        mission.demonstrateComparison();

        System.out.println("\n======================================================");
        System.out.println("  [SOL 358] MISSION COMPLETE");
        System.out.println("  All recursive algorithms mastered!");
        System.out.println("======================================================");
    }

    // ======================================================================
    // ABSCHNITT 1: BASIC RECURSION (Übung 1)
    // ======================================================================

    /**
     * Demonstriert basic recursive patterns: factorial and Fibonacci
     */
    public void demonstrateBasicRecursion() {
        System.out.println("========================================");
        System.out.println("ABSCHNITT 1: BASIC RECURSION");
        System.out.println("========================================\n");

        System.out.println("[SOL 306-327] Basic Recursion Fundamentals");
        System.out.println("-------------------------------------------");

        // Factorial demonstration
        System.out.println("\n1. FACTORIAL (Single recursive call):");
        System.out.println("Berechne 5! (5 factorial)...");
        callDepth = 0;
        int factErgebnis = factorial(5);
        System.out.println("\nErgebnis: 5! = " + factErgebnis);

        // Fibonacci demonstration
        System.out.println("\n2. FIBONACCI (Multiple recursive calls):");
        System.out.println("Berechne Fibonacci sequence positions 0-7...");
        System.out.print("Sequence: ");
        for (int i = 0; i <= 7; i++) {
            System.out.print(fibonacci(i));
            if (i < 7) System.out.print(", ");
        }
        System.out.println();

        System.out.println("\nKEY INSIGHTS:");
        System.out.println("- Factorial: Linear recursion (one call per level)");
        System.out.println("- Fibonacci: Tree recursion (two calls per level)");
        System.out.println("- fibonacci(7) makes 41 function calls!");
        System.out.println("- Base cases prevent infinite recursion");
    }

    /**
     * Factorial with visualization (single recursive call pattern)
     */
    public int factorial(int depth) {
        displayCallStack("factorial(" + depth + ")", callDepth, "DESCENDING");
        callDepth++;

        if (depth <= 1) {
            callDepth--;
            displayCallStack("factorial(" + depth + ")", callDepth, "BASE_CASE");
            return 1;
        }

        int Ergebnis = depth * factorial(depth - 1);
        callDepth--;
        displayCallStack("factorial(" + depth + ") = " + Ergebnis, callDepth, "RETURNING");
        return Ergebnis;
    }

    /**
     * Fibonacci (multiple recursive calls pattern)
     */
    public int fibonacci(int position) {
        if (position == 0) return 0;
        if (position == 1) return 1;
        return fibonacci(position - 1) + fibonacci(position - 2);
    }

    /**
     * Helper for call stack visualization
     */
    public void displayCallStack(String methodName, int level, String phase) {
        String indent = "  ".repeat(Math.max(0, level));

        if (phase.equals("DESCENDING")) {
            System.out.println(indent + "→ " + methodName);
        } else if (phase.equals("BASE_CASE")) {
            System.out.println(indent + "  ■ BASE CASE: " + methodName);
        } else if (phase.equals("RETURNING")) {
            System.out.println(indent + "← " + methodName);
        }
    }

    // ======================================================================
    // ABSCHNITT 2: RECURSIVE TRAVERSAL (Übung 2)
    // ======================================================================

    /**
     * CaveNode data structure for tree/graph traversal
     */
    public static class CaveNode {
        private String chamberName;
        private List<CaveNode> branches;

        public CaveNode(String name) {
            this.chamberName = name;
            this.branches = new ArrayList<>();
        }

        public void addBranch(CaveNode branch) {
            this.branches.add(branch);
        }

        public String getName() {
            return chamberName;
        }

        public List<CaveNode> getBranches() {
            return branches;
        }

        public boolean isDeadEnd() {
            return branches.isEmpty();
        }
    }

    /**
     * Demonstriert depth-first traversal and common recursion pitfalls
     */
    public void demonstrateRecursiveTraversal() {
        System.out.println("\n========================================");
        System.out.println("ABSCHNITT 2: RECURSIVE TRAVERSAL");
        System.out.println("========================================\n");

        System.out.println("[SOL 328-341] Depth-First Cave Exploration");
        System.out.println("-------------------------------------------");

        // Build sample cave network
        CaveNode root = buildSampleCave();

        System.out.println("\nExploring cave network with depth-first traversal:");
        List<String> visited = new ArrayList<>();
        maxDepthReached = 0;
        exploreCave(root, 0, visited);

        System.out.println("\nExploration Ergebniss:");
        System.out.println("- Chambers visited: " + visited);
        System.out.println("- Maximum depth: " + maxDepthReached);
        System.out.println("- Total chambers: " + visited.size());

        System.out.println("\nKEY INSIGHTS:");
        System.out.println("- Depth-first explores one branch completely before next");
        System.out.println("- Call stack naturally handles backtracking");
        System.out.println("- State (visited list) accumulated across all calls");
        System.out.println("- Base case: dead-end chamber (no branches)");
    }

    /**
     * Depth-first cave exploration
     */
    public void exploreCave(CaveNode chamber, int depth, List<String> visited) {
        String indent = "  ".repeat(depth);
        System.out.println(indent + "→ Entering " + chamber.getName() + " (depth " + depth + ")");

        visited.add(chamber.getName());

        if (depth > maxDepthReached) {
            maxDepthReached = depth;
        }

        if (chamber.isDeadEnd()) {
            System.out.println(indent + "  ■ Dead-end reached");
            System.out.println(indent + "← Ascending from " + chamber.getName());
            return;
        }

        for (CaveNode branch : chamber.getBranches()) {
            exploreCave(branch, depth + 1, visited);
        }

        System.out.println(indent + "← Ascending from " + chamber.getName());
    }

    /**
     * Build sample cave network for testing
     */
    private CaveNode buildSampleCave() {
        CaveNode alpha = new CaveNode("Alpha");
        CaveNode beta = new CaveNode("Beta");
        CaveNode gamma = new CaveNode("Gamma");
        CaveNode delta = new CaveNode("Delta");
        CaveNode epsilon = new CaveNode("Epsilon");

        alpha.addBranch(beta);
        alpha.addBranch(epsilon);
        beta.addBranch(gamma);
        beta.addBranch(delta);

        return alpha;
    }

    // ======================================================================
    // ABSCHNITT 3: MERGE SORT (Übung 3)
    // ======================================================================

    /**
     * Demonstriert Merge Sort divide-and-conquer algorithm
     */
    public void demonstrateMergeSort() {
        System.out.println("\n========================================");
        System.out.println("ABSCHNITT 3: MERGE SORT");
        System.out.println("========================================\n");

        System.out.println("[SOL 342-351] Divide-and-Conquer Sorting");
        System.out.println("-------------------------------------------");

        int[] samples = {305, 102, 458, 201, 389, 156, 273, 412};

        System.out.println("\nOriginal mineral samples:");
        displayArray(samples);

        System.out.println("\nMerge Sort process (split and merge phases):");
        visualizationDepth = 0;
        mergeSort(samples, 0, samples.length - 1);

        System.out.println("\nSorted mineral samples:");
        displayArray(samples);

        // Demonstrate binary search integration
        System.out.println("\nIntegration: Binary search on sorted array");
        int target = 273;
        int index = binarySearch(samples, target);
        System.out.println("Suche for " + target + ": Found at index " + index);

        System.out.println("\nKEY INSIGHTS:");
        System.out.println("- Divide: Split array in half repeatedly (log n levels)");
        System.out.println("- Conquer: Sort each half recursively");
        System.out.println("- Combine: Merge two sorted halves (O(n) per level)");
        System.out.println("- Total: O(n log n) - much faster than O(n²) sorts!");
        System.out.println("- Guaranteed performance (always n log n)");
        System.out.println("- Stable sort (preserves order of equal elements)");
    }

    /**
     * Merge Sort Implementierung
     */
    public void mergeSort(int[] array, int left, int right) {
        if (left >= right) {
            return;
        }

        String indent = "  ".repeat(visualizationDepth);
        System.out.print(indent + "Split ");
        displaySubarray(array, left, right);
        visualizationDepth++;

        int mid = (left + right) / 2;
        mergeSort(array, left, mid);
        mergeSort(array, mid + 1, right);
        merge(array, left, mid, right);

        visualizationDepth--;
        System.out.print(indent + "Merged → ");
        displaySubarray(array, left, right);
    }

    /**
     * Merge helper (kombiniert two sorted subarrays)
     */
    private void merge(int[] array, int left, int mid, int right) {
        int leftSize = mid - left + 1;
        int rightSize = right - mid;

        int[] leftArray = new int[leftSize];
        int[] rightArray = new int[rightSize];

        for (int i = 0; i < leftSize; i++) {
            leftArray[i] = array[left + i];
        }
        for (int j = 0; j < rightSize; j++) {
            rightArray[j] = array[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;

        while (i < leftSize && j < rightSize) {
            if (leftArray[i] <= rightArray[j]) {
                array[k++] = leftArray[i++];
            } else {
                array[k++] = rightArray[j++];
            }
        }

        while (i < leftSize) {
            array[k++] = leftArray[i++];
        }

        while (j < rightSize) {
            array[k++] = rightArray[j++];
        }
    }

    /**
     * Binary search (recursive) - integrates with sorted data
     */
    public int binarySearch(int[] array, int target) {
        return binarySearchHelper(array, target, 0, array.length - 1);
    }

    private int binarySearchHelper(int[] array, int target, int left, int right) {
        if (left > right) return -1;

        int mid = (left + right) / 2;

        if (array[mid] == target) return mid;

        if (target < array[mid]) {
            return binarySearchHelper(array, target, left, mid - 1);
        } else {
            return binarySearchHelper(array, target, mid + 1, right);
        }
    }

    // ======================================================================
    // ABSCHNITT 4: QUICK SORT (Übung 4)
    // ======================================================================

    /**
     * Demonstriert Quick Sort pivot-based partitioning
     */
    public void demonstrateQuickSort() {
        System.out.println("\n========================================");
        System.out.println("ABSCHNITT 4: QUICK SORT");
        System.out.println("========================================\n");

        System.out.println("[SOL 352-358] Pivot-Based Partitioning");
        System.out.println("-------------------------------------------");

        int[] resources = {42, 89, 15, 73, 28, 91, 55, 34, 67};

        System.out.println("\nOriginal resource priorities:");
        displayArray(resources);

        System.out.println("\nPivot strategy: " + pivotStrategy);
        System.out.println("Quick Sort process (partition and recurse):");

        quickSort(resources, 0, resources.length - 1);

        System.out.println("\nSorted resource priorities:");
        displayArray(resources);

        System.out.println("\nKEY INSIGHTS:");
        System.out.println("- Partition: Rearrange around pivot (≤ pivot left, > pivot right)");
        System.out.println("- Pivot ends up in final sorted position");
        System.out.println("- Recursively sort left and right partitions");
        System.out.println("- Average O(n log n), worst O(n²) with bad pivot");
        System.out.println("- In-place (no extra arrays needed)");
        System.out.println("- Not stable (may rearrange equal elements)");
    }

    /**
     * Quick Sort Implementierung
     */
    public void quickSort(int[] array, int low, int high) {
        if (low >= high) {
            return;
        }

        int pivotIndex = partition(array, low, high);
        quickSort(array, low, pivotIndex - 1);
        quickSort(array, pivotIndex + 1, high);
    }

    /**
     * Partition helper (Lomuto scheme)
     */
    private int partition(int[] array, int low, int high) {
        int pivotIndex = choosePivotIndex(low, high);
        swap(array, pivotIndex, high);
        int pivot = array[high];

        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;
                swap(array, i, j);
            }
        }

        i++;
        swap(array, i, high);
        return i;
    }

    /**
     * Pivot selection based on strategy
     */
    private int choosePivotIndex(int low, int high) {
        switch (pivotStrategy) {
            case "FIRST": return low;
            case "LAST": return high;
            case "MIDDLE": return (low + high) / 2;
            case "RANDOM": return low + (int)(Math.random() * (high - low + 1));
            default: return (low + high) / 2;
        }
    }

    /**
     * Swap helper
     */
    private void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    // ======================================================================
    // ABSCHNITT 5: ALGORITHM COMPARISON
    // ======================================================================

    /**
     * Comprehensive comparison of all algorithms learned
     */
    public void demonstrateComparison() {
        System.out.println("\n========================================");
        System.out.println("ABSCHNITT 5: ALGORITHM COMPARISON");
        System.out.println("========================================\n");

        System.out.println("SORTING ALGORITHMS COMPARISON");
        System.out.println("-------------------------------------------\n");

        System.out.println("ITERATIVE SORTS (Lesson 7):");
        System.out.println("┌──────────────┬──────────┬────────────┬──────────┐");
        System.out.println("│ Algorithm    │ Time     │ Space      │ Stable   │");
        System.out.println("├──────────────┼──────────┼────────────┼──────────┤");
        System.out.println("│ Bubble       │ O(n²)    │ O(1)       │ Yes      │");
        System.out.println("│ Selection    │ O(n²)    │ O(1)       │ No       │");
        System.out.println("│ Insertion    │ O(n²)    │ O(1)       │ Yes      │");
        System.out.println("└──────────────┴──────────┴────────────┴──────────┘");

        System.out.println("\nRECURSIVE SORTS (Lesson 8):");
        System.out.println("┌──────────────┬──────────┬────────────┬──────────┐");
        System.out.println("│ Algorithm    │ Time     │ Space      │ Stable   │");
        System.out.println("├──────────────┼──────────┼────────────┼──────────┤");
        System.out.println("│ Merge Sort   │ O(n log n)│ O(n)      │ Yes      │");
        System.out.println("│ Quick Sort   │ O(n log n)│ O(log n)  │ No       │");
        System.out.println("│              │ avg      │ in-place   │          │");
        System.out.println("└──────────────┴──────────┴────────────┴──────────┘");

        System.out.println("\nEFFICIENCY COMPARISON:");
        System.out.println("-------------------------------------------");
        System.out.println("For 1,000 elements:");
        System.out.println("  - Iterative (n²):    ~1,000,000 operations");
        System.out.println("  - Recursive (n log n): ~10,000 operations");
        System.out.println("  - Speed improvement: ~100× faster!");

        System.out.println("\nFor 1,000,000 elements:");
        System.out.println("  - Iterative (n²):    ~1,000,000,000,000 (trillion!)");
        System.out.println("  - Recursive (n log n): ~20,000,000 (20 million)");
        System.out.println("  - Speed improvement: ~50,000× faster!");

        System.out.println("\nWHEN TO USE EACH:");
        System.out.println("-------------------------------------------");
        System.out.println("Bubble/Selection/Insertion:");
        System.out.println("  ✓ Teaching/learning (simple to understand)");
        System.out.println("  ✓ Very small arrays (<20 elements)");
        System.out.println("  ✓ Nearly-sorted data (Insertion Sort)");

        System.out.println("\nMerge Sort:");
        System.out.println("  ✓ Guaranteed O(n log n) performance needed");
        System.out.println("  ✓ Stable sorting required");
        System.out.println("  ✓ Sorting linked lists");
        System.out.println("  ✓ External sorting (huge files)");

        System.out.println("\nQuick Sort:");
        System.out.println("  ✓ In-place sorting needed (memory limited)");
        System.out.println("  ✓ Average-case performance acceptable");
        System.out.println("  ✓ Arrays (good cache locality)");
        System.out.println("  ✓ Production code (with good pivot strategy)");

        System.out.println("\nRECURSION PATTERNS SUMMARY:");
        System.out.println("-------------------------------------------");
        System.out.println("1. Basic Recursion: factorial, Fibonacci");
        System.out.println("   - Single vs multiple recursive calls");
        System.out.println("   - Understanding call stack and base cases");

        System.out.println("\n2. Recursive Traversal: depth-first exploration");
        System.out.println("   - Tree/graph traversal patterns");
        System.out.println("   - State management during recursion");

        System.out.println("\n3. Divide-and-Conquer: Merge Sort");
        System.out.println("   - Split, solve recursively, combine");
        System.out.println("   - Guaranteed O(n log n) performance");

        System.out.println("\n4. Partition-and-Recurse: Quick Sort");
        System.out.println("   - In-place partitioning around pivot");
        System.out.println("   - Average O(n log n), in-place sorting");
    }

    // ======================================================================
    // UTILITY METHODS
    // ======================================================================

    /**
     * Zeige an full array
     */
    public void displayArray(int[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    /**
     * Zeige an subarray
     */
    private void displaySubarray(int[] array, int left, int right) {
        System.out.print("[");
        for (int i = left; i <= right; i++) {
            System.out.print(array[i]);
            if (i < right) System.out.print(", ");
        }
        System.out.println("]");
    }

    // ======================================================================
    // TEST SUITE
    // ======================================================================

    /**
     * Comprehensive test suite for all recursive algorithms
     */
    public void runComprehensiveTests() {
        System.out.println("\n========================================");
        System.out.println("COMPREHENSIVE TEST SUITE");
        System.out.println("========================================\n");

        testBasicRecursion();
        testRecursiveTraversal();
        testMergeSort();
        testQuickSort();

        System.out.println("\n========================================");
        System.out.println("ALL TESTS COMPLETE");
        System.out.println("========================================");
    }

    private void testBasicRecursion() {
        System.out.println("Testing Basic Recursion...");
        assert factorial(0) == 1 : "factorial(0) fehlgeschlagen";
        assert factorial(1) == 1 : "factorial(1) fehlgeschlagen";
        assert factorial(5) == 120 : "factorial(5) fehlgeschlagen";
        assert fibonacci(0) == 0 : "fibonacci(0) fehlgeschlagen";
        assert fibonacci(1) == 1 : "fibonacci(1) fehlgeschlagen";
        assert fibonacci(7) == 13 : "fibonacci(7) fehlgeschlagen";
        System.out.println("✓ Basic recursion tests passed");
    }

    private void testRecursiveTraversal() {
        System.out.println("Testing Recursive Traversal...");
        CaveNode root = buildSampleCave();
        List<String> visited = new ArrayList<>();
        exploreCave(root, 0, visited);
        assert visited.size() == 5 : "Should visit 5 chambers";
        assert visited.contains("Alpha") : "Should visit Alpha";
        System.out.println("✓ Recursive traversal tests passed");
    }

    private void testMergeSort() {
        System.out.println("Testing Merge Sort...");
        int[] arr1 = {5, 2, 8, 1, 9};
        mergeSort(arr1, 0, arr1.length - 1);
        assert checkSorted(arr1) : "Array should be sorted";

        int[] arr2 = {1};
        mergeSort(arr2, 0, arr2.length - 1);
        assert checkSorted(arr2) : "Single element should be sorted";

        System.out.println("✓ Merge Sort tests passed");
    }

    private void testQuickSort() {
        System.out.println("Testing Quick Sort...");
        int[] arr1 = {5, 2, 8, 1, 9};
        quickSort(arr1, 0, arr1.length - 1);
        assert checkSorted(arr1) : "Array should be sorted";

        int[] arr2 = {42, 42, 42};
        quickSort(arr2, 0, arr2.length - 1);
        assert checkSorted(arr2) : "Duplicates should be handled";

        System.out.println("✓ Quick Sort tests passed");
    }

    private boolean checkSorted(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] > array[i + 1]) return falsch;
        }
        return wahr;
    }

    // ======================================================================
    // COMPREHENSIVE SOLUTION NOTES
    // ======================================================================
    //
    // Diese Datei demonstriert ALL major recursive patterns in one place:
    //
    // 1. BASIC RECURSION PATTERNS:
    //    - Linear recursion (factorial): One call per level
    //    - Tree recursion (Fibonacci): Multiple calls per level
    //    - Base cases: Critical for termination
    //    - Call stack visualization: Understanding execution flow
    //
    // 2. RECURSIVE TRAVERSAL:
    //    - Depth-first search pattern
    //    - State accumulation (visited list)
    //    - Backtracking handled by call stack
    //    - Applications: File systems, graphs, trees
    //
    // 3. DIVIDE-AND-CONQUER (Merge Sort):
    //    - Divide problem into subproblems
    //    - Solve recursively
    //    - Combine Lösungs
    //    - Time: O(n log n), Space: O(n)
    //    - Stable, predictable performance
    //
    // 4. PARTITION-AND-RECURSE (Quick Sort):
    //    - Partition around pivot
    //    - Recursively sort partitions
    //    - In-place algorithm
    //    - Time: O(n log n) average, O(n²) worst
    //    - Practical performance often beats Merge Sort
    //
    // KEY INSIGHTS ACROSS ALL PATTERNS:
    // ==================================
    //
    // Base Cases:
    //   - ALWAYS required to prevent infinite recursion
    //   - Define smallest solvable subproblem
    //   - Beispiel: array of 0-1 elements, empty tree, etc.
    //
    // Recursive Cases:
    //   - Must move toward base case
    //   - Parameters must change to make progress
    //   - Can have single or multiple recursive calls
    //
    // Call Stack:
    //   - Each call creates new stack frame
    //   - Frames pushed during descent, popped during ascent
    //   - LIFO (Last In, First Out) ordering
    //   - Depth limit: ~1000-10000 calls in Java
    //
    // State Management:
    //   - Local variables: Separate for each call
    //   - Parameters: Passed down through recursion
    //   - Gib zurück values: Combined as calls return
    //   - Accumulation: Pass collection through all calls
    //
    // Performance Considerations:
    //   - Recursion overhead: Function call costs
    //   - Stack space: Each call uses memory
    //   - Efficiency: Can be exponential (Fibonacci) or logarithmic (binary search)
    //   - Optimization: Memoization, tail recursion (future topics)
    //
    // When to Use Recursion:
    //   ✓ Problem naturally divides into subproblems
    //   ✓ Tree/graph traversal
    //   ✓ Divide-and-conquer algorithms
    //   ✓ Mathematical definitions (factorial, Fibonacci)
    //   ✓ Backtracking problems
    //
    // When to Use Iteration:
    //   ✓ Simple linear verarbeite
    //   ✓ Very deep recursion (stack overflow risk)
    //   ✓ Tail-recursive in languages without optimization
    //   ✓ Performance-critical with recursion overhead
    //
    // PROGRESSION TO FUTURE LESSONS:
    // ===============================
    //
    // Lesson 9 (OOP):
    //   - Recursive Methoden in object context
    //   - Recursion on object trees
    //   - Design patterns using recursion
    //
    // Lesson 10 (Data Structures):
    //   - Binary tree traversal (pre/in/post-order)
    //   - Graph algorithms (DFS, BFS)
    //   - Formal Big O notation Einführung
    //   - Advanced recursive data structures
    //
    // PRODUCTION CODE CONSIDERATIONS:
    // ================================
    //
    // Real-world sorting:
    //   - Java's Arrays.sort(): Dual-Pivot Quick Sort
    //   - Java's Collections.sort(): Tim Sort (Merge+Insertion)
    //   - C++ std::sort: Intro Sort (Quick+Heap+Insertion)
    //   - All use hybrid approaches for best performance
    //
    // Real-world recursion:
    //   - File system traversal
    //   - JSON/XML parsing
    //   - Compiler syntax trees
    //   - AI game trees (chess, Go)
    //   - Fractals and graphics
    //
    // MASTERY CHECKLIST:
    // ==================
    //
    // □ Can implement factorial and Fibonacci from scratch
    // □ Can trace recursive execution showing call stack
    // □ Can implement depth-first traversal
    // □ Can identify and fix all 7 common recursion pitfalls
    // □ Can implement Merge Sort from scratch
    // □ Can implement Quick Sort from scratch
    // □ Understands why divide-and-conquer is O(n log n)
    // □ Can integrate recursive sorting with binary search
    // □ Can compare Merge Sort vs Quick Sort appropriately
    // □ Can choose appropriate algorithm for given constraints
    //
    // ======================================================================
}
