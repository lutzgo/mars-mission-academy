# Lesson 9: Object-Oriented Programming (Building Mission Systems)

**Quick Start Guide**

---

## Get Started in 5 Minutes

Welcome to Lesson 9! This lesson teaches you the four fundamental principles of **Object-Oriented Programming (OOP)**:

1. **Classes & Objects**
2. **Encapsulation**
3. **Inheritance**
4. **Polymorphism**

By the end, you'll design and build complete object-oriented systems for Mars mission operations.

---

## Prerequisites

Before starting, ensure you've completed:
- ✓ Lesson 1: Variables and Data Types
- ✓ Lesson 2: Conditionals and Decision Making
- ✓ Lesson 3: Loops and Repetition
- ✓ Lesson 4: Arrays and Data Collections
- ✓ Lesson 5: Methods and Modular Programming
- ✓ Lesson 8: Recursion (recommended but not strictly required)

---

## File Overview

This lesson contains **4 exercises** progressing from beginner to advanced:

| **File** | **Topic** | **Scaffolding** | **Time** | **What You'll Learn** |
|----------|-----------|-----------------|----------|------------------------|
| `Exercise01.java` | Classes & Encapsulation | 60% | 60-75 min | Build a Rover class with private fields, getters/setters, and behavior methods |
| `Exercise02.java` | Inheritance | 40% | 60-75 min | Create MissionEquipment hierarchy with Rover, Drill, SolarPanel subclasses |
| `Exercise03.java` | Polymorphism | 20% | 70-90 min | Build MissionControl fleet manager using polymorphic collections and abstract methods |
| `Exercise04_Extension.java` | Integration Challenge | 10% | 80-100 min | Design your own complete OOP system (Life Support or Navigation) |

**Reference Files**:
- `MarsRoverOOP_REFERENCE_ONLY.java`: Complete reference implementation
- `lesson09.md`: Comprehensive tutorial (3,500+ lines)
- `README.md`: This quick start guide

**Solutions** (check these after completing exercises):
- `solutions/lesson-09-oop-mission-systems/Exercise01_Solution.java`
- `solutions/lesson-09-oop-mission-systems/Exercise02_Solution.java`
- `solutions/lesson-09-oop-mission-systems/Exercise03_Solution.java`
- `solutions/lesson-09-oop-mission-systems/Exercise04_Extension_Solution.java`
- `solutions/lesson-09-oop-mission-systems/MarsRoverOOP_Solution.java`

---

## Quick Start: Exercise 1

**Goal**: Build a Rover class demonstrating classes, objects, and encapsulation.

### Step 1: Open BlueJ and Load Project

```bash
# Navigate to lesson directory
cd lessons/lesson-09-oop-mission-systems

# Open in BlueJ
bluej .
```

### Step 2: Open Exercise01.java

1. In BlueJ, locate `Exercise01` class
2. Double-click to open editor
3. Read the header comments for mission context

### Step 3: Follow TODO Markers

Exercise01.java contains **TODO markers** guiding you through implementation:

- **TODO 1.1**: Define private fields
- **TODO 1.2**: Implement constructor
- **TODO 1.3**: Implement getters
- **TODO 1.4**: Implement setters with validation
- **TODO 1.5**: Implement move() method
- **TODO 1.6**: Implement recharge() method
- **TODO 1.7**: Implement displayStatus() method
- **TODO 1.8**: Test on BlueJ object bench

### Step 4: Test on BlueJ Object Bench

1. **Compile**: Click "Compile" button
2. **Create Object**:
   - Right-click `Exercise01` class
   - Select `new Rover(...)`
   - Enter parameters:
     - roverId: `"Spirit"`
     - energy: `100`
     - loc: `"Base Camp Alpha"`
     - status: `"ACTIVE"`
3. **Invoke Methods**:
   - Right-click the rover object on bench
   - Try: `displayStatus()`, `move("Zone Delta")`, `recharge(20)`
4. **Inspect Object**:
   - Right-click object → "Inspect"
   - View private fields (but can't modify directly!)

### Step 5: Run Main Method

```bash
# Compile and run
javac Exercise01.java
java Exercise01
```

Expected output shows rover operations from Sol 359-380.

---

## Exercise Progression

### Exercise 1: Classes & Encapsulation (Sol 359-380)

**Learning Objectives**:
- Define a class with private fields, public methods, constructor
- Understand class vs. object distinction
- Implement encapsulation with getters/setters
- Use BlueJ object bench for interactive testing

**Key Concepts**:
- **Class**: Blueprint defining fields (data) and methods (behavior)
- **Object**: Specific instance created from a class
- **Encapsulation**: Hide internal details, expose controlled interface
- **`this` keyword**: Refers to current object instance

**Common Issues**:
- Forgetting `new` keyword when creating objects
- Making fields public instead of private
- Constructor without validation

---

### Exercise 2: Inheritance (Sol 381-393)

**Learning Objectives**:
- Create base class with common features (MissionEquipment)
- Create subclasses using `extends` keyword (Rover, Drill, SolarPanel)
- Implement constructor chaining with `super`
- Override methods for specialized behavior

**Key Concepts**:
- **Inheritance**: Subclasses inherit fields/methods from base class
- **`extends` keyword**: Establishes IS-A relationship
- **`super` keyword**: Calls superclass constructor and methods
- **Method Overriding**: Specialized version of base class method
- **@Override annotation**: Compiler checks override correctness

**Class Hierarchy**:
```
         MissionEquipment (base class)
                |
    +-----------+-----------+
    |           |           |
  Rover       Drill    SolarPanel
```

**Common Issues**:
- Forgetting `super()` call in subclass constructor
- Incorrect method signature when overriding
- Using `private` instead of `protected` for inherited fields

---

### Exercise 3: Polymorphism (Sol 394-404)

**Learning Objectives**:
- Understand polymorphism and runtime method resolution
- Create abstract classes and abstract methods
- Implement polymorphic collections (MissionEquipment[] array)
- Build MissionControl fleet manager

**Key Concepts**:
- **Polymorphism**: Treat diverse types uniformly through common interface
- **Abstract Class**: Cannot be instantiated, may have abstract methods
- **Abstract Method**: No implementation, subclasses must provide
- **Runtime Dispatch**: Correct method version chosen at runtime
- **Polymorphic Array**: Base class array holds any subclass objects

**MissionControl Pattern**:
```java
MissionEquipment[] fleet = new MissionEquipment[10];
fleet[0] = new Rover(...);    // Rover IS-A MissionEquipment
fleet[1] = new Drill(...);    // Drill IS-A MissionEquipment
fleet[2] = new SolarPanel(...); // SolarPanel IS-A MissionEquipment

// Polymorphic method call
for (int i = 0; i < fleetSize; i++) {
    fleet[i].displayStatus();  // Runtime determines which version!
}
```

**Common Issues**:
- Attempting to instantiate abstract class
- Not implementing all abstract methods in subclass
- Array index out of bounds (using array.length instead of fleetSize)

---

### Exercise 4: Integration Challenge (Sol 405-410)

**Learning Objectives**:
- Design complete OOP system from requirements
- Apply all OOP principles cohesively
- Make architectural decisions independently
- Justify design choices

**System Options**:

**Option A: Life Support System**
- Base: `LifeSupportUnit`
- Subclasses: `OxygenGenerator`, `WaterRecycler`, `TemperatureRegulator`
- Controller: `LifeSupportControl`
- Challenge: Emergency protocol handling

**Option B: Navigation System**
- Base: `NavigationModule`
- Subclasses: `GPSModule`, `CompassModule`, `TerrainMapper`
- Controller: `NavigationControl`
- Challenge: Calibration and data synchronization

**Design Process**:
1. Choose system (A or B)
2. Design base class (common fields, abstract methods)
3. Design subclasses (specialized fields, abstract method implementations)
4. Design controller (polymorphic fleet management)
5. Implement and test
6. Complete reflection questions

**Common Issues**:
- Not completing design specification before coding
- Forgetting to document design decisions
- Not testing edge cases

---

## BlueJ Object Bench Usage

The **Object Bench** is BlueJ's visual area for creating and testing objects interactively.

### Creating Objects

1. **Compile class**: Click "Compile" button
2. **Right-click class icon**: Select `new ClassName(...)`
3. **Enter parameters**: Dialog appears for constructor parameters
4. **Object appears on bench**: Named (e.g., `rover1`, `drill1`)

### Invoking Methods

1. **Right-click object on bench**
2. **Select method to invoke**: Choose from list
3. **Enter parameters** (if required)
4. **View result**: Return values shown in dialog, output in terminal

### Inspecting Objects

1. **Right-click object on bench**
2. **Select "Inspect"**
3. **View field values**: Window shows all fields (even private!)
4. **Observe state changes**: Invoke methods, inspect again

### Testing Encapsulation

**Try this**:
```java
// Create a Rover
Rover spirit = new Rover("Spirit", 100, "Base", "ACTIVE");

// Try to access private field (will fail):
spirit.energyLevel = 200;  // Compiler error: energyLevel is private!

// Use setter (works):
spirit.setEnergyLevel(200);  // Capped at 100 due to validation
```

### Class Diagram View

BlueJ shows **inheritance arrows** in class diagram:

```
MissionEquipment
     ↑    ↑    ↑
     |    |    |
   Rover Drill SolarPanel
```

Arrow points **from subclass to superclass** (child to parent).

---

## Testing Guidelines

Since we're not using JUnit yet (that's Lesson 10), follow this structured manual testing approach:

### Test Categories

**1. Constructor Tests**:
- Valid parameters → object created correctly
- Invalid parameters → validation handles errors
- Edge cases (zero, negative, over max)

**2. Getter/Setter Tests**:
- Getters return correct values
- Setters with valid values update fields
- Setters with invalid values reject and display error

**3. Behavior Method Tests**:
- Methods modify state correctly (e.g., move() reduces energy)
- Methods respect constraints (e.g., can't move with zero energy)
- Methods display appropriate output

**4. Inheritance Tests** (Exercise 2+):
- Inherited methods accessible from subclasses
- Specialized methods unique to subclasses
- Constructor chaining initializes base class fields

**5. Polymorphism Tests** (Exercise 3+):
- Polymorphic arrays hold diverse subclass objects
- Runtime dispatch calls correct subclass method
- Abstract class cannot be instantiated

### Test Documentation

Document your tests in comments:

```java
/**
 * TEST LOG - Exercise 1
 * ====================
 *
 * Test 1: Normal Operation
 * - Created Rover("Spirit", 100, "Base", "ACTIVE")
 * - Invoked move("Zone Delta"): Energy reduced 100 → 85 ✓
 * - Invoked recharge(20): Energy increased 85 → 100 ✓
 * - Result: PASS
 *
 * Test 2: Invalid Energy
 * - Created Rover("Test", 50, "Site", "ACTIVE")
 * - Invoked setEnergyLevel(-50): Error message, energy unchanged ✓
 * - Invoked setEnergyLevel(150): Capped at 100 ✓
 * - Result: PASS
 */
```

---

## Compilation and Execution

### Compile Single File

```bash
javac Exercise01.java
```

### Compile All Exercises

```bash
javac *.java
```

### Run Exercise

```bash
java Exercise01
# or
java Exercise02
# etc.
```

### Compile Nested Classes

Exercises use **static nested classes** (classes inside classes). BlueJ handles this automatically. Command line:

```bash
javac Exercise01.java
# Creates: Exercise01.class, Exercise01$Rover.class
java Exercise01
```

---

## Common Error Messages

### "cannot find symbol" or "package X does not exist"

**Cause**: Missing class or typo in class/method name.

**Fix**:
- Check spelling
- Ensure all classes are in same directory
- Compile all files: `javac *.java`

### "class X is abstract; cannot be instantiated"

**Cause**: Attempting to create object from abstract class.

**Fix**: Instantiate concrete subclass instead:
```java
// WRONG:
MissionEquipment equipment = new MissionEquipment(...);

// CORRECT:
MissionEquipment equipment = new Rover(...);
```

### "X has private access in Y"

**Cause**: Trying to access private field from outside class.

**Fix**: Use public getter/setter methods.

### "method does not override or implement a method from a supertype"

**Cause**: @Override annotation, but method doesn't actually override.

**Fix**:
- Check method signature matches exactly (name, parameters)
- Ensure base class has the method you're trying to override

### "constructor MissionEquipment in class MissionEquipment cannot be applied to given types"

**Cause**: Forgot `super()` call in subclass constructor.

**Fix**:
```java
public Rover(String id, int energy, String status, ...) {
    super(id, energy, status);  // ← Add this!
    // Then initialize Rover-specific fields
}
```

---

## Tips and Best Practices

### General Tips

✓ **Read TODO comments carefully**: They provide step-by-step guidance
✓ **Test incrementally**: Compile and test after each TODO
✓ **Use BlueJ object bench**: Interactive testing is faster than writing test code
✓ **Consult lesson09.md**: Comprehensive explanations of all concepts
✓ **Check solutions**: After completing, compare with solution files

### Encapsulation Tips

✓ **Always make fields private**: Enforce controlled access
✓ **Always validate in setters**: Protect invariants (e.g., 0 ≤ energy ≤ 100)
✓ **Use getters for read access**: Never expose fields directly
✓ **Think: "What can go wrong?"**: Anticipate invalid inputs

### Inheritance Tips

✓ **Always call super() first**: In subclass constructors
✓ **Use @Override annotation**: Compiler catches mistakes
✓ **Call super.methodName()**: When overriding, often want base version too
✓ **Use protected for inherited fields**: Subclasses need access, but not external classes

### Polymorphism Tips

✓ **Use base class type for arrays**: `MissionEquipment[]`, not `Rover[]`
✓ **Loop to fleetSize, not array.length**: Avoid null elements
✓ **Abstract methods force consistency**: All subclasses guaranteed to implement
✓ **Think extensibility**: New subclass should work without changing controller

---

## Time Estimates

**Lesson 9 Total**: 5-7 hours (spread across multiple sessions)

| **Exercise** | **Reading** | **Coding** | **Testing** | **Total** |
|--------------|-------------|------------|-------------|-----------|
| Exercise 1 | 15 min | 40 min | 15 min | ~70 min |
| Exercise 2 | 15 min | 45 min | 15 min | ~75 min |
| Exercise 3 | 20 min | 50 min | 20 min | ~90 min |
| Exercise 4 | 20 min | 60 min | 20 min | ~100 min |
| **TOTAL** | ~70 min | ~195 min | ~70 min | **~5.5 hours** |

**Recommended Schedule**:
- **Session 1** (2 hours): Exercise 1 + start Exercise 2
- **Session 2** (2 hours): Finish Exercise 2 + Exercise 3
- **Session 3** (2 hours): Exercise 4 + review solutions

---

## Troubleshooting

### BlueJ Issues

**Problem**: "Class not found" when trying to create object on bench.

**Solution**: Compile the class first (click "Compile" button).

---

**Problem**: Object bench shows red X on object.

**Solution**: Object creation failed (constructor threw exception). Check constructor validation logic.

---

**Problem**: Can't see class diagram arrows.

**Solution**: Compile all classes. BlueJ shows arrows after successful compilation.

---

### Compilation Issues

**Problem**: "Illegal start of expression" near class definition.

**Solution**: Ensure class is `public static` if nested inside another class:
```java
public class Exercise01 {
    public static class Rover {  // ← Must be 'static' if nested
        // ...
    }
}
```

---

**Problem**: Constructor errors when extending base class.

**Solution**: First line of subclass constructor must be `super(...)`:
```java
public Rover(String id, int energy, ...) {
    super(id, energy, status);  // ← Must be first statement
    this.terrainType = terrain;
}
```

---

### Runtime Issues

**Problem**: NullPointerException when invoking method.

**Solution**: Ensure object was created with `new`:
```java
Rover spirit;  // Declared but not initialized!
spirit.move("Camp");  // ← NullPointerException!

// Fix:
Rover spirit = new Rover(...);  // ← Create object first
spirit.move("Camp");  // ← Now works
```

---

**Problem**: Array index out of bounds in fleet management.

**Solution**: Loop to `fleetSize`, not `fleet.length`:
```java
// WRONG:
for (int i = 0; i < fleet.length; i++) { ... }

// CORRECT:
for (int i = 0; i < fleetSize; i++) { ... }
```

---

## Additional Resources

### Within This Lesson

- **`lesson09.md`**: Comprehensive 3,500+ line tutorial
  - Detailed explanations of all concepts
  - Code examples with annotations
  - Common pitfalls section
  - Complete glossary

- **`MarsRoverOOP_REFERENCE_ONLY.java`**: Complete reference implementation
  - See all concepts in working code
  - Study before attempting exercises
  - Compare your solutions

- **Solution Files**: Complete implementations with explanatory comments
  - Check after completing each exercise
  - Compare your approach with reference solution

### External Resources

- **BlueJ Documentation**: https://www.bluej.org/doc/documentation.html
- **Java OOP Tutorial**: https://docs.oracle.com/javase/tutorial/java/concepts/
- **OOP Principles**: Search "SOLID principles" for advanced design

---

## Getting Help

### Before Asking for Help

1. **Read error message carefully**: Often tells you exactly what's wrong
2. **Check TODO comments**: May contain hints or examples
3. **Consult lesson09.md**: Likely has explanation of concept you're stuck on
4. **Compare with reference**: `MarsRoverOOP_REFERENCE_ONLY.java` shows working patterns

### When Asking for Help

**Good Question**:
> "I'm getting a 'cannot find symbol' error on line 50 of Exercise01.java when I try to call super(). I've checked the spelling and it matches the base class constructor. Here's my code: [paste code]. What am I missing?"

**Less Helpful Question**:
> "My code doesn't work. Help?"

**Include**:
- Which exercise and TODO you're working on
- Exact error message (copy-paste)
- Relevant code snippet
- What you've already tried

---

## After Completing Lesson 9

**You'll have mastered**:
- ✓ Designing classes with encapsulation
- ✓ Building class hierarchies with inheritance
- ✓ Implementing polymorphic systems
- ✓ Making architectural decisions

**Next Steps**:
- **Lesson 10**: Data Structures & Design Patterns
  - Interfaces for flexible contracts
  - Collections API (ArrayList, HashMap, etc.)
  - JUnit for automated testing
  - Design patterns (Factory, Singleton, Observer, Strategy)

**Practice Projects**:
- Design a zoo management system (Animal hierarchy)
- Build a vehicle fleet manager (Vehicle hierarchy)
- Create a shapes drawing program (Shape hierarchy)
- Implement a game with characters and items (GameObject hierarchy)

---

## Quick Reference Card

### Class Definition
```java
public class ClassName {
    private int field;  // Private field

    public ClassName(int value) {  // Constructor
        this.field = value;
    }

    public int getField() {  // Getter
        return field;
    }

    public void setField(int value) {  // Setter
        this.field = value;
    }
}
```

### Inheritance
```java
public class Subclass extends BaseClass {
    public Subclass(int value) {
        super(value);  // Call base class constructor
    }

    @Override
    public void method() {  // Override base method
        super.method();  // Call base version
        // Add specialized behavior
    }
}
```

### Abstract Class
```java
public abstract class BaseClass {
    public abstract void abstractMethod();  // No implementation

    public void concreteMethod() {  // Has implementation
        // ...
    }
}
```

### Polymorphism
```java
BaseClass[] array = new BaseClass[10];
array[0] = new Subclass1();  // Polymorphic assignment
array[1] = new Subclass2();

for (int i = 0; i < size; i++) {
    array[i].method();  // Runtime dispatch
}
```

---

## Good Luck!

You're embarking on one of the most important lessons in programming. Object-Oriented Programming is the foundation for building large, maintainable, extensible systems. Take your time, experiment with the object bench, and have fun designing intelligent Mars mission systems!

**Remember**: OOP is about thinking in objects that interact, not sequences of instructions. Let the Martian mission guide your learning! 🚀
