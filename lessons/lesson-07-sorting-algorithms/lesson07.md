# Lesson 7: Sorting Algorithms - Comprehensive Tutorial

================================================================================
     MARS MISSION PROGRAMMING ACADEMY - LESSON 07: SORTING ALGORITHMS
                         TASK PRIORITIZATION & DATA ORGANIZATION
================================================================================
        [o==o]              SOL 254-305 (52 SOLS)
                      Priority Management | Efficient Ordering
================================================================================

## Mission Brief: Prioritizing Mission Tasks

**Mission Context:**

Welcome to Sol 254 of your Mars Mission Programming journey. You've mastered variables, conditionals, loops, arrays, methods, and searching algorithms. Now you face a critical operational challenge: **organizing unsorted mission data**.

Your Mars habitat generates thousands of data points daily:
- Task priorities that need ordering by urgency
- Supply inventories that must be organized by ID for quick retrieval
- Sensor readings that require sorting before binary search lookup
- Mission timeline events that need chronological arrangement

**The Challenge:**

Unsorted data is chaos. Mission Control can't efficiently find the most urgent task. Supply teams waste time searching through unorganized crates. Sensor analysis fails when data isn't prepared for binary search.

**Your Mission:**

Learn three foundational sorting algorithms to bring order to chaos:
1. **Bubble Sort**: Master the mechanics of pairwise comparison and swapping
2. **Selection Sort**: Understand how to find minima and build sorted boundaries
3. **Insertion Sort**: Learn incremental sorting with element shifting

By Sol 305, you'll have complete control over data organization, enabling efficient operations and preparing datasets for the fast binary search techniques you mastered in Lesson 6.

---

## Table of Contents

1. [Core Concepts](#core-concepts)
2. [What is Sorting?](#what-is-sorting)
3. [In-Place vs Copy-Based Sorting](#in-place-vs-copy-based-sorting)
4. [Comparison-Based Sorting Overview](#comparison-based-sorting-overview)
5. [Bubble Sort](#bubble-sort)
6. [Selection Sort](#selection-sort)
7. [Insertion Sort](#insertion-sort)
8. [Conceptual Complexity Discussion](#conceptual-complexity-discussion)
9. [Algorithm Comparison](#algorithm-comparison)
10. [Integration with Searching](#integration-with-searching)
11. [Common Pitfalls](#common-pitfalls)
12. [Helper Methods](#helper-methods)
13. [In-Place Sorting Approach](#in-place-sorting-approach)
14. [Step-by-Step Algorithm Traces](#step-by-step-algorithm-traces)
15. [Forward References](#forward-references)
16. [Testing Strategies](#testing-strategies)
17. [Glossary](#glossary)
18. [Integration with Previous Lessons](#integration-with-previous-lessons)
19. [Mars Mission Scenarios](#mars-mission-scenarios)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Core Concepts

### What is Sorting?

<!-- PLACEHOLDER: Detailed explanation of sorting concept -->
- Definition: Arranging data in a specific order (ascending or descending)
- Purpose: Enable efficient searching, improve data readability, organize by priority
- Real-world examples: Alphabetical lists, chronological timelines, priority queues
- Mars mission context: Organize tasks, inventory, sensor data, timelines

**Key Points:**
- Sorting transforms unsorted data into ordered data
- Multiple algorithms exist with different trade-offs
- Choice depends on data characteristics and requirements
- Sorted data enables binary search (Lesson 6 connection)


[ASCII Diagram Description: Before and after sorting transformation showing unsorted array becoming ordered array.]

Before Sorting (Chaotic):
  [ 64 | 34 | 25 | 12 | 22 | 90 ]
   Mission priorities logged as discovered - no order

                    |
                    | SORTING
                    v

After Sorting (Organized):
  [ 12 | 22 | 25 | 34 | 64 | 90 ]
   Priorities ordered - most urgent to least urgent

**Caption:** Sorting brings order to data, enabling efficient mission operations.

---

### In-Place vs Copy-Based Sorting

<!-- PLACEHOLDER: Explanation of in-place modification vs copying -->

**In-Place Sorting (Used in this lesson):**
- Modifies the original array directly
- No additional array created
- Memory efficient
- Original data is lost (rearranged)
- Method signature: `public void sortMethod(int[] array)`

**Copy-Based Sorting (Not used in this lesson):**
- Creates a new sorted array
- Preserves original array unchanged
- Uses more memory
- Method signature: `public int[] sortMethod(int[] array)`

**Educational Remark:**
Real-world systems sometimes make copies of arrays to preserve the original data. For learning purposes, we focus on in-place sorting to understand the fundamental algorithms. In production code, you might use `Arrays.copyOf()` to create a copy before sorting if you need to keep the original.

---

### Comparison-Based Sorting Overview

<!-- PLACEHOLDER: Overview of comparison-based algorithms -->

**What is Comparison-Based Sorting?**
- Algorithms that order elements by comparing them with each other
- Use comparison operators: `>`, `<`, `>=`, `<=`, `==`
- All three algorithms in this lesson are comparison-based
- Works with any data type that supports comparison

**General Pattern:**
1. Compare two elements
2. Determine if they're in correct order
3. Take action (swap, shift, or move to next comparison)
4. Repeat until entire array is sorted

**Three Algorithms, Three Approaches:**
- **Bubble Sort**: Compare adjacent pairs, swap if out of order
- **Selection Sort**: Find minimum, place in correct position
- **Insertion Sort**: Insert each element into sorted portion

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Bubble Sort

### Algorithm Explanation

**Core Mechanism:** Pairwise comparison and swapping

**How it Works:**
1. Compare adjacent elements (array[j] and array[j+1])
2. If they're out of order, swap them
3. Repeat for all adjacent pairs
4. After one complete pass, largest element "bubbles" to the end
5. Repeat passes until array is sorted

**Why "Bubble"?**
Larger values gradually "bubble up" toward the end of the array with each pass, like bubbles rising in water.

**Visual Concept:**
```
Pass 1: [42, 89, 61, 105, 73, 58]
         ↓   ↓
        Compare each adjacent pair, swap if out of order
        Result: Largest (105) bubbles to end

Pass 2: [42, 61, 73, 58, 89, 105]
        Continue until fully sorted
```


[ASCII Diagram Description: Bubble sort step-by-step showing one complete pass with adjacent element comparisons and swaps, largest element bubbling to end.]

Initial Array:    [ 64 | 34 | 25 | 12 | 22 ]

Pass 1 - Step 1:  [ 64 | 34 | 25 | 12 | 22 ]
                    ^^   ^^
Compare 64 > 34, SWAP

Pass 1 - Step 2:  [ 34 | 64 | 25 | 12 | 22 ]
                         ^^   ^^
Compare 64 > 25, SWAP

Pass 1 - Step 3:  [ 34 | 25 | 64 | 12 | 22 ]
                              ^^   ^^
Compare 64 > 12, SWAP

Pass 1 - Step 4:  [ 34 | 25 | 12 | 64 | 22 ]
                                   ^^   ^^
Compare 64 > 22, SWAP

Pass 1 - Step 5:  [ 34 | 25 | 12 | 22 | 64 ]
                                        ^^
Result: Largest element (64) has "bubbled" to the end!

**Caption:** Each pass bubbles the largest unsorted element to its final position through adjacent comparisons.

### Step-by-Step Trace

<!-- PLACEHOLDER: Complete Bubble Sort trace with intermediate states -->

**Initial Array:** `[42, 89, 61, 105, 73, 58]`

**Pass 1:**
- Compare 42 and 89: In order, no swap → `[42, 89, 61, 105, 73, 58]`
- Compare 89 and 61: Out of order, swap → `[42, 61, 89, 105, 73, 58]`
- Compare 89 and 105: In order, no swap → `[42, 61, 89, 105, 73, 58]`
- Compare 105 and 73: Out of order, swap → `[42, 61, 89, 73, 105, 58]`
- Compare 105 and 58: Out of order, swap → `[42, 61, 89, 73, 58, 105]`
- **Result after Pass 1:** `[42, 61, 89, 73, 58, 105]` - Largest element (105) in position

**Pass 2:**
- Similar process, second-largest (89) bubbles to position
- **Result after Pass 2:** `[42, 61, 73, 58, 89, 105]`

**Continue until sorted...**

**Final Sorted Array:** `[42, 58, 61, 73, 89, 105]`

### Code Example

<!-- PLACEHOLDER: Bubble Sort code with WHY-focused comments -->

```java
public void bubbleSort(int[] array) {
    // Outer loop: Number of passes through array
    // WHY: Each pass bubbles one element to its correct position
    for (int i = 0; i < array.length - 1; i++) {

        // Inner loop: Pairwise comparisons for this pass
        // WHY: We compare adjacent elements and swap if out of order
        // Note: length - i - 1 because last i elements are already sorted
        for (int j = 0; j < array.length - i - 1; j++) {

            // Compare adjacent elements
            // WHY: Ascending order means left should be ≤ right
            if (array[j] > array[j + 1]) {
                // Elements out of order, swap them
                swap(array, j, j + 1);
            }
        }
    }
}
```

### Conceptual Complexity

**Intuitive Understanding:**
"Bubble Sort checks every pair again and again, so it's slow for big lists."

**Why Quadratic Growth?**
- Outer loop runs n-1 times (number of passes)
- Inner loop runs up to n-1 comparisons per pass
- Total comparisons: roughly n × n = n² (quadratic)

**Practical Implications:**
- Small arrays (< 50 elements): Performance is fine
- Large arrays (1000+ elements): Becomes noticeably slow
- Doubling data size roughly quadruples the work

### When to Use Bubble Sort

**Good For:**
- Teaching swapping mechanics (educational value)
- Very small datasets where simplicity matters
- Nearly-sorted data with optimization (early termination)

**Not Good For:**
- Large datasets (too slow)
- Production systems (better algorithms available)
- Performance-critical applications

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Selection Sort

### Algorithm Explanation

**Core Mechanism:** Finding minimum element and placing it in position

**How it Works:**
1. Divide array into sorted and unsorted portions (initially sorted portion is empty)
2. Find minimum element in unsorted portion
3. Swap minimum with first element of unsorted portion
4. Grow sorted portion by one, shrink unsorted portion by one
5. Repeat until entire array is sorted

**Why "Selection"?**
You repeatedly **select** the minimum element from the unsorted portion and place it at the boundary.

**Visual Concept:**
```
Initial: [305, 102, 458, 201, 389, 156]
          ↑                            (sorted boundary)

Pass 1: Find min (102), swap with first
        [102 | 305, 458, 201, 389, 156]
             ↑                         (boundary moved)

Pass 2: Find min in unsorted (156), swap
        [102, 156 | 458, 201, 389, 305]
                  ↑                    (boundary moved)

Continue until sorted...
```


[ASCII Diagram Description: Selection sort visualization showing finding minimum in unsorted portion and growing sorted boundary through multiple passes.]

Initial Array:    [ 305 | 102 | 458 | 201 | 389 | 156 ]
                    ^       ^
                    |       |
Sorted: [ ]        Find minimum (102)
Unsorted: All elements

Pass 1 Complete:  [ 102 | 305 | 458 | 201 | 389 | 156 ]
                    ^^^^
Sorted: [102]      Minimum swapped to front
Unsorted: Rest

Pass 2 - Finding:  [ 102 | 305 | 458 | 201 | 389 | 156 ]
                           ^                       ^^^^
                           |         Minimum is 156 -->
Sorted: [102]      Scan unsorted portion
Unsorted: [305, 458, 201, 389, 156]

Pass 2 Complete:  [ 102 | 156 | 458 | 201 | 389 | 305 ]
                    ^^^^^^^^^^
Sorted: [102, 156]     Minimum swapped to boundary
Unsorted: Rest

Pass 3 Complete:  [ 102 | 156 | 201 | 458 | 389 | 305 ]
                    ^^^^^^^^^^^^^^^^^^^^
Sorted portion grows    Unsorted shrinks

**Caption:** Selection Sort builds a sorted region by repeatedly selecting the minimum from the unsorted portion.

### Step-by-Step Trace

<!-- PLACEHOLDER: Complete Selection Sort trace showing sorted boundary growth -->

**Initial Array:** `[305, 102, 458, 201, 389, 156]`

**Pass 1:**
- Sorted portion: `[]` (empty)
- Unsorted portion: `[305, 102, 458, 201, 389, 156]`
- Find minimum: 102 at index 1
- Swap with first unsorted (index 0)
- **Result:** `[102, 305, 458, 201, 389, 156]` (sorted: 1 element)

**Pass 2:**
- Sorted portion: `[102]`
- Unsorted portion: `[305, 458, 201, 389, 156]`
- Find minimum: 156 at index 5
- Swap with first unsorted (index 1)
- **Result:** `[102, 156, 458, 201, 389, 305]` (sorted: 2 elements)

**Continue until sorted...**

**Final Sorted Array:** `[102, 156, 201, 305, 389, 458]`

### Code Example

<!-- PLACEHOLDER: Selection Sort code with WHY-focused comments -->

```java
public void selectionSort(int[] array) {
    // Outer loop: Establish sorted boundary
    // WHY: Each iteration grows the sorted portion by one element
    for (int i = 0; i < array.length - 1; i++) {

        // Assume first unsorted element is minimum
        int minIndex = i;

        // Inner loop: Find actual minimum in unsorted portion
        // WHY: We need to find the smallest element to place at boundary
        for (int j = i + 1; j < array.length; j++) {
            if (array[j] < array[minIndex]) {
                minIndex = j;  // Found new minimum
            }
        }

        // Swap minimum with first unsorted element
        // WHY: This grows the sorted portion and maintains order
        if (minIndex != i) {  // Only swap if necessary
            swap(array, i, minIndex);
        }
    }
}
```

### Conceptual Complexity

**Intuitive Understanding:**
"Selection Sort searches the entire unsorted portion each pass to find the minimum."

**Why Quadratic Growth?**
- Outer loop runs n-1 times (growing sorted boundary)
- Inner loop searches unsorted portion (n, n-1, n-2, ... comparisons)
- Total comparisons: roughly n × n = n² (quadratic)

**Practical Implications:**
- Fewer swaps than Bubble Sort (one per pass)
- Same number of comparisons (still quadratic)
- Useful when swaps are expensive operations

### When to Use Selection Sort

**Good For:**
- Minimizing number of swaps (one per pass)
- Small datasets
- Scenarios where writes are expensive (swaps cost more than comparisons)

**Not Good For:**
- Large datasets (quadratic growth)
- Scenarios where comparison is expensive
- Nearly-sorted data (doesn't benefit like Insertion Sort)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Insertion Sort

### Algorithm Explanation

**Core Mechanism:** Incremental sorting by inserting elements into sorted portion

**How it Works:**
1. Start with first element as "sorted portion" (trivially sorted)
2. Take next element from unsorted portion
3. Shift elements in sorted portion right to make room
4. Insert element into correct position
5. Repeat until all elements inserted

**Why "Insertion"?**
You repeatedly **insert** each element into its correct position within the already-sorted portion.

**Visual Concept:**
```
Initial: [42.5, 38.1, 45.2, 39.8, 43.6, 40.2]
          ↑
          Sorted portion (1 element)

Insert 38.1: Shift 42.5 right, insert 38.1
             [38.1, 42.5 | 45.2, 39.8, 43.6, 40.2]
                         ↑
                         Sorted portion (2 elements)

Insert 45.2: Already in position (no shift needed)
             [38.1, 42.5, 45.2 | 39.8, 43.6, 40.2]
                                ↑
                                Sorted portion (3 elements)

Continue until all inserted...
```


[ASCII Diagram Description: Insertion sort process showing element being inserted into sorted portion with elements shifting to make space.]

Initial Array:    [ 42 | 38 | 45 | 39 | 43 ]
                    ^^
Sorted: [42]       Start: First element is sorted
Unsorted: Rest

Insert 38:        [ 42 | 38 | 45 | 39 | 43 ]
                    ^^   ^^
                    |     |
                    Take 38 from unsorted portion

Shifting:         [ 42 | 42 | 45 | 39 | 43 ]
                    ^^   ^^
                    |    Shift 42 right
                    |
Insert 38 here -> [ 38 | 42 | 45 | 39 | 43 ]
                    ^^^^^^^^^^
Sorted: [38, 42]   38 inserted into correct position

Insert 45:        [ 38 | 42 | 45 | 39 | 43 ]
                    ^^^^^^^^^^   ^^
                    Already sorted - 45 > 42, no shift needed
Sorted: [38, 42, 45]

Insert 39:        [ 38 | 42 | 45 | 39 | 43 ]
                    ^^^^^^^^^^   ^^
Shift 45 and 42 right, insert 39
Result:           [ 38 | 39 | 42 | 45 | 43 ]
                    ^^^^^^^^^^^^^^
Sorted: [38, 39, 42, 45]

**Caption:** Insertion Sort grows the sorted portion by inserting each element into its correct position, shifting others to make space.

### Step-by-Step Trace

<!-- PLACEHOLDER: Complete Insertion Sort trace showing insertions -->

**Initial Array:** `[42.5, 38.1, 45.2, 39.8, 43.6, 40.2]`

**Start:**
- Sorted portion: `[42.5]` (first element, trivially sorted)
- Unsorted portion: `[38.1, 45.2, 39.8, 43.6, 40.2]`

**Insert 38.1:**
- Compare with 42.5: 38.1 < 42.5, so shift 42.5 right
- Insert 38.1 at beginning
- **Result:** `[38.1, 42.5, 45.2, 39.8, 43.6, 40.2]`

**Insert 45.2:**
- Compare with 42.5: 45.2 > 42.5, already in position
- No shifts needed
- **Result:** `[38.1, 42.5, 45.2, 39.8, 43.6, 40.2]`

**Insert 39.8:**
- Compare with 45.2: 39.8 < 45.2, shift 45.2 right
- Compare with 42.5: 39.8 < 42.5, shift 42.5 right
- Compare with 38.1: 39.8 > 38.1, insert after 38.1
- **Result:** `[38.1, 39.8, 42.5, 45.2, 43.6, 40.2]`

**Continue until all inserted...**

**Final Sorted Array:** `[38.1, 39.8, 40.2, 42.5, 43.6, 45.2]`

### Code Example

<!-- PLACEHOLDER: Insertion Sort code with WHY-focused comments -->

```java
public void insertionSort(int[] array) {
    // Outer loop: Take each element from unsorted portion
    // WHY: We build sorted portion incrementally, one element at a time
    for (int i = 1; i < array.length; i++) {

        // Save current element to insert
        int currentValue = array[i];
        int j = i - 1;

        // Inner loop: Shift elements right to make room
        // WHY: We need to move larger elements right until we find correct position
        while (j >= 0 && array[j] > currentValue) {
            array[j + 1] = array[j];  // Shift right
            j--;
        }

        // Insert current value into correct position
        // WHY: j+1 is the spot we just made room for
        array[j + 1] = currentValue;
    }
}
```

### Efficiency on Partially-Sorted Data

**Key Insight:**
Insertion Sort's inner loop only runs as long as shifting is needed. On nearly-sorted data, most elements are already close to position, so the inner loop terminates quickly.

**Example:**
- Nearly sorted: `[10, 20, 25, 30, 22, 40]` → Only 22 needs shifting
- Reverse sorted: `[40, 30, 20, 10]` → Every element needs maximum shifting

**When to Use:**
- Data is already partially sorted
- Online sorting (data arrives one element at a time)
- Small datasets where simplicity and adaptability matter

### Conceptual Complexity

**Intuitive Understanding:**
"Insertion Sort shifts elements until the correct position is found for each insertion."

**Why Quadratic Growth?**
- Outer loop runs n-1 times (inserting each element)
- Inner loop shifts up to i elements per insertion
- Worst case: roughly n × n = n² (quadratic)
- Best case (already sorted): Only n comparisons (no shifts)

**Practical Implications:**
- Adaptive: Performance improves on nearly-sorted data
- Best of the three for partially-sorted data
- Still quadratic in worst case

### When to Use Insertion Sort

**Good For:**
- Nearly-sorted data (adaptive performance)
- Small datasets
- Online sorting (elements arrive one at a time)
- Stable sort requirement (preserves order of equal elements)

**Not Good For:**
- Reverse-sorted data (worst case)
- Large completely-unsorted datasets
- When consistent performance needed regardless of input order

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Conceptual Complexity Discussion

<!-- PLACEHOLDER: Intuitive explanation of quadratic growth -->

### Why Do Nested Loops Lead to Quadratic Growth?

**Visual Understanding:**

Think of sorting as checking combinations:
- With 4 elements, you might check up to 4 × 4 = 16 combinations
- With 8 elements, you might check up to 8 × 8 = 64 combinations
- Doubling elements roughly quadruples the work

**Nested Loop Structure:**
```java
for (int i = 0; i < n; i++) {           // Runs n times
    for (int j = 0; j < n; j++) {       // Runs n times per outer loop
        // Some operation
    }
}
// Total operations: n × n = n² (quadratic)
```

### Introducing "Quadratic" as Vocabulary

**Casual Introduction:**

We call this "quadratic growth" because the work grows roughly like the square of the input size. If you have twice as much data, you do about four times as much work (2² = 4). Three times the data means about nine times the work (3² = 9).

**No Formal Math:**
- We're not doing mathematical proofs or formal Big-O notation
- Focus is on intuitive understanding: "Why are nested loops slow?"
- The word "quadratic" is just vocabulary to describe the pattern

**Practical Implications:**

| Array Size | Approximate Comparisons |
|------------|------------------------|
| 10 elements | ~100 comparisons |
| 100 elements | ~10,000 comparisons |
| 1,000 elements | ~1,000,000 comparisons |

Notice how the work explodes as data grows!

### Small vs Large Datasets

**Small Arrays (< 50 elements):**
- Performance difference between algorithms is negligible
- Simplicity and code clarity matter more
- Any of the three algorithms work fine

**Large Arrays (1000+ elements):**
- Quadratic algorithms become noticeably slow
- More efficient algorithms needed (Merge Sort, Quick Sort in Lesson 8)
- The "right" algorithm matters for performance

### Preview: More Efficient Algorithms

**Looking Ahead to Lesson 8:**

The sorting algorithms in this lesson are quadratic because they use nested loops. More advanced algorithms like Merge Sort and Quick Sort use **divide-and-conquer** strategies with recursion to achieve better performance (conceptually closer to "n log n" rather than "n²").

**Why Learn Quadratic Sorts First?**
- Build intuition for swapping, comparing, and shifting
- Understand problem before learning optimization
- Simpler to trace and understand
- Foundation for appreciating why advanced algorithms matter

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Algorithm Comparison

<!-- PLACEHOLDER: Side-by-side comparison of all three algorithms -->


[ASCII Diagram Description: Comparison table showing characteristics of bubble sort, selection sort, and insertion sort including time complexity, stability, and best use cases.]

+==============================================================================+
|                   SORTING ALGORITHM COMPARISON TABLE                         |
+==============================================================================+
| Characteristic     | Bubble Sort    | Selection Sort | Insertion Sort    |
+------------------------------------------------------------------------------+
| Core Mechanism     | Pairwise swap  | Find minimum   | Insert into       |
|                    | adjacent elems | place at front | sorted portion    |
+------------------------------------------------------------------------------+
| Comparisons        | ~n²            | ~n²            | ~n² (best: n)     |
+------------------------------------------------------------------------------+
| Swaps/Shifts       | Many (up to n²)| Few (n-1 swaps)| Many (up to n²)   |
+------------------------------------------------------------------------------+
| Best Case          | Quadratic      | Quadratic      | Linear (sorted)   |
+------------------------------------------------------------------------------+
| Worst Case         | Quadratic      | Quadratic      | Quadratic         |
+------------------------------------------------------------------------------+
| Partially-Sorted   | No benefit     | No benefit     | SIGNIFICANT       |
| Data Advantage     |                |                | BENEFIT           |
+------------------------------------------------------------------------------+
| Memory Usage       | In-place (O(1))| In-place (O(1))| In-place (O(1))   |
+------------------------------------------------------------------------------+
| Stable?            | Yes*           | No             | Yes               |
|                    | (*if careful)  |                |                   |
+------------------------------------------------------------------------------+
| When to Use        | Teaching only  | Minimize swaps | Nearly-sorted     |
|                    |                |                | data              |
+------------------------------------------------------------------------------+
| Large Datasets     | NOT recommended| NOT recommended| NOT recommended   |
| (1000+ elements)   |                |                |                   |
+==============================================================================+

**STABILITY EXPLANATION:**
Stable = preserves relative order of equal elements
Example: [(5, "A"), (3, "B"), (5, "C")] remains [(3, "B"), (5, "A"), (5, "C")]
         Notice "A" still before "C" (both have value 5)

**Caption:** Choose your algorithm based on data characteristics and performance needs.

### Characteristics Detail

**Number of Comparisons:**
- All three algorithms compare roughly n² element pairs in worst case
- Insertion Sort adapts: only n comparisons if data already sorted

**Number of Swaps:**
- Bubble Sort: Many swaps (every out-of-order pair)
- Selection Sort: Minimal swaps (one per pass, exactly n-1 total)
- Insertion Sort: Many shifts (similar to swaps, but implemented differently)

**Best/Worst Case Behaviors:**
- **Bubble Sort**: Always roughly quadratic (can optimize with early termination flag)
- **Selection Sort**: Always searches entire unsorted portion (no best case)
- **Insertion Sort**: Best case is linear (already sorted), worst is quadratic (reverse sorted)

### When to Choose Each Algorithm

**Choose Bubble Sort when:**
- Teaching swapping mechanics to beginners
- Code simplicity is paramount (very small datasets)
- Never in production (better alternatives always exist)

**Choose Selection Sort when:**
- Swaps are expensive (writing to array costs more than reading)
- You want predictable number of swaps (exactly n-1)
- Dataset is small and consistency matters more than speed

**Choose Insertion Sort when:**
- Data is partially sorted or nearly sorted
- Online sorting (elements arrive one at a time)
- Small datasets where adaptability is beneficial
- Stable sort is required

**Choose None of These (Use Lesson 8 algorithms) when:**
- Dataset is large (1000+ elements)
- Performance is critical
- Data is completely unsorted and large
- Production system requires efficiency

### Practical Considerations

**For Learning:**
- Implement all three to understand different approaches
- Compare behaviors on same data
- Trace each to see different mechanics

**For Real Applications:**
- Small data (< 50 elements): Use any simple algorithm or built-in sort
- Medium data (50-1000 elements): Consider data characteristics
- Large data (1000+ elements): Use advanced algorithms (Lesson 8) or library methods

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Integration with Searching

<!-- PLACEHOLDER: Sort-then-search workflow explanation -->

### Sort-Then-Search Workflow

**The Problem:**
Binary search (Lesson 6) is much faster than linear search, but it requires sorted data. How do we get sorted data?

**The Solution:**
Sort first, then search. The sorting cost is a one-time setup that enables many fast searches.

### Why Sorting Enables Binary Search

**Unsorted Data:**
- Must use linear search (check every element)
- Time grows linearly with data size
- No shortcuts possible

**Sorted Data:**
- Can use binary search (eliminate half each step)
- Time grows logarithmically with data size
- Much faster for repeated searches

**Cost-Benefit Analysis:**
- One-time sort: Quadratic cost (n² operations)
- Multiple binary searches: Logarithmic cost each (log n operations)
- If searching multiple times: Sorting cost is amortized

### Code Example from Exercise 3

<!-- PLACEHOLDER: Integration code example -->

```java
public void sortThenSearch(int[] array, int target) {
    // Step 1: Sort the data (one-time cost)
    insertionSort(array);
    System.out.println("Data sorted - ready for fast searching");

    // Step 2: Binary search (fast, repeatable)
    int index = binarySearch(array, target);

    if (index != -1) {
        System.out.println("Found " + target + " at index " + index);
    } else {
        System.out.println(target + " not found");
    }
}

// Binary search from Lesson 6
public int binarySearch(int[] array, int target) {
    int low = 0;
    int high = array.length - 1;

    while (low <= high) {
        int mid = (low + high) / 2;

        if (array[mid] == target) {
            return mid;  // Found
        } else if (array[mid] < target) {
            low = mid + 1;  // Search upper half
        } else {
            high = mid - 1;  // Search lower half
        }
    }

    return -1;  // Not found
}
```

### Performance Benefit Demonstration

**Scenario:** Array of 1000 sensor readings, searching for 50 different values

**Approach 1: Linear Search on Unsorted Data**
- Each search: ~500 comparisons average (half the array)
- Total: 50 × 500 = 25,000 comparisons

**Approach 2: Sort Once, Then Binary Search**
- Sort: ~1,000,000 comparisons (quadratic, one-time)
- Each search: ~10 comparisons (log₂ 1000 ≈ 10)
- Total: 1,000,000 + (50 × 10) = 1,000,500 comparisons

**Wait, that's worse!**

True for only 50 searches. But if you search 100 times:
- Linear: 50,000 comparisons
- Sort-then-Binary: 1,001,000 comparisons (still worse)

**Break-even point:** Around 2000 searches
- Linear: 1,000,000 comparisons
- Sort-then-Binary: 1,020,000 comparisons (about the same)

**For 10,000 searches:**
- Linear: 5,000,000 comparisons
- Sort-then-Binary: 1,100,000 comparisons (much better!)

**Key Insight:**
If you search many times, sorting once is worth it. If you search only a few times, linear search might be better.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Common Pitfalls

<!-- PLACEHOLDER: All 7 pitfalls with WRONG/CORRECT examples -->

### Pitfall 1: Off-by-One Errors in Loop Boundaries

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

**Why This Fails:**
When j reaches `array.length - i`, the comparison `array[j + 1]` tries to access `array[array.length]`, which is out of bounds (last valid index is `array.length - 1`).

**Solution:**
```java
// Correct boundary
for (int j = 0; j < array.length - i - 1; j++) {  // Notice: < not <=, and -1 for j+1 access
    if (array[j] > array[j + 1]) {
        swap(array, j, j + 1);
    }
}
```

**Prevention Strategies:**
- Remember: `array.length - 1` is last valid index
- When comparing `array[j]` and `array[j+1]`, loop must stop at `array.length - 2`
- Test with small arrays (length 2-3) to catch boundary issues quickly
- Use clear comments: "// Inner loop stops at length - i - 1 to avoid j+1 out of bounds"

---

### Pitfall 2: Missing or Incorrect Swaps

**Problem:** Forgetting temp variable or wrong swap order corrupts data.

**Example (WRONG):**
```java
// Attempting swap without temp variable
array[i] = array[j];  // WRONG! array[i]'s original value is lost
array[j] = array[i];  // Now both have array[j]'s value!
```

**Why This Fails:**
After the first assignment, array[i] now contains array[j]'s value. The second assignment copies that value back to array[j], so both indices end up with the same value. The original array[i] value is lost forever.

**Solution:**
```java
// Correct three-step swap
int temp = array[i];    // Save array[i] before it's overwritten
array[i] = array[j];    // Overwrite array[i] with array[j]
array[j] = temp;        // Restore original array[i] to array[j]
```

**Prevention Strategies:**
- Always use temp variable for swapping
- Create reusable swap helper method: `swap(int[] array, int i, int j)`
- Test swap method independently before using in sort
- Think of temp as a "holding space" while values trade places

---

### Pitfall 3: Comparing Wrong Indices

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

**Why This Fails:**
You're comparing with `array[i]` (which stays constant) instead of `array[minIndex]` (which should track the current minimum found so far). This means you might miss the actual minimum if it's found early in the unsorted portion.

**Solution:**
```java
int minIndex = i;
for (int j = i + 1; j < array.length; j++) {
    if (array[j] < array[minIndex]) {  // CORRECT! Compare with current minimum
        minIndex = j;
    }
}
```

**Prevention Strategies:**
- Track indices (minIndex) separately from values (array[minIndex])
- Use clear variable names: `minIndex`, `currentIndex`, `compareIndex`
- Always compare with the tracked index variable, not the loop counter
- Add comment: "// Compare with current minimum, not just starting point"

---

### Pitfall 4: Misunderstanding Nested Loops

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

**Why This Fails:**
The inner loop doesn't depend on the outer loop variable (i), so it's comparing the same elements repeatedly. Also comparing `array[i]` with `array[j]` compares non-adjacent elements, breaking Bubble Sort's pairwise comparison pattern.

**Solution (Bubble Sort):**
```java
// Outer loop: Number of passes
for (int i = 0; i < array.length - 1; i++) {
    // Inner loop: Pairwise comparisons, range depends on i
    for (int j = 0; j < array.length - i - 1; j++) {
        if (array[j] > array[j + 1]) {  // Compare adjacent elements
            swap(array, j, j + 1);
        }
    }
}
```

**Prevention Strategies:**
- Understand role of each loop:
  - **Outer loop:** Controls number of passes/iterations through the array
  - **Inner loop:** Performs comparisons/swaps within each pass
- Trace algorithm by hand first (on paper, with small array)
- Comment each loop's purpose clearly
- Inner loop bounds should typically depend on outer loop variable

---

### Pitfall 5: Accidental Data Corruption

**Problem:** Incorrect assignment or comparison corrupts array during sorting.

**Example (WRONG):**
```java
for (int j = 0; j < array.length - 1; j++) {
    if (array[j] = array[j + 1]) {  // WRONG! Assignment (=) instead of comparison (==)
        // This overwrites array[j] with array[j+1] value!
    }
}
```

**Why This Fails:**
Using single `=` (assignment) instead of `==` or `>` (comparison) changes the array value in the condition itself. Every iteration corrupts data by overwriting array[j].

**Solution:**
```java
for (int j = 0; j < array.length - 1; j++) {
    if (array[j] > array[j + 1]) {  // CORRECT! Comparison operator
        swap(array, j, j + 1);
    }
}
```

**Prevention Strategies:**
- Use comparison operators: `>`, `<`, `==`, `>=`, `<=`
- NEVER use assignment `=` in conditions
- Java compilers sometimes warn about this (pay attention to warnings)
- Print array state between passes to detect corruption early
- Test with known input to verify output correctness

---

### Pitfall 6: Reversing Order Unintentionally

**Problem:** Using wrong comparison operator sorts in opposite direction.

**Example (WRONG - wants ascending, gets descending):**
```java
// Trying to sort ascending, but using wrong operator
if (array[j] < array[j + 1]) {  // WRONG! This sorts DESCENDING
    swap(array, j, j + 1);
}
```

**Why This Fails:**
You're swapping when left < right, which moves smaller values toward the end. This produces descending order, not ascending.

**Solution:**
```java
// Correct for ascending order
if (array[j] > array[j + 1]) {  // Swap if left > right (ascending)
    swap(array, j, j + 1);
}
```

**Logic Explanation:**
- **Ascending (small to large):** Swap when left > right (move larger values right)
- **Descending (large to small):** Swap when left < right (move smaller values right)

**Prevention Strategies:**
- Test with known arrays to verify sort direction
- Use clear comments: "// Swap if out of order (ascending)"
- Remember: "Greater than moves greater values right" (ascending)
- Trace first pass by hand to verify direction

---

### Pitfall 7: Failing to Reset Comparison Indexes Per Outer Loop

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

**Why This Fails:**
After the first pass, minIndex retains its value from the previous iteration. In subsequent passes, comparisons use this stale index instead of starting fresh with the current sorted boundary (i).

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

**Prevention Strategies:**
- Declare tracking variables inside outer loop (proper scope)
- Reset to appropriate starting value each pass
- For Selection Sort: `minIndex = i` (start of unsorted portion)
- For Insertion Sort: `currentValue = array[i]` (element being inserted)
- Understand variable scope: outer loop variables reset each iteration

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Helper Methods

<!-- PLACEHOLDER: Swap and display method explanations -->

### Swap Method

**Purpose:** Exchange two array elements by index

**Implementation:**
```java
public void swap(int[] array, int i, int j) {
    // Three-step swap using temp variable
    int temp = array[i];    // Save first value
    array[i] = array[j];    // Overwrite first with second
    array[j] = temp;        // Restore first value to second position
}
```

**Why Use a Helper Method?**
- Reusability: Used in Bubble Sort and Selection Sort
- Clarity: Intent is clear from method name
- Reduces errors: Implement once, use many times
- Easier testing: Can test swap independently

**Usage Example:**
```java
int[] data = {5, 2, 8};
swap(data, 0, 2);  // Swap first and last
// Result: {8, 2, 5}
```

### Display Array Method

**Purpose:** Print array contents for debugging and tracing

**Basic Implementation:**
```java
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
```

**Labeled Version:**
```java
public void displayArrayWithLabel(int[] array, String label) {
    System.out.print(label + ": ");
    displayArray(array);
}
```

**Usage Example:**
```java
int[] data = {42, 58, 61, 73};
displayArrayWithLabel(data, "After pass 3");
// Output: After pass 3: [42, 58, 61, 73]
```

### Reusable Patterns

**Pattern: Helper Methods for Common Operations**
- Break complex operations into small, reusable methods
- Each helper does one thing well
- Main algorithm becomes more readable
- Easier to test and debug

**Other Possible Helpers:**
- `isSorted(int[] array)` - Check if array is sorted
- `findMin(int[] array, int startIndex)` - Find minimum in range
- `shiftRight(int[] array, int startIndex, int endIndex)` - Shift elements for insertion

---

## In-Place Sorting Approach

<!-- PLACEHOLDER: Void methods and in-place modification explanation -->

### What is In-Place Sorting?

**Definition:**
In-place sorting means the algorithm modifies the original array directly without creating a copy. The sorted result overwrites the original unsorted data.

**Method Signature Pattern:**
```java
public void sortMethod(int[] array) {
    // Modify array directly
    // No return statement - array parameter is changed
}
```

**Key Characteristics:**
- Return type is `void` (no return value)
- Array parameter is modified during execution
- No new array is created
- Memory efficient (no extra space needed)
- Original data is lost (rearranged in place)

### Why In-Place for Learning?

**Educational Benefits:**
- Focus on fundamental algorithm mechanics
- Understand direct array manipulation
- Simpler to trace (one array, not two)
- Matches how most textbooks teach sorting

**Real-World Context:**
Production systems sometimes need to preserve original data. In those cases, you'd copy the array first:

```java
// Production pattern: Preserve original
int[] originalData = {5, 2, 8, 1};
int[] sortedData = Arrays.copyOf(originalData, originalData.length);
bubbleSort(sortedData);  // Sort the copy

// Now originalData is unchanged, sortedData is sorted
```

### Void Return Type Implications

**Usage Pattern:**
```java
int[] taskPriorities = {42, 89, 61, 105, 73, 58};
System.out.println("Before: " + Arrays.toString(taskPriorities));

bubbleSort(taskPriorities);  // No return value

System.out.println("After: " + Arrays.toString(taskPriorities));
// Array has been modified in place
```

**Contrast with Copy-Based (Not Used in This Lesson):**
```java
// Copy-based approach (NOT used in this lesson)
int[] sortedArray = bubbleSort(originalArray);  // Returns new array
// originalArray unchanged, sortedArray is sorted
```

### Memory Efficiency

**In-Place Advantage:**
- Space complexity: O(1) - only a few variables (i, j, temp)
- No matter how large the array, extra memory is constant
- Important for embedded systems, Mars rovers, memory-constrained environments

**Trade-Off:**
- Original data is lost
- If you need both unsorted and sorted versions, must copy first

---

## Step-by-Step Algorithm Traces

<!-- PLACEHOLDER: Complete traces for at least Bubble Sort -->

### Complete Bubble Sort Trace

**Mission Scenario:** Task priorities needing organization

**Initial Array:** `[42, 89, 61, 105, 73, 58]`

**[SOL 254] TASK PRIORITY SORTING - Bubble Sort**
```
Original task urgencies: [42, 89, 61, 105, 73, 58]
```

**[SOL 256] Pass 1 - Bubbling largest element to end**

Compare and swap phase:
1. Compare 42 and 89: 42 < 89, no swap → `[42, 89, 61, 105, 73, 58]`
2. Compare 89 and 61: 89 > 61, SWAP → `[42, 61, 89, 105, 73, 58]`
3. Compare 89 and 105: 89 < 105, no swap → `[42, 61, 89, 105, 73, 58]`
4. Compare 105 and 73: 105 > 73, SWAP → `[42, 61, 89, 73, 105, 58]`
5. Compare 105 and 58: 105 > 58, SWAP → `[42, 61, 89, 73, 58, 105]`

```
[SOL 256] After pass 1: [42, 61, 89, 73, 58, 105]
Result: Largest element (105) has "bubbled" to the end
```

**[SOL 258] Pass 2 - Bubbling second-largest to position**

Compare and swap phase (stop before last element - already sorted):
1. Compare 42 and 61: 42 < 61, no swap → `[42, 61, 89, 73, 58, 105]`
2. Compare 61 and 89: 61 < 89, no swap → `[42, 61, 89, 73, 58, 105]`
3. Compare 89 and 73: 89 > 73, SWAP → `[42, 61, 73, 89, 58, 105]`
4. Compare 89 and 58: 89 > 58, SWAP → `[42, 61, 73, 58, 89, 105]`

```
[SOL 258] After pass 2: [42, 61, 73, 58, 89, 105]
Result: Second-largest element (89) in position
```

**[SOL 260] Pass 3**

Compare and swap phase:
1. Compare 42 and 61: 42 < 61, no swap → `[42, 61, 73, 58, 89, 105]`
2. Compare 61 and 73: 61 < 73, no swap → `[42, 61, 73, 58, 89, 105]`
3. Compare 73 and 58: 73 > 58, SWAP → `[42, 61, 58, 73, 89, 105]`

```
[SOL 260] After pass 3: [42, 61, 58, 73, 89, 105]
```

**[SOL 262] Pass 4**

Compare and swap phase:
1. Compare 42 and 61: 42 < 61, no swap → `[42, 61, 58, 73, 89, 105]`
2. Compare 61 and 58: 61 > 58, SWAP → `[42, 58, 61, 73, 89, 105]`

```
[SOL 262] After pass 4: [42, 58, 61, 73, 89, 105]
```

**[SOL 264] Pass 5**

Compare and swap phase:
1. Compare 42 and 58: 42 < 58, no swap → `[42, 58, 61, 73, 89, 105]`

```
[SOL 264] After pass 5: [42, 58, 61, 73, 89, 105]
No swaps needed - array is now sorted!
```

**Final Result:**
```
Sorted task urgencies: [42, 58, 61, 73, 89, 105]
================================================
[SOL 277] MISSION STATUS: Priority sorting complete
```

**Key Observations:**
- After each pass, one more element reaches its final position (from the end)
- Number of comparisons decreases each pass (sorted portion grows)
- Total passes: n-1 (5 passes for 6 elements)
- Visual pattern: Largest values "bubble" toward the end like bubbles rising in water

---

## Forward References

<!-- PLACEHOLDER: Preview of Lesson 8 and stability -->

### Preview: More Advanced Sorting Algorithms (Lesson 8)

**Limitations of Current Algorithms:**

The three algorithms you've learned (Bubble, Selection, Insertion) all have quadratic growth - roughly n² operations for n elements. This is fine for small datasets but becomes slow for large data.

**What's Coming in Lesson 8:**

More advanced algorithms use **recursion** and **divide-and-conquer** strategies:

1. **Merge Sort**
   - Divides array into halves recursively
   - Merges sorted halves back together
   - Conceptual complexity: "n log n" (much better than n²)
   - Always consistent performance

2. **Quick Sort**
   - Chooses a pivot element
   - Partitions array around pivot
   - Recursively sorts partitions
   - Conceptual complexity: "n log n" average case
   - Often fastest in practice

**Why Learn Iterative Sorts First?**
- Build intuition for comparisons, swaps, and shifting
- Understand the problem before learning optimization
- Simpler to trace and debug
- Foundation for appreciating why recursion matters

**Looking Ahead:**
After Lesson 8, you'll be able to choose the right sorting algorithm for any scenario - from simple iterative sorts for small data to efficient recursive sorts for large datasets.

### Brief Stability Definition

**What is a Stable Sort?**

A stable sort preserves the relative order of elements with equal values.

**Example:**
```
Original data (sorted by ID, then by name):
  [(ID: 5, Name: "Alice"), (ID: 3, Name: "Bob"), (ID: 5, Name: "Charlie")]

After sorting by ID with STABLE sort:
  [(ID: 3, Name: "Bob"), (ID: 5, Name: "Alice"), (ID: 5, Name: "Charlie")]
  Notice: Alice still before Charlie (both have ID 5)

After sorting by ID with UNSTABLE sort:
  [(ID: 3, Name: "Bob"), (ID: 5, Name: "Charlie"), (ID: 5, Name: "Alice")]
  Alice and Charlie may be reversed (order not preserved)
```

**Which Algorithms are Stable?**
- **Bubble Sort**: Stable (if you don't swap equal elements)
- **Selection Sort**: Unstable (typical implementation)
- **Insertion Sort**: Stable (inserts preserve order)

**Why Does Stability Matter?**
When sorting by multiple criteria (primary and secondary sort keys), stability ensures secondary ordering is preserved after primary sort. This is important for database queries and multi-field sorting.

**Note:** Stability is not critical for this lesson's exercises (we're sorting integers), but it's good vocabulary to know for future learning.

---

## Testing Strategies

<!-- PLACEHOLDER: Test case categories and approaches -->

### Test Case Categories

**1. Unsorted Arrays (Default Case):**
```java
int[] unsorted = {42, 89, 61, 105, 73, 58};
bubbleSort(unsorted);
// Expected: [42, 58, 61, 73, 89, 105]
```
Tests normal sorting behavior on random data.

**2. Reverse-Sorted Arrays (Worst Case):**
```java
int[] reverseSorted = {100, 80, 60, 40, 20, 10};
selectionSort(reverseSorted);
// Expected: [10, 20, 40, 60, 80, 100]
```
Tests worst-case scenario - maximum swaps/shifts needed.

**3. Already-Sorted Arrays (Best Case):**
```java
int[] alreadySorted = {10, 20, 30, 40, 50};
insertionSort(alreadySorted);
// Expected: [10, 20, 30, 40, 50] (unchanged)
```
Tests best-case behavior - Insertion Sort should be very fast.

**4. Partially-Sorted Arrays:**
```java
int[] partiallySorted = {10, 20, 15, 30, 25, 40};
insertionSort(partiallySorted);
// Expected: [10, 15, 20, 25, 30, 40]
```
Tests adaptive behavior - Insertion Sort should outperform others.

**5. Arrays with Duplicates:**
```java
int[] withDuplicates = {5, 2, 8, 2, 9, 2};
bubbleSort(withDuplicates);
// Expected: [2, 2, 2, 5, 8, 9]
```
Tests handling of equal elements (stability consideration).

**6. Small Arrays (Boundary Testing):**
```java
int[] twoElements = {5, 2};
selectionSort(twoElements);
// Expected: [2, 5]

int[] oneElement = {42};
bubbleSort(oneElement);
// Expected: [42] (unchanged)

int[] empty = {};
insertionSort(empty);
// Expected: [] (no error)
```
Tests edge cases and boundary conditions.

### Testing Strategy

**During Development (2-8 focused tests):**
- Test basic sorting correctness (unsorted → sorted)
- Test one edge case (empty or single element)
- Test worst case (reverse sorted)
- Test helper methods independently (swap)

**Quality Assurance (up to 10 additional tests):**
- Test remaining edge cases
- Test all three algorithms on same data (comparison)
- Test integration (sort-then-search)
- Verify no off-by-one errors (boundary testing)

**Total Tests:** 18-42 tests maximum (focused on critical behaviors)

### How to Test in BlueJ

**Manual Testing:**
1. Create object on object bench: `new Exercise01()`
2. Right-click object, select sorting method
3. Provide test array as parameter
4. Observe terminal output

**Trace Testing:**
- Add print statements after each pass
- Verify array state matches expected intermediate states
- Confirm final result is correctly sorted

**Comparison Testing:**
- Sort same array with all three algorithms
- Verify all produce same final result
- Observe different intermediate states (different mechanics)

---

## Glossary

<!-- PLACEHOLDER: Key terms and definitions -->

### Algorithm Terms

**In-Place Sorting:**
Sorting that modifies the original array directly without creating a copy. Uses minimal extra memory (only a few variables).

**Comparison-Based Sorting:**
Algorithms that order elements by comparing them with comparison operators (`>`, `<`, etc.). All three algorithms in this lesson are comparison-based.

**Stable Sort:**
A sort that preserves the relative order of elements with equal values. Bubble Sort and Insertion Sort are stable; Selection Sort is typically unstable.

**Pass / Iteration:**
One complete traversal through the array. Most sorting algorithms require multiple passes to fully sort the data.

**Sorted Boundary:**
The dividing line between the sorted and unsorted portions of the array. Grows with each pass in Selection Sort.

### Complexity Terms

**Quadratic Growth:**
When the amount of work grows roughly like the square of the input size (n²). Nested loops typically lead to quadratic growth.

**Conceptual Complexity:**
An intuitive understanding of how an algorithm's performance grows with input size, without formal mathematical notation.

### Sorting Mechanics

**Pairwise Comparison:**
Comparing two adjacent elements to determine if they're in order. Core mechanism of Bubble Sort.

**Swapping:**
Exchanging the positions of two array elements. Requires a temp variable to preserve values during the exchange.

**Shifting:**
Moving elements one position to the right (or left) to make room for insertion. Core mechanism of Insertion Sort.

**Nested Loops:**
A loop inside another loop. Creates quadratic behavior because inner loop runs multiple times per outer loop iteration.

### Array Operations

**Temp Variable:**
A temporary storage location used to preserve a value during swapping. Example: `int temp = a;`

**Index:**
The numeric position of an element in an array. First element is at index 0.

**Boundary Condition:**
The limits of a loop or array access (e.g., `i < array.length - 1`) that prevent out-of-bounds errors.

### Performance Terms

**Best Case:**
Input that causes algorithm to perform optimally. For Insertion Sort: already-sorted array.

**Worst Case:**
Input that causes algorithm to perform poorly. For most sorts: reverse-sorted array.

**Adaptive:**
An algorithm whose performance improves on partially-sorted data. Insertion Sort is adaptive.

---

## Integration with Previous Lessons

<!-- PLACEHOLDER: Connections to Lessons 1-6 -->

### From Lesson 1: Variables and Data Types

**Temp Variables for Swapping:**
```java
int temp = array[i];    // Lesson 1: Variable declaration and assignment
array[i] = array[j];
array[j] = temp;
```
The swap pattern requires understanding variable storage and assignment from Lesson 1.

**Index Variables:**
```java
int i = 0;           // Outer loop counter
int j = i + 1;       // Inner loop counter
int minIndex = i;    // Tracking variable
```
All sorting algorithms use multiple integer variables to track positions and indices.

### From Lesson 2: Conditionals and Decision Making

**Comparison Operators:**
```java
if (array[j] > array[j + 1]) {  // Compare for order
    swap(array, j, j + 1);
}

if (array[j] < array[minIndex]) {  // Find minimum
    minIndex = j;
}
```
Every sorting algorithm relies heavily on conditionals and comparison operators from Lesson 2.

**Algorithm Selection (Exercise 3-4):**
Choosing which sort to use based on data characteristics applies decision-making logic.

### From Lesson 3: Loops and Repetition

**Nested Loop Structures:**
```java
for (int i = 0; i < array.length - 1; i++) {      // Outer: passes
    for (int j = 0; j < array.length - i - 1; j++) {  // Inner: comparisons
        // Sorting operations
    }
}
```
All three algorithms use nested loops - the defining pattern from Lesson 3.

**While Loops (Insertion Sort):**
```java
while (j >= 0 && array[j] > currentValue) {
    array[j + 1] = array[j];
    j--;
}
```
Insertion Sort's shifting mechanism uses while loops from Lesson 3.

### From Lesson 4: Arrays and Data Collections

**Array Manipulation:**
```java
array[j] = array[j + 1];        // Element access and assignment
int length = array.length;       // Array length property
int[] data = {5, 2, 8, 1};      // Array initialization
```
Sorting is fundamentally about manipulating array elements - core skill from Lesson 4.

**Array Traversal Patterns:**
Sequential traversal, indexed access, and boundary checking all come from Lesson 4.

### From Lesson 5: Methods and Modular Programming

**Sorting as Methods:**
```java
public void bubbleSort(int[] array) {     // Method with array parameter
    // Implementation
}

public void swap(int[] array, int i, int j) {  // Helper method
    // Implementation
}
```
Each sort is a reusable method. Helper methods (swap, display) apply modular design from Lesson 5.

**Void Return Types:**
In-place sorting uses void methods - the sorted array is a side effect, not a return value.

### From Lesson 6: Searching Algorithms

**Binary Search Integration:**
```java
insertionSort(sensorData);           // Sort first (Lesson 7)
int index = binarySearch(sensorData, 43.6);  // Then search (Lesson 6)
```
Exercise 3 demonstrates the sort-then-search workflow, combining Lessons 6 and 7.

**Index-Based Returns:**
Both searching and sorting track element positions using indices.

---

## Mars Mission Scenarios

<!-- PLACEHOLDER: Context for each exercise -->

### Exercise 1: Task Priority Sorting

**Mission Context:**

Mission Control receives dozens of maintenance tasks daily, each with an urgency rating from 1-100. Higher ratings mean more urgent. Currently, tasks are logged chronologically as they're discovered, creating an unsorted list.

**The Problem:**

When maintenance crews start their shift, they need to tackle the most urgent tasks first. Searching through an unsorted list wastes valuable time and risks overlooking critical issues.

**Your Solution:**

Implement Bubble Sort to organize task priorities in ascending order. While Bubble Sort isn't the most efficient algorithm, it's perfect for understanding the fundamental swapping mechanics you'll use throughout your sorting journey.

**Mission Output Example:**
```
[SOL 254] TASK PRIORITY SORTING - Bubble Sort
================================================
Original task urgencies: [42, 89, 61, 105, 73, 58]
...
Sorted task urgencies: [42, 58, 61, 73, 89, 105]
================================================
[SOL 277] MISSION STATUS: Priority sorting complete
```

### Exercise 2: Supply Inventory Organization

**Mission Context:**

The Mars habitat stores hundreds of supply crates, each with a unique ID number. Supplies arrive in shipments and are stacked in whatever space is available, resulting in a disorganized inventory. Finding a specific crate requires searching through the entire warehouse.

**The Problem:**

During emergencies, every second counts. Medical supplies, repair parts, and emergency equipment must be located immediately. A disorganized inventory is a safety hazard.

**Your Solution:**

Implement Selection Sort to organize supply crates by ID number. Selection Sort minimizes the number of physical crate movements (swaps) - important when moving heavy supply crates!

**Mission Output Example:**
```
[SOL 278] SUPPLY INVENTORY SORTING - Selection Sort
================================================
Original supply IDs: [305, 102, 458, 201, 389, 156]
...
Sorted supply IDs: [102, 156, 201, 305, 389, 458]
================================================
[SOL 293] MISSION STATUS: Inventory organized
```

### Exercise 3: Sensor Data Organization for Searching

**Mission Context:**

Mars habitat sensors record thousands of readings daily: temperature, pressure, radiation, air quality. Analysis software needs to quickly search for specific readings or values exceeding safety thresholds. However, sensors log data chronologically (unsorted), making binary search impossible.

**The Problem:**

Linear search is too slow for real-time monitoring of thousands of readings. Binary search is fast but requires sorted data. The habitat's analysis system is stuck with slow searches.

**Your Solution:**

Implement Insertion Sort to prepare sensor data for binary search. Insertion Sort is efficient on the nearly-sorted data streams common in sensor readings. Then demonstrate the sort-then-search workflow that combines Lesson 7 sorting with Lesson 6 searching.

**Mission Output Example:**
```
[SOL 294] SENSOR DATA SORTING - Insertion Sort
================================================
Original sensor readings: [42.5, 38.1, 45.2, 39.8, 43.6, 40.2]
...
Sorted sensor readings: [38.1, 39.8, 40.2, 42.5, 43.6, 45.2]

[SOL 297] INTEGRATION: SORT-THEN-SEARCH DEMO
================================================
Searching for reading 43.6 using binary search...
Found at index 4: 43.6

WHY sorting matters:
- Unsorted data: Must use linear search (slow)
- Sorted data: Can use binary search (fast)
================================================
[SOL 301] MISSION STATUS: Sensor data organized and searchable
```

### Exercise 4: Mission Timeline Optimization

**Mission Context:**

Mission Control maintains a comprehensive timeline of all scheduled events: maintenance windows, crew meetings, supply deliveries, experiments, system diagnostics. Events are logged as they're scheduled, resulting in a chronologically chaotic timeline. Events have both Sol numbers and specific times of day.

**The Problem:**

Crew members need to view the daily schedule in chronological order. Scientists need to find gaps for scheduling new experiments. Mission Control needs to avoid scheduling conflicts. The current unordered timeline makes all of this difficult.

**Your Solution:**

This is an open-ended challenge. You must:
1. Analyze the timeline data structure
2. Choose which sorting algorithm to use (justify your choice!)
3. Implement chronological sorting
4. Handle multi-field sorting if needed (Sol number, then time of day)

**Mission Output Example:**
```
[SOL 302] MISSION TIMELINE OPTIMIZATION
================================================
Mission events (unsorted):
  [SOL 256 14:30] Rover maintenance scheduled
  [SOL 254 08:00] Supply delivery expected
  [SOL 256 09:15] Solar panel inspection
  [SOL 255 16:45] Crew meeting - mission review
  [SOL 254 20:00] System diagnostics

[SOL 303] SORTING TIMELINE...
Algorithm chosen: Insertion Sort
Reason: Timeline data likely partially ordered as events are logged

Sorted mission timeline:
  [SOL 254 08:00] Supply delivery expected
  [SOL 254 20:00] System diagnostics
  [SOL 255 16:45] Crew meeting - mission review
  [SOL 256 09:15] Solar panel inspection
  [SOL 256 14:30] Rover maintenance scheduled

================================================
[SOL 305] MISSION STATUS: Timeline optimized and ready
```

## External Visualizer Links

To enhance your understanding of sorting algorithms, explore these interactive online visualizers:

### 1. Sort Visualizer by Fenil Sonani

**URL:** https://sortvisualizer.fenilsonani.com/

**Features:**
- Interactive controls with speed adjustment
- Step-by-step mode to trace algorithm execution
- Visual animations for Bubble Sort, Selection Sort, Insertion Sort, and more
- Array size customization

**Best for:** Real-time observation of how elements move during sorting

### 2. Sort Visualizer (Alternative)

**URL:** https://www.sortvisualizer.com/

**Features:**
- Side-by-side algorithm comparison
- Audio feedback synchronized with sort operations
- Multiple dataset options (random, nearly sorted, reversed)
- Performance metrics display

**Best for:** Comparing different algorithms on identical data

### 3. Toptal Sorting Algorithms Animations

**URL:** https://www.toptal.com/developers/sorting-algorithms

**Features:**
- Algorithm complexity information (intuitive, not formal)
- Multiple data types and sizes
- Performance analysis tools
- Animation speed controls

**Best for:** Understanding algorithm efficiency differences

### How to Use These Visualizers

1. **Test Each Algorithm:** Run Bubble Sort, Selection Sort, and Insertion Sort on the same dataset
2. **Try Different Data:** Observe behavior on random, nearly-sorted, and reverse-sorted arrays
3. **Count Operations:** Notice how many comparisons and swaps each algorithm makes
4. **Identify Patterns:** Watch which algorithm performs best on partially-sorted data (Insertion Sort!)
5. **Trace Execution:** Use step-by-step mode to match what you see with your hand-traced algorithms

These visualizers complement the textual traces in this lesson and help build intuitive understanding of algorithm mechanics.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Summary

You've completed the comprehensive tutorial for Lesson 7: Sorting Algorithms. You now understand:

- **Three sorting algorithms:** Bubble Sort (pairwise swapping), Selection Sort (minimum finding), Insertion Sort (incremental insertion)
- **Conceptual complexity:** Why nested loops lead to quadratic growth (roughly n² operations)
- **Algorithm mechanics:** Swapping with temp variables, tracking indices, shifting elements
- **When to use each:** Bubble (teaching), Selection (minimize swaps), Insertion (nearly-sorted data)
- **Seven common pitfalls:** From off-by-one errors to reset failures
- **Integration with searching:** Sort-then-binary-search workflow
- **In-place sorting:** Modifying arrays directly with void methods

**Next Steps:**
1. Complete Exercises 1-4 in order
2. Test your implementations thoroughly
3. Trace algorithms by hand to build intuition
4. Experiment with external visualizers
5. Prepare for Lesson 8: Recursive Algorithms (Merge Sort and Quick Sort)

**[SOL 305] MISSION BRIEF COMPLETE - Ready to begin exercises!**

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

**Mars Mission Programming Academy**
*Lesson 7: Sorting Algorithms - Comprehensive Tutorial*
*Sol 254-305 - Organizing Mission Data*

================================================================================
