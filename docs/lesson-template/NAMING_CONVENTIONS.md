# Mars Mission Programming Academy - Naming Conventions

## Overview

This document establishes the file naming standards for all lessons in the Mars Mission Programming Academy. Consistent naming helps students immediately identify file purposes and prevents confusion about which files to edit.

## File Naming Standards

### Student Work Files (Exercises)

**Format:** `ExerciseNN.java` or `ExerciseNN_Description.java`

**Examples:**
- `Exercise01.java`
- `Exercise02.java`
- `Exercise03.java`
- `Exercise04_Extension.java`

**Rules:**
- Two-digit numbering (01, 02, 03, not 1, 2, 3)
- Starts with "Exercise" prefix
- Optional descriptive suffix after underscore (e.g., "_Extension")
- Located in lesson root directory (NOT in subdirectory)
- Must contain TODO markers for student completion
- Must have PROGRESSION comment in header

**Rationale:**
- Two-digit numbering ensures proper alphabetical sorting even with 10+ exercises
- "Exercise" prefix immediately identifies student work files
- Root directory location ensures visibility in BlueJ class diagram
- Numeric ordering creates clear progression (Exercise01 → Exercise02 → Exercise03)

---

### Reference Files (Teaching Examples)

**Format:** `DescriptiveName_REFERENCE_ONLY.java`

**Examples:**
- `MarsRoverSensors_REFERENCE_ONLY.java`
- `TemperatureCalculator_REFERENCE_ONLY.java`
- `MissionControl_REFERENCE_ONLY.java`

**Rules:**
- Descriptive class name in PascalCase
- MUST include "_REFERENCE_ONLY" suffix
- Complete, working implementation
- Located in lesson root directory
- Includes comprehensive comments
- Used for teaching, not student editing

**Rationale:**
- "_REFERENCE_ONLY" suffix makes purpose crystal clear
- Prevents students from accidentally treating it as their work file
- PascalCase naming follows Java class naming conventions
- Keeps reference in same directory for easy access

---

### Solution Files

**Format:** `ExerciseNN_Solution.java` or `ClassName_Solution.java`

**Examples:**
- `Exercise01_Solution.java`
- `Exercise02_Solution.java`
- `MarsRoverSensors_Solution.java`

**Rules:**
- Matches exercise or reference filename
- MUST include "_Solution" suffix
- Located in `/solutions/lesson-NN-name/` directory tree
- Includes solution notes and explanations
- Should not be viewed until exercise attempted

**Rationale:**
- "_Solution" suffix prevents confusion between exercises and answers
- Separate directory prevents accidental viewing
- Matching names makes it easy to find corresponding solution

---

### Documentation Files

**Format:** Standard markdown naming

**Files:**
- `README.md` - Quick start guide (every lesson)
- `lessonNN.md` - Complete lesson content (e.g., lesson01.md, lesson02.md)
- `package.bluej` - BlueJ project configuration (every lesson)

**Rules:**
- lesson files numbered with two digits (lesson01, lesson02, not lesson1, lesson2)
- README always named exactly "README.md"
- package.bluej always named exactly "package.bluej"

**Rationale:**
- Standard naming conventions for documentation
- Two-digit numbering for consistent sorting
- README.md is universally recognized as main documentation

---

### Directory Naming

**Format:** `lesson-NN-descriptive-name`

**Examples:**
- `lesson-01-variables-and-sensor-data`
- `lesson-02-conditionals-and-decisions`
- `lesson-03-loops-and-iteration`

**Rules:**
- Two-digit lesson number (01, 02, 03, not 1, 2, 3)
- Kebab-case (lowercase with hyphens)
- Descriptive but concise
- Consistent between lessons/ and solutions/ directories

**Rationale:**
- Two-digit numbering for proper sorting
- Kebab-case is standard for directories
- Mirrored structure between lessons/ and solutions/ maintains consistency

---

## Complete Naming Examples

### Lesson 1 Structure (Good Example)
```
lessons/lesson-01-variables-and-sensor-data/
├── Exercise01.java                        # Student work
├── Exercise02.java                        # Student work
├── Exercise03.java                        # Student work
├── Exercise04_Extension.java              # Student work
├── MarsRoverSensors_REFERENCE_ONLY.java   # Reference example
├── lesson01.md                            # Lesson content
├── README.md                              # Quick start guide
└── package.bluej                          # BlueJ configuration

solutions/lesson-01-variables-and-sensor-data/
├── Exercise01_Solution.java               # Solution
├── Exercise02_Solution.java               # Solution
├── Exercise03_Solution.java               # Solution
├── Exercise04_Extension_Solution.java     # Solution
└── MarsRoverSensors_Solution.java         # Reference solution
```

---

## Common Mistakes to Avoid

### DON'T: Single-digit numbering
- `Exercise1.java` (wrong)
- `Exercise01.java` (correct)

### DON'T: Forget the suffix
- `MarsRoverSensors.java` (ambiguous - is this student work or reference?)
- `MarsRoverSensors_REFERENCE_ONLY.java` (correct - purpose is clear)

### DON'T: Put exercises in subdirectory
- `exercises/Exercise01.java` (wrong - not visible in BlueJ)
- `Exercise01.java` (correct - in lesson root)

### DON'T: Use spaces or special characters
- `lesson 1 variables.java` (wrong)
- `lesson-01-variables-and-sensor-data` (correct)

---

## Verification Checklist

Use this checklist when creating a new lesson:

- [ ] All exercise files use `ExerciseNN.java` format with two-digit numbers
- [ ] Reference implementation includes `_REFERENCE_ONLY` suffix
- [ ] Solution files include `_Solution` suffix
- [ ] All exercise files are in lesson root directory (not subdirectory)
- [ ] Lesson directory uses kebab-case with two-digit number
- [ ] lesson markdown file uses two-digit number (lessonNN.md)
- [ ] package.bluej exists and is properly configured
- [ ] README.md exists with proper capitalization

---

## Summary

**Key Principles:**
1. **Two-digit numbering** - Always use 01, 02, 03 (not 1, 2, 3)
2. **Clear suffixes** - Use _REFERENCE_ONLY and _Solution to indicate purpose
3. **Root directory** - Exercise files MUST be in lesson root for BlueJ visibility
4. **Consistent structure** - Mirror structure between lessons/ and solutions/
5. **Standard conventions** - Follow Java and markdown naming best practices

**When in doubt:** Look at Lesson 1 (`lessons/lesson-01-variables-and-sensor-data/`) as the reference model.

---

Last Updated: 2025-10-26
