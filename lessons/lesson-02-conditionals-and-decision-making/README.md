# Lesson 2: Conditional Statements and Decision Making

Welcome to Lesson 2 of the Mars Mission Programming Academy! In this lesson, you'll teach the Mars rover to make intelligent decisions based on sensor readings and mission parameters.

## Quick Start Checklist

Follow these steps to complete the lesson:

- [ ] **Step 1:** Open this lesson folder in BlueJ (5-10 minutes)
  - Open BlueJ and navigate to: `lessons/lesson-02-conditionals-and-decision-making/`
  - You should see 4 exercise files, 1 reference file, and documentation

- [ ] **Step 2:** Read the conceptual sections in lesson02.md (20-30 minutes)
  - Understanding conditional statements
  - Comparison operators (==, !=, <, >, <=, >=)
  - Boolean operators (&&, ||, !)
  - Common pitfalls (especially = vs ==)

- [ ] **Step 3:** Study MarsRoverDecisions_REFERENCE_ONLY.java (15-20 minutes)
  - This complete working example demonstrates all concepts
  - DO NOT EDIT - this is for learning and reference only
  - Run it to see how conditional logic works in practice

- [ ] **Step 4:** Complete Exercise01.java (15-20 minutes)
  - Basic if statements and single conditions
  - Comparison operators: <, >, ==, !=, >=, <=
  - Critical focus on = vs == pitfall

- [ ] **Step 5:** Complete Exercise02.java (20-25 minutes)
  - if-else statements for binary decisions
  - Introducing && (AND) operator
  - Boolean negation with !

- [ ] **Step 6:** Complete Exercise03.java (25-30 minutes)
  - else-if chains for multiple paths
  - Introducing || (OR) operator
  - Understanding evaluation order

- [ ] **Step 7:** (Optional) Complete Exercise04_Extension.java (30-45 minutes)
  - Nested conditionals challenge
  - Combining all operators
  - Real-world mission integration

- [ ] **Step 8:** Review your learning with reflection questions
  - Found at the end of lesson02.md
  - Test your understanding of concepts

**Total Estimated Time:** 2-3 hours (including optional extension)

---

## What You'll Learn

By completing this lesson, you will be able to:

1. **Write basic if statements** to make single-condition decisions
2. **Use if-else statements** to create binary decision paths
3. **Build else-if chains** for multiple exclusive decision paths
4. **Create nested conditionals** for complex decision trees
5. **Apply all six comparison operators** (==, !=, <, >, <=, >=) correctly
6. **Use the && (AND) operator** to combine conditions where both must be true
7. **Use the || (OR) operator** for conditions where any can be true
8. **Use the ! (NOT) operator** to reverse boolean values
9. **Avoid the critical = vs == pitfall** that confuses assignment with comparison
10. **Explain the order of evaluation** in nested if-else chains
11. **Debug common conditional statement errors**
12. **Format mission-style output** appropriately

---

## Prerequisites

Before starting this lesson, you should have:

### Required
- ✅ **Completed Lesson 1:** Variables and Sensor Data
- ✅ **Understand variable declaration** and initialization
- ✅ **Know basic data types:** int, double, String, boolean
- ✅ **Can use System.out.println** for output
- ✅ **Familiar with BlueJ IDE:** opening, compiling, running programs

### Helpful
- Understanding of Mars mission context from Lesson 1
- Comfortable reading TODO markers and following instructions
- Can compare actual output vs expected output

---

## Files in This Lesson

### Exercise Files (Complete These!)

| File | Purpose | Time | Difficulty |
|------|---------|------|------------|
| **Exercise01.java** | Basic if statements, single conditions, safety checks | 15-20 min | Easy |
| **Exercise02.java** | if-else statements, && operator, power management | 20-25 min | Medium |
| **Exercise03.java** | else-if chains, \|\| operator, navigation logic | 25-30 min | Medium |
| **Exercise04_Extension.java** | Nested conditionals, all operators, mission integration | 30-45 min | Challenging (Optional) |

### Reference Implementation (Study This!)

| File | Purpose |
|------|---------|
| **MarsRoverDecisions_REFERENCE_ONLY.java** | Complete working example demonstrating all concepts - DO NOT EDIT |

### Documentation (Read These!)

| File | Purpose |
|------|---------|
| **README.md** | This file - Quick start guide and overview |
| **lesson02.md** | Comprehensive lesson content with concepts, examples, and reflection questions |

---

## Exercise Progression

### Exercise 1: Basic Conditionals and Safety Checks
**Focus:** Basic if statements with single conditions
**New Concepts:** Comparison operators (<, >, ==, !=, <=, >=), = vs == pitfall
**Boolean Operators:** None (focusing on syntax first)
**Mission:** Implement automated safety threshold monitoring

### Exercise 2: Power Management with Compound Conditions
**Focus:** if-else statements for binary decisions
**New Concepts:** && (AND) operator, boolean negation with !
**Boolean Operators:** && introduced
**Mission:** Make power mode decisions based on battery AND charging status

### Exercise 3: Navigation with Multi-Sensor Logic
**Focus:** else-if chains for multiple exclusive paths
**New Concepts:** || (OR) operator, evaluation order importance
**Boolean Operators:** || introduced, && reinforced
**Mission:** Process multiple navigation sensors for hazard detection

### Exercise 4: Integrated Mission Logic (Extension Challenge)
**Focus:** Nested conditionals for complex decision trees
**New Concepts:** Combining all operators, parentheses for precedence
**Boolean Operators:** All three (&&, ||, !) combined
**Mission:** Implement complete sample collection protocol with multiple constraints

---

## How to Use This Lesson

### For Self-Guided Learners

1. **Read First, Code Second**
   - Start by reading lesson02.md conceptual sections
   - Don't skip the "Understanding Conditional Statements" section
   - Pay special attention to the "= vs ==" pitfall explanation

2. **Study the Reference Implementation**
   - Open MarsRoverDecisions_REFERENCE_ONLY.java
   - Read the teaching comments carefully
   - Run it in BlueJ to see the output
   - Compare different sections to exercise requirements

3. **Complete Exercises in Order**
   - DO NOT skip ahead - each exercise builds on previous ones
   - Exercise 1 is foundational - don't rush through it
   - Exercise 4 is optional but highly recommended

4. **Use TODO Markers as Your Guide**
   - Each TODO is numbered (e.g., [Exercise 1.1])
   - They tell you exactly what to implement
   - Hints are provided without giving away solutions

5. **Self-Check Your Work**
   - Each exercise has "Expected Output" in comments at the bottom
   - Compile and run your code
   - Compare your output to the expected output
   - If they don't match, debug and try again

6. **Check Solutions Only After Attempting**
   - Solutions are in the `solutions/` directory
   - Try to complete exercises on your own first
   - Use solutions to verify your approach or get unstuck

### For Instructors/Mentors

- Emphasize the = vs == pitfall in Exercise 1 (very common mistake!)
- Ensure students understand && before introducing || (gradual progression)
- Use the reflection questions as discussion prompts
- The navigation exercise (Exercise 3) is great for discussing evaluation order
- Exercise 4 can be used as a capstone assessment

---

## Troubleshooting Tips

### Common BlueJ Issues

**Problem:** "Cannot find symbol" error for variables
- ✅ **Solution:** Check that you've declared the variable before using it
- Make sure variable names match exactly (case-sensitive!)

**Problem:** "= cannot be converted to boolean"
- ✅ **Solution:** You used = instead of == in a condition!
- Remember: = assigns, == compares
- Change `if (battery = 20)` to `if (battery == 20)`

**Problem:** Code compiles but nothing prints
- ✅ **Solution:** Your condition might be false
- Check the sensor values - does your condition match them?
- Example: `if (temperature > 20)` won't print if temperature is -45

**Problem:** Output doesn't match expected output
- ✅ **Solution:** Compare carefully - check for:
  - Missing or extra print statements
  - Wrong comparison operator (< vs <=, etc.)
  - Incorrect boolean operator (&& vs ||)
  - Wrong variable in the condition

**Problem:** "'}' expected" compilation error
- ✅ **Solution:** You're missing a closing brace }
- Count your opening { and closing } braces - they must match
- Use BlueJ's auto-indent to spot mismatched braces

### Understanding Conditional Logic

**Question:** "When should I use && vs ||?"
- **&&:** Use when BOTH conditions must be true
  - Example: "Battery is sufficient AND temperature is safe"
  - Only true if both are true
- **||:** Use when ANY condition being true is enough
  - Example: "Obstacle on left OR obstacle on right"
  - True if either (or both) is true

**Question:** "Why does my else-if not execute?"
- Check conditions above it - one might be catching your case first
- Remember: else-if chains execute the FIRST true condition only
- More specific conditions should come before more general ones

**Question:** "What does the ! operator do?"
- **!** reverses true/false
- `!isCharging` means "NOT charging" (true becomes false, false becomes true)
- Useful for checking if something is NOT the case

---

## What's Next: Lesson 3 Preview

After mastering conditional statements, you'll learn about **loops and iteration** in Lesson 3. You'll teach the rover to:
- Repeat sensor readings over multiple mission days
- Process collections of data automatically
- Make repeated decisions without copying code
- Use while loops, for loops, and iteration patterns

Conditional statements (Lesson 2) are essential for loops (Lesson 3) because you'll often need to check conditions inside loops to control repetition!

---

## Mission Progress

**Lesson 1:** ✅ You learned to **store** sensor data in variables
**Lesson 2:** 🎯 You're learning to **make decisions** based on that data
**Lesson 3:** 🔜 You'll learn to **repeat** those decisions over time

Each lesson builds on the previous ones. Programming is cumulative - the skills you're learning now will be used in every future lesson!

---

## Getting Help

### If You're Stuck

1. **Read the TODO hints** - they often contain the answer
2. **Study the reference implementation** - find similar code
3. **Check lesson02.md** - concept explanations with examples
4. **Review expected output** - what should your code produce?
5. **Try the solution** - but only after attempting yourself!

### Learning Resources

- **Mars Mission Context:** All examples relate to real rover operations
- **Comparison Operators Table:** In lesson02.md Section on Comparison Operators
- **Boolean Operators Guide:** In lesson02.md Section on Boolean Operators
- **Common Pitfalls:** In lesson02.md Common Pitfalls section

---

## Celebrate Your Progress! 🎉

Completing this lesson means you can now:
- Make the Mars rover act autonomously based on conditions
- Combine multiple sensor readings for intelligent decisions
- Write professional decision-making code used in real systems
- Understand control flow - how programs make choices

**You're building the foundation for all programming logic!** Conditional statements are used in every programming language and every real-world application.

Keep going - you're making excellent progress on your Mars mission! 🚀

---

*Mars Mission Programming Academy - Lesson 2*
*Building Autonomous Decision-Making Systems*
