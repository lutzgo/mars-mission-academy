# Lesson 3: Loops and Iteration

Welcome to Lesson 3 of the Mars Mission Programming Academy! In this lesson, you'll teach the Mars rover to perform repetitive operations efficiently using loops, enabling long-term data collection, countdown sequences, and systematic scanning operations.

## Quick Start Checklist

Follow these steps to complete the lesson:

- [ ] **Step 1:** Open this lesson folder in BlueJ (5-10 minutes)
  - Open BlueJ and navigate to: `lessons/lesson-03-loops-and-iteration/`
  - You should see 4 exercise files, 1 reference file, and documentation

- [ ] **Step 2:** Read the conceptual sections in lesson03.md (25-35 minutes)
  - Understanding loops and when to use them
  - while loops for condition-based iteration
  - for loops for count-controlled iteration
  - do-while loops (syntax introduction)
  - Nested loops for multi-dimensional operations
  - Common pitfalls (infinite loops, off-by-one errors)

- [ ] **Step 3:** Study MarsRoverIterations_REFERENCE_ONLY.java (20-25 minutes)
  - This complete working example demonstrates all loop concepts
  - DO NOT EDIT - this is for learning and reference only
  - Run it to see how loops work in practice
  - Pay special attention to accumulator patterns

- [ ] **Step 4:** Complete Exercise01.java (15-20 minutes)
  - while loops with countdown patterns
  - Loop control variables and termination conditions
  - Critical focus on avoiding infinite loops

- [ ] **Step 5:** Complete Exercise02.java (20-25 minutes)
  - for loops with known iteration counts
  - Accumulator pattern for running totals
  - Calculating averages from accumulated data
  - Understanding off-by-one errors (< vs <=)

- [ ] **Step 6:** Complete Exercise03.java (25-30 minutes)
  - Integrating loops with conditionals (Lessons 2 + 3)
  - Multiple accumulators for categorized data
  - Pattern analysis with conditional counting
  - Cumulative learning from all three lessons

- [ ] **Step 7:** (Optional) Complete Exercise04_Extension.java (30-45 minutes)
  - Nested loops for multi-dimensional operations
  - Grid scanning and multi-day data collection
  - Understanding nested loop execution order
  - Integration of all programming concepts

- [ ] **Step 8:** Review your learning with reflection questions
  - Found at the end of lesson03.md and each exercise
  - Test your understanding of loop concepts

**Total Estimated Time:** 2-2.5 hours (core exercises) + 30-45 minutes (optional extension)

---

## What You'll Learn

By completing this lesson, you will be able to:

1. **Understand and implement while loops** for condition-based iteration
2. **Understand and implement for loops** for count-controlled iteration
3. **Recognize do-while loop syntax** and understand when it might be useful
4. **Choose appropriate loop types** for different programming scenarios
5. **Create nested loops** for multi-dimensional operations
6. **Understand loop components:** initialization, condition, increment/decrement
7. **Recognize and debug infinite loops** caused by missing or incorrect increments
8. **Debug off-by-one errors** in loop boundaries (< vs <=)
9. **Understand loop counter scope** and variable visibility
10. **Trace and predict iteration counts** given specific initial and boundary conditions
11. **Integrate loops with variables** (Lesson 1) and conditionals (Lesson 2)
12. **Implement accumulators and running totals** for data aggregation
13. **Understand nested loop execution order** and iteration patterns

---

## Prerequisites

Before starting this lesson, you should have:

### Required
- ✅ **Completed Lesson 1:** Variables and Sensor Data
- ✅ **Completed Lesson 2:** Conditional Statements and Decision Making
- ✅ **Understand variable declaration** and initialization
- ✅ **Know basic data types:** int, double, String, boolean
- ✅ **Understand if/else statements** and boolean logic
- ✅ **Can use System.out.println** for output
- ✅ **Familiar with BlueJ IDE:** opening, compiling, running programs

### Helpful
- Understanding of Mars mission context from Lessons 1 and 2
- Comfortable reading TODO markers and following instructions
- Can trace conditional logic execution paths
- Understand basic arithmetic operations

---

## Files in This Lesson

### Exercise Files (Complete These!)

| File | Purpose | Time | Difficulty |
|------|---------|------|------------|
| **Exercise01.java** | while loops, countdown sequences, system initialization | 15-20 min | Easy |
| **Exercise02.java** | for loops, accumulator pattern, multi-Sol data processing | 20-25 min | Medium |
| **Exercise03.java** | for loops + conditionals, pattern analysis, multiple accumulators | 25-30 min | Medium |
| **Exercise04_Extension.java** | Nested loops, grid scanning, multi-dimensional data | 30-45 min | Challenging (Optional) |

### Reference Implementation (Study This!)

| File | Purpose |
|------|---------|
| **MarsRoverIterations_REFERENCE_ONLY.java** | Complete working example demonstrating all loop concepts - DO NOT EDIT |

### Documentation (Read These!)

| File | Purpose |
|------|---------|
| **README.md** | This file - Quick start guide and overview |
| **lesson03.md** | Comprehensive lesson content with concepts, examples, and reflection questions |

---

## Exercise Progression

### Exercise 1: System Startup Countdown Sequence
**Focus:** while loops with countdown patterns
**Loop Types:** while loops (primary)
**Integration:** None (foundational loop introduction)
**Mission:** Implement rover startup countdown and component activation sequences

### Exercise 2: Multi-Sol Sensor Data Processing
**Focus:** for loops with accumulator pattern
**Loop Types:** for loops (primary)
**Integration:** Variables from Lesson 1 (temperature data)
**Mission:** Process temperature readings over 10 Sols, calculate totals and averages

### Exercise 3: Data Pattern Analysis with Conditional Logic
**Focus:** Integrating loops with conditionals
**Loop Types:** for loops with if/else statements
**Integration:** Lessons 1 (variables: temp, battery, radiation) + Lesson 2 (conditionals)
**Mission:** Analyze 20 Sols of sensor data to identify and count event patterns

### Exercise 4: Grid Scan and Multi-Dimensional Data Collection (Extension)
**Focus:** Nested loops for multi-dimensional operations
**Loop Types:** Nested for loops (outer and inner loops)
**Integration:** All three lessons combined
**Mission:** Systematic geological grid scanning and multi-day multi-sensor data collection

---

## How to Use This Lesson

### For Self-Guided Learners

1. **Read First, Code Second**
   - Start by reading lesson03.md conceptual sections
   - Don't skip the "Understanding Loops" section
   - Pay special attention to infinite loop prevention and off-by-one errors

2. **Study the Reference Implementation**
   - Open MarsRoverIterations_REFERENCE_ONLY.java
   - Read the teaching comments carefully
   - Run it in BlueJ to see all loop types in action
   - Compare different sections to exercise requirements

3. **Complete Exercises in Order**
   - DO NOT skip ahead - each exercise builds on previous ones
   - Exercise 1 (while loops) is foundational
   - Exercise 2 (for loops) introduces accumulator pattern
   - Exercise 3 integrates with previous lessons
   - Exercise 4 is optional but highly recommended for mastery

4. **Use TODO Markers as Your Guide**
   - Each TODO is numbered (e.g., [Exercise 1.1])
   - They tell you exactly what to implement
   - Hints are provided without giving away solutions
   - Critical warnings (infinite loops, off-by-one) are highlighted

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

- Emphasize infinite loop prevention in Exercise 1 (very common mistake!)
- Ensure students understand < vs <= in Exercise 2 (off-by-one errors)
- Exercise 3 is perfect for demonstrating cumulative learning
- Use Exercise 4 nested loops to teach execution order tracing
- Reflection questions make great discussion prompts

---

## Troubleshooting Loops

### Common BlueJ Issues

**Problem:** "My loop never stops running!" (Infinite Loop)
- ✅ **Solution:** You forgot to modify the loop control variable!
- For countdown: Make sure you have `countdown--` inside the loop
- For count-up: Make sure you have `counter++` inside the loop
- To stop a runaway program: Click "Terminate" in BlueJ Terminal window
- **Prevention:** Always ask "Will this variable eventually make the condition false?"

**Problem:** "My loop runs too many (or too few) times" (Off-By-One Error)
- ✅ **Solution:** Check your loop condition carefully
- `sol < 101` stops at Sol 100 (does NOT include 101)
- `sol <= 101` includes Sol 101
- Ask yourself: "Should the ending value be included?"
- Example: Sol 92 to 101 inclusive = use `sol <= 101` (10 Sols)

**Problem:** "Cannot find symbol" error for loop variable
- ✅ **Solution:** Loop variable scope issue
- Loop counter variables declared in `for (int i = 0; ...)` only exist inside the loop
- If you need the variable after the loop, declare it before the loop
- Example: `int sol;` before the loop, then `for (sol = 92; ...)`

**Problem:** "Output shows wrong accumulated total"
- ✅ **Solution:** Accumulator not initialized or updated correctly
- Accumulators must be initialized to 0 BEFORE the loop
- Must be updated INSIDE the loop (e.g., `total += value`)
- Calculate averages AFTER the loop completes

**Problem:** "Nested loop doesn't scan all positions"
- ✅ **Solution:** Check both loop conditions and variable names
- Inner and outer loops must use DIFFERENT variable names
- Verify total iterations: outer count × inner count
- Example: 4 rows × 5 columns = 20 positions

### Understanding Loop Logic

**Question:** "When should I use while vs for?"
- **while loops:** Use when:
  - You don't know how many iterations in advance
  - Condition-based iteration (e.g., "while temperature is unsafe")
  - Countdown sequences feel natural
- **for loops:** Use when:
  - You know exact number of iterations
  - Counting through a range (e.g., Sol 92 to 101)
  - Iteration variable needs initialization, condition, AND increment

**Question:** "What's the accumulator pattern?"
- **Three steps:**
  1. **Initialize** before the loop (usually to 0)
  2. **Update** inside the loop (add/accumulate each value)
  3. **Use** after the loop (calculate average, display total)
- Example: `total = 0;` → loop: `total += value;` → after: `average = total / count;`

**Question:** "How do nested loops work?"
- **Execution order:** For EACH outer loop iteration, inner loop completes ALL its iterations
- Example: `for (row=1; row<=3; row++)` with `for (col=1; col<=4; col++)`
  - Row 1: Col goes 1,2,3,4 (4 iterations)
  - Row 2: Col goes 1,2,3,4 (4 iterations)
  - Row 3: Col goes 1,2,3,4 (4 iterations)
  - Total: 3 × 4 = 12 iterations
- **Must use different variable names** for outer and inner loops!

---

## What's Next: Lesson 4 Preview

After mastering loops, you'll learn about **arrays and collections** in Lesson 4. You'll teach the rover to:
- Store multiple sensor readings in arrays
- Process collections of data efficiently
- Use enhanced for-each loops for array iteration
- Manage lists of mission objectives

Loops (Lesson 3) are essential for arrays (Lesson 4) because you'll use loops to iterate through array elements and process collections of data!

---

## Mission Progress

**Lesson 1:** ✅ You learned to **store** sensor data in variables
**Lesson 2:** ✅ You learned to **make decisions** based on that data
**Lesson 3:** 🎯 You're learning to **repeat** operations efficiently with loops
**Lesson 4:** 🔜 You'll learn to **organize** multiple values in arrays

Each lesson builds on the previous ones. You're now at the point where you can write programs that store data, make decisions, and repeat operations - the core of all programming!

---

## Getting Help

### If You're Stuck

1. **Read the TODO hints** - they often contain the answer
2. **Study the reference implementation** - find similar code
3. **Check lesson03.md** - concept explanations with loop examples
4. **Review expected output** - what should your code produce?
5. **Try the solution** - but only after attempting yourself!

### Learning Resources

- **Mars Mission Context:** All examples relate to real rover operations
- **Loop Type Comparison:** In lesson03.md "Choosing Loop Types" section
- **Accumulator Pattern Guide:** In lesson03.md "Accumulator Pattern" section
- **Common Pitfalls:** In lesson03.md "Common Pitfalls" section (all 6 pitfalls covered)
- **Nested Loop Execution:** In lesson03.md "Nested Loops" section with tracing examples

---

## Celebrate Your Progress! 🎉

Completing this lesson means you can now:
- Make the Mars rover perform repetitive tasks automatically
- Process data over extended time periods efficiently
- Combine loops with variables and conditionals for complex operations
- Write professional iterative code used in all real systems

**You've mastered the three fundamental programming structures:**
1. **Sequential execution** (code runs line by line)
2. **Selection** (if/else statements from Lesson 2)
3. **Iteration** (loops from Lesson 3)

With these three structures, you can solve ANY programming problem! This is the foundation of computational thinking.

Keep going - you're making excellent progress on your Mars mission! 🚀

---

*Mars Mission Programming Academy - Lesson 3*
*Building Autonomous Iterative Systems*
