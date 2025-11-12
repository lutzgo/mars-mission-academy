# Lesson 4: Arrays and Data Collections

## Mars Mission Programming Academy

**Mission Context:** As a Mars rover data analyst, you will learn to process collections of sensor readings using arrays—the fundamental data structure for storing and analyzing multiple related values efficiently.

---

## Quick Start Guide

### Prerequisites
Before starting Lesson 4, you should have completed:
- ✅ **Lesson 1:** Variables and Sensor Data (Sol 1-30)
- ✅ **Lesson 2:** Conditionals and Decision Making (Sol 31-60)
- ✅ **Lesson 3:** Loops and Iteration (Sol 90-130)

**New Concept in Lesson 4:** Arrays allow you to store multiple related values in a single variable. Instead of tracking temperature readings in separate variables (`temp1`, `temp2`, `temp3`...), you can use a single array: `temperatures[]`.

### Lesson Overview

**Mission Timeframe:** Sol 131-171 (41 Sols)
**Estimated Time:** 4-6 hours total (2-3 class periods or extended self-study)
**Core Concept:** Working with arrays to store and process collections of data

---

## What You'll Learn

By the end of this lesson, you will be able to:

1. **Declare and initialize 1D arrays** using multiple syntax forms
2. **Access array elements** using index notation with proper bounds checking
3. **Traverse arrays** using both standard for loops and enhanced for-each loops
4. **Apply array.length property** correctly (without parentheses)
5. **Implement common array operations:** find min/max, calculate average, search, count
6. **Use the accumulator pattern** with arrays (reinforcement from Lesson 3)
7. **Work with parallel arrays** (multiple related arrays)
8. **Integrate arrays with conditionals** (from Lesson 2) for filtering and categorization
9. **Integrate arrays with loops** (from Lesson 3) for traversal and processing
10. **Understand and avoid common array pitfalls** (7 pitfalls explicitly covered)
11. **Explain when to use standard for vs for-each loops** (demonstrate understanding of trade-offs)
12. **Work with 2D arrays** for grid-based data (basic introduction in Exercise 4)
13. **Debug ArrayIndexOutOfBoundsException** and related errors

---

## Files in This Lesson

### Core Files
- **README.md** (this file) - Quick start guide and troubleshooting
- **lesson04.md** - Comprehensive tutorial on arrays (~3,000 lines)
- **package.bluej** - BlueJ project configuration (2×2 grid layout)

### Exercise Files (Complete in Order)
1. **Exercise01.java** - Week-Long Temperature Log (Sol 131-137)
2. **Exercise02.java** - Parallel Sensor Data (Sol 138-144)
3. **Exercise03.java** - Search and Filter Mission Data (Sol 145-164)
4. **Exercise04_Extension.java** - 2D Grid Analysis (Sol 165-171)

### Reference Implementation
- **MarsRoverArrays_REFERENCE_ONLY.java** - Complete working examples of all array concepts

### Solution Files
Located in `/solutions/lesson-04-arrays-and-data-collections/`:
- Exercise01_Solution.java
- Exercise02_Solution.java
- Exercise03_Solution.java
- Exercise04_Extension_Solution.java
- MarsRoverArrays_Solution.java

**Important:** Attempt each exercise before looking at solutions!

---

## Exercise Progression

### 1. Exercise01.java - Week-Long Temperature Log
**START HERE!**

**Learning Focus:** Array basics, declaration, initialization, traversal
**Mission Context:** Analyze 7 Sols of temperature readings (Sol 131-137)
**Operations:** Display all, find coldest, find warmest, calculate average
**Scaffolding:** Heavy (60% provided - lots of starter code)
**Time Estimate:** 30-40 minutes

**Key Concepts:**
- Array declaration and literal initialization
- Zero-based indexing (first element at index 0)
- Using array.length property (no parentheses!)
- Basic for loop traversal

---

### 2. Exercise02.java - Parallel Sensor Data
**Complete After Exercise 1**

**Learning Focus:** Multiple arrays, for-each loops, synchronized traversal
**Mission Context:** Track temperature and radiation simultaneously (Sol 138-144)
**Operations:** Calculate both averages, find highest combined, threshold analysis
**Scaffolding:** Moderate (40% provided - some structure, more implementation)
**Time Estimate:** 35-45 minutes

**Key Concepts:**
- Working with multiple related arrays (parallel arrays)
- Enhanced for-each loop introduction
- When to use for-each vs standard for loop
- Multiple accumulator variables

---

### 3. Exercise03.java - Search and Filter Mission Data
**Integration Exercise - Combines All Previous Lessons**

**Learning Focus:** Arrays + conditionals + loops integration
**Mission Context:** Search extended mission data for anomalies (Sol 145-164)
**Operations:** Count thresholds, linear search, filtered statistics
**Scaffolding:** Light (20% provided - minimal structure, you design logic)
**Time Estimate:** 45-60 minutes

**Key Concepts:**
- Linear search with boolean flags
- Filtering data with conditionals
- Multiple accumulator variables
- Integration of Lessons 1-4

---

### 4. Exercise04_Extension.java - 2D Grid Analysis
**Advanced Application - Apply All Concepts Independently**

**Learning Focus:** 2D arrays, nested loops, comprehensive integration
**Mission Context:** Analyze terrain elevation grid from survey (Sol 165-171)
**Operations:** Find max/min with coordinates, average, count criteria, display grid
**Scaffolding:** Minimal (10% provided - demonstrate mastery)
**Time Estimate:** 55-70 minutes

**Key Concepts:**
- 2D array declaration and coordinate access
- Nested loops (outer=rows, inner=columns)
- All previous lessons combined
- Independent problem-solving

---

## How to Use This Lesson

### Step-by-Step Workflow

1. **Open Project in BlueJ**
   - Open the `lesson-04-arrays-and-data-collections` folder in BlueJ
   - You should see a 2×2 grid of exercise classes plus the reference class

2. **Read Core Concepts**
   - Open `lesson04.md` and read Sections 1-4 (Array Fundamentals)
   - Focus on understanding arrays, indexing, and initialization

3. **Study Reference Implementation**
   - Open `MarsRoverArrays_REFERENCE_ONLY.java`
   - Read through the complete working examples
   - Try invoking methods to see outputs

4. **Complete Exercises in Order**
   - **Do NOT skip ahead!** Each exercise builds on the previous one
   - Read the entire exercise file before coding
   - Complete all TODO markers
   - Test your code frequently in BlueJ

5. **Check Solutions After Attempting**
   - **Important:** Try solving first before looking at solutions
   - Solutions include WHY-focused comments explaining rationale
   - Compare your approach to the solution approach

6. **Answer Reflection Questions**
   - Each exercise ends with reflection questions
   - These test understanding, not just coding ability
   - Think about "why" not just "how"

7. **Review Common Pitfalls**
   - Read `lesson04.md` Section 11 (7 Common Pitfalls)
   - Understand how to avoid each pitfall
   - These prevent frustration and debugging time

---

## Troubleshooting Tips (Array-Specific)

### ArrayIndexOutOfBoundsException
**Error Message:** `java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7`

**What This Means:**
You tried to access an array element at an invalid index. For an array with length 7, valid indices are 0-6 (not 1-7!).

**Common Causes:**
1. Using `temps[7]` when array length is 7 (valid: 0-6)
2. Loop condition: `i <= array.length` should be `i < array.length`
3. Forgetting zero-based indexing (first element is index 0, not 1)

**How to Fix:**
```java
// WRONG:
for (int i = 0; i <= temps.length; i++) {  // Goes too far!
    System.out.println(temps[i]);
}

// CORRECT:
for (int i = 0; i < temps.length; i++) {  // Stops at length-1
    System.out.println(temps[i]);
}
```

**Remember:** For an array with 7 elements:
- First index: 0
- Last index: 6 (which is length - 1)
- Valid range: [0, 6]

---

### array.length vs String.length()
**Error Message:** `cannot find symbol - variable length`

**What This Means:**
You used `array.length()` with parentheses, but arrays use a property (no parentheses).

**The Difference:**
```java
// ARRAYS use .length (property - NO parentheses):
double[] temps = new double[7];
System.out.println(temps.length);  // Correct: 7

// STRINGS use .length() (method - WITH parentheses):
String mission = "Mars";
System.out.println(mission.length());  // Correct: 4

// DON'T MIX THEM UP:
System.out.println(temps.length());   // ERROR! Arrays don't have length()
System.out.println(mission.length);   // ERROR! Strings don't have length property
```

**Mnemonic Device:** "Arrays don't need parentheses, Strings do"

---

### Off-By-One Errors in Loops
**Problem:** Loop runs one too many or one too few times

**Common Mistake:**
```java
// WRONG: Runs 8 times (0 through 7) - crashes on temps[7]
for (int i = 0; i <= temps.length; i++) {
    System.out.println(temps[i]);
}

// CORRECT: Runs 7 times (0 through 6)
for (int i = 0; i < temps.length; i++) {
    System.out.println(temps[i]);
}
```

**Rule of Thumb:**
- Use `i < array.length` (not `i <= array.length`)
- Last valid index is always `array.length - 1`

---

### For-Each Loop Usage Errors
**Error:** Trying to use index in for-each loop

**What This Means:**
For-each loops give you element values, not indices. If you need the index (like Sol numbers), use a standard for loop.

**When to Use Each:**

**Standard For Loop (when you NEED the index):**
```java
for (int i = 0; i < temperatures.length; i++) {
    System.out.println("Sol " + (131 + i) + ": " + temperatures[i]);
    // ↑ Need index to calculate Sol number
}
```

**Enhanced For-Each (when you DON'T need the index):**
```java
for (double temp : temperatures) {
    if (temp < -40.0) {
        System.out.println("Extreme cold: " + temp);
    }
    // ↑ Only care about the value, not position
}
```

**Decision Rule:**
- Need index/position? → Use standard for loop
- Only need values? → Use for-each loop (cleaner!)

---

### Uninitialized Array Elements
**Problem:** Assuming empty arrays have no values

**What Actually Happens:**
```java
double[] temps = new double[7];
// All elements are 0.0 by default (not "empty"!)
System.out.println(temps[0]);  // Prints: 0.0
```

**Default Values by Type:**
- `int[]` → all elements are 0
- `double[]` → all elements are 0.0
- `boolean[]` → all elements are false
- `String[]` → all elements are null

**Why This Matters:**
Default values are NOT errors, but they may not represent valid data. Always initialize arrays explicitly before using them for real data.

---

### Infinite Loops (Still Relevant!)
**From Lesson 3, but applies to array traversal:**

If you forget to increment your loop variable, you'll get stuck:

```java
// WRONG: Infinite loop - i never changes!
int i = 0;
while (i < temps.length) {
    System.out.println(temps[i]);
    // MISSING: i++;
}

// CORRECT:
int i = 0;
while (i < temps.length) {
    System.out.println(temps[i]);
    i++;  // Must increment!
}
```

**If stuck:** Click "Terminate" in BlueJ Terminal window

---

## Common Questions

**Q: Why do arrays start at index 0 instead of 1?**
A: This is a historical convention in programming. Think of the index as an "offset" from the beginning of the array. The first element has offset 0 (no offset), second has offset 1, etc.

**Q: Can I change the size of an array after creating it?**
A: No, arrays are fixed-size once created. To change size, you must create a new array. This limitation will motivate ArrayList in Lesson 5!

**Q: When should I use for-each vs standard for loop?**
A: Use for-each when you only need element values (cleaner syntax). Use standard for when you need:
- The index/position
- To modify array elements
- To skip elements
- Reverse traversal

**Q: What's the difference between 1D and 2D arrays?**
A: 1D arrays are like a single row of data. 2D arrays are like a grid or table with rows and columns. Exercise 4 introduces 2D arrays for terrain maps.

**Q: Do I need to memorize all 7 common pitfalls?**
A: No, but read through them once. When you encounter an error, refer back to the pitfall sections in `lesson04.md`. Prevention is easier than debugging!

---

## What's Next

### After Lesson 4, you'll be ready for:

**Lesson 5: ArrayList and Dynamic Collections**
- Arrays' fixed-size limitation will motivate ArrayList
- All array operations transfer to ArrayList methods
- For-each loops work with ArrayLists too!
- Dynamic resizing solves array size problem

**Why Learn Arrays First?**
Understanding arrays provides the foundation for all collection types. ArrayList is built on arrays internally, so mastering arrays now makes future lessons easier.

---

## Sol Numbering Reference

**Lesson 4 Mission Timeline:** Sol 131-171 (41 Sols total)

| Exercise | Sol Range | Mission Duration | Mission Phase |
|----------|-----------|------------------|---------------|
| Exercise 1 | Sol 131-137 | 7 Sols | Week-long temperature analysis |
| Exercise 2 | Sol 138-144 | 7 Sols | Parallel sensor monitoring |
| Exercise 3 | Sol 145-164 | 20 Sols | Extended mission data search |
| Exercise 4 | Sol 165-171 | 7 Sols | Geological grid survey |

**Narrative Continuity:**
- Lesson 1: Sol 1-30 (Variables and sensor basics)
- Lesson 2: Sol 31-60 (Decision-making with conditionals)
- Lesson 3: Sol 90-130 (Iteration and loops)
- **Lesson 4: Sol 131-171** ← You are here
- Lesson 5: Sol 172+ (Dynamic collections with ArrayList)

---

## BlueJ IDE Compatibility

**Tested with:** BlueJ 5.x and higher
**No External Dependencies Required**

**BlueJ Tips:**
- Right-click any exercise class → Compile
- Right-click MarsRoverArrays_REFERENCE_ONLY → New [ClassName]() → Right-click instance → Invoke methods
- Terminal window shows output (resize if needed)
- Use "Terminate" button if stuck in infinite loop
- Errors appear in Terminal with line numbers

---

## Need Help?

1. **Read the error message carefully** - It tells you the line number and problem
2. **Check lesson04.md** - Comprehensive explanations and examples
3. **Review MarsRoverArrays_REFERENCE_ONLY.java** - Working examples of all concepts
4. **Read the Troubleshooting section above** - Common array-specific errors
5. **Check the solution file** - After attempting, see the WHY-focused explanations
6. **Answer reflection questions** - They test understanding and surface gaps

---

## Lesson Completion Checklist

Use this checklist to track your progress:

- [ ] Read lesson04.md Sections 1-4 (Array Fundamentals)
- [ ] Study MarsRoverArrays_REFERENCE_ONLY.java
- [ ] Complete Exercise 1 (30-40 min)
- [ ] Check Exercise 1 solution after attempt
- [ ] Answer Exercise 1 reflection questions
- [ ] Read lesson04.md Sections 5-8 (Traversal and Operations)
- [ ] Complete Exercise 2 (35-45 min)
- [ ] Check Exercise 2 solution after attempt
- [ ] Answer Exercise 2 reflection questions
- [ ] Read lesson04.md Sections 9-10 (Integration)
- [ ] Complete Exercise 3 (45-60 min)
- [ ] Check Exercise 3 solution after attempt
- [ ] Answer Exercise 3 reflection questions
- [ ] Read lesson04.md Section 11 (2D Arrays)
- [ ] Complete Exercise 4 (55-70 min)
- [ ] Check Exercise 4 solution after attempt
- [ ] Answer Exercise 4 reflection questions
- [ ] Review all 7 common pitfalls (lesson04.md Section 11)
- [ ] Attempt optional additional challenges

**Total Time:** 4-6 hours (take breaks between exercises!)

---

## Summary

**Total Files:** 13 (8 lesson files + 5 solution files)
**Total Mission Duration:** 41 Sols (131-171)
**Total Exercises:** 4 (progressive scaffolding from heavy to minimal)
**Key Concepts:** 1D arrays, 2D arrays, for-each loops, parallel arrays, 7 common pitfalls
**Integration:** Combines all previous lessons (variables, conditionals, loops, arrays)
**Learning Objectives:** 13 total
**Time Commitment:** 4-6 hours

**Remember:** Arrays are fundamental! Master these concepts now, and all future data structures (ArrayList, HashMap, etc.) will make sense.

---

**Ready to begin? Start with Exercise01.java and good luck, mission data analyst!**

**[SOL 131] MISSION STATUS: ARRAY TRAINING INITIATED**
