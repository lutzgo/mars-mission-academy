# Translation Guide for Mars Mission Programming Academy

**Version:** 1.0
**Language:** German (Deutsch) Localization
**Last Updated:** November 14, 2025

## Table of Contents

1. [Overview](#overview)
2. [Translation Decision Tree](#translation-decision-tree)
3. [German CS Terminology Reference](#german-cs-terminology-reference)
4. [Number Format Localization Rules](#number-format-localization-rules)
5. [Filename and Code Identifier Conventions](#filename-and-code-identifier-conventions)
6. [String Literal Translation Examples](#string-literal-translation-examples)
7. [Code Comment Translation Guidelines](#code-comment-translation-guidelines)
8. [Branch Maintenance Workflow](#branch-maintenance-workflow)
9. [Quality Assurance Checklists](#quality-assurance-checklists)
10. [Template for Future Language Translations](#template-for-future-language-translations)

---

## Overview

This guide documents the conventions and standards for translating Mars Mission Programming Academy content into German (and serves as a template for future language translations). The primary goal is to make programming education accessible to German-speaking students while maintaining code functionality and cross-platform compatibility.

### Core Principles

1. **Student-Facing First**: Translate all content that students will read or interact with
2. **Code Compatibility**: Keep all code identifiers (variables, methods, classes) in English
3. **Professional Quality**: Use proper German CS education terminology
4. **Functional Preservation**: Ensure code compiles and runs identically after translation
5. **Cultural Localization**: Apply German number formats and conventions appropriately

### Branch Strategy

- **main branch**: English content (no language suffix in versions)
- **deutsch branch**: German content (with -de suffix in versions)
- **Never merge deutsch back to main**: Both branches evolve independently

---

## Translation Decision Tree

### Decision Flow Chart

```
                        +------------------+
                        |  File to Check   |
                        +------------------+
                                |
                                v
                    +-----------------------+
                    | Is it student-facing? |
                    +-----------------------+
                       /                  \
                     Yes                   No
                     /                      \
                    v                        v
          +-----------------+       +------------------+
          | TRANSLATE       |       | Keep in English  |
          | FULLY           |       | (no translation) |
          +-----------------+       +------------------+
                  |
                  v
    +----------------------------+
    | Translation Rules Applied: |
    +----------------------------+
          |
          +---> README.md content: TRANSLATE
          |
          +---> lesson*.md content: TRANSLATE
          |
          +---> Code comments: TRANSLATE
          |
          +---> String literals (student-facing): TRANSLATE
          |     Example: "Mission Status: Active" → "Missionsstatus: Aktiv"
          |
          +---> Number formats: LOCALIZE
          |     Example: -42.5 → -42,5 (German decimal comma)
          |
          +---> Filenames: KEEP ENGLISH
          |     Example: README.md stays README.md
          |
          +---> Variable/method names: KEEP ENGLISH
                Example: calculateDistance() stays calculateDistance()
```

### Files to Translate (Student-Facing Content)

**Markdown Documentation:**
- ✅ README.md content (keep filename)
- ✅ All lesson*.md files content (lesson01.md through lesson10.md)
- ✅ Exercise README files
- ✅ Documentation that students read

**Code Files:**
- ✅ Code comments explaining concepts
- ✅ Javadoc documentation comments
- ✅ Student-facing string literals in print statements
- ✅ Console output messages
- ✅ Error messages shown to students

**Examples:**
- ✅ Sample code in markdown files
- ✅ Output examples in documentation

### Files NOT to Translate (Technical Content)

**Configuration and Metadata:**
- ❌ .gitignore
- ❌ .github/ workflow files
- ❌ .bluej metadata files
- ❌ package.bluej files
- ❌ build.xml or build configuration

**Reference Documents:**
- ❌ Algorithmen.pdf (original German reference)
- ❌ Technical workflow documentation
- ❌ Development specifications

**Code Identifiers:**
- ❌ Variable names (e.g., `temperatureCelsius`)
- ❌ Method names (e.g., `calculateDistance()`)
- ❌ Class names (e.g., `MarsRoverSensors`)
- ❌ Package names (e.g., `com.marsmission`)
- ❌ Constants (e.g., `MAX_TEMPERATURE`)
- ❌ Filenames (e.g., `MarsRoverSensors.java`)

---

## German CS Terminology Reference

### Standard Computer Science Terms

Use these standard German CS education terms throughout all translations:

| English Term | German Translation | Usage Notes |
|-------------|-------------------|-------------|
| Variable | Variable | Same in both languages |
| Method | Methode | Use in explanations |
| Function | Funktion | Use in explanations |
| Class | Klasse | Standard OOP term |
| Object | Objekt | Standard OOP term |
| Array | Array | Can stay English or use "Feld" |
| Loop | Schleife | Standard term |
| Condition | Bedingung | Standard term |
| Parameter | Parameter | Same in both languages |
| Argument | Argument | Same in both languages |
| Return value | Rückgabewert | Compound German word |
| Data type | Datentyp | Compound German word |
| String | Zeichenkette or String | Both acceptable |
| Integer | Ganzzahl or Integer | Use Ganzzahl for beginners |
| Double | Gleitkommazahl or Double | Use Gleitkommazahl for precision |
| Boolean | Wahrheitswert or Boolean | Use Wahrheitswert for clarity |
| Algorithm | Algorithmus | Standard term |
| Program | Programm | Standard term |
| Code | Code | Same in both languages |
| Syntax | Syntax | Same in both languages |
| Compile | Kompilieren | Use verb form |
| Execute | Ausführen | Standard term |
| Run | Ausführen | Use same as execute |
| Debug | Debuggen | Use verb form |
| Error | Fehler | Standard term |
| Exception | Ausnahme | Standard term |
| Inheritance | Vererbung | OOP concept |
| Polymorphism | Polymorphismus | OOP concept |
| Encapsulation | Kapselung | OOP concept |
| Interface | Schnittstelle | OOP concept |
| Implementation | Implementierung | Standard term |
| Declaration | Deklaration | Standard term |
| Assignment | Zuweisung | Standard term |
| Initialization | Initialisierung | Standard term |
| Constructor | Konstruktor | OOP concept |
| Instance | Instanz | OOP concept |
| Static | Statisch | Modifier term |
| Public | Öffentlich | Access modifier (use English in code) |
| Private | Privat | Access modifier (use English in code) |
| Import | Importieren | Use verb form |
| Package | Paket | Standard term |

### Mars Mission Specific Terms

| English Term | German Translation |
|-------------|-------------------|
| Rover | Rover (stays English) or Fahrzeug |
| Sensor | Sensor |
| Temperature | Temperatur |
| Pressure | Druck |
| Atmosphere | Atmosphäre |
| Mission | Mission |
| Sol (Mars day) | Sol (stays English) |
| Crew | Besatzung or Crew |
| Data | Daten |
| Reading | Messung or Messwert |
| Status | Status |
| Active | Aktiv |
| Inactive | Inaktiv |
| Critical | Kritisch |
| Warning | Warnung |
| Alert | Alarm |

---

## Number Format Localization Rules

### Decimal Separator

**German uses comma (,) as decimal separator, NOT period (.)**

**Examples:**
- English: `3.14159` → German: `3,14159`
- English: `-42.5` → German: `-42,5`
- English: `0.001` → German: `0,001`

**In Code Comments and Documentation:**
```java
// English version:
// Temperature: -42.5°C

// German version:
// Temperatur: -42,5°C
```

**In String Literals:**
```java
// English version:
System.out.println("Temperature: " + temp + "°C");
// Output: Temperature: -42.5°C

// German version:
System.out.println("Temperatur: " + temp + "°C");
// Output: Temperatur: -42,5°C
// Note: Java will still output period (.) - this is acceptable
// Or format explicitly: String.format("%.1f", temp).replace('.', ',')
```

### Thousands Separator

**German uses period (.) or space for thousands, NOT comma (,)**

**Examples:**
- English: `1,000,000` → German: `1.000.000` or `1 000 000`
- English: `12,500` → German: `12.500` or `12 500`

**In Documentation:**
Prefer space separator for clarity:
- `1 000 000` (one million)
- `12 500` (twelve thousand five hundred)

### Coordinate Notation

**German uses semicolon (;) to separate coordinate pairs**

**Examples:**
- English: `(12.5, -7.3)` → German: `(12,5; -7,3)`
- English: `(0.0, 0.0)` → German: `(0,0; 0,0)`

**In Code Comments:**
```java
// English version:
// Rover position: (12.5, -7.3)

// German version:
// Rover-Position: (12,5; -7,3)
```

### Temperature Examples

**Mars temperatures with German formatting:**
- English: `Temperature: -42.5°C` → German: `Temperatur: -42,5°C`
- English: `Range: -120.0°C to 20.0°C` → German: `Bereich: -120,0°C bis 20,0°C`

### Percentage Format

**Percentages use comma for decimals:**
- English: `87.5%` → German: `87,5%`
- English: `99.9%` → German: `99,9%`

---

## Filename and Code Identifier Conventions

### Keep Filenames in English

**Rationale:**
- Cross-platform compatibility
- International programming standards
- GitHub/Git conventions
- IDE compatibility

**Examples:**
- ✅ README.md (NOT LIESMICH.md)
- ✅ lesson01.md (NOT lektion01.md)
- ✅ MarsRoverSensors.java (NOT MarsRoverSensoren.java)
- ✅ Exercise01.java (NOT Übung01.java)

### Keep Code Identifiers in English

**All programming identifiers remain in English to maintain code portability and follow international conventions.**

**Class Names:**
```java
// ✅ Correct - Keep in English
public class MarsRoverSensors {
    // ...
}

// ❌ Wrong - Do NOT translate
public class MarsRoverSensoren {
    // ...
}
```

**Method Names:**
```java
// ✅ Correct - Keep in English
public double calculateDistance(double x1, double y1, double x2, double y2) {
    // Method comments in German
}

// ❌ Wrong - Do NOT translate
public double berechneEntfernung(double x1, double y1, double x2, double y2) {
    // ...
}
```

**Variable Names:**
```java
// ✅ Correct - Keep in English
double temperatureCelsius = -42.5;
int solNumber = 135;
String missionStatus = "Active";

// ❌ Wrong - Do NOT translate
double temperaturCelsius = -42,5;
int solNummer = 135;
String missionsstatus = "Aktiv";
```

**Constants:**
```java
// ✅ Correct - Keep in English
public static final double MAX_TEMPERATURE = 20.0;
public static final int MIN_SOL = 1;

// ❌ Wrong - Do NOT translate
public static final double MAX_TEMPERATUR = 20.0;
public static final int MIN_SOL = 1;
```

### Package Names

**Keep all package names in English:**
```java
// ✅ Correct
package com.marsmission.sensors;

// ❌ Wrong
package com.marsmission.sensoren;
```

---

## String Literal Translation Examples

### Example 1: Basic Console Output

**Before (English):**
```java
public class MarsRoverSensors {
    public static void main(String[] args) {
        double temperature = -42.5;
        System.out.println("Mars Rover Sensor Report");
        System.out.println("Temperature: " + temperature + "°C");
        System.out.println("Mission Status: Active");
    }
}
```

**After (German):**
```java
public class MarsRoverSensors {
    public static void main(String[] args) {
        double temperature = -42.5;
        System.out.println("Mars-Rover-Sensorbericht");
        System.out.println("Temperatur: " + temperature + "°C");
        System.out.println("Missionsstatus: Aktiv");
    }
}
```

**Note:** Variable names stay English, string literals are translated.

### Example 2: Method with Comments

**Before (English):**
```java
/**
 * Calculate the average temperature from sensor readings.
 * @param readings Array of temperature readings in Celsius
 * @return Average temperature
 */
public double calculateAverageTemperature(double[] readings) {
    // Check if array is empty
    if (readings.length == 0) {
        System.out.println("Error: No readings available");
        return 0.0;
    }

    // Sum all readings
    double sum = 0.0;
    for (double reading : readings) {
        sum += reading;
    }

    // Calculate and return average
    double average = sum / readings.length;
    System.out.println("Average temperature: " + average + "°C");
    return average;
}
```

**After (German):**
```java
/**
 * Berechne die Durchschnittstemperatur aus Sensormessungen.
 * @param readings Array von Temperaturmessungen in Celsius
 * @return Durchschnittstemperatur
 */
public double calculateAverageTemperature(double[] readings) {
    // Prüfe ob Array leer ist
    if (readings.length == 0) {
        System.out.println("Fehler: Keine Messungen verfügbar");
        return 0.0;
    }

    // Summiere alle Messungen
    double sum = 0.0;
    for (double reading : readings) {
        sum += reading;
    }

    // Berechne und gib Durchschnitt zurück
    double average = sum / readings.length;
    System.out.println("Durchschnittstemperatur: " + average + "°C");
    return average;
}
```

**Key Points:**
- Javadoc translated to German
- Inline comments translated to German
- String literals in print statements translated
- Method name `calculateAverageTemperature` stays English
- Variable names `readings`, `sum`, `average` stay English

### Example 3: Formatted Output

**Before (English):**
```java
public void displayMissionReport() {
    System.out.println("=====================================");
    System.out.println("   MARS MISSION SENSOR REPORT");
    System.out.println("=====================================");
    System.out.println("Sol Number: " + solNumber);
    System.out.println("Temperature: " + temperature + "°C");
    System.out.println("Pressure: " + pressure + " Pa");
    System.out.println("Status: " + status);
    System.out.println("=====================================");
}
```

**After (German):**
```java
public void displayMissionReport() {
    System.out.println("=====================================");
    System.out.println("   MARS-MISSION-SENSORBERICHT");
    System.out.println("=====================================");
    System.out.println("Sol-Nummer: " + solNumber);
    System.out.println("Temperatur: " + temperature + "°C");
    System.out.println("Druck: " + pressure + " Pa");
    System.out.println("Status: " + status);
    System.out.println("=====================================");
}
```

### Example 4: Conditional Messages

**Before (English):**
```java
public void checkTemperature(double temp) {
    if (temp < -100) {
        System.out.println("CRITICAL: Temperature dangerously low!");
    } else if (temp > 0) {
        System.out.println("WARNING: Unusually warm conditions");
    } else {
        System.out.println("Temperature within normal range");
    }
}
```

**After (German):**
```java
public void checkTemperature(double temp) {
    if (temp < -100) {
        System.out.println("KRITISCH: Temperatur gefährlich niedrig!");
    } else if (temp > 0) {
        System.out.println("WARNUNG: Ungewöhnlich warme Bedingungen");
    } else {
        System.out.println("Temperatur im normalen Bereich");
    }
}
```

---

## Code Comment Translation Guidelines

### When to Translate Comments

**✅ TRANSLATE these types of comments:**

1. **Explanatory comments** that teach concepts to students
2. **Javadoc documentation** for methods and classes
3. **Section headers** that organize code
4. **TODO comments** that students should read
5. **Comments explaining algorithm logic**

**Example:**
```java
// ✅ Translate this:
// Berechne die Entfernung zwischen zwei Punkten mit dem Satz des Pythagoras

// Instead of:
// Calculate the distance between two points using Pythagorean theorem
```

### When to Keep Comments in English

**❌ KEEP IN ENGLISH:**

1. **Technical metadata** comments (auto-generated)
2. **Version control** markers
3. **Suppression annotations** comments
4. **Debug markers** used by developers

**Example:**
```java
// ❌ Do NOT translate these:
// @SuppressWarnings("unchecked")
// TODO: Refactor this method signature
// FIXME: Bug #1234
```

### Translation Style Guidelines

**Imperative vs. Infinitive:**
German comments can use either imperative or infinitive forms:

```java
// Imperative form (command):
// Prüfe ob die Temperatur im Bereich ist

// Infinitive form (description):
// Temperatur im Bereich prüfen
```

**Recommendation:** Use imperative for step-by-step instructions, infinitive for general descriptions.

**Compound Words:**
German loves compound words. Use them appropriately:

```java
// Good compound words:
// Temperaturmessung (temperature reading)
// Durchschnittsberechnung (average calculation)
// Sensordaten (sensor data)

// Avoid overly long compounds:
// Marsroverdurchschnittstemperaturberechnung (too long!)
// Better: Berechnung der Rover-Durchschnittstemperatur
```

---

## Branch Maintenance Workflow

### Branch Structure

```
main branch (English):
o---o---o---o (v1.0.0) ---o---o---o---> (continues)
     \
      \  deutsch branch (German):
       \
        o---o---o (v1.1.0-de) ---o---o---> (continues)
```

### Key Principles

1. **deutsch branch NEVER merges back to main**
2. **Both branches evolve independently**
3. **Version numbering tracks separately**
4. **Codeberg is source of truth (publish first)**

### Creating a German Translation Branch

**Step 1: Create branch from main**
```bash
git checkout main
git checkout -b deutsch
```

**Step 2: Translate all student-facing content**
- Follow this guide's conventions
- Translate README.md
- Translate all lesson*.md files
- Translate code comments and string literals
- Localize number formats
- Create TRANSLATION_GUIDE.md

**Step 3: Commit translation work**
```bash
git add README.md
git commit -m "Translate README.md to German"

git add lessons/
git commit -m "Translate all lessons to German"

git add TRANSLATION_GUIDE.md
git commit -m "Add TRANSLATION_GUIDE.md documentation"
```

**Step 4: Push to remotes (Codeberg first)**
```bash
git push -u codeberg deutsch
git push -u github deutsch
```

**Step 5: Tag and release**
```bash
git tag -a v1.1.0-de -m "Version 1.1.0-de: German localization"
git push codeberg v1.1.0-de
git push github v1.1.0-de
```

### Updating the German Branch

**Scenario:** New lesson added to main branch

**Option 1: Manual Translation (Recommended)**
```bash
# Switch to deutsch branch
git checkout deutsch

# Create the new translated lesson
# (Translate manually, following this guide)

# Commit the new lesson
git add lessons/lesson-11-new-topic/
git commit -m "Add Lesson 11 (German translation)"

# Push to remotes
git push codeberg deutsch
git push github deutsch
```

**Option 2: Selective Cherry-Pick (Advanced)**
```bash
# Switch to deutsch branch
git checkout deutsch

# Cherry-pick non-text commits (e.g., code fixes)
git cherry-pick <commit-hash>

# Then translate any text content manually
```

**Important:** Do NOT merge main into deutsch - this will bring English content back!

### Version Numbering for German Branch

**Pattern:** Follow main branch version with `-de` suffix

**Examples:**
- Main: v1.0.0 → Deutsch: v1.0.0-de or v1.1.0-de
- Main: v1.1.0 → Deutsch: v1.1.0-de or v1.2.0-de
- Main: v2.0.0 → Deutsch: v2.0.0-de

**Recommendation:** Start deutsch branch versions slightly ahead (v1.1.0-de) to indicate it's a localization of v1.0.0.

---

## Quality Assurance Checklists

### Pre-Translation Checklist

Before starting translation work:

- [ ] Main branch is stable and tagged with release version
- [ ] All files committed and pushed to main
- [ ] README.md on main branch is complete
- [ ] All lessons compile and run without errors
- [ ] ASCII art diagrams properly formatted
- [ ] Old informal tags deleted

### During Translation Checklist

While translating content:

- [ ] Translating files in logical order (README → lessons → exercises)
- [ ] Keeping filenames in English
- [ ] Keeping code identifiers (variables, methods, classes) in English
- [ ] Translating all comments and documentation
- [ ] Translating all string literals shown to users
- [ ] Applying German decimal comma to numeric literals
- [ ] Using standard German CS terminology
- [ ] Maintaining ASCII art diagram formatting
- [ ] Preserving markdown structure and syntax
- [ ] Testing code compilation after each major translation unit
- [ ] Verifying file encodings support German characters (UTF-8)

### Post-Translation Checklist

After completing translation:

- [ ] All student-facing files translated
- [ ] Code compiles without errors on deutsch branch
- [ ] All tests pass (if test suite exists)
- [ ] ASCII art remains properly formatted
- [ ] Markdown renders correctly in preview
- [ ] German grammar and spelling correct
- [ ] Technical terminology accurate
- [ ] Number formats use German conventions
- [ ] Links within documents still work
- [ ] TRANSLATION_GUIDE.md complete and accurate
- [ ] All changes committed with descriptive messages
- [ ] Deutsch branch pushed to both remotes
- [ ] Version tag created and pushed
- [ ] Releases created on both Codeberg and GitHub
- [ ] Release notes bilingual and accurate

### Code Functionality Checklist

Verify code works identically:

- [ ] All Java files compile without errors
- [ ] All example code runs successfully
- [ ] Output matches expected results (except language)
- [ ] No broken syntax introduced
- [ ] Variable/method/class names unchanged
- [ ] Logic flow identical to English version
- [ ] No new bugs introduced by translation

### Documentation Quality Checklist

Verify documentation quality:

- [ ] German grammar correct throughout
- [ ] Spelling verified (use German dictionary)
- [ ] Technical terms used consistently
- [ ] Formatting preserved (bold, italic, code blocks)
- [ ] Links work correctly
- [ ] Images/diagrams display properly
- [ ] Code examples properly formatted
- [ ] No English remnants in student-facing text

---

## Template for Future Language Translations

### Overview

This section provides a template workflow for adding new language translations (Spanish, French, etc.) following the same pattern established for German.

### Step-by-Step Workflow Template

**1. Preparation**
- [ ] Identify target language and language code (e.g., `es` for Spanish, `fr` for French)
- [ ] Create language-specific terminology reference
- [ ] Identify native-speaking translator or translation team
- [ ] Review this TRANSLATION_GUIDE.md for conventions

**2. Branch Creation**
- [ ] Ensure main branch is stable with tagged release
- [ ] Create new branch from main: `git checkout -b [language-code]`
- [ ] Document branch creation point (commit SHA)
- [ ] Push branch to Codeberg first: `git push -u codeberg [language-code]`
- [ ] Push branch to GitHub second: `git push -u github [language-code]`

**3. Translation Execution**
- [ ] Translate README.md content (keep filename)
- [ ] Translate all lesson*.md files content
- [ ] Translate exercise and solution files
- [ ] Translate code comments and Javadoc
- [ ] Translate string literals in code
- [ ] Apply language-specific number formats
- [ ] Keep filenames in English
- [ ] Keep code identifiers in English

**4. Documentation**
- [ ] Create or update TRANSLATION_GUIDE.md for language
- [ ] Document language-specific terminology
- [ ] Document number format conventions
- [ ] Provide translation examples
- [ ] Create quality assurance checklists

**5. Commit and Push**
- [ ] Commit README translation
- [ ] Commit lesson translations (group logically)
- [ ] Commit exercise/solution translations
- [ ] Commit TRANSLATION_GUIDE.md
- [ ] Push to Codeberg first
- [ ] Push to GitHub second

**6. Release Creation**
- [ ] Create version tag: `git tag -a v1.1.0-[language-code]`
- [ ] Push tag to Codeberg first
- [ ] Push tag to GitHub second
- [ ] Create release on Codeberg with bilingual notes
- [ ] Create release on GitHub with same notes

**7. Verification**
- [ ] Code compiles and runs
- [ ] Documentation renders correctly
- [ ] Links work
- [ ] Number formats appropriate
- [ ] Grammar and spelling verified
- [ ] Release downloadable from both platforms

### Language-Specific Considerations

**For Each New Language, Document:**

1. **Number Formats:**
   - Decimal separator (comma, period, etc.)
   - Thousands separator
   - Coordinate notation

2. **CS Terminology:**
   - Standard terms for variable, method, class, etc.
   - Educational vs. professional terminology preferences
   - Borrowed vs. translated technical terms

3. **Cultural Conventions:**
   - Formal vs. informal address
   - Educational tone and style
   - Date/time formats
   - Unit systems

4. **Special Characters:**
   - Encoding requirements (UTF-8, etc.)
   - Accented characters
   - Special symbols

### Branch Naming Convention

**Pattern:** Use ISO 639-1 language codes

**Examples:**
- German: `deutsch` (or `de`)
- Spanish: `espanol` (or `es`)
- French: `francais` (or `fr`)
- Portuguese: `portugues` (or `pt`)
- Italian: `italiano` (or `it`)

**Recommendation:** Use full language name for clarity (e.g., `deutsch` not `de`)

### Version Numbering Pattern

**Format:** `vMAJOR.MINOR.PATCH-[language-code]`

**Examples:**
- German: v1.1.0-de
- Spanish: v1.1.0-es
- French: v1.1.0-fr

**Rule:** Only localized releases get language suffixes

---

## Additional Resources

### German Language Resources

**German CS Education Standards:**
- Gesellschaft für Informatik (GI) - German Computer Science Society
- German educational programming textbooks
- BlueJ German documentation

**German Grammar and Spelling:**
- Duden (authoritative German dictionary)
- German spell checkers
- German grammar references

### Translation Tools

**Acceptable Tools:**
- German-English technical dictionaries
- CS terminology glossaries
- Spell checkers and grammar checkers

**NOT Recommended:**
- Automated machine translation (quality issues)
- Literal word-for-word translation (loses meaning)

### Version Control

**Git Workflow:**
- Keep commits focused and descriptive
- Use German commit messages on deutsch branch
- Reference issue numbers if applicable
- Follow semantic versioning

---

## Revision History

| Version | Date | Changes |
|---------|------|---------|
| 1.0 | 2025-11-14 | Initial creation for German (deutsch) branch |

---

## Contact and Contributions

For questions about translation conventions or suggestions for improvements to this guide:

1. Review existing translations for patterns
2. Check this guide for documented standards
3. Create an issue on Codeberg (source of truth)
4. Propose changes via pull request to appropriate branch

---

**End of Translation Guide**

*This guide is a living document and will be updated as we learn from the translation process and add new language versions.*
