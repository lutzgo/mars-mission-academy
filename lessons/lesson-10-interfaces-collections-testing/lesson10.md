==========================================================================
     MARS MISSION PROGRAMMING ACADEMY - LESSON 10: INTERFACES & COLLECTIONS
================================================================================
    [o==o]   <^>   /___\            SOL 411-461 (51 SOLS)
             |
            /|\
================================================================================

# Lesson 10: Interfaces, Collections, Testing & Intro Design Patterns

**Complete Tutorial and Reference Guide**

---

## Table of Contents

1. [Introduction](#introduction)
2. [Interfaces & Protocols](#interfaces--protocols)
3. [Collections Framework](#collections-framework)
4. [JUnit Testing](#junit-testing)
5. [Strategy Design Pattern](#strategy-design-pattern)
6. [Integration & Best Practices](#integration--best-practices)
7. [Common Pitfalls](#common-pitfalls)
8. [Collection API Reference](#collection-api-reference)
9. [Glossary](#glossary)

---

## Introduction

### Mission Brief

Build resilient mission services — units that talk a common language (interfaces), store and query mission data (collections), and are proven by automated checks (unit tests). Finish by learning a small design pattern that makes behavior pluggable in mission systems.

### Why This Lesson Matters

You've mastered OOP fundamentals in Lesson 9 (classes, encapsulation, inheritance, polymorphism). Now you'll learn **professional development practices**:

- **Interfaces**: Define flexible contracts for diverse types
- **Collections**: Replace rigid arrays with dynamic, feature-rich data structures
- **Testing**: Shift from manual console testing to automated verification
- **Design Patterns**: Apply proven solutions to common problems

These aren't academic concepts — they're **essential tools** used daily in professional software development.

### Prerequisites

**Required**:
- Lesson 9: OOP (Classes, Encapsulation, Inheritance, Polymorphism)
- Lesson 4: Arrays (as foundation for ArrayList)
- Lesson 6: Searching (as context for HashMap efficiency)

**Helpful But Not Required**:
- Lesson 7: Sorting (for Collections.sort() understanding)
- Lesson 8: Recursion (for A* algorithm context)

### Learning Outcomes

By completing this lesson, you will:

1. Define and implement Java interfaces
2. Use ArrayList and HashMap effectively
3. Write automated JUnit tests
4. Implement the Strategy design pattern
5. Integrate all concepts in cohesive systems

### Sol Timeline

**Total Duration**: Sol 411-461 (51 Sols)

- **Exercise 1**: Sol 411-435 (25 Sols) - Interfaces & Mission Protocols
- **Exercise 2**: Sol 436-455 (20 Sols) - Collections & Lookup
- **Exercise 3**: Sol 456-459 (4 Sols) - JUnit Testing + Integration
- **Exercise 4**: Sol 460-461 (2 Sols) - Strategy Pattern & Mission Challenge

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Interfaces & Protocols

### What Are Interfaces?

**Definition**: An interface is a **contract** that defines method signatures without implementations. Any class implementing the interface MUST provide implementations for all its methods.

**Analogy**: Think of interfaces as **job descriptions**:
- Job description says: "Must be able to drive, navigate, report status"
- Different applicants (Rover, Orbiter, BaseStation) fulfill requirements differently
- Employer (Mission Control) doesn't care HOW they do it, just that they CAN

### Why Use Interfaces?

**Problem Without Interfaces**:
```java
// Mission Control needs different logic for each type
public void commandUnits() {
    if (unit instanceof Rover) {
        Rover rover = (Rover) unit;
        rover.executeMission();
    } else if (unit instanceof Orbiter) {
        Orbiter orbiter = (Orbiter) unit;
        orbiter.executeMission();
    } else if (unit instanceof BaseStation) {
        // ... more conditional logic
    }
}
```

**Problems**:
- Repetitive conditional logic
- Breaks when new unit type added (need to modify all code)
- Tightly coupled (Mission Control knows all specific types)

**Solution With Interfaces**:
```java
// Mission Control works with interface reference
public void commandUnits(List<IMissionUnit> units) {
    for (IMissionUnit unit : units) {
        unit.executeMission(); // Polymorphic call!
    }
}
```

**Benefits**:
- **Flexibility**: Add new unit types without changing Mission Control
- **Polymorphism**: Treat diverse types uniformly via interface reference
- **Contract Enforcement**: Compiler ensures all implementations complete
- **Decoupling**: Mission Control doesn't know (or care about) specific types

### Interface Definition Syntax

```java
public interface IMissionUnit {
    // Method signatures (no implementation)
    void executeMission();      // Execute assigned mission
    String sendReport();         // Report current status
    int getPriority();           // Mission priority level
}
```

**Key Points**:
- Interface methods are `public abstract` by default (implicit)
- No method bodies (no `{ }` implementation)
- Can have constants (`public static final` fields)
- Cannot be instantiated directly (`new IMissionUnit()` → compiler error)

### Implementing Interfaces

```java
public class Rover implements IMissionUnit {
    // Rover-specific fields
    private String roverId;
    private int energyLevel;

    // Constructor
    public Rover(String id, int energy) {
        this.roverId = id;
        this.energyLevel = energy;
    }

    // MUST implement all interface methods
    @Override
    public void executeMission() {
        System.out.println(roverId + " executing mission...");
        // Rover-specific implementation
        energyLevel -= 15;
    }

    @Override
    public String sendReport() {
        return roverId + ": Energy " + energyLevel + "%";
    }

    @Override
    public int getPriority() {
        return 5; // Medium priority
    }
}
```

**Key Points**:
- `implements IMissionUnit` declares contract fulfillment
- **Must implement ALL interface methods** (compiler enforces)
- `@Override` annotation indicates method implements interface
- Implementation is class-specific (Rover vs Orbiter behave differently)


[ASCII Diagram Description: Comparison showing interface with no implementation on left and class with complete implementation on right, demonstrating that interfaces define WHAT while classes define HOW.]

```
  INTERFACE                         CLASS
  (Contract - no implementation)    (Blueprint - with implementation)

  +------------------+              +------------------+
  | IMissionUnit     |              | Rover            |
  | (interface)      |              | (class)          |
  +------------------+              +------------------+
  |                  |              | - roverId        |
  | (no fields)      |              | - energy         |
  |                  |              | - location       |
  +------------------+              +------------------+
  | executeMission() |              | executeMission() |
  | sendReport()     |  implements  | sendReport()     |
  | getPriority()    |  <---------  | getPriority()    |
  |                  |              | move()           |
  | (no body)        |              | recharge()       |
  +------------------+              |                  |
                                    | (all with bodies)|
                                    +------------------+
```

**Caption:** Interface defines WHAT, Class defines HOW.

### Polymorphic Collections with Interfaces

**The Power of Interface References**:

```java
// Create polymorphic collection
List<IMissionUnit> missionUnits = new ArrayList<>();

// Add diverse types - all implement IMissionUnit
missionUnits.add(new Rover("Spirit", 100));
missionUnits.add(new Orbiter("MarsRecon", 400));
missionUnits.add(new BaseStation("AlphaBase"));

// Iterate and invoke interface methods
for (IMissionUnit unit : missionUnits) {
    unit.executeMission(); // Polymorphic method invocation!
    System.out.println(unit.sendReport());
}
```

**What Happens**:
1. List holds references to `IMissionUnit` (interface type)
2. References point to actual objects (Rover, Orbiter, BaseStation)
3. When `unit.executeMission()` is called:
   - If unit points to Rover → Rover's executeMission() runs
   - If unit points to Orbiter → Orbiter's executeMission() runs
   - **Same method call, different behavior = Polymorphism!**


[ASCII Diagram Description: Interface at top with three implementing classes below, showing implements relationships with dashed arrows, demonstrating that all classes must implement all interface methods.]

```
                    +------------------+
                    |  IMissionUnit    |
                    |  (interface)     |
                    +------------------+
                    | + executeMission()|
                    | + sendReport()   |
                    | + getPriority()  |
                    +------------------+
                             △
                             : implements
              +--------------+-------------+
              :              :             :
      +-------+------+  +----+--------+  +-+----------+
      |   Rover      |  |   Orbiter   |  | BaseStation|
      | (implements) |  | (implements)|  |(implements)|
      +--------------+  +-------------+  +------------+
      |+ execute...()| |+ execute...()| |+ execute...|
      |+ sendReport()| |+ sendReport()| |+ sendReport|
      |+ getPriority | |+ getPriority | |+ getPriority|
      +--------------+  +-------------+  +------------+
```

**Caption:** All classes MUST implement ALL interface methods.

### Interfaces vs Abstract Classes

**When to Use Interface**:
- Define "what" an object can do (capabilities)
- Multiple unrelated classes need same capability
- Want flexibility (class can implement multiple interfaces)
- Pure contract, no shared implementation

**When to Use Abstract Class**:
- Define "what and how" (partial implementation)
- Related classes share common behavior
- Need fields and constructors
- Want to provide default implementations

**Comparison Table**:

| Feature | Interface | Abstract Class |
|---------|-----------|----------------|
| Purpose | Contract (capabilities) | Partial implementation |
| Methods | Signatures only (Java 7) | Can have implementations |
| Fields | Constants only | Any fields allowed |
| Constructors | Not allowed | Allowed |
| Multiple inheritance | Class can implement many | Class extends only one |
| When to use | "can do" relationships | "is a" relationships |

**Example**:
```java
// Interface: Define capability
public interface PowerConsumer {
    void consumeEnergy(int amount);
    int getEnergyLevel();
}

// Abstract class: Shared implementation
public abstract class MissionEquipment {
    protected String equipmentId;

    public abstract void performMaintenance(); // Abstract

    public String getEquipmentId() { // Concrete
        return equipmentId;
    }
}

// Class can do BOTH!
public class Rover extends MissionEquipment implements PowerConsumer {
    // Implements both contracts
}
```

### Multiple Interface Implementation

**A class can implement MULTIPLE interfaces**:

```java
public class Rover implements IMissionUnit, PowerConsumer, Communicable {
    // Must implement methods from ALL three interfaces

    // From IMissionUnit
    public void executeMission() { ... }
    public String sendReport() { ... }
    public int getPriority() { ... }

    // From PowerConsumer
    public void consumeEnergy(int amount) { ... }
    public int getEnergyLevel() { ... }

    // From Communicable
    public void sendMessage(String msg) { ... }
    public String receiveMessage() { ... }
}
```

**Use Case**: Rover has multiple capabilities (mission execution, power management, communication). Each interface defines one aspect.

### Interface Benefits Summary

1. **Flexibility**: New implementations added without changing client code
2. **Polymorphism**: Uniform handling of diverse types
3. **Contract Enforcement**: Compiler guarantees complete implementation
4. **Testability**: Easy to create mock implementations for testing
5. **Decoupling**: Client code depends on interface, not concrete classes

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Collections Framework

### Why Collections?

**Problem with Arrays**:
```java
// Fixed size - must know capacity upfront
Rover[] fleet = new Rover[10];

// Manual index management
int fleetSize = 0;
fleet[fleetSize++] = new Rover("Spirit");

// Removing requires shifting elements
for (int i = removeIndex; i < fleetSize - 1; i++) {
    fleet[i] = fleet[i + 1];
}
fleetSize--;

// Searching requires manual loops
Rover found = null;
for (int i = 0; i < fleetSize; i++) {
    if (fleet[i].getId().equals(targetId)) {
        found = fleet[i];
        break;
    }
}
```

**Problems**:
- Fixed size (must resize manually)
- Manual index tracking
- No built-in operations (search, remove, contains)
- Verbose code

**Solution: Collections**:
```java
// Dynamic sizing
ArrayList<Rover> fleet = new ArrayList<>();

// Rich API
fleet.add(new Rover("Spirit"));        // Add
Rover rover = fleet.get(0);            // Get by index
fleet.remove(rover);                    // Remove by object
boolean hasRover = fleet.contains(rover); // Contains check
int size = fleet.size();                // Size tracking

// Built-in iteration
for (Rover rover : fleet) {
    rover.executeMission();
}
```

**Benefits**:
- Dynamic sizing (grows automatically)
- Rich API (add, remove, contains, size, etc.)
- Type safety with generics (`ArrayList<Rover>`)
- No manual index management

### ArrayList<E>: Dynamic Arrays

**What Is ArrayList?**

ArrayList is a **dynamic array** that:
- Grows automatically when elements added
- Provides indexed access like arrays (`get(index)`)
- Implements List interface

**Generic Type Parameter `<E>`**:
- `<E>` is a placeholder for element type
- Example: `ArrayList<Rover>` means "ArrayList of Rovers"
- Provides compile-time type safety


[ASCII Diagram Description: Side-by-side comparison showing fixed-size array on left and dynamic ArrayList on right, demonstrating syntax differences and growth capabilities.]

```
  ARRAY (Fixed Size)                 ARRAYLIST (Dynamic Size)

  int[] numbers = new int[5];        ArrayList<Integer> numbers =
                                         new ArrayList<>();

  [ 10 | 20 | 30 | __ | __ ]        [ 10 | 20 | 30 ]
    0    1    2    3    4              0    1    2

  Size: 5 (fixed, cannot change)    Size: 3 (can grow/shrink)

  numbers[0] = 10;                   numbers.add(10);
  numbers[1] = 20;                   numbers.add(20);
  numbers[2] = 30;                   numbers.add(30);

  Cannot add 6th element!            numbers.add(40);  // Grows automatically!
                                     [ 10 | 20 | 30 | 40 ]
                                       0    1    2    3

  Length: numbers.length             Size: numbers.size()
  (property, no parentheses)         (method, with parentheses)
```

**Caption:** Arrays have fixed size; ArrayList grows dynamically as needed.

**Common Operations**:

```java
import java.util.ArrayList;

// Create empty ArrayList
ArrayList<Rover> fleet = new ArrayList<>();

// Add elements (appends to end)
fleet.add(new Rover("Spirit", 100));
fleet.add(new Rover("Opportunity", 90));
fleet.add(new Rover("Curiosity", 95));

// Get element by index (0-based)
Rover first = fleet.get(0);           // Spirit
Rover second = fleet.get(1);          // Opportunity

// Size
int count = fleet.size();              // 3

// Contains check
boolean hasSpirit = fleet.contains(first); // true

// Remove by index
fleet.remove(0);                       // Removes Spirit

// Remove by object
fleet.remove(second);                  // Removes Opportunity

// Set (replace at index)
fleet.set(0, new Rover("Perseverance", 100));

// Clear all elements
fleet.clear();

// Check if empty
boolean isEmpty = fleet.isEmpty();     // true
```

**Iteration Patterns**:

```java
// For-each loop (recommended for simple iteration)
for (Rover rover : fleet) {
    System.out.println(rover.getId());
}

// Index-based loop (when you need index)
for (int i = 0; i < fleet.size(); i++) {
    Rover rover = fleet.get(i);
    System.out.println("Index " + i + ": " + rover.getId());
}

// Iterator (for safe removal during iteration)
Iterator<Rover> iterator = fleet.iterator();
while (iterator.hasNext()) {
    Rover rover = iterator.next();
    if (rover.getEnergyLevel() < 20) {
        iterator.remove(); // Safe removal!
    }
}
```

**Performance Characteristics**:

| Operation | Time Complexity | Notes |
|-----------|----------------|-------|
| `add(element)` | O(1) amortized | Occasional resize O(n) |
| `get(index)` | O(1) | Direct array access |
| `set(index, element)` | O(1) | Direct array access |
| `remove(index)` | O(n) | Shifts elements |
| `contains(element)` | O(n) | Linear search |
| `size()` | O(1) | Cached value |

**When to Use ArrayList**:
- Need indexed access (frequent `get(i)`)
- Iterate frequently (fast traversal)
- Add to end frequently (O(1) amortized)
- Rarely remove from middle

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### HashMap<K,V>: Keyed Lookups

**What Is HashMap?**

HashMap is a **key-value store** that:
- Stores pairs: key → value
- Provides O(1) average lookup by key
- Implements Map interface

**Generic Type Parameters `<K,V>`**:
- `<K>` is key type
- `<V>` is value type
- Example: `HashMap<String, SensorReading>` means "String keys, SensorReading values"


[ASCII Diagram Description: HashMap internal structure showing how a key is hashed to find a bucket containing the value, with two example entries demonstrating O(1) lookup.]

```
  HashMap<String, SensorReading> registry = new HashMap<>();

  registry.put("TEMP-01", new SensorReading(-42.5, "°C"));
  registry.put("RAD-05", new SensorReading(0.25, "mSv"));

  Internal Structure:

    Key          Hash Function       Bucket       Value
  +---------+       |              +--------+  +--------------+
  |"TEMP-01"|  -->  |  hash()  --> | Bucket |  | SensorReading|
  +---------+       |              |   3    |  | -42.5, "°C"  |
                    |              +--------+  +--------------+

  +---------+       |              +--------+  +--------------+
  |"RAD-05" |  -->  |  hash()  --> | Bucket |  | SensorReading|
  +---------+       |              |   7    |  | 0.25, "mSv"  |
                    |              +--------+  +--------------+

  Retrieval:
  SensorReading temp = registry.get("TEMP-01");
                        |
                   hash("TEMP-01") -> Bucket 3 -> retrieve value

  O(1) average lookup time!
```

**Caption:** HashMap uses hash function to map keys to buckets for constant-time lookup.

**Common Operations**:

```java
import java.util.HashMap;

// Create empty HashMap
HashMap<String, SensorReading> registry = new HashMap<>();

// Put (add/update key-value pair)
registry.put("TEMP-001", new SensorReading(-63.0, "°C"));
registry.put("PRES-002", new SensorReading(610.0, "Pa"));

// Get value by key
SensorReading temp = registry.get("TEMP-001");

// Check if key exists
boolean hasSensor = registry.containsKey("TEMP-001"); // true

// Check if value exists (less common)
boolean hasValue = registry.containsValue(temp);

// Remove by key
SensorReading removed = registry.remove("TEMP-001");

// Size
int count = registry.size();

// Clear all entries
registry.clear();

// Check if empty
boolean isEmpty = registry.isEmpty();
```

**Critical: Null-Check on get()**:

```java
// get() returns NULL if key doesn't exist!
SensorReading reading = registry.get("MISSING-999");

// WRONG: Causes NullPointerException!
double value = reading.getValue(); // reading is null!

// CORRECT: Check for null first
SensorReading reading = registry.get("TEMP-001");
if (reading != null) {
    double value = reading.getValue(); // Safe!
} else {
    System.out.println("Sensor not found");
}

// ALTERNATIVE: Use containsKey first
if (registry.containsKey("TEMP-001")) {
    SensorReading reading = registry.get("TEMP-001");
    // Guaranteed non-null here
}
```

**Iteration Patterns**:

```java
// Iterate over keys
for (String sensorId : registry.keySet()) {
    System.out.println("Key: " + sensorId);
}

// Iterate over values
for (SensorReading reading : registry.values()) {
    System.out.println("Value: " + reading);
}

// Iterate over entries (key-value pairs)
for (Map.Entry<String, SensorReading> entry : registry.entrySet()) {
    String key = entry.getKey();
    SensorReading value = entry.getValue();
    System.out.println(key + " → " + value);
}
```

**Performance Characteristics**:

| Operation | Time Complexity | Notes |
|-----------|----------------|-------|
| `put(key, value)` | O(1) average | Occasional resize O(n) |
| `get(key)` | O(1) average | Hash-based lookup |
| `containsKey(key)` | O(1) average | Hash-based check |
| `remove(key)` | O(1) average | Hash-based removal |
| `size()` | O(1) | Cached value |

**When to Use HashMap**:
- Need fast lookup by key (O(1) vs O(n) for ArrayList)
- Natural key-value associations (ID → Object)
- Unique keys (no duplicates)
- Don't care about order

### ArrayList vs HashMap: When to Use Which

| Scenario | Use ArrayList | Use HashMap |
|----------|---------------|-------------|
| **Need indexed access** | ✓ `get(0)`, `get(1)` | ✗ No indices |
| **Need keyed lookup** | ✗ Requires linear search | ✓ `get("TEMP-001")` |
| **Order matters** | ✓ Insertion order | ✗ No guaranteed order |
| **Duplicates allowed** | ✓ Same object multiple times | ✗ Keys unique |
| **Frequent add to end** | ✓ O(1) amortized | — |
| **Frequent lookup** | ✗ O(n) linear search | ✓ O(1) hash lookup |
| **Iterate frequently** | ✓ Fast traversal | ✓ Can iterate |
| **Remove from middle** | ✗ O(n) shifts elements | — |

**Examples**:

```java
// Fleet management: indexed access, iteration
ArrayList<Rover> fleet = new ArrayList<>();
fleet.add(rover);
Rover first = fleet.get(0);
for (Rover rover : fleet) { ... }

// Equipment registry: keyed lookup by ID
HashMap<String, Equipment> registry = new HashMap<>();
registry.put("ROV-001", rover);
Equipment equip = registry.get("ROV-001"); // O(1) lookup!

// Task queue: ordered processing
LinkedList<Task> taskQueue = new LinkedList<>();
taskQueue.addFirst(urgentTask);  // Add to front
Task next = taskQueue.removeFirst(); // Process from front
```

### LinkedList<E>: Alternative to ArrayList

**What Is LinkedList?**

LinkedList is a **doubly-linked list** that:
- Each element links to next and previous
- Fast insertion/deletion at ends (O(1))
- Slower indexed access (O(n))

**When to Use LinkedList Instead of ArrayList**:

| Operation | ArrayList | LinkedList |
|-----------|-----------|------------|
| Get by index | O(1) ✓ | O(n) ✗ |
| Add to end | O(1) ✓ | O(1) ✓ |
| Add to front | O(n) ✗ | O(1) ✓ |
| Remove from middle | O(n) ✗ | O(n) ✗ |
| Memory overhead | Lower | Higher (link pointers) |

**Use LinkedList When**:
- Frequent insertion/deletion at beginning
- Implementing queue (FIFO) or deque
- Rarely access by index

**Use ArrayList When** (Most Common):
- Frequent indexed access
- Add to end most of the time
- Iterate frequently
- **Default choice** for most scenarios

**Example: Task Queue**:
```java
LinkedList<Task> taskQueue = new LinkedList<>();

// Queue operations (FIFO - First In, First Out)
taskQueue.addLast(task);          // Enqueue (add to back)
Task next = taskQueue.removeFirst(); // Dequeue (remove from front)

// Stack operations (LIFO - Last In, First Out)
taskQueue.addFirst(task);         // Push (add to front)
Task top = taskQueue.removeFirst();  // Pop (remove from front)
```


[ASCII Diagram Description: Tree diagram showing Collection interfaces at top with List, Set, and Map branches, and their common implementations below including ArrayList, LinkedList, HashSet, and HashMap.]

```
                        +--------------+
                        |  Collection  |
                        +--------------+
                               |
                +--------------+----------------+
                |              |                |
         +------+------+  +----+-----+   +------+------+
         |    List     |  |   Set    |   |     Map     |
         | (ordered)   |  | (unique) |   | (key-value) |
         +-------------+  +----------+   +-------------+
               |                |              |
        +------+------+         |         +----+----+
        |             |         |         |         |
   +----+-----+  +----+-----+  ++-+  +----+----+  +-+----+
   | ArrayList|  |LinkedList|  |HashSet|  |HashMap|  |TreeMap|
   +----------+  +----------+  +-------+  +-------+  +-------+
   | Dynamic  |  | Linked   |  | No    |  | Key -> |  | Sorted|
   | array    |  | nodes    |  | dups  |  | Value  |  | keys  |
   | O(1) get |  | O(1) add |  | Fast  |  | O(1)   |  | O(logn|
   +----------+  | at ends  |  | lookup|  | lookup |  | lookup|
                 +----------+  +-------+  +--------+  +-------+
```

**Caption:** Java Collections hierarchy showing interfaces and common implementations.

### Safe Iteration with Iterator.remove()

**Problem: ConcurrentModificationException**:

```java
// WRONG: Modifying collection during for-each loop
for (Rover rover : fleet) {
    if (rover.getEnergyLevel() < 20) {
        fleet.remove(rover); // EXCEPTION!
    }
}
```

**Why It Fails**:
- For-each loop uses internal iterator
- Removing via `fleet.remove()` modifies collection
- Iterator detects modification and throws exception (fail-fast behavior)

**Solution: Use Iterator.remove()**:

```java
// CORRECT: Use Iterator.remove() for safe deletion
Iterator<Rover> iterator = fleet.iterator();
while (iterator.hasNext()) {
    Rover rover = iterator.next();
    if (rover.getEnergyLevel() < 20) {
        iterator.remove(); // Safe removal!
    }
}
```

**Why It Works**:
- Iterator knows about removal (it performed it)
- No concurrent modification detected
- Internal state stays consistent

**Rule**: Always use `Iterator.remove()` when removing during iteration.

### Collections Summary

**Key Takeaways**:

1. **ArrayList**: Dynamic array, indexed access, O(1) get/add
2. **HashMap**: Key-value store, O(1) lookup, unique keys
3. **LinkedList**: Doubly-linked, O(1) add/remove at ends, O(n) indexed access
4. **Generics**: `<E>`, `<K,V>` ensure type safety
5. **Iterator.remove()**: Safe deletion during iteration
6. **Null-check**: Always check HashMap.get() result for null

**Collection Choice Decision Tree**:

```
Need keyed lookup by ID?
├─ Yes → HashMap<K,V>
└─ No  → Need indexed access?
         ├─ Yes → ArrayList<E>
         └─ No  → Frequent add/remove at front?
                  ├─ Yes → LinkedList<E>
                  └─ No  → ArrayList<E> (default)
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## JUnit Testing

### Why Automated Testing?

**Problem: Manual Testing**:

```java
// Lesson 9 approach: manual console testing
public static void main(String[] args) {
    Rover rover = new Rover("Test", 100);
    rover.move("Zone Alpha");

    // Manual verification: read console, check output
    System.out.println("Energy: " + rover.getEnergyLevel());
    // Expected: 85% (100 - 15)
    // Did it work? You check manually!
}
```

**Problems**:
- **Tedious**: Run program, read output, verify manually each time
- **Error-prone**: Easy to miss failures
- **Not reproducible**: No record of what was tested
- **Regression-prone**: Changes break old features, you don't notice
- **Time-consuming**: Re-test everything after each change

**Solution: Automated Testing with JUnit**:

```java
@Test
public void testRoverMove() {
    Rover rover = new Rover("Test", 100);
    rover.move("Zone Alpha");

    // Automated verification: assertion checks
    assertEquals(85, rover.getEnergyLevel());
    // Test PASSES or FAILS automatically!
}
```

**Benefits**:
- **Fast**: Run all tests in seconds
- **Reliable**: Computer verifies, never gets tired
- **Reproducible**: Same tests, same results every time
- **Regression prevention**: Catches bugs when code changes
- **Documentation**: Tests show expected behavior
- **Confidence**: Know your code works

### JUnit Basics

**What Is JUnit?**

JUnit is a **testing framework** that:
- Provides annotations (`@Test`, `@Before`) to mark test methods
- Provides assertions (`assertEquals`, `assertTrue`) to verify behavior
- Runs tests automatically and reports results (green/red)
- Integrates with IDEs (BlueJ, IntelliJ, Eclipse)


[ASCII Diagram Description: Test class structure showing @Test annotation marking test methods, assertion methods for verification, and arrange-act-assert pattern organization.]

```
  +-----------------------------------------------------------+
  |                    RoverTest (Test Class)                 |
  +-----------------------------------------------------------+
  |                                                           |
  |  @Test                                                    |
  |  public void testRoverMove() {                            |
  |      // ARRANGE: Set up test data                         |
  |      Rover rover = new Rover("Test", 100);                |
  |                                                           |
  |      // ACT: Perform action                               |
  |      rover.move("Zone Alpha");                            |
  |                                                           |
  |      // ASSERT: Verify outcome                            |
  |      assertEquals(85, rover.getEnergyLevel());            |
  |  }                                                        |
  |                                                           |
  |  @Test                                                    |
  |  public void testRoverRecharge() {                        |
  |      // ARRANGE                                           |
  |      Rover rover = new Rover("Test", 50);                 |
  |                                                           |
  |      // ACT                                               |
  |      rover.recharge();                                    |
  |                                                           |
  |      // ASSERT                                            |
  |      assertTrue(rover.getEnergyLevel() > 50);             |
  |  }                                                        |
  |                                                           |
  |  Assertion Methods:                                       |
  |  - assertEquals(expected, actual)                         |
  |  - assertTrue(condition)                                  |
  |  - assertFalse(condition)                                 |
  |  - assertNotNull(object)                                  |
  |  - assertNull(object)                                     |
  +-----------------------------------------------------------+
```

**Caption:** JUnit test structure with @Test annotations and arrange-act-assert pattern.

**Simple Test Example**:

```java
import org.junit.Test;
import static org.junit.Assert.*;

public class RoverTest {

    @Test
    public void testRoverMove() {
        // Arrange: Set up test data
        Rover rover = new Rover("Test", 100);

        // Act: Perform action
        rover.move("Zone Alpha");

        // Assert: Verify outcome
        assertEquals(85, rover.getEnergyLevel());
    }
}
```

**Test Structure (AAA Pattern)**:
1. **Arrange**: Set up test data and preconditions
2. **Act**: Execute the method being tested
3. **Assert**: Verify the outcome matches expectations

### JUnit Annotations

**@Test**: Marks method as a test
```java
@Test
public void testMethodName() {
    // Test code
}
```
- JUnit runs this method automatically
- Method must be `public void` with no parameters
- Use descriptive names: `testCalculateDistance()` not `test1()`

**@Before** (JUnit 4) / **@BeforeEach** (JUnit 5): Runs before each test
```java
@Before  // JUnit 4
public void setUp() {
    // Initialize common test data
    rover = new Rover("Test", 100);
}

@Test
public void testA() {
    // rover already initialized by setUp()
}

@Test
public void testB() {
    // setUp() runs again, fresh rover instance
}
```

**@After** (JUnit 4) / **@AfterEach** (JUnit 5): Runs after each test
```java
@After  // JUnit 4
public void tearDown() {
    // Clean up resources (close files, connections, etc.)
}
```

**@BeforeClass** / **@AfterClass**: Runs once for entire test class
```java
@BeforeClass
public static void setUpClass() {
    // Expensive setup (runs once)
    // Example: Connect to database
}

@AfterClass
public static void tearDownClass() {
    // Cleanup after all tests
    // Example: Close database connection
}
```

### Assertions: Verifying Behavior

**assertEquals(expected, actual)**: Check if two values equal
```java
@Test
public void testCalculateDistance() {
    double distance = MissionSystem.calculateDistance(0, 0, 3, 4);
    assertEquals(5.0, distance, 0.001); // Delta for floating-point comparison
}
```

**assertTrue(condition)**: Check if condition is true
```java
@Test
public void testRoverImplementsInterface() {
    Rover rover = new Rover("Test", 100);
    assertTrue(rover instanceof IMissionUnit);
}
```

**assertFalse(condition)**: Check if condition is false
```java
@Test
public void testFleetNotEmpty() {
    fleet.add(rover);
    assertFalse(fleet.isEmpty());
}
```

**assertNotNull(object)**: Check if object is not null
```java
@Test
public void testGetRoverById() {
    Rover found = fleet.getRoverById("ROV-001");
    assertNotNull(found);
}
```

**assertNull(object)**: Check if object is null
```java
@Test
public void testGetMissingRover() {
    Rover notFound = fleet.getRoverById("MISSING");
    assertNull(notFound);
}
```

**assertSame(expected, actual)**: Check if same object reference
```java
@Test
public void testSingletonInstance() {
    MissionControl control1 = MissionControl.getInstance();
    MissionControl control2 = MissionControl.getInstance();
    assertSame(control1, control2); // Same object
}
```

**fail(message)**: Force test to fail
```java
@Test
public void testExceptionThrown() {
    try {
        rover.setEnergyLevel(-10); // Should throw exception
        fail("Expected IllegalArgumentException");
    } catch (IllegalArgumentException e) {
        // Test passes (exception thrown as expected)
    }
}
```

### Test Fixtures: Reducing Duplication

**Problem: Repeated Setup Code**:

```java
@Test
public void testA() {
    Rover rover = new Rover("Test", 100);
    rover.setPosition(0, 0);
    // Test code using rover
}

@Test
public void testB() {
    Rover rover = new Rover("Test", 100);
    rover.setPosition(0, 0);
    // Different test, same setup
}
```

**Solution: Test Fixtures with @Before**:

```java
public class RoverTest {
    private Rover rover; // Fixture field

    @Before
    public void setUp() {
        // Runs before EACH test
        rover = new Rover("Test", 100);
        rover.setPosition(0, 0);
    }

    @Test
    public void testA() {
        // rover already initialized
        rover.move("Zone Alpha");
        assertEquals(85, rover.getEnergyLevel());
    }

    @Test
    public void testB() {
        // setUp() runs again, fresh rover
        assertEquals(100, rover.getEnergyLevel());
    }
}
```

**Benefits**:
- Reduces code duplication
- Ensures consistent test setup
- Fresh fixtures for each test (tests don't interfere)

### Test-Driven Development (TDD)

**Red/Green/Refactor Cycle**:

1. **RED**: Write failing test (method doesn't exist or has bugs)
2. **GREEN**: Implement method to pass test (minimum code to pass)
3. **REFACTOR**: Clean up code while keeping tests green

**Example: TDD Workflow**:

**Step 1 - RED: Write failing test FIRST**:
```java
@Test
public void testFindNearestRover() {
    fleet.add(new Rover("R1", 0, 0));
    fleet.add(new Rover("R2", 5, 5));
    fleet.add(new Rover("R3", 10, 10));

    Rover nearest = fleet.findNearestRover(10, 10);

    assertEquals("R3", nearest.getId());
}
```

Run test → **RED** (fails because `findNearestRover()` doesn't exist)

**Step 2 - GREEN: Implement method to pass test**:
```java
public Rover findNearestRover(double x, double y) {
    if (fleet.isEmpty()) return null;

    Rover nearest = fleet.get(0);
    double minDist = nearest.distanceTo(x, y);

    for (Rover rover : fleet) {
        double dist = rover.distanceTo(x, y);
        if (dist < minDist) {
            minDist = dist;
            nearest = rover;
        }
    }
    return nearest;
}
```

Run test → **GREEN** (passes!)

**Step 3 - REFACTOR: Clean up (optional)**:
```java
// Maybe extract distance calculation, optimize, etc.
// Tests still green after refactoring → safe!
```

**TDD Benefits**:
- **Tests guide design**: Writing test first forces you to think about API
- **Confidence**: If tests pass, code works
- **Regression prevention**: Tests catch bugs if you break something later
- **Documentation**: Tests show how to use code

### Testing Best Practices

**1. Test Public Contract, Not Implementation**:

```java
// WRONG: Testing private implementation details
@Test
public void testInternalCacheSize() {
    // Don't test private fields or methods
}

// CORRECT: Test public behavior
@Test
public void testGetRoverReturnsCorrectRover() {
    fleet.add(rover);
    Rover found = fleet.getRoverById("ROV-001");
    assertEquals(rover, found);
}
```

**2. Use Descriptive Test Names**:

```java
// BAD: Unclear what's being tested
@Test public void test1() { ... }
@Test public void test2() { ... }

// GOOD: Clear, self-documenting
@Test public void testAddRoverIncreasesFleetSize() { ... }
@Test public void testRemoveNonexistentRoverReturnsFalse() { ... }
@Test public void testFindNearestRoverReturnsClosestOne() { ... }
```

**3. Test Normal Cases AND Edge Cases**:

```java
@Test
public void testCalculateDistance_NormalCase() {
    double dist = calculateDistance(0, 0, 3, 4);
    assertEquals(5.0, dist, 0.001);
}

@Test
public void testCalculateDistance_ZeroDistance() {
    double dist = calculateDistance(0, 0, 0, 0);
    assertEquals(0.0, dist, 0.001);
}

@Test
public void testCalculateDistance_NegativeCoordinates() {
    double dist = calculateDistance(-3, -4, 0, 0);
    assertEquals(5.0, dist, 0.001);
}
```

**4. Keep Tests Independent**:

```java
// WRONG: Tests depend on each other
@Test public void testA() { fleet.add(rover); }
@Test public void testB() { // Assumes rover from testA is there } // FRAGILE!

// CORRECT: Each test is independent
@Test
public void testA() {
    fleet.add(rover);
    // Test code
}

@Test
public void testB() {
    fleet.add(rover); // Set up own data
    // Test code
}
```

**5. One Assertion Per Concept (Not Necessarily Per Test)**:

```java
// Acceptable: Related assertions testing same concept
@Test
public void testFleetAddRemove() {
    assertEquals(0, fleet.size()); // Starts empty
    fleet.add(rover);
    assertEquals(1, fleet.size()); // After add
    fleet.remove(rover);
    assertEquals(0, fleet.size()); // After remove
}

// But separate tests for different concepts
@Test public void testFleetAdd() { ... }
@Test public void testFleetRemove() { ... }
@Test public void testFleetSearch() { ... }
```

### Fallback: Testing Without JUnit

**If JUnit is unavailable**, use manual test harness:

```java
public class ManualTests {

    public static void runTests() {
        int passed = 0;
        int failed = 0;

        // Test 1
        try {
            testCalculateDistance();
            System.out.println("✓ testCalculateDistance PASSED");
            passed++;
        } catch (AssertionError e) {
            System.out.println("✗ testCalculateDistance FAILED: " + e.getMessage());
            failed++;
        }

        // Test 2
        try {
            testFleetAddRemove();
            System.out.println("✓ testFleetAddRemove PASSED");
            passed++;
        } catch (AssertionError e) {
            System.out.println("✗ testFleetAddRemove FAILED: " + e.getMessage());
            failed++;
        }

        System.out.println("\nTests run: " + (passed + failed));
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }

    public static void testCalculateDistance() {
        double dist = MissionSystem.calculateDistance(0, 0, 3, 4);
        assert Math.abs(dist - 5.0) < 0.001 : "Expected 5.0, got " + dist;
    }

    public static void testFleetAddRemove() {
        FleetManager fleet = new FleetManager();
        assert fleet.getFleetSize() == 0 : "Fleet should start empty";

        fleet.add(new Rover("R1", 100));
        assert fleet.getFleetSize() == 1 : "Fleet should have 1 rover after add";
    }

    public static void main(String[] args) {
        runTests();
    }
}
```

**Limitations vs JUnit**:
- No IDE integration (green/red visual feedback)
- Manual test runner
- Less sophisticated failure reporting
- No test fixtures (@Before)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Strategy Design Pattern

### What Are Design Patterns?

**Definition**: Design patterns are **proven solutions** to **common problems** in software design.

**Analogy**: Like architectural blueprints for buildings:
- Problem: Need bridge across river
- Patterns: Suspension bridge, arch bridge, truss bridge
- Choose pattern based on context (span, load, materials)

**Benefits**:
- **Reusability**: Don't reinvent the wheel
- **Communication**: Developers understand "Strategy pattern" instantly
- **Best practices**: Proven in real-world projects
- **Flexibility**: Design for change

### Strategy Pattern: Overview

**Problem**: Need to use different algorithms interchangeably, and be able to swap them at runtime.

**Example**: Rover navigation
- Rocky terrain → A* pathfinding (optimal but slow)
- Flat terrain → Greedy straight-line (fast but may not avoid obstacles)
- Sand terrain → Cautious navigation (avoids getting stuck)

**Without Pattern** (❌ Inflexible):
```java
public class Rover {
    private String navigationType;

    public Path navigate(Point start, Point end) {
        if (navigationType.equals("A*")) {
            // A* algorithm code here
        } else if (navigationType.equals("Greedy")) {
            // Greedy algorithm code here
        } else if (navigationType.equals("Cautious")) {
            // Cautious algorithm code here
        }
        // Problems:
        // - All algorithms in one method (bloated)
        // - Adding new algorithm requires modifying Rover class
        // - Hard to test algorithms independently
    }
}
```

**With Strategy Pattern** (✓ Flexible):
```java
// Strategy interface
public interface NavigationStrategy {
    Path navigate(Point start, Point end);
}

// Concrete strategies
public class AStarStrategy implements NavigationStrategy {
    public Path navigate(Point start, Point end) {
        // A* algorithm
    }
}

public class GreedyStrategy implements NavigationStrategy {
    public Path navigate(Point start, Point end) {
        // Greedy algorithm
    }
}

// Context (Rover) uses strategy
public class Rover {
    private NavigationStrategy strategy;

    public void setNavigationStrategy(NavigationStrategy strategy) {
        this.strategy = strategy;
    }

    public Path navigate(Point start, Point end) {
        return strategy.navigate(start, end); // Delegation!
    }
}

// Usage: Runtime strategy swapping
Rover rover = new Rover();
rover.setNavigationStrategy(new AStarStrategy()); // Use A*
Path path1 = rover.navigate(p1, p2);

rover.setNavigationStrategy(new GreedyStrategy()); // Swap to Greedy!
Path path2 = rover.navigate(p1, p2); // Different behavior, same method call
```

**Benefits**:
- **Flexibility**: Swap algorithms at runtime
- **Extensibility**: Add new strategies without modifying Rover
- **Testability**: Test strategies independently
- **Clean code**: Each algorithm in separate class
- **Open/Closed Principle**: Open for extension, closed for modification


[ASCII Diagram Description: Strategy pattern diagram showing NavigationStrategy interface at top, two concrete strategy implementations below, and Rover context class that uses and swaps strategies at runtime.]

```
                 +----------------------+
                 | NavigationStrategy   |
                 |    (interface)       |
                 +----------------------+
                 | + navigate(start,end)|
                 +----------------------+
                          △
                          : implements
              +-----------+----------+
              :                      :
     +--------+--------+     +-------+--------+
     | AStarStrategy   |     | GreedyStrategy |
     +-----------------+     +----------------+
     |+ navigate()     |     |+ navigate()    |
     |  (optimal path) |     |  (straight line)|
     +-----------------+     +----------------+

  +------------------------------------------+
  |            Rover (Context)               |
  +------------------------------------------+
  | - strategy: NavigationStrategy           |
  +------------------------------------------+
  | + setNavigationStrategy(strategy)        |
  | + navigate(start, end)                   |
  |     -> strategy.navigate(start, end)     |
  +------------------------------------------+
             |
             | uses
             v
  rover.setNavigationStrategy(new AStarStrategy());
  rover.navigate(A, B);  // Uses A* algorithm

  rover.setNavigationStrategy(new GreedyStrategy());
  rover.navigate(A, B);  // Uses greedy algorithm

  Same rover, different behavior at runtime!
```

**Caption:** Strategy pattern enables swapping algorithms at runtime through composition.

### Strategy Pattern: Structure

**Pattern Components**:

1. **Strategy Interface**: Defines algorithm contract
   ```java
   public interface NavigationStrategy {
       Path navigate(Point start, Point end);
   }
   ```

2. **Concrete Strategies**: Implement different algorithms
   ```java
   public class AStarStrategy implements NavigationStrategy { ... }
   public class GreedyStrategy implements NavigationStrategy { ... }
   ```

3. **Context**: Uses strategy (holds reference, delegates)
   ```java
   public class Rover {
       private NavigationStrategy strategy; // HAS-A strategy

       public void setNavigationStrategy(NavigationStrategy strategy) {
           this.strategy = strategy; // Setter for swapping
       }

       public Path navigate(Point start, Point end) {
           return strategy.navigate(start, end); // Delegation
       }
   }
   ```

4. **Client**: Selects and sets strategy
   ```java
   Rover rover = new Rover();
   NavigationStrategy strategy = selectStrategyByTerrain(terrain);
   rover.setNavigationStrategy(strategy);
   rover.navigate(start, end);
   ```

**UML Diagram (Text Representation)**:
```
┌───────────────────────┐
│  NavigationStrategy   │ (Interface)
│  «interface»          │
├───────────────────────┤
│ + navigate(start, end)│
└───────────────────────┘
         △
         │ implements
    ┌────┴────┐
    │         │
┌───┴────┐  ┌┴───────┐
│ AStar  │  │ Greedy │
│Strategy│  │Strategy│
└────────┘  └────────┘

       ┌───────────┐
       │   Rover   │ (Context)
       ├───────────┤
       │ - strategy│─────┐
       ├───────────┤     │ HAS-A
       │ + navigate│     │
       │ + setStra │     │
       └───────────┘     │
              │          │
              └──────────┘
             Delegates to strategy
```

### Strategy Pattern: Implementation Steps

**Step 1: Define Strategy Interface**:
```java
public interface NavigationStrategy {
    /**
     * Calculate navigation path from start to end
     * @param start Starting position
     * @param end   Destination
     * @return Path with waypoints
     */
    Path navigate(Point start, Point end);

    /**
     * Get strategy name for logging
     */
    String getStrategyName();
}
```

**Step 2: Implement Concrete Strategies**:
```java
public class AStarStrategy implements NavigationStrategy {
    @Override
    public Path navigate(Point start, Point end) {
        System.out.println("Using A* pathfinding...");

        // A* algorithm: optimal path, considers obstacles
        Path path = new Path();
        // ... A* implementation (simplified for demo)
        int waypoints = 12; // More waypoints = careful navigation
        // ... generate waypoints avoiding obstacles
        path.setEstimatedTime(45); // Slower but safer

        return path;
    }

    @Override
    public String getStrategyName() {
        return "A* Pathfinding";
    }
}

public class GreedyStrategy implements NavigationStrategy {
    @Override
    public Path navigate(Point start, Point end) {
        System.out.println("Using greedy direct navigation...");

        // Greedy: straight line, fast but may hit obstacles
        Path path = new Path();
        path.addWaypoint(start);
        path.addWaypoint(end); // Only 2 waypoints
        path.setEstimatedTime(20); // Faster

        return path;
    }

    @Override
    public String getStrategyName() {
        return "Greedy (Direct)";
    }
}
```

**Step 3: Create Context (Rover) with Strategy**:
```java
public class Rover {
    private String roverId;
    private Point position;
    private NavigationStrategy strategy; // HAS-A strategy

    public Rover(String id, Point position, NavigationStrategy strategy) {
        this.roverId = id;
        this.position = position;
        this.strategy = strategy;
    }

    /**
     * Set navigation strategy (runtime swapping)
     */
    public void setNavigationStrategy(NavigationStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Navigate to destination (delegates to strategy)
     */
    public Path navigate(Point destination) {
        System.out.println(roverId + " navigating from " + position + " to " + destination);

        // DELEGATION: Ask strategy to compute path
        Path path = strategy.navigate(position, destination);

        // Update position after navigation
        position = destination;

        return path;
    }

    public NavigationStrategy getNavigationStrategy() {
        return strategy;
    }
}
```

**Step 4: Client Selects and Sets Strategy**:
```java
public class MissionControl {

    /**
     * Select optimal strategy based on terrain type
     */
    public NavigationStrategy selectStrategyByTerrain(String terrain) {
        if (terrain.equalsIgnoreCase("ROCKY")) {
            return new AStarStrategy(); // Optimal for obstacles
        } else if (terrain.equalsIgnoreCase("FLAT")) {
            return new GreedyStrategy(); // Fast for clear terrain
        } else {
            return new AStarStrategy(); // Default: safer choice
        }
    }

    public static void main(String[] args) {
        MissionControl control = new MissionControl();

        // Create rover with initial strategy
        Rover spirit = new Rover("Spirit", new Point(0, 0), new AStarStrategy());

        // Navigate with A* (rocky terrain)
        spirit.navigate(new Point(50, 50));

        // Terrain changes to flat → swap strategy!
        System.out.println("Terrain changed to FLAT");
        spirit.setNavigationStrategy(control.selectStrategyByTerrain("FLAT"));

        // Navigate with Greedy (flat terrain)
        spirit.navigate(new Point(100, 100));
    }
}
```

### Strategy Pattern: When to Use

**Use Strategy Pattern When**:
- Have multiple algorithms for same operation
- Want to swap algorithms at runtime
- Need to isolate algorithm from client code
- Conditional logic grows complex (`if-else` or `switch` for algorithm selection)

**Examples**:
- **Sorting**: Different sort algorithms (QuickSort, MergeSort, InsertionSort)
- **Compression**: Different formats (ZIP, GZIP, TAR)
- **Payment**: Different methods (CreditCard, PayPal, Bitcoin)
- **Navigation**: Different strategies (A*, Greedy, Dijkstra)
- **Pricing**: Different strategies (RegularPrice, DiscountPrice, SalePrice)

**Don't Use Strategy Pattern When**:
- Only one algorithm (overkill)
- Algorithm never changes
- Simple logic (pattern adds complexity)

### Strategy Pattern: Benefits & Trade-offs

**Benefits**:
1. **Runtime flexibility**: Swap algorithms dynamically
2. **Open/Closed Principle**: Add new strategies without modifying context
3. **Single Responsibility**: Each strategy in separate class
4. **Testability**: Mock strategies for unit tests
5. **Eliminates conditionals**: No messy if-else chains

**Trade-offs**:
1. **More classes**: Each strategy is a separate class
2. **Client must know strategies**: Client chooses which strategy to use
3. **Overhead for simple cases**: Pattern adds complexity for trivial algorithms

### Strategy Pattern: Comparison to Other Patterns

**Strategy vs State Pattern**:
- **Strategy**: Behavior changes based on algorithm choice (client decides)
- **State**: Behavior changes based on internal state (object decides)

**Strategy vs Template Method**:
- **Strategy**: Whole algorithm swappable (composition, HAS-A)
- **Template Method**: Steps of algorithm customizable (inheritance, IS-A)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Integration & Best Practices

### Bringing It All Together

**Professional Mission System**:

```java
// 1. INTERFACES: Define contracts
public interface IMissionUnit {
    void executeMission();
    String sendReport();
}

// 2. COLLECTIONS: Manage dynamic data
public class MissionControl {
    private List<IMissionUnit> units = new ArrayList<>(); // Polymorphic collection
    private HashMap<String, Equipment> registry = new HashMap<>(); // Keyed lookup

    public void registerUnit(IMissionUnit unit) {
        units.add(unit);
    }

    public void executeAllMissions() {
        for (IMissionUnit unit : units) {
            unit.executeMission(); // Polymorphic invocation
        }
    }

    public Equipment getEquipment(String id) {
        return registry.get(id); // O(1) lookup
    }
}

// 3. STRATEGY PATTERN: Pluggable algorithms
public class Rover implements IMissionUnit {
    private NavigationStrategy strategy;

    public void navigate(Point dest) {
        strategy.navigate(position, dest); // Delegation
    }

    public void setNavigationStrategy(NavigationStrategy strategy) {
        this.strategy = strategy; // Runtime swapping
    }
}

// 4. TESTING: Automated verification
public class MissionSystemTest {
    @Test
    public void testPolymorphicExecution() {
        List<IMissionUnit> units = new ArrayList<>();
        units.add(new Rover(...));
        units.add(new Orbiter(...));

        for (IMissionUnit unit : units) {
            unit.executeMission(); // Should not throw
        }

        assertTrue(true); // If we get here, test passed
    }
}
```

### Design Principles Applied

**1. Program to Interface, Not Implementation**:
```java
// WRONG: Depends on concrete class
public void commandUnit(Rover rover) {
    rover.executeMission();
}

// CORRECT: Depends on interface
public void commandUnit(IMissionUnit unit) {
    unit.executeMission();
}
```

**2. Favor Composition Over Inheritance**:
```java
// WRONG: Inheritance for behavior change
public class RoverWithAStar extends Rover {
    public void navigate() { /* A* algorithm */ }
}
public class RoverWithGreedy extends Rover {
    public void navigate() { /* Greedy algorithm */ }
}

// CORRECT: Composition with Strategy pattern
public class Rover {
    private NavigationStrategy strategy; // Composition!

    public void navigate() {
        strategy.navigate(); // Delegate
    }
}
```

**3. Open/Closed Principle**:
- **Open for extension**: Add new strategies, unit types
- **Closed for modification**: Don't change existing code

```java
// Adding new unit type: just implement interface
public class SolarPanel implements IMissionUnit {
    // No changes to MissionControl!
}

// Adding new strategy: just implement interface
public class DijkstraStrategy implements NavigationStrategy {
    // No changes to Rover!
}
```

### Code Organization Best Practices

**Package Structure**:
```
mars.mission/
├── interfaces/
│   ├── IMissionUnit.java
│   ├── PowerConsumer.java
│   └── NavigationStrategy.java
├── units/
│   ├── Rover.java
│   ├── Orbiter.java
│   └── BaseStation.java
├── strategies/
│   ├── AStarStrategy.java
│   └── GreedyStrategy.java
├── collections/
│   ├── FleetManager.java
│   └── SensorRegistry.java
├── control/
│   └── MissionControl.java
└── tests/
    └── MissionSystemTest.java
```

**Naming Conventions**:
- Interfaces: `IMissionUnit` (prefix with I) or `MissionUnit` (no prefix)
- Implementations: `Rover`, `Orbiter` (descriptive nouns)
- Strategies: `AStarStrategy`, `GreedyStrategy` (algorithm name + Strategy)
- Tests: `MissionSystemTest` (class name + Test)
- Test methods: `testMethodName_Scenario()` (descriptive)

**Documentation Standards**:
```java
/**
 * Navigate to destination using current strategy
 *
 * @param destination Target coordinates
 * @return Path with waypoints and estimated time
 * @throws IllegalStateException if strategy not set
 */
public Path navigate(Point destination) {
    if (strategy == null) {
        throw new IllegalStateException("Strategy not set");
    }
    return strategy.navigate(position, destination);
}
```

### Performance Considerations

**ArrayList vs LinkedList**:
```java
// Frequent indexed access → ArrayList
for (int i = 0; i < fleet.size(); i++) {
    Rover rover = fleet.get(i); // O(1) for ArrayList, O(n) for LinkedList
}

// Frequent add/remove at beginning → LinkedList
taskQueue.addFirst(urgentTask); // O(1) for LinkedList, O(n) for ArrayList
```

**HashMap Key Selection**:
```java
// GOOD: Immutable keys (String, Integer)
HashMap<String, Rover> registry = new HashMap<>();

// BAD: Mutable keys (custom objects without proper hashCode/equals)
// If key changes after insertion, cannot retrieve value!
```

**Collection Size Hints**:
```java
// If you know size upfront, provide initial capacity
ArrayList<Rover> fleet = new ArrayList<>(100); // Reduces resizing

HashMap<String, Equipment> registry = new HashMap<>(50); // Initial capacity
```

### Error Handling Best Practices

**Null-Check HashMap Results**:
```java
// Always check for null
SensorReading reading = registry.get(sensorId);
if (reading == null) {
    // Handle missing key
    System.out.println("Sensor not found: " + sensorId);
    return defaultValue;
}
return reading.getValue();
```

**Validate Strategy Not Null**:
```java
public Path navigate(Point dest) {
    if (strategy == null) {
        throw new IllegalStateException("Strategy not set");
    }
    return strategy.navigate(position, dest);
}
```

**Safe Iteration**:
```java
// Always use Iterator.remove() when removing during iteration
Iterator<Rover> iterator = fleet.iterator();
while (iterator.hasNext()) {
    Rover rover = iterator.next();
    if (condition) {
        iterator.remove(); // Safe!
    }
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Common Pitfalls

### Interface Pitfalls

**Pitfall 1: Trying to Instantiate Interface**:
```java
// WRONG: Cannot instantiate interface
IMissionUnit unit = new IMissionUnit(); // Compiler error!

// CORRECT: Instantiate implementing class
IMissionUnit unit = new Rover("Spirit", 100);
```

**Pitfall 2: Forgetting to Implement All Methods**:
```java
// WRONG: Missing getPriority() method
public class Rover implements IMissionUnit {
    public void executeMission() { ... }
    public String sendReport() { ... }
    // Missing getPriority() → Compiler error!
}

// CORRECT: Implement ALL interface methods
public class Rover implements IMissionUnit {
    public void executeMission() { ... }
    public String sendReport() { ... }
    public int getPriority() { return 5; } // All methods implemented
}
```

**Pitfall 3: Confusing `implements` vs `extends`**:
```java
// WRONG: Use extends for interfaces
public class Rover extends IMissionUnit { ... } // Error!

// CORRECT: Use implements for interfaces
public class Rover implements IMissionUnit { ... }

// CORRECT: Use extends for classes
public class Rover extends MissionEquipment { ... }

// BOTH: Can do both!
public class Rover extends MissionEquipment implements IMissionUnit { ... }
```

### Collection Pitfalls

**Pitfall 1: ConcurrentModificationException**:
```java
// WRONG: Removing during for-each loop
for (Rover rover : fleet) {
    if (rover.getEnergy() < 20) {
        fleet.remove(rover); // EXCEPTION!
    }
}

// CORRECT: Use Iterator.remove()
Iterator<Rover> iterator = fleet.iterator();
while (iterator.hasNext()) {
    Rover rover = iterator.next();
    if (rover.getEnergy() < 20) {
        iterator.remove(); // Safe!
    }
}
```

**Pitfall 2: Not Null-Checking HashMap.get()**:
```java
// WRONG: Causes NullPointerException if key missing
SensorReading reading = registry.get("MISSING-999");
double value = reading.getValue(); // reading is null → CRASH!

// CORRECT: Check for null
SensorReading reading = registry.get("TEMP-001");
if (reading != null) {
    double value = reading.getValue(); // Safe!
} else {
    System.out.println("Sensor not found");
}
```

**Pitfall 3: Off-by-One Errors with ArrayList**:
```java
// WRONG: fleet.size() is NOT valid index
for (int i = 0; i <= fleet.size(); i++) { // <= is wrong!
    Rover rover = fleet.get(i); // IndexOutOfBoundsException on last iteration
}

// CORRECT: Use < (not <=)
for (int i = 0; i < fleet.size(); i++) {
    Rover rover = fleet.get(i); // Valid indices: 0 to size-1
}
```

**Pitfall 4: Assuming HashMap Maintains Order**:
```java
// WRONG: Expecting insertion order
HashMap<String, Rover> map = new HashMap<>();
map.put("R1", rover1);
map.put("R2", rover2);
map.put("R3", rover3);

for (String key : map.keySet()) {
    // May NOT be R1, R2, R3 order!
}

// CORRECT: Use LinkedHashMap if order matters
LinkedHashMap<String, Rover> map = new LinkedHashMap<>();
// Maintains insertion order
```

### Testing Pitfalls

**Pitfall 1: Testing Implementation Instead of Behavior**:
```java
// WRONG: Testing private implementation details
@Test
public void testInternalCacheSize() {
    // Don't test private fields!
}

// CORRECT: Test public behavior
@Test
public void testGetRoverReturnsCorrectRover() {
    fleet.add(rover);
    Rover found = fleet.getRoverById("ROV-001");
    assertEquals(rover, found);
}
```

**Pitfall 2: Tests Depending on Each Other**:
```java
// WRONG: testB depends on testA running first
@Test public void testA() { fleet.add(rover); }
@Test public void testB() { assertEquals(1, fleet.size()); } // Fragile!

// CORRECT: Each test is independent
@Test
public void testA() {
    fleet.add(rover);
    assertEquals(1, fleet.size());
}

@Test
public void testB() {
    fleet.add(rover); // Own setup
    fleet.remove(rover);
    assertEquals(0, fleet.size());
}
```

**Pitfall 3: Not Testing Edge Cases**:
```java
// INCOMPLETE: Only tests normal case
@Test
public void testFindRover() {
    fleet.add(rover);
    Rover found = fleet.findById("ROV-001");
    assertNotNull(found);
}

// COMPLETE: Also tests edge cases
@Test
public void testFindRover_WhenExists() {
    fleet.add(rover);
    Rover found = fleet.findById("ROV-001");
    assertNotNull(found);
}

@Test
public void testFindRover_WhenMissing() {
    Rover found = fleet.findById("NONEXISTENT");
    assertNull(found); // Edge case!
}

@Test
public void testFindRover_WhenFleetEmpty() {
    Rover found = fleet.findById("ANY");
    assertNull(found); // Edge case!
}
```

### Strategy Pattern Pitfalls

**Pitfall 1: Forgetting to Set Strategy**:
```java
// WRONG: Strategy is null
Rover rover = new Rover("Spirit", new Point(0, 0), null);
rover.navigate(destination); // NullPointerException!

// CORRECT: Always set strategy
Rover rover = new Rover("Spirit", new Point(0, 0), new AStarStrategy());
rover.navigate(destination);

// OR: Validate in navigate()
public Path navigate(Point dest) {
    if (strategy == null) {
        throw new IllegalStateException("Strategy not set");
    }
    return strategy.navigate(position, dest);
}
```

**Pitfall 2: Over-Engineering with Patterns**:
```java
// WRONG: Using pattern when not needed (only one algorithm)
// Just implement directly in class!

// CORRECT: Use pattern when multiple algorithms exist
// And need to swap at runtime
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Collection API Reference

### ArrayList<E> Method Reference

| Method | Description | Time Complexity |
|--------|-------------|----------------|
| `add(E element)` | Append element to end | O(1) amortized |
| `add(int index, E element)` | Insert element at index | O(n) |
| `get(int index)` | Get element at index | O(1) |
| `set(int index, E element)` | Replace element at index | O(1) |
| `remove(int index)` | Remove element at index | O(n) |
| `remove(Object o)` | Remove first occurrence | O(n) |
| `contains(Object o)` | Check if contains element | O(n) |
| `indexOf(Object o)` | Find first index of element | O(n) |
| `size()` | Get number of elements | O(1) |
| `isEmpty()` | Check if empty | O(1) |
| `clear()` | Remove all elements | O(n) |

### HashMap<K,V> Method Reference

| Method | Description | Time Complexity |
|--------|-------------|----------------|
| `put(K key, V value)` | Add/update key-value pair | O(1) average |
| `get(Object key)` | Get value by key (null if missing) | O(1) average |
| `containsKey(Object key)` | Check if key exists | O(1) average |
| `containsValue(Object value)` | Check if value exists | O(n) |
| `remove(Object key)` | Remove entry by key | O(1) average |
| `keySet()` | Get set of all keys | O(1) |
| `values()` | Get collection of all values | O(1) |
| `entrySet()` | Get set of key-value entries | O(1) |
| `size()` | Get number of entries | O(1) |
| `isEmpty()` | Check if empty | O(1) |
| `clear()` | Remove all entries | O(n) |

### When to Use Which Collection

| Scenario | Best Collection | Reason |
|----------|----------------|--------|
| Indexed access (get by position) | `ArrayList` | O(1) indexed get |
| Keyed access (get by ID) | `HashMap` | O(1) hash lookup |
| Frequent add to end | `ArrayList` | O(1) amortized |
| Frequent add/remove at front | `LinkedList` | O(1) at ends |
| Maintain insertion order | `LinkedHashMap` | Preserves order |
| Sorted order | `TreeMap` | Sorted by keys |
| Unique elements | `HashSet` | No duplicates |
| Need stack (LIFO) | `LinkedList` or `ArrayDeque` | addFirst/removeFirst |
| Need queue (FIFO) | `LinkedList` or `ArrayDeque` | addLast/removeFirst |

---

## Glossary

**Abstract Class**: Class with abstract methods (no implementation); subclasses provide implementations. Can have fields and constructors.

**Aggregation**: Combining multiple values into summary (e.g., sum, average, count).

**ArrayList**: Dynamic array that grows automatically; provides indexed access (O(1)).

**Assertion**: Statement in test checking expected vs actual value; test fails if assertion fails.

**Collection**: Data structure holding group of objects (ArrayList, HashMap, etc.).

**ConcurrentModificationException**: Exception thrown when collection modified during iteration without using Iterator.remove().

**Contract**: Interface defines contract (required methods); implementing class fulfills contract.

**Delegation**: Object asks another object to perform operation (Strategy pattern uses delegation).

**Design Pattern**: Proven solution to common design problem.

**Fixture (Test Fixture)**: Common test data set up before each test (using @Before/@BeforeEach).

**Generic Type**: Type parameter (e.g., `<E>`, `<K,V>`) ensuring compile-time type safety.

**HashMap**: Key-value store with O(1) average lookup by key.

**Interface**: Contract defining method signatures without implementations.

**Iterator**: Object for traversing collection; Iterator.remove() allows safe deletion during iteration.

**JUnit**: Testing framework providing annotations (@Test) and assertions (assertEquals).

**LinkedList**: Doubly-linked list; O(1) add/remove at ends, O(n) indexed access.

**Map**: Collection of key-value pairs (HashMap, TreeMap, LinkedHashMap).

**Mock**: Test double that simulates real object for testing.

**Null-Check**: Checking if reference is null before using it (prevents NullPointerException).

**O(1)**: Constant time complexity (operation time independent of size).

**O(n)**: Linear time complexity (operation time proportional to size).

**Polymorphism**: Same method call, different behavior (via interfaces or inheritance).

**Red/Green/Refactor**: TDD cycle: write failing test (RED) → implement to pass (GREEN) → clean up (REFACTOR).

**Regression**: Bug reappearing after code change; automated tests prevent regressions.

**Strategy Pattern**: Design pattern making algorithms interchangeable at runtime.

**Test-Driven Development (TDD)**: Write test first, implement to pass test.

**Test Suite**: Collection of tests run together.

---

## Conclusion

You've completed Lesson 10: Interfaces, Collections, Testing & Intro Design Patterns!

### What You've Learned

1. **Interfaces**: Define flexible contracts enabling polymorphism
2. **Collections**: ArrayList and HashMap for dynamic data management
3. **JUnit Testing**: Automated verification preventing regressions
4. **Strategy Pattern**: Pluggable algorithms swapped at runtime

### Professional Skills Acquired

- Program to interface, not implementation
- Favor composition over inheritance
- Write automated tests for confidence
- Apply design patterns solving real problems
- Build flexible, extensible systems

### Next Steps

1. **Practice**: Build mini-project combining all concepts
2. **Study**: Review `MarsCollections_REFERENCE_ONLY.java`
3. **Explore**: Read about more design patterns (Observer, Factory, Singleton)
4. **Advance**: Prepare for Streams API, lambda expressions, advanced collections

### Final Mission Status

```
[SOL 461] MISSION STATUS: Complete mission system operational
================================================

SYSTEMS ONLINE:
  ✓ Interfaces define contracts (IMissionUnit, NavigationStrategy)
  ✓ Collections manage dynamic data (ArrayList, HashMap)
  ✓ JUnit tests verify behavior automatically
  ✓ Strategy pattern provides pluggable algorithms

CONGRATULATIONS: Lesson 10 Complete!
```

You're now equipped with professional development practices used in real-world software engineering. Keep exploring, keep coding, and build amazing mission systems!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

**Mars Mission Programming Academy**
Lesson 10: Interfaces, Collections, Testing & Intro Design Patterns
© 2025 Mars Mission Programming Academy
