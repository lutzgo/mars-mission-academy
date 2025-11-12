# Lesson 5: Methods and Modular Programming

================================================================================
   MARS MISSION PROGRAMMING ACADEMY - LESSON 05: METHODS & MODULAR PROGRAMMING
================================================================================
        [o==o]              SOL 172-212 (41 SOLS)
================================================================================

## Mars Mission Programming Academy

**Sol Range:** 172-212 (41 Sols)
**Prerequisite Lessons:** 1 (Variables), 2 (Conditionals), 3 (Loops), 4 (Arrays)
**Estimated Time:** 4-6 hours

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\ 


## Table of Contents

1. [Lesson Overview and Objectives](#1-lesson-overview-and-objectives)
2. [What Are Methods?](#2-what-are-methods)
3. [Method Signatures](#3-method-signatures-anatomy-of-a-method)
4. [Void Methods Without Parameters](#4-void-methods-without-parameters)
5. [Void Methods With Parameters](#5-void-methods-with-parameters)
6. [Methods with Return Values (No Parameters)](#6-methods-with-return-values-no-parameters)
7. [Methods with Parameters and Return Values](#7-methods-with-parameters-and-return-values)
8. [Local Variables and Scope](#8-local-variables-and-scope)
9. [Parameter Passing (Pass-by-Value)](#9-parameter-passing-pass-by-value)
10. [Return vs Print (When to Use Each)](#10-return-vs-print-when-to-use-each)
11. [Method Composition (Methods Calling Methods)](#11-method-composition-methods-calling-methods)
12. [Helper Methods and Modular Design](#12-helper-methods-and-modular-design)
13. [Integration with Previous Lessons](#13-integration-with-previous-lessons)
14. [7 Common Method Pitfalls](#14-7-common-method-pitfalls)
15. [Exercise Descriptions](#15-exercise-descriptions)
16. [Reflection Questions](#16-reflection-questions)
17. [Additional Challenges](#17-additional-challenges)
18. [Sol Numbering Reference](#18-sol-numbering-reference)
19. [Glossary of Method Terms](#19-glossary-of-method-terms)
20. [Preview of Lesson 6](#20-preview-of-lesson-6)

---

## 1. Lesson Overview and Objectives

Welcome to Lesson 5! Up to now, you've written code sequentially in the `main()` method. Now you'll learn to break complex problems into **methods** - named, reusable blocks of code that make programs more organized, maintainable, and professional.

### Why Methods Matter

Imagine you're planning the Mars mission. Instead of one person doing everything, you organize the team into specialists:
- **Communications specialist** handles all transmissions
- **Navigation specialist** calculates routes
- **Life support specialist** monitors oxygen, temperature, etc.

Methods work the same way - each method is a specialist that handles one clear job!

### Learning Objectives

By the end of this lesson, you will be able to:

1. **Define and call void methods without parameters** - Encapsulate repeated actions
2. **Define and call void methods with parameters** - Customize behavior with inputs
3. **Define and call methods that return values (no parameters)** - Calculate and return results
4. **Define and call methods with both parameters and return values** - Process inputs, return outputs
5. **Understand method signatures** - Return type, name, parameter list
6. **Use local variables within methods** - Scope and lifetime
7. **Understand parameter passing** - Pass-by-value for primitives
8. **Distinguish between printing and returning values** - "Calculate = return, Display = print"
9. **Break down complex problems** into multiple coordinated methods
10. **Implement helper methods** that support larger coordinator methods
11. **Integrate methods with arrays** - Process collections with methods
12. **Avoid common method pitfalls** - 7 pitfalls explicitly addressed
13. **Test methods interactively** using BlueJ's object bench
14. **Explain modular design benefits** - Reusability, clarity, testability, maintainability

### Lesson Structure

**Four-Step Method Progression:**
1. Void methods without parameters (Exercise 1)
2. Void methods with parameters (Exercise 1)
3. Methods with return values, no parameters (Exercise 2)
4. Methods with parameters and return values (Exercise 2)

**Integration and Mastery:**
- Exercise 3: Method composition and integration
- Exercise 4: Student-designed modular solution (all lessons 1-5)

---

## 2. What Are Methods?

### Definition

A **method** is a named block of code that performs a specific task. Methods are the building blocks of modular programming.

### Purpose

Methods allow you to:
- **Organize** actions into logical units
- **Reuse** code instead of repeating it
- **Test** individual components independently
- **Maintain** code more easily (change once, affect everywhere)

### Real-World Analogy: Mission Procedures

Think of methods like **procedures** in the Mars mission handbook:

**Without methods (procedures):**
```
Mission Day 172:
1. Check oxygen tank pressure valve
2. Record oxygen level
3. Compare oxygen to minimum safe level 19.5%
4. Compare oxygen to maximum safe level 23.5%
5. If between limits, mark safe; otherwise, trigger alert

Mission Day 173:
1. Check oxygen tank pressure valve (repeated!)
2. Record oxygen level (repeated!)
3. Compare oxygen to minimum safe level 19.5% (repeated!)
4. Compare oxygen to maximum safe level 23.5% (repeated!)
5. If between limits, mark safe; otherwise, trigger alert (repeated!)
```

**With methods (procedures):**
```
Procedure: checkOxygenLevel(oxygenPercent)
1. Compare oxygen to minimum safe level 19.5%
2. Compare oxygen to maximum safe level 23.5%
3. Return true if safe, false otherwise

Mission Day 172:
- Call checkOxygenLevel(21.2)

Mission Day 173:
- Call checkOxygenLevel(20.8)
```

Much more organized! Define once, use many times.

### Benefits of Methods

**1. Reusability**
Write once, use many times. Instead of copying code, call the method.

**2. Clarity**
Methods with good names are self-documenting. `checkOxygenLevel()` is clearer than inline conditional logic.

**3. Testability**
Test methods individually. If oxygen checks fail, test `checkOxygenLevel()` in isolation.

**4. Maintainability**
Change code in ONE place. If safety threshold changes, update ONE method, not multiple copies.

**5. Organization**
Break complex programs into manageable pieces. Easier to understand and reason about.

---

## 3. Method Signatures (Anatomy of a Method)

### Components of a Method Signature

Every method has four parts:

```java
[1]      [2]            [3]         [4]
public   double   calculateSpeed   (double distance, double time)   {
    // Method body
    return distance / time;
}
```

**[1] Access Modifier:** `public` (for now, all methods are public)
**[2] Return Type:** `double` (type of value returned, or `void` for no return)
**[3] Method Name:** `calculateSpeed` (descriptive, camelCase, starts with verb)
**[4] Parameter List:** `(double distance, double time)` (inputs to the method)


/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

[ASCII Diagram Description: Method signature anatomy diagram breaking down each component of a method declaration with labels for access modifier, return type, method name, and parameters.]

Method Signature Anatomy:

public  static  double  calculateDistance  (int x1, int y1, int x2, int y2)
  |       |       |            |                      |
  |       |       |            |                      |
  v       v       v            v                      v
[1]     [2]     [3]          [4]                    [5]
Access  Static  Return    Method Name            Parameters
Modifier Keyword Type

[1] Access Modifier: public (accessible from anywhere)
[2] Static Keyword: static (belongs to class, not instance)
[3] Return Type: double (returns a decimal number)
[4] Method Name: calculateDistance (descriptive, verb-based, camelCase)
[5] Parameters: (int x1, int y1, int x2, int y2) - four int inputs

**Caption:** Every method signature has these components. The return type tells what the method gives back, the name describes what it does, and parameters specify what inputs it needs.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Detailed Breakdown

#### Return Type

The **return type** specifies what type of value the method returns:

- `void` - Returns nothing (performs action, doesn't calculate)
- `int` - Returns an integer
- `double` - Returns a decimal number
- `boolean` - Returns true or false
- `String` - Returns text
- Any other type

**Rule:** If return type is NOT `void`, method MUST include `return` statement.

#### Method Name

Method names follow these conventions:

- **camelCase** - Start lowercase, capitalize each subsequent word
- **Descriptive** - Clearly indicates what method does
- **Verb-based** - Methods perform actions or calculations

**Good Examples:**
- `calculateDistance`
- `displayStatus`
- `checkOxygenLevel`
- `findMaximum`
- `isTemperatureSafe`

**Poor Examples:**
- `calc` (too vague)
- `method1` (not descriptive)
- `ProcessData` (should start lowercase)

#### Parameter List

Parameters are inputs to the method:

```java
public void displaySensorReading(String sensorName, double value, String unit)
```

- Each parameter has a **type** and a **name**
- Multiple parameters separated by commas
- Parameters work like variables inside the method
- Empty parentheses `()` mean no parameters

#### Method Body

The code between braces `{ }`:

```java
{
    // Local variables
    double speed = distance / time;

    // Logic
    if (speed > 100) {
        System.out.println("Fast!");
    }

    // Return statement (if not void)
    return speed;
}
```

---

## 4. Void Methods Without Parameters

### When to Use

Use **void methods without parameters** when you want to:
- Encapsulate a repeated action
- Organize code into logical units
- Perform a specific task that doesn't need inputs or outputs

### Syntax

```java
public void methodName() {
    // Code to execute
}
```

### Example: Display Mission Banner

```java
/**
 * Display the mission banner
 * No parameters needed - banner is always the same
 * No return value - just performs an action
 */
public void displayMissionBanner() {
    System.out.println("╔════════════════════════════════╗");
    System.out.println("║   MARS ROVER MISSION CONTROL   ║");
    System.out.println("╚════════════════════════════════╝");
}
```

### Calling the Method

```java
public static void main(String[] args) {
    Exercise01 mission = new Exercise01();

    // Call the method
    mission.displayMissionBanner();

    // Can call it multiple times
    mission.displayMissionBanner();
}
```

### Why This Design?

**Q: Why not just put the println statements in main()?**

**A:** Several reasons:
1. **Reusability** - Can call it multiple times without copying code
2. **Maintenance** - To change the banner, modify ONE method
3. **Organization** - Separates "display banner" from other logic
4. **Clarity** - `displayMissionBanner()` is clearer than three println statements

### Practice Example

```java
/**
 * Display a separator line for formatting
 */
public void displaySeparator() {
    System.out.println("================================================");
}

// Usage:
mission.displaySeparator();
```

Simple, but powerful! Used frequently, defined once.

---

## 5. Void Methods With Parameters

### When to Use

Use **void methods with parameters** when you want to:
- Perform an action that varies based on inputs
- Customize behavior without creating multiple similar methods
- Make methods flexible and reusable

### Syntax

```java
public void methodName(type1 param1, type2 param2) {
    // Use param1 and param2 in code
}
```

### Example: Display Sol Status

```java
/**
 * Display Sol-specific status message
 * Parameters allow customization for each Sol
 *
 * @param solNumber The Sol (Martian day) number
 * @param status The status message to display
 */
public void displaySolStatus(int solNumber, String status) {
    System.out.println("[SOL " + solNumber + "] STATUS: " + status);
}
```

### Calling With Arguments

```java
// Call with different arguments each time
mission.displaySolStatus(172, "COMMUNICATIONS ONLINE");
mission.displaySolStatus(173, "ALL SYSTEMS NOMINAL");
mission.displaySolStatus(174, "DATA TRANSMISSION IN PROGRESS");
```

**Output:**
```
[SOL 172] STATUS: COMMUNICATIONS ONLINE
[SOL 173] STATUS: ALL SYSTEMS NOMINAL
[SOL 174] STATUS: DATA TRANSMISSION IN PROGRESS
```

### Multiple Parameters

Methods can have multiple parameters of different types:

```java
/**
 * Display sensor alert with name, value, and unit
 *
 * @param sensorName Name of sensor (e.g., "Temperature")
 * @param value The numeric reading
 * @param unit The unit of measurement (e.g., "°C")
 */
public void displaySensorAlert(String sensorName, double value, String unit) {
    System.out.println("[ALERT] " + sensorName + ": " + value + " " + unit);
}

// Calling:
mission.displaySensorAlert("Temperature", -42.5, "°C");
mission.displaySensorAlert("Battery", 87.5, "%");
mission.displaySensorAlert("Radiation", 0.23, "mSv/h");
```

**Output:**
```
[ALERT] Temperature: -42.5 °C
[ALERT] Battery: 87.5 %
[ALERT] Radiation: 0.23 mSv/h
```

### Why Use Parameters?

**Without parameters (BAD):**
```java
public void displayTemperatureAlert() {
    System.out.println("[ALERT] Temperature: -42.5 °C");
}

public void displayBatteryAlert() {
    System.out.println("[ALERT] Battery: 87.5 %");
}

public void displayRadiationAlert() {
    System.out.println("[ALERT] Radiation: 0.23 mSv/h");
}
```

Lots of repetitive code!

**With parameters (GOOD):**
```java
public void displaySensorAlert(String sensorName, double value, String unit) {
    System.out.println("[ALERT] " + sensorName + ": " + value + " " + unit);
}
```

ONE method handles ALL sensor types!

### Parameters vs. Arguments

**Important distinction:**

- **Parameters** - Variables in method definition
- **Arguments** - Actual values passed when calling

```java
// "solNumber" and "status" are PARAMETERS
public void displaySolStatus(int solNumber, String status) {
    System.out.println("[SOL " + solNumber + "] STATUS: " + status);
}

// 172 and "ONLINE" are ARGUMENTS
displaySolStatus(172, "ONLINE");
```

---

## 6. Methods with Return Values (No Parameters)

### When to Use

Use **methods with return values** when you want to:
- Calculate a result and make it available to the caller
- Retrieve data without needing input
- Separate calculation from display
- Make results reusable

### Syntax

```java
public returnType methodName() {
    // Calculate result
    return value;
}
```

### Example: Get Current Sol

```java
/**
 * Get the current mission Sol number
 * No parameters needed - returns fixed value
 *
 * @return The current Sol number
 */
public int getCurrentSol() {
    return 172;
}
```

### Calling and Using Return Value

```java
// Store return value in variable
int sol = mission.getCurrentSol();
System.out.println("Current Sol: " + sol);

// Or use directly
System.out.println("Sol: " + mission.getCurrentSol());
```

### Example: Get Average Temperature

```java
/**
 * Calculate and return average temperature
 *
 * @return Average temperature in Celsius
 */
public double getAverageTemperature() {
    // In real scenario, might calculate from sensor array
    return -41.5;
}

// Using it:
double temp = mission.getAverageTemperature();
if (temp < -40.0) {
    System.out.println("Very cold!");
}
```

### Why Return Instead of Print?

**Returning is more flexible:**

```java
// Return value (FLEXIBLE):
public double getAverageTemperature() {
    return -41.5;
}

// Can be used in many ways:
double temp = getAverageTemperature();

// Display it
System.out.println("Temperature: " + temp);

// Use in calculations
double tempFahrenheit = temp * 9/5 + 32;

// Use in conditionals
if (temp < -40) { ... }

// Store for later
double[] temperatures = new double[10];
temperatures[0] = temp;
```

**Printing is limited:**

```java
// Print value (LIMITED):
public void getAverageTemperature() {
    System.out.println(-41.5);
}

// Can only display - can't use result elsewhere!
getAverageTemperature();  // Prints, but can't capture the value
```

**Rule:** If a method calculates something, it should **return** the value, not print it.

### Return Statement Required

**Important:** If method has a return type (not void), it MUST have a return statement.

```java
// WRONG - compiler error:
public double calculateSpeed(double distance, double time) {
    double speed = distance / time;
    // Missing return!
}

// CORRECT:
public double calculateSpeed(double distance, double time) {
    double speed = distance / time;
    return speed;
}
```

---

## 7. Methods with Parameters and Return Values

### When to Use

This is the **most versatile** method type. Use when you want to:
- Process input values
- Calculate a result
- Return the computed result to the caller

### Syntax

```java
public returnType methodName(type1 param1, type2 param2) {
    // Process parameters
    // Calculate result
    return result;
}
```

### Example: Calculate Distance

```java
/**
 * Calculate distance traveled based on odometer readings
 *
 * @param startOdometer Starting odometer reading in meters
 * @param endOdometer Ending odometer reading in meters
 * @return Distance traveled in meters
 */
public double calculateDistance(double startOdometer, double endOdometer) {
    return endOdometer - startOdometer;
}

// Usage:
double distance = mission.calculateDistance(123456.78, 123856.45);
System.out.println("Distance: " + distance + " meters");
```

### Example: Calculate Speed

```java
/**
 * Calculate average speed
 *
 * @param distance Distance traveled in meters
 * @param timeHours Time elapsed in hours
 * @return Average speed in meters per hour
 */
public double calculateSpeed(double distance, double timeHours) {
    return distance / timeHours;
}

// Usage:
double distance = calculateDistance(123456.78, 123856.45);
double speed = calculateSpeed(distance, 5.5);
System.out.println("Speed: " + speed + " m/h");
```

### Example: Check Temperature Safety

```java
/**
 * Check if temperature is within safe range
 *
 * @param tempCelsius Temperature in Celsius
 * @return true if safe, false otherwise
 */
public boolean isTemperatureSafe(double tempCelsius) {
    return (tempCelsius >= -50.0 && tempCelsius <= 0.0);
}

// Usage:
double temp = -42.5;
boolean safe = isTemperatureSafe(temp);

if (safe) {
    System.out.println("Temperature is safe");
} else {
    System.out.println("Temperature out of range!");
}
```

### Why This Design Is Powerful

**Flexibility through composition:**

```java
// Combine methods to solve complex problems:
double start = getStartingOdometer();        // Method 1
double end = getEndingOdometer();            // Method 2
double distance = calculateDistance(start, end);  // Method 3
double speed = calculateSpeed(distance, 5.5);     // Method 4
double km = convertMetersToKilometers(distance);  // Method 5

// Each method:
// - Has one clear job
// - Can be tested independently
// - Can be reused in different contexts
// - Returns a value for further use
```

This is **method composition** - building complex functionality from simple, reusable methods!

---

## 8. Local Variables and Scope

### What Are Local Variables?

**Local variables** are variables declared inside a method. They:
- Only exist while the method is executing
- Are not accessible outside the method
- Are independent in each method

### Scope Definition

**Scope** is the region of code where a variable can be accessed.

### Visual Example: Scope Boundaries

```java
public void methodA() {
    int x = 10;  // x is LOCAL to methodA
    System.out.println(x);  // OK - x is in scope
}

public void methodB() {
    System.out.println(x);  // ERROR - x not in scope!
    // x only exists inside methodA
}
```

### Scope Visualization

```
┌─────────────────────────────────────┐
│ Class: Exercise02                   │
│                                     │
│  ┌──────────────────────────────┐  │
│  │ Method: methodA()            │  │
│  │                              │  │
│  │  int x = 10;  ← Scope of x  │  │
│  │  System.out.println(x);      │  │
│  │                              │  │
│  └──────────────────────────────┘  │
│                                     │
│  ┌──────────────────────────────┐  │
│  │ Method: methodB()            │  │
│  │                              │  │
│  │  // x is NOT in scope here   │  │
│  │                              │  │
│  └──────────────────────────────┘  │
│                                     │
└─────────────────────────────────────┘
```


/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

[ASCII Diagram Description: Scope visualization showing variables visible in method scope versus class scope, using boxes to indicate scope boundaries and marking variables as accessible or inaccessible.]

Scope Visualization:

+---------------------------------------------------------------+
| Class: MissionControl                                         |
|                                                               |
|  +---------------------------+  +--------------------------+  |
|  | Method: calculateSpeed()  |  | Method: displayReport()  |  |
|  |                           |  |                          |  |
|  | double distance = 100.0;  |  | // distance NOT visible  |  |
|  | double time = 5.0;        |  | // time NOT visible      |  |
|  | double speed = dist/time; |  | // speed NOT visible     |  |
|  |                           |  |                          |  |
|  | [LOCAL SCOPE]             |  | [DIFFERENT SCOPE]        |  |
|  | Variables exist HERE only |  | Cannot access other      |  |
|  |                           |  | method's variables       |  |
|  +---------------------------+  +--------------------------+  |
|                                                               |
+---------------------------------------------------------------+

**Caption:** Variables declared inside a method (local variables) only exist within that method's scope. Other methods cannot see or access them. Use parameters to pass data IN and return values to pass data OUT.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Parameters Are Also Local

Parameters are local variables too:

```java
public double calculateSpeed(double distance, double time) {
    // distance and time are LOCAL to this method
    // They don't exist outside this method
    double speed = distance / time;  // speed is also local
    return speed;
}

public void displayResults() {
    System.out.println(distance);  // ERROR - distance not in scope
    System.out.println(speed);     // ERROR - speed not in scope
}
```

### How to Share Data Between Methods

**Option 1: Parameters**
```java
public void methodA() {
    double result = 42.0;
    methodB(result);  // Pass via parameter
}

public void methodB(double value) {
    System.out.println(value);  // value is now a parameter, in scope
}
```

**Option 2: Return Values**
```java
public double methodA() {
    double result = 42.0;
    return result;  // Return the value
}

public void methodB() {
    double value = methodA();  // Capture return value
    System.out.println(value);
}
```

### Variable Lifetime

Local variables exist only during method execution:

```java
public void processData() {
    int count = 0;  // Created when method called

    for (int i = 0; i < 10; i++) {
        count++;
    }

    System.out.println(count);
    // count destroyed when method returns
}
```

Each time you call the method, variables are created fresh!

---

## 9. Parameter Passing (Pass-by-Value)

### What Is Pass-by-Value?

In Java, **parameters are copies** of the original values. Changes to parameters inside a method do NOT affect the original variables.


/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

[ASCII Diagram Description: Parameter passing visualization showing the distinction between arguments and parameters, demonstrating value copying for primitive types with before/during/after states.]

Parameter Passing (Pass-by-Value) for Primitives:

BEFORE METHOD CALL:
+-----------------+
| Calling Method  |
| int x = 5;      |    Actual Parameter (argument)
+-----------------+

METHOD CALL: doubleValue(x)
        |
        | Value COPIED
        v

DURING METHOD EXECUTION:
+-----------------+          +--------------------+
| Calling Method  |          | doubleValue Method |
| int x = 5;      |   -->    | int number = 5;    |  Formal Parameter
| (UNCHANGED)     |          | number = number*2; |  (receives copy)
+-----------------+          | number = 10;       |
                             +--------------------+
    Original                      Local Copy

AFTER METHOD RETURNS:
+-----------------+
| Calling Method  |
| int x = 5;      |    Original UNCHANGED!
+-----------------+    (Copy was modified, not original)

**Caption:** Java passes primitive parameters by value, meaning methods receive a COPY of the original value. Changes to the parameter inside the method do NOT affect the original variable. To modify a value, return the new value and assign it back.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Visual Example

```java
public void doubleValue(int number) {
    number = number * 2;  // Changes LOCAL copy only
    System.out.println("Inside method: " + number);
}

// Calling code:
int x = 5;
doubleValue(x);
System.out.println("After method: " + x);
```

**Output:**
```
Inside method: 10
After method: 5      ← Original x unchanged!
```

### What Happened?

```
Before call:
┌─────────────┐
│ x = 5       │  (Original variable)
└─────────────┘

Method call: doubleValue(x)

During method execution:
┌─────────────┐          ┌─────────────┐
│ x = 5       │          │ number = 5  │  (Copy created)
└─────────────┘          └─────────────┘
  Original                  Parameter (local copy)

Inside method: number = number * 2

┌─────────────┐          ┌─────────────┐
│ x = 5       │          │ number = 10 │  (Copy modified)
└─────────────┘          └─────────────┘
  Original unchanged       Local copy changed

After method returns:
┌─────────────┐
│ x = 5       │  (Original still 5)
└─────────────┘
  Local copy destroyed
```

### How to Get Modified Value Back

**Use return values:**

```java
public int doubleValue(int number) {
    number = number * 2;
    return number;  // Return modified value
}

// Calling code:
int x = 5;
x = doubleValue(x);  // Assign return value back to x
System.out.println("After method: " + x);  // Now 10!
```

### Why Pass-by-Value Is Good

**Prevents accidental modifications:**
```java
public void processData(int count) {
    count = 0;  // Modifies local copy only
    // Original count unchanged - safe!
}
```

If changing parameters affected originals, debugging would be a nightmare!

### Important Note: Objects Behave Differently

Pass-by-value applies to **primitives** (int, double, boolean, etc.). Objects and arrays behave differently - we'll cover that in Lesson 9 (Object-Oriented Programming).

For now, remember: **Primitive parameters are copies.**

---

## 10. Return vs Print (When to Use Each)

### The Golden Rule

**"Calculate = return, Display = print"**

- Methods that **calculate** should **return** values
- Methods that **display** should **print** values


/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

[ASCII Diagram Description: Return value flow diagram showing a value being calculated in a method, the return statement, value flowing back to caller, and caller receiving and using the value with directional arrows.]

Return Value Flow:

STEP 1: Method is called
+------------------+          +------------------------+
| main()           |          | calculateSpeed()       |
|                  |  Call    |                        |
| double speed =   | -------> | double dist = 100.0;   |
| calculateSpeed() |          | double time = 5.0;     |
+------------------+          |                        |
                              | STEP 2: Calculate      |
                              | double result =        |
                              |    dist / time;        |
                              |    // result = 20.0    |
                              +------------------------+

STEP 3: Return statement sends value back
+------------------+          +------------------------+
| main()           |  Return  | calculateSpeed()       |
|                  | <------- |                        |
| double speed =   |   20.0   | return result;         |
| calculateSpeed() |          | // Sends 20.0 back     |
+------------------+          +------------------------+

STEP 4: Caller uses the returned value
+---------------------------+
| main()                    |
| double speed = 20.0;      |  Value received!
| // Now can use speed:     |
| System.out.println(speed);|  Display it
| if (speed > 15) { ... }   |  Use in decision
| double fast = speed * 2;  |  Use in calculation
+---------------------------+

**Caption:** Return values flow from the method back to the caller. The caller can then use the value in multiple ways: store it, display it, use it in calculations, or make decisions based on it. This flexibility is why returning is better than printing for calculation methods.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Why This Matters

**Returning values is flexible:**

```java
public double calculateSpeed(double distance, double time) {
    return distance / time;  // Return for flexibility
}

// Caller can:
// 1. Display it
System.out.println("Speed: " + calculateSpeed(100, 5));

// 2. Store it
double speed = calculateSpeed(100, 5);

// 3. Use in calculations
double doubleSpeed = calculateSpeed(100, 5) * 2;

// 4. Use in conditionals
if (calculateSpeed(100, 5) > 20) { ... }
```

**Printing values is limited:**

```java
public void calculateSpeed(double distance, double time) {
    System.out.println(distance / time);  // Just prints
}

// Caller can only:
calculateSpeed(100, 5);  // Prints, but can't capture value!

// Can't store it
double speed = calculateSpeed(100, 5);  // ERROR - void method

// Can't use in calculations
double doubleSpeed = calculateSpeed(100, 5) * 2;  // ERROR

// Can't use in conditionals
if (calculateSpeed(100, 5) > 20) { ... }  // ERROR
```

### Separation of Concerns

**Good design separates calculation from presentation:**

```java
// CALCULATION method - returns value
public double calculateSpeed(double distance, double time) {
    return distance / time;
}

// DISPLAY method - prints formatted output
public void displaySpeed(double speed) {
    System.out.println("Speed: " + String.format("%.2f", speed) + " m/h");
}

// Using both:
double speed = calculateSpeed(100, 5);  // Calculate
displaySpeed(speed);                    // Display

// Or combine:
displaySpeed(calculateSpeed(100, 5));
```

### Common Mistake: Printing Instead of Returning

**Wrong:**
```java
public double calculateAverage(double[] data) {
    double sum = 0;
    for (double value : data) {
        sum += value;
    }
    double avg = sum / data.length;
    System.out.println(avg);  // WRONG - should return!
    // Missing return statement
}
```

**Correct:**
```java
public double calculateAverage(double[] data) {
    double sum = 0;
    for (double value : data) {
        sum += value;
    }
    return sum / data.length;  // Return for flexibility
}

// Caller decides how to use result:
double avg = calculateAverage(temperatures);
System.out.println("Average: " + avg);  // Now we print it
```

### When to Use Void (Print)

Use **void** methods when the primary purpose is **display or action**:

```java
// Display methods - void is appropriate
public void displayMissionBanner() {
    System.out.println("=== MARS MISSION ===");
}

public void displaySystemStatus(String system, boolean safe) {
    if (safe) {
        System.out.println("[" + system + "] SAFE");
    } else {
        System.out.println("[" + system + "] UNSAFE");
    }
}
```

### When to Return Values

Use **return values** when the method **calculates or retrieves** something:

```java
// Calculation methods - return value
public double calculateDistance(double start, double end) {
    return end - start;
}

public int countAboveThreshold(double[] data, double threshold) {
    int count = 0;
    for (double value : data) {
        if (value > threshold) count++;
    }
    return count;
}

public boolean isSystemSafe(double value, double min, double max) {
    return (value >= min && value <= max);
}
```

### Decision Tree

```
Is the method calculating/retrieving a value?
├─ YES → Return the value (not void)
│         Example: calculateSpeed, findMaximum, isTemperatureSafe
│
└─ NO → Is it primarily displaying/performing an action?
          └─ YES → Use void (don't return)
                    Example: displayStatus, printReport
```

---

## 11. Method Composition (Methods Calling Methods)

### What Is Method Composition?

**Method composition** is when methods call other methods to accomplish complex tasks. This is the heart of modular programming!


/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

[ASCII Diagram Description: Method call stack diagram showing main() calling calculateDistance() with parameters, the method executing, return value flowing back, and main() continuing with the result using vertical stack visualization.]

Method Call Stack Visualization:

EXECUTION TIMELINE (top to bottom):

1. main() starts
+--------------------------------+
| main()                         |
| {                              |
|   double start = 123456.78;    |
|   double end = 123856.45;      |
|                                |
|   // Call calculateDistance    |
+--------------------------------+
         |
         | CALL with arguments (start, end)
         v

2. calculateDistance() executes
+--------------------------------+
| calculateDistance()            |
| Parameters received:           |
|   double startOdometer=123456.78|
|   double endOdometer=123856.45  |
| {                              |
|   double distance =            |
|     endOdometer - startOdometer|
|   // distance = 399.67         |
|                                |
|   return 399.67;  <-- RETURN   |
| }                              |
+--------------------------------+
         |
         | RETURN 399.67
         v

3. main() receives result and continues
+--------------------------------+
| main()                         |
| {                              |
|   double start = 123456.78;    |
|   double end = 123856.45;      |
|   double distance = 399.67;    | <-- Result stored
|                                |
|   // Use distance value:       |
|   System.out.println(distance);|
| }                              |
+--------------------------------+

**Caption:** Methods create a call stack. When main() calls calculateDistance(), execution transfers to that method. Parameters receive copies of argument values. The method executes, calculates the result, and returns it. Execution returns to main(), which continues with the returned value.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Simple Example

```java
public void generateMissionReport() {
    displayMissionBanner();    // Call method 1
    displaySeparator();        // Call method 2
    displaySystemStatus();     // Call method 3
    displaySeparator();        // Call method 4
}
```

One method coordinates others!

### Integration Example

```java
public void generateDistanceReport() {
    // Step 1: Get data (calling methods)
    double start = getStartingOdometer();
    double end = getEndingOdometer();

    // Step 2: Calculate (calling methods with parameters)
    double distance = calculateDistance(start, end);
    double speed = calculateSpeed(distance, 5.5);
    double km = convertMetersToKilometers(distance);

    // Step 3: Display results
    System.out.println("Distance: " + distance + " m");
    System.out.println("Distance: " + km + " km");
    System.out.println("Speed: " + speed + " m/h");
}
```

### Benefits of Composition

**1. Breaks Complex Tasks Into Manageable Pieces**

Instead of one 100-line method, have 10 methods of 10 lines each. Much easier to understand!

**2. Reusability**

```java
// These methods can be used individually OR in composition:
double distance = calculateDistance(start, end);  // Use alone

// Or in report:
public void generateReport() {
    double distance = calculateDistance(start, end);  // Use in composition
    ...
}
```

**3. Testability**

Test each method independently:
```java
// Test calculateDistance separately
double result = calculateDistance(100, 150);
assert result == 50;

// Test calculateSpeed separately
double speed = calculateSpeed(50, 2.5);
assert speed == 20;

// Then test composition
generateReport();  // Confident each piece works!
```

**4. Maintainability**

Change one method without breaking others:
```java
// Change distance calculation
public double calculateDistance(double start, double end) {
    // New formula or validation
    return end - start;
}

// generateReport() still works - it calls the updated method!
```

### "One Method, One Job" Principle

Each method should have **one clear responsibility:**

**Bad - One method doing everything:**
```java
public void processEverything() {
    // Check oxygen
    double oxygen = 21.2;
    boolean oxygenSafe = (oxygen >= 19.5 && oxygen <= 23.5);

    // Check temperature
    double temp = 22.5;
    boolean tempSafe = (temp >= 18.0 && temp <= 27.0);

    // Check pressure
    double pressure = 98.7;
    boolean pressureSafe = (pressure >= 95.0 && pressure <= 105.0);

    // Calculate health
    int health = 0;
    if (oxygenSafe) health += 25;
    if (tempSafe) health += 25;
    if (pressureSafe) health += 25;

    // Display everything
    System.out.println("Oxygen: " + (oxygenSafe ? "SAFE" : "UNSAFE"));
    System.out.println("Temperature: " + (tempSafe ? "SAFE" : "UNSAFE"));
    System.out.println("Pressure: " + (pressureSafe ? "SAFE" : "UNSAFE"));
    System.out.println("Health: " + health);
}
```

**Good - Multiple focused methods:**
```java
public boolean checkOxygenLevel(double oxygenPercent) {
    return (oxygenPercent >= 19.5 && oxygenPercent <= 23.5);
}

public boolean checkTemperature(double tempCelsius) {
    return (tempCelsius >= 18.0 && tempCelsius <= 27.0);
}

public boolean checkPressure(double pressureKPa) {
    return (pressureKPa >= 95.0 && pressureKPa <= 105.0);
}

public int calculateSystemHealth(boolean oxygen, boolean temp, boolean pressure) {
    int health = 0;
    if (oxygen) health += 25;
    if (temp) health += 25;
    if (pressure) health += 25;
    return health;
}

public void displaySystemStatus(String system, boolean safe) {
    System.out.println(system + ": " + (safe ? "SAFE" : "UNSAFE"));
}

public void generateLifeSupportReport() {
    // Coordinate all checks
    boolean oxygenSafe = checkOxygenLevel(21.2);
    boolean tempSafe = checkTemperature(22.5);
    boolean pressureSafe = checkPressure(98.7);

    int health = calculateSystemHealth(oxygenSafe, tempSafe, pressureSafe);

    displaySystemStatus("Oxygen", oxygenSafe);
    displaySystemStatus("Temperature", tempSafe);
    displaySystemStatus("Pressure", pressureSafe);
    System.out.println("Health: " + health);
}
```

Much clearer! Each method has one job, and the coordinator method orchestrates them.

---

## 12. Helper Methods and Modular Design

### What Are Helper Methods?

**Helper methods** are methods that assist other methods by handling specific subtasks. They're the "behind the scenes" workers that make the main coordinator method's job easier.

### Coordinator vs. Helper Pattern

**Coordinator Method:**
- Orchestrates the overall workflow
- Calls helper methods in sequence
- Combines results
- Often void (displays final result)

**Helper Methods:**
- Handle specific subtasks
- Often return values (for coordinator to use)
- Focused responsibility
- Reusable

### Example: Life Support Analysis

```java
// COORDINATOR METHOD
public void generateLifeSupportReport() {
    // 1. Check each subsystem (calling helpers)
    boolean oxygenSafe = checkOxygenLevel(21.2);
    boolean tempSafe = checkTemperature(22.5);
    boolean pressureSafe = checkPressure(98.7);
    boolean co2Safe = checkCO2Level(4200);

    // 2. Calculate overall health (calling helper)
    int health = calculateSystemHealth(oxygenSafe, tempSafe, pressureSafe, co2Safe);

    // 3. Display each system (calling helper)
    displaySystemStatus("Oxygen", oxygenSafe);
    displaySystemStatus("Temperature", tempSafe);
    displaySystemStatus("Pressure", pressureSafe);
    displaySystemStatus("CO2", co2Safe);

    // 4. Display overall status
    System.out.println("System Health: " + health + "/100");
}

// HELPER METHOD 1
public boolean checkOxygenLevel(double oxygenPercent) {
    return (oxygenPercent >= 19.5 && oxygenPercent <= 23.5);
}

// HELPER METHOD 2
public int calculateSystemHealth(boolean o, boolean t, boolean p, boolean c) {
    int count = 0;
    if (o) count++;
    if (t) count++;
    if (p) count++;
    if (c) count++;
    return count * 25;
}

// HELPER METHOD 3
public void displaySystemStatus(String systemName, boolean isSafe) {
    System.out.println("[" + systemName + "] " + (isSafe ? "SAFE" : "UNSAFE"));
}
```

### Benefits of Modular Design

**1. Easier to Understand**
- Read coordinator method to understand overall flow
- Read individual helpers to understand specific logic
- Clear separation of concerns

**2. Easier to Test**
- Test each helper method independently
- Verify checkOxygenLevel(21.2) returns true
- Verify calculateSystemHealth(true, true, false, true) returns 75
- Then test coordinator knowing helpers work

**3. Easier to Reuse**
- Helper methods can be called from different coordinators
- `displaySystemStatus()` works for any system type
- `calculateSystemHealth()` can be called alone or in composition

**4. Easier to Maintain**
- Change oxygen threshold: modify ONE method (checkOxygenLevel)
- Add new system: add new helper, update coordinator
- Bug in CO2 check: fix ONE method, others unaffected

**5. Easier to Extend**
- Want to add humidity monitoring?
  - Add `checkHumidity()` helper
  - Update `calculateSystemHealth()` to include it
  - Call in `generateLifeSupportReport()`
- Most code remains unchanged!

### Top-Down Design Process

When facing a complex problem:

1. **Identify the main task** (coordinator)
2. **Break into subtasks** (helpers)
3. **Implement each subtask** as a separate method
4. **Coordinator calls helpers** in appropriate order
5. **Test each piece** independently
6. **Test complete system** (coordinator)

**Example: Mission Data Analysis**

1. Main task: Analyze temperature, radiation, pressure data
2. Subtasks:
   - Calculate average (helper)
   - Find minimum (helper)
   - Find maximum (helper)
   - Count above threshold (helper)
   - Display statistics (helper)
3. Implement each helper
4. Coordinator calls helpers for each data type
5. Test each helper with sample data
6. Test coordinator with complete dataset

### Visibility Note

For now, all methods are `public`. In Lesson 9 (Object-Oriented Programming), you'll learn about `private` helper methods that can only be called from within the same class. This further encapsulates implementation details!

---

## 13. Integration with Previous Lessons

Methods are not standalone - they integrate with everything you've learned!

### Integration with Lesson 1: Variables and Data Types

**Local Variables in Methods:**
```java
public double calculateSpeed(double distance, double time) {
    double speed = distance / time;  // Local variable
    return speed;
}
```

**Parameters Are Typed Variables:**
```java
public void displayStatus(int sol, String status) {
    // sol is int, status is String
    System.out.println("[SOL " + sol + "] " + status);
}
```

**Return Types Match Variable Types:**
```java
public double getTemperature() {
    return -41.5;  // double return value
}

double temp = getTemperature();  // Store in double variable
```

### Integration with Lesson 2: Conditionals

**Conditionals Inside Methods:**
```java
public boolean isTemperatureSafe(double tempCelsius) {
    if (tempCelsius >= -50.0 && tempCelsius <= 0.0) {
        return true;
    } else {
        return false;
    }

    // Or more concisely:
    // return (tempCelsius >= -50.0 && tempCelsius <= 0.0);
}
```

**Boolean Return Values for Decisions:**
```java
public boolean checkOxygenLevel(double oxygenPercent) {
    return (oxygenPercent >= 19.5 && oxygenPercent <= 23.5);
}

// Using in conditional:
if (checkOxygenLevel(21.2)) {
    System.out.println("Oxygen level safe");
} else {
    System.out.println("Oxygen level UNSAFE!");
}
```

**Multi-Path Logic in Methods:**
```java
public String determineStatus(int healthScore) {
    if (healthScore >= 90) {
        return "EXCELLENT";
    } else if (healthScore >= 75) {
        return "GOOD";
    } else if (healthScore >= 50) {
        return "FAIR";
    } else {
        return "CRITICAL";
    }
}
```

### Integration with Lesson 3: Loops

**Loops Inside Methods:**
```java
public double calculateAverage(double[] data) {
    double sum = 0.0;

    for (double value : data) {  // Enhanced for-each loop
        sum += value;
    }

    return sum / data.length;
}
```

**Accumulator Pattern in Methods:**
```java
public int countAboveThreshold(double[] data, double threshold) {
    int count = 0;  // Accumulator

    for (double value : data) {
        if (value > threshold) {
            count++;  // Accumulate
        }
    }

    return count;
}
```

**Standard For Loop in Methods:**
```java
public double findMaximum(double[] data) {
    double max = data[0];

    for (int i = 1; i < data.length; i++) {
        if (data[i] > max) {
            max = data[i];
        }
    }

    return max;
}
```

### Integration with Lesson 4: Arrays

**Arrays as Method Parameters:**
```java
public double calculateAverage(double[] data) {
    // data is an array parameter
    // Can access data.length
    // Can iterate through elements
    double sum = 0.0;
    for (double value : data) {
        sum += value;
    }
    return sum / data.length;
}

// Calling:
double[] temperatures = {-42.5, -38.9, -45.1};
double avg = calculateAverage(temperatures);
```

**Processing Array Elements:**
```java
public int countInRange(double[] data, double min, double max) {
    int count = 0;

    for (double value : data) {  // Array traversal
        if (value >= min && value <= max) {  // Conditional check
            count++;
        }
    }

    return count;
}
```

**Array Processing Patterns:**
```java
// Find minimum
public double findMinimum(double[] data) {
    double min = data[0];
    for (int i = 1; i < data.length; i++) {
        if (data[i] < min) {
            min = data[i];
        }
    }
    return min;
}

// Find maximum
public double findMaximum(double[] data) {
    double max = data[0];
    for (int i = 1; i < data.length; i++) {
        if (data[i] > max) {
            max = data[i];
        }
    }
    return max;
}
```

### Full Integration Example

This example combines ALL lessons (1-5):

```java
/**
 * Analyze temperature data and determine status
 *
 * INTEGRATION:
 * - Lesson 1 (Variables): Local variables, types
 * - Lesson 2 (Conditionals): Safety checks, decisions
 * - Lesson 3 (Loops): Array traversal, accumulation
 * - Lesson 4 (Arrays): Array parameter, processing
 * - Lesson 5 (Methods): Modular organization
 */
public void analyzeTemperatureData(double[] temperatures) {
    // Lesson 1: Variables with appropriate types
    double sum = 0.0;
    double min = temperatures[0];
    double max = temperatures[0];
    int dangerousCount = 0;

    // Lesson 3: Loop to process data
    // Lesson 4: Array traversal
    for (double temp : temperatures) {
        // Lesson 3: Accumulator pattern
        sum += temp;

        // Lesson 2: Conditional comparisons
        if (temp < min) {
            min = temp;
        }
        if (temp > max) {
            max = temp;
        }

        // Lesson 2: Conditional counting
        if (temp < -45.0 || temp > 0.0) {
            dangerousCount++;
        }
    }

    // Lesson 1: Calculate average
    double average = sum / temperatures.length;

    // Display results (Lesson 5: void method displays)
    System.out.println("Temperature Analysis:");
    System.out.println("  Minimum: " + min + " °C");
    System.out.println("  Maximum: " + max + " °C");
    System.out.println("  Average: " + String.format("%.1f", average) + " °C");
    System.out.println("  Dangerous readings: " + dangerousCount);

    // Lesson 2: Decision based on analysis
    if (dangerousCount > 0) {
        System.out.println("  STATUS: CAUTION - Extreme temperatures detected");
    } else {
        System.out.println("  STATUS: All temperatures within safe range");
    }
}
```

This one method demonstrates mastery of all five lessons!

---

## 14. 7 Common Method Pitfalls

Understanding common mistakes helps you avoid them. Here are the 7 most common method pitfalls with prevention strategies.

### Pitfall 1: Forgetting Return Statement in Non-Void Methods

**What It Is:**
Method has a return type but no return statement.

**Why It Happens:**
Students focus on the calculation but forget to return the result.

**Example (Wrong):**
```java
public double calculateSpeed(double distance, double time) {
    double speed = distance / time;
    // Missing return statement!
}
```

**Compiler Error:**
```
error: missing return statement
}
^
```

**How to Fix It:**
1. Check the return type in the method signature
2. If it's NOT `void`, you MUST have a return statement
3. Return statement must return a value matching the return type
4. Every execution path must reach a return statement

**Example (Correct):**
```java
public double calculateSpeed(double distance, double time) {
    double speed = distance / time;
    return speed;  // Must return a value!
}

// Or more concisely:
public double calculateSpeed(double distance, double time) {
    return distance / time;
}
```

**Prevention Tips:**
- If return type isn't void, immediately write `return ...;` as placeholder
- Compiler catches this error - read error messages carefully
- Think: "What value should this method give back?"
- Test each method as you write it

**Reflection Question:**
Why does Java require a return statement for non-void methods? (Answer: The method promises to return a value - the caller depends on it!)

---

### Pitfall 2: Mismatched Parameter Types

**What It Is:**
Calling a method with arguments of the wrong type.

**Why It Happens:**
Not paying attention to the method signature, or confusing similar types (int vs. double, String vs. char).

**Example (Wrong):**
```java
// Method signature expects int and String:
public void displaySolStatus(int solNumber, String status) {
    System.out.println("[SOL " + solNumber + "] " + status);
}

// Wrong: passing String instead of int!
displaySolStatus("172", "ONLINE");  // ERROR

// Wrong: wrong order!
displaySolStatus("ONLINE", 172);  // ERROR
```

**Compiler Error:**
```
error: incompatible types: String cannot be converted to int
displaySolStatus("172", "ONLINE");
                 ^
```

**How to Fix It:**
1. Check method signature for parameter types
2. Match argument types exactly
3. Match argument order exactly
4. Use type conversion if needed (e.g., parse String to int)

**Example (Correct):**
```java
// Correct: int and String
displaySolStatus(172, "ONLINE");

// If you have String "172", convert it:
String solString = "172";
int solNumber = Integer.parseInt(solString);
displaySolStatus(solNumber, "ONLINE");
```

**Prevention Tips:**
- Always check method signature before calling
- Use BlueJ parameter dialog - it shows expected types
- Compiler error messages are helpful - read them!
- Be aware of similar types: int vs. double, String vs. char

**Reflection Question:**
Why is Java strict about parameter types? (Answer: Type safety prevents bugs - ensures method gets data it can handle correctly!)

---

### Pitfall 3: Ignoring Return Values

**What It Is:**
Calling a method that returns a value but not capturing or using the result.

**Why It Happens:**
Not understanding that the returned value needs to be stored or used.

**Example (Wrong):**
```java
public double calculateAverage(double[] data) {
    double sum = 0.0;
    for (double value : data) {
        sum += value;
    }
    return sum / data.length;
}

// Wrong: result is calculated but immediately lost!
calculateAverage(temperatures);

// Wrong: can't use result later
System.out.println("Average was: " + ???);  // We lost it!
```

**How to Fix It:**
1. Store return value in a variable
2. Or use return value directly in expression

**Example (Correct):**
```java
// Correct: store result
double avg = calculateAverage(temperatures);
System.out.println("Average: " + avg);

// Correct: use directly
System.out.println("Average: " + calculateAverage(temperatures));

// Correct: use in calculation
double totalDeviation = Math.abs(temperature - calculateAverage(temperatures));
```

**Prevention Tips:**
- If method returns a value, there's a reason - use it!
- Think: "What am I supposed to do with this result?"
- BlueJ shows return values in dialogs - pay attention
- Methods that calculate should return values

**Reflection Question:**
What's the point of a calculation method if you don't use the result? (Answer: None! Always capture return values.)

---

### Pitfall 4: Printing vs. Returning Confusion

**What It Is:**
Printing a value inside a method instead of returning it, or vice versa.

**Why It Happens:**
Not understanding the distinction between "calculate" (return) and "display" (print).

**Example (Wrong):**
```java
// Wrong: Should return, not print
public double calculateSpeed(double distance, double time) {
    double speed = distance / time;
    System.out.println(speed);  // Prints instead of returning
    // Missing return statement!
}

// Can't use result:
double speed = calculateSpeed(100, 5);  // ERROR - void method
if (calculateSpeed(100, 5) > 20) { ... }  // ERROR
```

**How to Fix It:**
1. **Calculation methods should RETURN values**
2. **Display methods should PRINT values**
3. Separate calculation from presentation

**Example (Correct):**
```java
// Correct: Calculation method returns value
public double calculateSpeed(double distance, double time) {
    return distance / time;  // Return for flexibility
}

// Correct: Display method prints formatted output
public void displaySpeed(double speed) {
    System.out.println("Speed: " + String.format("%.2f", speed) + " m/h");
}

// Using both:
double speed = calculateSpeed(100, 5);  // Calculate
displaySpeed(speed);                    // Display

// Or combine:
displaySpeed(calculateSpeed(100, 5));
```

**Mnemonic:**
**"Calculate = return, Display = print"**

**Why Returning Is Better for Calculations:**
```java
// Return value can be:
double speed = calculateSpeed(100, 5);

// 1. Stored
double mySpeed = speed;

// 2. Displayed (caller decides format)
System.out.println("Speed: " + speed);

// 3. Used in calculations
double doubleSpeed = speed * 2;

// 4. Used in conditionals
if (speed > 20) { ... }

// 5. Passed to other methods
analyzeSpeed(speed);
```

**Prevention Tips:**
- Ask: "Is this method calculating or displaying?"
- Calculation → return
- Display → print (void)
- Keep them separate!
- Read method names: "calculate" suggests return, "display" suggests print

**Reflection Question:**
Why is returning more flexible than printing for calculation methods? (Answer: Caller can use result many ways - print, store, calculate, decide. Printing limits use to display only.)

---

### Pitfall 5: Variable Scope Errors

**What It Is:**
Trying to access local variables outside their scope (outside the method where declared).

**Why It Happens:**
Not understanding that local variables only exist inside their method.

**Example (Wrong):**
```java
public void methodA() {
    double result = calculateSomething();
    // result only exists inside methodA
}

public void methodB() {
    System.out.println(result);  // ERROR: cannot find symbol 'result'
    // result is not in scope here!
}
```

**Compiler Error:**
```
error: cannot find symbol
    System.out.println(result);
                       ^
  symbol:   variable result
  location: class Exercise02
```

**How to Fix It:**
**Option 1: Pass via parameter**
```java
public void methodA() {
    double result = calculateSomething();
    methodB(result);  // Pass as argument
}

public void methodB(double value) {  // Receive as parameter
    System.out.println(value);  // Now in scope
}
```

**Option 2: Return and capture**
```java
public double methodA() {
    double result = calculateSomething();
    return result;  // Return the value
}

public void methodB() {
    double value = methodA();  // Capture return value
    System.out.println(value);
}
```

**Visual Scope Diagram:**
```
┌─────────────────────────────────────┐
│ Method: methodA()                   │
│  ┌───────────────────────────────┐  │
│  │ double result = 42.0;         │  │
│  │ ← result exists HERE          │  │
│  └───────────────────────────────┘  │
└─────────────────────────────────────┘

┌─────────────────────────────────────┐
│ Method: methodB()                   │
│  ┌───────────────────────────────┐  │
│  │ System.out.println(result);   │  │
│  │ ← result does NOT exist here! │  │
│  └───────────────────────────────┘  │
└─────────────────────────────────────┘
```

**Prevention Tips:**
- Local variables only exist in their method
- Use parameters to pass data INTO methods
- Use return values to pass data OUT OF methods
- Compiler error "cannot find symbol" usually means scope issue
- Visual diagrams help - draw scope boundaries

**Reflection Question:**
Why does Java enforce local variable scope? (Answer: Encapsulation - methods are independent units. Prevents unintended interactions between methods.)

---

### Pitfall 6: Pass-By-Value Misunderstanding

**What It Is:**
Expecting parameter changes inside a method to affect the original variable.

**Why It Happens:**
Not understanding that primitive parameters are copies.

**Example (Wrong Understanding):**
```java
public void doubleValue(int number) {
    number = number * 2;  // Changes LOCAL copy only
    System.out.println("Inside method: " + number);
}

// Calling code:
int x = 5;
doubleValue(x);
System.out.println("After method: " + x);  // Still 5, not 10!
```

**Output:**
```
Inside method: 10
After method: 5      ← Original unchanged!
```

**Why This Happens:**
```
Original variable:  x = 5
                    ↓ (copy value)
Parameter:          number = 5  ← This is a COPY
                    ↓ (modify copy)
                    number = 10  ← Copy changed
                    ↓ (method returns)
Original variable:  x = 5  ← Original unchanged
```

**How to Fix It:**
Use return values to get modified data:

```java
public int doubleValue(int number) {
    return number * 2;  // Return modified value
}

// Calling code:
int x = 5;
x = doubleValue(x);  // Assign return value back to x
System.out.println("After method: " + x);  // Now 10!
```

**Prevention Tips:**
- Parameters are copies (for primitives: int, double, boolean, char)
- To modify a value, return the new value
- Can't change original by modifying parameter
- Objects/arrays behave differently (covered in Lesson 9)

**Clarification:**
This applies to **primitives**. Objects and arrays have reference behavior (Lesson 9).

**Reflection Question:**
Why is pass-by-value safer than pass-by-reference? (Answer: Prevents accidental modifications - method can't change original unless you explicitly assign return value.)

---

### Pitfall 7: Shadowing Parameters with Local Variables

**What It Is:**
Declaring a local variable with the same name as a parameter.

**Why It Happens:**
Accidentally reusing a parameter name for a local variable.

**Example (Wrong):**
```java
public double calculateArea(double radius) {
    double radius = 10.0;  // Shadows parameter!
    // Now 'radius' refers to local variable (10.0), not parameter
    return Math.PI * radius * radius;
}

// Calling:
double area = calculateArea(5.0);  // Expects area for radius 5.0
// But always calculates for radius 10.0!
```

**Compiler Warning:**
```
warning: local variable radius hides a parameter
    double radius = 10.0;
           ^
```

**Why This Is Bad:**
- Parameter `radius` is hidden by local variable
- Method ignores the passed argument
- Very confusing and error-prone

**How to Fix It:**
Use distinct names:

```java
public double calculateArea(double radius) {
    double area = Math.PI * radius * radius;  // Different name
    return area;
}

// Or directly:
public double calculateArea(double radius) {
    return Math.PI * radius * radius;  // No local variable needed
}
```

**Prevention Tips:**
- Use distinct names for parameters and local variables
- Parameters: describe input (radius, distance, value)
- Local variables: describe result (area, speed, result)
- Compiler warnings help - don't ignore them!
- Think: "Is this name already used as a parameter?"

**Reflection Question:**
What happens when a local variable shadows a parameter? (Answer: Local variable "wins" - parameter becomes inaccessible, leading to bugs.)

---

### Summary of 7 Pitfalls

| # | Pitfall | Prevention |
|---|---------|------------|
| 1 | Missing return statement | If not void, MUST return matching type |
| 2 | Mismatched parameter types | Check signature, match types exactly |
| 3 | Ignoring return values | Always capture or use return values |
| 4 | Printing vs. returning | Calculate = return, Display = print |
| 5 | Variable scope errors | Use parameters/returns to pass data |
| 6 | Pass-by-value confusion | Return modified values, don't expect parameter changes |
| 7 | Shadowing parameters | Use distinct names for parameters and locals |

Study these carefully! They're the most common method mistakes.

---

## 15. Exercise Descriptions

### Exercise 1: Mission Control Communications

**File:** `Exercise01.java`
**Sol Range:** Sol 172-178 (7 Sols)
**Time Estimate:** 30-40 minutes
**Scaffolding:** Heavy (60% provided)

**Learning Focus:**
- Void methods without parameters
- Void methods with parameters
- Method invocation
- Organizing repeated actions

**Mission Context:**
Create mission control communication methods that display formatted status messages. You'll encapsulate repeated display patterns into reusable methods.

**Required Methods:**

1. **`displayMissionBanner()`** - Void, no parameters
   - Display mission control header
   - Always the same output
   - Demonstrates basic method encapsulation

2. **`displaySeparator()`** - Void, no parameters
   - Print separator line (48 equals signs)
   - Reusable formatting element

3. **`displaySolStatus(int solNumber, String status)`** - Void, with parameters
   - Display Sol-specific status
   - Parameters customize output
   - Format: `[SOL ###] STATUS: message`

4. **`displaySensorAlert(String sensorName, double value, String unit)`** - Void, with parameters
   - Display sensor alert with all details
   - Three parameters of different types
   - Format: `[ALERT] SensorName: value unit`

**What You'll Learn:**
- How to define void methods
- When to use parameters
- How methods make code more organized
- How one method can handle multiple cases (via parameters)

**Expected Completion:**
- 4 methods implemented
- Program compiles without errors
- Output matches expected format
- Reflection questions answered

---

### Exercise 2: Rover Distance Calculations

**File:** `Exercise02.java`
**Sol Range:** Sol 179-188 (10 Sols)
**Time Estimate:** 35-45 minutes
**Scaffolding:** Moderate (40% provided)

**Learning Focus:**
- Methods with return values (no parameters)
- Methods with both parameters and return values
- Using return values in calculations
- Distinguishing return vs. print

**Mission Context:**
Create calculation methods for rover navigation. Methods compute distances, speeds, and travel times based on sensor data.

**Required Methods:**

1. **`getStartingOdometer()`** - Returns double, no parameters (EXAMPLE PROVIDED)
   - Returns starting odometer reading
   - Demonstrates simple return

2. **`getEndingOdometer()`** - Returns double, no parameters
   - Returns ending odometer reading
   - YOU implement following the pattern

3. **`calculateDistance(double start, double end)`** - Returns double (EXAMPLE PROVIDED)
   - Computes distance traveled
   - Shows parameters + return value

4. **`calculateSpeed(double distance, double time)`** - Returns double
   - Computes average speed
   - Formula: speed = distance / time
   - YOU implement

5. **`convertMetersToKilometers(double meters)`** - Returns double
   - Unit conversion
   - Formula: km = meters / 1000
   - YOU implement

6. **`calculateFuelEfficiency(double distance, double fuel)`** - Returns double
   - Computes meters per liter
   - Formula: efficiency = distance / fuel
   - YOU implement

7. **`displayDistanceReport()`** - Void method
   - COORDINATOR method
   - Calls ALL calculation methods
   - Demonstrates method composition
   - YOU implement

**What You'll Learn:**
- How to return values from methods
- Why returning is more flexible than printing
- How to use return values in other calculations
- Method composition (methods calling methods)

**Key Concept:**
"Calculate = return, Display = print"

**Expected Completion:**
- 5 TODOs implemented
- All calculations correct
- Return values used properly
- Complete distance report generated

---

### Exercise 3: Life Support System Manager

**File:** `Exercise03.java`
**Sol Range:** Sol 189-203 (15 Sols)
**Time Estimate:** 45-60 minutes
**Scaffolding:** Light (20% provided)

**Learning Focus:**
- Breaking complex systems into multiple methods
- Methods calling other methods (composition)
- Boolean return values for decision making
- Integration with conditionals from Lesson 2

**Mission Context:**
Create a modular life support monitoring system with multiple subsystems (oxygen, temperature, pressure, CO2). Each subsystem has its own check method, and a coordinator method combines all checks into a comprehensive report.

**System Constants Provided:**
- Oxygen range: 19.5% - 23.5%
- Temperature range: 18.0°C - 27.0°C
- Pressure range: 95.0 kPa - 105.0 kPa
- CO2 maximum: 5000 PPM
- Emergency threshold: 75

**Required Methods:**

1. **`checkOxygenLevel(double oxygenPercent)`** - Returns boolean
   - Safe if between min and max
   - Demonstrates range checking

2. **`checkTemperature(double tempCelsius)`** - Returns boolean
   - Similar pattern to oxygen

3. **`checkPressure(double pressureKPa)`** - Returns boolean
   - Consistent pattern

4. **`checkCO2Level(double co2PPM)`** - Returns boolean
   - Safe if BELOW maximum (different logic)

5. **`calculateSystemHealth(boolean o, boolean t, boolean p, boolean c)`** - Returns int
   - 25 points per safe system
   - All safe = 100 points

6. **`isEmergencyStatus(int healthScore)`** - Returns boolean
   - Emergency if health < 75

7. **`displaySystemStatus(String systemName, boolean isSafe)`** - Void
   - Display SAFE ✓ or UNSAFE ✗

8. **`generateLifeSupportReport()`** - Void, COORDINATOR
   - Calls ALL helper methods
   - Generates comprehensive report
   - Demonstrates method composition

**What You'll Learn:**
- How to break complex problems into multiple methods
- Boolean return values for clear yes/no answers
- Method composition (coordinator + helpers)
- "One method, one job" principle
- Integration with conditionals from Lesson 2

**Design Challenge:**
You'll create a modular system where each piece can be tested independently, then combined into a comprehensive report.

**Expected Completion:**
- 8 methods implemented
- Each subsystem check works correctly
- Health calculation accurate
- Complete life support report generated
- Reflection on modular design benefits

---

### Exercise 4: Mission Data Analyzer (Extension Challenge)

**File:** `Exercise04_Extension.java`
**Sol Range:** Sol 204-212 (9 Sols)
**Time Estimate:** 55-70 minutes
**Scaffolding:** Minimal (10% provided)

**Learning Focus:**
- Full integration of Lessons 1-5
- Student-designed modular solution
- Arrays processed with methods
- Demonstrating cumulative mastery

**Mission Context:**
**THIS IS YOUR CHALLENGE!** You are given three arrays of mission data (temperature, radiation, pressure) collected over 9 Sols. Design your own modular solution to analyze this data comprehensively.

**Data Provided:**
- Temperature array (9 readings in °C)
- Radiation array (9 readings in mSv/h)
- Pressure array (9 readings in kPa)

**Required Analysis Operations:**

**For Each Data Type:**
1. Calculate average
2. Find minimum value
3. Find maximum value
4. Count values meeting specific threshold

**Specific Requirements:**
- Temperature: Count readings below -43°C
- Radiation: Count readings above 0.23 mSv/h
- Pressure: Count readings in safe range 98.0-99.5 kPa

**Overall:**
- Display all statistics in organized format
- Generate comprehensive mission summary

**Design Freedom:**
YOU decide:
- How many methods to create
- What each method does
- How to organize the solution
- Which methods are reusable
- How to coordinate everything

**Suggested Methods (not required - design your own!):**
- `calculateAverage(double[] data)` - Works for any array
- `findMinimum(double[] data)` - Reusable
- `findMaximum(double[] data)` - Reusable
- `countAboveThreshold(double[] data, double threshold)` - Flexible
- `countBelowThreshold(double[] data, double threshold)` - Flexible
- `countInRange(double[] data, double min, double max)` - For pressure
- `displayStatistics(String type, double min, double max, double avg)` - Display helper
- `generateAnalysisReport(...)` - Main coordinator

**What You'll Learn:**
- How to design modular solutions independently
- Which methods should be reusable
- How to coordinate multiple methods
- Full integration of all five lessons
- Design thinking and decision making

**Integration Points:**
- **Lesson 1 (Variables):** Store calculated results
- **Lesson 2 (Conditionals):** Threshold filtering and counting
- **Lesson 3 (Loops):** Process array elements
- **Lesson 4 (Arrays):** Data structures holding sensor readings
- **Lesson 5 (Methods):** Modular organization of all logic

**Expected Completion:**
- 6-10 methods created
- Reusable methods identified
- Complete analysis for all three data types
- Comprehensive report generated
- Reflection on design decisions

**Success Criteria:**
- Demonstrates mastery of modular design
- Shows reusability (same methods work for different data)
- Separates calculation from display
- Integrates all previous lessons successfully

This exercise demonstrates you've mastered the fundamentals of programming!

---

## 16. Reflection Questions

Reflection questions help you think about WHY, not just HOW. Answer these thoughtfully after completing each exercise.

### Exercise 1 Reflection

**Q1: What is the benefit of using methods instead of writing the same `System.out.println()` code multiple times?**

Think about:
- Code organization and clarity
- Maintenance (what if the format needs to change?)
- Reusability across the program

**Q2: How do parameters make methods more flexible?**

Think about:
- How many Sols do we need to handle?
- Would you want a separate method for each Sol number?
- What if we need to display 100 different status messages?

**Q3: Can a void method call another void method? Give an example from your code.**

Think about:
- Method composition
- Could `displayMissionBanner()` call `displaySeparator()` at the end?
- What would that look like?

---

### Exercise 2 Reflection

**Q1: Why should calculation methods return values instead of printing them?**

Think about:
- What if you need the distance value for other calculations?
- Can you use a printed value in a conditional?
- Which is more flexible: return or print?

**Q2: What happens if you call a method that returns a value but don't store or use the result?**

Think about:
- The method still executes
- The value is calculated
- But then what happens to that value?

**Q3: Could you combine all calculations into one big method? What would be the disadvantages?**

Think about:
- Testing individual calculations
- Reusing calculations in different contexts
- Clarity and readability
- "One method, one job" principle

---

### Exercise 3 Reflection

**Q1: Why create separate check methods for each system instead of one big method?**

Think about:
- Testing each check independently
- Modifying one system without affecting others
- Clarity of code
- "One method, one job" principle

**Q2: How does returning boolean values make your code more readable?**

Think about:
- `if (oxygenSafe)` vs `if (oxygenStatus == 1)`
- Self-documenting code
- Clear yes/no answers

**Q3: If you needed to add a new subsystem (e.g., humidity), what would you need to modify?**

Think about:
- Would you need to change existing check methods?
- How many methods would you add?
- How does modular design make this easier?

---

### Exercise 4 Reflection

**Q1: How did you decide which methods to create?**

Think about:
- What operations are repeated?
- What could be reused for different data types?
- Breaking the problem into manageable pieces

**Q2: Which methods could be reused for all three data types (temperature, radiation, pressure)?**

Think about:
- Generic vs. specific methods
- Parameters that make methods flexible
- "Write once, use many times"

**Q3: How does breaking the problem into methods make debugging easier?**

Think about:
- Testing individual methods
- Isolating problems
- Verifying each piece works before combining

**Q4: If you needed to add a fourth data type (battery levels), how many new methods would you need to write?**

Think about:
- Which existing methods could you reuse?
- What demonstrates good modular design?
- How does reusability save time?

**Q5: What did you learn about modular design from this exercise?**

Think about:
- Benefits of breaking problems into methods
- Separation of concerns
- Reusability
- "One method, one job" principle
- Integration of all lessons

---

### General Method Design Reflection

**Q: When should you create a new method?**

Consider creating a method when:
- You're repeating the same code
- A task has one clear responsibility
- You want to test a piece independently
- The code would be clearer with a descriptive method name
- You want to reuse logic in multiple places

**Q: How do you know if a method should return a value or be void?**

Think about:
- Is it calculating something? → Return
- Is it displaying something? → Void
- "Calculate = return, Display = print"

**Q: What makes a good method name?**

Good method names:
- Start with a verb (action)
- Are descriptive (clear what method does)
- Use camelCase
- Examples: `calculateSpeed`, `displayStatus`, `checkOxygenLevel`, `isTemperatureSafe`

---

## 17. Additional Challenges

After completing all four exercises, challenge yourself with these extensions!

### Challenge 1: Enhanced Communications

Extend Exercise 1 with additional features:

**Add Color-Coded Alerts:**
```java
/**
 * Display sensor alert with severity-based formatting
 * @param sensorName Sensor name
 * @param value Reading value
 * @param unit Unit of measurement
 * @param severity "LOW", "MEDIUM", or "HIGH"
 */
public void displaySensorAlertWithSeverity(String sensorName, double value,
                                           String unit, String severity) {
    // Add different formatting based on severity
    // LOW: [INFO] ...
    // MEDIUM: [CAUTION] ...
    // HIGH: [CRITICAL] ...
}
```

**Multi-Line Formatted Banner:**
```java
public void displayEnhancedBanner() {
    // Create more elaborate banner
    // Include mission details, current Sol, system status
}
```

**Timestamp Formatting:**
```java
/**
 * Display message with Sol and time
 * @param sol Sol number
 * @param hour Hour (0-23)
 * @param minute Minute (0-59)
 * @param message Message to display
 */
public void displayTimestampedMessage(int sol, int hour, int minute, String message) {
    // Format: [SOL ### - HH:MM] message
}
```

---

### Challenge 2: Advanced Calculations

Extend Exercise 2 with more complex calculations:

**Acceleration Calculation:**
```java
/**
 * Calculate acceleration (change in speed over time)
 * @param initialSpeed Starting speed (m/h)
 * @param finalSpeed Ending speed (m/h)
 * @param time Time period (hours)
 * @return Acceleration in m/h²
 */
public double calculateAcceleration(double initialSpeed, double finalSpeed, double time) {
    // Formula: acceleration = (finalSpeed - initialSpeed) / time
}
```

**Estimated Arrival Time:**
```java
/**
 * Estimate arrival time at destination
 * @param currentDistance Distance to destination (meters)
 * @param averageSpeed Current average speed (m/h)
 * @return Estimated time to arrival (hours)
 */
public double estimateArrivalTime(double currentDistance, double averageSpeed) {
    // Formula: time = distance / speed
}
```

**Multiple Unit Conversions:**
```java
public double convertMetersToFeet(double meters) { ... }
public double convertKilometersToMiles(double km) { ... }
public double convertSpeedToMPH(double metersPerHour) { ... }
```

---

### Challenge 3: Complex Life Support

Extend Exercise 3 with advanced features:

**Trending Analysis:**
```java
/**
 * Determine if value is improving or worsening
 * @param currentValue Current reading
 * @param previousValue Previous reading
 * @param isLowerBetter true if lower values are better
 * @return "IMPROVING", "STABLE", or "WORSENING"
 */
public String analyzeTrend(double currentValue, double previousValue, boolean isLowerBetter) {
    // Compare values and determine trend
}
```

**Predictive Analysis:**
```java
/**
 * Predict future value based on trend
 * @param current Current value
 * @param previous Previous value
 * @param timeSteps Number of time periods into future
 * @return Predicted value
 */
public double predictFutureValue(double current, double previous, int timeSteps) {
    // Calculate rate of change
    // Project into future
}
```

**Emergency Response Recommendations:**
```java
/**
 * Generate emergency response recommendations
 * @param oxygenSafe Is oxygen safe?
 * @param tempSafe Is temperature safe?
 * @param pressureSafe Is pressure safe?
 * @param co2Safe Is CO2 safe?
 */
public void generateEmergencyRecommendations(boolean oxygenSafe, boolean tempSafe,
                                             boolean pressureSafe, boolean co2Safe) {
    // Display specific actions for each unsafe system
}
```

---

### Challenge 4: Statistical Analysis

Extend Exercise 4 with advanced statistics:

**Median Calculation:**
```java
/**
 * Calculate median value (requires sorting)
 * @param data Array of values
 * @return Median value
 */
public double calculateMedian(double[] data) {
    // Sort array (Arrays.sort or implement bubble sort)
    // Find middle value
    // If even length, average two middle values
}
```

**Standard Deviation:**
```java
/**
 * Calculate standard deviation
 * @param data Array of values
 * @return Standard deviation
 */
public double calculateStandardDeviation(double[] data) {
    // 1. Calculate mean
    // 2. Calculate squared differences from mean
    // 3. Calculate average of squared differences (variance)
    // 4. Take square root of variance
}
```

**Outlier Detection:**
```java
/**
 * Identify outliers (values far from average)
 * @param data Array of values
 * @param threshold How many standard deviations away
 * @return Count of outliers
 */
public int countOutliers(double[] data, double threshold) {
    // Calculate mean and standard deviation
    // Count values more than threshold std devs from mean
}
```

**Data Comparison Across Sols:**
```java
/**
 * Compare two data sets
 * @param set1 First data set
 * @param set2 Second data set
 * @return "IMPROVING", "STABLE", or "DECLINING"
 */
public String compareDataSets(double[] set1, double[] set2) {
    // Compare averages, trends, variability
}
```

---

### Challenge 5: Method Efficiency Analysis

Compare different approaches:

**Iterative vs. Method-Based:**
```java
// Approach 1: Everything in one method (no helpers)
public void analyzeDataIterative(double[] temps, double[] radiation, double[] pressure) {
    // All logic inline - no helper methods
}

// Approach 2: Modular with helper methods
public void analyzeDataModular(double[] temps, double[] radiation, double[] pressure) {
    // Uses calculateAverage(), findMinimum(), findMaximum(), etc.
}
```

**Reflection:**
- Which is more readable?
- Which is easier to test?
- Which is easier to maintain?
- Which would you prefer for a real project?

---

## 18. Sol Numbering Reference

This lesson continues the Mars mission narrative chronologically.

### Complete Mission Timeline

| Lesson | Sol Range | Duration | Topic |
|--------|-----------|----------|-------|
| Lesson 1 | Sol 1-30 | 30 Sols | Variables and Data Types |
| Lesson 2 | Sol 31-60 | 30 Sols | Conditionals and Boolean Logic |
| Lesson 3 | Sol 90-130 | 41 Sols | Loops and Iteration |
| Lesson 4 | Sol 131-171 | 41 Sols | Arrays and Collections |
| **Lesson 5** | **Sol 172-212** | **41 Sols** | **Methods and Modular Programming** |
| Lesson 6 | Sol 213+ | TBD | Searching Algorithms |

### Lesson 5 Breakdown

| Exercise | Sol Range | Duration | Learning Focus | Scaffolding |
|----------|-----------|----------|----------------|-------------|
| Exercise 1 | Sol 172-178 | 7 Sols | Void methods (no params & with params) | 60% |
| Exercise 2 | Sol 179-188 | 10 Sols | Return values | 40% |
| Exercise 3 | Sol 189-203 | 15 Sols | Method composition, integration | 20% |
| Exercise 4 | Sol 204-212 | 9 Sols | Full integration, student design | 10% |

**Total:** 41 Sols (consistent with Lessons 3 and 4)

### Narrative Continuity

**Mission Progression:**
- Sols 1-171: Established foundational programming skills
- **Sols 172-212: Learning to organize code modularly**
  - Sol 172-178: Communications systems
  - Sol 179-188: Navigation calculations
  - Sol 189-203: Life support monitoring
  - Sol 204-212: Comprehensive data analysis
- Sol 213+: Advanced algorithms and data processing

The mission continues to grow in complexity as your programming skills advance!

---

## 19. Glossary of Method Terms

**Method**
A named block of code that performs a specific task. Can be called (invoked) multiple times.

**Method Signature**
The declaration of a method including return type, name, and parameter list.
Example: `public double calculateSpeed(double distance, double time)`

**Parameter**
A variable in a method signature that accepts input values. Defined with type and name.
Example: In `displayStatus(int sol, String message)`, `sol` and `message` are parameters.

**Argument**
The actual value passed to a method when it's called.
Example: In `displayStatus(172, "ONLINE")`, `172` and `"ONLINE"` are arguments.

**Return Type**
The data type of the value a method returns. Can be void (no return), int, double, boolean, String, etc.

**Return Value**
The result that a method sends back to its caller via a return statement.

**Return Statement**
The `return` keyword followed by a value (for non-void methods).
Example: `return distance / time;`

**Void Method**
A method that performs actions but doesn't return a value.
Example: `public void displayBanner() { ... }`

**Local Variable**
A variable declared inside a method. Only accessible within that method. Destroyed when method returns.

**Scope**
The region of code where a variable can be accessed. Local variables have method-level scope.

**Pass-by-Value**
When parameters are copies of original values. Applies to primitives (int, double, boolean, char). Changes to parameters don't affect originals.

**Helper Method**
A method that assists another method by handling a specific subtask. Often called by a coordinator method.

**Method Composition**
When methods call other methods to accomplish complex tasks. Demonstrates modular design.

**Modular Design**
Breaking a program into separate, reusable methods where each method has one clear responsibility.

**Separation of Concerns**
Dividing functionality so each method has one specific purpose (e.g., separate calculation from display).

**Method Call / Invocation**
Using a method by writing its name and passing arguments (if needed).
Example: `double speed = calculateSpeed(100.0, 5.0);`

**Method Body**
The code block inside the method, between the opening and closing braces `{ }`.

**Coordinator Method**
A method that orchestrates multiple helper methods to accomplish a complex task.
Example: `generateLifeSupportReport()` calls multiple check methods.

**Boolean Method**
A method that returns a boolean (true/false) value. Often named with is/has/can prefix.
Example: `isTemperatureSafe()`, `hasValidData()`, `canProceed()`

**camelCase**
Naming convention for methods and variables. Start lowercase, capitalize each subsequent word.
Example: `calculateAverageSpeed`, `displaySensorAlert`

---

## 20. Preview of Lesson 6

Now that you've mastered methods and modular programming, you're ready for the next challenge: **Searching Algorithms**!

### Lesson 6: Searching Algorithms

**What You'll Learn:**

**Linear Search**
- Search through data sequentially
- Check each element until target found
- Works on unsorted data
- Simple but potentially slow for large datasets

**Binary Search**
- Search sorted data efficiently
- Divide and conquer strategy
- Much faster for large sorted datasets
- Requires data to be sorted first

**When to Use Each**
- Linear search: Unsorted data, small datasets
- Binary search: Sorted data, large datasets
- Performance comparisons
- Big-O notation introduction (O(n) vs. O(log n))

**Search Method Design**
- Methods that return results (index, value, boolean)
- Search methods as reusable components
- Integration with arrays and methods

### Why Methods Matter for Searching

**Modular Search Algorithms:**
```java
/**
 * Linear search - find target in array
 * @param data Array to search
 * @param target Value to find
 * @return Index where found, or -1 if not found
 */
public int linearSearch(int[] data, int target) {
    for (int i = 0; i < data.length; i++) {
        if (data[i] == target) {
            return i;  // Found! Return index
        }
    }
    return -1;  // Not found
}
```

Search algorithms are implemented as methods because:
- **Reusable** - Search different arrays with same method
- **Testable** - Verify search works with various test cases
- **Clear** - Method name documents what it does
- **Flexible** - Return value can be used in different ways

### Integration with Previous Lessons

Lesson 6 builds on everything you've learned:
- **Lesson 1 (Variables):** Index variables, target values
- **Lesson 2 (Conditionals):** Comparison logic, found/not found decisions
- **Lesson 3 (Loops):** Iterate through array to search
- **Lesson 4 (Arrays):** Search operates on array data structures
- **Lesson 5 (Methods):** Algorithms implemented as reusable methods

### What's Coming After Lesson 6

**Lesson 7: Sorting Algorithms**
- Bubble sort, selection sort
- More complex method coordination
- Algorithm efficiency

**Lesson 8: Recursion**
- Methods that call themselves!
- Recursive problem solving
- Base cases and recursive cases

**Lesson 9: Object-Oriented Programming**
- Instance methods (methods belonging to objects)
- Constructors (special methods)
- `this` keyword
- Access modifiers (public vs. private methods)
- Transition from procedural to object-oriented design

**Lesson 10: File I/O and Data Persistence**
- Methods for reading and writing files
- Data persistence between program runs
- Real-world application integration

### Get Ready!

You now have the foundation to build sophisticated programs:
- ✓ Variables to store data
- ✓ Conditionals to make decisions
- ✓ Loops to process repetitively
- ✓ Arrays to organize collections
- ✓ Methods to modularize code

You're ready for algorithms, recursion, and object-oriented programming!

---

## Conclusion

Congratulations on completing Lesson 5: Methods and Modular Programming!

You've learned to:
- Break complex problems into manageable methods
- Organize code professionally
- Write reusable, testable, maintainable code
- Distinguish between calculation (return) and display (print)
- Integrate all previous lessons into cohesive programs

**Methods are the foundation of professional programming.** Every program you write from now on will use methods extensively.

Keep practicing, keep experimenting, and get ready for Lesson 6!

**Good luck with your Mars mission programming! 🚀**

---

*Mars Mission Programming Academy*
*Lesson 5: Methods and Modular Programming*
*Sol 172-212*
