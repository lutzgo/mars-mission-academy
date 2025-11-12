# Lesson 6: Searching Algorithms - Comprehensive Tutorial

================================================================================
     MARS MISSION PROGRAMMING ACADEMY - LESSON 06: SEARCHING ALGORITHMS
                       RESOURCE LOCATION & DATA SCANNING
================================================================================
        [o==o]              SOL 213-253 (41 SOLS)
                     Efficient Discovery | Target Acquisition
================================================================================

## Table of Contents

1. [Introduction to Searching](#introduction-to-searching)
2. [Linear Search Deep Dive](#linear-search-deep-dive)
3. [Binary Search Deep Dive](#binary-search-deep-dive)
4. [Performance Comparison](#performance-comparison)
5. [Three Return Patterns](#three-return-patterns)
6. [Algorithm Selection Decision Tree](#algorithm-selection-decision-tree)
7. [Common Pitfalls (All 8 with Solutions)](#common-pitfalls-all-8-with-solutions)
8. [Integration with Previous Lessons](#integration-with-previous-lessons)
9. [Mars Mission Scenarios Explained](#mars-mission-scenarios-explained)
10. [Step-by-Step Algorithm Traces](#step-by-step-algorithm-traces)
11. [Edge Cases and How to Handle Them](#edge-cases-and-how-to-handle-them)
12. [Glossary of Terms](#glossary-of-terms)
13. [Forward References](#forward-references)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Introduction to Searching

### What is Searching?

**Searching** is the process of finding a specific item within a collection of data. It's one of the most fundamental operations in computer science and something we do constantly in everyday programming.

**Real-World Examples:**
- Finding a contact in your phone
- Searching for a file on your computer
- Looking up a word in a dictionary
- Finding a specific item in an online store

### Why Searching Matters

On Mars, efficient searching is critical for:
- **Supply Management**: Quickly locating specific equipment or resources in large inventories
- **Sensor Data Analysis**: Finding specific temperature or radiation readings among thousands of data points
- **Mission Scheduling**: Locating events on specific Sols in chronological records
- **System Diagnostics**: Identifying error codes or anomalies in system logs

### The Challenge

Consider searching for a specific sensor reading among 10,000 entries:
- **Inefficient approach**: Check each of 10,000 entries one by one
- **Efficient approach**: If data is sorted, eliminate half the possibilities each step (only ~13 checks needed!)

This lesson teaches you both approaches and when to use each.

### Two Fundamental Algorithms

1. **Linear Search**: Simple, works on any data, checks each item sequentially
2. **Binary Search**: Fast, requires sorted data, eliminates half the possibilities each step

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Linear Search Deep Dive

### Algorithm Explanation

**Linear Search** (also called Sequential Search) is the simplest search algorithm:

1. Start at the beginning of the array
2. Check each element one by one
3. If you find the target, return its position
4. If you reach the end without finding it, report "not found"

Think of it like reading a list from top to bottom until you find what you're looking for.


[ASCII Diagram Description: Linear search examining each element sequentially until target is found at index 3.]

  Searching for value: 45

  Step 1:
  [ 12 | 23 | 34 | 45 | 56 | 67 ]
    ^^
    Compare: 12 != 45, continue

  Step 2:
  [ 12 | 23 | 34 | 45 | 56 | 67 ]
         ^^
    Compare: 23 != 45, continue

  Step 3:
  [ 12 | 23 | 34 | 45 | 56 | 67 ]
              ^^
    Compare: 34 != 45, continue

  Step 4:
  [ 12 | 23 | 34 | 45 | 56 | 67 ]
                   ^^
    Compare: 45 == 45, FOUND at index 3!

**Caption:** Linear search checks each element sequentially from left to right until the target value is found or the array ends.


### When to Use Linear Search

**Use Linear Search When:**
- ✓ Data is **unsorted** (binary search won't work on unsorted data)
- ✓ Dataset is **small** (performance difference negligible for small arrays)
- ✓ Searching only **once or twice** (not worth sorting first)
- ✓ Data changes **frequently** (maintaining sorted order is expensive)

**Real Mars Examples:**
- Searching rover activity logs (recorded chronologically, not by type)
- Finding equipment by name when names aren't alphabetically organized
- Locating crew members in an unsorted roster

### Linear Search Implementation (Index-Based)

```java
/**
 * Searches array for target value using linear search.
 *
 * WHY linear search: Works on unsorted data, checks each element sequentially
 *
 * @param array Array to search (can be unsorted)
 * @param target Value to find
 * @return Index of target if found, -1 if not found
 */
public int linearSearch(int[] array, int target) {
    // Check each element from left to right
    for (int i = 0; i < array.length; i++) {
        // WHY compare with ==: Checking if current element matches target
        if (array[i] == target) {
            // WHY return i: Found the target at index i
            return i;
        }
    }

    // WHY return -1: Sentinel value indicating "not found"
    // (-1 is not a valid index, so it's clearly distinguishable)
    return -1;
}
```

### Linear Search with Early Termination

```java
/**
 * Searches array for target using linear search with explicit early termination.
 *
 * WHY use break: Stops searching as soon as target is found (efficiency)
 *
 * @param array Array to search
 * @param target Value to find
 * @return Index of target if found, -1 if not found
 */
public int linearSearchWithBreak(int[] array, int target) {
    int foundIndex = -1;  // WHY -1: Assume not found initially

    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            foundIndex = i;  // Store the index where found
            break;           // WHY break: No need to check remaining elements
        }
    }

    return foundIndex;
}
```

**Note:** The first implementation already terminates early with `return i`, making break unnecessary. The second version shows an explicit pattern useful when you need to do additional processing after the loop.

### Performance Characteristics (Conceptual)

**Best Case:** Target is at the first position
- Checks needed: 1
- Conceptual notation: O(1) - "constant time"

**Worst Case:** Target is at the last position or not in array
- Checks needed: N (where N is array length)
- Conceptual notation: O(n) - "linear time"
- Intuitive language: "checks every item"

**Average Case:** Target is somewhere in the middle
- Checks needed: About N/2
- Still considered O(n) conceptually
- Intuitive language: "checks about half the items"

**Example with 1000 items:**
- Best case: 1 check
- Worst case: 1000 checks
- Average case: ~500 checks

### Mars Mission Scenario: Rover Log Search

**Scenario:** Your rover records activity logs chronologically throughout each Sol. Events are logged as they happen, so the data is NOT sorted by event type. You need to find the first occurrence of ERROR_CODE_42 to diagnose a system issue.

**Why Linear Search:**
- Logs are chronologically ordered (sorted by time, not by error code)
- You need to search by error code, which makes the data effectively unsorted
- Linear search is the only option unless you first sort by error code

**Implementation:**
```java
public int findErrorCodeInLogs(int[] errorCodes, int targetCode) {
    // WHY linear search: Logs are chronological, not sorted by error code
    for (int i = 0; i < errorCodes.length; i++) {
        if (errorCodes[i] == targetCode) {
            System.out.println("[SOL 213] ERROR_CODE_" + targetCode +
                               " found at log entry " + i);
            return i;
        }
    }

    System.out.println("[SOL 213] ERROR_CODE_" + targetCode + " not found in logs");
    return -1;
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Binary Search Deep Dive

### Algorithm Explanation

**Binary Search** uses a "divide-and-conquer" approach:

1. Look at the **middle element** of the sorted array
2. If it matches the target, you're done!
3. If the middle element is **too small**, the target must be in the **upper half** (eliminate lower half)
4. If the middle element is **too large**, the target must be in the **lower half** (eliminate upper half)
5. Repeat with the remaining half until found or no elements left

Think of it like a guessing game where each guess eliminates half the possibilities.


[ASCII Diagram Description: Binary search dividing sorted array in half repeatedly, showing search space reduction at each step.]

  Searching for value: 67 in sorted array

  Initial: [12 | 23 | 34 | 45 | 56 | 67 | 78 | 89 | 90]
            low=0             mid=4             high=8
                                |
                           value=56
                           56 < 67 --> search upper half

  Step 1:  [12 | 23 | 34 | 45 | 56 | 67 | 78 | 89 | 90]
                                      low=5  mid=6  high=8
                                               |
                                          value=78
                                          78 > 67 --> search lower half

  Step 2:  [12 | 23 | 34 | 45 | 56 | 67 | 78 | 89 | 90]
                                      low=5  mid=5  high=5
                                               |
                                          value=67
                                          67 == 67 --> FOUND at index 5!

**Caption:** Binary search eliminates half the search space at each step by comparing the target with the middle element of the remaining range.


### Critical Requirement: Sorted Data

**IMPORTANT:** Binary search **ONLY works on sorted arrays**. Using binary search on unsorted data produces incorrect results.

**Why sorted data is required:**
- Binary search assumes elements are in order
- The decision to search upper or lower half depends on comparison logic
- If data isn't sorted, the logic breaks down

**Example of failure on unsorted data:**
```java
int[] unsorted = {45, 12, 88, 3, 67};  // NOT sorted!
// Looking for 12...
// Mid point: index 2, value 88
// 12 < 88, so search lower half [45, 12]
// Mid point: index 0, value 45
// 12 < 45, so search lower half []
// Not found! (Even though 12 is at index 1)
```


[ASCII Diagram Description: Step-by-step binary search showing mid-point calculation, comparison, and search space halving.]

  Binary Search Steps - Finding 34 in sorted array

  Array: [10 | 20 | 30 | 34 | 40 | 50 | 60 | 70 | 80]
  Indices: 0    1    2    3    4    5    6    7    8

  Step 1: Calculate mid-point
    low = 0, high = 8
    mid = (0 + 8) / 2 = 4
    array[4] = 40
    34 < 40 --> Discard upper half [40, 50, 60, 70, 80]
    New search space: [10 | 20 | 30 | 34]

  Step 2: Calculate new mid-point
    low = 0, high = 3
    mid = (0 + 3) / 2 = 1
    array[1] = 20
    34 > 20 --> Discard lower half [10, 20]
    New search space: [30 | 34]

  Step 3: Calculate final mid-point
    low = 2, high = 3
    mid = (2 + 3) / 2 = 2
    array[2] = 30
    34 > 30 --> Discard lower half [30]
    New search space: [34]

  Step 4: Find target
    low = 3, high = 3
    mid = (3 + 3) / 2 = 3
    array[3] = 34
    34 == 34 --> FOUND at index 3!

  Result: Only 4 comparisons (vs 4 with linear on this size)
          With 10,000 elements: ~14 comparisons vs 5,000 average!

**Caption:** Each step reduces the search space logarithmically. The number of steps needed grows very slowly even as array size increases dramatically.


### When to Use Binary Search

**Use Binary Search When:**
- ✓ Data is **already sorted** (ascending or descending)
- ✓ Dataset is **large** (performance benefit significant)
- ✓ Searching **multiple times** (sorting cost amortized across many searches)
- ✓ Data is **relatively static** (not changing frequently)

**Real Mars Examples:**
- Searching supply manifest sorted by resource ID numbers
- Finding sensor readings by Sol number (chronologically sorted)
- Locating scheduled events in sorted mission timeline

### Binary Search Implementation (Index-Based)

```java
/**
 * Searches array for target using binary search.
 *
 * REQUIRES: array must be sorted in ascending order
 * WHY binary search: Much faster than linear search for large sorted arrays
 *
 * @param array Array to search (MUST be sorted!)
 * @param target Value to find
 * @return Index of target if found, -1 if not found
 */
public int binarySearch(int[] array, int target) {
    // WHY low and high: Track the boundaries of our current search space
    int low = 0;                    // Start of search space
    int high = array.length - 1;    // End of search space

    // WHY low <= high: Continue while search space is non-empty
    // When low > high, we've eliminated all possibilities
    while (low <= high) {
        // WHY (low + high) / 2: Find middle element
        // Java's integer division automatically truncates (no Math.floor needed)
        int mid = (low + high) / 2;

        // Check if middle element is our target
        if (array[mid] == target) {
            // WHY return mid: Found the target at index mid
            return mid;
        }

        // If middle element is too small, target must be in upper half
        else if (array[mid] < target) {
            // WHY mid + 1: We already checked mid, no need to include it
            // Search upper half: [mid+1, high]
            low = mid + 1;
        }

        // If middle element is too large, target must be in lower half
        else {
            // WHY mid - 1: We already checked mid, no need to include it
            // Search lower half: [low, mid-1]
            high = mid - 1;
        }
    }

    // WHY return -1: Exited loop without finding target (not in array)
    return -1;
}
```

### Mid-Point Calculation Details

**The calculation `mid = (low + high) / 2` is crucial:**

- Java uses **integer division**, which automatically truncates decimals
- Example: `(0 + 9) / 2 = 9 / 2 = 4` (not 4.5)
- This naturally gives us the lower-middle index when there are two middle elements
- No need for `Math.floor()` in Java (unlike some other languages)

**Example:**
- Array indices: 0, 1, 2, 3, 4, 5, 6, 7, 8, 9
- `low = 0`, `high = 9`
- `mid = (0 + 9) / 2 = 4` (index 4 is the middle)

### Boundary Update Logic (Critical!)

**Why `mid + 1` and `mid - 1` (not just `mid`):**

When we update boundaries, we must **exclude** the mid element we just checked:

- **CORRECT:** `low = mid + 1` or `high = mid - 1`
- **WRONG:** `low = mid` or `high = mid` (may cause infinite loop!)

**Example of infinite loop (WRONG):**
```java
// Array: [1, 2, 3], looking for 1
// Iteration 1: low=0, high=2, mid=1, array[mid]=2
// 2 > 1, so search lower half
high = mid;  // WRONG! high becomes 1

// Iteration 2: low=0, high=1, mid=0, array[mid]=1
// Found? No, let's say we miss it somehow...
// If we set high = mid again, we're stuck!
```

**Correct version:**
```java
high = mid - 1;  // CORRECT! Shrinks search space properly
```

### Performance Characteristics (Conceptual)

**Best Case:** Target is at the middle position
- Checks needed: 1
- Conceptual notation: O(1) - "constant time"

**Worst Case:** Target is found after eliminating all halves, or not in array
- Checks needed: log₂(N) where N is array length
- Conceptual notation: O(log n) - "logarithmic time"
- Intuitive language: "eliminates half the possibilities each step"

**Example with 1000 items:**
- Best case: 1 check
- Worst case: ~10 checks (because 2^10 = 1024)
- Average case: ~9 checks

**Dramatic difference from linear search:**
- Linear search: up to 1000 checks
- Binary search: up to 10 checks
- Binary search is ~100x faster for 1000 items!

### Mars Mission Scenario: Resource Coordinate Lookup

**Scenario:** The supply manifest lists 10,000 resource caches sorted by Resource ID number. You need to quickly locate Resource ID 5847 to dispatch a rover for retrieval.

**Why Binary Search:**
- Data is sorted by Resource ID (perfect for binary search)
- 10,000 items is large (binary search much faster than linear)
- Will search frequently throughout mission (sorting cost worth it)

**Implementation with Tracing:**
```java
public int findResourceByID(int[] resourceIDs, int targetID) {
    int low = 0;
    int high = resourceIDs.length - 1;
    int iteration = 0;

    while (low <= high) {
        iteration++;
        int mid = (low + high) / 2;

        // WHY trace output: Educational - shows algorithm working
        System.out.println("[SOL 221] Iteration " + iteration +
                           ": low=" + low + ", high=" + high +
                           ", mid=" + mid + ", value=" + resourceIDs[mid]);

        if (resourceIDs[mid] == targetID) {
            System.out.println("[SOL 221] Resource ID " + targetID +
                               " found at index " + mid +
                               " after " + iteration + " iterations");
            return mid;
        }
        else if (resourceIDs[mid] < targetID) {
            System.out.println("  → Searching upper half");
            low = mid + 1;
        }
        else {
            System.out.println("  → Searching lower half");
            high = mid - 1;
        }
    }

    System.out.println("[SOL 221] Resource ID " + targetID +
                       " not found after " + iteration + " iterations");
    return -1;
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Performance Comparison

### Conceptual Understanding (No Formal Big O Required)

You don't need to memorize formal notation or prove time complexity. Just understand these concepts:

**Linear Search:**
- "Checks every item one by one"
- "Up to N checks for N items"
- Notation exists: O(n) - "O of n" or "linear time"

**Binary Search:**
- "Eliminates half the possibilities each step"
- "About log₂(N) checks for N items"
- Notation exists: O(log n) - "O of log n" or "logarithmic time"


[ASCII Diagram Description: Performance comparison table showing linear search versus binary search worst-case checks for various array sizes.]

  SEARCH ALGORITHM PERFORMANCE COMPARISON

  +-------------+-------------------+-------------------+-----------+
  | Array Size  | Linear Search     | Binary Search     | Speedup   |
  |             | (Worst Case)      | (Worst Case)      |           |
  +-------------+-------------------+-------------------+-----------+
  |   10 items  |    10 checks      |     4 checks      |  2.5x     |
  |  100 items  |   100 checks      |     7 checks      |   14x     |
  | 1,000 items | 1,000 checks      |    10 checks      |  100x     |
  | 10,000 items| 10,000 checks     |    14 checks      |  714x     |
  | 1,000,000   | 1,000,000 checks  |    20 checks      | 50,000x   |
  +-------------+-------------------+-------------------+-----------+

  KEY INSIGHT: The larger the dataset, the more dramatic binary
               search's advantage becomes!

  Linear Search:  Checks grow proportionally with size (O(n))
  Binary Search:  Checks grow logarithmically with size (O(log n))

  Requirements:
  - Linear Search:  Works on ANY data (sorted or unsorted)
  - Binary Search:  REQUIRES sorted data to function correctly

**Caption:** Binary search's logarithmic growth means it scales dramatically better than linear search as data size increases.


### Intuitive Comparison

Think of finding a name in a phone book:

**Linear Search Approach:**
- Start at page 1
- Check every name sequentially
- If 10,000 names, might check all 10,000

**Binary Search Approach:**
- Open to the middle
- If name comes before middle, search left half
- If name comes after middle, search right half
- Keep halving until found
- If 10,000 names, only ~13 checks needed

### Real Numbers

| Array Size | Linear Search (Worst) | Binary Search (Worst) | Speedup |
|------------|----------------------|----------------------|---------|
| 10 items | 10 checks | 4 checks | 2.5x faster |
| 100 items | 100 checks | 7 checks | 14x faster |
| 1,000 items | 1,000 checks | 10 checks | 100x faster |
| 10,000 items | 10,000 checks | 14 checks | 714x faster |
| 1,000,000 items | 1,000,000 checks | 20 checks | 50,000x faster! |

**Key Insight:** The larger the dataset, the more dramatic binary search's advantage becomes.

### But Binary Search Isn't Always Better!

**Consider the setup cost:**
- Binary search requires sorted data
- Sorting takes time (you'll learn sorting in Lesson 7)
- If you only search once, sorting + binary search might be slower than just using linear search

**Decision factors:**
- **How many times will you search?** More searches → sorting cost amortized → binary search wins
- **How large is the dataset?** Larger data → bigger performance gap → binary search wins
- **Is data already sorted?** Already sorted → binary search is obvious choice
- **Does data change frequently?** Frequent changes → maintaining sort order expensive → linear search may be simpler

### Formal Notation (Optional Knowledge)

Computer scientists use **Big O notation** to describe algorithm efficiency:

- **O(n)** - Linear time: time grows linearly with input size
- **O(log n)** - Logarithmic time: time grows logarithmically with input size
- **O(1)** - Constant time: time doesn't depend on input size

You don't need to master this notation, but you'll see it in documentation and should recognize it.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Three Return Patterns

Search methods can return results in three different ways. Each has its use cases.


[ASCII Diagram Description: Three different return patterns for search methods showing index-based, boolean, and value returns with their use cases.]

  THREE SEARCH RETURN PATTERNS

  Pattern 1: INDEX-BASED RETURN (Most Flexible)
  +----------------------------------------------------------+
  | Return: int (index position or -1 if not found)         |
  +----------------------------------------------------------+
  | public int searchByIndex(int[] array, int target) {     |
  |     for (int i = 0; i < array.length; i++) {            |
  |         if (array[i] == target) {                        |
  |             return i;  // Return the index               |
  |         }                                                |
  |     }                                                    |
  |     return -1;  // Sentinel: not found                  |
  | }                                                        |
  +----------------------------------------------------------+
  | Usage: int index = searchByIndex(data, 42);             |
  |        if (index != -1) {                                |
  |            System.out.println("Found at: " + index);     |
  |        }                                                 |
  +----------------------------------------------------------+
  | Best for: Needing position, accessing related data      |
  +----------------------------------------------------------+

  Pattern 2: BOOLEAN RETURN (Existence Check)
  +----------------------------------------------------------+
  | Return: boolean (true if found, false if not)           |
  +----------------------------------------------------------+
  | public boolean searchByBoolean(int[] array, int target) |
  | {                                                        |
  |     for (int i = 0; i < array.length; i++) {            |
  |         if (array[i] == target) {                        |
  |             return true;  // Found it!                   |
  |         }                                                |
  |     }                                                    |
  |     return false;  // Not found                         |
  | }                                                        |
  +----------------------------------------------------------+
  | Usage: boolean found = searchByBoolean(data, 42);       |
  |        if (found) {                                      |
  |            System.out.println("Exists in data");         |
  |        }                                                 |
  +----------------------------------------------------------+
  | Best for: Simple existence checks, validation           |
  +----------------------------------------------------------+

  Pattern 3: VALUE RETURN (Return Item Itself)
  +----------------------------------------------------------+
  | Return: Object (the item if found, null if not)         |
  +----------------------------------------------------------+
  | public Integer searchByValue(int[] array, int target) { |
  |     for (int i = 0; i < array.length; i++) {            |
  |         if (array[i] == target) {                        |
  |             return array[i];  // Return the value        |
  |         }                                                |
  |     }                                                    |
  |     return null;  // Sentinel: not found                |
  | }                                                        |
  +----------------------------------------------------------+
  | Usage: Integer result = searchByValue(data, 42);        |
  |        if (result != null) {                             |
  |            System.out.println("Found: " + result);       |
  |        }                                                 |
  +----------------------------------------------------------+
  | Best for: Object searches, finding similar items        |
  +----------------------------------------------------------+

**Caption:** Index-based returns are most flexible (provides location and allows access). Boolean returns are simplest for existence checks. Value returns are most useful for object collections.


### Pattern 1: Index-Based Return (Primary Pattern - Most Flexible)

**Return:** Integer index where item is found, or -1 if not found

```java
public int searchByIndex(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            return i;  // Return the index
        }
    }
    return -1;  // Sentinel: not found
}
```

**Usage:**
```java
int index = searchByIndex(sensorData, 42);
if (index != -1) {
    System.out.println("Found at position: " + index);
    System.out.println("Value: " + sensorData[index]);
    // Can do anything with the index!
} else {
    System.out.println("Not found");
}
```

**Why index-based is most flexible:**
- ✓ Tells you WHERE item is located
- ✓ Can check if found (`index != -1`)
- ✓ Can access the item (`array[index]`)
- ✓ Can access nearby items (`array[index-1]`, `array[index+1]`)
- ✓ Can use index for further processing
- ✓ Most common pattern in real programming

**When to use:**
- When you need to know the position
- When you might need to modify the item later
- When you need access to related data
- Default choice for most scenarios

---

### Pattern 2: Boolean Return (Secondary Pattern - Existence Check)

**Return:** true if item exists, false if not found

```java
public boolean searchByBoolean(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            return true;  // Found it!
        }
    }
    return false;  // Not found
}
```

**Usage:**
```java
boolean found = searchByBoolean(sensorData, 42);
if (found) {
    System.out.println("Sensor reading 42 exists");
} else {
    System.out.println("Sensor reading 42 does not exist");
}
```

**Why boolean is simpler but less flexible:**
- ✓ Clearer intent: just checking existence
- ✓ Natural fit for if statements
- ✓ Easier to read for simple existence checks
- ✗ Doesn't tell you WHERE item is
- ✗ Can't access the item directly
- ✗ Can't get additional context

**When to use:**
- When you only care about existence, not position
- When implementing "contains" or "exists" methods
- When writing simple validation checks

---

### Pattern 3: Value Return (Tertiary Pattern - Return Item Itself)

**Return:** The item itself if found, null if not found (works with objects)

```java
public Integer searchByValue(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            return array[i];  // Return the value
        }
    }
    return null;  // Sentinel: not found
}
```

**Usage:**
```java
Integer result = searchByValue(sensorData, 42);
if (result != null) {
    System.out.println("Found value: " + result);
} else {
    System.out.println("Value not found");
}
```

**Why value return is least common for arrays:**
- ✓ Natural for object searches (find a Person object, Student object, etc.)
- ✗ Less useful for primitives (you already know the target value!)
- ✗ Doesn't tell you WHERE item is
- ✗ Requires wrapper class (Integer, not int) to return null

**When to use:**
- When searching arrays of objects and want the object itself
- When the search involves finding "similar" items (not exact match)
- When implementing dictionary/map-like functionality
- More relevant in Lesson 9 (Object-Oriented Programming)

**Note:** For primitive arrays, returning the value is somewhat circular - you searched for 42 and got back 42. Index-based is more useful.

---

### Pattern Comparison Summary

| Pattern | Return Type | Found | Not Found | Flexibility | Best Use Case |
|---------|-------------|-------|-----------|-------------|---------------|
| Index | int | index (0+) | -1 | Highest | General purpose, need position |
| Boolean | boolean | true | false | Medium | Existence checks only |
| Value | Object | item | null | Medium | Object searches, similar items |

**Exercise 3 explores why index-based returns are most flexible in detail.**

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Algorithm Selection Decision Tree

How do you decide which algorithm to use? Follow this decision tree:

### Decision Tree

```
START: Need to search an array?
    │
    ├─→ Is the data SORTED?
    │       │
    │       ├─→ YES → Is the dataset LARGE (100+ items)?
    │       │           │
    │       │           ├─→ YES → Use BINARY SEARCH ✓
    │       │           │         (Much faster for large sorted data)
    │       │           │
    │       │           └─→ NO → Either algorithm OK
    │       │                     (Performance difference negligible)
    │       │                     Binary search slightly better practice
    │       │
    │       └─→ NO → Use LINEAR SEARCH ✓
    │                 (Binary search will give wrong results!)
    │
    └─→ Will you search MULTIPLE times?
            │
            ├─→ YES → Consider SORTING first, then use BINARY SEARCH
            │         (Sort once, search many times efficiently)
            │
            └─→ NO → Use LINEAR SEARCH
                      (Avoid sorting overhead for one-time search)
```

### Implementation of Conditional Selection

```java
/**
 * Smart search that chooses algorithm based on data characteristics.
 *
 * WHY conditional selection: Different algorithms for different situations
 *
 * @param array Array to search
 * @param target Value to find
 * @param isSorted Whether array is sorted
 * @return Index of target if found, -1 if not found
 */
public int smartSearch(int[] array, int target, boolean isSorted) {
    // WHY check if sorted: Binary search only works on sorted data
    if (isSorted) {
        // WHY binary search: Data is sorted, take advantage of efficiency
        System.out.println("[SOL 234] Using BINARY SEARCH (data is sorted)");
        return binarySearch(array, target);
    } else {
        // WHY linear search: Data is unsorted, binary search won't work
        System.out.println("[SOL 234] Using LINEAR SEARCH (data is unsorted)");
        return linearSearch(array, target);
    }
}
```

### Real-World Decision Examples

**Example 1: Equipment Database**
- Equipment IDs: SORTED by number → Use binary search
- Equipment names: UNSORTED alphabetically → Use linear search
- Same database, different fields, different algorithms!

**Example 2: Sensor Logs**
- Temperature by Sol: SORTED chronologically → Use binary search
- Temperature by value: UNSORTED → Use linear search
- Same data, different search criteria, different algorithms!

**Example 3: One-Time Search**
- Searching 1000 unsorted items once → Linear search (1000 checks)
- Sorting then searching → Sort (expensive!) + binary search (10 checks)
- May not be worth sorting for single search

**Example 4: Repeated Searches**
- Searching 1000 items 100 times → 100,000 checks with linear search
- Sort once + 100 binary searches → Sort cost + 1,000 checks total
- Definitely worth sorting!

### Trade-Off Analysis

| Factor | Favors Linear | Favors Binary |
|--------|---------------|---------------|
| Data sorted? | No (required) | Yes (required) |
| Dataset size | Small (<100) | Large (100+) |
| Search frequency | Once or twice | Many times |
| Data changes | Frequently | Rarely |
| Implementation complexity | Simple (easier) | Moderate (more complex) |
| Memory usage | Same | Same |

**Key principle:** Choose the algorithm that fits your data characteristics and usage patterns, not just "the fastest one."

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Common Pitfalls (All 8 with Solutions)

### Pitfall 1: Binary Search Requires Sorted Data

**The Problem:**
Using binary search on unsorted data produces incorrect results. This is the #1 most common mistake with binary search.

**Example (WRONG):**
```java
int[] unsortedTemperatures = {-23, -15, -42, -18, -35, -12};  // UNSORTED!
int index = binarySearch(unsortedTemperatures, -15);
// Returns -1 (not found) even though -15 is at index 1!
```

**Why it fails:**
```
Looking for -15 in unsorted array: [-23, -15, -42, -18, -35, -12]
Mid-point: index 2, value -42
-15 > -42, so search upper half (indices 3-5)
Mid-point: index 4, value -35
-15 > -35, so search upper half (indices 5-5)
Mid-point: index 5, value -12
-15 < -12, so search lower half (empty!)
Result: Not found (WRONG! It's at index 1)
```

**The sorted version:**
```java
int[] sortedTemperatures = {-42, -35, -23, -18, -15, -12};  // SORTED!
int index = binarySearch(sortedTemperatures, -15);
// Returns 4 (CORRECT!)
```

**Solution:**
1. **Always verify** array is sorted before using binary search
2. **Document** sorted requirement in method comments
3. **Use descriptive variable names** like `sortedResourceIDs` to indicate expectation
4. **Test explicitly** with unsorted data to see it fail (Exercise 2 does this!)
5. **Consider sorting** first if data is unsorted (Lesson 7 teaches how)

**Prevention pattern:**
```java
/**
 * Searches for target in sorted array.
 *
 * REQUIRES: array must be sorted in ascending order
 * IMPORTANT: Binary search only works on sorted data!
 *
 * @param sortedArray Array to search (MUST BE SORTED!)
 * @param target Value to find
 * @return Index of target if found, -1 if not found
 */
public int binarySearch(int[] sortedArray, int target) {
    // Implementation...
}
```

---

### Pitfall 2: Off-by-One Errors in Binary Search

**The Problem:**
Incorrect mid-point calculation or boundary updates cause wrong results or infinite loops.

**Example 1 (WRONG): Incorrect boundary update**
```java
while (low <= high) {
    int mid = (low + high) / 2;

    if (array[mid] == target) {
        return mid;
    } else if (array[mid] < target) {
        low = mid;      // WRONG! Should be mid + 1
    } else {
        high = mid;     // WRONG! Should be mid - 1
    }
}
```

**Why it fails:**
```
Array: [1, 2, 3], looking for 4 (not in array)
Iteration 1: low=0, high=2, mid=1, array[mid]=2
2 < 4, so low = mid = 1
Iteration 2: low=1, high=2, mid=1, array[mid]=2
2 < 4, so low = mid = 1
Iteration 3: low=1, high=2, mid=1, array[mid]=2
INFINITE LOOP! low never changes!
```

**Example 2 (WRONG): Off-by-one in calculation**
```java
int high = array.length;  // WRONG! Should be length - 1
// array.length is one past the last valid index
```

**Solution:**
1. **Always use `mid + 1` and `mid - 1`** when updating boundaries
2. **Initialize `high = array.length - 1`** (not `array.length`)
3. **Remember:** We already checked `mid`, so exclude it from next search

**Correct pattern:**
```java
public int binarySearch(int[] array, int target) {
    int low = 0;
    int high = array.length - 1;  // CORRECT: Last valid index

    while (low <= high) {
        int mid = (low + high) / 2;

        if (array[mid] == target) {
            return mid;
        } else if (array[mid] < target) {
            low = mid + 1;   // CORRECT: Exclude mid from next search
        } else {
            high = mid - 1;  // CORRECT: Exclude mid from next search
        }
    }

    return -1;
}
```

**Memory aid:**
- Found at mid → return it
- Mid too small → search **above** mid → `low = mid + 1`
- Mid too large → search **below** mid → `high = mid - 1`

---

### Pitfall 3: Failing to Handle "Not Found" Cases

**The Problem:**
Method doesn't return proper value when item doesn't exist in array.

**Example (WRONG):**
```java
public int linearSearch(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            return i;
        }
    }
    // WRONG! No return statement - compiler error!
    // Or worse: method returns garbage value
}
```

**Compiler error:**
```
error: missing return statement
}
^
```

**Solution:**
Always include return statement for "not found" case with appropriate sentinel value:

**Index-based return:**
```java
public int linearSearch(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            return i;
        }
    }
    return -1;  // CORRECT: Sentinel value for "not found"
}
```

**Boolean return:**
```java
public boolean linearSearchBoolean(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            return true;
        }
    }
    return false;  // CORRECT: Not found
}
```

**Value return (objects):**
```java
public String searchByName(String[] names, String target) {
    for (int i = 0; i < names.length; i++) {
        if (names[i].equals(target)) {
            return names[i];
        }
    }
    return null;  // CORRECT: Sentinel for "not found"
}
```

**Why -1 for index-based:**
- Index 0 is valid (first element)
- Returning 0 would be ambiguous
- -1 is not a valid array index
- Clearly distinguishable from any real position
- Industry standard convention

---

### Pitfall 4: Infinite Loops from Wrong Mid-Point Updates

**The Problem:**
Binary search never terminates because boundaries don't properly converge.

**Example (WRONG):**
```java
while (low <= high) {
    int mid = (low + high) / 2;

    if (array[mid] == target) {
        return mid;
    } else if (array[mid] < target) {
        low = mid;      // WRONG! Can cause infinite loop
    } else {
        high = mid;     // WRONG! Can cause infinite loop
    }
}
```

**Why infinite loop occurs:**
```
Array: [1, 3, 5, 7, 9], looking for 8 (not in array)
Iteration 1: low=0, high=4, mid=2, array[mid]=5
5 < 8, so low = mid = 2
Iteration 2: low=2, high=4, mid=3, array[mid]=7
7 < 8, so low = mid = 3
Iteration 3: low=3, high=4, mid=3, array[mid]=7
7 < 8, so low = mid = 3
INFINITE LOOP! low stuck at 3!
```

**Solution:**
**Always use `mid + 1` and `mid - 1`** to ensure search space shrinks:

```java
while (low <= high) {
    int mid = (low + high) / 2;

    if (array[mid] == target) {
        return mid;
    } else if (array[mid] < target) {
        low = mid + 1;   // CORRECT: Shrinks search space
    } else {
        high = mid - 1;  // CORRECT: Shrinks search space
    }
}
```

**Why this works:**
- Each iteration **must** eliminate at least one element
- `mid + 1` and `mid - 1` exclude the element we just checked
- Search space guaranteed to shrink
- Eventually `low > high` and loop terminates

**Verification:**
```
Array: [1, 3, 5, 7, 9], looking for 8 (not in array)
Iteration 1: low=0, high=4, mid=2, array[mid]=5
5 < 8, so low = mid + 1 = 3
Iteration 2: low=3, high=4, mid=3, array[mid]=7
7 < 8, so low = mid + 1 = 4
Iteration 3: low=4, high=4, mid=4, array[mid]=9
9 > 8, so high = mid - 1 = 3
Now low=4, high=3, so low > high → loop terminates
Result: -1 (not found) - CORRECT!
```

---

### Pitfall 5: Using == Instead of .equals() for Strings

**The Problem:**
String comparison fails because `==` checks reference equality (same object in memory), not value equality (same characters).

**Example (WRONG):**
```java
public int searchCrewByName(String[] crewNames, String target) {
    for (int i = 0; i < crewNames.length; i++) {
        if (crewNames[i] == target) {  // WRONG! Compares references
            return i;
        }
    }
    return -1;
}
```

**Why it fails:**
```java
String[] crew = {"Alice", "Bob", "Charlie"};
String searchName = new String("Bob");  // Different object than crew[1]
int index = searchCrewByName(crew, searchName);
// Returns -1 (not found) even though "Bob" is at index 1!
// Because crew[1] and searchName are different objects in memory
```

**Solution:**
Use `.equals()` for String comparisons:

```java
public int searchCrewByName(String[] crewNames, String target) {
    for (int i = 0; i < crewNames.length; i++) {
        if (crewNames[i].equals(target)) {  // CORRECT! Compares values
            return i;
        }
    }
    return -1;
}
```

**Why .equals() works:**
- Compares the **content** (sequence of characters)
- Works even if strings are different objects in memory
- Standard Java convention for object comparison

**For primitives vs objects:**
- **Primitives (int, double, boolean):** Use `==` (compares values)
- **Objects (String, Integer, custom classes):** Use `.equals()` (compares content)

**Example comparison:**
```java
// Primitives: == is correct
int a = 5;
int b = 5;
if (a == b) { ... }  // CORRECT for primitives

// Strings: .equals() is correct
String s1 = "Mars";
String s2 = "Mars";
if (s1.equals(s2)) { ... }  // CORRECT for Strings
if (s1 == s2) { ... }        // WRONG! Compares references
```

---

### Pitfall 6: Ignoring Return Values

**The Problem:**
Calling search method but not capturing or using the result, making the search pointless.

**Example (WRONG):**
```java
linearSearch(sensorData, 42);  // WRONG! Result is lost
// No way to know if 42 was found or where it is!
```

**Solution:**
Always capture return value and use it:

```java
// Index-based return
int index = linearSearch(sensorData, 42);
if (index != -1) {
    System.out.println("[SOL 213] Value 42 found at index " + index);
    System.out.println("Actual value: " + sensorData[index]);
} else {
    System.out.println("[SOL 213] Value 42 not found");
}
```

```java
// Boolean return
boolean found = searchExists(sensorData, 42);
if (found) {
    System.out.println("[SOL 213] Value 42 exists in data");
} else {
    System.out.println("[SOL 213] Value 42 not in data");
}
```

**Why this matters:**
- Search methods **return information**
- Ignoring the return value wastes the search effort
- You need the result to make decisions
- Common beginner mistake from misunderstanding methods

**Pattern:**
```java
// Step 1: Call search and capture result
int result = binarySearch(sortedData, target);

// Step 2: Check result
if (result != -1) {
    // Step 3: Use the result
    processFoundItem(sortedData[result]);
} else {
    // Step 4: Handle not found case
    reportItemNotFound();
}
```

---

### Pitfall 7: Confusing Low and High Index Updates

**The Problem:**
Moving the wrong boundary based on comparison result, causing wrong results.

**Example (WRONG):**
```java
if (array[mid] == target) {
    return mid;
} else if (array[mid] < target) {
    high = mid - 1;  // WRONG! Should update low, not high
} else {
    low = mid + 1;   // WRONG! Should update high, not low
}
```

**Why it fails:**
```
Array: [1, 3, 5, 7, 9], looking for 7
Iteration 1: low=0, high=4, mid=2, array[mid]=5
5 < 7, so target is in UPPER half
But WRONG code sets high = mid - 1 = 1
Now searching [1, 3] - but 7 isn't there!
Result: Not found (WRONG!)
```

**Solution:**
Remember the logic clearly:

**When `array[mid] < target`:**
- Target is **larger** than mid value
- Target must be in **upper half** (to the right)
- Need to search **above** mid
- Update: `low = mid + 1`

**When `array[mid] > target`:**
- Target is **smaller** than mid value
- Target must be in **lower half** (to the left)
- Need to search **below** mid
- Update: `high = mid - 1`

**Memory aid:**
```
array[mid] TOO SMALL → search UPPER → move LOW up
array[mid] TOO LARGE → search LOWER → move HIGH down
```

**Correct pattern:**
```java
if (array[mid] == target) {
    return mid;  // Found it!
}
else if (array[mid] < target) {
    // Mid is too small, search upper half
    low = mid + 1;   // CORRECT
}
else {  // array[mid] > target
    // Mid is too large, search lower half
    high = mid - 1;  // CORRECT
}
```

**Verification with example:**
```
Array: [1, 3, 5, 7, 9], looking for 7
Iteration 1: low=0, high=4, mid=2, array[mid]=5
5 < 7, so low = mid + 1 = 3
Iteration 2: low=3, high=4, mid=3, array[mid]=7
7 == 7, FOUND! Return 3 - CORRECT!
```

---

### Pitfall 8: Mutating Arrays During Search

**The Problem:**
Accidentally modifying array elements while searching, often due to using assignment `=` instead of comparison `==`.

**Example (WRONG):**
```java
public int linearSearch(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] = target) {  // WRONG! Assignment, not comparison
            return i;
        }
    }
    return -1;
}
```

**What actually happens:**
```java
int[] data = {10, 20, 30, 40, 50};
int index = linearSearch(data, 99);
// After search, array is modified!
// data is now: {99, 99, 99, 99, 99}
// Original data destroyed!
```

**Why it happens:**
- `=` is assignment (sets value)
- `==` is comparison (checks equality)
- In Java, assignment returns the assigned value
- `if (array[i] = target)` assigns target to array[i], then evaluates target as boolean (nonzero = true)

**Solution:**
**Always use comparison operators, not assignment:**

```java
public int linearSearch(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {  // CORRECT! Comparison
            return i;
        }
    }
    return -1;
}
```

**Comparison operators:**
- `==` equal to
- `!=` not equal to
- `<` less than
- `>` greater than
- `<=` less than or equal
- `>=` greater than or equal

**Never use `=` in conditionals:**
```java
// WRONG
if (x = 5) { ... }     // Assignment, not comparison!

// CORRECT
if (x == 5) { ... }    // Comparison
```

**Note:** Some languages allow assignment in conditionals (like C), but in Java, this typically causes a compiler error unless assigning to boolean. Still, avoid the pattern entirely to prevent confusion.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Integration with Previous Lessons

Searching algorithms integrate concepts from ALL previous lessons:

### Integration with Lesson 1: Variables and Data Types

**Concepts Used:**
- Integer variables for indices (`low`, `high`, `mid`, `i`)
- Boolean flags for tracking (`found`)
- Variable naming conventions (camelCase)
- Sentinel values (`-1` for not found)

**Example:**
```java
int low = 0;              // Lesson 1: integer variable
int high = array.length - 1;
boolean found = false;    // Lesson 1: boolean flag
int result = -1;          // Lesson 1: sentinel value
```

### Integration with Lesson 2: Conditionals and Decision Making

**Concepts Used:**
- Comparison operators (`==`, `<`, `>`)
- If-else logic for algorithm selection
- Multi-branch conditionals in binary search
- Boolean logic for found/not found checks

**Example:**
```java
if (array[mid] == target) {      // Lesson 2: comparison
    return mid;
} else if (array[mid] < target) { // Lesson 2: multi-branch
    low = mid + 1;
} else {                          // Lesson 2: else clause
    high = mid - 1;
}
```

**Algorithm selection (Lesson 2 integration):**
```java
if (isSorted) {               // Lesson 2: conditional decision
    return binarySearch(array, target);
} else {
    return linearSearch(array, target);
}
```

### Integration with Lesson 3: Loops and Iteration

**Concepts Used:**
- For loops for linear search traversal
- While loops for binary search boundaries
- Loop conditions and termination
- Break statement for early termination

**Example (Linear Search with For Loop):**
```java
for (int i = 0; i < array.length; i++) {  // Lesson 3: for loop
    if (array[i] == target) {
        return i;
        // Could use break here (Lesson 3 concept)
    }
}
```

**Example (Binary Search with While Loop):**
```java
while (low <= high) {  // Lesson 3: while loop with dynamic condition
    int mid = (low + high) / 2;
    // Search logic...
    // Boundary updates change low/high, affecting loop condition
}
```

### Integration with Lesson 4: Arrays and Data Collections

**Concepts Used:**
- Array declaration and initialization
- Array indexing (`array[i]`, `array[mid]`)
- `array.length` property for bounds
- Array traversal patterns
- Zero-based indexing

**Example:**
```java
int[] sensorData = {45, 23, 67, 12, 89};  // Lesson 4: array initialization

for (int i = 0; i < sensorData.length; i++) {  // Lesson 4: array.length
    if (sensorData[i] == target) {             // Lesson 4: array indexing
        return i;                               // Lesson 4: zero-based index
    }
}
```

**Lesson 4 Exercise 3 pattern reused:**
```java
// Lesson 4 taught this pattern for filtering
// Lesson 6 uses it for searching with filtering (Exercise 4)
int count = 0;
for (int i = 0; i < temperatures.length; i++) {
    if (temperatures[i] > threshold) {  // Filter condition
        count++;
        // Could also search for specific values here
    }
}
```

### Integration with Lesson 5: Methods and Modular Programming

**Concepts Used:**
- Search algorithms as reusable methods
- Parameter passing (arrays, target values)
- Return values (index, boolean, value)
- Method composition (methods calling other methods)
- Method documentation with WHY comments

**Example:**
```java
/**
 * Searches array for target using linear search.
 *
 * WHY this is a method: Reusable search logic     // Lesson 5: WHY comments
 *
 * @param array Array to search                    // Lesson 5: parameters
 * @param target Value to find
 * @return Index of target, or -1 if not found    // Lesson 5: return value
 */
public int linearSearch(int[] array, int target) { // Lesson 5: method signature
    // Implementation...
}
```

**Method composition:**
```java
public int smartSearch(int[] array, int target, boolean isSorted) {
    if (isSorted) {
        return binarySearch(array, target);  // Lesson 5: method calling method
    } else {
        return linearSearch(array, target);  // Lesson 5: method calling method
    }
}
```

### Cross-Lesson Integration Summary

| Lesson | Concepts Used in Searching | Example |
|--------|---------------------------|---------|
| Lesson 1 | Variables, types, sentinel values | `int mid`, `boolean found`, return `-1` |
| Lesson 2 | Conditionals, comparisons, logic | `if (array[mid] < target)` |
| Lesson 3 | For loops, while loops, break | `for (int i = 0; i < n; i++)` |
| Lesson 4 | Arrays, indexing, length | `array[i]`, `array.length` |
| Lesson 5 | Methods, parameters, returns | `public int search(int[] array, int target)` |

**Key Insight:** Searching algorithms don't exist in isolation. They integrate concepts from every previous lesson, showing how programming skills build cumulatively.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Mars Mission Scenarios Explained

Each exercise uses realistic Mars base scenarios to contextualize the algorithms.

### Scenario 1: Rover Log Anomaly Search (Exercise 1 - Linear Search)

**Context:**
Your rover records activity logs throughout each Sol. Events are logged chronologically as they happen - system checks, sensor readings, movement records, error codes, maintenance tasks.

**The Challenge:**
Mission control reports a communication glitch around Sol 213. You need to locate ERROR_CODE_42 in the logs to diagnose the issue.

**Why Linear Search:**
- Logs are sorted by **time** (chronological order)
- You're searching by **error code**, not by time
- From the error code perspective, the data is effectively **unsorted**
- Must check each log entry sequentially until ERROR_CODE_42 is found

**Real-World Parallel:**
Like reading through a diary to find mentions of a specific person - the diary is in date order, but you're searching by name, so you must read sequentially.

**Code Pattern:**
```java
public int findErrorInLogs(int[] errorCodes, int targetError) {
    System.out.println("[SOL 213] Searching rover logs for ERROR_CODE_" + targetError);

    for (int i = 0; i < errorCodes.length; i++) {
        if (errorCodes[i] == targetError) {
            System.out.println("[SOL 213] Found at log entry " + i);
            return i;
        }
    }

    System.out.println("[SOL 213] Error code not found in logs");
    return -1;
}
```

---

### Scenario 2: Resource Coordinate Lookup (Exercise 2 - Binary Search)

**Context:**
The Mars base maintains a supply manifest listing 10,000+ resource caches scattered across the Martian surface. Each cache has a unique Resource ID number. The manifest is sorted by ID for efficient lookup.

**The Challenge:**
A rover needs supplies and requests Resource ID 5847. You must quickly locate its coordinates to dispatch the rover.

**Why Binary Search:**
- Manifest is sorted by **Resource ID** (ascending order)
- You're searching by **Resource ID** (the sorted field!)
- Dataset is large (10,000+ items)
- Binary search eliminates half the possibilities each step
- ~13 checks instead of 10,000!

**Real-World Parallel:**
Like looking up a phone number in a phone book (sorted alphabetically) - you open to the middle, decide if you need to look earlier or later, and repeat.

**Code Pattern:**
```java
public int findResourceByID(int[] sortedResourceIDs, int targetID) {
    System.out.println("[SOL 221] Searching for Resource ID " + targetID);

    int low = 0;
    int high = sortedResourceIDs.length - 1;
    int iteration = 0;

    while (low <= high) {
        iteration++;
        int mid = (low + high) / 2;

        System.out.println("  Iteration " + iteration + ": checking index " + mid +
                           ", ID " + sortedResourceIDs[mid]);

        if (sortedResourceIDs[mid] == targetID) {
            System.out.println("[SOL 221] Found at index " + mid +
                               " after " + iteration + " iterations");
            return mid;
        }
        else if (sortedResourceIDs[mid] < targetID) {
            low = mid + 1;
        }
        else {
            high = mid - 1;
        }
    }

    System.out.println("[SOL 221] Resource ID not found");
    return -1;
}
```

---

### Scenario 3: Equipment Tracking System (Exercise 3 - Algorithm Selection)

**Context:**
The equipment database tracks thousands of items across the base. Each item has multiple attributes:
- Equipment ID: **Sorted** (numerical IDs assigned sequentially)
- Equipment Name: **Unsorted** (names like "Atmospheric Processor", "Drill Bit", etc.)
- Location: **Unsorted** (items moved frequently)

**The Challenge:**
Different search queries require different algorithms:
- Search by ID → Use binary search (IDs are sorted)
- Search by name → Use linear search (names are unsorted)
- Smart search → Choose algorithm based on which field you're searching

**Why This Matters:**
- Same dataset, different perspectives
- Algorithm choice depends on **which field** you're searching
- Must understand data characteristics for each query type

**Code Pattern:**
```java
// Equipment IDs are sorted → binary search
public int searchByID(int[] sortedIDs, int targetID) {
    System.out.println("[SOL 234] Searching by ID (using BINARY search - data is sorted)");
    return binarySearch(sortedIDs, targetID);
}

// Equipment names are unsorted → linear search
public int searchByName(String[] names, String targetName) {
    System.out.println("[SOL 234] Searching by Name (using LINEAR search - data is unsorted)");
    return linearSearchString(names, targetName);
}

// Smart search with conditional logic
public int smartSearch(int[] array, int target, boolean isSorted) {
    if (isSorted) {
        System.out.println("[SOL 234] Data is SORTED → using BINARY search");
        return binarySearch(array, target);
    } else {
        System.out.println("[SOL 234] Data is UNSORTED → using LINEAR search");
        return linearSearch(array, target);
    }
}
```

**Real-World Parallel:**
Like a library database - search by ISBN (sorted, fast lookup) vs search by subject (unsorted, must check all books).

---

### Scenario 4: Environmental Monitoring System (Exercise 4 - Multi-Array Search)

**Context:**
The environmental monitoring system tracks three critical metrics across 100 Sols:
- Temperature readings (°C)
- Radiation levels (mSv/h)
- Power consumption (kWh)

All three arrays are chronologically sorted by Sol.

**The Challenge:**
Build a comprehensive search tool to:
1. Find first Sol where temperature exceeds -20°C
2. Find **all** Sols with radiation spikes above 0.5 mSv/h
3. Find Sols with power consumption below 500 kWh
4. Generate environmental report combining all findings
5. **Extension:** Find Sols where ALL THREE readings are within safe ranges

**Why This Is Complex:**
- Searching across **multiple arrays** (coordination required)
- Combining **searching with filtering** (find all matches, not just first)
- **Open-ended design** (student determines approach)
- **Creative synthesis** of all concepts from Lessons 1-6

**Pattern Examples:**

**Find first occurrence:**
```java
public int findFirstTemperatureAbove(double[] temps, double threshold) {
    System.out.println("[SOL 249] Searching for first Sol with temp > " + threshold + "°C");

    for (int i = 0; i < temps.length; i++) {
        if (temps[i] > threshold) {
            System.out.println("[SOL 249] Found at Sol " + i + ": " + temps[i] + "°C");
            return i;
        }
    }

    return -1;
}
```

**Find all occurrences (filtering + searching):**
```java
public void findAllRadiationSpikes(double[] radiation, double threshold) {
    System.out.println("[SOL 249] Searching for ALL radiation spikes > " + threshold + " mSv/h");

    int count = 0;
    for (int i = 0; i < radiation.length; i++) {
        if (radiation[i] > threshold) {
            System.out.println("  Sol " + i + ": " + radiation[i] + " mSv/h");
            count++;
        }
    }

    System.out.println("[SOL 249] Total spikes detected: " + count);
}
```

**Coordinated multi-array search (extension challenge):**
```java
public void findSafeSols(double[] temps, double[] radiation, double[] power) {
    System.out.println("[SOL 253] Finding Sols where ALL readings are safe");

    int safeCount = 0;
    for (int i = 0; i < temps.length; i++) {
        // Check if ALL THREE conditions are met
        boolean tempSafe = (temps[i] >= -30 && temps[i] <= -10);
        boolean radiationSafe = (radiation[i] < 0.5);
        boolean powerSafe = (power[i] >= 500);

        if (tempSafe && radiationSafe && powerSafe) {
            System.out.println("  Sol " + i + " is SAFE");
            safeCount++;
        }
    }

    System.out.println("[SOL 253] Total safe Sols: " + safeCount);
}
```

**Real-World Parallel:**
Like analyzing weather data across multiple sensors to identify patterns and anomalies - must coordinate information from multiple sources.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Step-by-Step Algorithm Traces

Let's trace through both algorithms step-by-step to see exactly how they work.

### Linear Search Trace

**Array:** `[45, 23, 67, 12, 89, 34, 56, 78, 90, 21]`
**Target:** `56`

```
[SOL 213] Starting Linear Search for 56

Step 1: Check index 0
  array[0] = 45
  45 == 56? No
  Continue to next element

Step 2: Check index 1
  array[1] = 23
  23 == 56? No
  Continue to next element

Step 3: Check index 2
  array[2] = 67
  67 == 56? No
  Continue to next element

Step 4: Check index 3
  array[3] = 12
  12 == 56? No
  Continue to next element

Step 5: Check index 4
  array[4] = 89
  89 == 56? No
  Continue to next element

Step 6: Check index 5
  array[5] = 34
  34 == 56? No
  Continue to next element

Step 7: Check index 6
  array[6] = 56
  56 == 56? YES! FOUND!
  Return index 6

[SOL 213] Result: Found at index 6
[SOL 213] Total checks: 7 out of 10 elements
```

**Key Observations:**
- Checked 7 elements before finding target
- If target was at index 9, would need 10 checks
- If target not in array, would check all 10 elements
- Performance: O(n) - checks grow linearly with array size

---

### Binary Search Trace

**Array:** `[12, 21, 23, 34, 45, 56, 67, 78, 89, 90]` (SORTED!)
**Target:** `56`

```
[SOL 221] Starting Binary Search for 56
Array is sorted: [12, 21, 23, 34, 45, 56, 67, 78, 89, 90]

Initial State:
  low = 0 (index of first element)
  high = 9 (index of last element)
  Search space: [12, 21, 23, 34, 45, 56, 67, 78, 89, 90]

Iteration 1:
  low = 0, high = 9
  mid = (0 + 9) / 2 = 4
  array[mid] = array[4] = 45

  Compare: 45 vs 56
  45 < 56 → Target is in UPPER half
  Update: low = mid + 1 = 5
  New search space: [56, 67, 78, 89, 90]

Iteration 2:
  low = 5, high = 9
  mid = (5 + 9) / 2 = 7
  array[mid] = array[7] = 78

  Compare: 78 vs 56
  78 > 56 → Target is in LOWER half
  Update: high = mid - 1 = 6
  New search space: [56, 67]

Iteration 3:
  low = 5, high = 6
  mid = (5 + 6) / 2 = 5
  array[mid] = array[5] = 56

  Compare: 56 vs 56
  56 == 56 → FOUND!
  Return index 5

[SOL 221] Result: Found at index 5
[SOL 221] Total iterations: 3
[SOL 221] Eliminated elements: 1st check (5), 2nd check (4), 3rd check (0)
[SOL 221] Efficiency: 3 checks instead of 7 with linear search!
```

**Key Observations:**
- Only 3 iterations to find target (vs 7 with linear search)
- Each iteration eliminated about half the remaining elements
- If array had 10,000 elements, binary search would still only need ~13 checks!
- Performance: O(log n) - checks grow logarithmically with array size

---

### Binary Search Trace (Not Found Case)

**Array:** `[12, 21, 23, 34, 45, 56, 67, 78, 89, 90]` (SORTED!)
**Target:** `50` (not in array)

```
[SOL 221] Starting Binary Search for 50
Array is sorted: [12, 21, 23, 34, 45, 56, 67, 78, 89, 90]

Iteration 1:
  low = 0, high = 9
  mid = 4, array[mid] = 45
  45 < 50 → low = 5

Iteration 2:
  low = 5, high = 9
  mid = 7, array[mid] = 78
  78 > 50 → high = 6

Iteration 3:
  low = 5, high = 6
  mid = 5, array[mid] = 56
  56 > 50 → high = 4

Iteration 4:
  low = 5, high = 4
  Condition: low <= high?
  5 <= 4? NO!
  Loop terminates

[SOL 221] Result: Not found (return -1)
[SOL 221] Search space exhausted - 50 is not in array
```

**Key Observation:** Loop terminates when `low > high`, indicating no elements left to check.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Edge Cases and How to Handle Them

### Edge Case 1: Empty Array

**Scenario:**
```java
int[] emptyArray = {};  // Length is 0
int result = linearSearch(emptyArray, 42);
```

**How Handled:**

**Linear Search:**
```java
for (int i = 0; i < emptyArray.length; i++) {  // emptyArray.length = 0
    // Loop body never executes because 0 < 0 is false
}
return -1;  // Returns "not found"
```

**Binary Search:**
```java
int low = 0;
int high = emptyArray.length - 1;  // high = -1
while (low <= high) {  // 0 <= -1 is false
    // Loop body never executes
}
return -1;  // Returns "not found"
```

**Conclusion:** Both algorithms gracefully handle empty arrays and correctly return -1 (not found).

---

### Edge Case 2: Single-Element Array

**Scenario:**
```java
int[] singleElement = {42};
```

**Test Case 1: Target in array**
```java
int result = linearSearch(singleElement, 42);
```

**Linear Search:**
```
Iteration 1: i=0
  array[0] = 42
  42 == 42? YES
  Return 0 ✓
```

**Binary Search:**
```
Iteration 1:
  low = 0, high = 0
  mid = (0 + 0) / 2 = 0
  array[0] = 42
  42 == 42? YES
  Return 0 ✓
```

**Test Case 2: Target not in array**
```java
int result = linearSearch(singleElement, 99);
```

**Linear Search:**
```
Iteration 1: i=0
  array[0] = 42
  42 == 99? NO
Loop ends
Return -1 ✓
```

**Binary Search:**
```
Iteration 1:
  low = 0, high = 0
  mid = 0
  array[0] = 42
  42 < 99? YES
  low = mid + 1 = 1
Now low=1, high=0, so low > high
Loop ends
Return -1 ✓
```

**Conclusion:** Both algorithms handle single-element arrays correctly.

---

### Edge Case 3: Target at First Position (Index 0)

**Scenario:**
```java
int[] data = {5, 12, 23, 34, 45, 56, 67, 78, 89};
int result = search(data, 5);  // Target at index 0
```

**Linear Search:**
```
Iteration 1: i=0
  array[0] = 5
  5 == 5? YES
  Return 0 immediately ✓
```

**Binary Search:**
```
Iteration 1:
  low = 0, high = 8
  mid = 4
  array[4] = 45
  45 > 5? YES
  high = 3

Iteration 2:
  low = 0, high = 3
  mid = 1
  array[1] = 12
  12 > 5? YES
  high = 0

Iteration 3:
  low = 0, high = 0
  mid = 0
  array[0] = 5
  5 == 5? YES
  Return 0 ✓
```

**Conclusion:** Both algorithms correctly find target at first position. Linear search is optimal here (1 check vs 3).

---

### Edge Case 4: Target at Last Position

**Scenario:**
```java
int[] data = {5, 12, 23, 34, 45, 56, 67, 78, 89};
int result = search(data, 89);  // Target at last index (8)
```

**Linear Search:**
```
Checks indices 0, 1, 2, 3, 4, 5, 6, 7, 8
Returns 8 after checking all 9 elements
Worst case for linear search
```

**Binary Search:**
```
Iteration 1: mid=4, array[4]=45, 45<89 → low=5
Iteration 2: mid=6, array[6]=67, 67<89 → low=7
Iteration 3: mid=7, array[7]=78, 78<89 → low=8
Iteration 4: mid=8, array[8]=89, 89==89 → Return 8
Only 4 checks! Much better than linear search
```

**Conclusion:** Binary search significantly better when target is at end of large array.

---

### Edge Case 5: Multiple Occurrences of Target

**Scenario:**
```java
int[] data = {5, 12, 23, 23, 23, 45, 56, 67, 89};
int result = search(data, 23);  // Three occurrences at indices 2, 3, 4
```

**Linear Search:**
```
Returns index 2 (first occurrence from left)
Consistent behavior: always returns leftmost match
```

**Binary Search:**
```
May return index 2, 3, or 4 depending on mid-point calculations
Not guaranteed to return leftmost match
Returns whichever occurrence it finds first
```

**Conclusion:** If you need the **first** occurrence, use linear search. If you just need **any** occurrence, binary search is fine.

**To find ALL occurrences:**
```java
public void findAllOccurrences(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            System.out.println("Found at index " + i);
        }
    }
}
// Must use linear search to check every element
```

---

### Edge Case 6: Array with All Same Values

**Scenario:**
```java
int[] allSame = {7, 7, 7, 7, 7, 7, 7, 7, 7, 7};
int result = search(allSame, 7);
```

**Linear Search:**
```
Iteration 1: array[0] = 7, 7 == 7? YES
Returns 0 immediately (first element)
```

**Binary Search:**
```
Iteration 1:
  mid = 4
  array[4] = 7
  7 == 7? YES
Returns 4 (middle element)
```

**Searching for value not in array:**
```java
int result = search(allSame, 99);
```
Both algorithms correctly return -1 (not found).

---

### Edge Case 7: Target at Boundary (Just Inside Array Range)

**Scenario (Binary Search):**
```java
int[] sorted = {10, 20, 30, 40, 50};
```

**Boundary Test 1:** Target = 10 (minimum value)
```
Binary search navigates to first element
Returns 0 ✓
```

**Boundary Test 2:** Target = 50 (maximum value)
```
Binary search navigates to last element
Returns 4 ✓
```

**Boundary Test 3:** Target = 9 (just below minimum)
```
Binary search exhausts left side
Returns -1 ✓
```

**Boundary Test 4:** Target = 51 (just above maximum)
```
Binary search exhausts right side
Returns -1 ✓
```

**Conclusion:** Binary search correctly handles boundary conditions without off-by-one errors (if implemented correctly with `mid + 1` and `mid - 1`).

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Glossary of Terms

### Algorithm
A step-by-step procedure for solving a problem or performing a task. Searching algorithms are procedures for finding items in data collections.

### Array
A data structure storing a collection of elements (values) accessible by index. Arrays in this lesson are one-dimensional with zero-based indexing.

### Binary Search
A searching algorithm that works on **sorted** arrays by repeatedly dividing the search space in half. Eliminates half the possibilities each iteration.

### Boundary
In binary search, the `low` and `high` indices that define the current search space. Updated each iteration to shrink the search space.

### Comparison
Checking whether two values are equal, less than, or greater than each other using operators like `==`, `<`, `>`.

### Divide-and-Conquer
An algorithm design strategy that breaks a problem into smaller subproblems. Binary search uses this by dividing the search space in half each iteration.

### Edge Case
An unusual or extreme situation that might cause an algorithm to fail. Examples: empty array, single element, target at boundaries.

### Index
The position of an element in an array. Arrays use zero-based indexing: first element is at index 0, second at index 1, etc.

### Linear Search
A simple searching algorithm that checks each element sequentially from start to end. Works on any data (sorted or unsorted).

### Logarithm (log)
The inverse of exponentiation. log₂(1000) ≈ 10 means 2^10 ≈ 1000. Binary search's performance is logarithmic.

### Mid-Point
In binary search, the middle element of the current search space, calculated as `mid = (low + high) / 2`.

### O(n) Notation
"Big O of n" - describes algorithms whose time grows linearly with input size. Linear search is O(n).

### O(log n) Notation
"Big O of log n" - describes algorithms whose time grows logarithmically with input size. Binary search is O(log n).

### Return Pattern
The way a search method returns its result: index-based (return position), boolean (return true/false), or value (return item itself).

### Sentinel Value
A special value indicating a particular condition. In searching, -1 is commonly used as a sentinel for "not found" because -1 is not a valid array index.

### Sequential Search
Another name for linear search - checking elements in sequence, one after another.

### Sorted Array
An array where elements are arranged in order (ascending or descending). Required for binary search to work correctly.

### Time Complexity
A measure of how an algorithm's running time grows as input size increases. Linear search: O(n), Binary search: O(log n).

### Traversal
The process of visiting each element in a data structure. Linear search traverses the array from start to end.

### Unsorted Array
An array where elements are not in any particular order. Binary search does not work on unsorted arrays; use linear search instead.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Forward References

### Lesson 7: Sorting Algorithms

**What You'll Learn:**
- How to transform unsorted data into sorted data
- Multiple sorting algorithms (Bubble Sort, Selection Sort, Insertion Sort)
- Performance comparison between sorting algorithms
- When to use which sorting algorithm

**Why It Matters:**
- Binary search requires sorted data
- Sorting + binary search is a powerful combination
- Once you master sorting, you can prepare any data for efficient searching
- Many real-world problems require both sorting and searching

**Preview:**
```
Unsorted data → [Lesson 7: Sort] → Sorted data → [Lesson 6: Binary Search] → Found!
```

**Connection:**
Exercise 2 demonstrates that binary search fails on unsorted data. Lesson 7 teaches you how to fix that by sorting first!

---

### Lesson 8: Recursion

**What You'll Learn:**
- Recursive function calls (functions calling themselves)
- Base cases and recursive cases
- Recursive implementations of algorithms
- When to use recursion vs iteration

**Why It Matters:**
- Binary search can be implemented recursively
- Recursion provides elegant solutions for divide-and-conquer algorithms
- Many advanced algorithms use recursion

**Preview (Recursive Binary Search):**
```java
public int binarySearchRecursive(int[] array, int target, int low, int high) {
    if (low > high) {
        return -1;  // Base case: not found
    }

    int mid = (low + high) / 2;

    if (array[mid] == target) {
        return mid;  // Base case: found
    } else if (array[mid] < target) {
        return binarySearchRecursive(array, target, mid + 1, high);  // Recursive call
    } else {
        return binarySearchRecursive(array, target, low, mid - 1);   // Recursive call
    }
}
```

---

### Lesson 9: Object-Oriented Programming

**What You'll Learn:**
- Creating classes and objects
- Encapsulation and data hiding
- Methods operating on object data
- Reusable components

**Why It Matters:**
- Encapsulate search algorithms in reusable classes
- Search objects with complex properties
- Build sophisticated data structures with built-in search

**Preview:**
```java
public class SearchableInventory {
    private Item[] items;

    public Item findByID(int id) {
        // Search for Item object by ID
        // Return the Item object itself (Pattern 3)
    }

    public Item findByName(String name) {
        // Search for Item object by name
        // Return the Item object itself
    }
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Conclusion

You've learned the fundamentals of searching algorithms:
- **Linear search** for any data, checking each element sequentially
- **Binary search** for sorted data, eliminating half the possibilities each step
- **Algorithm selection** based on data characteristics
- **Three return patterns** with different use cases
- **Integration** with all previous lesson concepts

**Key Takeaways:**
1. Binary search is dramatically faster than linear search for large sorted datasets
2. Binary search **requires** sorted data to work correctly
3. The best algorithm depends on your data and usage patterns, not just raw speed
4. Searching integrates arrays, loops, conditionals, methods, and decision-making
5. Edge cases must be handled explicitly (not found, empty arrays, boundaries)

**You're Now Ready For:**
- Lesson 7: Sorting Algorithms (create sorted data for binary search)
- Real-world programming challenges involving data lookup
- More advanced data structures and algorithms

**Practice Exercises:**
- Complete all 4 exercises in order
- Experiment with different array sizes and target values
- Trace both algorithms by hand to understand their mechanics
- Build your multi-array search tool (Exercise 4)

**Mars Mission Status:**
You now have the tools to efficiently manage and search through the massive amounts of data generated by Mars base operations. Whether locating supplies, analyzing sensor readings, or tracking equipment, you can choose and implement the right search algorithm for the job.

**Sol 253: Mission Milestone Achieved** ✓

================================================================================
                       MARS MISSION PROGRAMMING ACADEMY
                          Lesson 6: Searching Algorithms
                  "Finding Order in the Martian Data Landscape"
================================================================================

---
