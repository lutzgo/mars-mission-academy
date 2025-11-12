# Lesson Template for Mars Mission Programming Academy

## Overview

This directory contains template files for creating new lessons in the Mars Mission Programming Academy. Use these templates to ensure consistency, quality, and adherence to established patterns across all lessons.

**Purpose:** Provide a reusable structure that makes lesson creation faster and ensures all lessons follow the same high-quality standards.

**Reference Model:** All templates are based on the completed and tested structure of Lesson 1 (Variables and Sensor Data).

---

## Template Files

### Documentation Templates

1. **NAMING_CONVENTIONS.md**
   - Comprehensive file naming standards
   - Rules for student work, reference, and solution files
   - Directory naming conventions
   - Common mistakes to avoid
   - Verification checklist

2. **LESSON_CREATION_GUIDE.md**
   - Step-by-step instructions for creating a new lesson
   - 10-step process from setup to documentation
   - Tips and best practices
   - Troubleshooting guide
   - Complete example walkthrough

3. **README_TEMPLATE.md**
   - Template for lesson README files
   - Includes all standard sections with placeholders
   - Quick start checklist
   - Exercise progression guide
   - Troubleshooting tips
   - File listing structure

4. **lessonNN_TEMPLATE.md**
   - Template for lesson content files
   - Mission context framework
   - "How to Complete This Lesson" section
   - Concept explanation structure
   - Exercise description format
   - Reflection question patterns

### Code Templates

5. **ExerciseNN_TEMPLATE.java**
   - Template for student exercise files
   - Header comment with PROGRESSION section
   - Section structure with TODO markers
   - Expected output format
   - Usage notes

6. **ReferenceName_REFERENCE_ONLY_TEMPLATE.java**
   - Template for reference implementation files
   - Teaching-focused comment structure
   - Section organization
   - Student notes format
   - Comprehensive documentation pattern

### Configuration Template

7. **package.bluej.template**
   - BlueJ project configuration template
   - 2x2 exercise grid positioning
   - Reference file separation
   - Documentation positioning
   - Detailed usage notes with coordinate reference

---

## Quick Start: Creating a New Lesson

### 1. Prepare
- [ ] Identify lesson number (e.g., 02, 03, 04)
- [ ] Choose topic and create descriptive name
- [ ] Review Lesson 1 as reference example
- [ ] Read LESSON_CREATION_GUIDE.md thoroughly

### 2. Copy Template Files
```bash
# Create lesson directory
mkdir -p /lessons/lesson-NN-descriptive-name/
mkdir -p /solutions/lesson-NN-descriptive-name/

# Copy template files to lesson directory
cp /docs/lesson-template/*.java /lessons/lesson-NN-descriptive-name/
cp /docs/lesson-template/*.md /lessons/lesson-NN-descriptive-name/
cp /docs/lesson-template/package.bluej.template /lessons/lesson-NN-descriptive-name/package.bluej
```

### 3. Rename and Customize
- Rename `lessonNN_TEMPLATE.md` → `lessonNN.md` (use actual number)
- Rename `README_TEMPLATE.md` → `README.md`
- Rename `ExerciseNN_TEMPLATE.java` → `Exercise01.java` (create copies for 02, 03, 04)
- Rename `ReferenceName_REFERENCE_ONLY_TEMPLATE.java` → `YourClassName_REFERENCE_ONLY.java`

### 4. Follow the Guide
- Work through LESSON_CREATION_GUIDE.md step by step
- Fill in all [PLACEHOLDER] text with actual content
- Configure package.bluej with correct file names
- Test in BlueJ after each major step

---

## File Naming Standards (Summary)

**Student Exercise Files:**
- Format: `ExerciseNN.java` (NN = 01, 02, 03, 04)
- Example: `Exercise01.java`, `Exercise02.java`
- Location: Lesson root directory

**Reference Implementation:**
- Format: `DescriptiveName_REFERENCE_ONLY.java`
- Example: `MarsRoverSensors_REFERENCE_ONLY.java`
- Location: Lesson root directory

**Solution Files:**
- Format: `ExerciseNN_Solution.java` or `ClassName_Solution.java`
- Example: `Exercise01_Solution.java`
- Location: `/solutions/lesson-NN-name/` directory

**Documentation:**
- `README.md` - Quick start guide
- `lessonNN.md` - Complete lesson content (NN = 01, 02, 03)
- `package.bluej` - BlueJ configuration

**Directories:**
- Format: `lesson-NN-descriptive-name` (kebab-case)
- Example: `lesson-02-conditionals-and-decisions`

See NAMING_CONVENTIONS.md for complete details.

---

## Template Structure Explained

### Why These Templates?

1. **Consistency:** All lessons follow the same structure
2. **Quality:** Templates include best practices and proven patterns
3. **Efficiency:** Faster lesson creation with less reinventing
4. **Student Experience:** Predictable structure helps students learn
5. **Maintainability:** Easier to update and improve lessons

### Key Design Principles

**Student-Centric:**
- Exercise files prominent in BlueJ (2x2 grid at top-left)
- Clear progression guidance (in docs and code comments)
- Reference files clearly marked as "REFERENCE_ONLY"
- Helpful TODO markers with specific instructions

**Educational Best Practices:**
- Progressive difficulty (easy → medium → hard)
- Multiple learning reinforcement (docs, code, questions)
- Hands-on experiments in reflection questions
- Mars mission context for engagement

**Technical Standards:**
- BlueJ 5.x+ compatibility
- Two-digit numbering for proper sorting
- Root directory placement for visibility
- Standardized file naming conventions

---

## Using the Templates

### For Each Template File:

1. **Read the template header** - Understand its purpose
2. **Identify [PLACEHOLDER] text** - All uppercase in brackets
3. **Replace with actual content** - Maintain formatting and structure
4. **Delete usage notes** - Remove "TEMPLATE USAGE NOTES" sections
5. **Test the result** - Compile, run, verify

### Common Placeholders:

- `[NN]` - Lesson number (01, 02, 03)
- `[LESSON TITLE]` - Descriptive lesson title
- `[CLASS NAME]` - Reference class name
- `[SECTION NAME]` - Descriptive section header
- `[EXERCISE TITLE]` - Exercise-specific title
- `[PLACEHOLDER]` - Generic content placeholder

### Customization Guidelines:

**DO:**
- Adapt content to your specific lesson topic
- Add lesson-specific troubleshooting tips
- Adjust time estimates based on complexity
- Include relevant Mars mission scenarios
- Use engaging, conversational tone

**DON'T:**
- Remove standard sections without good reason
- Skip the "How to Complete This Lesson" section
- Forget to update all placeholder text
- Change fundamental structure or naming
- Omit progression guidance

---

## Reference Example: Lesson 1

For a complete, working example of how templates should be used, see:

**Location:** `/lessons/lesson-01-variables-and-sensor-data/`

**Files to Study:**
- `README.md` - Quick start guide implementation
- `lesson01.md` - Lesson content implementation
- `Exercise01.java` through `Exercise04_Extension.java` - Exercise implementation
- `MarsRoverSensors_REFERENCE_ONLY.java` - Reference implementation
- `package.bluej` - BlueJ configuration

**What to Notice:**
- How placeholders were filled with actual content
- Progression guidance in multiple places
- Mars mission narrative integration
- Engaging reflection question format
- Clear TODO marker structure
- Expected output formatting

---

## Quality Checklist

Before considering a lesson complete, verify:

### Structure
- [ ] All files named according to conventions
- [ ] Files in correct directories (lesson root vs. solutions)
- [ ] package.bluej configured with all files
- [ ] Two-digit numbering used throughout

### Content
- [ ] README.md Quick Start Checklist complete
- [ ] lessonNN.md "How to Complete This Lesson" section included
- [ ] All exercises have PROGRESSION comments
- [ ] Reflection questions use engaging format
- [ ] Mars mission context integrated throughout

### Functionality
- [ ] All exercise files compile without errors
- [ ] All solution files compile and run correctly
- [ ] Expected output matches actual output
- [ ] Reference implementation demonstrates all concepts

### Student Experience
- [ ] Progression clear from multiple sources
- [ ] TODO markers specific and actionable
- [ ] Difficulty increases progressively
- [ ] Files appear correctly in BlueJ
- [ ] Exercise files prominent at top-left

### Documentation
- [ ] All [PLACEHOLDER] text replaced
- [ ] All file references accurate
- [ ] No broken links
- [ ] Template usage notes deleted
- [ ] Troubleshooting tips relevant to lesson

---

## Support and Resources

**Getting Help:**
1. Read LESSON_CREATION_GUIDE.md for step-by-step instructions
2. Review NAMING_CONVENTIONS.md for file naming questions
3. Study Lesson 1 as working example
4. Check template usage notes in each file

**Best Practices:**
- Start with lesson content before creating exercises
- Test frequently in BlueJ during development
- Get feedback from others if possible
- Follow patterns from Lesson 1 when in doubt

**Common Issues:**
- Files not appearing in BlueJ → Check they're in lesson root directory
- Wrong positioning → Verify package.bluej coordinates
- Compilation errors → Check syntax and completeness
- Confusing progression → Add more guidance in multiple places

---

## Template Maintenance

**Version:** 1.0
**Last Updated:** 2025-10-26
**Based On:** Lesson 1 (Variables and Sensor Data)

**Future Updates:**
These templates will be updated as we learn from creating additional lessons. Check back for improvements and new best practices.

**Feedback:**
If you find issues with templates or have suggestions for improvement, document them for future template updates.

---

## Files in This Directory

```
/docs/lesson-template/
├── README.md                                  # This file
├── NAMING_CONVENTIONS.md                       # File naming standards
├── LESSON_CREATION_GUIDE.md                    # Step-by-step creation guide
├── README_TEMPLATE.md                          # Lesson README template
├── lessonNN_TEMPLATE.md                        # Lesson content template
├── ExerciseNN_TEMPLATE.java                    # Exercise file template
├── ReferenceName_REFERENCE_ONLY_TEMPLATE.java  # Reference implementation template
└── package.bluej.template                      # BlueJ configuration template
```

**Total Template Files:** 8 (2 guides + 5 templates + 1 config)

---

## Next Steps

1. **Read LESSON_CREATION_GUIDE.md** for complete instructions
2. **Review NAMING_CONVENTIONS.md** for file naming rules
3. **Study Lesson 1** in `/lessons/lesson-01-variables-and-sensor-data/`
4. **Plan your lesson** (topic, concepts, exercises)
5. **Copy and adapt templates** for your new lesson
6. **Test thoroughly** before finalizing
7. **Update main documentation** when complete

---

**Ready to create your first lesson?** Start with LESSON_CREATION_GUIDE.md!

---
