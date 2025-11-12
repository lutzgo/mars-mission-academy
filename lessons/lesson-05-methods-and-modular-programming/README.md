# Lesson 5: Methods and Modular Programming

## Quick Start Guide

Welcome to Lesson 5 of the Mars Mission Programming Academy! In this lesson, you'll learn how to break down complex problems into reusable, well-organized code blocks using **methods**.

**Get started in 5 minutes:**
1. Read this README to understand the lesson structure
2. Study `MarsRoverMethods_REFERENCE_ONLY.java` to see all concepts in action
3. Open `Exercise01.java` in BlueJ and start coding!
4. Test your methods interactively using BlueJ's object bench

---

## Lesson Overview

**Title:** Methods and Modular Programming

**Core Concept:** Breaking problems into reusable code blocks (methods) that make your programs more organized, maintainable, and professional.

**What You'll Learn:**
- **Void methods without parameters** - Encapsulate repeated actions
- **Void methods with parameters** - Customize behavior with inputs
- **Methods with return values** - Calculate and return results
- **Methods with both parameters and returns** - Process inputs and return outputs
- **Method composition** - Methods calling other methods to solve complex problems

**Sol Range:** Sol 172-212 (41 Sols on Mars)

**Prerequisites:** You must complete Lessons 1-4 before starting this lesson.

---

## Prerequisites Check

Before starting Lesson 5, make sure you've completed and understand:

- [ ] **Lesson 1: Variables and Data Types**
  - Variable declaration and initialization
  - Data types (int, double, boolean, String)
  - Variable naming conventions (camelCase)
  - Arithmetic and string operations

- [ ] **Lesson 2: Conditionals and Boolean Logic**
  - If-else statements
  - Boolean expressions and operators
  - Comparison operators (==, !=, <, >, <=, >=)
  - Logical operators (&&, ||, !)

- [ ] **Lesson 3: Loops and Iteration**
  - For loops (standard and enhanced for-each)
  - While loops
  - Loop bounds and control
  - Accumulator pattern

- [ ] **Lesson 4: Arrays and Collections**
  - Array declaration and initialization
  - Accessing array elements (zero-based indexing)
  - Array traversal with loops
  - Array processing patterns (min, max, average)
  - `array.length` property

If you haven't completed these lessons, **stop here** and complete them first. Methods build directly on all these concepts!

---

## Exercise Summaries

### Exercise 1: Mission Control Communications
**Sol Range:** Sol 172-178 (7 Sols)
**Learning Focus:** Void methods with and without parameters
**Time Estimate:** 30-40 minutes
**Scaffolding:** Heavy (60% provided)

Create mission control communication methods that display formatted status messages. You'll learn how to organize repeated actions into reusable methods and how to use parameters to make methods flexible.

**Key Concepts:**
- Defining void methods without parameters
- Defining void methods with parameters
- Calling methods from main()
- Understanding when to use methods vs. inline code

---

### Exercise 2: Rover Distance Calculations
**Sol Range:** Sol 179-188 (10 Sols)
**Learning Focus:** Methods with return values
**Time Estimate:** 35-45 minutes
**Scaffolding:** Moderate (40% provided)

Create calculation methods for rover navigation. You'll learn the crucial distinction between methods that **return** values (flexible, reusable) and methods that **print** values (specific, display-focused).

**Key Concepts:**
- Methods that return values (no parameters)
- Methods with both parameters and return values
- Using return values in calculations
- Understanding "Calculate = return, Display = print"

---

### Exercise 3: Life Support System Manager
**Sol Range:** Sol 189-203 (15 Sols)
**Learning Focus:** Method composition and integration
**Time Estimate:** 45-60 minutes
**Scaffolding:** Light (20% provided)

Create a modular life support monitoring system with multiple subsystems. You'll learn how to break complex problems into smaller methods and how methods can call other methods to accomplish complex tasks.

**Key Concepts:**
- Breaking complex systems into multiple methods
- Methods calling other methods (composition)
- Boolean return values for decision making
- Integration with conditionals from Lesson 2

---

### Exercise 4: Mission Data Analyzer (Extension Challenge)
**Sol Range:** Sol 204-212 (9 Sols)
**Learning Focus:** Full integration of Lessons 1-5, student-designed solution
**Time Estimate:** 55-70 minutes
**Scaffolding:** Minimal (10% provided)

**This is YOUR challenge!** Design your own modular solution to analyze mission data from three sensor arrays. You'll apply everything you've learned in Lessons 1-5 to create a professional, well-organized program.

**Key Concepts:**
- Student-designed modular architecture
- Full integration: Variables + Conditionals + Loops + Arrays + Methods
- Reusable method design
- Demonstrating mastery of cumulative skills

---

## Total Lesson Time

**Exercises:** 2.5 - 3.5 hours
**Documentation Reading:** 1 - 1.5 hours
**Reflection & Review:** 0.5 - 1 hour

**Total:** 4-6 hours (2-3 class periods or extended self-study session)

---

## How to Use This Lesson

Follow these steps for the best learning experience:

### Step 1: Read Comprehensive Tutorial
Open `lesson05.md` and read through the method concepts. Pay special attention to:
- The four types of methods
- Return vs. print distinction
- Local variable scope
- The 7 common method pitfalls

### Step 2: Study Reference Implementation
Open `MarsRoverMethods_REFERENCE_ONLY.java` in BlueJ. This file shows all method concepts in action. Study the code and comments carefully.

**Interactive Testing:**
1. Right-click the class → "new MarsRoverMethods_REFERENCE_ONLY()"
2. Right-click the red object on object bench
3. Select `demonstrateAllConcepts()`
4. Watch the output in the Terminal window

### Step 3: Complete Exercises in Order
Work through exercises 1 → 2 → 3 → 4 in sequence. Each builds on the previous.

**For each exercise:**
1. Read the exercise file header (learning focus, time estimate)
2. Read all TODO comments carefully
3. Implement the methods one at a time
4. Test each method individually in BlueJ (see Step 4)
5. Test the complete program

### Step 4: Test Methods Interactively in BlueJ
After implementing each method, test it before moving to the next:

1. Right-click exercise class → "new ExerciseXX()"
2. Right-click the red object on object bench
3. Select the method you just implemented
4. BlueJ prompts for parameters (if needed)
5. Observe the return value dialog (for methods that return values)
6. Check Terminal window for printed output

**Experiment!**
- What happens if you pass zero as distance?
- What if you use negative numbers?
- What does the method return with empty input?

### Step 5: Compare With Solution Files
After completing each exercise (and ONLY after!), compare your solution with the solution file:

1. Open `ExerciseXX_Solution.java`
2. Read the WHY-focused comments
3. Compare your approach with the solution
4. Note design decisions and alternative approaches
5. Learn from the differences

**Don't peek at solutions early!** You learn best by struggling with the problem first.

### Step 6: Answer Reflection Questions
Each exercise has reflection questions in the comments. Answer these thoughtfully:
- They help you think about WHY, not just HOW
- They develop metacognitive skills
- They prepare you for more complex programming

---

## Testing Your Methods in BlueJ

BlueJ's **object bench** makes testing methods interactive and visual. Here's how to use it:

### Creating an Object

1. **Compile your class** (click "Compile" button)
2. **Right-click the class** in the class diagram
3. **Select "new ClassName()"** from the menu
4. The object appears on the **object bench** (bottom panel) as a red rectangle

### Testing Void Methods (No Parameters)

1. **Right-click the object** on object bench
2. **Select the method name** (e.g., `displayMissionBanner`)
3. Method executes immediately
4. **Check Terminal window** for printed output

### Testing Void Methods (With Parameters)

1. **Right-click the object** on object bench
2. **Select the method name** (e.g., `displaySolStatus`)
3. **BlueJ shows parameter dialog** - enter values for each parameter
4. Click "OK"
5. Method executes with your parameters
6. **Check Terminal window** for printed output

### Testing Methods That Return Values

1. **Right-click the object** on object bench
2. **Select the method name** (e.g., `calculateSpeed`)
3. **Enter parameters** if prompted
4. Click "OK"
5. **BlueJ shows return value** in a dialog box
6. Note the returned value - you can use it in later tests

### Running the Complete Program

To test the complete program (main method):

1. **Right-click the class** (not the object)
2. **Select "void main(String[] args)"**
3. Program executes from start to finish
4. **Check Terminal window** for all output

### Tips for Effective Testing

**Test Each Method Individually:**
- Don't wait until all methods are complete
- Test one method, verify it works, then move to next
- Easier to find bugs when testing incrementally

**Experiment with Different Inputs:**
- Try edge cases (zero, negative numbers, empty arrays)
- See what happens with unusual input
- Understand method behavior thoroughly

**Use Return Values:**
- When testing calculation methods, note the return values
- Verify they're correct before using them in other methods
- Test methods in isolation before testing method composition

---

## Troubleshooting Tips

### Problem: "missing return statement" error

**Cause:** Method has a return type but no return statement

**Fix:**
```java
// WRONG:
public double calculateSpeed(double distance, double time) {
    double speed = distance / time;
    // Missing return!
}

// CORRECT:
public double calculateSpeed(double distance, double time) {
    double speed = distance / time;
    return speed;  // Return the calculated value
}
```

**Prevention:** Every method with a return type (int, double, boolean, String, etc.) MUST have a return statement.

---

### Problem: "incompatible types" error

**Cause:** Calling method with wrong parameter types

**Fix:**
```java
// Method signature:
public void displaySolStatus(int solNumber, String status) { ... }

// WRONG:
displaySolStatus("172", "ONLINE");  // First parameter is String, should be int

// CORRECT:
displaySolStatus(172, "ONLINE");  // int and String match signature
```

**Prevention:** Match parameter types exactly when calling methods.

---

### Problem: "cannot find symbol" error for variable

**Cause:** Trying to access local variable outside its scope

**Fix:**
```java
// WRONG:
public void methodA() {
    double result = 42.0;
}

public void methodB() {
    System.out.println(result);  // Error: result not in scope!
}

// CORRECT:
public void methodA() {
    double result = 42.0;
    methodB(result);  // Pass via parameter
}

public void methodB(double result) {
    System.out.println(result);  // Now result is a parameter, in scope
}
```

**Prevention:** Local variables only exist inside the method where they're declared. Use parameters or return values to pass data between methods.

---

### Problem: Method returns value but nothing happens

**Cause:** Calling method but not storing or using the return value

**Fix:**
```java
// WRONG:
calculateSpeed(100.0, 5.0);  // Result is calculated but immediately lost!

// CORRECT:
double speed = calculateSpeed(100.0, 5.0);  // Store result
System.out.println("Speed: " + speed);       // Use result
```

**Prevention:** Always capture return values in variables or use them directly in expressions.

---

### Problem: Confusion between printing and returning

**Symptom:** Method prints value instead of returning it, or vice versa

**Fix:**
```java
// WRONG (prints instead of returns):
public double calculateSpeed(double distance, double time) {
    double speed = distance / time;
    System.out.println(speed);  // Prints but doesn't return!
    // Missing return statement
}

// CORRECT (returns for flexibility):
public double calculateSpeed(double distance, double time) {
    return distance / time;  // Returns value
}

// Then caller decides what to do:
double speed = calculateSpeed(100.0, 5.0);
System.out.println("Speed: " + speed);  // Now we print it
```

**Remember:** "Calculate = return, Display = print"

**Prevention:** Methods that calculate should return values. Methods that display should print. Keep them separate!

---

### Problem: Ignoring return values when testing

**Symptom:** Testing calculation methods but not checking if results are correct

**Fix:** When testing in BlueJ, **pay attention to return value dialogs**. Write down expected results before testing, then verify BlueJ shows the correct return value.

---

## What's Next: Lesson 6 Preview

Now that you can write modular code with methods, you're ready to learn efficient ways to search through data!

### Lesson 6: Searching Algorithms

**What You'll Learn:**
- **Linear search algorithm** - Search through data sequentially
- **Binary search algorithm** - Search sorted data efficiently
- **When to use each approach** - Performance and applicability
- **Search methods returning results** - Indices, values, boolean found/not found
- **Integration with all previous lessons** - Methods make algorithms modular!

**Why Methods Matter for Searching:**
- Search algorithms are implemented as methods
- Search methods return results (index where found, or -1 if not found)
- Modular search methods can be reused throughout your program
- You'll see how method design improves algorithm clarity

**Example Preview:**
```java
public int linearSearch(int[] data, int target) {
    for (int i = 0; i < data.length; i++) {
        if (data[i] == target) {
            return i;  // Return index where found
        }
    }
    return -1;  // Not found
}
```

**Future Lessons:**
- **Lesson 7:** Sorting Algorithms
- **Lesson 8:** Recursion (methods calling themselves!)
- **Lesson 9:** Object-Oriented Programming (instance methods, classes, objects)
- **Lesson 10:** File I/O and Data Persistence

---

## Sol Numbering Reference

This lesson continues the Mars mission narrative from previous lessons:

| Lesson | Sol Range | Topic | Duration |
|--------|-----------|-------|----------|
| Lesson 1 | Sol 1-30 | Variables and Data Types | 30 Sols |
| Lesson 2 | Sol 31-60 | Conditionals and Boolean Logic | 30 Sols |
| Lesson 3 | Sol 90-130 | Loops and Iteration | 41 Sols |
| Lesson 4 | Sol 131-171 | Arrays and Collections | 41 Sols |
| **Lesson 5** | **Sol 172-212** | **Methods and Modular Programming** | **41 Sols** |
| Lesson 6 | Sol 213+ | Searching Algorithms | TBD |

**Exercise Breakdown for Lesson 5:**
- Exercise 1: Sol 172-178 (7 Sols)
- Exercise 2: Sol 179-188 (10 Sols)
- Exercise 3: Sol 189-203 (15 Sols)
- Exercise 4: Sol 204-212 (9 Sols)

---

## BlueJ IDE Compatibility Notes

**Requirements:**
- **BlueJ 5.x or higher** recommended
- No external libraries required
- No special dependencies

**Configuration:**
- `package.bluej` file configures class layout
- 2×2 grid layout: Exercises 1-4 in corners, Reference in center
- Object bench and Terminal window essential for testing

**Testing Features:**
- Interactive object creation
- Method invocation from object bench
- Parameter input dialogs
- Return value display
- Terminal output viewing

**Best Practices:**
- Compile frequently (after each method implementation)
- Test methods individually before testing main()
- Use object bench for interactive experimentation
- Read Terminal output carefully

---

## Lesson Completion Checklist

Before moving to Lesson 6, verify you can check off all these items:

**Exercises:**
- [ ] Completed Exercise 1 (Mission Control Communications)
- [ ] Completed Exercise 2 (Rover Distance Calculations)
- [ ] Completed Exercise 3 (Life Support System Manager)
- [ ] Completed Exercise 4 (Mission Data Analyzer)

**Testing:**
- [ ] Tested all methods individually in BlueJ object bench
- [ ] Verified all programs compile without errors
- [ ] Checked output matches expected results

**Understanding:**
- [ ] Answered all reflection questions for each exercise
- [ ] Compared my solutions with solution files
- [ ] Understand WHY-focused design decisions in solutions

**Concepts:**
- [ ] Can define and call void methods without parameters
- [ ] Can define and call void methods with parameters
- [ ] Can define and call methods that return values
- [ ] Can define and call methods with parameters and return values
- [ ] Understand the difference between printing and returning
- [ ] Understand local variable scope
- [ ] Can break complex problems into multiple methods
- [ ] Understand method composition (methods calling methods)
- [ ] Can explain modular design benefits
- [ ] Aware of all 7 common method pitfalls and how to avoid them

**Integration:**
- [ ] Successfully integrated methods with arrays (Lesson 4)
- [ ] Successfully used conditionals inside methods (Lesson 2)
- [ ] Successfully used loops inside methods (Lesson 3)
- [ ] Demonstrated cumulative mastery in Exercise 4

**Ready for Next Lesson:**
- [ ] Feel confident writing methods independently
- [ ] Understand modular programming principles
- [ ] Ready to learn searching algorithms (Lesson 6)

---

## Common Questions

### Q: When should I return a value vs. print it?

**A:** Follow this rule: **"Calculate = return, Display = print"**

- If the method **calculates** something, it should **return** the value
  - Why? The result can be reused, stored, or used in other calculations
  - Example: `calculateSpeed()` returns a value

- If the method **displays** something, it should **print** (void method)
  - Why? The purpose is presentation, not computation
  - Example: `displayStatus()` prints formatted output

### Q: Why break code into multiple methods instead of one big method?

**A:** Modular design has many benefits:

1. **Reusability** - Methods can be used in multiple places
2. **Clarity** - Each method has one clear job (easier to understand)
3. **Testability** - Methods can be tested independently
4. **Maintainability** - Changes to one method don't affect others
5. **Debugging** - Easier to isolate and fix problems

### Q: Can methods call other methods?

**A:** Yes! This is called **method composition** and it's a powerful technique.

Example from Exercise 3:
```java
public void generateLifeSupportReport() {
    // This method calls other methods:
    boolean oxygenSafe = checkOxygenLevel(21.2);
    boolean tempSafe = checkTemperature(22.5);
    // ... etc
}
```

This demonstrates how complex tasks can be broken into smaller, coordinated methods.

### Q: What's the difference between parameters and arguments?

**A:**
- **Parameters** are the variables in the method **signature** (definition)
- **Arguments** are the actual values passed when **calling** the method

Example:
```java
// Parameters (in method definition):
public void displayStatus(int sol, String message) { ... }

// Arguments (in method call):
displayStatus(172, "ONLINE");  // 172 and "ONLINE" are arguments
```

### Q: How do I test one method at a time in BlueJ?

**A:** Use the **object bench**:
1. Create an instance of your class (right-click → new)
2. Right-click the object on object bench
3. Select the method you want to test
4. Enter parameters if prompted
5. Observe return value or Terminal output

Test methods individually as you implement them - don't wait until everything is complete!

### Q: What if I get stuck on an exercise?

**A:** Follow this troubleshooting sequence:

1. **Re-read the TODO comments** - They have specific hints
2. **Study the reference implementation** - Look for similar examples
3. **Re-read `lesson05.md`** - Review the concept section
4. **Test incrementally** - Test each small piece before moving on
5. **Check for common pitfalls** - Review the 7 pitfalls in lesson05.md
6. **Compare with solution** (only if really stuck) - But try hard first!

### Q: Why do some methods have `public static` and others just `public`?

**A:** For now, don't worry about `static` - we'll cover it in detail in Lesson 9 (Object-Oriented Programming). In this lesson:
- Methods inside exercises use `public` (without static)
- `main()` always uses `public static void`

Just follow the patterns shown in the exercises for now!

---

## Files in This Lesson

**Lesson Directory:** `lessons/lesson-05-methods-and-modular-programming/`

1. `Exercise01.java` - Mission Control Communications
2. `Exercise02.java` - Rover Distance Calculations
3. `Exercise03.java` - Life Support System Manager
4. `Exercise04_Extension.java` - Mission Data Analyzer
5. `MarsRoverMethods_REFERENCE_ONLY.java` - Complete teaching reference
6. `README.md` - This file (quick start guide)
7. `lesson05.md` - Comprehensive tutorial (~2,500 lines)
8. `package.bluej` - BlueJ configuration

**Solution Directory:** `solutions/lesson-05-methods-and-modular-programming/`

1. `Exercise01_Solution.java`
2. `Exercise02_Solution.java`
3. `Exercise03_Solution.java`
4. `Exercise04_Extension_Solution.java`
5. `MarsRoverMethods_Solution.java`

---

## Getting Help

**If you need help:**
1. Review the comprehensive tutorial (`lesson05.md`)
2. Study the reference implementation
3. Check the troubleshooting section above
4. Test methods individually to isolate problems
5. Read WHY-focused comments in solution files

**Remember:**
- Programming is about problem-solving, not just syntax
- It's okay to struggle - that's how you learn
- Test frequently and incrementally
- Ask "WHY?" not just "HOW?"

---

## Ready to Begin?

You're all set! Follow these steps:

1. ✓ Read this README (you just did!)
2. → Open `lesson05.md` and read the method concepts
3. → Study `MarsRoverMethods_REFERENCE_ONLY.java`
4. → Start with `Exercise01.java`

**Good luck with your Mars mission programming! 🚀**

---

*Mars Mission Programming Academy - Lesson 5*
*Methods and Modular Programming*
*Sol 172-212*
