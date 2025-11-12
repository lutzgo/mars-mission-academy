# Lesson 2: Conditional Statements and Decision Making

================================================================================
     MARS MISSION PROGRAMMING ACADEMY - LESSON 02: CONDITIONALS
                           SAFETY SYSTEMS & DECISION LOGIC
================================================================================
        [o==o]              SOL 51-100 (50 SOLS)
                        Safety Monitoring | Autonomous Decisions
================================================================================

## Table of Contents
1. [Overview](#overview)
2. [Mission Context](#mission-context)
3. [How to Complete This Lesson](#how-to-complete-this-lesson)
4. [Understanding Conditional Statements](#understanding-conditional-statements)
5. [Comparison Operators](#comparison-operators)
6. [Boolean Operators](#boolean-operators)
7. [Conditional Structures](#conditional-structures)
8. [Order of Evaluation](#order-of-evaluation)
9. [Complete Code Example](#complete-code-example)
10. [Guided Exercises](#guided-exercises)
11. [Common Pitfalls](#common-pitfalls)
12. [Reflection Questions](#reflection-questions)
13. [Summary](#summary)
14. [Getting Help](#getting-help)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Overview

Welcome to Lesson 2! In Lesson 1, you learned how to store sensor data in variables. Now you'll teach the Mars rover to **make intelligent decisions** based on that data.

### What You'll Learn

In this lesson, you will master:
- Writing **if statements** to check conditions and execute code selectively
- Using **if-else** for binary (yes/no) decisions
- Building **else-if chains** for multiple exclusive decision paths
- Creating **nested conditionals** for complex decision trees
- Applying **comparison operators** (==, !=, <, >, <=, >=) to compare values
- Using **boolean operators** (&&, ||, !) to combine multiple conditions
- Understanding the **order of evaluation** in conditional logic
- Avoiding common mistakes like confusing = (assignment) with == (comparison)

### Why Conditionals Matter

Conditional statements are the foundation of decision-making in programming. They allow programs to:
- **Respond to different situations** (if temperature is too cold, activate heaters)
- **Choose between alternatives** (if battery is low, enter power-saving mode, else continue normally)
- **Handle multiple scenarios** (if obstacle ahead, stop; else if rough terrain, slow down; else full speed)
- **Make intelligent autonomous decisions** (the Mars rover can't wait for Earth commands - it needs to decide instantly!)

Real Mars rovers like Curiosity and Perseverance use conditional logic constantly to operate safely millions of miles from Earth.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Mission Context

### Building on Lesson 1

In **Lesson 1**, you learned to store sensor data:
```java
int missionDay = 15;
double temperature = -52.7;
int battery = 65;
```

In **Lesson 2**, you'll use that data to make decisions:
```java
if (temperature < -50) {
    System.out.println("WARNING: Extreme cold detected");
}

if (battery < 20) {
    System.out.println("Entering power conservation mode");
}
```

**Programming is cumulative** - each lesson builds on the previous ones!

### The Mars Rover's Challenge

The Mars rover operates in an environment where:
- Communication with Earth has a 20+ minute delay (can't wait for instructions)
- Conditions change rapidly (temperature swings, dust storms, battery levels)
- Mistakes can be fatal (falling off cliffs, running out of power, equipment damage)

**Your mission:** Program the rover to make safe, intelligent decisions autonomously using conditional logic.

### Lesson 2 Scenarios

You'll implement decision-making systems for:
1. **Safety Monitoring** (Exercise 1): Check temperature, battery, and radiation thresholds
2. **Power Management** (Exercise 2): Decide operational modes based on battery AND charging status
3. **Navigation** (Exercise 3): Process multiple sensors to detect hazards using OR logic
4. **Mission Operations** (Exercise 4): Complex nested decisions for sample collection

### Sol Number Continuity

Lesson 1 used mission days (Sols) 1-50. This lesson uses Sols 51-100, showing the progression of the Mars mission timeline!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## How to Complete This Lesson

### Recommended Sequence

Follow these steps in order for the best learning experience:

1. **Read this documentation first** (30-45 minutes)
   - Don't skip sections - they build on each other
   - Pay special attention to the = vs == section
   - Study the code examples

2. **Study the reference implementation** (15-20 minutes)
   - Open MarsRoverDecisions_REFERENCE_ONLY.java
   - Read the teaching comments
   - Run it to see conditional logic in action
   - Compare sections to exercise requirements

3. **Complete exercises in order** (90-120 minutes total)
   - Exercise 1: Basic if statements (15-20 min)
   - Exercise 2: if-else and && operator (20-25 min)
   - Exercise 3: else-if and || operator (25-30 min)
   - Exercise 4: Nested conditionals - OPTIONAL (30-45 min)

4. **Answer reflection questions** (15-20 minutes)
   - Test your conceptual understanding
   - Think beyond syntax to "why"

5. **Review with solutions if needed**
   - Located in solutions/ directory
   - Only look after attempting yourself!

### Study Tips

- **Take your time with Exercise 1** - it's foundational
- **Don't skip the "= vs ==" warning** - this trips up everyone at first
- **Run your code frequently** - compile and test after each TODO
- **Read error messages carefully** - BlueJ tells you what's wrong
- **Use expected output to self-check** - does your output match?

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Understanding Conditional Statements

### What Are Conditional Statements?

**Conditional statements** allow your program to execute different code based on whether conditions are true or false.

Think of them as **decision points** in your code:
- "IF the temperature is below freezing, activate heaters"
- "IF the battery is low, enter power-saving mode"
- "IF an obstacle is detected, stop the rover"

### Real-World Analogy

Imagine you're driving a Mars rover manually. You constantly make decisions:

```
You: "Is there an obstacle ahead?"
Sensor: "Yes"
You: "Then STOP immediately!"

You: "Is the battery below 20%?"
Sensor: "Yes"
You: "Is it charging?"
Sensor: "No"
You: "Then enter conservation mode!"
```

Conditional statements let you write these decision-making rules in code so the rover can make them automatically.

### The Basic Structure

Every conditional statement has two parts:

1. **Condition** - A question that evaluates to true or false
2. **Action** - Code that runs if the condition is true


[ASCII Diagram Description: Flowchart showing basic if statement decision path with condition diamond, true path executing action, false path skipping to continuation.]

         +-------------------+
         | temperature < -50 |
         +-------------------+
                 |
         +-------+-------+
         |               |
       true            false
         |               |
         v               v
   +-----------+    +-----------+
   | Display   |    | Skip to   |
   | Warning   |    | next code |
   +-----------+    +-----------+
         |               |
         +-------+-------+
                 |
                 v
         (program continues)

**Caption:** If the condition evaluates to true, the warning is displayed; otherwise, the program skips the action and continues. Both paths converge after the decision point.


```java
if (condition) {
    // Action - code to run if condition is true
}
```

Example:
```java
if (temperature < -60) {
    System.out.println("WARNING: Extreme cold!");
}
```

**How it works:**
- Java evaluates `temperature < -60`
- If temperature is -65, the condition is **true**, so the warning prints
- If temperature is -45, the condition is **false**, so nothing happens

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Comparison Operators

--- Comparison Operators ------------------------------------------------------

Comparison operators let you compare values and create conditions. They always return `true` or `false` (boolean values).

### All Six Comparison Operators

| Operator | Meaning | Example | When True | Mars Mission Use Case |
|----------|---------|---------|-----------|----------------------|
| `==` | Equal to | `battery == 100` | battery is exactly 100 | Check if fully charged |
| `!=` | Not equal to | `status != "OFFLINE"` | status is not "OFFLINE" | Verify sensor is working |
| `<` | Less than | `temperature < -50` | temperature is below -50 | Extreme cold warning |
| `>` | Greater than | `battery > 80` | battery is above 80 | Sufficient power check |
| `<=` | Less than or equal | `pressure <= 600` | pressure is 600 or lower | Low pressure alert |
| `>=` | Greater than or equal | `radiation >= 0.3` | radiation is 0.3 or higher | Radiation safety threshold |


[ASCII Diagram Description: Number line showing comparison operators with example temperature values demonstrating less than, equal to, and greater than relationships with safety thresholds.]

     <          ==         >
     |-----------|---------|
   -60°C      -50°C      -40°C
     |           |         |
  (too cold) (threshold) (safe)

  temperature < -50  -->  true if temperature is -60
  temperature == -50 -->  true if temperature is exactly -50
  temperature > -50  -->  true if temperature is -40

  -70    -60    -50    -40    -30    -20    -10     0
   |------|------|------|------|------|------|------|
     ^                    ^                    ^
   < -50             >= -50 && <= -20        > -20
  EXTREME            ACCEPTABLE              WARM

**Caption:** Comparison operators help establish safety thresholds for decision-making. The number line shows how different temperature ranges trigger different rover responses in the safety system.


### Examples in Context

```java
// Exact equality check (==)
if (battery == 100) {
    System.out.println("Battery fully charged!");
}

// Not equal check (!=)
if (battery != 0) {
    System.out.println("Battery still has charge");
}

// Less than (<)
if (temperature < -60) {
    System.out.println("Dangerously cold!");
}

// Greater than (>)
if (radiation > 0.5) {
    System.out.println("Radiation too high!");
}

// Less than or equal (<=)
if (battery <= 20) {
    System.out.println("Battery low or critically low");
}

// Greater than or equal (>=)
if (temperature >= -40) {
    System.out.println("Temperature acceptable for operations");
}
```

### Range Checks (Combining Operators)

To check if a value is within a range, combine operators with &&:

```java
// Check if temperature is between -40 and 10
if (temperature >= -40 && temperature <= 10) {
    System.out.println("Temperature in safe operating range");
}

// Check if battery is in warning zone (between 10 and 20)
if (battery > 10 && battery < 20) {
    System.out.println("Battery entering warning zone");
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Boolean Operators

--- Boolean Logic Gates -------------------------------------------------------

Boolean operators let you **combine multiple conditions** into more complex decision logic.

### The Three Boolean Operators

Think of boolean operators as **words that connect conditions**:

#### && (AND) - "Both conditions must be true"

```java
if (battery < 20 && !isCharging) {
    System.out.println("Low battery AND not charging - Emergency!");
}
```


[ASCII Diagram Description: AND gate truth table showing that both inputs must be true for output to be true, with example using battery and charging status.]

  AND Gate (&&) - Both Required

  +----------+
  | Input A  |---\
  +----------+    \
                   +----> Output
  +----------+    /
  | Input B  |---/
  +----------+

  Truth Table:
  +-------+-------+--------+
  |   A   |   B   | Result |
  +-------+-------+--------+
  | false | false | false  |
  | false | true  | false  |
  | true  | false | false  |
  | true  | true  | TRUE   | <-- Only this case!
  +-------+-------+--------+

  Example: battery < 20 && !isCharging
  Both "low battery" AND "not charging" must be true
  to trigger emergency mode

**Caption:** AND operator requires both conditions to be true. Use it when all requirements must be met simultaneously, like checking both battery level AND charging status in safety systems.


**Truth table for &&:**
- `true && true` → **true**
- `true && false` → false
- `false && true` → false
- `false && false` → false

**Only true when BOTH sides are true!**

**Mars Mission Example:**
"Can we drill for samples? We need BOTH sufficient battery AND stable terrain."
```java
if (battery > 50 && terrainStable) {
    System.out.println("Conditions met - Proceed with drilling");
}
```

#### || (OR) - "Either condition can be true"

```java
if (obstacleLeft || obstacleRight) {
    System.out.println("Obstacle detected on either side - Stop!");
}
```


[ASCII Diagram Description: OR gate truth table showing that any input being true results in true output, with example using obstacle detection sensors.]

  OR Gate (||) - Either Works

  +----------+
  | Input A  |---\
  +----------+    \
                   +----> Output
  +----------+    /
  | Input B  |---/
  +----------+

  Truth Table:
  +-------+-------+--------+
  |   A   |   B   | Result |
  +-------+-------+--------+
  | false | false | false  | <-- Only this case is false
  | false | true  | TRUE   |
  | true  | false | TRUE   |
  | true  | true  | TRUE   |
  +-------+-------+--------+

  Example: obstacleLeft || obstacleRight
  Either sensor detecting an obstacle triggers stop
  Safety systems use OR for hazard detection

**Caption:** OR operator requires at least one condition to be true. Use it when multiple alternative triggers should produce the same response, like detecting hazards from any sensor in the safety system.


**Truth table for ||:**
- `true || true` → **true**
- `true || false` → **true**
- `false || true` → **true**
- `false || false` → false

**True when ANY side is true (one or both)!**

**Mars Mission Example:**
"Should we stop? Yes, if ANY hazard sensor triggers."
```java
if (cliffAhead || obstacleDetected || unstableTerrain) {
    System.out.println("Hazard detected - Stopping");
}
```

#### ! (NOT) - "Reverse the true/false value"

```java
if (!isCharging) {
    System.out.println("Not charging - Check solar panels");
}
```


[ASCII Diagram Description: NOT gate truth table showing logical negation that inverts boolean values, with example checking charging status.]

  NOT Gate (!) - Inversion

  +----------+
  |  Input   |----+  NOT  +----> Output
  +----------+

  Truth Table:
  +-------+--------+
  | Input | Result |
  +-------+--------+
  | true  | false  | <-- Inverted
  | false | true   | <-- Inverted
  +-------+--------+

  Example: !isCharging
  If charging is true,  !isCharging is false
  If charging is false, !isCharging is true

  Safety systems check for absence of required conditions

**Caption:** NOT operator inverts boolean values. Use it to check for the absence of a condition, like checking that a system is NOT in a certain state or that a safety requirement is NOT met.


**Truth table for !:**
- `!true` → **false**
- `!false` → **true**

**Reverses the boolean value!**

**Mars Mission Example:**
"If the sensor is NOT offline, we can trust the reading."
```java
if (!sensorOffline) {
    System.out.println("Sensor operational - Reading valid");
}
```

### Combining All Three Operators

Real mission logic often combines multiple operators:

```java
// Can we collect a sample?
// Yes if: (good battery AND safe temp) OR emergency override authorized
if ((battery > 50 && temperature > -40) || emergencyOverride) {
    System.out.println("Sample collection authorized");
}

// Should we stop?
// Yes if: any hazard detected AND NOT in override mode
if ((cliffAhead || obstacleDetected) && !overrideMode) {
    System.out.println("Stopping due to hazard");
}
```

**Use parentheses** to make complex conditions clear!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Conditional Structures

--- Decision Making Patterns --------------------------------------------------

### Basic if Statement

**Use when:** You want to do something IF a condition is true

**Structure:**
```java
if (condition) {
    // Code runs only if condition is true
}
```

**Example:**
```java
if (battery < 10) {
    System.out.println("CRITICAL: Battery almost empty!");
}
```

**What happens:**
- If battery is 8 → prints "CRITICAL"
- If battery is 65 → nothing happens, code continues

**Always use braces { }** even for single statements - it's best practice!

### if-else Statement

**Use when:** You have two exclusive paths (do one thing OR another)

**Structure:**
```java
if (condition) {
    // Runs if condition is TRUE
} else {
    // Runs if condition is FALSE
}
```


[ASCII Diagram Description: Flowchart showing if-else statement with two distinct execution paths that converge after execution, demonstrating mutually exclusive decision branches.]

              +-------------------+
              | condition is true?|
              +-------------------+
                      |
              +-------+-------+
              |               |
            true            false
              |               |
              v               v
       +-------------+  +-------------+
       | Execute     |  | Execute     |
       | if body     |  | else body   |
       +-------------+  +-------------+
              |               |
              +-------+-------+
                      |
                      v
              (program continues)

**Caption:** If-else provides two mutually exclusive paths. Exactly one branch executes based on the condition evaluation, then both paths converge. This is fundamental to binary decision-making in safety systems.


**Example:**
```java
if (battery < 20) {
    System.out.println("Entering power conservation mode");
} else {
    System.out.println("Battery sufficient - Normal operations");
}
```

**What happens:**
- If battery is 15 → prints "Entering power conservation mode"
- If battery is 65 → prints "Battery sufficient - Normal operations"
- **Exactly ONE of the blocks always executes**

**Mars Mission Use:** Binary decisions - charging or not charging, safe or unsafe, go or stop.

### else-if Chain

**Use when:** You have multiple exclusive paths (check several conditions in order)

**Structure:**
```java
if (condition1) {
    // Runs if condition1 is TRUE
} else if (condition2) {
    // Runs if condition1 is FALSE and condition2 is TRUE
} else if (condition3) {
    // Runs if condition1 and condition2 are FALSE and condition3 is TRUE
} else {
    // Runs if all conditions are FALSE (optional catch-all)
}
```

**Example:**
```java
if (temperature < -60) {
    System.out.println("EXTREME COLD");
} else if (temperature < -40) {
    System.out.println("Very Cold");
} else if (temperature < -20) {
    System.out.println("Cold");
} else if (temperature < 0) {
    System.out.println("Below Freezing");
} else {
    System.out.println("Above Freezing");
}
```

**What happens:**
- Checks conditions **top to bottom**
- **First true condition wins** - executes its block and skips the rest
- If temperature is -50, prints "Very Cold" and stops checking
- **Only ONE block ever executes**

**IMPORTANT:** Order matters! Put most specific conditions first.

### Nested Conditionals

**Use when:** You need to check conditions inside other conditions (decision trees)

**Structure:**
```java
if (outerCondition) {
    // Runs if outerCondition is true

    if (innerCondition) {
        // Runs if BOTH outerCondition AND innerCondition are true
    } else {
        // Runs if outerCondition is true but innerCondition is false
    }
} else {
    // Runs if outerCondition is false
}
```


[ASCII Diagram Description: Nested conditionals decision tree showing multi-level decision-making with outer and inner condition checks, demonstrating hierarchical safety system logic.]

                    +--------------------+
                    | battery > 50 ?     |
                    | (Outer Condition)  |
                    +--------------------+
                            |
                    +-------+-------+
                    |               |
                  true            false
                    |               |
                    v               v
         +---------------------+   +-------------------+
         | Check temperature   |   | Battery too low   |
         | (Inner Condition)   |   | Safety: Return to |
         | -40 < temp < 10 ?   |   | base immediately  |
         +---------------------+   +-------------------+
                    |
         +----------+----------+
         |                     |
       true                  false
         |                     |
         v                     v
  +--------------+      +--------------------+
  | All safe     |      | Battery OK but     |
  | Proceed with |      | temperature unsafe |
  | sample       |      | Wait for better    |
  | collection   |      | conditions         |
  +--------------+      +--------------------+

**Caption:** Nested conditionals create decision trees where inner checks only occur if outer conditions are met. This enables efficient "early exit" logic by checking critical requirements first - a key pattern in safety systems.


**Example:**
```java
if (battery > 50) {
    System.out.println("Battery sufficient");

    if (temperature > -40 && temperature < 10) {
        System.out.println("Temperature also OK");
        System.out.println("All systems GO - Collect sample");
    } else {
        System.out.println("But temperature out of range");
    }
} else {
    System.out.println("Battery too low - Return to base");
}
```

**What happens:**
- Inner conditions only checked if outer condition is true
- Creates a decision tree structure
- Useful for "early exit" logic (check critical things first)

**Mars Mission Use:** Sample collection protocol - check battery FIRST (most critical), only then check temperature, terrain, etc.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Order of Evaluation

--- Evaluation Order and Short-Circuiting -------------------------------------

### Why Order Matters in else-if Chains

In an else-if chain, conditions are evaluated **top to bottom**. The **first true condition wins** and all others are skipped.

**WRONG ORDER (unreachable code):**
```java
if (battery < 100) {
    System.out.println("Battery not full");
} else if (battery < 50) {  // This NEVER executes!
    System.out.println("Battery low");
}
```

**Why broken:** If battery is 30:
- First condition `battery < 100` is true (30 < 100)
- Prints "Battery not full"
- Skips the rest
- The `battery < 50` check is **unreachable** (never executed)

**CORRECT ORDER:**
```java
if (battery < 50) {
    System.out.println("Battery low");
} else if (battery < 100) {
    System.out.println("Battery not full");
}
```

**Why correct:**
- Most specific condition first (< 50)
- If battery is 30, catches it in first condition
- If battery is 75, skips first, catches in second
- **All cases handled properly**

### Best Practices for Ordering

1. **Most specific conditions first**
   ```java
   if (temperature < -70) { ... }       // Most specific
   else if (temperature < -50) { ... }
   else if (temperature < 0) { ... }
   else { ... }                         // Most general
   ```

2. **Most critical checks first**
   ```java
   if (cliffAhead) { ... }        // Most dangerous
   else if (obstacleNear) { ... }
   else if (roughTerrain) { ... }
   else { ... }                   // Safe
   ```

3. **Equality checks before range checks**
   ```java
   if (battery == 100) { ... }    // Exact match first
   else if (battery > 80) { ... } // Range second
   ```

### Short-Circuit Evaluation

Boolean operators evaluate **left to right** and stop as soon as the result is determined:

**&& short-circuits on false:**
```java
if (battery > 50 && temperature > -40) { ... }
```
- If `battery > 50` is false, Java doesn't even check temperature
- Why? Because false && anything = false

**|| short-circuits on true:**
```java
if (obstacleLeft || obstacleRight) { ... }
```
- If `obstacleLeft` is true, Java doesn't check obstacleRight
- Why? Because true || anything = true

**Practical benefit:** More efficient and safer code!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Complete Code Example

The reference implementation `MarsRoverDecisions_REFERENCE_ONLY.java` demonstrates ALL concepts in this lesson:

### What's Demonstrated

**Section 1: Basic if Statements**
- Single conditions with comparison operators
- Temperature, battery, and radiation checks
- Proper use of == for equality (not =)

**Section 2: if-else with && Operator**
- Binary decisions
- Combining conditions with AND
- Boolean negation with !

**Section 3: else-if Chains with || Operator**
- Multiple exclusive paths
- Alternative conditions with OR
- Proper ordering from specific to general

**Section 4: Nested Conditionals**
- Decision trees
- All operators combined
- Real sample collection protocol

**Section 5: Complex Boolean Expressions**
- Parentheses for precedence
- Multiple operators together
- Emergency override logic

### How to Study the Reference

1. **Open the file** in BlueJ
2. **Read section by section** - don't rush
3. **Run the code** and observe output
4. **Try changing values** and re-running
5. **Compare to exercises** - find similar patterns

The reference is your **roadmap** for completing exercises!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Guided Exercises

### Exercise 1: Basic Conditionals and Safety Checks

**File:** Exercise01.java
**Time:** 15-20 minutes
**Difficulty:** Easy

**What You'll Practice:**
- Writing basic if statements
- Using all six comparison operators (<, >, <=, >=, ==, !=)
- Understanding the critical difference between = and ==

**Mission Scenario:**
Implement automated safety threshold monitoring for temperature, battery, and radiation levels.


+-----------------------------------------------------------------------------+
| WARNING: = vs == is THE most common mistake! Always use == for comparison! |
+-----------------------------------------------------------------------------+


**Key Learning Point:**
- **=** assigns a value: `battery = 50` (stores 50 in battery)
- **==** compares values: `battery == 50` (checks if battery equals 50)
- Using = in a condition causes errors!

**Expected Output Preview:**
```
[SOL 52] SAFETY CHECK INITIATED
WARNING: Extreme cold detected - Temperature: -65.3 C
CRITICAL: Low battery - Battery: 8%
ALERT: Elevated radiation levels - 0.35 mSv/day
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Exercise 2: Power Management with Compound Conditions

**File:** Exercise02.java
**Time:** 20-25 minutes
**Difficulty:** Medium

**What You'll Practice:**
- if-else statements for binary decisions
- && (AND) operator for combining conditions
- ! (NOT) operator for negation
- Beginning of else-if chains

**Mission Scenario:**
Implement power management logic that decides operational modes based on battery level AND charging status.

**New Concept Introduced:** && (AND) Operator
- BOTH conditions must be true
- Example: `battery < 20 && !isCharging` means "low battery AND not charging"

**Expected Output Preview:**
```
[SOL 63] POWER MANAGEMENT SYSTEM
Decision Log: Battery below 20% and not charging - Entering power conservation mode
Decision Log: Conditions not met for high-energy operations
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Exercise 3: Navigation with Multi-Sensor Logic

**File:** Exercise03.java
**Time:** 25-30 minutes
**Difficulty:** Medium

**What You'll Practice:**
- else-if chains for multiple exclusive paths
- || (OR) operator for alternative conditions
- Combining && and || operators
- Understanding evaluation order importance

**Mission Scenario:**
Process multiple navigation sensors to detect hazards and choose appropriate responses.

**New Concept Introduced:** || (OR) Operator
- ANY condition being true triggers the action
- Example: `obstacleLeft || obstacleRight` means "obstacle on either side"

**Important Reflection:**
After completing, consider: "What if you swap the order of conditions? Can some become unreachable?"

**Expected Output Preview:**
```
[SOL 74] NAVIGATION SYSTEM ACTIVE
Hazard Detection: Obstacle detected - STOPPING
  → Obstacle on RIGHT side
Sensor Fusion: 1 of 4 sensors report hazards
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Exercise 4: Integrated Mission Logic (Extension Challenge)

**File:** Exercise04_Extension.java
**Time:** 30-45 minutes
**Difficulty:** Challenging (OPTIONAL)

**What You'll Practice:**
- Nested conditionals (conditions within conditions)
- All three boolean operators (&&, ||, !) combined
- Complex decision trees
- Parentheses for controlling evaluation order
- Professional mission protocol implementation

**Mission Scenario:**
Implement the complete sample collection protocol with multiple nested checks: battery → temperature → terrain → hazard → proximity.

**Integration:** This exercise combines EVERYTHING from Exercises 1-3!

**Why Nested?**
- Check critical resources first (battery)
- Only check details if resources available (efficient!)
- "Early exit" pattern - fail fast on major issues

**Expected Output Preview:**
```
[SOL 89] SAMPLE COLLECTION PROTOCOL INITIATED
✓ Battery Check: 65% - PASS
✓ Temperature Check: -35.2 C - PASS
✓ Terrain Stability: STABLE - PASS
✓ Hazard Detection: No hazards detected - PASS
✓ Sample Proximity: Target within 5m - PASS

DECISION: ALL CONDITIONS MET
→ Initiating sample collection sequence
```

**Multiple Reflection Questions** included to deepen understanding!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Common Pitfalls

### Pitfall 1: Assignment vs Comparison (= vs ==)

+-----------------------------------------------------------------------------+
| WARNING: This is the #1 most common mistake for beginners!                 |
+-----------------------------------------------------------------------------+

**The Problem:**
```java
// WRONG - This assigns 20 to battery!
if (battery = 20) {  // Compilation error or unexpected behavior
    System.out.println("Battery is 20%");
}

// CORRECT - This checks if battery equals 20
if (battery == 20) {
    System.out.println("Battery is 20%");
}
```

**Why It Happens:**
- = is for assignment (storing values)
- == is for comparison (checking equality)
- They look similar but do completely different things!

**How to Remember:**
- Think "= puts a value IN the variable"
- Think "== checks if values are EQUAL"

**Prevention:**
- Always use == in conditions
- If you see `if (variable = value)`, it's wrong!
- This is emphasized in Exercise 1 with a warning box

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Pitfall 2: Missing Braces in Conditionals

**The Problem:**
```java
// RISKY - Works but can cause bugs when expanding
if (battery < 20)
    System.out.println("Low battery");
    System.out.println("Check power");  // This ALWAYS runs!

// The second line is NOT part of the if!
```

**Why It's Bad:**
- Without braces, only the FIRST line is part of the if
- Easy to make mistakes when adding more code
- Hard to read and understand

**RECOMMENDED - Always use braces:**
```java
if (battery < 20) {
    System.out.println("Low battery");
    System.out.println("Check power");  // Now both are in the if
}
```

**Best Practice:** Use { } even for single statements!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Pitfall 3: Incorrect else-if Ordering (Unreachable Code)

**The Problem:**
```java
// WRONG - Second condition is unreachable!
if (battery < 100) {  // This catches everything < 100
    System.out.println("Battery not full");
} else if (battery < 50) {  // This NEVER executes!
    System.out.println("Battery low");
}

// If battery is 30:
// - First condition (30 < 100) is true
// - Prints "Battery not full"
// - Skips the else-if
// - "Battery low" never prints!
```

**CORRECT - Most specific first:**
```java
if (battery < 50) {  // Check specific case first
    System.out.println("Battery low");
} else if (battery < 100) {  // Then more general case
    System.out.println("Battery not full");
}
```

**Rule:** Order else-if from **most specific to most general**

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Pitfall 4: Boolean Expression Confusion

**The Problem:**
```java
// CONFUSING - Too many negations
if (!(battery < 20 || temperature < -50)) {
    // Hard to understand when this runs
}

// CLEARER - Use positive logic
if (battery >= 20 && temperature >= -50) {
    // Much easier to understand!
}
```

**De Morgan's Laws** (advanced):
- `!(A || B)` is the same as `!A && !B`
- `!(A && B)` is the same as `!A || !B`

**Best Practice:** Use positive logic when possible - it's easier to understand!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Pitfall 5: Floating-Point Comparison Issues (Brief Caution)

**The Problem:**
```java
double temp = 0.1 + 0.2;  // Might be 0.30000000000000004 due to rounding!

if (temp == 0.3) {  // Might not work as expected!
    System.out.println("Temp is 0.3");
}
```

**Why It Happens:**
- Computers store decimals in binary (not perfect)
- Rounding errors can accumulate
- Exact equality (==) can be unreliable for doubles

**For This Lesson:**
- We use safe comparisons like `temperature > -50` (works fine!)
- Avoid exact equality (==) with doubles when precision matters

**Advanced Solution (not required now):**
Use tolerance-based comparison (you'll learn this in advanced lessons).

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Reflection Questions

Answer these questions to test your understanding beyond just syntax:

### Conceptual Understanding

**Question 1: = vs == Explanation**
Explain the difference between = and == in Java. Why would using = instead of == in a condition cause problems? Give an example from your Mars rover code where this mistake would break the logic.

**Question 2: AND vs OR Logic**
When should you use && versus ||? Describe a Mars rover scenario where && is appropriate and another where || is appropriate. Explain why each operator fits its scenario.

**Question 3: Evaluation Order**
Look at this code:
```java
if (battery < 100) {
    System.out.println("Not full");
} else if (battery < 20) {
    System.out.println("Low");
} else if (battery < 50) {
    System.out.println("Medium");
}
```
What's wrong with this ordering? If battery is 30, what prints? What SHOULD print? Fix the ordering.

**Question 4: Nested vs Flat Conditionals**
Why would you use nested conditionals instead of a flat if-else chain? What's the advantage of checking battery level BEFORE checking temperature in the sample collection protocol?

### Tracing Execution

**Question 5: Trace Through Code**
Given these values: `battery = 45`, `temperature = -35`, `terrainStable = true`, `hazardDetected = false`

Trace through this code and predict what prints:
```java
if (battery > 50) {
    if (temperature > -40) {
        System.out.println("A");
    }
} else if (battery > 30) {
    if (temperature > -40 && terrainStable) {
        System.out.println("B");
    } else {
        System.out.println("C");
    }
}
```

### Application

**Question 6: Design a Decision Tree**
Design an else-if chain for categorizing wind speed on Mars:
- Calm: < 10 m/s
- Breezy: 10-20 m/s
- Windy: 20-30 m/s
- Strong winds: 30-40 m/s
- Dangerous: > 40 m/s

Write the code with proper ordering. Why must it be ordered this way?

**Question 7: Real-World Connection**
How does Lesson 2 build on Lesson 1? What can the rover do now that it couldn't before? Preview: How might conditionals be used with loops (Lesson 3)?

### Critical Thinking

**Question 8: Debugging Challenge**
A student writes:
```java
if (battery < 20 || isCharging) {
    System.out.println("Conservation mode");
}
```

They wanted: "Enter conservation mode if battery is low AND not charging"
What's wrong with their code? How should they fix it?

**Question 9: Boolean Logic Simplification**
Can you simplify this condition?
```java
if (battery > 20 && battery > 30) { ... }
```
Why does your simplified version work the same way?

**Question 10: Mission Scenario Design**
Create a new mission scenario requiring:
- At least one if-else statement
- Use of both && and || operators
- Nested conditionals
Describe the scenario and write the pseudocode.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Summary

Congratulations on completing Lesson 2! Let's review what you've mastered:

### Key Concepts Learned

**Conditional Structures:**
- Basic **if statements** for single conditions
- **if-else** for binary (yes/no) decisions
- **else-if chains** for multiple exclusive paths
- **Nested conditionals** for complex decision trees

**Operators Mastered:**
- **Comparison:** ==, !=, <, >, <=, >= (all six!)
- **Boolean AND (&&):** Both conditions must be true
- **Boolean OR (||):** Any condition can be true
- **Boolean NOT (!):** Reverses true/false

**Important Concepts:**
- **= vs ==** - Assignment vs comparison (critical!)
- **Evaluation order** - First true condition wins in else-if
- **Short-circuit evaluation** - Operators stop early when result known
- **Nesting logic** - Check critical conditions first

### Skills You Can Now Demonstrate

You can now:
1. Write conditional statements to make decisions based on sensor data
2. Combine multiple conditions using boolean operators
3. Build complex decision trees with nested logic
4. Debug common conditional statement errors
5. Apply conditionals to real-world Mars rover scenarios
6. Make the rover act **autonomously** based on conditions

### From Lesson 1 to Lesson 2

- **Lesson 1:** You learned to STORE data (variables)
- **Lesson 2:** You learned to MAKE DECISIONS based on that data (conditionals)
- **Next (Lesson 3):** You'll learn to REPEAT decisions (loops)

Each lesson builds on the previous - **programming is cumulative!**

### The Big Picture

Conditional statements are **fundamental to all programming**. Every program you'll ever write uses them:
- Web apps: "If user is logged in, show dashboard"
- Games: "If player health < 0, game over"
- Robots: "If obstacle detected, stop"
- Spacecraft: "If temperature too high, activate cooling"

You're learning the decision-making logic used in **every real-world system**!

### Mission Achievement

**Sol 52-89:** You've successfully programmed the Mars rover to:
- Monitor safety thresholds automatically
- Manage power systems intelligently
- Navigate using multiple sensors
- Execute complex mission protocols

The rover can now **think for itself** and make safe decisions autonomously millions of miles from Earth!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Getting Help

### When You're Stuck

**1. Check the TODO Hints**
- Every TODO includes guidance
- Read the comments carefully - they often contain the answer

**2. Study the Reference Implementation**
- Look for similar patterns
- Read the teaching comments
- Run it to see how it works

**3. Review This Documentation**
- Concept explanations with examples
- Common pitfalls section
- Code examples for every structure

**4. Compare Your Output**
- Look at expected output in exercise comments
- What's different in yours?
- Trace through your code step-by-step

**5. Use the Solutions (Last Resort)**
- Try hard first - struggling helps you learn!
- Solutions are in solutions/ directory
- Understand WHY, don't just copy

### Understanding Error Messages

**"cannot find symbol"**
- You used a variable that doesn't exist
- Check spelling (case-sensitive!)
- Make sure variable is declared

**"= cannot be converted to boolean"**
- You used = instead of == in a condition
- Change to ==

**"'}' expected"**
- Missing closing brace
- Count { and } - they must match

**"unreachable statement"**
- Dead code that can never execute
- Check else-if ordering
- Simplify logic

### Additional Resources

- **Mars Mission Context:** Every example relates to real rover operations
- **Comparison Operators Table:** Section 5 of this document
- **Boolean Operators Guide:** Section 6 of this document
- **Common Pitfalls:** Section 11 of this document
- **Reflection Questions:** Section 12 tests understanding

### Remember

- **Everyone struggles with = vs ==** - you're not alone!
- **Order matters in else-if** - this trips up even experienced programmers
- **Take your time** - understanding is more important than speed
- **Practice makes perfect** - try modifying the exercises after completing them

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

**You're making excellent progress! Keep going - you're building real programming skills that apply everywhere!**

*Mars Mission Programming Academy - Lesson 2: Conditional Statements and Decision Making*
