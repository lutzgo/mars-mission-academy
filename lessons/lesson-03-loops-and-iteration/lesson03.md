# Lesson 3: Loops and Iteration - Complete Guide

================================================================================
     MARS MISSION PROGRAMMING ACADEMY - LESSON 03: LOOPS & ITERATION
                         PATH PLANNING & ITERATIVE OPERATIONS
================================================================================
        [o-->]              SOL 90-130 (40 SOLS)
                     Systematic Scanning | Repeated Exploration
================================================================================

## Overview

Welcome to Lesson 3 of the Mars Mission Programming Academy! You've mastered storing data (Lesson 1) and making decisions (Lesson 2). Now you'll teach the rover to perform repetitive operations efficiently - a critical capability for autonomous Mars exploration.

**What You'll Build:**
In this lesson, you'll implement systems that enable the rover to:
- Execute countdown sequences for system initialization
- Process sensor readings across multiple Martian days (Sols)
- Analyze data patterns over extended time periods
- Scan grid areas systematically for geological surveys

**Core Concept:**
Loops allow your program to repeat operations without copying code. Instead of writing 100 lines to check 100 sensor readings, you write one loop that iterates 100 times. This is how real Mars rovers handle long-term monitoring and systematic data collection.

**Learning Objectives:**
By completing this lesson, you will master the fundamental iteration structures that power all repetitive computation, from processing sensor data to analyzing patterns across time.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Mission Context

### Building on Lessons 1 and 2

**Lesson 1 Recap:** You learned to **store** sensor data in variables:
```java
double temperature = -45.3;
int battery = 65;
double radiation = 0.18;
```

**Lesson 2 Recap:** You learned to **make decisions** based on that data:
```java
if (temperature < -60) {
    System.out.println("Extreme cold warning");
}
if (battery < 20 && !isCharging) {
    System.out.println("Conserve power");
}
```

**Lesson 3 Challenge:** Now perform these operations **repeatedly** over time:
```java
// Process temperature readings for 10 Sols and calculate average
double temperatureTotal = 0.0;
for (int sol = 92; sol <= 101; sol++) {
    double temperature = /* reading for this sol */;
    temperatureTotal += temperature;
}
double average = temperatureTotal / 10;

// Analyze 20 Sols of data and count how many times conditions are true
int extremeColdCount = 0;
for (int sol = 102; sol <= 121; sol++) {
    double temperature = /* reading for this sol */;
    if (temperature < -60) {
        extremeColdCount++;
    }
}
```

**Programming is cumulative** - each lesson builds on previous concepts. Loops enable you to apply your variable and conditional skills across extended time periods, just like real Mars rovers.

### Sol Numbering Continuity

The Mars mission timeline continues:
- **Lesson 1:** Sol 1-50 (initial data collection systems)
- **Lesson 2:** Sol 51-89 (decision-making capabilities)
- **Lesson 3:** Sol 90-130 (iterative operations for extended monitoring)

This continuity reinforces the narrative of building increasingly sophisticated autonomous rover systems over time.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## How to Complete This Lesson

### Recommended Learning Path

1. **Read conceptual sections first** (30-40 minutes)
   - Understanding Loops
   - While Loops, For Loops, Do-While Loops, Nested Loops
   - Accumulator Pattern and Common Pitfalls sections

2. **Study the reference implementation** (20-25 minutes)
   - Open `MarsRoverIterations_REFERENCE_ONLY.java`
   - Read teaching comments carefully
   - Run it in BlueJ to see loops in action
   - Compare sections to exercise requirements

3. **Complete exercises in sequence** (90-120 minutes)
   - Exercise 1: while loops (15-20 min)
   - Exercise 2: for loops and accumulator pattern (20-25 min)
   - Exercise 3: loops + conditionals integration (25-30 min)
   - Exercise 4: nested loops OPTIONAL (30-45 min)

4. **Answer reflection questions** (15-20 minutes)
   - Test your conceptual understanding
   - Practice tracing loop execution
   - Predict iteration counts

**Total Time:** 2.5-3.5 hours for complete mastery

### Learning Tips

- **Don't skip the infinite loop warnings!** This is the #1 most common loop mistake.
- **Practice predicting iteration counts** before running code - this builds intuition.
- **Trace nested loop execution by hand** to understand execution order deeply.
- **Connect to previous lessons** - recognize where you're using Lesson 1 variables and Lesson 2 conditionals.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- Understanding Loops -----------------------------------------------------------

## Understanding Loops

### What Are Loops?

**Definition:** A loop is a programming structure that repeats a block of code multiple times.

**Why Loops Matter:**
Imagine you need to check temperature readings for 100 Sols. Without loops:
```java
// Sol 1
double temp1 = -45.3;
System.out.println("[SOL 1] Temp: " + temp1);

// Sol 2
double temp2 = -46.7;
System.out.println("[SOL 2] Temp: " + temp2);

// ... 98 more times! 😱
```

With loops:
```java
for (int sol = 1; sol <= 100; sol++) {
    double temperature = /* get reading for this sol */;
    System.out.println("[SOL " + sol + "] Temp: " + temperature);
}
// Just 4 lines handle all 100 Sols! ✨
```

**Real-World Connection:**
The Mars rovers Curiosity and Perseverance use loops constantly:
- Monitoring atmospheric conditions every hour
- Scanning panoramic images pixel by pixel
- Checking system health across all components
- Processing scientific data from multiple instruments

Without loops, these rovers would need thousands of lines of repetitive code. Loops make autonomous operation practical.

### The Three Loop Types

**1. while loops** - Condition-based repetition
```java
while (condition) {
    // Repeat while condition is true
}
```
Use when: Iteration count unknown, condition-based logic, countdowns

**2. for loops** - Count-controlled repetition
```java
for (initialization; condition; increment) {
    // Repeat for known range
}
```
Use when: Exact iteration count known, counting through ranges

**3. do-while loops** - Execute-then-check
```java
do {
    // Execute at least once
} while (condition);
```
Use when: Loop body must execute at least once (less common)

**We'll focus primarily on while and for loops**, with do-while introduced for awareness.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- While Loops -----------------------------------------------------------------

## While Loops

### Concept and Syntax

**Think of a while loop as giving the rover repeated instructions:**

"**While** the countdown is greater than 0, keep announcing the time remaining."

The rover checks the condition **before each iteration**:
- If TRUE: Execute the loop body again
- If FALSE: Stop looping, continue with rest of program

**Syntax:**
```java
while (condition) {
    // Code to repeat
    // Must modify condition variable eventually!
}
```


[ASCII Diagram Description: While loop flowchart showing condition-first structure with potential zero iterations if condition initially false.]

    +------------------+
    | Check condition? |  <--------+
    +------------------+           |
             |                     |
        +----+----+                |
        |         |                |
      true      false              |
        |         |                |
        v         v                |
   +----------+  (exit)            |
   | Execute  |                    |
   | body     |                    |
   +----------+                    |
        |                          |
        +--------------------------+
        (loop back to condition)

**Caption:** While loops check the condition BEFORE each iteration. If the condition is false initially, the body never executes. This differs from for loops which guarantee at least the initialization step.


### Mars Mission Example: System Countdown

```java
System.out.println("[SOL 90] PRIMARY SYSTEMS COUNTDOWN:");

int countdown = 10;  // Initialize loop control variable

while (countdown > 0) {  // Check condition BEFORE each iteration
    System.out.println("[SOL 90] T-minus " + countdown + " seconds...");
    countdown--;  // CRITICAL: Modify control variable to avoid infinite loop
}

System.out.println("[SOL 90] LAUNCH COMPLETE");
```

**Output:**
```
[SOL 90] PRIMARY SYSTEMS COUNTDOWN:
[SOL 90] T-minus 10 seconds...
[SOL 90] T-minus 9 seconds...
[SOL 90] T-minus 8 seconds...
[SOL 90] T-minus 7 seconds...
[SOL 90] T-minus 6 seconds...
[SOL 90] T-minus 5 seconds...
[SOL 90] T-minus 4 seconds...
[SOL 90] T-minus 3 seconds...
[SOL 90] T-minus 2 seconds...
[SOL 90] T-minus 1 seconds...
[SOL 90] LAUNCH COMPLETE
```

**Execution Trace:**
1. `countdown = 10`, check `10 > 0` → TRUE, execute body
2. Print "T-minus 10...", decrement to 9
3. Check `9 > 0` → TRUE, execute body
4. Print "T-minus 9...", decrement to 8
5. ...continues...
10. `countdown = 1`, check `1 > 0` → TRUE, execute body
11. Print "T-minus 1...", decrement to 0
12. Check `0 > 0` → FALSE, exit loop

**Loop executed 10 times total.**

### When to Use While Loops

✅ **Good use cases:**
- Countdown sequences (starting value → 0)
- Condition-based iteration (repeat until success)
- Unknown iteration count (wait until temperature stabilizes)
- Input validation loops (repeat until valid input - future lesson)

❌ **Avoid while loops when:**
- You know exact iteration count (use for loop instead)
- You're counting through a specific range (for loop is clearer)

### Key Points

1. **Condition checked BEFORE each iteration** - Loop might not execute at all if initially false
2. **Must modify loop control variable** - Otherwise infinite loop!
3. **Natural for countdowns** - Start high, decrement, stop at threshold
4. **Flexible termination** - Can have complex conditions (`while (temp > -60 && attempts < 10)`)

**Connection to Exercise 1:** You'll implement while loops for rover system initialization countdowns.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- For Loops -------------------------------------------------------------------

## For Loops

### Concept and Syntax

**Think of a for loop as counting through a sequence:**

"**For** each Sol from 92 to 101, process that Sol's sensor reading."

A for loop has **three parts** that work together:

**Syntax:**
```java
for (initialization; condition; increment) {
    // Code to repeat
}
```

**Three Parts:**
1. **Initialization** - Declare and set starting value (`int sol = 92`)
2. **Condition** - Continue while this is true (`sol <= 101`)
3. **Increment** - How to move to next iteration (`sol++`)


[ASCII Diagram Description: For loop flow diagram showing initialization, condition check, body execution, increment, and loop-back with exit path.]

    +----------------------+
    | 1. Initialization    |
    |    int i = 0         |
    +----------+-----------+
               |
               v
    +----------------------+
    | 2. Condition Check   |  <-----------+
    |    i < 10 ?          |              |
    +----------+-----------+              |
               |                          |
        +------+------+                   |
        |             |                   |
      true          false                 |
        |             |                   |
        v             v                   |
   +----------+    (exit loop)            |
   | 3. Body  |                           |
   | Execute  |                           |
   | code     |                           |
   +----------+                           |
        |                                 |
        v                                 |
   +----------+                           |
   | 4. i++   |                           |
   +----------+                           |
        |                                 |
        +---------------------------------+
        (loop back to condition)

**Caption:** For loops repeat: check condition → execute body → increment → loop back. This pattern processes each value in the range exactly once.


### Mars Mission Example: Multi-Sol Temperature Processing

```java
System.out.println("[SOL 92] MULTI-SOL TEMPERATURE ANALYSIS");

double temperatureTotal = 0.0;  // Accumulator initialized BEFORE loop
int readingsCount = 0;

// Three parts work together:
//   1. int sol = 92    → Start at Sol 92
//   2. sol <= 101      → Continue through Sol 101 (inclusive)
//   3. sol++           → Increment by 1 each time
for (int sol = 92; sol <= 101; sol++) {
    double temperature = -45.0 + (sol % 5);  // Simulate reading

    System.out.println("[SOL " + sol + "] Processing reading " +
                      (readingsCount + 1) + ": " + temperature + " °C");

    temperatureTotal += temperature;  // Accumulate
    readingsCount++;
}

// Calculate average AFTER loop completes
double averageTemperature = temperatureTotal / readingsCount;
System.out.println("Average temperature: " + averageTemperature + " °C");
```

**Execution Trace:**
1. Initialize: `sol = 92`
2. Check `92 <= 101` → TRUE, execute body (process Sol 92)
3. Increment: `sol++` makes `sol = 93`
4. Check `93 <= 101` → TRUE, execute body (process Sol 93)
5. Increment: `sol++` makes `sol = 94`
6. ...continues...
10. Check `101 <= 101` → TRUE, execute body (process Sol 101)
11. Increment: `sol++` makes `sol = 102`
12. Check `102 <= 101` → FALSE, exit loop

**Loop executed 10 times total (Sol 92 through 101 inclusive).**

### The Three Parts in Detail

**Part 1: Initialization** - `int sol = 92`
- Declares loop counter variable
- Sets starting value
- Executes only once at the beginning
- Variable scope: only exists inside loop (unless declared outside)

**Part 2: Condition** - `sol <= 101`
- Checked BEFORE each iteration (including first)
- If TRUE: execute loop body
- If FALSE: exit loop
- Be careful with `<` vs `<=` (off-by-one errors!)

**Part 3: Increment** - `sol++`
- Executes AFTER each loop body
- Moves to next iteration value
- Usually `++` (increment) or `--` (decrement)
- Can be more complex: `sol += 2` (count by 2s)

### When to Use For Loops

✅ **Good use cases:**
- Counting through a range (Sol 92 to 101)
- Known number of iterations (process 10 readings)
- Array traversal (future lesson)
- Systematic scanning (grid rows/columns)

❌ **Avoid for loops when:**
- Condition is complex and not count-based
- Iteration count is unknown
- While loop would be more natural

### Common For Loop Patterns

**Pattern 1: Count up**
```java
for (int i = 0; i < 10; i++) {  // 0,1,2,3,4,5,6,7,8,9 (10 iterations)
}
```

**Pattern 2: Count up inclusive**
```java
for (int i = 1; i <= 10; i++) {  // 1,2,3,4,5,6,7,8,9,10 (10 iterations)
}
```

**Pattern 3: Count down**
```java
for (int i = 10; i > 0; i--) {  // 10,9,8,7,6,5,4,3,2,1 (10 iterations)
}
```

**Pattern 4: Count by 2s**
```java
for (int i = 0; i < 10; i += 2) {  // 0,2,4,6,8 (5 iterations)
}
```

### Key Points

1. **All three parts work together** - Initialization sets start, condition controls continuation, increment moves forward
2. **Compact syntax** - Everything needed for counting is in one line
3. **Natural for known ranges** - "Process Sol 92 through 101" maps directly to for loop
4. **Counter variable scope** - Variable declared in initialization only exists inside loop

**Connection to Exercises 2 & 3:** You'll use for loops to process multi-Sol data and integrate with conditionals.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- Do-While Loops --------------------------------------------------------------

## Do-While Loops

### Syntax Introduction

**do-while loops** are similar to while loops, but check the condition **AFTER** each iteration instead of before.

**Syntax:**
```java
do {
    // Code executes at least once
} while (condition);
```

**Key Difference:**
- **while loop:** Check condition FIRST → might not execute at all
- **do-while loop:** Execute FIRST → then check condition → guaranteed at least one execution

### Mars Mission Example: Communication Retry

```java
System.out.println("[SOL 103] Attempting communication link");

int attempt = 1;

do {
    System.out.println("[SOL 103] Attempt " + attempt + " to establish link");
    attempt++;
} while (attempt <= 3);

System.out.println("[SOL 103] Communication link established");
```

**Output:**
```
[SOL 103] Attempting communication link
[SOL 103] Attempt 1 to establish link
[SOL 103] Attempt 2 to establish link
[SOL 103] Attempt 3 to establish link
[SOL 103] Communication link established
```

**Why this works:** Even if `attempt <= 3` were initially false, the loop body would still execute once. This is useful for operations that must happen at least once (display menu, validate input, retry connection).

### When You Might Use Do-While

✅ **Use cases:**
- Menu systems (show menu at least once)
- Input validation (prompt at least once, then re-prompt if invalid)
- Retry logic (try operation, then retry if failed)
- Any "do first, check after" scenario

### Important Note

**In this lesson's exercises, you will NOT implement do-while loops.** We introduce the syntax so you recognize it when you see it, but you'll focus on while and for loops. Do-while is less common in practice and we don't want to overwhelm you with too many loop types at once.

**Goal:** Understand the syntax and concept, know when it might be useful, but don't worry about implementing it yet.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- Nested Loops ----------------------------------------------------------------

## Nested Loops

### Concept and Execution Order

**Nested loops** occur when you place one loop inside another. This enables multi-dimensional operations like scanning a grid (rows and columns) or collecting multiple sensor readings per Sol across multiple Sols.

**Key Concept:** For **EACH** iteration of the outer loop, the inner loop completes **ALL** of its iterations.


[ASCII Diagram Description: Nested loops visualization showing outer loop controlling inner loop with iteration counts and execution flow.]

  OUTER LOOP (3 iterations)    INNER LOOP (4 iterations per outer)
  +--------------------+
  | row = 1            |       +------------------------+
  |                    |------>| col = 1, 2, 3, 4       |
  | (inner completes)  |       | 4 iterations total     |
  +----------+---------+       +------------------------+
             |
             v
  +--------------------+
  | row = 2            |       +------------------------+
  |                    |------>| col = 1, 2, 3, 4       |
  | (inner completes)  |       | 4 iterations total     |
  +----------+---------+       +------------------------+
             |
             v
  +--------------------+
  | row = 3            |       +------------------------+
  |                    |------>| col = 1, 2, 3, 4       |
  | (inner completes)  |       | 4 iterations total     |
  +--------------------+       +------------------------+

  Total iterations: 3 rows x 4 columns = 12 executions

  Execution sequence:
  [1,1] [1,2] [1,3] [1,4] [2,1] [2,2] [2,3] [2,4] [3,1] [3,2] [3,3] [3,4]
   +---- row 1 ----+ +---- row 2 ----+ +---- row 3 ----+

**Caption:** Nested loops multiply iterations. For each outer iteration, the inner loop runs completely. This pattern enables grid scanning and multi-dimensional data processing.


### Basic Example: Grid Scanning

```java
System.out.println("[SOL 122] Grid scan: 3 rows x 4 columns");

// Outer loop: iterate through rows
for (int row = 1; row <= 3; row++) {

    // Inner loop: iterate through columns
    for (int col = 1; col <= 4; col++) {
        System.out.println("Scanning position [" + row + "," + col + "]");
    }
}
```

**Output:**
```
[SOL 122] Grid scan: 3 rows x 4 columns
Scanning position [1,1]
Scanning position [1,2]
Scanning position [1,3]
Scanning position [1,4]
Scanning position [2,1]
Scanning position [2,2]
Scanning position [2,3]
Scanning position [2,4]
Scanning position [3,1]
Scanning position [3,2]
Scanning position [3,3]
Scanning position [3,4]
```

### Execution Trace (Step by Step)

1. Outer loop: `row = 1`
2. Inner loop starts: `col = 1` → Print [1,1]
3. Inner loop: `col = 2` → Print [1,2]
4. Inner loop: `col = 3` → Print [1,3]
5. Inner loop: `col = 4` → Print [1,4]
6. Inner loop completes for row 1
7. Outer loop: `row = 2`
8. Inner loop restarts: `col = 1` → Print [2,1]
9. Inner loop: `col = 2` → Print [2,2]
10. Inner loop: `col = 3` → Print [2,3]
11. Inner loop: `col = 4` → Print [2,4]
12. Inner loop completes for row 2
13. Outer loop: `row = 3`
14. Inner loop restarts: `col = 1` → Print [3,1]
15. Inner loop: `col = 2` → Print [3,2]
16. Inner loop: `col = 3` → Print [3,3]
17. Inner loop: `col = 4` → Print [3,4]
18. Inner loop completes for row 3
19. Outer loop completes

**Total iterations of innermost code: 3 rows × 4 columns = 12 times**

### Calculating Total Iterations

**Formula:**
```
Total iterations = (outer loop iterations) × (inner loop iterations)
```

**Examples:**
- 4 rows × 5 columns = 20 grid positions
- 7 Sols × 3 sensors = 21 total readings
- 10 days × 24 hours = 240 hourly checks

### Mars Mission Example: Multi-Day Multi-Sensor Collection

```java
System.out.println("[SOL 123] Multi-day sensor collection");

int totalReadings = 0;

// Outer loop: iterate through Sols
for (int sol = 123; sol <= 125; sol++) {
    System.out.println("[SOL " + sol + "] Daily collection:");

    // Inner loop: collect from 3 sensors each Sol
    for (int sensor = 1; sensor <= 3; sensor++) {
        double reading = 25.0 + (sol * sensor % 10);
        System.out.println("  Sensor " + sensor + ": " + reading);
        totalReadings++;
    }
}

System.out.println("Total readings: " + totalReadings);
// Expected: 3 Sols × 3 sensors = 9 readings
```

### Critical Rules for Nested Loops

1. **Use different variable names** for outer and inner loops
   - ✅ Good: `row` and `col`, `sol` and `sensor`, `day` and `hour`
   - ❌ Bad: `i` and `i` (scope conflict!), `x` and `x`

2. **Inner loop completes fully** for each outer iteration
   - Don't think of them executing in parallel
   - Outer moves once → Inner completes all → Outer moves again → Inner completes all

3. **Total iterations multiply**
   - Not added: 3 + 4 = 7
   - Multiplied: 3 × 4 = 12

4. **Indentation matters** for readability
   - Indent inner loop body inside outer loop
   - Makes execution order visually clear

### When to Use Nested Loops

✅ **Good use cases:**
- Grid scanning (rows and columns)
- Multi-day multi-sensor data collection
- Processing 2D structures (future arrays lesson)
- Systematic multi-dimensional operations

❌ **Avoid nested loops when:**
- Single-dimensional iteration suffices
- Loops aren't actually related (just run them separately)
- Complexity becomes hard to trace (limit to 2-3 levels maximum)

**Connection to Exercise 4:** You'll implement nested loops for geological grid scanning and multi-day data collection.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- Loop Components -------------------------------------------------------------

## Loop Components

### Detailed Breakdown

Every loop has these essential components, though their syntax varies by loop type.

### Initialization

**Purpose:** Set starting values for loop control variables

**while loop:**
```java
int countdown = 10;  // Initialization happens BEFORE loop
while (countdown > 0) {
    // ...
}
```

**for loop:**
```java
for (int sol = 92; sol <= 101; sol++) {
    //   ↑ Initialization is first part
}
```

**Key points:**
- Must happen before (while) or in (for) the loop
- Sets up the loop counter or control variable
- Determines where iteration starts

### Condition

**Purpose:** Determine whether to continue looping

**while loop:**
```java
while (countdown > 0) {
    //    ↑ Condition
}
```

**for loop:**
```java
for (int sol = 92; sol <= 101; sol++) {
    //                ↑ Condition is second part
}
```

**Key points:**
- Checked BEFORE each iteration (including first)
- Must eventually become false (or infinite loop)
- Boolean expression (evaluates to true or false)
- Watch for < vs <= (off-by-one errors)

### Increment/Decrement

**Purpose:** Move to the next iteration value

**while loop:**
```java
while (countdown > 0) {
    System.out.println(countdown);
    countdown--;  // Increment/decrement inside body
}
```

**for loop:**
```java
for (int sol = 92; sol <= 101; sol++) {
    //                           ↑ Increment is third part
}
```

**Common patterns:**
- `counter++` - Increment by 1
- `counter--` - Decrement by 1
- `counter += 2` - Increment by 2
- `counter *= 2` - Double each time

**Key points:**
- Moves loop toward termination condition
- Must be included or loop runs forever
- Executes AFTER loop body (for loops)
- Can be more complex than simple +1

### Loop Body

**Purpose:** Code that executes each iteration

```java
for (int sol = 92; sol <= 101; sol++) {
    // This is the loop body
    // Everything inside the { } braces
    // Executes once per iteration
    double temperature = getReading(sol);
    System.out.println("[SOL " + sol + "] Temp: " + temperature);
}
```

**Key points:**
- Contains the repeated operations
- Can contain any code (calculations, conditionals, even more loops)
- Has access to loop counter variable
- Modifications to counter inside body can cause issues (let the loop handle it)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- Accumulator Pattern --------------------------------------------------------

## Accumulator Pattern

### Concept: Gathering Data Over Time

The **accumulator pattern** is one of the most important concepts in iterative programming. It enables you to gather (accumulate) values across multiple loop iterations and use them after the loop completes.

**Common uses:**
- Calculating totals (sum of all temperatures)
- Calculating averages (total temperature / number of readings)
- Counting occurrences (how many times was temperature < -60?)
- Finding min/max values (what was the coldest temperature?)


[ASCII Diagram Description: Accumulator pattern showing step-by-step value accumulation across loop iterations with running total.]

  ACCUMULATOR PATTERN: Step-by-Step Value Changes

  BEFORE LOOP:
  +----------------------+
  | total = 0.0          |  <-- Initialize to zero
  +----------------------+

  ITERATION 1:
  +----------------------+
  | value = -45.0        |  <-- First reading
  | total += value       |
  | total = -45.0        |  <-- Running total
  +----------------------+

  ITERATION 2:
  +----------------------+
  | value = -43.0        |  <-- Second reading
  | total += value       |
  | total = -88.0        |  <-- Running total
  +----------------------+

  ITERATION 3:
  +----------------------+
  | value = -47.0        |  <-- Third reading
  | total += value       |
  | total = -135.0       |  <-- Running total
  +----------------------+

  ITERATION 4:
  +----------------------+
  | value = -46.0        |  <-- Fourth reading
  | total += value       |
  | total = -181.0       |  <-- Running total
  +----------------------+

  ... (continue for remaining iterations)

  AFTER LOOP:
  +----------------------+
  | average = total / n  |  <-- Calculate final result
  +----------------------+

**Caption:** The accumulator pattern builds values across iterations. Initialize before the loop, update inside the loop, and use the accumulated result after the loop completes.


### The Three Steps

**Step 1: Initialize BEFORE the loop**
```java
double temperatureTotal = 0.0;  // Start with empty accumulation
int readingsCount = 0;          // Start counting at 0
```

Why 0? Because you haven't accumulated anything yet!

**Step 2: Update INSIDE the loop**
```java
for (int sol = 92; sol <= 101; sol++) {
    double temperature = /* reading for this sol */;

    temperatureTotal += temperature;  // Add to accumulator
    readingsCount++;                   // Increment counter
}
```

Each iteration adds to the running total.

**Step 3: Use AFTER the loop**
```java
double averageTemperature = temperatureTotal / readingsCount;
System.out.println("Average: " + averageTemperature + " °C");
```

Calculate final statistics from accumulated values.

### Complete Example: Temperature Analysis

```java
System.out.println("[SOL 92] Analyzing 10 Sols of temperature data");

// STEP 1: Initialize accumulators BEFORE loop
double temperatureTotal = 0.0;
int readingsCount = 0;

// STEP 2: Update accumulators INSIDE loop
for (int sol = 92; sol <= 101; sol++) {
    double temperature = -45.0 + (sol % 5);  // Simulate reading

    System.out.println("[SOL " + sol + "] Temp: " + temperature + " °C");

    temperatureTotal += temperature;  // Accumulate
    readingsCount++;                   // Count
}

// STEP 3: Use accumulators AFTER loop
double averageTemperature = temperatureTotal / readingsCount;

System.out.println("\nSummary:");
System.out.println("Readings processed: " + readingsCount);
System.out.println("Total temperature: " + temperatureTotal + " °C");
System.out.println("Average temperature: " + averageTemperature + " °C");
```

### Multiple Accumulators Pattern

You can use multiple accumulators to track different categories:

```java
// STEP 1: Initialize all category counters
int extremeColdCount = 0;
int normalCount = 0;
int warmCount = 0;

// STEP 2: Update appropriate counter each iteration
for (int sol = 102; sol <= 121; sol++) {
    double temperature = /* reading */;

    if (temperature < -60) {
        extremeColdCount++;  // Count this category
    } else if (temperature < -40) {
        normalCount++;
    } else {
        warmCount++;
    }
}

// STEP 3: Use all counters after loop
System.out.println("Extreme cold days: " + extremeColdCount);
System.out.println("Normal days: " + normalCount);
System.out.println("Warm days: " + warmCount);
```

### Common Accumulator Mistakes

❌ **Mistake 1: Not initializing before loop**
```java
// double temperatureTotal; // Uninitialized!
for (int sol = 92; sol <= 101; sol++) {
    temperatureTotal += temperature;  // ERROR: What's initial value?
}
```
✅ Fix: `double temperatureTotal = 0.0;`

❌ **Mistake 2: Initializing inside loop**
```java
for (int sol = 92; sol <= 101; sol++) {
    double temperatureTotal = 0.0;  // Resets every iteration!
    temperatureTotal += temperature;
}
// Result: temperatureTotal only has last temperature, not total
```
✅ Fix: Move initialization before loop

❌ **Mistake 3: Calculating average inside loop**
```java
for (int sol = 92; sol <= 101; sol++) {
    temperatureTotal += temperature;
    double average = temperatureTotal / readingsCount;  // Wrong every time!
}
```
✅ Fix: Calculate average after loop completes

❌ **Mistake 4: Integer division**
```java
int total = 100;
int count = 10;
double average = total / count;  // Result: 10.0 (integer division first!)
```
✅ Fix: `double average = total / (double)count;` or use `double total`

**Connection to Exercises 2 & 3:** You'll implement single and multiple accumulator patterns for data analysis.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- Choosing Loop Types --------------------------------------------------------

## Choosing Loop Types

### Decision Guide

**Use a for loop when:**
- ✅ You know the exact number of iterations
- ✅ You're counting through a range (1 to 10, Sol 92 to 101)
- ✅ You need an iteration counter variable
- ✅ The pattern is "do this N times" or "for each X from A to B"

**Use a while loop when:**
- ✅ Iteration count is unknown in advance
- ✅ Looping is based on a condition (while temperature is unsafe)
- ✅ Countdown patterns feel natural
- ✅ The pattern is "keep doing this until condition becomes false"

### Comparison Table


[ASCII Diagram Description: Comparison table showing characteristics of for loops, while loops, and do-while loops side by side.]

  +-------------------+-------------------+-------------------+-------------------+
  | ASPECT            | FOR LOOP          | WHILE LOOP        | DO-WHILE LOOP     |
  +-------------------+-------------------+-------------------+-------------------+
  | Best for          | Known count       | Condition-based   | Execute-first     |
  |                   | ranges            | repetition        | scenarios         |
  +-------------------+-------------------+-------------------+-------------------+
  | Syntax            | Compact 3-parts   | Explicit          | Execute-then-     |
  |                   | in header         | condition only    | check             |
  +-------------------+-------------------+-------------------+-------------------+
  | Common use        | Counting ranges   | Countdowns        | Menu systems      |
  |                   | Processing arrays | Condition checks  | Input validation  |
  +-------------------+-------------------+-------------------+-------------------+
  | Counter variable  | In loop header    | Before loop       | Before loop       |
  +-------------------+-------------------+-------------------+-------------------+
  | Natural fit       | Process 10 items  | Count to zero     | Show menu once    |
  |                   | Sol 92 to 101     | Wait for signal   | Retry operation   |
  +-------------------+-------------------+-------------------+-------------------+
  | Guaranteed exec   | No (if condition  | No (if condition  | YES (executes at  |
  |                   | false initially)  | false initially)  | least once)       |
  +-------------------+-------------------+-------------------+-------------------+
  | Example           | for(i=0;i<10;i++) | while(count > 0)  | do {...}          |
  |                   |                   |                   | while(again);     |
  +-------------------+-------------------+-------------------+-------------------+

**Caption:** Choose the loop type that matches your iteration pattern. For loops excel at counting through known ranges, while loops naturally express condition-based repetition, and do-while guarantees at least one execution.


### Can They Be Interchanged?

**Yes!** Any for loop can be rewritten as a while loop and vice versa. The choice is about clarity and natural fit.

**Example: Same operation, different loop types**

**for loop version (more natural):**
```java
for (int sol = 92; sol <= 101; sol++) {
    System.out.println("[SOL " + sol + "] Processing...");
}
```

**while loop version (works but less clear):**
```java
int sol = 92;
while (sol <= 101) {
    System.out.println("[SOL " + sol + "] Processing...");
    sol++;
}
```

**Why for loop is better here:** You know you're processing Sol 92 through 101 - exact count known. The for loop makes this crystal clear in one line.

**Example: Countdown**

**while loop version (more natural):**
```java
int countdown = 10;
while (countdown > 0) {
    System.out.println("T-minus " + countdown);
    countdown--;
}
```

**for loop version (works but less clear):**
```java
for (int countdown = 10; countdown > 0; countdown--) {
    System.out.println("T-minus " + countdown);
}
```

**Why while loop is better here:** Countdown is conceptually "keep going while countdown > 0", which maps directly to while loop structure.

### Choosing Rules of Thumb

1. **If you're counting from A to B, use for loop**
2. **If you're decrementing to 0, while loop is natural**
3. **If iteration count is unknown, use while loop**
4. **When in doubt, either works - choose what feels clearer**

**Bottom line:** Both loop types are powerful. Choosing the right one makes your code more readable and maintainable.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Complete Code Example

### Reference Implementation Walkthrough

The file `MarsRoverIterations_REFERENCE_ONLY.java` demonstrates all loop concepts you'll practice in the exercises. Let's walk through its key sections.

### Section 1: while Loops (Exercise 1 Preview)

```java
// Countdown from 10 to 1
int countdown = 10;
while (countdown > 0) {
    System.out.println("[SOL 90] T-minus " + countdown + " seconds...");
    countdown--;
}
```

**Demonstrates:**
- while loop syntax with countdown pattern
- Loop control variable modification (countdown--)
- Condition checking (countdown > 0)
- Avoiding infinite loops (must decrement!)

### Section 2: for Loops with Accumulators (Exercise 2 Preview)

```java
// Process 10 Sols of temperature data
double temperatureTotal = 0.0;
int readingsCount = 0;

for (int sol = 92; sol <= 101; sol++) {
    double temperature = -45.0 + (sol % 5);
    temperatureTotal += temperature;
    readingsCount++;
}

double averageTemperature = temperatureTotal / readingsCount;
```

**Demonstrates:**
- for loop syntax with three parts
- Accumulator pattern (initialize, update, use)
- Calculating averages from accumulated data
- Off-by-one awareness (sol <= 101 includes Sol 101)

### Section 3: do-while Syntax (Awareness Only)

```java
// Communication retry - executes at least once
int attempt = 1;
do {
    System.out.println("Attempt " + attempt);
    attempt++;
} while (attempt <= 3);
```

**Demonstrates:**
- do-while syntax (check condition after execution)
- Guaranteed at least one iteration
- When this pattern is useful

### Section 4: Loops + Conditionals (Exercise 3 Preview)

```java
// Analyze 20 Sols with conditional classification
int extremeColdCount = 0;
int normalOpsCount = 0;

for (int sol = 105; sol <= 124; sol++) {
    double temperature = /* simulated reading */;

    if (temperature < -60) {
        extremeColdCount++;
    } else {
        normalOpsCount++;
    }
}
```

**Demonstrates:**
- Integration of for loops with if/else statements
- Multiple accumulators for categorized counting
- Combining Lesson 2 (conditionals) with Lesson 3 (loops)

### Section 5: Nested Loops (Exercise 4 Preview)

```java
// Grid scanning: 4 rows × 5 columns
int totalScans = 0;

for (int row = 1; row <= 4; row++) {
    for (int col = 1; col <= 5; col++) {
        System.out.println("Scanning [" + row + "," + col + "]");
        totalScans++;
    }
}
// totalScans = 20 (4 × 5)
```

**Demonstrates:**
- Nested loop structure
- Execution order (inner completes for each outer iteration)
- Calculating total iterations (outer × inner)
- Different variable names for outer and inner

### How to Study the Reference

1. **Run it in BlueJ** - See all output
2. **Read teaching comments** - Understand WHY, not just WHAT
3. **Trace execution by hand** - Predict values before running
4. **Compare to exercise requirements** - Find similar patterns
5. **Experiment** - Change values and see what happens

**The reference is your complete guide - use it often as you work through exercises!**

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Guided Exercises

### Exercise 1: System Startup Countdown Sequence

**File:** `Exercise01.java`
**Difficulty:** Easy
**Time:** 15-20 minutes

**Learning Focus:**
- while loop syntax and structure
- Loop control variable initialization
- Decrement operator and countdown patterns
- Avoiding infinite loops (critical!)

**Mission Scenario:**
Implement rover system initialization countdown from 10 to 1, then component activation countdown from 5 to 1. Practice while loops with emphasis on proper termination.

**Key Concepts:**
- Initializing loop control variable before loop
- Using `countdown--` to modify variable each iteration
- Condition `countdown > 0` stops at appropriate point
- What happens if you forget to decrement (infinite loop!)

**You'll Complete:**
- 8 TODO markers guiding you through two countdown sequences
- Heavy scaffolding with detailed hints
- Clear section structure provided

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Exercise 2: Multi-Sol Sensor Data Processing

**File:** `Exercise02.java`
**Difficulty:** Medium
**Time:** 20-25 minutes

**Learning Focus:**
- for loop syntax (initialization; condition; increment)
- Accumulator pattern for running totals
- Calculating averages from accumulated data
- Off-by-one error awareness (< vs <=)

**Mission Scenario:**
Process temperature readings from Sol 92 to Sol 101 (10 Sols), calculate running totals, and compute average temperature. This is real scientific data processing!

**Key Concepts:**
- for loop three parts working together
- Initializing accumulators to 0 before loop
- Updating accumulators inside loop body
- Using accumulated values after loop completes
- Why `sol <= 101` includes Sol 101 (10 Sols total)

**You'll Complete:**
- 9 TODO markers progressing through accumulator pattern
- Moderate scaffolding (more student logic required)
- Per-iteration output and summary statistics

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Exercise 3: Data Pattern Analysis with Conditional Logic

**File:** `Exercise03.java`
**Difficulty:** Medium-High
**Time:** 25-30 minutes

**Learning Focus:**
- Integrating for loops with if/else conditionals
- Multiple accumulators for different categories
- Calculating percentages and statistics
- Combining all three lessons' concepts

**Mission Scenario:**
Analyze 20 Sols (Sol 102-121) of sensor data to identify and count extreme cold events, low battery events, high radiation events, and normal operations. Generate comprehensive statistical report.

**Key Concepts:**
- for loops with conditional logic inside
- Multiple category counters (one per event type)
- All counters initialized to 0 before loop
- Conditional logic determines which counter to increment
- Calculating percentages: (count / total) * 100

**Integration Note:**
This exercise explicitly combines:
- **Lesson 1:** Variables (temperature, battery, radiation)
- **Lesson 2:** Conditionals (if/else-if chains, thresholds)
- **Lesson 3:** Loops (for loop with accumulators)

**You'll Complete:**
- 12 TODO markers with light scaffolding
- More independent problem-solving required
- Multi-category analysis with percentages

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Exercise 4: Grid Scan and Multi-Dimensional Data Collection (Extension)

**File:** `Exercise04_Extension.java`
**Difficulty:** Challenging
**Time:** 30-45 minutes
**Status:** OPTIONAL - Recommended for deeper mastery

**Learning Focus:**
- Nested loop structure and execution order
- Multi-dimensional operations (grid scanning)
- Calculating total iterations (outer × inner)
- Integration of all programming concepts

**Mission Scenario:**
Part A: Scan a 4×5 geological grid (20 positions total)
Part B: Collect 3 sensor readings per Sol for 7 Sols (21 readings total)

**Key Concepts:**
- Nested for loops (outer and inner)
- Inner loop completes fully for each outer iteration
- Different variable names required (row and col, sol and sensor)
- Total iterations = outer count × inner count
- Combining nested loops with conditionals and accumulators

**You'll Complete:**
- 17 TODO markers with minimal scaffolding
- Two nested loop challenges in one exercise
- Most complex integration of all concepts

**Why It's Optional:**
This is challenging material. Completing Exercises 1-3 gives you solid loop foundation. Exercise 4 pushes you to master nested loops and see how all concepts integrate in real-world complexity.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Common Pitfalls

This section covers all 6 common loop mistakes with examples, explanations, and prevention strategies.

### Pitfall 1: Infinite Loops (Missing/Wrong Increment)

**The Problem:**
An infinite loop runs forever because the loop condition never becomes false. This happens when you forget to modify the loop control variable, or modify it in the wrong direction.

**Example - WRONG:**
```java
int countdown = 10;
while (countdown > 0) {
    System.out.println("T-minus " + countdown);
    // FORGOT countdown--! Loop never ends!
}
```

**What Happens:**
- Prints "T-minus 10" forever
- Program never terminates
- Must force-stop (Terminal → Terminate in BlueJ)

**Example - Also WRONG:**
```java
int countdown = 10;
while (countdown > 0) {
    System.out.println("T-minus " + countdown);
    countdown++;  // WRONG DIRECTION! Makes it worse!
}
```

**What Happens:**
- countdown increases (11, 12, 13...)
- Condition countdown > 0 stays true forever
- Never terminates

**Correct Version:**
```java
int countdown = 10;
while (countdown > 0) {
    System.out.println("T-minus " + countdown);
    countdown--;  // Moves toward termination!
}
```

**Prevention Strategies:**
1. **Always modify loop control variable** inside loop body
2. **Modify in correct direction** - decrease for countdown, increase for count-up
3. **Ask yourself:** "Will this variable eventually make the condition false?"
4. **Test with small numbers** - Loop 3 times first, not 100

**How to Stop Infinite Loops:**
- In BlueJ: Click "Terminate" button in Terminal window
- Or close the Terminal window
- Your code needs fixing before running again!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Pitfall 2: Off-By-One Errors (< vs <=)

**The Problem:**
Loop runs one too many or one too few times because of incorrect boundary condition. Usually involves confusion between < and <=.

**Example - Processing Sol 92 to 101:**

**WRONG (too few iterations):**
```java
for (int sol = 92; sol < 101; sol++) {
    // Processes Sol 92-100 (9 Sols)
    // Missing Sol 101!
}
```

**CORRECT (intended behavior):**
```java
for (int sol = 92; sol <= 101; sol++) {
    // Processes Sol 92-101 (10 Sols)
    // Includes Sol 101!
}
```

**The Question to Ask:**
**"Should the ending value be INCLUDED?"**
- If YES: Use `<=` (or `>=` for countdown)
- If NO: Use `<` (or `>` for countdown)

**Example - Counting 0 to 9:**

**Using < (10 iterations):**
```java
for (int i = 0; i < 10; i++) {
    // i takes values: 0, 1, 2, 3, 4, 5, 6, 7, 8, 9
    // Executes 10 times
}
```

**Using <= (11 iterations!):**
```java
for (int i = 0; i <= 10; i++) {
    // i takes values: 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10
    // Executes 11 times (off-by-one error if you meant 10!)
}
```

**Prevention Strategies:**
1. **Always ask:** "Should ending value be included?"
2. **Count iterations by hand** for small examples
3. **Trace execution** with specific values (sol = 100, 101, 102...)
4. **Test with small numbers** - Process 3 Sols first to verify

**Common Patterns:**
- `for (int i = 0; i < length; i++)` - Standard 0-based indexing, length is exclusive
- `for (int i = 1; i <= count; i++)` - 1-based counting, count is inclusive
- `for (int sol = 92; sol <= 101; sol++)` - Process specific range inclusively

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Pitfall 3: Loop Counter Scope Issues

**The Problem:**
Variables declared inside a for loop only exist inside that loop. Trying to use them after the loop ends causes compilation errors.

**Example - WRONG:**
```java
for (int sol = 92; sol <= 101; sol++) {
    System.out.println("[SOL " + sol + "] Processing...");
}

// Try to use sol after loop
System.out.println("Final sol was: " + sol);  // ERROR: Cannot find symbol 'sol'
```

**Why This Fails:**
- `sol` is declared in the for loop initialization
- Variable scope: only exists inside the loop body
- After loop ends, `sol` no longer exists

**Solution 1: Declare before loop**
```java
int sol;  // Declare outside loop
for (sol = 92; sol <= 101; sol++) {
    System.out.println("[SOL " + sol + "] Processing...");
}

// Now sol exists here and has value 102 (one past last iteration)
System.out.println("Final sol was: " + (sol - 1));
```

**Solution 2: Use a different variable**
```java
for (int sol = 92; sol <= 101; sol++) {
    System.out.println("[SOL " + sol + "] Processing...");
}

int lastSol = 101;  // Store the ending value if needed
System.out.println("Final sol was: " + lastSol);
```

**When Scope Matters:**
- ✅ **No problem:** Variable only needed inside loop (most common case)
- ⚠️ **Need to plan:** Variable needed after loop ends

**Prevention Strategies:**
1. **Usually don't need loop variable after loop** - accumulators store results
2. **If you do need it:** Declare before loop
3. **Understand scope rules:** Variables exist only in their { } block
4. **Test compilation** - If you get "cannot find symbol", check scope

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Pitfall 4: When to Use while vs for (Wrong Choice)

**The Problem:**
Using the wrong loop type doesn't break code, but makes it less clear and harder to understand.

**Example - Counting with while loop:**

**Less Clear (works but awkward):**
```java
int sol = 92;
while (sol <= 101) {
    System.out.println("[SOL " + sol + "] Processing...");
    sol++;
}
```

**More Clear (natural fit):**
```java
for (int sol = 92; sol <= 101; sol++) {
    System.out.println("[SOL " + sol + "] Processing...");
}
```

**Why for loop is better here:**
- You know exact range (Sol 92 to 101)
- Initialization, condition, increment all visible in one line
- Natural fit for "process each Sol from A to B"

**Example - Countdown with for loop:**

**Less Clear (works but awkward):**
```java
for (int countdown = 10; countdown > 0; countdown--) {
    System.out.println("T-minus " + countdown);
}
```

**More Clear (natural fit):**
```java
int countdown = 10;
while (countdown > 0) {
    System.out.println("T-minus " + countdown);
    countdown--;
}
```

**Why while loop is better here:**
- Conceptually "while countdown > 0, keep going"
- Countdown pattern feels natural with while
- Matches how you'd describe it in words

**Prevention Strategies:**
1. **Known iteration count?** → Use for loop
2. **Condition-based or countdown?** → Use while loop
3. **Read your code aloud** - Does it sound natural?
4. **Either works, choose clarity** - There's no "wrong" choice, just clearer vs less clear

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Pitfall 5: Accidental Modification of Loop Control Variable

**The Problem:**
Modifying the loop counter inside the loop body in addition to the automatic increment can cause unexpected behavior.

**Example - WRONG:**
```java
for (int sol = 92; sol <= 101; sol++) {  // sol++ happens automatically
    System.out.println("[SOL " + sol + "] Processing...");

    if (sol == 95) {
        sol++;  // WRONG: Don't modify loop variable manually!
    }
}
```

**What Happens:**
- Iteration reaches sol = 95
- Manual `sol++` changes it to 96
- Automatic for loop `sol++` changes it to 97
- Skips Sol 96!
- Output: 92, 93, 94, 95, 97, 98, 99, 100, 101

**Why This Is Confusing:**
- for loop is supposed to handle incrementing
- Manual modification fights with automatic increment
- Hard to predict behavior
- Makes code fragile and bug-prone

**Correct Approach:**
```java
for (int sol = 92; sol <= 101; sol++) {
    System.out.println("[SOL " + sol + "] Processing...");

    // Use conditional logic, don't modify sol
    if (sol == 95) {
        System.out.println("  Special handling for Sol 95");
    }
}
```

**Prevention Strategies:**
1. **Let the for loop handle incrementing** - That's its job!
2. **Don't modify loop counter inside body** - Use it, but don't change it
3. **If you need special iteration:** Use while loop with manual control
4. **Use different variables** for calculations inside loop

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Pitfall 6: Failing to Reset Accumulators

**The Problem:**
If you reuse accumulator variables in multiple loops without resetting them, accumulated values carry over incorrectly.

**Example - WRONG:**
```java
double temperatureTotal = 0.0;

// First analysis: Sol 92-101
for (int sol = 92; sol <= 101; sol++) {
    double temp = /* reading */;
    temperatureTotal += temp;
}
double average1 = temperatureTotal / 10;

// Second analysis: Sol 102-111
// FORGOT TO RESET temperatureTotal!
for (int sol = 102; sol <= 111; sol++) {
    double temp = /* reading */;
    temperatureTotal += temp;  // Adds to previous total!
}
double average2 = temperatureTotal / 10;  // WRONG: includes first loop's data
```

**What Happens:**
- `temperatureTotal` after first loop: sum of 10 temperatures
- Second loop adds to existing total instead of starting fresh
- `average2` is incorrectly calculated from 20 temperatures, not 10

**Correct Version:**
```java
double temperatureTotal = 0.0;

// First analysis: Sol 92-101
for (int sol = 92; sol <= 101; sol++) {
    double temp = /* reading */;
    temperatureTotal += temp;
}
double average1 = temperatureTotal / 10;

// Reset accumulator before reuse!
temperatureTotal = 0.0;

// Second analysis: Sol 102-111
for (int sol = 102; sol <= 111; sol++) {
    double temp = /* reading */;
    temperatureTotal += temp;
}
double average2 = temperatureTotal / 10;  // Correct now
```

**Prevention Strategies:**
1. **Initialize accumulators to 0** before each loop that uses them
2. **Or use separate variables** for separate analyses
3. **Think: "Am I starting a new accumulation or continuing previous?"**
4. **Test calculations** - Do the numbers make sense?

**Pattern:**
```java
// Pattern: Initialize, use, reset, use again
double total = 0.0;

// First use
for (...) { total += value; }
double result1 = total / count;

total = 0.0;  // Reset

// Second use
for (...) { total += value; }
double result2 = total / count;
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Integration with Previous Lessons

### Integration with Lesson 1: Variables

**How Loops Build on Variables:**

**Lesson 1 Foundation:**
You learned to **store** sensor data in variables:
```java
double temperature = -45.3;
int battery = 65;
double radiation = 0.18;
System.out.println("Temperature: " + temperature + " °C");
```

**Lesson 3 Extension:**
You use those same variable types **repeatedly** in loops:
```java
// Process multiple temperature readings
for (int sol = 92; sol <= 101; sol++) {
    double temperature = -45.0 + (sol % 5);  // Same type as Lesson 1
    System.out.println("[SOL " + sol + "] Temperature: " + temperature + " °C");
}

// Accumulate battery levels
int lowBatteryCount = 0;  // Counter variable
for (int sol = 102; sol <= 121; sol++) {
    int battery = 30 + (sol % 40);  // Same type as Lesson 1
    if (battery < 20) {
        lowBatteryCount++;
    }
}
```

**Progression:**
- **Lesson 1:** Store ONE temperature value
- **Lesson 3:** Process MANY temperature values over time
- **Lesson 1:** Display ONE sensor reading
- **Lesson 3:** Calculate STATISTICS from multiple readings (totals, averages, percentages)

**Variable Skills Reused:**
- Declaring variables (int, double, String)
- Initializing variables (especially accumulators to 0)
- Performing calculations (+, -, *, /)
- Displaying values with System.out.println

**New Variable Concepts:**
- **Accumulators:** Variables that gather values over iterations
- **Counters:** Track number of iterations or occurrences
- **Loop control variables:** Special variables that control iteration (sol, countdown, row, col)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Integration with Lesson 2: Conditionals

**How Loops Build on Conditionals:**

**Lesson 2 Foundation:**
You learned to **make decisions** based on sensor data:
```java
double temperature = -63.5;

if (temperature < -60) {
    System.out.println("Extreme cold warning");
} else if (temperature < -40) {
    System.out.println("Normal operations");
} else {
    System.out.println("Warm conditions");
}
```

**Lesson 3 Extension:**
You apply those same conditionals **inside loops** to make repeated decisions:
```java
// Count how many times each condition is true
int extremeColdCount = 0;
int normalCount = 0;
int warmCount = 0;

for (int sol = 102; sol <= 121; sol++) {
    double temperature = /* reading for this sol */;

    // Same conditional logic from Lesson 2, now repeated 20 times!
    if (temperature < -60) {
        System.out.println("[SOL " + sol + "] Extreme cold warning");
        extremeColdCount++;
    } else if (temperature < -40) {
        System.out.println("[SOL " + sol + "] Normal operations");
        normalCount++;
    } else {
        System.out.println("[SOL " + sol + "] Warm conditions");
        warmCount++;
    }
}

// Summary statistics from accumulated counts
System.out.println("Extreme cold days: " + extremeColdCount + " out of 20");
System.out.println("Normal days: " + normalCount + " out of 20");
System.out.println("Warm days: " + warmCount + " out of 20");
```

**Progression:**
- **Lesson 2:** Make ONE decision about ONE sensor reading
- **Lesson 3:** Make REPEATED decisions about MANY readings and COUNT results

**Conditional Skills Reused:**
- Comparison operators (<, >, ==, !=, <=, >=)
- Boolean operators (&&, ||, !)
- if/else-if/else chains
- Threshold checking

**New Conditional Concepts:**
- **Conditional counting:** Track how many times each condition is true
- **Pattern analysis:** Identify trends across multiple data points
- **Classification:** Categorize each iteration based on conditions

**Example Combining Both:**
```java
// Lesson 1: Variables for sensor data
// Lesson 2: Conditionals for decision logic
// Lesson 3: Loops for repeated application

for (int sol = 102; sol <= 121; sol++) {
    // Lesson 1: Declare variables
    double temperature = /* reading */;
    int battery = /* reading */;
    double radiation = /* reading */;

    // Lesson 2: Conditional logic with boolean operators
    if (temperature < -60 || battery < 20 || radiation >= 0.3) {
        System.out.println("[SOL " + sol + "] WARNING: Unsafe conditions");
        unsafeCount++;  // Lesson 3: Accumulate counts
    } else {
        System.out.println("[SOL " + sol + "] Normal operations");
        safeCount++;
    }
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Cumulative Learning in Exercise 3

**Exercise 3 explicitly integrates all three lessons:**

**From Lesson 1 (Variables):**
- `double temperature` - Store temperature readings
- `int battery` - Store battery levels
- `double radiation` - Store radiation measurements
- `int extremeColdCount, lowBatteryCount, etc.` - Counter variables

**From Lesson 2 (Conditionals):**
- `if (temperature < -60)` - Threshold checking
- `else if (battery < 20)` - Multiple condition chain
- `else if (radiation >= 0.3)` - Comparison operators
- Classification logic - Categorize each Sol's conditions

**From Lesson 3 (Loops):**
- `for (int sol = 102; sol <= 121; sol++)` - Iterate through 20 Sols
- Initialize all counters before loop
- Update appropriate counter inside loop based on conditions
- Calculate percentages after loop completes

**This is algorithmic composition** - combining fundamental building blocks to solve complex real-world problems!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Reflection Questions

These questions test conceptual understanding beyond just syntax. Take time to think through each one.

### Understanding While Loops

1. **Tracing execution:** Given this code, how many times does "Processing" print?
   ```java
   int counter = 5;
   while (counter > 0) {
       System.out.println("Processing");
       counter--;
   }
   ```
   **Answer:** 5 times (counter: 5, 4, 3, 2, 1)

2. **Infinite loop prevention:** What's wrong with this code?
   ```java
   int countdown = 10;
   while (countdown > 0) {
       System.out.println(countdown);
   }
   ```
   **Answer:** Missing `countdown--`, loop never terminates

3. **Condition evaluation:** If `temperature = -45`, will this loop execute?
   ```java
   while (temperature < -50) {
       System.out.println("Cold");
   }
   ```
   **Answer:** No, condition is false initially (-45 is NOT less than -50)

### Understanding For Loops

4. **Counting iterations:** How many times does this loop execute?
   ```java
   for (int i = 0; i < 10; i++) {
       System.out.println(i);
   }
   ```
   **Answer:** 10 times (i: 0,1,2,3,4,5,6,7,8,9)

5. **Off-by-one awareness:** How many Sols does this process?
   ```java
   for (int sol = 92; sol < 101; sol++) {
       // Process Sol
   }
   ```
   **Answer:** 9 Sols (92,93,94,95,96,97,98,99,100) - Sol 101 NOT included

6. **Three parts understanding:** In `for (int i = 5; i <= 15; i += 2)`, what values does i take?
   **Answer:** 5, 7, 9, 11, 13, 15 (starts at 5, stops at 15, increments by 2)

### Understanding Accumulators

7. **Accumulator pattern:** Why must you initialize `total = 0.0` BEFORE the loop?
   **Answer:** Start with empty accumulation; if initialized inside loop, resets every iteration

8. **Average calculation:** Given `total = 100.0` and `count = 10`, why does `int avg = total / count` give wrong result?
   **Answer:** Integer division (100/10 integer division happens first), should use `double avg = total / count` or `total / (double)count`

9. **Multiple accumulators:** You're counting extreme cold days and normal days. Do you need one variable or two?
   **Answer:** Two variables (one counter for each category)

### Understanding Nested Loops

10. **Execution order:** For 3 rows × 4 columns, trace the first 6 iterations of this nested loop:
    ```java
    for (int row = 1; row <= 3; row++) {
        for (int col = 1; col <= 4; col++) {
            System.out.println("[" + row + "," + col + "]");
        }
    }
    ```
    **Answer:** [1,1], [1,2], [1,3], [1,4], [2,1], [2,2]

11. **Total iterations:** How many total times does the innermost code execute?
    **Answer:** 3 × 4 = 12 times

12. **Variable names:** Why can't you use `int i` for both outer and inner loops?
    **Answer:** Scope conflict - both would have same name in same context, causing compilation error

### Integration Questions

13. **Lesson 1 connection:** How do loops use the variables you learned in Lesson 1?
    **Answer:** Same variable types (int, double) used for sensor readings and accumulators; loops process multiple readings of same type over time

14. **Lesson 2 connection:** How do conditionals work inside loops?
    **Answer:** Conditional logic (if/else) applied to each loop iteration; enables counting how many times conditions are true; allows classification and pattern analysis

15. **Cumulative skill:** Exercise 3 combines all three lessons. Describe how each lesson contributes.
    **Answer:** L1 provides variables to store sensor data, L2 provides conditional logic to classify data, L3 provides loops to repeat the classification process over 20 Sols

### Problem Solving

16. **Choosing loop types:** You need to process exactly 15 sensor readings. Which loop type and why?
    **Answer:** for loop, because iteration count is known (15); clearer than while loop for this case

17. **Countdown scenario:** Implement countdown from 5 to 1. Which loop type feels more natural and why?
    **Answer:** while loop feels more natural; "while countdown > 0" maps directly to the concept

18. **Debugging:** Your loop prints 11 times when you expected 10. What's likely wrong?
    **Answer:** Off-by-one error; probably using <= when should use <, or vice versa

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Summary

### What You've Learned

Congratulations! You've mastered the fundamental iteration structures that enable repetitive operations in programming.

**Loop Types Covered:**
- ✅ **while loops** - Condition-based iteration for countdowns and unknown iteration counts
- ✅ **for loops** - Count-controlled iteration for known ranges and systematic processing
- ✅ **do-while loops** - Syntax awareness for execute-first-check-after patterns
- ✅ **Nested loops** - Multi-dimensional operations for grids and complex data structures

**Key Patterns Mastered:**
- ✅ **Accumulator pattern** - Initialize before loop, update inside loop, use after loop
- ✅ **Counter pattern** - Track number of iterations or occurrences
- ✅ **Multiple accumulators** - Categorize and count different event types
- ✅ **Loop integration** - Combine loops with variables (L1) and conditionals (L2)

**Critical Skills Developed:**
- ✅ Choosing appropriate loop types for different scenarios
- ✅ Recognizing and preventing infinite loops
- ✅ Debugging off-by-one errors
- ✅ Understanding loop variable scope
- ✅ Tracing and predicting iteration counts
- ✅ Understanding nested loop execution order

**Common Pitfalls You Can Now Avoid:**
1. Infinite loops (missing/wrong increment)
2. Off-by-one errors (< vs <=)
3. Loop counter scope issues
4. Wrong loop type choice
5. Accidental loop variable modification
6. Not resetting accumulators

### The Three Fundamental Structures

You now understand the **three fundamental programming structures** that enable ALL programming:

1. **Sequential Execution** - Code runs line by line (all lessons)
2. **Selection** - if/else statements make choices (Lesson 2)
3. **Iteration** - Loops repeat operations (Lesson 3)

With these three structures, you can solve ANY computational problem! This is the foundation of programming.

### Real-World Impact

The loops you've learned power real Mars rover operations:
- **Curiosity rover** uses loops to process atmospheric measurements every hour
- **Perseverance rover** uses nested loops to scan panoramic images pixel by pixel
- **Ingenuity helicopter** uses loops to monitor telemetry during flight
- All autonomous systems use loops for continuous monitoring and data collection

You're programming with the same concepts used in actual space exploration!

### What's Next

**Lesson 4 Preview: Arrays and Collections**

Now that you can repeat operations with loops, Lesson 4 will teach you to store multiple values in arrays:
- Store 100 temperature readings in one array variable
- Use loops to process array elements efficiently
- Enhanced for-each loops for simpler array iteration
- Multi-dimensional arrays for grid data

Loops (Lesson 3) are essential for arrays (Lesson 4) because you'll use loops to iterate through array elements!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Getting Help

### Debugging Loop Issues

**Problem:** Infinite loop
- **Check:** Did you modify loop control variable? (`counter--` or `counter++`)
- **Fix:** Add increment/decrement inside loop body
- **Stop:** Click "Terminate" in BlueJ Terminal window

**Problem:** Wrong number of iterations
- **Check:** Loop condition - Is boundary inclusive or exclusive?
- **Fix:** Change `<` to `<=` or vice versa based on requirements
- **Verify:** Trace execution by hand with small numbers

**Problem:** Variable not found after loop
- **Check:** Where did you declare the variable?
- **Fix:** Declare before loop if needed after loop ends
- **Understand:** Variables in for loop initialization only exist inside loop

**Problem:** Wrong accumulator results
- **Check:** Did you initialize to 0 before loop?
- **Fix:** Move initialization outside/before loop
- **Verify:** Trace accumulation step by step

**Problem:** Nested loop confusion
- **Check:** Are inner and outer variables different names?
- **Fix:** Use descriptive names (row/col, not i/j)
- **Calculate:** Total iterations = outer × inner

### Resources at Your Disposal

1. **Reference implementation** - `MarsRoverIterations_REFERENCE_ONLY.java` has complete working examples
2. **This comprehensive guide** - lesson03.md explains all concepts in detail
3. **Exercise expected output** - Compare your output to expected output
4. **Reflection questions** - Test your conceptual understanding
5. **Solution files** - In `solutions/` directory (try exercises first!)

### Study Strategies

- **Trace by hand** - Write out variable values for each iteration
- **Start small** - Test with 3 iterations before trying 100
- **Experiment** - Change values and see what happens
- **Compare** - Look at reference implementation for similar patterns
- **Ask "why"** - Don't just copy, understand WHY it works

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

**Congratulations on completing Lesson 3!**

You've gained powerful programming capabilities. Loops enable you to write programs that process large amounts of data efficiently, monitor systems continuously, and handle repetitive tasks automatically. These skills form the backbone of all real-world programming.

Keep building - you're making excellent progress on your Mars mission!

   [o-->]     [o-->]     [o-->]
  Systematic exploration through repeated paths

*Mars Mission Programming Academy - Lesson 3: Loops and Iteration*
*Building Autonomous Iterative Systems*
