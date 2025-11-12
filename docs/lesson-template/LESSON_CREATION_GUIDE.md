# Lesson Creation Guide

## Overview

This guide provides step-by-step instructions for creating new lessons in the Mars Mission Programming Academy using the lesson template structure. Follow these steps to ensure consistency and quality across all lessons.

## Prerequisites

Before creating a new lesson, ensure you have:
- [ ] Identified the lesson number and topic
- [ ] Outlined the core concepts to teach
- [ ] Planned 3-4 exercises with increasing difficulty
- [ ] Prepared a complete reference implementation
- [ ] Reviewed Lesson 1 as an example

---

## Step 1: Copy Template Structure

1. Navigate to `/docs/lesson-template/`
2. Identify your new lesson number (e.g., 02, 03, 04)
3. Create new lesson directory:
   ```bash
   mkdir -p /lessons/lesson-NN-descriptive-name/
   mkdir -p /solutions/lesson-NN-descriptive-name/
   ```
   Replace `NN` with your two-digit lesson number and `descriptive-name` with a kebab-case topic description

4. Copy template files to new lesson directory (you'll rename them in Step 2)

**Example:**
```bash
mkdir -p /lessons/lesson-02-conditionals-and-decisions/
mkdir -p /solutions/lesson-02-conditionals-and-decisions/
```

---

## Step 2: Rename Template Files

Rename the template files to match your lesson:

1. **Lesson content file:**
   - `lessonNN_TEMPLATE.md` → `lesson02.md` (use your lesson number)

2. **Exercise files:**
   - `ExerciseNN_TEMPLATE.java` → `Exercise01.java`
   - Create copies for Exercise02, Exercise03, Exercise04 as needed

3. **Reference implementation:**
   - `ReferenceName_REFERENCE_ONLY_TEMPLATE.java` → `YourClassName_REFERENCE_ONLY.java`
   - Example: `ConditionalLogic_REFERENCE_ONLY.java`

4. **BlueJ configuration:**
   - `package.bluej.template` → `package.bluej`

5. **README:**
   - `README_TEMPLATE.md` → `README.md`

**Tip:** Keep consistent naming across all files!

---

## Step 3: Configure package.bluej

The package.bluej file controls how files appear in BlueJ's class diagram.

1. Open `package.bluej` in a text editor

2. Update `package.numTargets` to match your total number of files
   - Count: exercise files + reference files + documentation files
   - Example: 4 exercises + 1 reference + 2 docs = 7 targets

3. Configure exercise file positions (2x2 grid layout):
   ```
   target1.name=Exercise01
   target1.x=50
   target1.y=50

   target2.name=Exercise02
   target2.x=230
   target2.y=50

   target3.name=Exercise03
   target3.x=50
   target3.y=150

   target4.name=Exercise04
   target4.x=230
   target4.y=150
   ```

4. Configure reference file position (separated on right):
   ```
   target5.name=YourClassName_REFERENCE_ONLY
   target5.x=450
   target5.y=50
   target5.width=240
   ```

5. Configure documentation positions:
   ```
   target6.name=README.md
   target6.x=10
   target6.y=90

   target7.name=lessonNN.md
   target7.x=140
   target7.y=90
   ```

**Important:**
- Use filename WITHOUT .java extension for target names
- For wider names like "Exercise04_Extension", increase target width to 180-240

---

## Step 4: Write Lesson Content

Open `lessonNN.md` and fill in the template placeholders:

1. **Update lesson title and mission context**
   - Replace [LESSON TITLE] with your topic
   - Replace [MISSION CONTEXT] with engaging narrative

2. **Write "How to Complete This Lesson" section**
   - List all exercises with difficulty levels
   - Include estimated time for each
   - Specify prerequisites
   - Follow the format from Lesson 1

3. **Write concept explanation sections**
   - Break down the topic into digestible sections
   - Use examples related to Mars mission
   - Include code snippets
   - Explain WHY, not just WHAT

4. **Create engaging reflection questions**
   - Use conversational tone
   - Include "Experiment:", "Challenge:", "Think about:" prompts
   - Provide hands-on code snippets to try
   - Relate to Mars mission context
   - Use formatting (bold, italics, code blocks)

**Example Question Format:**
```markdown
### Question 1: [Descriptive Title]

**Challenge:** [Main question]

Think about:
- [Sub-question 1]
- **Experiment:** [Hands-on activity with code]
- [Sub-question 2]

*Hint: [Helpful tip]*
```

---

## Step 5: Create Exercises

For each exercise file (Exercise01.java through Exercise04.java):

1. **Write the header comment:**
   ```java
   /**
    * Exercise N: [Title]
    *
    * PROGRESSION: This is Exercise N of [X]. [Prerequisite instruction]
    *              After completing this, move on to [NextExercise].
    *
    * Mission Context: [1-2 sentences describing scenario]
    *
    * Task: [Clear description of what student should do]
    *
    * Learning Focus:
    * - [Skill 1]
    * - [Skill 2]
    * - [Skill 3]
    *
    * @author Mars Mission Programming Academy
    * @version 1.0
    */
   ```

2. **Create section headers with TODO markers:**
   ```java
   // ===================================================================
   // SECTION 1: [SECTION NAME]
   // ===================================================================
   // [Explanation of what this section does]

   // TODO: [Exercise N.1] [Specific instruction]


   // TODO: [Exercise N.2] [Specific instruction]
   ```

3. **Add expected output comment:**
   ```java
   /*
    * EXPECTED OUTPUT (when all TODOs are completed):
    * ================================================
    * [Exact output student should see]
    */
   ```

4. **Test the exercise:**
   - Compile to ensure no syntax errors
   - Verify TODO markers are clear
   - Test that completed version produces expected output

---

## Step 6: Create Reference Implementation

Create your reference implementation file (e.g., `ClassName_REFERENCE_ONLY.java`):

1. **Write comprehensive header:**
   ```java
   /**
    * [Class Name] - REFERENCE IMPLEMENTATION
    * Lesson N: [Topic]
    *
    * NOTE: This is a teaching example. Study this code to learn concepts,
    * then complete the exercise files (Exercise01-04.java) to practice!
    *
    * [Description of what this class demonstrates]
    *
    * @author Mars Mission Programming Academy
    * @version 1.0
    */
   ```

2. **Implement complete, working code:**
   - Demonstrate ALL concepts from the lesson
   - Include comprehensive comments explaining WHY, not just WHAT
   - Use meaningful variable names
   - Follow Java best practices

3. **Add explanatory comments:**
   - Explain each major section
   - Highlight key concepts
   - Point out common pitfalls
   - Relate to Mars mission context

4. **Test thoroughly:**
   - Compile and run
   - Verify output is correct
   - Ensure it demonstrates all lesson concepts

---

## Step 7: Create Solutions

For each exercise, create a solution file in `/solutions/lesson-NN-name/`:

1. **Complete all TODO markers** from the exercise file

2. **Add solution notes:**
   ```java
   /*
    * SOLUTION NOTES:
    * ===============
    * [Explanation of approach]
    * [Key concepts demonstrated]
    * [Common mistakes to avoid]
    */
   ```

3. **Verify solution:**
   - Compile successfully
   - Produces expected output
   - Follows best practices

4. **Create reference solution** (if applicable):
   - Copy reference implementation to solutions directory
   - Name it `ClassName_Solution.java`

---

## Step 8: Update README

Open `README.md` and fill in the template:

1. **Update Quick Start Checklist:**
   - Replace [NN] with lesson number
   - List all exercise files

2. **Update "Files in This Lesson" section:**
   - List all exercise files with brief descriptions
   - List reference implementation
   - List documentation files

3. **Complete "Exercise Progression" section:**
   - Number exercises 1, 2, 3, 4
   - Add brief description for each
   - Indicate optional/extension exercises

4. **Add lesson-specific troubleshooting tips:**
   - Common errors students might encounter
   - Solutions to typical problems
   - Links to helpful resources

5. **Verify all links and references work**

---

## Step 9: Test the Lesson

Before considering the lesson complete, thoroughly test it:

1. **Test in BlueJ:**
   - [ ] Open the lesson directory in BlueJ
   - [ ] Verify all 7 files appear in class diagram
   - [ ] Verify exercise files positioned at top-left in grid
   - [ ] Verify reference file clearly separated on right
   - [ ] Verify documentation accessible
   - [ ] No BlueJ errors when opening project

2. **Test as a student:**
   - [ ] Read README.md - is progression clear?
   - [ ] Read lessonNN.md - are concepts well explained?
   - [ ] Open Exercise01.java - is it clear what to do?
   - [ ] Progression obvious from code comments?
   - [ ] Can complete Exercise01 following instructions?

3. **Test all exercises:**
   - [ ] All exercise files compile without errors
   - [ ] TODO markers are clear and specific
   - [ ] Expected output comments are accurate
   - [ ] Progression from easy to hard is logical

4. **Test solutions:**
   - [ ] All solution files compile
   - [ ] Solutions produce expected output
   - [ ] Solutions demonstrate best practices
   - [ ] Solution notes are helpful

5. **Test reference implementation:**
   - [ ] Compiles and runs correctly
   - [ ] Demonstrates all lesson concepts
   - [ ] Comments are comprehensive
   - [ ] Filename clearly indicates REFERENCE_ONLY

6. **Verify naming conventions:**
   - [ ] All files follow naming standards
   - [ ] Two-digit numbering used throughout
   - [ ] Suffixes applied correctly (_REFERENCE_ONLY, _Solution)
   - [ ] Directory names use kebab-case

---

## Step 10: Update Main Documentation

Once the lesson is complete and tested:

1. **Update main project README.md:**
   - Add lesson to curriculum overview
   - Update lesson count
   - Add lesson to table of contents

2. **Link from previous lesson:**
   - Update previous lesson's README to link to new lesson
   - Update lesson progression documentation

3. **Update project status:**
   - Mark lesson as complete in project tracking
   - Document any known issues or future improvements

4. **Create changelog entry:**
   - Document new lesson creation
   - Note key concepts covered
   - Record any special features or challenges

---

## Tips and Best Practices

### Content Creation
- **Start with concepts:** Write lesson content before exercises
- **Build progressively:** Each exercise should build on previous ones
- **Test frequently:** Compile and test after each section
- **Use examples:** Relate everything to Mars mission context
- **Be consistent:** Follow patterns from Lesson 1

### Exercise Design
- **Start simple:** Exercise01 should be very basic
- **Increase difficulty:** Each exercise should be slightly harder
- **Clear instructions:** TODO markers should be specific and actionable
- **Expected output:** Always include expected output for verification
- **Optional extensions:** Exercise04 can be optional/advanced

### Documentation
- **Be conversational:** Write as if speaking to the student
- **Encourage experimentation:** Use prompts like "Try this!", "Experiment:", "Challenge:"
- **Use formatting:** Bold, italics, code blocks for emphasis
- **Check links:** Verify all file references and links work
- **Proofread:** Check spelling, grammar, clarity

### Testing
- **Test as student:** Put yourself in beginner's shoes
- **Check BlueJ:** Verify visual layout is logical
- **Compile everything:** Ensure no syntax errors
- **Verify output:** Check expected vs. actual output
- **Get feedback:** Have someone else review if possible

---

## Troubleshooting

### Problem: Files don't appear in BlueJ class diagram
**Solution:**
- Ensure files are in lesson root directory (not subdirectory)
- Check package.bluej has correct target count
- Verify target names match filenames without extensions

### Problem: Files appear in wrong positions
**Solution:**
- Check x and y coordinates in package.bluej
- Recommended starting positions: exercises at (50,50), reference at (450,50)
- Maintain consistent spacing (180 pixels between columns)

### Problem: Exercise too difficult for students
**Solution:**
- Add more TODO markers to break task into smaller steps
- Add more explanatory comments
- Provide hints or examples
- Consider moving concept to later exercise

### Problem: Lesson content too dry or boring
**Solution:**
- Add Mars mission narrative elements
- Include "Experiment" and "Challenge" prompts
- Use conversational tone
- Add hands-on activities
- Relate concepts to real-world scenarios

---

## Quick Reference Checklist

Use this when creating a new lesson:

**Setup:**
- [ ] Created lesson directory with correct naming
- [ ] Created solutions directory
- [ ] Copied template files

**Configuration:**
- [ ] Renamed all template files
- [ ] Configured package.bluej with correct target count
- [ ] Set file positions for proper layout

**Content:**
- [ ] Wrote lesson content (lessonNN.md)
- [ ] Created 3-4 exercises with TODO markers
- [ ] Created reference implementation
- [ ] Created all solution files
- [ ] Updated README.md

**Testing:**
- [ ] All files compile without errors
- [ ] BlueJ displays files correctly
- [ ] Progression is clear from multiple sources
- [ ] Solutions produce expected output
- [ ] Tested as if student completing lesson

**Documentation:**
- [ ] Updated main project README
- [ ] Linked from previous lesson
- [ ] Verified all naming conventions followed
- [ ] Created changelog entry

---

## Example: Creating Lesson 2

Here's a concrete example of creating Lesson 2 on Conditionals:

```bash
# Step 1: Create directories
mkdir -p /lessons/lesson-02-conditionals-and-decisions/
mkdir -p /solutions/lesson-02-conditionals-and-decisions/

# Step 2: Copy and rename files
# (Copy template files and rename appropriately)

# Step 3: Configure package.bluej
# Set package.numTargets=7
# Configure Exercise01-04, ConditionalLogic_REFERENCE_ONLY, README.md, lesson02.md

# Step 4: Write lesson02.md
# Cover if statements, if-else, nested conditionals, comparison operators

# Step 5: Create exercises
# Exercise01: Basic if statements
# Exercise02: if-else branches
# Exercise03: Nested conditionals
# Exercise04: Complex decision logic (extension)

# Step 6: Create ConditionalLogic_REFERENCE_ONLY.java
# Demonstrate all conditional concepts

# Step 7: Create solutions
# Exercise01_Solution.java through Exercise04_Solution.java
# ConditionalLogic_Solution.java

# Step 8: Update README.md
# List all files, describe progression

# Step 9: Test thoroughly
# Open in BlueJ, complete exercises, verify everything works

# Step 10: Update main documentation
# Add to project README, link from Lesson 1
```

---

## Additional Resources

- **Reference Model:** See `lessons/lesson-01-variables-and-sensor-data/` for complete example
- **Naming Standards:** See `NAMING_CONVENTIONS.md` in this directory
- **BlueJ Documentation:** BlueJ 5.x user manual for project configuration
- **Template Files:** All template files available in `/docs/lesson-template/`

---

Last Updated: 2025-10-26
