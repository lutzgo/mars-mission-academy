==========================================================================
     MARS MISSION PROGRAMMING ACADEMY - LESSON 09: OOP
================================================================================
    [o==o]   |====|   /|\         SOL 359-410 (52 SOLS)
            |====|   / | \
            |====|     |
================================================================================

# Lesson 9: Object-Oriented Programming (Building Mission Systems)

**Mission Brief**: Designing Intelligent Systems on Mars
**Sol Range**: Sol 359-410 (52 Sols)
**Complexity Level**: Advanced
**Prerequisites**: Lessons 1-8

---

## Table of Contents

1. [Introduction](#introduction)
2. [Classes and Objects](#classes-and-objects)
3. [Encapsulation](#encapsulation)
4. [Inheritance](#inheritance)
5. [Polymorphism](#polymorphism)
6. [Integration - Bringing It All Together](#integration)
7. [Testing Strategy](#testing-strategy)
8. [Common Pitfalls and Troubleshooting](#common-pitfalls)
9. [Forward References to Lesson 10](#forward-references)
10. [Glossary](#glossary)

---

## Introduction

Welcome to Lesson 9, where you'll learn the fundamental principles of **Object-Oriented Programming (OOP)**—one of the most powerful paradigms in software engineering. By the end of this lesson, you'll be able to design and build complex, maintainable systems using four core OOP concepts:

1. **Classes & Objects**: Creating blueprints for data and behavior
2. **Encapsulation**: Hiding details and protecting data integrity
3. **Inheritance**: Creating specialized versions that share common features
4. **Polymorphism**: Managing diverse types uniformly through a common interface

### Why Object-Oriented Programming?

Up until now, you've been writing **procedural code**—sequences of instructions that operate on data. OOP offers a fundamentally different approach: you model your programs as **objects** that interact with each other, much like real-world entities.

**Benefits of OOP**:
- **Organization**: Code structure mirrors problem structure
- **Reusability**: Write common code once, inherit everywhere
- **Maintainability**: Changes are localized to specific classes
- **Extensibility**: Add new types without modifying existing code
- **Natural Modeling**: Objects represent real-world entities intuitively

### Mission Context

Your Mars mission has become increasingly complex. You're managing rovers, drills, solar panels, life support systems, and navigation modules. Each piece of equipment has unique capabilities, but they also share common features. OOP provides the perfect framework for organizing this complexity.

**What You'll Build**:
- **Exercise 1**: Rover class with encapsulation (Sol 359-380)
- **Exercise 2**: MissionEquipment hierarchy with inheritance (Sol 381-393)
- **Exercise 3**: Fleet management system with polymorphism (Sol 394-404)
- **Exercise 4**: Your own intelligent system design (Sol 405-410)

### Learning Progression

This lesson follows a carefully structured progression:

1. **60% Scaffolding** (Exercise 1): Learn classes and encapsulation with extensive guidance
2. **40% Scaffolding** (Exercise 2): Apply inheritance with moderate guidance
3. **20% Scaffolding** (Exercise 3): Implement polymorphism with minimal guidance
4. **10% Scaffolding** (Exercise 4): Design your own system with conceptual prompts only

By Exercise 4, you'll be designing complete OOP systems independently!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Classes and Objects

### The Fundamental Concept

A **class** is a **blueprint** that defines what data (fields) and behaviors (methods) objects of that type will have. An **object** is a **specific instance** created from that blueprint.

**Analogy**: Think of a class as an architectural blueprint for a house. The blueprint defines rooms, dimensions, and features. Each house built from that blueprint is an object—a specific, tangible instance.

### Anatomy of a Class

```java
public class Rover {
    // FIELDS (data) - what the object knows
    private String roverId;
    private int energyLevel;

    // CONSTRUCTOR - how the object is initialized
    public Rover(String id, int energy) {
        this.roverId = id;
        this.energyLevel = energy;
    }

    // METHODS (behavior) - what the object can do
    public void move(String destination) {
        // Implementation...
    }

    public int getEnergyLevel() {
        return energyLevel;
    }
}
```

**Components Explained**:

1. **Fields (Instance Variables)**:
   - Store the object's **state** (data)
   - Each object has its own copy of these fields
   - Usually declared `private` for encapsulation (more on this soon)

2. **Constructor**:
   - Special method with the **same name as the class**
   - **No return type** (not even `void`)
   - Called automatically when you create a new object with `new`
   - Initializes the object's fields

3. **Methods (Instance Methods)**:
   - Define what the object can **do** (behavior)
   - Can access and modify the object's fields
   - Called on specific object instances

### Creating Objects (Instantiation)

Once you've defined a class, you create objects using the `new` keyword:

```java
// Create a new Rover object
Rover spirit = new Rover("Spirit", 100);
Rover opportunity = new Rover("Opportunity", 95);

// Each object is independent
spirit.move("Exploration Zone Alpha");
opportunity.move("Research Station Beta");

// Each has its own energy level
System.out.println(spirit.getEnergyLevel());     // 85 (moved, consumed energy)
System.out.println(opportunity.getEnergyLevel()); // 80 (moved, consumed energy)
```

**Key Point**: `spirit` and `opportunity` are **separate objects** created from the same `Rover` class blueprint. They have independent state—modifying one doesn't affect the other.


[ASCII Diagram Description: Class as blueprint on left creates multiple object instances on right with different field values, demonstrating one-to-many relationship.]

```
  CLASS (Blueprint)                   OBJECTS (Instances)

  +----------------+                 +------------------+
  | Rover          |                 | Rover            |
  |----------------|   creates -->   |------------------|
  | - roverId      |                 | - roverId: "R1"  |
  | - energyLevel  |                 | - energyLevel: 85|
  | - location     |                 | - location: "A3" |
  |----------------|                 |------------------|
  | + move()       |                 | + move()         |
  | + recharge()   |                 | + recharge()     |
  +----------------+                 +------------------+

                                     +------------------+
                          creates -> | Rover            |
                                     |------------------|
                                     | - roverId: "R2"  |
                                     | - energyLevel: 92|
                                     | - location: "B7" |
                                     |------------------|
                                     | + move()         |
                                     | + recharge()     |
                                     +------------------+

  One class blueprint creates many independent objects.
```

**Caption:** Each object has its own copy of the fields defined in the class. Changing one object's energy level doesn't affect another object's energy level.


### The `this` Keyword

Inside a class, `this` refers to **the current object instance**—the specific object whose method is being called.

```java
public class Rover {
    private String roverId;

    public Rover(String roverId) {
        // 'this.roverId' refers to the field
        // 'roverId' refers to the parameter
        this.roverId = roverId;
    }

    public void displayInfo() {
        // 'this' refers to the current object
        System.out.println("This rover is: " + this.roverId);
    }
}
```

**When to Use `this`**:
- **Required**: When parameter names match field names (constructor above)
- **Clarification**: To explicitly indicate you're referring to a field
- **Method Chaining**: Return `this` to chain method calls (advanced)

**Common Misunderstanding**: You don't *always* need `this` when accessing fields:

```java
public void showEnergy() {
    // These are equivalent:
    System.out.println(this.energyLevel);  // Explicit
    System.out.println(energyLevel);       // Implicit (preferred when unambiguous)
}
```

### Classes vs. Objects: Key Differences

| **Class** | **Object** |
|-----------|------------|
| Blueprint/template | Specific instance |
| Defines structure | Has actual data |
| Written once | Can create many |
| `Rover` (the concept) | `spirit`, `opportunity` (specific rovers) |

### BlueJ Object Bench

BlueJ provides the **object bench**—a visual area where you can see and interact with objects:

**Creating Objects on the Bench**:
1. Compile your class (click "Compile")
2. Right-click the class icon
3. Select `new Rover(...)` (or your class name)
4. Enter constructor parameters in the dialog
5. Object appears on the bench with a name (e.g., `rover1`)

**Interacting with Objects**:
- **Right-click object** → **Invoke method**: Call methods on the object
- **Right-click object** → **Inspect**: View all field values
- **Observe state changes**: Invoke methods, then inspect to see how fields changed

**Benefits**:
- **Visual Learning**: See objects as tangible entities
- **Interactive Testing**: Experiment without writing test code
- **Debugging**: Inspect internal state at any time

### Practical Example: Rover Class

Let's build a complete `Rover` class step-by-step:

```java
public class Rover {
    // Step 1: Define fields (what a rover "knows")
    private String roverId;
    private int energyLevel;
    private String location;

    // Step 2: Constructor (how to create a rover)
    public Rover(String id, int energy, String loc) {
        this.roverId = id;
        this.energyLevel = energy;
        this.location = loc;
    }

    // Step 3: Getters (read-only access to fields)
    public String getRoverId() {
        return roverId;
    }

    public int getEnergyLevel() {
        return energyLevel;
    }

    public String getLocation() {
        return location;
    }

    // Step 4: Behavior methods (what a rover can "do")
    public void move(String destination) {
        if (energyLevel < 15) {
            System.out.println("ERROR: Insufficient energy.");
            return;
        }
        this.location = destination;
        this.energyLevel -= 15;
        System.out.println("Moved to " + destination + ". Energy: " + energyLevel + "%");
    }

    public void recharge(int amount) {
        this.energyLevel += amount;
        if (energyLevel > 100) {
            energyLevel = 100;
        }
        System.out.println("Recharged. Energy: " + energyLevel + "%");
    }
}
```

**Using the Rover Class**:

```java
// Create two independent rovers
Rover spirit = new Rover("Spirit", 100, "Base Camp");
Rover opportunity = new Rover("Opportunity", 90, "Landing Site");

// Operate Spirit
spirit.move("Crater Rim");        // Energy: 85%
spirit.move("Rock Formation");    // Energy: 70%
spirit.recharge(30);              // Energy: 100%

// Operate Opportunity independently
opportunity.move("Sand Dunes");   // Energy: 75%

// Each rover has its own state
System.out.println(spirit.getLocation());      // "Rock Formation"
System.out.println(opportunity.getLocation()); // "Sand Dunes"
```

### Common Pitfalls

**Pitfall 1: Forgetting `new`**
```java
Rover spirit;  // Declares a variable, but NO object yet!
spirit.move("Camp");  // ERROR: NullPointerException

// FIX: Use 'new' to create the object
Rover spirit = new Rover("Spirit", 100, "Base");
```

**Pitfall 2: Confusing Class and Object**
```java
// WRONG: Can't call instance methods on the class
Rover.move("Camp");  // ERROR: Can't call instance method on class name

// CORRECT: Call instance methods on objects
Rover spirit = new Rover("Spirit", 100, "Base");
spirit.move("Camp");  // ✓ Correct
```

**Pitfall 3: Incorrect Constructor Syntax**
```java
// WRONG: Constructor has a return type
public void Rover(String id) { ... }  // This is NOT a constructor!

// CORRECT: Constructor has no return type
public Rover(String id) { ... }  // ✓ Valid constructor
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Encapsulation

### The Principle

**Encapsulation** means **hiding internal details** and exposing only what's necessary through a **public interface**. It's about protecting an object's data and ensuring it can only be modified in controlled ways.

**Real-World Analogy**: A car's steering wheel, pedals, and dashboard are your **public interface**—you interact with the car through these. The internal engine mechanics are **hidden** (encapsulated)—you don't directly manipulate pistons or fuel injection.

### Why Encapsulation Matters

**Problem Without Encapsulation**:
```java
public class Rover {
    public int energyLevel;  // PUBLIC field - anyone can modify!
}

// Elsewhere in code:
Rover spirit = new Rover();
spirit.energyLevel = -50;  // OOPS! Invalid state!
spirit.energyLevel = 200;  // OOPS! Energy should be 0-100!
```

Without encapsulation, there's **no control** over data integrity. Anyone can set invalid values, breaking your object's invariants.

**Solution With Encapsulation**:
```java
public class Rover {
    private int energyLevel;  // PRIVATE field - hidden from outside

    // PUBLIC method with validation - controlled access!
    public void setEnergyLevel(int energy) {
        if (energy < 0) {
            System.out.println("ERROR: Energy cannot be negative.");
            return;  // Reject invalid value
        }
        if (energy > 100) {
            System.out.println("WARNING: Energy capped at 100%.");
            this.energyLevel = 100;
        } else {
            this.energyLevel = energy;
        }
    }

    public int getEnergyLevel() {
        return energyLevel;
    }
}

// Now invalid values are rejected:
Rover spirit = new Rover();
spirit.setEnergyLevel(-50);  // Error message, field unchanged
spirit.setEnergyLevel(200);  // Capped at 100
```

### Access Modifiers

Java provides **access modifiers** to control visibility:

| **Modifier** | **Visibility** | **Use Case** |
|--------------|----------------|--------------|
| `private` | Only within the same class | Fields (almost always) |
| `public` | Anywhere | Methods (public interface), Classes |
| `protected` | Same class + subclasses + same package | Fields in inheritance hierarchies |
| (default) | Same package only | Rarely used explicitly |

**Best Practice**:
- **Fields**: Almost always `private` (encapsulation)
- **Methods**: `public` if part of the class's interface, `private` if internal helper
- **Classes**: `public` if meant to be used by others

### Getters and Setters

**Getter**: Method that **returns** a private field's value (read access)
**Setter**: Method that **modifies** a private field's value (write access, with validation)

```java
public class Rover {
    private String roverId;
    private int energyLevel;

    // GETTER for roverId (read-only access)
    public String getRoverId() {
        return roverId;
    }

    // GETTER for energyLevel
    public int getEnergyLevel() {
        return energyLevel;
    }

    // SETTER for energyLevel (with validation!)
    public void setEnergyLevel(int energy) {
        if (energy < 0 || energy > 100) {
            System.out.println("ERROR: Energy must be 0-100.");
            return;
        }
        this.energyLevel = energy;
    }

    // Note: No setter for roverId - it's read-only!
    // Once set in constructor, it cannot be changed
}
```

**Naming Conventions**:
- Getter: `get` + FieldName (capitalized): `getEnergyLevel()`
- Setter: `set` + FieldName (capitalized): `setEnergyLevel(int)`
- Boolean getter: `is` + FieldName: `isActive()` (for boolean fields)

### Benefits of Encapsulation

**1. Data Integrity**
```java
// Setter ensures energy stays within valid range
public void setEnergyLevel(int energy) {
    if (energy < 0) energy = 0;
    if (energy > 100) energy = 100;
    this.energyLevel = energy;
}
```

**2. Flexibility to Change Implementation**
```java
// Version 1: Store energy as percentage (0-100)
private int energyLevel;

// Later, change to decimal (0.0-1.0) internally
private double energyLevel;

// PUBLIC INTERFACE doesn't change!
public int getEnergyLevel() {
    return (int)(energyLevel * 100);  // Convert internally
}

public void setEnergyLevel(int energy) {
    this.energyLevel = energy / 100.0;  // Convert internally
}

// External code using getEnergyLevel() doesn't break!
```

**3. Easier Debugging**
```java
public void setEnergyLevel(int energy) {
    System.out.println("DEBUG: Setting energy to " + energy);  // Log changes
    if (energy < 0) {
        // Add breakpoint here to catch invalid states
        System.out.println("ERROR: Invalid energy!");
        return;
    }
    this.energyLevel = energy;
}
```

If `energyLevel` were public, you'd have no single point to log or debug changes—modifications could happen *anywhere* in your codebase!

### Encapsulation in Practice

Let's see encapsulation applied to a complete Rover class:

```java
public class Rover {
    // PRIVATE FIELDS - Hidden from outside
    private String roverId;
    private int energyLevel;
    private String location;
    private String operationalStatus;

    // PUBLIC CONSTRUCTOR - Create rover with initial state
    public Rover(String id, int energy, String loc, String status) {
        // Validation in constructor too!
        this.roverId = (id != null && !id.isEmpty()) ? id : "UNKNOWN";
        this.setEnergyLevel(energy);  // Use setter for validation
        this.setLocation(loc);
        this.operationalStatus = status;
    }

    // PUBLIC GETTERS - Read-only access
    public String getRoverId() { return roverId; }
    public int getEnergyLevel() { return energyLevel; }
    public String getLocation() { return location; }
    public String getOperationalStatus() { return operationalStatus; }

    // PUBLIC SETTERS - Controlled write access with validation
    public void setEnergyLevel(int energy) {
        if (energy < 0) {
            System.out.println("ERROR: Energy cannot be negative.");
            return;
        }
        if (energy > 100) {
            System.out.println("WARNING: Energy capped at 100%.");
            this.energyLevel = 100;
        } else {
            this.energyLevel = energy;
        }
    }

    public void setLocation(String loc) {
        if (loc == null || loc.isEmpty()) {
            System.out.println("ERROR: Invalid location.");
            return;
        }
        this.location = loc;
    }

    // PUBLIC BEHAVIOR METHODS - What the rover can do
    public void move(String destination) {
        if (energyLevel < 15) {
            System.out.println("ERROR: Insufficient energy for move.");
            return;
        }
        setLocation(destination);  // Use setter for validation
        energyLevel -= 15;
        System.out.println("Moved to " + destination);
    }

    public void recharge(int amount) {
        int newEnergy = energyLevel + amount;
        setEnergyLevel(newEnergy);  // Use setter for capping
        System.out.println("Recharged. Energy: " + energyLevel + "%");
    }

    // PRIVATE HELPER METHOD - Internal only, not part of public interface
    private boolean isLowEnergy() {
        return energyLevel < 20;
    }
}
```

**Key Observations**:
- All fields are `private`
- Public methods provide controlled access
- Validation happens in setters
- Private helper methods (`isLowEnergy()`) are hidden


[ASCII Diagram Description: Encapsulation showing private fields in inner protected box with public methods in outer interface layer, demonstrating controlled access through methods.]

```
  +-------------------------------------------------------------------+
  |                  Rover Class (Encapsulation)                      |
  |                                                                   |
  |  +-----------------------------------------------------------+   |
  |  |  PRIVATE (Hidden Internal State)                          |   |
  |  |  - roverId: String                                        |   |
  |  |  - energyLevel: int                                       |   |
  |  |  - location: String                                       |   |
  |  |  - operationalStatus: String                              |   |
  |  +-----------------------------------------------------------+   |
  |                           |                                       |
  |                  (controlled access)                              |
  |                           |                                       |
  |  +-----------------------------------------------------------+   |
  |  |  PUBLIC (Interface - External Access)                     |   |
  |  |  + getRoverId(): String                                   |   |
  |  |  + getEnergyLevel(): int                                  |   |
  |  |  + setEnergyLevel(int): void  <-- Validation here         |   |
  |  |  + move(String): void                                     |   |
  |  |  + recharge(int): void                                    |   |
  |  +-----------------------------------------------------------+   |
  +-------------------------------------------------------------------+

  Outside world can ONLY access public methods.
  Private fields are protected from invalid changes.
```

**Caption:** Encapsulation creates a protective barrier around data. External code cannot directly access private fields, ensuring all modifications go through validated setter methods.


### Testing Encapsulation in BlueJ

**Try This**:
1. Create a `Rover` object on the object bench
2. Right-click → **Inspect**: You can *view* private fields (BlueJ's inspection feature)
3. Try to modify a private field directly: **You can't!**
4. Invoke `setEnergyLevel(-50)`: Watch it reject invalid value
5. Invoke `setEnergyLevel(150)`: Watch it cap at 100

**Compiler Test**: Try writing this code:
```java
Rover spirit = new Rover("Spirit", 100, "Base", "ACTIVE");
spirit.energyLevel = 200;  // COMPILER ERROR: energyLevel is private!
```

The compiler enforces encapsulation—you **must** use public methods.

### Common Pitfalls

**Pitfall 1: Public Fields**
```java
// BAD: Public field - no encapsulation
public class Rover {
    public int energyLevel;  // Anyone can set this to anything!
}

// GOOD: Private field with public getter/setter
public class Rover {
    private int energyLevel;
    public int getEnergyLevel() { return energyLevel; }
    public void setEnergyLevel(int energy) { /* validation */ }
}
```

**Pitfall 2: Forgetting Validation in Setters**
```java
// BAD: Setter with no validation - defeats the purpose!
public void setEnergyLevel(int energy) {
    this.energyLevel = energy;  // Could be negative, over 100, etc.
}

// GOOD: Setter with proper validation
public void setEnergyLevel(int energy) {
    if (energy < 0 || energy > 100) {
        System.out.println("ERROR: Invalid energy.");
        return;
    }
    this.energyLevel = energy;
}
```

**Pitfall 3: Exposing Mutable Objects**
```java
// BAD: Returning reference to mutable internal array
public class MissionControl {
    private Rover[] fleet;

    public Rover[] getFleet() {
        return fleet;  // External code can modify this array!
    }
}

// GOOD: Return a copy, or provide read-only access methods
public Rover getRoverAt(int index) {
    if (index < 0 || index >= fleetSize) return null;
    return fleet[index];  // Return individual element
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Inheritance

### The Principle

**Inheritance** allows you to create new classes (subclasses) that **inherit** fields and methods from existing classes (superclasses/base classes). It models an **IS-A relationship**: "A Rover IS-A MissionEquipment".

**Real-World Analogy**: All vehicles (cars, trucks, motorcycles) share common features: engine, wheels, fuel tank. But each type adds specialized features. Cars have passenger seats, trucks have cargo beds, motorcycles have two wheels. Vehicle is the **base class**, Car/Truck/Motorcycle are **subclasses**.

### Why Inheritance?

**Problem Without Inheritance**:
```java
public class Rover {
    private String id;
    private int energyLevel;
    private String status;
    // Rover-specific code...
}

public class Drill {
    private String id;            // Duplicate!
    private int energyLevel;      // Duplicate!
    private String status;        // Duplicate!
    // Drill-specific code...
}

public class SolarPanel {
    private String id;            // Duplicate!
    private int energyLevel;      // Duplicate!
    private String status;        // Duplicate!
    // SolarPanel-specific code...
}
```

**Every class duplicates the same common fields and methods!**

**Solution With Inheritance**:
```java
// BASE CLASS - Common features for ALL equipment
public class MissionEquipment {
    protected String equipmentID;
    protected int energyLevel;
    protected String operationalStatus;

    public MissionEquipment(String id, int energy, String status) {
        this.equipmentID = id;
        this.energyLevel = energy;
        this.operationalStatus = status;
    }

    public int getEnergy() { return energyLevel; }
    // Other common methods...
}

// SUBCLASS - Inherits common features, adds specialized ones
public class Rover extends MissionEquipment {
    private String terrainType;  // Rover-specific
    private int speedKph;        // Rover-specific

    public Rover(String id, int energy, String status, String terrain, int speed) {
        super(id, energy, status);  // Initialize base class fields
        this.terrainType = terrain;
        this.speedKph = speed;
    }

    public void move(String destination) {
        // Rover-specific behavior
    }
}

// Another subclass
public class Drill extends MissionEquipment {
    private int drillDepth;      // Drill-specific
    private int sampleCapacity;  // Drill-specific

    public Drill(String id, int energy, String status, int depth, int capacity) {
        super(id, energy, status);  // Initialize base class fields
        this.drillDepth = depth;
        this.sampleCapacity = capacity;
    }

    public void drill(int depth) {
        // Drill-specific behavior
    }
}
```

**Benefits**:
- **Code Reuse**: Common code written once in base class
- **Logical Organization**: Hierarchy mirrors real-world relationships
- **Easy Maintenance**: Change base class, all subclasses inherit the change


[ASCII Diagram Description: Inheritance hierarchy showing MissionEquipment base class at top with three subclasses below connected by extends arrows, demonstrating IS-A relationships.]

```
                   +------------------------+
                   |  MissionEquipment      |
                   |  (Base Class)          |
                   |------------------------|
                   | # equipmentID: String  |
                   | # energyLevel: int     |
                   | # status: String       |
                   |------------------------|
                   | + displayStatus()      |
                   | + getEnergy(): int     |
                   +------------------------+
                            ^
                            | extends
              +-------------+-------------+
              |             |             |
     +--------+------+  +---+-------+  +--+-------------+
     |   Rover       |  |   Drill   |  |  SolarPanel    |
     | (Subclass)    |  |(Subclass) |  |  (Subclass)    |
     |---------------|  |-----------|  |----------------|
     |+ terrainType  |  |+ drillDepth|  |+ surfaceArea   |
     |+ speedKph     |  |+ capacity  |  |+ efficiency    |
     |---------------|  |-----------|  |----------------|
     |+ move()       |  |+ drill()   |  |+ generate()    |
     |+ scan()       |  |+ extract() |  |+ adjust()      |
     +---------------+  +-----------+  +----------------+

  IS-A Relationships:
  - Rover IS-A MissionEquipment
  - Drill IS-A MissionEquipment
  - SolarPanel IS-A MissionEquipment
```

**Caption:** Inheritance creates a hierarchy where subclasses inherit all non-private members from the base class and add their own specialized features. The upward arrow indicates the "extends" relationship.


### Inheritance Syntax

**Base Class (Superclass)**:
```java
public class MissionEquipment {
    // Common fields and methods
}
```

**Subclass (Derived Class)**:
```java
public class Rover extends MissionEquipment {
    // Rover-specific fields and methods
}
```

**The `extends` Keyword**: Establishes the inheritance relationship. `Rover extends MissionEquipment` means:
- Rover **IS-A** MissionEquipment
- Rover **inherits** all non-private fields and methods from MissionEquipment
- Rover can **add** new fields and methods
- Rover can **override** methods to provide specialized behavior

### The `super` Keyword

`super` refers to the **superclass** (base class). It's used in two main contexts:

**1. Constructor Chaining**:
```java
public class Rover extends MissionEquipment {
    private String terrainType;

    public Rover(String id, int energy, String status, String terrain) {
        // MUST call super() FIRST to initialize base class fields
        super(id, energy, status);

        // Then initialize subclass-specific fields
        this.terrainType = terrain;
    }
}
```

**RULE**: If the base class has a constructor with parameters, subclass constructors **must** call `super(...)` as the **first statement**.


[ASCII Diagram Description: Step-by-step flow showing constructor chaining from Rover subclass to MissionEquipment base class using super(), demonstrating initialization order.]

```
  Creating: Rover r = new Rover("R1", 85, "ACTIVE", "ROCKY", 15, "GPS");

  Step 1: Rover constructor called
      |
      | public Rover(String id, int energy, String status,
      |              String terrain, int speed, String navSys)
      v
  Step 2: super(id, energy, status) called
      |
      | Execution jumps to MissionEquipment constructor
      v
  +-----------------------------------------------------------+
  |  MissionEquipment Constructor                             |
  |  public MissionEquipment(String id, int energy,           |
  |                          String status)                   |
  |                                                           |
  |  Initializes:                                             |
  |  - this.equipmentID = "R1"                                |
  |  - this.energyLevel = 85                                  |
  |  - this.operationalStatus = "ACTIVE"                      |
  +-----------------------------------------------------------+
      |
      | Returns control to Rover constructor
      v
  Step 3: Continue Rover constructor
      |
      | Now initialize Rover-specific fields:
      | - this.terrainType = "ROCKY"
      | - this.speedKph = 15
      | - this.navigationSystem = "GPS"
      v
  Step 4: Rover object fully constructed
      |
      | All fields initialized (base + subclass)
      v
  [Object r is ready to use]
```

**Caption:** Constructor chaining ensures base class fields are initialized before subclass fields. The super() call must be the first statement in the subclass constructor.


**2. Calling Overridden Base Class Methods**:
```java
public class Rover extends MissionEquipment {
    @Override
    public void displayStatus() {
        super.displayStatus();  // Call base class version first
        // Then add Rover-specific information
        System.out.println("  Terrain: " + terrainType);
    }
}
```

### Inherited Members

**What Gets Inherited?**
- **Public fields/methods**: Inherited and accessible
- **Protected fields/methods**: Inherited and accessible (used for inheritance)
- **Private fields/methods**: NOT accessible (but still exist in memory)

```java
public class MissionEquipment {
    private String equipmentID;       // NOT accessible to subclasses directly
    protected int energyLevel;        // Accessible to subclasses
    public String operationalStatus;  // Accessible to subclasses

    public String getEquipmentID() {  // Inherited, accessible
        return equipmentID;
    }
}

public class Rover extends MissionEquipment {
    public void showInfo() {
        // System.out.println(equipmentID);  // ERROR: equipmentID is private
        System.out.println(energyLevel);      // ✓ OK: protected
        System.out.println(operationalStatus); // ✓ OK: public
        System.out.println(getEquipmentID()); // ✓ OK: inherited public method
    }
}
```

**Best Practice**: Use `protected` for fields that subclasses need to access, but keep them hidden from external classes.

### Method Overriding

**Overriding** means providing a **specialized implementation** of a method that's already defined in the base class.

```java
public class MissionEquipment {
    public void displayStatus() {
        System.out.println("Equipment ID: " + equipmentID);
        System.out.println("Energy: " + energyLevel + "%");
    }
}

public class Rover extends MissionEquipment {
    private String terrainType;

    // OVERRIDE: Specialized version for Rover
    @Override  // Annotation (good practice!)
    public void displayStatus() {
        super.displayStatus();  // Call base version first
        // Add Rover-specific info
        System.out.println("Terrain: " + terrainType);
        System.out.println("Speed: " + speedKph + " kph");
    }
}
```


[ASCII Diagram Description: Method overriding showing base class method and subclass override with @Override annotation, highlighting how subclass provides specialized implementation.]

```
  SUPERCLASS METHOD                    SUBCLASS OVERRIDE

  +---------------------------+        +---------------------------+
  | MissionEquipment          |        | Rover                     |
  |---------------------------|        |---------------------------|
  | public void displayStatus()|       | @Override                 |
  | {                         |        | public void displayStatus()|
  |   println("Equipment ID:")|   -->  | {                         |
  |   println("Energy: ")     |        |   super.displayStatus()   |
  | }                         |        |   println("Terrain: ")    |
  |                           |        |   println("Speed: ")      |
  +---------------------------+        | }                         |
                                       +---------------------------+
       Base Implementation                 Specialized Implementation
            (generic)                         (adds Rover details)

  Flow when rover.displayStatus() is called:
  1. Enters Rover.displayStatus()
  2. Calls super.displayStatus() --> MissionEquipment version executes
  3. Returns to Rover.displayStatus()
  4. Executes Rover-specific println statements
```

**Caption:** Method overriding allows subclasses to provide specialized behavior while optionally calling the base class implementation using super. The @Override annotation helps catch errors at compile time.


**The `@Override` Annotation**:
- **Not required**, but **highly recommended**
- Tells the compiler: "I'm intentionally overriding a base class method"
- If method signature doesn't match base class, compiler gives an error
- Prevents accidental bugs (typos, wrong parameters)

**Rules for Overriding**:
1. Method signature must match exactly (same name, parameters)
2. Return type must be the same (or a subclass, "covariant returns")
3. Access level can't be more restrictive (can't make public method private)

**Common Pattern**: Call `super.methodName()` first, then add specialized behavior.

### Class Hierarchy Example

Let's build a complete MissionEquipment hierarchy:

```java
// BASE CLASS
public class MissionEquipment {
    protected String equipmentID;
    protected int energyLevel;
    protected String operationalStatus;

    public MissionEquipment(String id, int energy, String status) {
        this.equipmentID = id;
        this.energyLevel = (energy < 0) ? 0 : (energy > 100) ? 100 : energy;
        this.operationalStatus = status;
    }

    public void displayStatus() {
        System.out.println("  Equipment ID: " + equipmentID);
        System.out.println("  Energy Level: " + energyLevel + "%");
        System.out.println("  Status: " + operationalStatus);
    }

    public int getEnergy() { return energyLevel; }
    public void setEnergy(int energy) {
        this.energyLevel = (energy < 0) ? 0 : (energy > 100) ? 100 : energy;
    }
    public String getEquipmentID() { return equipmentID; }
}

// SUBCLASS 1: Rover
public class Rover extends MissionEquipment {
    private String terrainType;
    private int speedKph;
    private String navigationSystem;

    public Rover(String id, int energy, String status,
                 String terrain, int speed, String navSys) {
        super(id, energy, status);  // Initialize base class
        this.terrainType = terrain;
        this.speedKph = speed;
        this.navigationSystem = navSys;
    }

    // Rover-specific method
    public void move(String destination) {
        if (energyLevel < 15) {
            System.out.println("ERROR: Insufficient energy.");
            return;
        }
        System.out.println("Moving to " + destination + "...");
        energyLevel -= 15;
    }

    // Override to add specialized information
    @Override
    public void displayStatus() {
        super.displayStatus();  // Common info
        System.out.println("  Terrain: " + terrainType);
        System.out.println("  Speed: " + speedKph + " kph");
        System.out.println("  Navigation: " + navigationSystem);
    }
}

// SUBCLASS 2: Drill
public class Drill extends MissionEquipment {
    private int drillDepth;
    private int sampleCapacity;

    public Drill(String id, int energy, String status, int depth, int capacity) {
        super(id, energy, status);
        this.drillDepth = depth;
        this.sampleCapacity = capacity;
    }

    public void drill(int targetDepth) {
        if (energyLevel < 30) {
            System.out.println("ERROR: Insufficient energy.");
            return;
        }
        System.out.println("Drilling to " + targetDepth + "m...");
        energyLevel -= 30;
    }

    @Override
    public void displayStatus() {
        super.displayStatus();
        System.out.println("  Drill Depth: " + drillDepth + "m");
        System.out.println("  Sample Capacity: " + sampleCapacity + " kg");
    }
}

// SUBCLASS 3: SolarPanel
public class SolarPanel extends MissionEquipment {
    private double surfaceArea;
    private double efficiency;

    public SolarPanel(String id, int energy, String status,
                     double area, double eff) {
        super(id, energy, status);
        this.surfaceArea = area;
        this.efficiency = eff;
    }

    public int generateEnergy() {
        double generated = (surfaceArea * efficiency) / 10.0;
        int energyGenerated = (int) generated;
        energyLevel += energyGenerated;
        if (energyLevel > 100) energyLevel = 100;
        return energyGenerated;
    }

    @Override
    public void displayStatus() {
        super.displayStatus();
        System.out.println("  Surface Area: " + surfaceArea + " m²");
        System.out.println("  Efficiency: " + efficiency + "%");
    }
}
```

**Visual Hierarchy**:
```
         MissionEquipment (base class)
                 |
     +-----------+-----------+
     |           |           |
   Rover       Drill    SolarPanel
 (subclass)  (subclass)  (subclass)
```

**Using the Hierarchy**:
```java
// Create instances of each type
Rover spirit = new Rover("ROV-001", 100, "ACTIVE", "Rocky", 15, "GPS");
Drill deepCore = new Drill("DRL-001", 80, "ACTIVE", 50, 10);
SolarPanel panel = new SolarPanel("SOL-001", 100, "ACTIVE", 25.0, 92.0);

// All have inherited methods
System.out.println(spirit.getEnergy());    // 100 (inherited)
System.out.println(deepCore.getEnergy());  // 80 (inherited)
System.out.println(panel.getEnergy());     // 100 (inherited)

// Each has specialized methods
spirit.move("Crater Rim");       // Rover-specific
deepCore.drill(40);              // Drill-specific
panel.generateEnergy();          // SolarPanel-specific

// displayStatus() shows specialized info for each
spirit.displayStatus();     // Shows terrain, speed, navigation
deepCore.displayStatus();   // Shows drill depth, capacity
panel.displayStatus();      // Shows surface area, efficiency
```

### IS-A Relationship

Inheritance creates an **IS-A** relationship:
- Rover **IS-A** MissionEquipment
- Drill **IS-A** MissionEquipment
- SolarPanel **IS-A** MissionEquipment

**Important Implication**: Anywhere a `MissionEquipment` is expected, you can provide a `Rover`, `Drill`, or `SolarPanel`. This is the foundation of **polymorphism** (next section).

```java
public void checkEnergy(MissionEquipment equipment) {
    System.out.println("Energy: " + equipment.getEnergy() + "%");
}

// Can pass ANY subclass!
checkEnergy(new Rover(...));      // ✓ Rover IS-A MissionEquipment
checkEnergy(new Drill(...));      // ✓ Drill IS-A MissionEquipment
checkEnergy(new SolarPanel(...)); // ✓ SolarPanel IS-A MissionEquipment
```

### BlueJ Class Diagram

BlueJ visualizes inheritance with **arrows**:

```
MissionEquipment
     ↑    ↑    ↑
     |    |    |
   Rover Drill SolarPanel
```

The arrow points **from subclass to superclass** (from child to parent).

**In BlueJ**:
1. Compile all classes
2. View the class diagram
3. See inheritance arrows connecting subclasses to base class
4. Right-click a subclass → "Open Editor" → See `extends` keyword

### Common Pitfalls

**Pitfall 1: Forgetting `super()` Call**
```java
public class Rover extends MissionEquipment {
    public Rover(String id, int energy, String status, String terrain) {
        // ERROR: No super() call!
        this.terrainType = terrain;
    }
}

// FIX: Call super() first
public Rover(String id, int energy, String status, String terrain) {
    super(id, energy, status);  // ✓ Initialize base class
    this.terrainType = terrain;
}
```

**Pitfall 2: Wrong Method Signature in Override**
```java
public class MissionEquipment {
    public void displayStatus() { ... }
}

public class Rover extends MissionEquipment {
    // WRONG: Different signature (added parameter) - NOT an override!
    public void displayStatus(String message) { ... }
}

// FIX: Match signature exactly
@Override
public void displayStatus() { ... }  // ✓ Correct override
```

**Pitfall 3: Making Overridden Method More Restrictive**
```java
public class MissionEquipment {
    public void displayStatus() { ... }  // public
}

public class Rover extends MissionEquipment {
    // ERROR: Can't make it private (more restrictive)!
    @Override
    private void displayStatus() { ... }
}

// FIX: Keep same or less restrictive access level
@Override
public void displayStatus() { ... }  // ✓ Same access level
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Polymorphism

### The Principle

**Polymorphism** means "many forms." In OOP, it means you can treat objects of different types **uniformly** through a **common interface** (base class or interface), and each object responds with its **own specialized behavior** at **runtime**.

**Real-World Analogy**: You press the "start" button on different vehicles—car, motorcycle, truck. Each vehicle starts differently (turn key, push button, etc.), but you use the same "start" command for all. The vehicle type determines what actually happens at runtime.

### Why Polymorphism?

**Problem**: You need to manage a diverse collection of equipment (Rovers, Drills, SolarPanels). How do you write code that works with all types without knowing specific types?

**Without Polymorphism** (ugly solution):
```java
public class MissionControl {
    private Rover[] rovers;
    private Drill[] drills;
    private SolarPanel[] panels;

    public void statusReportAll() {
        // Separate loops for each type - repetitive!
        for (int i = 0; i < rovers.length; i++) {
            rovers[i].displayStatus();
        }
        for (int i = 0; i < drills.length; i++) {
            drills[i].displayStatus();
        }
        for (int i = 0; i < panels.length; i++) {
            panels[i].displayStatus();
        }
    }
}
```

**With Polymorphism** (elegant solution):
```java
public class MissionControl {
    private MissionEquipment[] fleet;  // ONE array for ALL types!

    public void statusReportAll() {
        // ONE loop works for all types!
        for (int i = 0; i < fleet.length; i++) {
            fleet[i].displayStatus();  // Runtime determines which version to call
        }
    }
}
```

**Key Benefits**:
- **Uniform Interface**: Treat diverse types the same way
- **Extensibility**: Add new equipment types without changing MissionControl
- **Simplicity**: Write code once, works for all subclasses

### Polymorphic References

**Core Concept**: A **base class reference** can point to a **subclass object**.

```java
// Base class reference → Subclass object
MissionEquipment equipment = new Rover("ROV-001", 100, "ACTIVE", "Rocky", 15, "GPS");
```

**What this means**:
- Variable type: `MissionEquipment` (base class)
- Actual object: `Rover` (subclass)
- Compiler knows: "This is a MissionEquipment"
- Runtime knows: "This is actually a Rover"

**Polymorphic Array**:
```java
MissionEquipment[] fleet = new MissionEquipment[10];
fleet[0] = new Rover("ROV-001", 100, "ACTIVE", "Rocky", 15, "GPS");
fleet[1] = new Drill("DRL-001", 80, "ACTIVE", 50, 10);
fleet[2] = new SolarPanel("SOL-001", 100, "ACTIVE", 25.0, 92.0);
fleet[3] = new Rover("ROV-002", 90, "ACTIVE", "Sandy", 18, "GPS");

// Array holds diverse types, all treated as MissionEquipment
```

### Runtime Method Resolution (Dynamic Dispatch)

When you call an **overridden method** on a polymorphic reference, Java determines **at runtime** which version of the method to execute, based on the **actual object type**.

```java
MissionEquipment equipment = new Rover(...);
equipment.displayStatus();  // Calls Rover's displayStatus() at runtime!
```

**Process**:
1. **Compile time**: Compiler checks that `MissionEquipment` has a `displayStatus()` method ✓
2. **Runtime**: Java looks at the actual object type (`Rover`) and calls `Rover.displayStatus()`

**Another Example**:
```java
MissionEquipment[] fleet = new MissionEquipment[3];
fleet[0] = new Rover(...);
fleet[1] = new Drill(...);
fleet[2] = new SolarPanel(...);

for (int i = 0; i < 3; i++) {
    fleet[i].displayStatus();  // Polymorphic call!
}

// Output:
// Rover's displayStatus() executes (shows terrain, speed, navigation)
// Drill's displayStatus() executes (shows drill depth, capacity)
// SolarPanel's displayStatus() executes (shows surface area, efficiency)
```

**Key Point**: Same method call (`displayStatus()`), different behavior depending on actual object type. This is **polymorphism** in action!


[ASCII Diagram Description: Polymorphic array showing MissionEquipment base class array holding different subclass objects, demonstrating runtime method dispatch to appropriate subclass methods.]

```
  MissionEquipment[] fleet = new MissionEquipment[3];

  +---------------------------------------------------------------+
  | fleet[0] = new Rover(...)                                     |
  | fleet[1] = new Drill(...)                                     |
  | fleet[2] = new SolarPanel(...)                                |
  +---------------------------------------------------------------+

  Memory Layout (Polymorphic Array):

  fleet:  [  MissionEquipment  |  MissionEquipment  |  MissionEquipment  ]
               reference              reference             reference
                  |                      |                      |
                  v                      v                      v
           +----------+          +----------+           +-------------+
           |  Rover   |          |  Drill   |           | SolarPanel  |
           | (actual) |          | (actual) |           |  (actual)   |
           +----------+          +----------+           +-------------+

  Polymorphic Method Call:

  for (int i = 0; i < fleet.length; i++) {
      fleet[i].displayStatus();  <--- SAME METHOD CALL
  }

  Runtime Dispatch:
  - fleet[0].displayStatus() --> Rover.displayStatus() executes
      Output: Equipment ID, Energy, Terrain, Speed, Navigation

  - fleet[1].displayStatus() --> Drill.displayStatus() executes
      Output: Equipment ID, Energy, Drill Depth, Capacity

  - fleet[2].displayStatus() --> SolarPanel.displayStatus() executes
      Output: Equipment ID, Energy, Surface Area, Efficiency

  Same method call, DIFFERENT behavior based on actual object type!
```

**Caption:** Polymorphism allows a base class array to hold different subclass objects. At runtime, Java determines which subclass method to call based on the actual object type, not the reference type. This enables writing code once that works for all current and future subclasses.


### Abstract Classes and Methods

An **abstract class** is a class that **cannot be instantiated directly**. It serves as a **blueprint** for subclasses.

An **abstract method** is a method declared **without implementation**. Subclasses **must** provide the implementation.

**Why Abstract Classes?**:
- **Enforce contracts**: Force all subclasses to implement certain methods
- **Prevent instantiation**: Some classes are too generic to instantiate (e.g., "MissionEquipment" without specifying type)
- **Polymorphism**: Provide common type for polymorphic collections

**Syntax**:
```java
// ABSTRACT BASE CLASS
public abstract class MissionEquipment {
    protected String equipmentID;
    protected int energyLevel;

    // Concrete methods (have implementation)
    public MissionEquipment(String id, int energy) {
        this.equipmentID = id;
        this.energyLevel = energy;
    }

    public int getEnergy() {
        return energyLevel;
    }

    // ABSTRACT METHOD (no implementation!)
    public abstract void performMaintenanceCheck();
}
```


[ASCII Diagram Description: Abstract class showing abstract methods without implementation and concrete methods with implementation, plus indication that abstract classes cannot be instantiated directly.]

```
  +----------------------------------------------------------------+
  |  public abstract class MissionEquipment                        |
  +----------------------------------------------------------------+
  |  # equipmentID: String                                         |
  |  # energyLevel: int                                            |
  +----------------------------------------------------------------+
  |  CONCRETE METHODS (have implementation):                       |
  |  + MissionEquipment(String id, int energy) { ... }             |
  |  + getEnergy(): int { return energyLevel; }                    |
  |  + displayStatus(): void { println(...); }                     |
  +----------------------------------------------------------------+
  |  ABSTRACT METHODS (no implementation - must be overridden):    |
  |  + performMaintenanceCheck(): void  <-- No body { }            |
  +----------------------------------------------------------------+
              |
              | Cannot instantiate abstract class:
              | MissionEquipment eq = new MissionEquipment(...);  X ERROR!
              |
              v
  +----------------------------------------------------------------+
  |  Concrete Subclasses MUST implement all abstract methods:      |
  +----------------------------------------------------------------+

  public class Rover extends MissionEquipment {
      @Override
      public void performMaintenanceCheck() {
          // Rover-specific maintenance implementation
          System.out.println("Checking navigation system...");
          System.out.println("Checking wheel integrity...");
      }
  }

  public class Drill extends MissionEquipment {
      @Override
      public void performMaintenanceCheck() {
          // Drill-specific maintenance implementation
          System.out.println("Checking drill bit condition...");
          System.out.println("Checking sample storage...");
      }
  }

  Now CAN instantiate concrete subclasses:
  MissionEquipment rover = new Rover(...);  ✓ OK
  MissionEquipment drill = new Drill(...);  ✓ OK
```

**Caption:** Abstract classes cannot be instantiated but provide a template for subclasses. Abstract methods enforce that all subclasses must provide their own implementation. This ensures consistency while allowing flexibility.


**Rules**:
- Abstract class declared with `abstract` keyword
- Abstract methods declared with `abstract` keyword, **no body** (no `{}`)
- Abstract classes **cannot be instantiated**:
  ```java
  MissionEquipment generic = new MissionEquipment(...);  // ERROR!
  ```
- Subclasses **must** implement all abstract methods (or be abstract themselves)

**Implementing Abstract Methods in Subclasses**:
```java
public class Rover extends MissionEquipment {
    // MUST implement abstract method from base class
    @Override
    public void performMaintenanceCheck() {
        System.out.println("Checking navigation system...");
        System.out.println("Checking wheel integrity...");
        // Rover-specific maintenance
    }
}

public class Drill extends MissionEquipment {
    @Override
    public void performMaintenanceCheck() {
        System.out.println("Checking drill bit condition...");
        System.out.println("Checking sample storage...");
        // Drill-specific maintenance
    }
}
```

**Benefits**:
- **Consistency**: All subclasses guaranteed to have `performMaintenanceCheck()` method
- **Polymorphism**: Can call `equipment.performMaintenanceCheck()` on any MissionEquipment, runtime dispatches to correct version
- **Flexibility**: Each subclass provides its own specialized implementation

### Polymorphism Example: MissionControl

Let's build a complete polymorphic system:

```java
// ABSTRACT BASE CLASS
public abstract class MissionEquipment {
    protected String equipmentID;
    protected int energyLevel;
    protected String operationalStatus;

    public MissionEquipment(String id, int energy, String status) {
        this.equipmentID = id;
        this.energyLevel = energy;
        this.operationalStatus = status;
    }

    // Concrete methods
    public void displayStatus() {
        System.out.println("  Equipment ID: " + equipmentID);
        System.out.println("  Energy: " + energyLevel + "%");
        System.out.println("  Status: " + operationalStatus);
    }

    public int getEnergy() { return energyLevel; }
    public String getEquipmentID() { return equipmentID; }

    // ABSTRACT METHOD - subclasses must implement
    public abstract void performMaintenanceCheck();
}

// SUBCLASSES (Rover, Drill, SolarPanel)
// [Implementations from previous section...]

// POLYMORPHIC CONTROLLER
public class MissionControl {
    private MissionEquipment[] fleet;  // POLYMORPHIC ARRAY
    private int fleetSize;
    private int capacity;

    public MissionControl(int capacity) {
        this.capacity = capacity;
        this.fleet = new MissionEquipment[capacity];
        this.fleetSize = 0;
    }

    // POLYMORPHIC PARAMETER - accepts ANY MissionEquipment subclass
    public void addEquipment(MissionEquipment equipment) {
        if (fleetSize >= capacity) {
            System.out.println("ERROR: Fleet at capacity.");
            return;
        }
        fleet[fleetSize] = equipment;  // Polymorphic assignment!
        fleetSize++;
        System.out.println("+ Added: " + equipment.getEquipmentID());
    }

    // POLYMORPHIC METHOD - works with any equipment type
    public void statusReportAll() {
        System.out.println("STATUS REPORT:");
        for (int i = 0; i < fleetSize; i++) {
            System.out.println("\n" + fleet[i].getEquipmentID() + ":");
            fleet[i].displayStatus();  // RUNTIME DISPATCH!
        }
    }

    // POLYMORPHIC METHOD - calls abstract method
    public void maintenanceCheckAll() {
        System.out.println("MAINTENANCE CHECK:");
        for (int i = 0; i < fleetSize; i++) {
            fleet[i].performMaintenanceCheck();  // RUNTIME DISPATCH!
            System.out.println();
        }
    }
}
```

**Using the Polymorphic System**:
```java
// Create MissionControl
MissionControl control = new MissionControl(10);

// Add diverse equipment types
control.addEquipment(new Rover("ROV-001", 100, "ACTIVE", "Rocky", 15, "GPS"));
control.addEquipment(new Drill("DRL-001", 80, "ACTIVE", 50, 10));
control.addEquipment(new SolarPanel("SOL-001", 100, "ACTIVE", 25.0, 92.0));
control.addEquipment(new Rover("ROV-002", 90, "ACTIVE", "Sandy", 18, "GPS"));

// Polymorphic method calls work on entire fleet!
control.statusReportAll();       // Calls displayStatus() on each (runtime dispatch)
control.maintenanceCheckAll();   // Calls performMaintenanceCheck() on each
```

**Output**:
```
STATUS REPORT:

ROV-001:
  Equipment ID: ROV-001
  Energy: 100%
  Status: ACTIVE
  Terrain: Rocky
  Speed: 15 kph
  Navigation: GPS

DRL-001:
  Equipment ID: DRL-001
  Energy: 80%
  Status: ACTIVE
  Drill Depth: 50m
  Sample Capacity: 10 kg

SOL-001:
  Equipment ID: SOL-001
  Energy: 100%
  Status: ACTIVE
  Surface Area: 25.0 m²
  Efficiency: 92.0%

...
```

**Notice**: MissionControl doesn't know or care about specific types. It treats everything as `MissionEquipment`, but each object responds with its own specialized behavior!

### The Power of Polymorphism

**Extensibility**: Add new equipment types without modifying MissionControl:

```java
// NEW SUBCLASS - No changes to MissionControl needed!
public class Excavator extends MissionEquipment {
    private int bucketCapacity;

    public Excavator(String id, int energy, String status, int capacity) {
        super(id, energy, status);
        this.bucketCapacity = capacity;
    }

    @Override
    public void performMaintenanceCheck() {
        System.out.println("Checking hydraulic system...");
        System.out.println("Checking bucket integrity...");
    }

    @Override
    public void displayStatus() {
        super.displayStatus();
        System.out.println("  Bucket Capacity: " + bucketCapacity + " m³");
    }
}

// ADD TO FLEET - works automatically!
control.addEquipment(new Excavator("EXC-001", 95, "ACTIVE", 5));
control.statusReportAll();  // Includes Excavator now!
control.maintenanceCheckAll();  // Excavator's maintenance check runs!
```

**MissionControl didn't change at all!** This is the power of polymorphism—code that works with the base class automatically works with all current and future subclasses.

### Common Pitfalls

**Pitfall 1: Trying to Instantiate Abstract Class**
```java
// ERROR: Cannot instantiate abstract class
MissionEquipment generic = new MissionEquipment("GEN", 100, "ACTIVE");

// FIX: Instantiate concrete subclass
MissionEquipment rover = new Rover("ROV-001", 100, "ACTIVE", ...);
```

**Pitfall 2: Forgetting to Implement Abstract Methods**
```java
// ERROR: Must implement abstract method from base class
public class Excavator extends MissionEquipment {
    // Compiler error: performMaintenanceCheck() not implemented!
}

// FIX: Implement all abstract methods
public class Excavator extends MissionEquipment {
    @Override
    public void performMaintenanceCheck() {
        // Implementation
    }
}
```

**Pitfall 3: Casting Without Checking Type**
```java
MissionEquipment equipment = fleet[0];  // Might be any subclass

// DANGEROUS: What if it's not a Rover?
Rover rover = (Rover) equipment;  // ClassCastException if equipment is Drill!
rover.move("Camp");

// SAFE: Check type first
if (equipment instanceof Rover) {
    Rover rover = (Rover) equipment;
    rover.move("Camp");
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Integration

### Bringing It All Together

You've learned the four core OOP concepts individually. Now let's see how they work **together** in a cohesive system.

**The Four Pillars in One System**:

1. **Classes & Objects**: Define blueprints (classes) and create instances (objects)
2. **Encapsulation**: Hide internal details, provide controlled access
3. **Inheritance**: Create specialized subclasses that inherit common features
4. **Polymorphism**: Manage diverse types uniformly through common interface

### Design Process

When designing an OOP system, follow this process:

**Step 1: Identify Objects**
- What **entities** exist in your domain?
- Mars mission: Rovers, Drills, SolarPanels, LifeSupportUnits, NavigationModules...

**Step 2: Identify Common Features**
- What do these entities **share**?
- All equipment: ID, energy level, operational status

**Step 3: Design Class Hierarchy**
- Create **base class** for common features
- Create **subclasses** for specialized features
```
        MissionEquipment (base)
            /       |       \
         Rover    Drill  SolarPanel
```

**Step 4: Apply Encapsulation**
- Make fields **private** or **protected**
- Provide **public methods** for controlled access
- **Validate** inputs in setters

**Step 5: Design Polymorphic Interface**
- What methods should **all** subclasses have?
- Make them **abstract** if each subclass needs specialized behavior
- Example: `performMaintenanceCheck()` - every equipment type, but different implementation

**Step 6: Create Controller/Manager**
- Build a class that manages collections of objects **polymorphically**
- Example: `MissionControl` manages `MissionEquipment[]` array

### Complete System Example

Let's walk through a complete system design:

**Domain**: Life Support System for Mars habitat

**Step 1: Identify Objects**
- OxygenGenerator
- WaterRecycler
- TemperatureRegulator

**Step 2: Common Features**
- All have: unitID, powerLevel, operationalStatus, alertLevel
- All need: emergency protocol handling

**Step 3: Design Hierarchy**
```
      LifeSupportUnit (abstract base class)
          /       |           \
  OxygenGen  WaterRecycler  TempRegulator
```

**Step 4: Apply Encapsulation**
```java
public abstract class LifeSupportUnit {
    // PRIVATE/PROTECTED fields
    protected String unitID;
    protected int powerLevel;
    protected String operationalStatus;
    protected int alertLevel;

    // PUBLIC constructor with validation
    public LifeSupportUnit(String id, int power, String status) {
        this.unitID = (id != null) ? id : "UNKNOWN";
        this.powerLevel = (power < 0) ? 0 : (power > 100) ? 100 : power;
        this.operationalStatus = status;
        this.alertLevel = 0;
    }

    // PUBLIC methods for controlled access
    public int getPower() { return powerLevel; }
    public void setPower(int power) {
        this.powerLevel = (power < 0) ? 0 : (power > 100) ? 100 : power;
    }
}
```

**Step 5: Polymorphic Interface**
```java
public abstract class LifeSupportUnit {
    // ...

    // ABSTRACT METHOD - forces all subclasses to implement
    public abstract void performEmergencyProtocol();
}

// Subclasses provide specialized implementations
public class OxygenGenerator extends LifeSupportUnit {
    @Override
    public void performEmergencyProtocol() {
        System.out.println("Increasing oxygen production to 150%!");
        // Oxygen-specific emergency response
    }
}

public class WaterRecycler extends LifeSupportUnit {
    @Override
    public void performEmergencyProtocol() {
        System.out.println("Entering water conservation mode!");
        // Water-specific emergency response
    }
}
```

**Step 6: Polymorphic Controller**
```java
public class LifeSupportControl {
    private LifeSupportUnit[] units;  // POLYMORPHIC ARRAY
    private int unitCount;

    public LifeSupportControl(int capacity) {
        this.units = new LifeSupportUnit[capacity];
        this.unitCount = 0;
    }

    // POLYMORPHIC PARAMETER
    public void addUnit(LifeSupportUnit unit) {
        units[unitCount] = unit;
        unitCount++;
    }

    // POLYMORPHIC METHOD - works with all unit types
    public void emergencyProtocolAll() {
        for (int i = 0; i < unitCount; i++) {
            units[i].performEmergencyProtocol();  // RUNTIME DISPATCH!
        }
    }
}
```

### Design Decisions

**When to Use Inheritance**:
✓ **Use when**: IS-A relationship exists (Rover IS-A MissionEquipment)
✗ **Don't use when**: Relationship is HAS-A (Rover HAS-A Engine) → use composition instead

**When to Make a Class Abstract**:
✓ **Use when**: Class is too generic to instantiate directly
✓ **Use when**: You want to force subclasses to implement certain methods
✗ **Don't use when**: The class represents a concrete, instantiable entity

**When to Make a Method Abstract**:
✓ **Use when**: Every subclass needs the method, but implementation differs
✗ **Don't use when**: You can provide a reasonable default implementation

**Protected vs. Private Fields**:
- **Use protected**: When subclasses need direct access
- **Use private**: When even subclasses shouldn't access directly (use getters/setters)

### Real-World Considerations

**Maintainability**:
- **Good Design**: Change base class → all subclasses inherit the change
- **Bad Design**: Copy-paste code across classes → must change in multiple places

**Testability**:
- **Good Design**: Test base class methods once
- **Good Design**: Test each subclass's specialized methods independently
- **Bad Design**: No inheritance → must test common code in every class

**Extensibility**:
- **Good Design**: Add new subclass → existing code works automatically
- **Bad Design**: Add new type → must modify controller/manager classes

### Integration Checklist

When building an OOP system, verify:

✓ **Classes and Objects**:
- [ ] Each class has a clear, single purpose
- [ ] Objects model real-world entities
- [ ] Constructor initializes all fields properly

✓ **Encapsulation**:
- [ ] All fields are private or protected
- [ ] Public methods provide controlled access
- [ ] Validation in setters protects invariants

✓ **Inheritance**:
- [ ] Base class contains common features
- [ ] Subclasses add specialized features
- [ ] Constructors use super() for chaining
- [ ] Method overrides use @Override annotation

✓ **Polymorphism**:
- [ ] Base class provides polymorphic type
- [ ] Controller uses base class arrays/parameters
- [ ] Methods dispatch to correct subclass at runtime
- [ ] System is extensible (new subclasses work automatically)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Testing Strategy

### Manual Testing in BlueJ

Since we're not using JUnit yet (that's Lesson 10!), you'll perform **structured manual testing** using BlueJ's object bench and test methods.

### Testing Classes and Encapsulation

**Test Objective**: Verify object creation, field initialization, encapsulation

**BlueJ Workflow**:
1. **Compile the class**
2. **Create object**: Right-click class → `new Rover(...)`
3. **Invoke methods**: Right-click object → test getters, setters, behavior methods
4. **Inspect state**: Right-click object → "Inspect" → view field values
5. **Verify encapsulation**: Try to access private fields directly (should fail)

**Test Cases for Exercise 1 (Rover)**:

✓ **Normal Case**:
```
Create: Rover("Spirit", 100, "Base Camp", "ACTIVE")
Test getters: getRoverId() → "Spirit", getEnergyLevel() → 100
Invoke move("Zone Delta"): Energy should reduce to 85
Invoke recharge(20): Energy should increase to 100 (capped)
```

✓ **Edge Case - Zero Energy**:
```
Create: Rover("LowPower", 0, "Remote", "STANDBY")
Invoke move("Nearby"): Should show error, not move
```

✓ **Edge Case - Invalid Setter Values**:
```
Create: Rover("Test", 50, "Site", "ACTIVE")
Invoke setEnergyLevel(-50): Should reject, energy unchanged
Invoke setEnergyLevel(150): Should cap at 100
Invoke setLocation(null): Should reject, location unchanged
```

✓ **Encapsulation Test**:
```java
// Try writing code:
Rover spirit = new Rover("Spirit", 100, "Base", "ACTIVE");
spirit.energyLevel = 200;  // Compiler error: energyLevel is private!
```

### Testing Inheritance

**Test Objective**: Verify subclasses inherit base class members, constructor chaining works

**Test Cases for Exercise 2**:

✓ **Inheritance Verification**:
```
Create: Rover("ROV-001", 100, "ACTIVE", "Rocky", 15, "GPS")
Invoke inherited method: getEnergy() → 100 (inherited from MissionEquipment)
Invoke inherited method: setEnergy(75) → energy changes to 75
Invoke specialized method: move("Camp") → Rover-specific behavior
```

✓ **Constructor Chaining**:
```
Create: Drill("DRL-001", 80, "ACTIVE", 50, 7, 10)
Inspect: Check that base class fields (equipmentID, energyLevel) are initialized
Inspect: Check that subclass fields (drillDepth, sampleCapacity) are initialized
```

✓ **Method Overriding**:
```
Create: Rover(...), Drill(...), SolarPanel(...)
Invoke displayStatus() on each
Verify: Each shows base class info + specialized info
```

### Testing Polymorphism

**Test Objective**: Verify polymorphic arrays, runtime method dispatch, abstract methods

**Test Cases for Exercise 3**:

✓ **Polymorphic Array**:
```
Create: MissionControl(10)
Add: Rover("ROV-001", ...), Drill("DRL-001", ...), SolarPanel("SOL-001", ...)
Invoke: displayFleetSummary() → Should show all 3 equipment units
```

✓ **Runtime Method Dispatch**:
```
Invoke: statusReportAll()
Verify: Rover shows terrain/speed, Drill shows depth/capacity, SolarPanel shows area/efficiency
Result: Same method call (displayStatus), different behavior per type!
```

✓ **Abstract Method Polymorphism**:
```
Invoke: maintenanceCheckAll()
Verify: Rover checks navigation, Drill checks bit, SolarPanel checks alignment
Result: Each subclass's performMaintenanceCheck() implementation executes
```

✓ **Abstract Class Restriction**:
```java
// Try writing code:
MissionEquipment generic = new MissionEquipment("GEN", 100, "ACTIVE");
// Compiler error: MissionEquipment is abstract, cannot be instantiated!
```

### Test Documentation

**Document your tests** in comments or a simple text file:

```java
/**
 * TEST RESULTS - Exercise 1: Rover Class
 * ======================================
 *
 * TEST 1: Normal Operation
 * - Created Rover("Spirit", 100, "Base", "ACTIVE")
 * - move("Zone Delta"): Energy reduced to 85 ✓
 * - recharge(20): Energy increased to 100 ✓
 * - PASS
 *
 * TEST 2: Edge Case - Zero Energy
 * - Created Rover("LowPower", 0, "Remote", "STANDBY")
 * - move("Nearby"): Error message displayed, no move ✓
 * - PASS
 *
 * TEST 3: Invalid Setter Values
 * - setEnergyLevel(-50): Rejected, energy unchanged ✓
 * - setEnergyLevel(150): Capped at 100 ✓
 * - setLocation(null): Rejected, location unchanged ✓
 * - PASS
 *
 * TEST 4: Encapsulation
 * - Attempted direct field access: Compiler error ✓
 * - PASS
 *
 * ALL TESTS PASSED ✓
 */
```

### Preview: JUnit (Lesson 10)

Right now, you're testing **manually**—creating objects, invoking methods, checking output visually. In Lesson 10, you'll learn **JUnit**, which automates this process:

**Manual (Now)**:
```java
Rover spirit = new Rover("Spirit", 100, "Base", "ACTIVE");
spirit.move("Zone Delta");
System.out.println(spirit.getEnergyLevel());  // Visually check: should be 85
```

**Automated (Lesson 10)**:
```java
@Test
public void testMove() {
    Rover spirit = new Rover("Spirit", 100, "Base", "ACTIVE");
    spirit.move("Zone Delta");
    assertEquals(85, spirit.getEnergyLevel());  // Automatic verification!
}
```

**Benefits of JUnit** (coming soon!):
- **Automated**: Run hundreds of tests in seconds
- **Repeatable**: Tests always run the same way
- **Regression Detection**: If you break something later, tests catch it
- **Documentation**: Tests serve as examples of how code should work

---

## Common Pitfalls

### Pitfall 1: NullPointerException from Uninitialized Objects

**Problem**:
```java
Rover spirit;  // Declared but not initialized!
spirit.move("Camp");  // NullPointerException!
```

**Why**: `spirit` is declared but contains `null` (no object created yet).

**Solution**:
```java
Rover spirit = new Rover("Spirit", 100, "Base", "ACTIVE");  // ✓ Create object
spirit.move("Camp");  // ✓ Now works
```

**Debugging Tip**: If you see `NullPointerException`, check that you used `new` to create the object.

---

### Pitfall 2: Forgetting `super()` in Subclass Constructors

**Problem**:
```java
public class Rover extends MissionEquipment {
    public Rover(String id, int energy, String status, String terrain) {
        // ERROR: No super() call!
        this.terrainType = terrain;
    }
}
```

**Why**: Base class fields (equipmentID, energyLevel, status) are never initialized.

**Solution**:
```java
public Rover(String id, int energy, String status, String terrain) {
    super(id, energy, status);  // ✓ Initialize base class first
    this.terrainType = terrain;
}
```

**Rule**: If base class has a constructor with parameters, **always call `super(...)` first**.

---

### Pitfall 3: Attempting to Instantiate Abstract Classes

**Problem**:
```java
MissionEquipment generic = new MissionEquipment("GEN", 100, "ACTIVE");
// Compiler error: MissionEquipment is abstract; cannot be instantiated
```

**Why**: Abstract classes are incomplete—they may have abstract methods with no implementation.

**Solution**:
```java
MissionEquipment rover = new Rover("ROV-001", 100, "ACTIVE", ...);  // ✓ Instantiate subclass
```

**Understanding**: Abstract classes are **blueprints**, not instantiable entities. You must instantiate concrete subclasses.

---

### Pitfall 4: Incorrect Method Signatures (Not Actually Overriding)

**Problem**:
```java
public class MissionEquipment {
    public void displayStatus() { ... }
}

public class Rover extends MissionEquipment {
    // WRONG: Different signature (added parameter) - NOT an override!
    public void displayStatus(String message) { ... }
}
```

**Why**: Method signatures don't match (parameter list differs), so this is **not** an override—it's a **new method**.

**Solution**:
```java
@Override  // Compiler will catch signature mismatch!
public void displayStatus() {  // ✓ Exact match
    super.displayStatus();
    System.out.println("  Terrain: " + terrainType);
}
```

**Prevention**: Always use `@Override` annotation. Compiler will error if method doesn't actually override.

---

### Pitfall 5: Confusing Class Names with Object Names

**Problem**:
```java
Rover.move("Camp");  // ERROR: Can't call instance method on class name!
```

**Why**: `Rover` is the **class** (blueprint), not an **object**. Instance methods must be called on objects.

**Solution**:
```java
Rover spirit = new Rover(...);  // Create object
spirit.move("Camp");  // ✓ Call method on object
```

---

### Pitfall 6: Access Modifier Issues

**Problem**:
```java
public class MissionEquipment {
    private String equipmentID;  // private
}

public class Rover extends MissionEquipment {
    public void showID() {
        System.out.println(equipmentID);  // ERROR: equipmentID is private!
    }
}
```

**Why**: Private fields are **not accessible** to subclasses.

**Solution**:
```java
// Option 1: Make field protected
protected String equipmentID;  // ✓ Accessible to subclasses

// Option 2: Use public getter
public String getEquipmentID() { return equipmentID; }
// In subclass:
System.out.println(getEquipmentID());  // ✓ Use getter
```

---

### Pitfall 7: Array Index Out of Bounds in Fleet Management

**Problem**:
```java
public class MissionControl {
    private MissionEquipment[] fleet = new MissionEquipment[10];
    private int fleetSize = 0;

    public void displayAll() {
        for (int i = 0; i < fleet.length; i++) {  // WRONG: Uses array length!
            fleet[i].displayStatus();  // Crash when i >= fleetSize!
        }
    }
}
```

**Why**: Array has capacity 10, but only `fleetSize` elements are actually added. Accessing beyond `fleetSize` gives `null`.

**Solution**:
```java
public void displayAll() {
    for (int i = 0; i < fleetSize; i++) {  // ✓ Use actual size, not capacity
        fleet[i].displayStatus();
    }
}
```

---

### Pitfall 8: Making Overridden Methods More Restrictive

**Problem**:
```java
public class MissionEquipment {
    public void displayStatus() { ... }  // public
}

public class Rover extends MissionEquipment {
    @Override
    private void displayStatus() { ... }  // ERROR: Can't make more restrictive!
}
```

**Why**: Subclass methods can't be **less accessible** than base class methods (breaks Liskov Substitution Principle).

**Solution**:
```java
@Override
public void displayStatus() { ... }  // ✓ Keep same or less restrictive
```

**Rule**: Access level can stay same or become **less** restrictive (e.g., protected → public), never **more** restrictive.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Forward References

### What's Next: Lesson 10

You've mastered the fundamentals of Object-Oriented Programming! In **Lesson 10: Data Structures & Design Patterns**, you'll build on this foundation:

**Interfaces** (extends polymorphism):
- **Multiple contracts**: A class can implement multiple interfaces (unlike single inheritance)
- **Flexible design**: "Flyable" interface for anything that flies (Drone, Bird, Helicopter)
- **Polymorphism 2.0**: Even unrelated classes can share common interface

**Collections API** (bye-bye manual arrays!):
- **ArrayList**: Dynamic arrays that grow automatically
- **HashMap**: Key-value storage (O(1) lookup!)
- **LinkedList, TreeSet, PriorityQueue**: Specialized data structures
- **Iterators**: Elegant loops over collections

**JUnit Testing** (automate what you're doing manually):
- **@Test annotations**: Mark methods as tests
- **Assertions**: `assertEquals(expected, actual)` - automatic verification
- **Test suites**: Run hundreds of tests in seconds
- **Mocking**: Isolate components for testing

**Design Patterns** (proven solutions to common problems):
- **Factory Pattern**: Centralize object creation
- **Singleton Pattern**: Ensure only one instance exists
- **Observer Pattern**: Event-driven programming
- **Strategy Pattern**: Swap algorithms at runtime

**Why These Matter**:
- **Interfaces**: Make your designs more flexible
- **Collections**: Replace error-prone manual array management
- **JUnit**: Catch bugs before they reach production
- **Design Patterns**: Learn industry-standard solutions

### From Here to Industry

The OOP concepts you learned today are **universal**:

**Game Development**:
- GameObject base class → Player, Enemy, Powerup subclasses
- Polymorphic rendering: `for (GameObject obj : gameObjects) { obj.render(); }`

**Web Development**:
- User base class → Admin, Customer, Guest subclasses
- Polymorphic authentication: `if (user.hasPermission("edit")) { ... }`

**Data Science**:
- DataSource base class → CSV, JSON, Database subclasses
- Polymorphic loading: `for (DataSource source : sources) { source.load(); }`

**Mobile Apps**:
- Widget base class → Button, TextField, ImageView subclasses
- Polymorphic event handling: `widget.handleTouch(event)`

**Every major language supports OOP**:
- Java, C++, Python, C#, JavaScript, Swift, Kotlin, Ruby, PHP...
- Learn it once, apply it everywhere!

---

## Glossary

### Core Concepts

**Class**
- A **blueprint** or **template** that defines the structure (fields) and behavior (methods) for objects.
- Example: `Rover` class defines what all rover objects have and can do.

**Object**
- A **specific instance** created from a class.
- Example: `spirit` and `opportunity` are two separate rover objects.

**Instantiation**
- The process of **creating an object** from a class using the `new` keyword.
- Example: `Rover spirit = new Rover(...);`

**Encapsulation**
- **Hiding internal details** and providing controlled access through public methods.
- Achieved by making fields `private` and providing public getters/setters.

**Inheritance**
- Creating **specialized classes** (subclasses) that inherit fields and methods from a **base class** (superclass).
- Models an **IS-A** relationship.
- Example: Rover **IS-A** MissionEquipment.

**Polymorphism**
- Treating objects of different types **uniformly** through a common interface (base class or interface).
- Method calls dispatch to the correct subclass implementation **at runtime**.
- Example: `equipment.displayStatus()` calls different versions depending on actual object type.

**Abstraction**
- Simplifying complex systems by modeling classes at an appropriate level of detail.
- **Abstract classes** cannot be instantiated and may contain **abstract methods** without implementation.

---

### Class Structure Terms

**Field (Instance Variable)**
- A variable that stores data **for each object**.
- Each object has its own copy.
- Example: `private int energyLevel;`

**Method (Instance Method)**
- A function defined inside a class that operates on object data.
- Example: `public void move(String destination) { ... }`

**Constructor**
- A special method with the **same name as the class** and **no return type**.
- Called automatically when creating a new object with `new`.
- Initializes object fields.
- Example: `public Rover(String id, int energy) { ... }`

**Getter**
- A method that **returns** the value of a private field (read access).
- Convention: `get` + FieldName (capitalized).
- Example: `public int getEnergyLevel() { return energyLevel; }`

**Setter**
- A method that **modifies** the value of a private field (write access), usually with validation.
- Convention: `set` + FieldName (capitalized).
- Example: `public void setEnergyLevel(int energy) { this.energyLevel = energy; }`

---

### Inheritance Terms

**Base Class (Superclass, Parent Class)**
- The class being inherited **from**.
- Contains common fields and methods.
- Example: `MissionEquipment` is the base class.

**Subclass (Derived Class, Child Class)**
- The class that **inherits** from a base class.
- Adds specialized fields and methods.
- Example: `Rover extends MissionEquipment` - Rover is the subclass.

**`extends` Keyword**
- Establishes inheritance relationship.
- Syntax: `public class Rover extends MissionEquipment { ... }`

**`super` Keyword**
- Refers to the **superclass** (base class).
- Used to call superclass constructor: `super(id, energy, status);`
- Used to call overridden superclass method: `super.displayStatus();`

**Method Overriding**
- Providing a **specialized implementation** of a method already defined in the base class.
- Syntax: Use `@Override` annotation, match method signature exactly.
- Example: Rover overrides `displayStatus()` to add terrain information.

**`@Override` Annotation**
- Optional but recommended annotation before overridden methods.
- Compiler checks that method actually overrides a base class method.
- Prevents bugs from typos or incorrect signatures.

**`protected` Access Modifier**
- Accessible within the same class, subclasses, and same package.
- Use for fields that subclasses need to access.

**Abstract Class**
- A class declared with `abstract` keyword that **cannot be instantiated**.
- May contain **abstract methods** (no implementation).
- Serves as blueprint for subclasses.
- Example: `public abstract class MissionEquipment { ... }`

**Abstract Method**
- A method declared with `abstract` keyword and **no body** (no implementation).
- Subclasses **must** implement abstract methods (or be abstract themselves).
- Example: `public abstract void performMaintenanceCheck();`

**Concrete Class**
- A class that **can be instantiated** (not abstract).
- Must implement all abstract methods from base classes.

---

### Polymorphism Terms

**Polymorphic Reference**
- A base class variable that holds a reference to a subclass object.
- Example: `MissionEquipment equipment = new Rover(...);`

**Polymorphic Array/Collection**
- An array (or collection) of base class type that can hold objects of any subclass.
- Example: `MissionEquipment[] fleet = new MissionEquipment[10];`

**Runtime Method Resolution (Dynamic Dispatch)**
- The process by which Java determines **at runtime** which method implementation to execute based on the **actual object type**, not the reference type.
- Example: `equipment.displayStatus()` calls `Rover.displayStatus()` if equipment is actually a Rover.

**Compile-Time Type vs. Runtime Type**
- **Compile-time type**: Type of the reference variable (what compiler sees).
- **Runtime type**: Actual type of the object (what exists in memory).
- Example: `MissionEquipment equipment = new Rover(...)` → compile-time: MissionEquipment, runtime: Rover.

**`instanceof` Operator**
- Checks whether an object is an instance of a specific class.
- Returns `true` or `false`.
- Example: `if (equipment instanceof Rover) { ... }`

**Type Casting**
- Converting a base class reference to a subclass reference.
- Syntax: `Rover rover = (Rover) equipment;`
- Dangerous if runtime type doesn't match—use `instanceof` to check first.

---

### Access Modifiers

**`private`**
- Accessible **only within the same class**.
- Use for fields to enforce encapsulation.

**`public`**
- Accessible **from anywhere**.
- Use for methods that form the class's public interface.

**`protected`**
- Accessible within the same class, subclasses, and same package.
- Use for fields that subclasses need to access.

**(default / package-private)**
- No modifier specified.
- Accessible only within the same package.
- Rarely used explicitly.

---

### Other Key Terms

**`this` Keyword**
- Refers to the **current object instance**.
- Used to distinguish between field names and parameter names.
- Example: `this.energyLevel = energyLevel;`

**IS-A Relationship**
- Inheritance relationship: subclass IS-A base class.
- Example: Rover IS-A MissionEquipment.
- Test: Can you say "A [Subclass] is a [Base Class]" and have it make sense?

**HAS-A Relationship**
- Composition relationship: class HAS-A field of another class type.
- Example: Rover HAS-A Engine (field).
- Different from inheritance—use composition, not inheritance.

**BlueJ Object Bench**
- Visual area in BlueJ where instantiated objects appear.
- Allows interactive testing: create objects, invoke methods, inspect state.

**Signature (Method Signature)**
- Method's name + parameter types (not including return type).
- Example: `move(String)` is the signature of `public void move(String destination)`.
- For overriding, signatures must match exactly.

---

### UML Basics

**UML (Unified Modeling Language)**
- Standard notation for visualizing class structures and relationships.
- Not required for this lesson, but useful for design documentation.

**Class Diagram Box**:
```
+-------------------+
| ClassName         |  ← Class name
+-------------------+
| - field1: type    |  ← Fields (- means private)
| # field2: type    |  ← Fields (# means protected)
+-------------------+
| + method1(): ret  |  ← Methods (+ means public)
| + method2(): ret  |
+-------------------+
```

**Inheritance Arrow**:
```
   BaseClass
       ↑
       |
   Subclass
```
Arrow points from subclass to base class (child to parent).

**Relationship Types** (preview for Lesson 10):
- **Solid line with hollow arrow**: Inheritance (IS-A)
- **Dashed line with hollow arrow**: Interface implementation
- **Solid line with solid diamond**: Composition (HAS-A, strong ownership)
- **Solid line with hollow diamond**: Aggregation (HAS-A, weak ownership)

---

## Summary

You've completed Lesson 9—congratulations! You now understand the four fundamental pillars of Object-Oriented Programming:

1. **Classes & Objects**: Blueprints and instances
2. **Encapsulation**: Hiding details, protecting data
3. **Inheritance**: Specialized subclasses inheriting common features
4. **Polymorphism**: Uniform interface for diverse types

**Key Takeaways**:
- OOP models code as interacting objects (like real-world entities)
- Encapsulation protects data integrity through controlled access
- Inheritance eliminates code duplication and models IS-A relationships
- Polymorphism enables extensible, maintainable systems

**You're now ready for**:
- Designing complex object-oriented systems
- Building modular, maintainable codebases
- Lesson 10: Data Structures, Interfaces, JUnit, and Design Patterns

**Keep Exploring**:
- Design your own OOP systems for projects you're passionate about
- Experiment with BlueJ's object bench and class diagrams
- Think about real-world entities as potential classes

**The Mars mission continues—you're now equipped to build intelligent, scalable systems!**
