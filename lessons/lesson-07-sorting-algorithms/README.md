# Lesson 7: Sorting Algorithms

## Quick Start (5-Minute Overview)

**What You'll Learn:**
- **Bubble Sort**: Organize data by repeatedly comparing and swapping adjacent elements that are out of order
- **Selection Sort**: Build sorted lists by repeatedly finding the minimum element and placing it in position
- **Insertion Sort**: Sort incrementally by inserting each element into its correct position in a growing sorted portion
- **Algorithm Selection**: Choose the right sorting strategy based on data characteristics

**Time Estimate:** 5-7 hours total across 4 exercises

**How to Begin:**
1. Read `lesson07.md` for comprehensive tutorial on sorting algorithms
2. Complete Exercise 1 (Bubble Sort) to understand pairwise comparison and swapping
3. Complete Exercise 2 (Selection Sort) to learn minimum-finding and positional placement
4. Complete Exercise 3 (Insertion Sort) to practice incremental sorting with shifting
5. Complete Exercise 4 (Mission Timeline Optimization) to synthesize all concepts creatively

---

## Lesson Overview

### Goals

By the end of this lesson, you will be able to:
1. Implement Bubble Sort from scratch with correct swapping mechanics
2. Implement Selection Sort from scratch with minimum-finding logic
3. Implement Insertion Sort from scratch with element-shifting pattern
4. Explain conceptually why these algorithms are "quadratic" (nested loops lead to roughly n² operations)
5. Use temp variable correctly for swapping array elements
6. Trace sorting algorithms step-by-step showing intermediate array states
7. Identify and fix all seven common sorting pitfalls
8. Choose appropriate algorithm based on data characteristics (unsorted vs partially-sorted)
9. Integrate sorting with searching (sort-then-binary-search workflow)
10. Write in-place sorting methods with void return type
11. Use nested loops correctly for sorting (outer for passes, inner for comparisons)
12. Understand forward reference to recursive sorts (Lesson 8 preview)
13. Apply methods, arrays, loops, conditionals from previous lessons to sorting context
14. Complete all exercises with working, tested code

### Sol Range

**Sol 254-305 (52 Sols)**

This lesson follows Lesson 6 (Sol 213-253) and prepares you for Lesson 8 (Recursive Algorithms).

### Prerequisites

Before starting this lesson, you should have completed:
- **Lesson 1**: Variables and Data Types (temp variables for swapping, index tracking)
- **Lesson 2**: Conditionals and Decision Making (comparison operators for ordering)
- **Lesson 3**: Loops and Iteration (nested loops for multiple passes)
- **Lesson 4**: Arrays and Data Collections (array manipulation, indexed access)
- **Lesson 5**: Methods and Modular Programming (void methods for in-place sorting)
- **Lesson 6**: Searching Algorithms (binary search integration with sorting)

### Core Concepts

**Three Sorting Algorithms (All Iterative, In-Place):**
1. **Bubble Sort**: Pairwise comparison and swapping - "bubbles" largest elements to end
2. **Selection Sort**: Finding minimum element and placing it in position - grows sorted boundary
3. **Insertion Sort**: Incremental sorting by inserting elements into sorted portion - efficient on partial data

**Conceptual Complexity:**
- All three algorithms use nested loops (outer for passes, inner for comparisons)
- "Quadratic growth" - roughly n² operations for n elements
- Intuitive understanding: "If you double the data, the work increases about four times"
- No formal Big-O notation - focus on conceptual "why"

**In-Place Sorting:**
- All methods modify arrays directly (void return type)
- No copying - the array parameter is sorted after the method call
- Real systems sometimes copy arrays to preserve originals

**Key Integration:**
- Sorting prepares data for efficient binary search (Lesson 6 connection)
- Arrays for data storage (Lesson 4)
- Methods for reusable sorting functions (Lesson 5)
- Nested loops for algorithm structure (Lesson 3)
- Conditionals for comparison logic (Lesson 2)
- Temp variables for swapping (Lesson 1)

---

## Exercise Summaries

### Exercise 1: Bubble Sort Basics
**Sol Range:** 254-277 (24 Sols)
**Scaffolding:** Heavy (60% provided)
**Time Estimate:** 45-60 minutes

**Learning Focus:**
- Pairwise comparison and swapping mechanics
- Nested loop structure (outer loop for passes, inner loop for comparisons)
- Swapping with temp variable: `temp = a; a = b; b = temp;`
- Understanding why "largest element bubbles to end" each pass
- Loop optimization: inner loop can reduce range each pass (already sorted at end)

**Mars Mission Scenario:**
Task priority lists sorted by urgency rating. Mission Control needs the most urgent maintenance tasks first.

**Key Concept:** Bubble Sort repeatedly passes through the array, swapping adjacent elements that are out of order, causing larger values to "bubble" toward the end.

---

### Exercise 2: Selection Sort Implementation
**Sol Range:** 278-293 (16 Sols)
**Scaffolding:** Moderate (40% provided)
**Time Estimate:** 45-60 minutes

**Learning Focus:**
- Finding minimum element in unsorted portion
- Maintaining sorted/unsorted boundary
- Single swap per pass (more efficient than Bubble Sort in practice)
- Index tracking for minimum element position
- Understanding the "select and place" pattern

**Mars Mission Scenario:**
Supply inventory organization sorted by supply ID. Organize supply crates by ID for efficient retrieval.

**Key Concept:** Selection Sort grows a sorted portion by repeatedly finding the minimum element from the unsorted portion and placing it at the boundary.

---

### Exercise 3: Insertion Sort and Integration with Searching
**Sol Range:** 294-301 (8 Sols)
**Scaffolding:** Light (20% provided)
**Time Estimate:** 50-70 minutes

**Learning Focus:**
- Incremental sorting with element shifting
- Understanding "sorted portion grows left-to-right"
- Efficient on partially-sorted data (demonstrate)
- Integration: Sort-then-Binary-Search workflow
- Comparing all three algorithms conceptually

**Mars Mission Scenario:**
Sensor data organization for efficient searching. Prepare sensor readings for binary search lookup. Demonstrate: Unsorted data requires linear search, sorted data enables binary search.

**Key Concept:** Insertion Sort builds a sorted array incrementally by inserting each element into its correct position within the already-sorted portion.

---

### Exercise 4: Extension Challenge - Mission Timeline Optimization
**Sol Range:** 302-305 (4 Sols)
**Scaffolding:** Minimal (10% provided)
**Time Estimate:** 60-80 minutes

**Learning Focus:**
- Open-ended mission-driven problem solving
- Choosing appropriate sorting algorithm for scenario
- Combining multiple sorts or applying to multi-field data
- Creative synthesis of all sorting concepts
- Student-designed solution architecture

**Mars Mission Scenario:**
Mission timeline events must be sorted chronologically. Multiple event types with timestamps (Sol numbers + time of day). Students choose which algorithm to use and justify choice.

**Key Concept:** Real-world problems often require choosing the right algorithm based on data characteristics and requirements, not just applying a memorized solution.

---

## How to Use This Lesson

### Step-by-Step Workflow

1. **Read the Tutorial**
   - Open `lesson07.md` and read through the comprehensive sorting algorithms tutorial
   - Pay special attention to the "Common Pitfalls" section (7 pitfalls with examples)
   - Study the step-by-step algorithm traces showing intermediate array states

2. **Complete Exercises in Order**
   - Start with Exercise 1 (Bubble Sort) - foundational swapping mechanics
   - Move to Exercise 2 (Selection Sort) - introduces minimum-finding pattern
   - Continue to Exercise 3 (Insertion Sort + Integration) - shifting and search integration
   - Finish with Exercise 4 (Extension Challenge) - creative problem-solving

3. **Test Your Code**
   - Compile each exercise in BlueJ after completing the TODOs
   - Run the main() method to see your sorting algorithms in action
   - Compare your output with the expected output block in comments
   - Verify arrays are correctly sorted in ascending order

4. **Trace Algorithm Execution**
   - Use the provided trace output to see array state after each pass
   - Walk through the algorithm by hand on paper with small arrays
   - Understand WHY elements move to their positions

5. **Answer Reflection Questions**
   - Each exercise ends with reflection questions
   - Consider: Which algorithm would you use for different scenarios?
   - Think about: Why do nested loops lead to quadratic behavior?

6. **Experiment with Visualizers**
   - Try the external interactive sorting visualizers (links below)
   - Watch how each algorithm behaves on different input data
   - Compare performance on unsorted, reverse-sorted, and partially-sorted data

---

## Testing in BlueJ

### Compiling and Running

1. **Open the Project**
   - Launch BlueJ
   - Navigate to `lessons/lesson-07-sorting-algorithms/`
   - BlueJ will load all class files

2. **Compile Each Exercise**
   - Click "Compile" button for Exercise01, Exercise02, etc.
   - Fix any syntax errors highlighted
   - Successful compilation means code is syntactically correct

3. **Run the main() Method**
   - Right-click on the class (e.g., Exercise01)
   - Select `void main(String[] args)`
   - Click OK to execute
   - Observe output in the Terminal window showing sort progression

4. **Interactive Method Testing (Object Bench)**
   - Right-click on a class and select "new Exercise01()"
   - This creates an object on the object bench
   - Right-click the object to invoke individual methods
   - Useful for testing specific sort methods with custom data

5. **Using the Reference Implementation**
   - Compile and run `MarsRoverSorting_REFERENCE_ONLY`
   - Study the complete implementations of all three algorithms
   - Use demonstration methods to see all algorithms in action
   - Compare with your own implementations

---

## Troubleshooting Tips

### Common Pitfall 1: Off-by-One Errors in Loop Boundaries
**Problem:** Incorrect loop bounds cause ArrayIndexOutOfBoundsException or missed elements.

**Example (WRONG):**
```java
// Bubble Sort inner loop
for (int j = 0; j <= array.length - i; j++) {  // WRONG! Should be < not <=
    if (array[j] > array[j + 1]) {  // Will access array[length] on last iteration!
        swap(array, j, j + 1);
    }
}
```

**Solution:** Correct boundary
```java
for (int j = 0; j < array.length - i - 1; j++) {  // Notice: < not <=, and -1 for j+1 access
    if (array[j] > array[j + 1]) {
        swap(array, j, j + 1);
    }
}
```

**Prevention:**
- Remember: `array.length - 1` is last valid index
- When comparing `array[j]` and `array[j+1]`, loop must stop at `array.length - 2`
- Test with small arrays (length 2-3) to catch boundary issues quickly

---

### Common Pitfall 2: Missing or Incorrect Swaps
**Problem:** Forgetting temp variable or wrong swap order corrupts data.

**Example (WRONG):**
```java
// Attempting swap without temp variable
array[i] = array[j];  // WRONG! array[i]'s original value is lost
array[j] = array[i];  // Now both have array[j]'s value!
```

**Solution:** Correct three-step swap
```java
int temp = array[i];    // Save array[i]
array[i] = array[j];    // Overwrite array[i] with array[j]
array[j] = temp;        // Restore original array[i] to array[j]
```

**Prevention:**
- Always use temp variable for swapping
- Create reusable swap helper method: `swap(int[] array, int i, int j)`
- Test swap method independently before using in sort

---

### Common Pitfall 3: Comparing Wrong Indices
**Problem:** Comparing wrong elements or using wrong variables in comparison.

**Example (WRONG - Selection Sort):**
```java
int minIndex = i;
for (int j = i + 1; j < array.length; j++) {
    if (array[j] < array[i]) {  // WRONG! Should compare with array[minIndex]
        minIndex = j;
    }
}
```

**Solution:**
```java
int minIndex = i;
for (int j = i + 1; j < array.length; j++) {
    if (array[j] < array[minIndex]) {  // CORRECT! Compare with current minimum
        minIndex = j;
    }
}
```

**Prevention:**
- Track indices (minIndex) separately from values (array[minIndex])
- Use clear variable names: `minIndex`, `currentIndex`, `compareIndex`
- Always compare with the tracked index, not the loop variable

---

### Common Pitfall 4: Misunderstanding Nested Loops
**Problem:** Confusion about outer vs inner loop purpose leads to incorrect implementation.

**Example (WRONG - Bubble Sort):**
```java
// Outer and inner loops swapped roles!
for (int i = 0; i < array.length - 1; i++) {
    for (int j = 0; j < array.length; j++) {  // WRONG! Should depend on i
        if (array[i] > array[j]) {  // Wrong comparison pattern
            swap(array, i, j);
        }
    }
}
```

**Solution (Bubble Sort):**
```java
// Outer loop: number of passes
for (int i = 0; i < array.length - 1; i++) {
    // Inner loop: pairwise comparisons
    for (int j = 0; j < array.length - i - 1; j++) {
        if (array[j] > array[j + 1]) {  // Compare adjacent elements
            swap(array, j, j + 1);
        }
    }
}
```

**Prevention:**
- Understand role of each loop:
  - Outer loop: Controls number of passes/iterations
  - Inner loop: Performs comparisons/swaps within each pass
- Trace algorithm by hand first
- Comment each loop's purpose

---

### Common Pitfall 5: Accidental Data Corruption
**Problem:** Incorrect assignment or comparison corrupts array during sorting.

**Example (WRONG):**
```java
for (int j = 0; j < array.length - 1; j++) {
    if (array[j] = array[j + 1]) {  // WRONG! Assignment (=) instead of comparison (==)
        // This overwrites array[j] with array[j+1] value!
    }
}
```

**Solution:**
```java
for (int j = 0; j < array.length - 1; j++) {
    if (array[j] > array[j + 1]) {  // CORRECT! Comparison operator
        swap(array, j, j + 1);
    }
}
```

**Prevention:**
- Use comparison operators: `>`, `<`, `==`, `>=`, `<=`
- NEVER use assignment `=` in conditions
- Print array state between passes to detect corruption early

---

### Common Pitfall 6: Reversing Order Unintentionally
**Problem:** Using wrong comparison operator sorts in opposite direction.

**Example (WRONG - wants ascending, gets descending):**
```java
// Trying to sort ascending, but using wrong operator
if (array[j] < array[j + 1]) {  // WRONG! This sorts DESCENDING
    swap(array, j, j + 1);
}
```

**Solution:**
```java
// Correct for ascending order
if (array[j] > array[j + 1]) {  // Swap if left > right (ascending)
    swap(array, j, j + 1);
}
```

**Prevention:**
- Ascending order: Swap when `array[j] > array[j + 1]` (left > right)
- Descending order: Swap when `array[j] < array[j + 1]` (left < right)
- Test with known arrays to verify direction
- Use clear comments: "// Swap if out of order (ascending)"

---

### Common Pitfall 7: Failing to Reset Comparison Indexes Per Outer Loop
**Problem:** Not reinitializing tracking variables for each pass.

**Example (WRONG - Selection Sort):**
```java
int minIndex = 0;  // WRONG! Declared outside outer loop
for (int i = 0; i < array.length - 1; i++) {
    // minIndex not reset - will use stale value from previous pass!
    for (int j = i + 1; j < array.length; j++) {
        if (array[j] < array[minIndex]) {
            minIndex = j;
        }
    }
    swap(array, i, minIndex);
}
```

**Solution:**
```java
for (int i = 0; i < array.length - 1; i++) {
    int minIndex = i;  // CORRECT! Reset for each pass
    for (int j = i + 1; j < array.length; j++) {
        if (array[j] < array[minIndex]) {
            minIndex = j;
        }
    }
    swap(array, i, minIndex);
}
```

**Prevention:**
- Declare tracking variables inside outer loop
- Reset to appropriate starting value each pass
- For Selection Sort: `minIndex = i` (start of unsorted portion)
- For Insertion Sort: `currentValue = array[i]` each insertion

---

## External Visualizer Links

To see sorting algorithms in action with interactive visualizations:

1. **Sort Visualizer by Fenil Sonani**
   - URL: https://sortvisualizer.fenilsonani.com/
   - Features: Interactive controls, speed adjustment, step-by-step mode
   - Includes: Bubble Sort, Selection Sort, Insertion Sort, and more

2. **Sort Visualizer (Alternative)**
   - URL: https://www.sortvisualizer.com/
   - Features: Side-by-side comparison, audio feedback
   - Great for: Comparing algorithm behaviors on same data

3. **Toptal Sorting Algorithms Animations**
   - URL: https://www.toptal.com/developers/sorting-algorithms
   - Features: Algorithm complexity information, multiple data types
   - Includes: Performance analysis, animation controls

**How to Use Visualizers:**
- Test each algorithm on different input types (random, nearly sorted, reversed)
- Observe how many comparisons and swaps each algorithm makes
- Notice which algorithm performs better on partially-sorted data (Insertion Sort!)
- Use pause/step controls to trace algorithm execution step-by-step

---

## What's Next

### Lesson 8: Recursive Algorithms

In this lesson, you learned three foundational iterative sorting algorithms. These algorithms use nested loops and have quadratic growth (roughly n² operations).

**Lesson 8 teaches you:**
- Recursive problem-solving techniques
- Merge Sort (divide-and-conquer recursive sorting)
- Quick Sort (partition-based recursive sorting)
- How recursion can lead to more efficient algorithms
- Understanding recursion depth and base cases

**Why this matters:** The sorting algorithms in Lesson 7 work well for small-to-medium datasets, but more advanced algorithms like Merge Sort and Quick Sort are much faster for large datasets. They achieve this efficiency through recursion and divide-and-conquer strategies.

**Preview:** After Lesson 8, you'll understand how recursive algorithms can be more efficient than iterative ones, and you'll have a complete toolkit for sorting any data efficiently!

---

## Sol Numbering Reference Table

| Exercise | Sol Range | Duration | Scaffolding | Focus |
|----------|-----------|----------|-------------|-------|
| Exercise 1 | 254-277 | ~24 Sols | 60% (Heavy) | Bubble Sort basics, swapping mechanics |
| Exercise 2 | 278-293 | ~16 Sols | 40% (Moderate) | Selection Sort, minimum-finding, sorted boundary |
| Exercise 3 | 294-301 | ~8 Sols | 20% (Light) | Insertion Sort, shifting, sort-then-search integration |
| Exercise 4 | 302-305 | ~4 Sols | 10% (Minimal) | Mission timeline optimization, creative synthesis |
| **Total** | **254-305** | **52 Sols** | Progressive | **Complete sorting concepts** |

---

## BlueJ Compatibility Notes

**Required Version:** BlueJ 5.x or higher

**Features Used:**
- Standard Java syntax (no external libraries)
- Object bench for interactive testing
- Terminal window for output display
- Standard class file compilation

**No Special Setup Required:**
- All exercises use core Java only
- No imports needed beyond java.lang (automatic)
- All code runs in standard BlueJ environment

---

## Lesson Completion Checklist

Use this checklist to track your progress:

- [ ] Read lesson07.md comprehensive tutorial
- [ ] Completed Exercise 1: Bubble Sort Basics
  - [ ] All TODOs implemented
  - [ ] Code compiles without errors
  - [ ] Swap helper method works correctly
  - [ ] Array is sorted correctly (ascending order)
  - [ ] Trace output shows intermediate states
  - [ ] Reflection questions answered
- [ ] Completed Exercise 2: Selection Sort Implementation
  - [ ] All TODOs implemented
  - [ ] Code compiles without errors
  - [ ] Minimum-finding logic works correctly
  - [ ] Sorted boundary grows properly
  - [ ] Only one swap per pass
  - [ ] Reflection questions answered
- [ ] Completed Exercise 3: Insertion Sort and Integration
  - [ ] All TODOs implemented
  - [ ] Code compiles without errors
  - [ ] Element shifting works correctly
  - [ ] Efficient on partially-sorted data
  - [ ] Binary search integration working
  - [ ] Sort-then-search workflow demonstrated
  - [ ] Reflection questions answered
- [ ] Completed Exercise 4: Mission Timeline Optimization
  - [ ] All TODOs implemented
  - [ ] Code compiles without errors
  - [ ] Algorithm choice justified
  - [ ] Timeline sorted chronologically
  - [ ] Creative solution implemented
  - [ ] Reflection questions answered
- [ ] Tested all exercises in BlueJ
- [ ] Understand conceptually why nested loops lead to quadratic growth
- [ ] Can explain when to use each sorting algorithm
- [ ] Can identify and fix all 7 common pitfalls
- [ ] Understand how sorting enables efficient binary search
- [ ] Ready to proceed to Lesson 8: Recursive Algorithms

---

## Common Questions FAQ

### Q1: When should I use Bubble Sort vs Selection Sort vs Insertion Sort?

**A:** For learning purposes, understand each:
- **Bubble Sort**: Good for teaching swapping mechanics; rarely used in practice
- **Selection Sort**: Minimizes number of swaps (one per pass); useful when swaps are expensive
- **Insertion Sort**: Best for nearly-sorted data or online sorting (data arriving one at a time)

In practice, for small arrays (< 50 elements), the differences are negligible. For large arrays, you'd use more advanced algorithms (Lesson 8).

---

### Q2: Why use a temp variable for swapping? Can't I swap in one line?

**A:** In Java, you need a temp variable to preserve one value while overwriting:
```java
int temp = a;  // Save 'a' before it's lost
a = b;         // Now 'a' has 'b's value
b = temp;      // Now 'b' has original 'a' value
```

Some languages support tuple unpacking (`a, b = b, a`), but Java requires the three-step swap. The temp variable ensures no data is lost.

---

### Q3: What does "in-place sorting" mean?

**A:** In-place sorting means the algorithm modifies the original array directly without creating a copy. The method has void return type because the sorted array is the same array you passed in - just rearranged.

**Benefits:** Memory efficient (no extra space needed)
**Trade-off:** Original data is lost (unless you make a copy before sorting)

---

### Q4: Why do all three algorithms have roughly the same speed (quadratic)?

**A:** All three use nested loops:
- Outer loop: n passes through the array
- Inner loop: up to n comparisons per pass
- Total operations: roughly n × n = n² (quadratic)

Even though they differ in details (swaps vs comparisons), the overall growth pattern is similar. That's why Lesson 8 teaches more efficient algorithms that avoid nested loops through recursion.

---

### Q5: Can I use these algorithms to sort in descending order?

**A:** Yes! Just reverse the comparison operator:
- Ascending: `if (array[j] > array[j + 1])` swap
- Descending: `if (array[j] < array[j + 1])` swap

The logic is the same - you're just defining "out of order" differently.

---

### Q6: Why is Insertion Sort faster on partially-sorted data?

**A:** Insertion Sort's inner loop only runs as long as elements need shifting. On nearly-sorted data, most elements are already close to their correct position, so the inner loop terminates quickly. Bubble Sort and Selection Sort always run their full inner loops regardless of data order.

---

### Q7: What's the connection between sorting and searching?

**A:** Binary search (Lesson 6) requires sorted data to work. Sorting is the "setup cost" that enables fast searching:
- Unsorted data: Must use linear search (slow for large data)
- Sorted data: Can use binary search (fast even for large data)

If you search multiple times, the cost of sorting once is worth the faster searches later. Exercise 3 demonstrates this workflow.

---

## Files in This Lesson

**Lesson Files (8 total):**
1. `Exercise01.java` - Bubble Sort Basics (Sol 254-277)
2. `Exercise02.java` - Selection Sort Implementation (Sol 278-293)
3. `Exercise03.java` - Insertion Sort and Integration (Sol 294-301)
4. `Exercise04_Extension.java` - Mission Timeline Optimization (Sol 302-305)
5. `MarsRoverSorting_REFERENCE_ONLY.java` - Complete reference implementation
6. `README.md` - This file (quick start and lesson overview)
7. `lesson07.md` - Comprehensive sorting algorithms tutorial
8. `package.bluej` - BlueJ project configuration

**Solution Files (in /solutions/lesson-07-sorting-algorithms/):**
1. `Exercise01_Solution.java` - Complete solution with WHY-focused comments
2. `Exercise02_Solution.java` - Complete solution with WHY-focused comments
3. `Exercise03_Solution.java` - Complete solution with WHY-focused comments
4. `Exercise04_Extension_Solution.java` - Complete solution with WHY-focused comments
5. `MarsRoverSorting_Solution.java` - Complete reference solution

---

## Getting Help

If you're stuck:

1. **Review Common Pitfalls:** Check the troubleshooting section above - 7 common issues with solutions
2. **Read lesson07.md:** The comprehensive tutorial explains every concept in detail with step-by-step traces
3. **Study the Reference Implementation:** `MarsRoverSorting_REFERENCE_ONLY.java` shows complete working code
4. **Use External Visualizers:** Watch the algorithms in action to understand their mechanics
5. **Trace by Hand:** Walk through your algorithm step-by-step on paper with a small array (5-6 elements)
6. **Test Small Examples:** Use the object bench to test your sort methods with small arrays
7. **Check Prerequisites:** Ensure you're comfortable with Lessons 1-6 concepts, especially arrays and nested loops

---

**Mars Mission Programming Academy**
*Lesson 7: Sorting Algorithms*
*Sol 254-305 - Organizing Mission Data*

---
