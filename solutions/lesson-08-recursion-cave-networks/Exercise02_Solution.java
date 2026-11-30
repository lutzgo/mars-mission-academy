import java.util.ArrayList;
import java.util.List;

/**
 * Übung 2: Recursive Traversal and Cave Exploration - LÖSUNG
 * Sol 328-341 (14 Sols)
 *
 * Lernfokus:
 * - Depth-first exploration of branching structures
 * - Understanding recursive traversal patterns
 * - Managing state during recursive calls
 * - Recognizing when recursion terminates
 * - Seven common pitfalls with Beispiels and fixes
 *
 * Time Estimate: 60-75 Minuten
 * Scaffolding Level: Moderate (40% provided)
 *
 * Mars Mission Programming Academy
 * Lesson 8: Recursion (Cave Networks)
 *
 * @author Mars Mission Programming Academy
 * @version 1.0 - LÖSUNG
 */
public class Exercise02_Solution {

    // Track maximum depth reached during exploration
    private int maxDepthReached = 0;

    public static void main(String[] args) {
        System.out.println("[SOL 328] CAVE NETWORK EXPLORATION - Recursive Traversal");
        System.out.println("================================================");
        System.out.println("Starting from Entry Chamber Alpha...\n");

        Exercise02_Solution mission = new Exercise02_Solution();

        // Build a sample cave network
        CaveNode alpha = mission.buildSampleCaveNetwork();

        System.out.println("[SOL 330] Exploring branch network:");
        List<String> visited = new ArrayList<>();
        mission.exploreCave(alpha, 0, visited);

        System.out.println("\nChambers visited: " + visited);
        System.out.println("Maximum depth reached: " + mission.maxDepthReached + " chambers");

        System.out.println("\n[SOL 335] COMMON PITFALLS SECTION:");
        System.out.println("================================================");
        mission.demonstratePitfalls();

        System.out.println("\n================================================");
        System.out.println("[SOL 341] MISSIONSSTATUS: Cave traversal vollständig, pitfalls understood");
        System.out.println("================================================");

        System.out.println("\n=== Übung 2 Complete ===");
    }

    // ======================================================================
    // CAVE NODE DATA STRUCTURE (provided)
    // ======================================================================

    /**
     * Represents a chamber in the cave network.
     * Each chamber has a name, depth, and can connect to other chambers.
     */
    public static class CaveNode {
        private String chamberName;
        private List<CaveNode> branches;

        /**
         * Creates a new cave chamber.
         *
         * @param name Name of the chamber
         */
        public CaveNode(String name) {
            this.chamberName = name;
            this.branches = new ArrayList<>();
        }

        /**
         * Add a connecting chamber (branch) to this chamber.
         *
         * @param branch The chamber that connects to this one
         */
        public void addBranch(CaveNode branch) {
            this.branches.add(branch);
        }

        /**
         * Get the name of this chamber.
         *
         * @return Chamber name
         */
        public String getName() {
            return chamberName;
        }

        /**
         * Get all chambers connected to this one.
         *
         * @return List of connected chambers
         */
        public List<CaveNode> getBranches() {
            return branches;
        }

        /**
         * Check if this is a dead-end chamber (no branches).
         *
         * @return wahr if no branches exist
         */
        public boolean isDeadEnd() {
            return branches.isEmpty();
        }
    }

    // ======================================================================
    // SOLUTION: RECURSIVE TRAVERSAL METHODS
    // ======================================================================

    /**
     * SOLUTION TODO 2.1-2.5: Depth-first cave exploration
     *
     * Dies demonstriert the depth-first traversal pattern:
     * - Visit current node
     * - Recursively visit all children
     * - Gib zurück after exploring all branches
     *
     * DEPTH-FIRST VISUALIZATION:
     * The algorithm goes as DEEP as possible before backtracking.
     * Like exploring a cave: go to the end of one tunnel before
     * trying another tunnel.
     *
     * CALL STACK BEHAVIOR:
     * ┌─────────────────────────────────────┐
     * │ exploreCave(Alpha)                  │ ← Start
     * │   ┌─────────────────────────────────┤
     * │   │ exploreCave(Beta)               │ ← First branch
     * │   │   ┌─────────────────────────────┤
     * │   │   │ exploreCave(Gamma)          │ ← Deep dive
     * │   │   │   BASE CASE (dead-end)      │
     * │   │   └─────────────────────────────┤
     * │   │   ┌─────────────────────────────┤
     * │   │   │ exploreCave(Delta)          │ ← Backtrack, try next
     * │   │   │   BASE CASE (dead-end)      │
     * │   │   └─────────────────────────────┤
     * │   └─────────────────────────────────┤
     * │   ┌─────────────────────────────────┤
     * │   │ exploreCave(Epsilon)            │ ← Second main branch
     * │   │   BASE CASE (dead-end)          │
     * │   └─────────────────────────────────┤
     * └─────────────────────────────────────┘
     *
     * WHY THIS WORKS:
     * - Base case stops at dead-ends (no branches)
     * - Recursive case explores each branch
     * - Stack naturally handles backtracking
     * - visited list accumulates throughout recursion
     *
     * @param chamber Current chamber being explored
     * @param depth Current depth in cave network (starts at 0)
     * @param visited List of chamber names visited (accumulates during traversal)
     */
    public void exploreCave(CaveNode chamber, int depth, List<String> visited) {
        // SOLUTION TODO 2.5: Zeige an entry to chamber
        displayCaveExploration(chamber.getName(), depth, "ENTERING");

        // SOLUTION TODO 2.3: Track visited chambers
        // This builds a record of our exploration path
        visited.add(chamber.getName());

        // Aktualisiere maximum depth tracker
        if (depth > maxDepthReached) {
            maxDepthReached = depth;
        }

        // SOLUTION TODO 2.1: Implementiere base case (dead-end chamber)
        // WARUM: Without base case, we'd try to explore non-existent branches
        // This prevents infinite recursion and defines when to return
        if (chamber.isDeadEnd()) {
            displayCaveExploration(chamber.getName(), depth, "BASE_CASE");
            displayCaveExploration(chamber.getName(), depth, "ASCENDING");
            return;
        }

        // SOLUTION TODO 2.2: Implementiere recursive case (explore each branch)
        // WARUM: Depth-first means explore each branch completely before next
        // Each recursive call goes one level deeper (depth + 1)
        for (CaveNode branch : chamber.getBranches()) {
            exploreCave(branch, depth + 1, visited);
        }

        // SOLUTION TODO 2.5: Zeige an ascent from chamber
        // This happens AFTER all branches explored (on stack unwind)
        displayCaveExploration(chamber.getName(), depth, "ASCENDING");
    }

    /**
     * SOLUTION TODO 2.6: "Trace your descent" visualization
     *
     * This method visualizes the call stack by showing what information
     * exists at each recursion level.
     *
     * STACK FRAME CONCEPT:
     * Each recursive call creates a new stack frame containing:
     * - Method parameters (chamber, level, visited)
     * - Local variables
     * - Gib zurück address (where to continue after this call completes)
     *
     * STACK GROWTH AND SHRINKAGE:
     * - PUSH: Create new frame when method called
     * - POP: Remove frame when method returns
     * - LIFO: Last In, First Out (like a stack of plates)
     *
     * @param chamber Current chamber
     * @param level Recursion depth
     */
    public void traceRecursiveDescent(CaveNode chamber, int level) {
        // Zeige an stack frame information
        String indent = getIndentation(level);
        System.out.println(indent + "STACK FRAME " + level + ":");
        System.out.println(indent + "  Chamber: " + chamber.getName());
        System.out.println(indent + "  Depth: " + level);
        System.out.println(indent + "  Branches: " + chamber.getBranches().size());

        // SOLUTION TODO 2.6: Visualization of stack unwinding
        // Base case: dead-end chamber
        if (chamber.isDeadEnd()) {
            System.out.println(indent + "  BASE CASE: No branches");
            System.out.println(indent + "Unwinding stack frame " + level);
            return;
        }

        // Recursive case: explore each branch
        for (CaveNode branch : chamber.getBranches()) {
            traceRecursiveDescent(branch, level + 1);
        }

        // This line executes AFTER all recursive calls return
        System.out.println(indent + "Unwinding stack frame " + level);
    }

    // ======================================================================
    // PITFALLS DEMONSTRATION SECTION
    // ======================================================================

    /**
     * Demonstriert all 7 common recursion pitfalls with buggy Beispiels and fixes.
     */
    public void demonstratePitfalls() {
        System.out.println("\nPitfall 1: Missing Base Case");
        System.out.println("------------------------------------------------");
        demonstratePitfall1();

        System.out.println("\n\nPitfall 2: No State Change Between Calls");
        System.out.println("------------------------------------------------");
        demonstratePitfall2();

        System.out.println("\n\nPitfall 3: Stack Overflow from Unbounded Recursion");
        System.out.println("------------------------------------------------");
        demonstratePitfall3();

        System.out.println("\n\nPitfall 4: Misunderstanding Call-Stack Order");
        System.out.println("------------------------------------------------");
        demonstratePitfall4();

        System.out.println("\n\nPitfall 5: Variables Re-initialized in Each Call");
        System.out.println("------------------------------------------------");
        demonstratePitfall5();

        System.out.println("\n\nPitfall 6: Forgetting to Gib zurück Ergebniss");
        System.out.println("------------------------------------------------");
        demonstratePitfall6();

        System.out.println("\n\nPitfall 7: Confusing Tail vs Non-Tail Recursion");
        System.out.println("------------------------------------------------");
        demonstratePitfall7();
    }

    /**
     * Pitfall 1: Missing Base Case
     * Without a base case, recursion never stops!
     */
    private void demonstratePitfall1() {
        System.out.println("BUGGY EXAMPLE:");
        System.out.println("public int countDown(int n) {");
        System.out.println("    System.out.println(n);");
        System.out.println("    return countDown(n - 1);  // MISSING BASE CASE!");
        System.out.println("}");
        System.out.println("\nPROBLEM: This will recurse forever (or until stack overflow)");
        System.out.println("The rover keeps descending with no way to turn back!");
        System.out.println("Ergebnis: StackOverflowError after ~1000-10000 calls\n");

        System.out.println("CORRECT VERSION:");
        System.out.println("public int countDown(int n) {");
        System.out.println("    if (n <= 0) {  // BASE CASE!");
        System.out.println("        return 0;");
        System.out.println("    }");
        System.out.println("    System.out.println(n);");
        System.out.println("    return countDown(n - 1);");
        System.out.println("}");
        System.out.println("\nFIX: Always ensure at least one base case that returns without recursing");
        System.out.println("RULE: Every recursive method MUST have a base case!");
    }

    /**
     * Pitfall 2: No State Change Between Calls
     * If parameters don't change, we're stuck in same situation!
     */
    private void demonstratePitfall2() {
        System.out.println("BUGGY EXAMPLE:");
        System.out.println("public void exploreForever(int depth) {");
        System.out.println("    if (depth > 10) return;  // Base case exists");
        System.out.println("    System.out.println(\"Depth: \" + depth);");
        System.out.println("    exploreForever(depth);  // WRONG! Depth never changes!");
        System.out.println("}");
        System.out.println("\nPROBLEM: depth stays the same, so base case never reached");
        System.out.println("The rover explores the same chamber forever!");
        System.out.println("Ergebnis: Infinite recursion → StackOverflowError\n");

        System.out.println("CORRECT VERSION:");
        System.out.println("public void exploreCorrectly(int depth) {");
        System.out.println("    if (depth > 10) return;");
        System.out.println("    System.out.println(\"Depth: \" + depth);");
        System.out.println("    exploreCorrectly(depth + 1);  // CORRECT! Depth increases");
        System.out.println("}");
        System.out.println("\nFIX: Each recursive call must move toward base case");
        System.out.println("RULE: Parameters must change to make progress toward base case!");
    }

    /**
     * Pitfall 3: Stack Overflow from Unbounded Recursion
     * Even with base case, too many calls can overflow the stack!
     */
    private void demonstratePitfall3() {
        System.out.println("RISKY EXAMPLE:");
        System.out.println("public int factorial(int n) {");
        System.out.println("    if (n <= 1) return 1;");
        System.out.println("    return n * factorial(n - 1);");
        System.out.println("}");
        System.out.println("// Calling: factorial(100000)");
        System.out.println("\nPROBLEM: 100,000 recursive calls exceed stack depth limit");
        System.out.println("The rover's cable runs out before reaching bottom!");
        System.out.println("Ergebnis: StackOverflowError - Java's typical limit is ~1000-10000 calls\n");

        System.out.println("SOLUTION OPTIONS:");
        System.out.println("1. Use iterative Lösung for deep recursion:");
        System.out.println("   public int factorialIterative(int n) {");
        System.out.println("       int Ergebnis = 1;");
        System.out.println("       for (int i = 2; i <= n; i++) Ergebnis *= i;");
        System.out.println("       return Ergebnis;");
        System.out.println("   }");
        System.out.println();
        System.out.println("2. Limit recursion depth explicitly:");
        System.out.println("   if (n <= 1 || n > 1000) return 1;  // Safety limit");
        System.out.println();
        System.out.println("3. Use tail recursion (if supported by language)");
        System.out.println("\nFIX: Be aware of recursion limits (~1000-10000 calls in Java)");
        System.out.println("RULE: For very deep recursion, consider iterative alternatives!");
    }

    /**
     * Pitfall 4: Misunderstanding Call-Stack Order
     * Operations on descent vs ascent produce different Ergebniss!
     */
    private void demonstratePitfall4() {
        System.out.println("EXAMPLE: Printing on descent vs ascent");
        System.out.println("\nDrucke BEFORE recursive call (descent):");
        System.out.println("public void printDescending(int n) {");
        System.out.println("    if (n <= 0) return;");
        System.out.println("    System.out.println(n);  // Drucke on way DOWN");
        System.out.println("    printDescending(n - 1);");
        System.out.println("}");
        System.out.println("Calling printDescending(3) outputs: 3, 2, 1 (descending order)");

        System.out.println("\nDrucke AFTER recursive call (ascent):");
        System.out.println("public void printAscending(int n) {");
        System.out.println("    if (n <= 0) return;");
        System.out.println("    printAscending(n - 1);");
        System.out.println("    System.out.println(n);  // Drucke on way UP");
        System.out.println("}");
        System.out.println("Calling printAscending(3) outputs: 1, 2, 3 (ascending order)");

        System.out.println("\nKEY INSIGHT: Operations before recursive call happen on descent");
        System.out.println("             Operations after recursive call happen on ascent");
        System.out.println("RULE: Placement of operations relative to recursive call matters!");
    }

    /**
     * Pitfall 5: Variables Re-initialized in Each Call
     * Each recursive call has its own stack frame with separate variables!
     */
    private void demonstratePitfall5() {
        System.out.println("COMMON MISCONCEPTION:");
        System.out.println("public int sumToN(int n) {");
        System.out.println("    int sum = 0;  // Re-initialized every call!");
        System.out.println("    if (n <= 0) return sum;");
        System.out.println("    sum = n;");
        System.out.println("    return sum + sumToN(n - 1);");
        System.out.println("}");
        System.out.println("\nNOT A BUG: This actually works! Each call has its own 'sum'");
        System.out.println("The values combine when calls return and add Ergebniss.");
        System.out.println("However, it may look confusing to beginners.\n");

        System.out.println("UNDERSTANDING THE EXECUTION:");
        System.out.println("sumToN(3) calls:");
        System.out.println("  Frame 1: sum=3, calls sumToN(2)");
        System.out.println("    Frame 2: sum=2, calls sumToN(1)");
        System.out.println("      Frame 3: sum=1, calls sumToN(0)");
        System.out.println("        Frame 4: sum=0, returns 0");
        System.out.println("      Returns: 1 + 0 = 1");
        System.out.println("    Returns: 2 + 1 = 3");
        System.out.println("  Returns: 3 + 3 = 6");
        System.out.println("\nKEY INSIGHT: Each recursive call has its own local variables");
        System.out.println("Variables are NOT shared between recursive calls!");
        System.out.println("RULE: Each stack frame maintains its own copy of local variables!");
    }

    /**
     * Pitfall 6: Forgetting to Gib zurück Ergebniss
     * Must return the Ergebnis of recursive calls!
     */
    private void demonstratePitfall6() {
        System.out.println("BUGGY EXAMPLE:");
        System.out.println("public int factorial(int n) {");
        System.out.println("    if (n <= 1) return 1;");
        System.out.println("    factorial(n - 1);  // WRONG! Forgot 'return'");
        System.out.println("    // Compiler error: missing return statement");
        System.out.println("}");
        System.out.println("\nPROBLEM: Recursive call made but Ergebnis lost");
        System.out.println("Method doesn't return anything from recursive case");
        System.out.println("Ergebnis: Compilation error in Java (missing return statement)\n");

        System.out.println("CORRECT VERSION:");
        System.out.println("public int factorial(int n) {");
        System.out.println("    if (n <= 1) return 1;");
        System.out.println("    return n * factorial(n - 1);  // MUST return Ergebnis!");
        System.out.println("}");
        System.out.println("\nFIX: Always return the Ergebnis of recursive calls");
        System.out.println("RULE: If your method returns a value, ALL paths must return!");
    }

    /**
     * Pitfall 7: Confusing Tail vs Non-Tail Recursion
     * Understanding the difference helps with optimization.
     */
    private void demonstratePitfall7() {
        System.out.println("NON-TAIL RECURSION:");
        System.out.println("public int factorial(int n) {");
        System.out.println("    if (n <= 1) return 1;");
        System.out.println("    return n * factorial(n - 1);  // More work AFTER recursive call");
        System.out.println("}");
        System.out.println("Stack must save 'n' for multiplication after call returns");
        System.out.println("Requires O(n) stack space\n");

        System.out.println("TAIL RECURSION:");
        System.out.println("public int factorialTail(int n, int accumulator) {");
        System.out.println("    if (n <= 1) return accumulator;");
        System.out.println("    return factorialTail(n - 1, n * accumulator);  // No work after call");
        System.out.println("}");
        System.out.println("Some languages can optimize this to reuse stack frame");
        System.out.println("Could run in O(1) stack space with tail call optimization\n");

        System.out.println("IMPORTANT HINWEIS: Java doesn't optimize tail recursion automatically");
        System.out.println("But understanding the concept helps in:");
        System.out.println("  - Other languages (Scheme, Scala, etc.)");
        System.out.println("  - Converting recursion to iteration");
        System.out.println("  - Understanding why some recursive patterns are more efficient");
        System.out.println("\nRULE: Tail recursion = recursive call is the LAST operation!");
    }

    // ======================================================================
    // UTILITY METHODS (provided)
    // ======================================================================

    /**
     * Helper method to display cave exploration progress.
     *
     * @param chamberName Name of chamber
     * @param depth Current depth
     * @param phase ENTERING, BASE_CASE, or ASCENDING
     */
    private void displayCaveExploration(String chamberName, int depth, String phase) {
        String indent = getIndentation(depth);

        if (phase.equals("ENTERING")) {
            System.out.println(indent + "Entering Chamber " + chamberName + " (depth " + depth + ")");
        } else if (phase.equals("BASE_CASE")) {
            System.out.println(indent + "  BASE CASE: Dead-end reached");
        } else if (phase.equals("ASCENDING")) {
            System.out.println(indent + "Ascending from Chamber " + chamberName);
        }
    }

    /**
     * Helper method to create indentation based on depth.
     *
     * @param depth Current depth level
     * @return String of spaces for indentation
     */
    private String getIndentation(int depth) {
        String indent = "";
        for (int i = 0; i < depth; i++) {
            indent += "  ";
        }
        return indent;
    }

    /**
     * Build a sample cave network for testing.
     *
     * Network structure:
     * Alpha (root)
     *   ├── Beta
     *   │   ├── Gamma (dead-end)
     *   │   └── Delta (dead-end)
     *   └── Epsilon (dead-end)
     *
     * @return Root chamber (Alpha)
     */
    private CaveNode buildSampleCaveNetwork() {
        CaveNode alpha = new CaveNode("Alpha");
        CaveNode beta = new CaveNode("Beta");
        CaveNode gamma = new CaveNode("Gamma");
        CaveNode delta = new CaveNode("Delta");
        CaveNode epsilon = new CaveNode("Epsilon");

        // Build network structure
        alpha.addBranch(beta);
        alpha.addBranch(epsilon);
        beta.addBranch(gamma);
        beta.addBranch(delta);

        return alpha;
    }

    // ======================================================================
    // TEST METHODS (for verification)
    // ======================================================================

    /**
     * Test 1: Linear cave (no branches)
     */
    public void testLinearCave() {
        System.out.println("\n=== TEST 1: Linear Cave (No Branches) ===");

        CaveNode chamber1 = new CaveNode("Chamber1");
        CaveNode chamber2 = new CaveNode("Chamber2");
        CaveNode chamber3 = new CaveNode("Chamber3");

        chamber1.addBranch(chamber2);
        chamber2.addBranch(chamber3);

        List<String> visited = new ArrayList<>();
        maxDepthReached = 0;
        exploreCave(chamber1, 0, visited);

        System.out.println("Visited: " + visited);
        System.out.println("Max depth: " + maxDepthReached);
        boolean pass = visited.size() == 3 && maxDepthReached == 2;
        System.out.println("Status: " + (pass ? "PASS" : "FAIL - Expected 3 chambers, depth 2"));
    }

    /**
     * Test 2: Branching cave (2-3 branches per chamber)
     */
    public void testBranchingCave() {
        System.out.println("\n=== TEST 2: Branching Cave ===");

        CaveNode root = buildSampleCaveNetwork();

        List<String> visited = new ArrayList<>();
        maxDepthReached = 0;
        exploreCave(root, 0, visited);

        System.out.println("Visited: " + visited);
        System.out.println("Max depth: " + maxDepthReached);
        boolean pass = visited.size() == 5 && maxDepthReached == 2;
        System.out.println("Status: " + (pass ? "PASS" : "FAIL - Expected 5 chambers, depth 2"));
    }

    /**
     * Test 3: Deep cave (5+ levels)
     */
    public void testDeepCave() {
        System.out.println("\n=== TEST 3: Deep Cave (5+ Levels) ===");

        CaveNode level1 = new CaveNode("Level1");
        CaveNode level2 = new CaveNode("Level2");
        CaveNode level3 = new CaveNode("Level3");
        CaveNode level4 = new CaveNode("Level4");
        CaveNode level5 = new CaveNode("Level5");
        CaveNode level6 = new CaveNode("Level6");

        level1.addBranch(level2);
        level2.addBranch(level3);
        level3.addBranch(level4);
        level4.addBranch(level5);
        level5.addBranch(level6);

        List<String> visited = new ArrayList<>();
        maxDepthReached = 0;
        exploreCave(level1, 0, visited);

        System.out.println("Visited: " + visited);
        System.out.println("Max depth: " + maxDepthReached);
        boolean pass = visited.size() == 6 && maxDepthReached == 5;
        System.out.println("Status: " + (pass ? "PASS" : "FAIL - Expected 6 chambers, depth 5"));
    }

    /**
     * Test 4: Empty cave (immediate dead-end)
     */
    public void testEmptyCave() {
        System.out.println("\n=== TEST 4: Empty Cave (Immediate Dead-end) ===");

        CaveNode singleChamber = new CaveNode("Lonely");

        List<String> visited = new ArrayList<>();
        maxDepthReached = 0;
        exploreCave(singleChamber, 0, visited);

        System.out.println("Visited: " + visited);
        System.out.println("Max depth: " + maxDepthReached);
        boolean pass = visited.size() == 1 && maxDepthReached == 0;
        System.out.println("Status: " + (pass ? "PASS" : "FAIL - Expected 1 chamber, depth 0"));
    }

    /**
     * Test 5: Trace visualization test
     */
    public void testTraceVisualization() {
        System.out.println("\n=== TEST 5: Trace Visualization ===");

        CaveNode root = buildSampleCaveNetwork();

        System.out.println("Stack frame visualization:");
        traceRecursiveDescent(root, 0);

        System.out.println("Status: PASS - Visualization vollständig (manual verification)");
    }

    /**
     * Runs all Übung 2 tests
     */
    public void runAllTests() {
        System.out.println("=== RUNNING EXERCISE 2 TESTS ===\n");

        testLinearCave();
        testBranchingCave();
        testDeepCave();
        testEmptyCave();
        testTraceVisualization();

        System.out.println("\n=== ALL TESTS COMPLETE ===");
    }

    // ======================================================================
    // SOLUTION NOTES
    // ======================================================================
    //
    // KEY CONCEPTS DEMONSTRATED:
    // ==========================
    //
    // 1. DEPTH-FIRST TRAVERSAL:
    //    - Explore one branch completely before trying next branch
    //    - Natural fit for recursion (call stack handles backtracking)
    //    - Alternative: breadth-first would use a queue
    //
    // 2. STATE MANAGEMENT:
    //    - visited list passed through all recursive calls
    //    - Same List reference shared (not copied)
    //    - Accumulates data across entire traversal
    //
    // 3. RECURSION ON TREES/GRAPHS:
    //    - Each node may have multiple children (branches)
    //    - Loop through children, recursing on each
    //    - Base case: node with no children (leaf/dead-end)
    //
    // 4. DESCENT VS ASCENT:
    //    - Code before recursive call runs on descent (going deeper)
    //    - Code after recursive call runs on ascent (returning)
    //    - Understanding this is critical for complex recursion
    //
    // 5. STACK FRAME VISUALIZATION:
    //    - Each call creates new frame with own variables
    //    - Frames stack up during descent
    //    - Frames pop off during ascent
    //    - LIFO (Last In, First Out) order
    //
    // COMMON PATTERNS:
    // ================
    //
    // Basic Traversal Pattern:
    // public void traverse(Node node) {
    //     if (node == null) return;  // Base case
    //     // Process current node
    //     for (Node child : node.getChildren()) {
    //         traverse(child);  // Recurse on children
    //     }
    // }
    //
    // Accumulating Ergebniss Pattern:
    // public void collect(Node node, List<Data> Ergebniss) {
    //     if (node == null) return;
    //     Ergebniss.add(node.getData());  // Accumulate
    //     for (Node child : node.getChildren()) {
    //         collect(child, Ergebniss);  // Pass same list
    //     }
    // }
    //
    // AVOIDING PITFALLS:
    // ==================
    //
    // ✓ Always have base case
    // ✓ Ensure parameters move toward base case
    // ✓ Be aware of recursion depth limits
    // ✓ Understand operation timing (descent vs ascent)
    // ✓ Remember each call has own variables
    // ✓ Gib zurück Ergebniss properly
    // ✓ Know difference between tail and non-tail recursion
    //
    // WHEN TO USE RECURSION FOR TRAVERSAL:
    // =====================================
    //
    // Good fit:
    // - Tree structures (directories, XML, etc.)
    // - Graph traversal (DFS)
    // - Divide-and-conquer problems
    // - Problem naturally splits into subproblems
    //
    // Consider iteration instead:
    // - Very deep structures (risk stack overflow)
    // - Breadth-first traversal (use queue)
    // - Performance-critical code
    // - Simple linear verarbeite
    //
    // ======================================================================
}
