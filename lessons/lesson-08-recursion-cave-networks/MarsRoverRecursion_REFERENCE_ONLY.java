import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Mars Rover Recursion - Complete Reference Implementierung
 *
 * Diese Datei demonstriert ALL recursive patterns behandelt in Lesson 8:
 * - Basic recursion (factorial, Fibonacci)
 * - Recursive traversal (depth-first cave exploration)
 * - Divide-and-conquer sorting (Merge Sort)
 * - Pivot-based partitioning (Quick Sort)
 *
 * DIESE DATEI NICHT ÄNDERN - Use as reference only!
 *
 * Mars Mission Programming Academy
 * Lesson 8: Recursion (Cave Networks)
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverRecursion_REFERENCE_ONLY {

    private int maxDepthReached = 0;
    private String pivotStrategy = "MIDDLE";

    public static void main(String[] args) {
        System.out.println("=== MARS ROVER RECURSION - COMPLETE REFERENCE ===\n");

        MarsRoverRecursion_REFERENCE_ONLY reference = new MarsRoverRecursion_REFERENCE_ONLY();

        // Demonstrate all recursive patterns
        reference.demonstrateBasicRecursion();
        reference.demonstrateRecursiveTraversal();
        reference.demonstrateMergeSort();
        reference.demonstrateQuickSort();

        System.out.println("\n=== ALL RECURSIVE PATTERNS DEMONSTRATED ===");
    }

    // ======================================================================
    // BASIC RECURSION PATTERNS
    // ======================================================================

    /**
     * Factorial - classic recursive Beispiel.
     * Demonstriert single recursive call with simple base case.
     */
    public int factorial(int n) {
        // Base case: factorial of 0 or 1 is 1
        if (n <= 1) {
            return 1;
        }

        // Recursive case: n! = n * (n-1)!
        return n * factorial(n - 1);
    }

    /**
     * Fibonacci - demonstriert multiple recursive calls.
     * Shows tree-like recursion pattern.
     */
    public int fibonacci(int n) {
        // Base cases: fib(0) = 0, fib(1) = 1
        if (n == 0) return 0;
        if (n == 1) return 1;

        // Recursive case: fib(n) = fib(n-1) + fib(n-2)
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    /**
     * Sum to N - demonstriert accumulation pattern.
     */
    public int sumToN(int n) {
        if (n <= 0) return 0;
        return n + sumToN(n - 1);
    }

    /**
     * Power function - demonstriert multiplication accumulation.
     */
    public int power(int base, int exponent) {
        if (exponent == 0) return 1;
        return base * power(base, exponent - 1);
    }

    // ======================================================================
    // RECURSIVE TRAVERSAL PATTERNS
    // ======================================================================

    /**
     * Cave node for traversal demonstrations.
     */
    public static class CaveNode {
        private String name;
        private List<CaveNode> branches;

        public CaveNode(String name) {
            this.name = name;
            this.branches = new ArrayList<>();
        }

        public void addBranch(CaveNode branch) {
            branches.add(branch);
        }

        public String getName() {
            return name;
        }

        public List<CaveNode> getBranches() {
            return branches;
        }

        public boolean isDeadEnd() {
            return branches.isEmpty();
        }
    }

    /**
     * Depth-first traversal - explores all branches recursively.
     */
    public void exploreCave(CaveNode chamber, int depth, List<String> visited) {
        // Add current chamber to visited list
        visited.add(chamber.getName());

        // Aktualisiere maximum depth
        if (depth > maxDepthReached) {
            maxDepthReached = depth;
        }

        // Base case: dead-end chamber (no branches)
        if (chamber.isDeadEnd()) {
            return;
        }

        // Recursive case: explore each branch
        for (CaveNode branch : chamber.getBranches()) {
            exploreCave(branch, depth + 1, visited);
        }
    }

    /**
     * Zähle nodes in tree structure.
     */
    public int countNodes(CaveNode node) {
        if (node == null) return 0;

        int count = 1;  // Zähle this node
        for (CaveNode branch : node.getBranches()) {
            count += countNodes(branch);  // Add counts from all branches
        }
        return count;
    }

    /**
     * Finde maximum depth of tree.
     */
    public int findMaxDepth(CaveNode node, int currentDepth) {
        if (node == null) return currentDepth;
        if (node.isDeadEnd()) return currentDepth;

        int maxBranchDepth = currentDepth;
        for (CaveNode branch : node.getBranches()) {
            int branchDepth = findMaxDepth(branch, currentDepth + 1);
            if (branchDepth > maxBranchDepth) {
                maxBranchDepth = branchDepth;
            }
        }
        return maxBranchDepth;
    }

    // ======================================================================
    // MERGE SORT - DIVIDE AND CONQUER
    // ======================================================================

    /**
     * Merge Sort - recursive divide-and-conquer sorting.
     * Splits array in half, recursively sorts each half, then merges.
     */
    public void mergeSort(int[] array, int left, int right) {
        // Base case: 0 or 1 element (already sorted)
        if (left >= right) {
            return;
        }

        // Split phase: calculate midpoint
        int mid = (left + right) / 2;

        // Recursive calls: sort each half
        mergeSort(array, left, mid);
        mergeSort(array, mid + 1, right);

        // Merge phase: combine sorted halves
        merge(array, left, mid, right);
    }

    /**
     * Merge helper - kombiniert two sorted subarrays.
     */
    private void merge(int[] array, int left, int mid, int right) {
        // Create temporary arrays for left and right halves
        int leftSize = mid - left + 1;
        int rightSize = right - mid;

        int[] leftArray = new int[leftSize];
        int[] rightArray = new int[rightSize];

        // Copy data to temporary arrays
        for (int i = 0; i < leftSize; i++) {
            leftArray[i] = array[left + i];
        }
        for (int j = 0; j < rightSize; j++) {
            rightArray[j] = array[mid + 1 + j];
        }

        // Merge temporary arrays back into original
        int i = 0, j = 0, k = left;

        while (i < leftSize && j < rightSize) {
            if (leftArray[i] <= rightArray[j]) {
                array[k] = leftArray[i];
                i++;
            } else {
                array[k] = rightArray[j];
                j++;
            }
            k++;
        }

        // Copy remaining elements from leftArray (if any)
        while (i < leftSize) {
            array[k] = leftArray[i];
            i++;
            k++;
        }

        // Copy remaining elements from rightArray (if any)
        while (j < rightSize) {
            array[k] = rightArray[j];
            j++;
            k++;
        }
    }

    // ======================================================================
    // QUICK SORT - PIVOT-BASED PARTITIONING
    // ======================================================================

    /**
     * Quick Sort - recursive in-place sorting with partitioning.
     */
    public void quickSort(int[] array, int low, int high) {
        // Base case: 0 or 1 element
        if (low >= high) {
            return;
        }

        // Partition array and get pivot's final position
        int pivotIndex = partition(array, low, high);

        // Recursively sort left and right partitions
        quickSort(array, low, pivotIndex - 1);
        quickSort(array, pivotIndex + 1, high);
    }

    /**
     * Partition helper - Lomuto partition scheme.
     * Rearranges elements so all ≤ pivot are on left, all > pivot on right.
     */
    private int partition(int[] array, int low, int high) {
        // Choose pivot based on strategy
        int pivotIndex = choosePivotIndex(low, high);

        // Swap pivot to end for easier verarbeite
        swap(array, pivotIndex, high);
        int pivot = array[high];

        // Partition index (tracks boundary between ≤ pivot and > pivot)
        int i = low - 1;

        // Partition elements
        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;
                swap(array, i, j);
            }
        }

        // Place pivot in final sorted position
        swap(array, i + 1, high);
        return i + 1;
    }

    /**
     * Choose pivot index based on strategy.
     */
    private int choosePivotIndex(int low, int high) {
        switch (pivotStrategy) {
            case "FIRST":
                return low;
            case "LAST":
                return high;
            case "MIDDLE":
                return (low + high) / 2;
            case "RANDOM":
                Random rand = new Random();
                return low + rand.nextInt(high - low + 1);
            default:
                return (low + high) / 2;
        }
    }

    /**
     * Swap helper method.
     */
    private void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    // ======================================================================
    // BINARY SEARCH (RECURSIVE VERSION)
    // ======================================================================

    /**
     * Binary search - recursive divide-and-conquer searching.
     */
    public int binarySearch(int[] array, int target) {
        return binarySearchHelper(array, target, 0, array.length - 1);
    }

    private int binarySearchHelper(int[] array, int target, int left, int right) {
        // Base case: search space exhausted
        if (left > right) {
            return -1;
        }

        // Berechne midpoint
        int mid = (left + right) / 2;

        // Check if target found
        if (array[mid] == target) {
            return mid;
        }

        // Recurse on appropriate half
        if (target < array[mid]) {
            return binarySearchHelper(array, target, left, mid - 1);
        } else {
            return binarySearchHelper(array, target, mid + 1, right);
        }
    }

    // ======================================================================
    // DEMONSTRATION METHODS
    // ======================================================================

    private void demonstrateBasicRecursion() {
        System.out.println("=== BASIC RECURSION PATTERNS ===\n");

        System.out.println("Factorial(5) = " + factorial(5));
        System.out.println("Fibonacci(7) = " + fibonacci(7));
        System.out.println("Sum to 10 = " + sumToN(10));
        System.out.println("2^8 = " + power(2, 8));

        System.out.println();
    }

    private void demonstrateRecursiveTraversal() {
        System.out.println("=== RECURSIVE TRAVERSAL PATTERNS ===\n");

        // Build sample cave network
        CaveNode alpha = new CaveNode("Alpha");
        CaveNode beta = new CaveNode("Beta");
        CaveNode gamma = new CaveNode("Gamma");
        CaveNode delta = new CaveNode("Delta");

        alpha.addBranch(beta);
        alpha.addBranch(gamma);
        beta.addBranch(delta);

        List<String> visited = new ArrayList<>();
        maxDepthReached = 0;

        exploreCave(alpha, 0, visited);

        System.out.println("Chambers visited: " + visited);
        System.out.println("Maximum depth: " + maxDepthReached);
        System.out.println("Total nodes: " + countNodes(alpha));
        System.out.println("Tree depth: " + findMaxDepth(alpha, 0));

        System.out.println();
    }

    private void demonstrateMergeSort() {
        System.out.println("=== MERGE SORT (Divide-and-Conquer) ===\n");

        int[] data = {305, 102, 458, 201, 389, 156, 273, 412};
        System.out.print("Original: ");
        displayArray(data);

        mergeSort(data, 0, data.length - 1);

        System.out.print("Sorted:   ");
        displayArray(data);

        // Demonstrate integration with binary search
        int target = 273;
        int index = binarySearch(data, target);
        System.out.println("Binary search for " + target + ": found at index " + index);

        System.out.println();
    }

    private void demonstrateQuickSort() {
        System.out.println("=== QUICK SORT (Pivot-based Partitioning) ===\n");

        int[] data = {42, 89, 15, 73, 28, 91, 55, 34, 67};
        System.out.print("Original: ");
        displayArray(data);

        quickSort(data, 0, data.length - 1);

        System.out.print("Sorted:   ");
        displayArray(data);

        System.out.println("Pivot strategy: " + pivotStrategy);

        System.out.println();
    }

    private void displayArray(int[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
