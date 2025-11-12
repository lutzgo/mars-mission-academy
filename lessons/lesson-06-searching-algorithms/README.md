# Lesson 6: Searching Algorithms

## Quick Start (5-Minute Overview)

**What You'll Learn:**
- **Linear Search**: Find items in unsorted data by checking each element sequentially
- **Binary Search**: Efficiently find items in sorted data by eliminating half the possibilities each step
- **Algorithm Selection**: Choose the right search strategy based on whether your data is sorted or unsorted
- **Three Return Patterns**: Return index (most flexible), boolean (existence check), or value

**Time Estimate:** 4-6 hours total across 4 exercises

**How to Begin:**
1. Read `lesson06.md` for comprehensive tutorial on searching algorithms
2. Complete Exercise 1 (Linear Search) to understand sequential searching
3. Complete Exercise 2 (Binary Search) to learn divide-and-conquer approach
4. Complete Exercise 3 (Algorithm Selection) to practice choosing the right algorithm
5. Complete Exercise 4 (Multi-Array Search Tool) to synthesize all concepts

---

## Lesson Overview

### Goals

By the end of this lesson, you will be able to:
- Implement linear search on unsorted arrays
- Implement binary search on sorted arrays
- Understand conceptually why binary search is faster ("checks every item" vs "eliminates half each step")
- Choose the appropriate search algorithm based on data characteristics
- Handle edge cases (item not found, empty arrays, boundary conditions)
- Integrate searching with arrays, methods, loops, and conditionals from previous lessons

### Sol Range

**Sol 213-253 (41 Sols)**

This lesson follows Lesson 5 (Sol 172-212) and prepares you for Lesson 7 (Sorting Algorithms).

### Prerequisites

Before starting this lesson, you should have completed:
- **Lesson 1**: Variables and Data Types (integer indices, boolean flags)
- **Lesson 2**: Conditionals and Decision Making (comparison operators, if-else logic)
- **Lesson 3**: Loops and Iteration (for loops for traversal, while loops for binary search)
- **Lesson 4**: Arrays and Data Collections (array indexing, array.length, traversal patterns)
- **Lesson 5**: Methods and Modular Programming (writing reusable search methods with parameters and return values)

### Core Concepts

**Two Search Algorithms:**
1. **Linear Search**: Works on unsorted data, checks each element sequentially, conceptually O(n)
2. **Binary Search**: Requires sorted data, eliminates half the possibilities each step, conceptually O(log n)

**Three Return Patterns:**
1. **Index-based** (primary): Returns position where item is found, or -1 if not found - most flexible
2. **Boolean** (secondary): Returns true if found, false if not - simple existence check
3. **Value** (tertiary): Returns the item itself if found, null if not - less common with arrays

**Key Integration:**
- Arrays for data storage (Lesson 4)
- Methods for reusable search functions (Lesson 5)
- Loops for traversal and boundaries (Lesson 3)
- Conditionals for comparison logic (Lesson 2)
- Variables for tracking indices and flags (Lesson 1)

---

## Exercise Summaries

### Exercise 1: Linear Search Basics
**Sol Range:** 213-220 (~7-8 Sols)
**Scaffolding:** Heavy (60% provided)
**Time Estimate:** 30-40 minutes

**Learning Focus:**
- Sequential array traversal with for loops
- Index-based return pattern (return i or -1)
- Early termination with break statement
- Boolean variant of linear search
- Handling "item not found" cases

**Mars Mission Scenario:**
Searching rover activity logs for anomalies. The logs are recorded chronologically as events happen (unsorted), so you must check each entry sequentially to find specific error codes or event types.

**Key Concept:** Linear search works on ANY data (sorted or unsorted) because it checks every element one by one.

---

### Exercise 2: Binary Search Implementation
**Sol Range:** 221-233 (~12-13 Sols)
**Scaffolding:** Moderate (40% provided)
**Time Estimate:** 45-60 minutes

**Learning Focus:**
- Divide-and-conquer algorithm pattern
- Mid-point calculation: `mid = (low + high) / 2`
- Boundary updates: `low = mid + 1` or `high = mid - 1`
- While loop condition: `low <= high`
- Sorted data requirement (critical!)
- Algorithm tracing for educational understanding

**Mars Mission Scenario:**
Locating resource coordinates in a sorted supply manifest. Resources are organized by ID number (sorted), allowing fast lookup using binary search.

**Key Concept:** Binary search requires sorted data but is much faster than linear search for large datasets (eliminates half the possibilities each step).

---

### Exercise 3: Algorithm Selection and Integration
**Sol Range:** 234-248 (~15 Sols)
**Scaffolding:** Light (20% provided)
**Time Estimate:** 45-60 minutes

**Learning Focus:**
- Conditional algorithm selection: if (isSorted) use binary, else use linear
- Comparing performance characteristics
- Understanding when to use which algorithm
- Why index-based returns are most flexible
- Integration of searching with decision-making (Lesson 2 concepts)

**Mars Mission Scenario:**
Equipment tracking system with mixed data. Equipment IDs are sorted (use binary search), but equipment names are unsorted (use linear search). You must choose the appropriate algorithm based on which field you're searching.

**Key Concept:** The best algorithm depends on data characteristics, not just performance. Binary search is faster but requires sorted data (setup cost).

---

### Exercise 4: Multi-Array Search Tool - Extension Challenge
**Sol Range:** 249-253 (~5 Sols)
**Scaffolding:** Minimal (10% provided)
**Time Estimate:** 50-70 minutes

**Learning Focus:**
- Open-ended mission-driven problem solving
- Combining search with filtering (Lesson 4 patterns)
- Multi-array data management
- Creative synthesis of all concepts
- Student-designed solution architecture

**Mars Mission Scenario:**
Environmental monitoring system tracking three arrays: temperature readings, radiation levels, and power consumption (all chronologically sorted). Build a search tool to locate anomalies across all three arrays, find readings above/below critical thresholds, and generate comprehensive environmental reports.

**Key Concept:** Real-world problems often require searching across multiple related datasets and combining search with other operations like filtering and counting.

---

## How to Use This Lesson

### Step-by-Step Workflow

1. **Read the Tutorial**
   - Open `lesson06.md` and read through the comprehensive searching algorithms tutorial
   - Pay special attention to the "Common Pitfalls" section
   - Study the visual diagrams showing how each algorithm works

2. **Complete Exercises in Order**
   - Start with Exercise 1 (Linear Search) - foundational concepts
   - Move to Exercise 2 (Binary Search) - introduces new complexity
   - Continue to Exercise 3 (Algorithm Selection) - integration and decision-making
   - Finish with Exercise 4 (Extension Challenge) - creative synthesis

3. **Test Your Code**
   - Compile each exercise in BlueJ after completing the TODOs
   - Run the main() method to see your search algorithms in action
   - Compare your output with the expected output block in comments
   - Use the reference implementation to check your understanding

4. **Answer Reflection Questions**
   - Each exercise ends with reflection questions
   - These promote metacognitive thinking about WHY, not just HOW
   - Consider your answers before moving to the next exercise

5. **Experiment and Explore**
   - Try searching for different values
   - Test edge cases (empty arrays, items not in array, items at boundaries)
   - Observe how many checks linear vs binary search requires

---

## Testing in BlueJ

### Compiling and Running

1. **Open the Project**
   - Launch BlueJ
   - Navigate to `lessons/lesson-06-searching-algorithms/`
   - BlueJ will load all class files

2. **Compile Each Exercise**
   - Click "Compile" button for Exercise01, Exercise02, etc.
   - Fix any syntax errors highlighted
   - Successful compilation means code is syntactically correct

3. **Run the main() Method**
   - Right-click on the class (e.g., Exercise01)
   - Select `void main(String[] args)`
   - Click OK to execute
   - Observe output in the Terminal window

4. **Interactive Method Testing (Object Bench)**
   - Right-click on a class and select "new Exercise01()"
   - This creates an object on the object bench
   - Right-click the object to invoke individual methods
   - Useful for testing specific search methods with custom data

5. **Using the Reference Implementation**
   - Compile and run `MarsRoverSearching_REFERENCE_ONLY`
   - Study the complete implementations
   - Use `demonstrateAllSearchConcepts()` to see all algorithms in action
   - Compare with your own implementations

---

## Troubleshooting Tips

### Common Pitfall 1: Binary Search Requires Sorted Data
**Problem:** Using binary search on unsorted arrays produces incorrect results.

**Example:**
```java
int[] unsortedData = {45, 12, 88, 3, 67};
int index = binarySearch(unsortedData, 12);  // WRONG! Array not sorted
// Returns -1 (not found) even though 12 is in the array
```

**Solution:** Always verify data is sorted before using binary search. Exercise 2 demonstrates this explicitly. If data is unsorted, use linear search or sort first (sorting covered in Lesson 7).

---

### Common Pitfall 2: Off-by-One Errors in Binary Search
**Problem:** Incorrect mid-point calculation or boundary updates cause infinite loops or missed items.

**Example (WRONG):**
```java
while (low <= high) {
    int mid = (low + high) / 2;
    if (array[mid] < target) {
        low = mid;  // WRONG! Should be mid + 1
    } else {
        high = mid;  // WRONG! Should be mid - 1
    }
}
```

**Solution:** Always use `low = mid + 1` and `high = mid - 1` when updating boundaries. Java's integer division handles the mid-point calculation correctly.

---

### Common Pitfall 3: Failing to Handle "Not Found" Cases
**Problem:** Method doesn't return proper sentinel value when item doesn't exist.

**Example (WRONG):**
```java
public int linearSearch(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            return i;
        }
    }
    // WRONG! No return statement for "not found"
}
```

**Solution:** Always include a return statement after the loop:
- Index-based: `return -1;`
- Boolean: `return false;`
- Value: `return null;` (for objects)

---

### Common Pitfall 4: Infinite Loops from Wrong Mid-Point Updates
**Problem:** Binary search never terminates because boundaries don't converge.

**Example (WRONG):**
```java
while (low <= high) {
    int mid = (low + high) / 2;
    if (array[mid] > target) {
        high = mid;  // WRONG! Loop may never terminate
    } else {
        low = mid;   // WRONG! Loop may never terminate
    }
}
```

**Solution:** Use `mid + 1` and `mid - 1` (not just `mid`) when updating boundaries. This ensures the search space shrinks each iteration.

---

### Common Pitfall 5: Using == Instead of .equals() for Strings
**Problem:** String comparison fails because == checks reference equality, not value equality.

**Example (WRONG):**
```java
if (names[i] == "Mars") {  // WRONG! Compares references, not values
    return i;
}
```

**Solution:** Use `.equals()` for String/Object comparisons in Java:
```java
if (names[i].equals("Mars")) {  // CORRECT! Compares values
    return i;
}
```

---

### Common Pitfall 6: Ignoring Return Values
**Problem:** Calling search method but not capturing or using the result.

**Example (WRONG):**
```java
linearSearch(data, target);  // WRONG! Result is lost
```

**Solution:** Always capture the return value:
```java
int index = linearSearch(data, target);
if (index != -1) {
    System.out.println("Found at index: " + index);
} else {
    System.out.println("Not found");
}
```

---

### Common Pitfall 7: Confusing Low and High Index Updates
**Problem:** Moving the wrong boundary based on comparison result.

**Example (WRONG):**
```java
if (array[mid] < target) {
    high = mid - 1;  // WRONG! Should update low, not high
}
```

**Solution:** Remember the logic:
- If `array[mid] < target`: Target is in upper half, so `low = mid + 1`
- If `array[mid] > target`: Target is in lower half, so `high = mid - 1`
- If `array[mid] == target`: Found it, return `mid`

---

### Common Pitfall 8: Mutating Arrays During Search
**Problem:** Accidentally modifying array while searching.

**Example (WRONG):**
```java
for (int i = 0; i < array.length; i++) {
    if (array[i] = target) {  // WRONG! Assignment instead of comparison
        return i;
    }
}
```

**Solution:** Use comparison operators (`==`, `>`, `<`), not assignment (`=`):
```java
if (array[i] == target) {  // CORRECT! Comparison, not assignment
    return i;
}
```

---

## What's Next

### Lesson 7: Sorting Algorithms

In this lesson, you learned how to efficiently search through **sorted** data using binary search. But where does sorted data come from?

**Lesson 7 teaches you:**
- How to transform unsorted data into sorted data
- Multiple sorting algorithms (Bubble Sort, Selection Sort, Insertion Sort)
- When to use which sorting algorithm
- How sorting and searching work together

**Why this matters:** Binary search is incredibly powerful, but it requires sorted data. Once you master sorting in Lesson 7, you'll have complete control over data organization and searching.

**Preview:** After Lesson 7, you'll be able to take ANY data, sort it efficiently, and then search it using binary search - a powerful combination for data management on Mars!

---

## Sol Numbering Reference Table

| Exercise | Sol Range | Duration | Scaffolding | Focus |
|----------|-----------|----------|-------------|-------|
| Exercise 1 | 213-220 | ~7-8 Sols | 60% (Heavy) | Linear Search basics, sequential traversal |
| Exercise 2 | 221-233 | ~12-13 Sols | 40% (Moderate) | Binary Search, divide-and-conquer, sorted requirement |
| Exercise 3 | 234-248 | ~15 Sols | 20% (Light) | Algorithm selection, integration, decision-making |
| Exercise 4 | 249-253 | ~5 Sols | 10% (Minimal) | Multi-array search, open-ended challenge |
| **Total** | **213-253** | **41 Sols** | Progressive | **Complete searching concepts** |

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

- [ ] Read lesson06.md comprehensive tutorial
- [ ] Completed Exercise 1: Linear Search Basics
  - [ ] All TODOs implemented
  - [ ] Code compiles without errors
  - [ ] Output matches expected format
  - [ ] Reflection questions answered
- [ ] Completed Exercise 2: Binary Search Implementation
  - [ ] All TODOs implemented
  - [ ] Code compiles without errors
  - [ ] Binary search trace works correctly
  - [ ] Sorted data requirement understood
  - [ ] Reflection questions answered
- [ ] Completed Exercise 3: Algorithm Selection
  - [ ] All TODOs implemented
  - [ ] Code compiles without errors
  - [ ] Can choose appropriate algorithm based on data
  - [ ] Understand index return flexibility
  - [ ] Reflection questions answered
- [ ] Completed Exercise 4: Multi-Array Search Tool
  - [ ] All TODOs implemented
  - [ ] Code compiles without errors
  - [ ] Multi-array search working
  - [ ] Environmental report generated
  - [ ] Reflection questions answered
- [ ] Tested all exercises in BlueJ
- [ ] Understand conceptual difference between O(n) and O(log n)
- [ ] Can explain when to use linear vs binary search
- [ ] Can handle edge cases (not found, empty arrays, boundaries)
- [ ] Ready to proceed to Lesson 7: Sorting Algorithms

---

## Common Questions FAQ

### Q1: When should I use linear search vs binary search?

**A:** Use linear search when:
- Data is unsorted (binary search won't work)
- Dataset is small (performance difference negligible)
- You're only searching once (sorting overhead not worth it)

Use binary search when:
- Data is already sorted
- Dataset is large (binary search much faster)
- You'll search multiple times (sorting cost amortized)

---

### Q2: Why return -1 for "not found" instead of 0 or null?

**A:** Index 0 is a valid array position (first element). Returning 0 would be ambiguous - does it mean "found at first position" or "not found"? We use -1 as a sentinel value because -1 is not a valid array index, making it clearly distinguishable from any actual position.

---

### Q3: What if there are multiple occurrences of the target value?

**A:** Linear search returns the **first** occurrence (lowest index) because it scans left to right. Binary search returns **any** occurrence (whichever mid-point finds it first). If you need to find all occurrences, you'd use linear search to check every element, or use binary search to find one, then scan nearby indices.

---

### Q4: How do I handle empty arrays?

**A:** Both algorithms handle empty arrays gracefully:
- Linear search: The for loop condition `i < array.length` is false when length is 0, so the loop never executes, and the method returns -1 (not found).
- Binary search: When length is 0, `high = array.length - 1` becomes -1, making `low > high` immediately, so the while loop never executes, and the method returns -1.

---

### Q5: Can I use binary search on arrays sorted in descending order?

**A:** Yes! You just need to reverse the comparison logic. When `array[mid] > target`, the target is in the **upper** half (not lower), so you'd update `low = mid + 1` instead of `high = mid - 1`. Exercise 3 hints at this pattern.

---

### Q6: Why does binary search use while loops instead of for loops?

**A:** Binary search doesn't know ahead of time how many iterations it will need - it depends on where the target is. The search continues while `low <= high` (dynamic condition), making while loops more natural. Linear search uses for loops because it traverses the entire array (fixed iterations).

---

### Q7: What's the difference between searching and filtering?

**A:** Searching finds a **specific item** (one result or "not found"). Filtering finds **all items** that match a condition (zero or more results). Exercise 4 combines both: you search for specific thresholds and filter to find all items exceeding them.

---

## Files in This Lesson

**Lesson Files (8 total):**
1. `Exercise01.java` - Linear Search Basics (Sol 213-220)
2. `Exercise02.java` - Binary Search Implementation (Sol 221-233)
3. `Exercise03.java` - Algorithm Selection and Integration (Sol 234-248)
4. `Exercise04_Extension.java` - Multi-Array Search Tool (Sol 249-253)
5. `MarsRoverSearching_REFERENCE_ONLY.java` - Complete reference implementation
6. `README.md` - This file (quick start and lesson overview)
7. `lesson06.md` - Comprehensive searching algorithms tutorial
8. `package.bluej` - BlueJ project configuration

**Solution Files (in /solutions/lesson-06-searching-algorithms/):**
1. `Exercise01_Solution.java` - Complete solution with WHY-focused comments
2. `Exercise02_Solution.java` - Complete solution with WHY-focused comments
3. `Exercise03_Solution.java` - Complete solution with WHY-focused comments
4. `Exercise04_Extension_Solution.java` - Complete solution with WHY-focused comments
5. `MarsRoverSearching_Solution.java` - Complete reference solution

**Visual Assets (referenced in lesson06.md):**
- `linear-search-diagram.png` - Sequential traversal visualization
- `binary-search-visualization.png` - Divide-and-conquer visualization
- `search-algorithm-comparison.png` - Performance comparison
- `exercise-flow-diagram.png` - 4-exercise pedagogical progression

---

## Getting Help

If you're stuck:

1. **Review Common Pitfalls:** Check the troubleshooting section above - 8 common issues with solutions
2. **Read lesson06.md:** The comprehensive tutorial explains every concept in detail
3. **Study the Reference Implementation:** `MarsRoverSearching_REFERENCE_ONLY.java` shows complete working code
4. **Test Small Examples:** Use the object bench to test your search methods with small arrays
5. **Trace by Hand:** Walk through your algorithm step-by-step on paper
6. **Check Prerequisites:** Ensure you're comfortable with Lessons 1-5 concepts

---

**Mars Mission Programming Academy**
*Lesson 6: Searching Algorithms*
*Sol 213-253 - Searching for Success*

---
