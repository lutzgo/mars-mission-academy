# Troubleshooting Guide

This guide covers common errors and issues you might encounter while working through the Mars Mission Programming Academy lessons.

## Table of Contents

1. [How to Read Error Messages](#how-to-read-error-messages)
2. [Common Compilation Errors](#common-compilation-errors)
3. [BlueJ-Specific Issues](#bluej-specific-issues)
4. [Runtime Issues](#runtime-issues)
5. [Frequently Asked Questions](#frequently-asked-questions)

---

## How to Read Error Messages

Error messages might look scary at first, but they're actually trying to help you! Here's how to decode them:

### Anatomy of a Java Error Message

```
Exercise01.java:15: error: cannot find symbol
        System.out.println(temperature);
                           ^
  symbol:   variable temperature
  location: class Exercise01
1 error
```

**Breaking it down:**

1. **File and line number:** `Exercise01.java:15` - tells you exactly where the error is
2. **Error type:** `error: cannot find symbol` - describes what's wrong
3. **Code snippet:** Shows the line with the error
4. **Caret (^):** Points to the exact location of the problem
5. **Additional details:** Explains what symbol was expected or missing
6. **Error count:** Total number of errors found

### How to Fix Errors

1. **Read the first error first** - fixing it might resolve subsequent errors
2. **Check the line number** - go to that exact line in your code
3. **Look at the error type** - this tells you the category of problem
4. **Read the details** - they often tell you exactly what's wrong
5. **Fix and recompile** - make the correction and try compiling again

**Pro Tip:** Sometimes one error can cause many error messages. Always fix the first error and recompile before tackling the rest!

---

## Common Compilation Errors

### 1. "Cannot find symbol" - Variable not found

**Example Error:**
```
error: cannot find symbol
        System.out.println(temperatur);
                           ^
  symbol:   variable temperatur
```

**What it means:**
Java doesn't know what `temperatur` is. You either haven't declared the variable or you misspelled it.

**Common Causes:**
- Typo in variable name (`temperatur` instead of `temperature`)
- Variable name is case-sensitive (`Temperature` ≠ `temperature`)
- Forgot to declare the variable before using it
- Variable declared inside a different scope

**How to Fix:**

**Problem:** Misspelled variable name
```java
// WRONG - typo in variable name
double temperature = -45.3;
System.out.println(temperatur);  // Error!

// CORRECT
double temperature = -45.3;
System.out.println(temperature);  // Works!
```

**Problem:** Variable not declared
```java
// WRONG - using temperature before declaring it
System.out.println(temperature);  // Error!
double temperature = -45.3;

// CORRECT - declare before using
double temperature = -45.3;
System.out.println(temperature);  // Works!
```

---

### 2. "Missing semicolon" or "';' expected"

**Example Error:**
```
error: ';' expected
        double temperature = -45.3
                                  ^
```

**What it means:**
Every statement in Java must end with a semicolon (`;`). You forgot to add one.

**How to Fix:**

```java
// WRONG - missing semicolon
double temperature = -45.3

// CORRECT
double temperature = -45.3;
```

**Common Places to Forget Semicolons:**
- After variable declarations: `int day = 42;`
- After assignments: `temperature = -50.0;`
- After method calls: `System.out.println("Hello");`

**Note:** You DON'T need semicolons after curly braces `}` or in method/class headers!

---

### 3. "Incompatible types" - Type mismatch

**Example Error:**
```
error: incompatible types: String cannot be converted to int
        int missionDay = "42";
                         ^
```

**What it means:**
You're trying to store the wrong type of data in a variable. For example, trying to put text in a number variable.

**How to Fix:**

```java
// WRONG - storing a String in an int variable
int missionDay = "42";  // Error! "42" is text, not a number

// CORRECT - remove the quotes to make it a number
int missionDay = 42;

// WRONG - storing a decimal in an int variable
int temperature = -45.3;  // Error! -45.3 has a decimal point

// CORRECT - use double for decimals
double temperature = -45.3;
```

**Type Matching Quick Reference:**
- `int` - whole numbers WITHOUT quotes: `42`, `-15`, `0`
- `double` - decimal numbers WITHOUT quotes: `-45.3`, `650.0`, `95.2`
- `String` - text WITH quotes: `"ROVER-TEMP-01"`, `"Mars"`
- `boolean` - true or false WITHOUT quotes: `true`, `false`

---

### 4. "Cannot find symbol" - Method not found

**Example Error:**
```
error: cannot find symbol
        System.out.printline("Temperature: " + temperature);
                   ^
  symbol:   method printline(String)
```

**What it means:**
You misspelled a method name. Java methods are case-sensitive!

**How to Fix:**

```java
// WRONG - misspelled method name
System.out.printline("Temperature: " + temperature);  // Error!

// CORRECT
System.out.println("Temperature: " + temperature);  // Works!
```

**Common Misspellings:**
- `printline` → `println` (correct)
- `Println` → `println` (correct - lowercase 'p')
- `print_line` → `println` (correct - no underscore)

---

### 5. "Class, interface, or enum expected"

**Example Error:**
```
error: class, interface, or enum expected
}
^
```

**What it means:**
Usually means you have extra or mismatched curly braces `{ }`.

**How to Fix:**

Check that:
- Every opening brace `{` has a matching closing brace `}`
- Braces are in the right places (after class declaration, after method declaration)
- You didn't accidentally delete or add a brace

**Visual Tip:** Most editors (including BlueJ) highlight matching braces when you click on them. Use this to verify pairs!

---

### 6. "Variable might not have been initialized"

**Example Error:**
```
error: variable temperature might not have been initialized
        System.out.println(temperature);
                           ^
```

**What it means:**
You declared a variable but didn't give it a value before trying to use it.

**How to Fix:**

```java
// WRONG - declared but not initialized
double temperature;
System.out.println(temperature);  // Error!

// CORRECT - declare AND initialize
double temperature = -45.3;
System.out.println(temperature);  // Works!
```

**Best Practice:** Always initialize variables when you declare them (especially in these lessons).

---

### 7. "Illegal start of expression"

**Example Error:**
```
error: illegal start of expression
        System.out.println(temperature)
```

**What it means:**
Usually caused by missing or misplaced punctuation, or trying to use a keyword incorrectly.

**Common Causes:**
- Missing semicolon on previous line
- Extra or missing curly brace
- Keyword used as a variable name
- Missing closing quote on a string

**How to Fix:**
- Check the line above the error for missing semicolon
- Count your opening `{` and closing `}` braces
- Make sure all strings have both opening and closing quotes

---

## BlueJ-Specific Issues

### Class Not Appearing in Class Diagram

**Problem:** You've added a Java file but it doesn't show up in the BlueJ class diagram.

**Solutions:**

1. **Check the file is in the right directory:**
   - The `.java` file must be in the same folder as `package.bluej`
   - Use your file manager to verify the location

2. **Verify the filename matches the class name:**
   - If your class is `public class Exercise01`, the file MUST be named `Exercise01.java`
   - Names are case-sensitive!

3. **Refresh the project:**
   - Close the project: **Project** > **Close**
   - Reopen the project: **Project** > **Open Project...**

4. **Check for compilation errors:**
   - Try to compile the file: **Compile** button in toolbar
   - If there are errors, fix them and the class will appear

---

### Class Has Diagonal Stripes

**What it means:** The class has changed since the last compilation, or hasn't been compiled yet.

**How to Fix:**
- Click the **Compile** button in the toolbar, or
- Press **Ctrl+K** (Windows/Linux) or **Cmd+K** (macOS)

This is normal! The stripes are just telling you that you need to recompile before running.

---

### Changes Don't Appear When Running Code

**Problem:** You modified your code but when you run it, the output hasn't changed.

**Solution:**
**Always compile before running!** BlueJ runs the previously compiled version, not your latest edits.

**Steps:**
1. Make your code changes
2. **Save the file** (Ctrl+S or Cmd+S)
3. **Compile** (click Compile button or Ctrl+K / Cmd+K)
4. **Run** (right-click class, select void main)

---

### Terminal Window Not Visible

**Problem:** You can't see the output from your `System.out.println()` statements.

**Solution:**
- Go to **View** menu
- Select **Show Terminal**
- The Terminal window should appear at the bottom of the main BlueJ window

If the Terminal is open but empty, make sure you've actually run the program (right-click class → void main).

---

### "Could not find or load main class"

**Problem:** BlueJ can't run your program.

**Possible Causes:**

1. **No main method:**
   - Make sure your class has: `public static void main(String[] args)`

2. **Wrong method signature:**
   - Must be exactly: `public static void main(String[] args)`
   - Check capitalization: `Main` is wrong, `main` is correct

3. **Class not compiled:**
   - Click **Compile** before trying to run

---

### "Exception in thread 'main'"

**Problem:** Your program compiled but crashed while running.

**Common in Lesson 1:**
This shouldn't happen in Lesson 1 since we're not doing complex operations. If you see this:

1. **Check for division by zero:**
   ```java
   // Will crash!
   int result = 10 / 0;
   ```

2. **Look at the error details** - they tell you which line caused the problem

3. **Double-check your calculations** - make sure you're not dividing by zero

---

## Runtime Issues

### Output Looks Wrong

**Problem:** Program runs but the output doesn't match what's expected.

**Debugging Steps:**

1. **Check your variable values:**
   - Print them individually to see what they contain
   - Example: `System.out.println("Debug - temperature: " + temperature);`

2. **Verify your calculations:**
   - Break complex calculations into smaller steps
   - Print intermediate results

3. **Check for integer division:**
   ```java
   // WRONG - integer division truncates decimals
   double average = (10 + 20 + 30) / 3;  // Result: 20.0 (should be 20.0, but be careful!)

   // BETTER - use decimal point to force double division
   double average = (10 + 20 + 30) / 3.0;  // Result: 20.0
   ```

4. **Look for typos in strings:**
   ```java
   // WRONG - missing space
   System.out.println("Temperature:" + temperature);  // Output: Temperature:-45.3

   // CORRECT
   System.out.println("Temperature: " + temperature);  // Output: Temperature: -45.3
   ```

---

### Numbers Look Wrong in Output

**Problem:** Numbers have too many or too few decimal places.

**This is normal in Lesson 1!** Java shows numbers exactly as stored. For example:
- `650.0` is correct for a double, even though you might prefer `650`
- `-45.33333333333` is the actual result of certain divisions

**Note:** We'll learn to format numbers nicely in later lessons. For now, it's okay if they have extra decimal places!

---

## Frequently Asked Questions

### Do I need quotes around numbers?

**No!** Numbers should NOT have quotes:

```java
// CORRECT - numbers without quotes
int missionDay = 42;
double temperature = -45.3;

// WRONG - numbers with quotes (these are Strings, not numbers!)
int missionDay = "42";  // Error!
double temperature = "-45.3";  // Error!
```

**Use quotes only for text (Strings):**
```java
String sensorId = "ROVER-TEMP-01";  // Correct - this is text
```

---

### When do I use int vs. double?

**Use `int` for:**
- Whole numbers (no decimal point)
- Counts or quantities that can't be fractional
- Examples: mission day (42), number of sensors (3), year (2025)

**Use `double` for:**
- Numbers with decimal points
- Scientific measurements that need precision
- Examples: temperature (-45.3), pressure (650.5), percentage (95.2)

**Rule of Thumb:** If it could have a decimal point, use `double`. If it's always a whole number, use `int`.

---

### Why do I get a decimal when dividing integers?

**Problem:**
```java
int result = 10 / 3;  // Result is 3, not 3.333...
```

**Explanation:** When you divide two integers, Java gives you an integer result (it truncates/cuts off the decimal part).

**Solution - Use doubles:**
```java
double result = 10.0 / 3.0;  // Result is 3.3333...
// OR
double result = 10 / 3.0;    // Mixing int and double gives double result
```

**Best Practice:** When calculating averages or anything that might have decimals, use `.0` after at least one number:
```java
double average = (temp1 + temp2 + temp3) / 3.0;  // Correct!
```

---

### Can I use the same variable name twice?

**Not in the same scope!**

```java
// WRONG - declaring the same variable twice
double temperature = -45.3;
double temperature = -50.0;  // Error! Already declared

// CORRECT - declare once, then reassign
double temperature = -45.3;
temperature = -50.0;  // Works! Changing the value
```

**Note:** In Lesson 1, you typically declare each variable once and don't change it. But it's good to know the difference between declaration and assignment!

---

### What if I can't find my error?

**Systematic Debugging:**

1. **Read the error message carefully** - it usually tells you exactly what's wrong
2. **Check the line number** - go to that specific line
3. **Look at the line above** - sometimes the error is actually on the previous line
4. **Check for common mistakes:**
   - Missing semicolon
   - Misspelled variable name
   - Missing quotes around Strings
   - Wrong data type
5. **Compare with working example** - look at MarsRoverSensors.java for reference
6. **Start simple** - comment out code until it compiles, then add back line by line

**Still stuck?**
- Check the solution file to see the correct approach
- Review the lesson documentation (lesson01.md)
- Make sure you haven't skipped any TODO markers

---

### Why does BlueJ show different colors for variables?

BlueJ's syntax highlighting helps you read code:

- **Blue:** Keywords (like `int`, `double`, `String`, `public`, `static`)
- **Green:** Comments (lines starting with `//` or between `/* */`)
- **Red/Orange:** Strings (text in quotes)
- **Black:** Your code (variable names, values, etc.)

This is normal and helpful - it makes it easier to see the structure of your code!

---

### Do spaces matter in Java?

**Mostly no, but sometimes yes:**

**Spaces don't matter here (but they improve readability):**
```java
// All of these work:
int missionDay=42;
int missionDay = 42;
int   missionDay   =   42;

// But this is most readable:
int missionDay = 42;
```

**Spaces DO matter here:**
```java
// WRONG - can't have space in the middle of a keyword
pub lic class Exercise01  // Error!

// CORRECT
public class Exercise01
```

**Best Practice:** Follow the spacing style you see in the example code - it makes your code easier to read!

---

## Error Not Listed Here?

If you encounter an error that's not covered in this guide:

1. **Copy the exact error message** - you can search for it online
2. **Check the Getting Started guide** for setup-related issues: [docs/getting-started.md](/home/lgo/Pictures/Algorithmen/docs/getting-started.md)
3. **Review the lesson README** for lesson-specific tips
4. **Look at the solution file** to see the correct approach (but only after trying yourself!)
5. **Search online:** Many Java errors have been encountered before - search engines can help!

---

## Quick Reference - Common Fixes

| Error Message | Most Likely Cause | Quick Fix |
|--------------|-------------------|-----------|
| "cannot find symbol" | Typo or undeclared variable | Check spelling and capitalization |
| "';' expected" | Missing semicolon | Add `;` at end of line |
| "incompatible types" | Wrong data type | Use correct type (int/double/String) |
| Class has stripes | Not compiled | Click Compile button |
| No output shown | Terminal hidden | View → Show Terminal |
| Output unchanged | Forgot to compile | Save, compile, then run |
| "variable not initialized" | No value assigned | Add `= value` when declaring |

---

**Remember:** Every programmer encounters errors - even experienced ones! Errors are a normal part of learning to code. Each error you solve makes you a better programmer!

**Good luck with your Mars mission!**
