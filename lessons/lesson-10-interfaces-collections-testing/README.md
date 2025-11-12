# Lesson 10: Interfaces, Collections, Testing & Intro Design Patterns

**Mission Brief**: Build resilient mission services — units that talk a common language (interfaces), store and query mission data (collections), and are proven by automated checks (unit tests). Finish by learning a small design pattern that makes behavior pluggable in mission systems.

**Sol Range**: 411-461 (51 Sols total)
**Difficulty**: Intermediate to Advanced
**Prerequisites**: Lesson 9 (OOP: Classes, Encapsulation, Inheritance, Polymorphism)

---

## Quick Start (Get Running in 5 Minutes)

### Step 1: Open in BlueJ

1. Launch BlueJ
2. Open project: Select this directory (`lesson-10-interfaces-collections-testing/`)
3. BlueJ will display class diagram with interface implementation arrows

### Step 2: Compile All Files

1. Click **"Compile"** button (or Ctrl+K)
2. All four exercises should compile successfully
3. Check for any errors in the terminal window

### Step 3: Run Your First Exercise

**Option A: Interactive Testing (Recommended for Exercises 1-2)**
1. Right-click `Exercise01` class
2. Select `void main(String[] args)`
3. Observe output in Terminal window

**Option B: BlueJ Object Bench (Hands-On Learning)**
1. Right-click `Exercise01` class
2. Select `new Exercise01.Rover(...)` to create rover instance
3. Enter parameters in dialog
4. Object appears on bench - right-click to invoke methods

### Step 4: Follow the Progression

Complete exercises in order:
- **Exercise 1** (60% scaffolding): Interfaces & Mission Protocols → 60-75 min
- **Exercise 2** (40% scaffolding): Collections & Lookup → 60-75 min
- **Exercise 3** (20% scaffolding): JUnit Testing + Integration → 70-90 min
- **Exercise 4** (10% scaffolding): Strategy Pattern & Mission Challenge → 80-100 min

**Total Time**: 4-6 hours

---

## What You'll Build

### Exercise 1: Interfaces & Mission Protocols (Sol 411-435)

**Learning Focus**: Interface definition, polymorphic collections, contract enforcement

**You'll Create**:
- `IMissionUnit` interface with three method signatures
- `Rover`, `Orbiter`, `BaseStation` classes implementing interface
- Polymorphic `List<IMissionUnit>` collection
- Mission Control invoking interface methods uniformly

**Key Concepts**:
- Interfaces define contracts (method signatures, no implementation)
- `implements` keyword declares contract fulfillment
- Interface references enable polymorphism
- Compiler enforces complete implementation

**Expected Output**:
```
[SOL 411] MISSION CONTROL - Interface Protocols
Creating mission units implementing IMissionUnit:
  + Rover: Spirit (ROV-001)
  + Orbiter: MarsRecon (ORB-002)
  + BaseStation: AlphaCamp (BASE-003)

Executing missions polymorphically...
[Each unit executes its specific mission behavior]
```

---

### Exercise 2: Collections & Lookup (Sol 436-455)

**Learning Focus**: ArrayList<E> for dynamic arrays, HashMap<K,V> for keyed lookups

**You'll Create**:
- `FleetManager` with `ArrayList<Rover>` for dynamic fleet
- `SensorRegistry` with `HashMap<String, SensorReading>` for sensor data
- Search/filter methods: `findRoversByZone()`, `countRoversByStatus()`
- Safe iteration with `Iterator.remove()` pattern

**Key Concepts**:
- ArrayList: Dynamic sizing, rich API (add, get, remove, contains)
- HashMap: O(1) keyed lookups (put, get, containsKey)
- Generic types: `<E>`, `<K,V>` ensure type safety
- Iterator.remove() prevents ConcurrentModificationException

**Expected Output**:
```
[SOL 436] COLLECTIONS & LOOKUP - Fleet Management
Creating dynamic rover fleet (ArrayList):
  + Adding Rover: Spirit (Zone: Alpha)
  Fleet size: 4 rovers

Finding rovers in Zone Alpha:
  → Spirit (ROV-001, Energy: 85%)
  → Curiosity (ROV-003, Energy: 92%)
Found: 2 rovers

SENSOR REGISTRY (HashMap):
  + TEMP-001 → Temperature: -63°C
  Average temperature: -60.5°C
```

---

### Exercise 3: JUnit Testing + Integration (Sol 456-459)

**Learning Focus**: Automated testing with JUnit, assertions, test fixtures, TDD

**You'll Create**:
- `MissionSystemTest` class with `@Test` methods
- Assertions: `assertEquals()`, `assertTrue()`, `assertNotNull()`
- Test fixtures with `setUp()` method
- TDD example: Write `testFindNearestRover()` BEFORE implementing method

**Key Concepts**:
- @Test annotation marks test methods
- Assertions check expected vs actual values
- setUp() creates common test data (fixtures)
- Red/Green/Refactor cycle (TDD workflow)
- Automated tests prevent regressions

**Expected Output**:
```
[SOL 456] UNIT TESTING - Automated Verification
Running testRoverImplementsIMissionUnit()...
  ✓ Rover correctly implements IMissionUnit

Running testFleetAddRemove()...
  ✓ Fleet starts empty (size = 0)
  ✓ After adding 3 rovers, size = 3

[SOL 459] TEST SUMMARY:
Tests run: 6
Passed: 6 ✓
Failed: 0
Success rate: 100%
```

---

### Exercise 4: Strategy Pattern & Mission Challenge (Sol 460-461)

**Learning Focus**: Strategy design pattern, pluggable algorithms, runtime swapping

**You'll Create**:
- `NavigationStrategy` interface defining algorithm contract
- `AStarStrategy` (optimal pathfinding) and `GreedyStrategy` (direct route)
- `Rover` with strategy field and delegation: `rover.navigate()` → `strategy.navigate()`
- `selectStrategyByTerrain()` method for intelligent strategy selection
- Integration challenge combining ALL concepts

**Key Concepts**:
- Strategy pattern makes algorithms interchangeable
- Interface defines algorithm contract
- Context (Rover) delegates to strategy
- Runtime swapping changes behavior without changing code
- Integration: interfaces + collections + testing + patterns

**Expected Output**:
```
[SOL 460] STRATEGY PATTERN - Pluggable Navigation
Spirit navigating to Zone Delta:
  Strategy: A* Pathfinding
  → Analyzing terrain obstacles...
  → Optimal path calculated (12 waypoints)
  → Estimated time: 45 minutes

[SOL 461] RUNTIME STRATEGY SWAPPING:
Terrain changed to FLAT...
  Swapping strategy: A* → Greedy
  → Time savings: 25 minutes

STRATEGY PATTERN BENEFITS:
  ✓ Algorithms interchangeable at runtime
  ✓ New strategies easy to add (implement interface)
  ✓ Rover doesn't know strategy details (delegation)
```

---

## JUnit Setup Guide

### Option 1: BlueJ Built-in JUnit (Recommended)

**BlueJ 5.x+ includes JUnit 4/5 support:**

1. **Verify JUnit Available**:
   - BlueJ menu → Tools → Preferences → Extensions
   - Check if "JUnit" extension is enabled

2. **Write Tests in Exercise03.java**:
   - Uncomment JUnit imports at top of file
   - Uncomment `@Test` and `@Before` annotations

3. **Run Tests**:
   - Right-click test class → "Test All"
   - BlueJ displays green/red results visually

### Option 2: Manual JUnit Setup (Advanced)

If BlueJ doesn't have JUnit built-in:

1. **Download JUnit JARs**:
   - JUnit 4: [junit-4.13.2.jar](https://search.maven.org/artifact/junit/junit/4.13.2/jar)
   - Hamcrest: [hamcrest-core-1.3.jar](https://search.maven.org/artifact/org/hamcrest/hamcrest-core/1.3/jar)

2. **Add to BlueJ classpath**:
   - Tools → Preferences → Libraries
   - Add both JAR files
   - Restart BlueJ

3. **Verify**:
   - Create simple test class
   - Check if `@Test` compiles without errors

### Option 3: Fallback Test Harness (No JUnit Required)

**Exercise03.java includes fallback harness:**

The file already contains `runAllTests()` method that:
- Runs tests without JUnit dependency
- Uses Java `assert` statements
- Prints PASS/FAIL results manually

**To use fallback**:
1. Leave JUnit imports commented
2. Leave `@Test` annotations commented
3. Run `main()` method normally
4. Tests execute via custom harness

**Limitations**:
- No IDE integration (green/red visual feedback)
- Manual test execution
- Less sophisticated failure reporting

---

## File Overview

### Primary Lesson Files

| File | Purpose | Lines | Scaffolding |
|------|---------|-------|-------------|
| `Exercise01.java` | Interfaces & Mission Protocols | 350 | 60% |
| `Exercise02.java` | Collections & Lookup | 400 | 40% |
| `Exercise03.java` | JUnit Testing + Integration | 450 | 20% |
| `Exercise04_Extension.java` | Strategy Pattern & Challenge | 450 | 10% |
| `MarsCollections_REFERENCE_ONLY.java` | Complete Reference | 700 | N/A |

### Documentation Files

| File | Purpose |
|------|---------|
| `README.md` | This quick start guide |
| `lesson10.md` | Comprehensive tutorial (4,500 lines) |
| `package.bluej` | BlueJ project configuration |

### Solution Files

Located in `/solutions/lesson-10-interfaces-collections-testing/`:
- `Exercise01_Solution.java` (450 lines)
- `Exercise02_Solution.java` (500 lines)
- `Exercise03_Solution.java` (550 lines)
- `Exercise04_Extension_Solution.java` (550 lines)
- `MarsCollections_Solution.java` (900 lines)

**⚠ IMPORTANT**: Complete exercises BEFORE reviewing solutions!

---

## Common Issues & Troubleshooting

### Issue: JUnit imports not found

**Symptoms**: Compiler error: "package org.junit does not exist"

**Solutions**:
1. **Option A**: Install JUnit (see JUnit Setup Guide above)
2. **Option B**: Use fallback test harness:
   - Comment out all JUnit imports
   - Comment out all `@Test` and `@Before` annotations
   - Run `main()` method → tests run via custom harness

### Issue: ConcurrentModificationException during iteration

**Symptoms**: Exception thrown when removing from collection inside for-each loop

**Solution**: Use `Iterator.remove()` pattern (shown in Exercise 2):
```java
Iterator<Rover> iterator = fleet.iterator();
while (iterator.hasNext()) {
    Rover rover = iterator.next();
    if (condition) {
        iterator.remove(); // Safe!
    }
}
```

**Wrong Pattern** (causes exception):
```java
for (Rover rover : fleet) {
    if (condition) {
        fleet.remove(rover); // EXCEPTION!
    }
}
```

### Issue: HashMap.get() returns null, causing NullPointerException

**Symptoms**: `NullPointerException` when using result of `map.get(key)`

**Solution**: Always check for null or use `containsKey()` first:
```java
SensorReading reading = registry.get(sensorId);
if (reading != null) {
    // Safe to use reading
} else {
    // Handle missing key
}

// OR use containsKey:
if (registry.containsKey(sensorId)) {
    SensorReading reading = registry.get(sensorId);
}
```

### Issue: Interface not found / cannot instantiate

**Symptoms**:
- "cannot find symbol: interface IMissionUnit"
- "IMissionUnit is abstract; cannot be instantiated"

**Solutions**:
1. **Cannot find symbol**: Interface defined as inner class. Access via `Exercise01.IMissionUnit`
2. **Cannot instantiate**: Correct! Interfaces cannot be instantiated. Create implementing class:
   ```java
   IMissionUnit unit = new Rover(...); // Correct!
   IMissionUnit unit = new IMissionUnit(); // Error!
   ```

### Issue: Class does not implement interface method

**Symptoms**: Compiler error: "Rover is not abstract and does not override abstract method executeMission() in IMissionUnit"

**Solution**: Implement ALL interface methods:
```java
public class Rover implements IMissionUnit {
    @Override
    public void executeMission() { ... }

    @Override
    public String sendReport() { ... }

    @Override
    public int getPriority() { ... }
}
```

Missing any method causes compiler error.

### Issue: Off-by-one errors with ArrayList indices

**Symptoms**: `IndexOutOfBoundsException` when accessing ArrayList

**Solution**: ArrayList indices are 0-based:
```java
ArrayList<Rover> fleet = new ArrayList<>();
fleet.add(rover1); // Index 0
fleet.add(rover2); // Index 1
fleet.add(rover3); // Index 2

// fleet.size() = 3
// Valid indices: 0, 1, 2
// fleet.get(3) → EXCEPTION!

// Correct iteration:
for (int i = 0; i < fleet.size(); i++) { // < not <=
    Rover rover = fleet.get(i);
}
```

---

## Exercise Completion Checklist

### Exercise 1: Interfaces ✓

- [ ] Defined `IMissionUnit` interface with 3 methods
- [ ] Created `Rover` implementing `IMissionUnit`
- [ ] Created `Orbiter` implementing `IMissionUnit`
- [ ] Created `BaseStation` implementing `IMissionUnit`
- [ ] Created `List<IMissionUnit>` polymorphic collection
- [ ] Iterated through interface references
- [ ] Invoked `executeMission()` and `sendReport()` polymorphically
- [ ] Tested on BlueJ object bench
- [ ] Output matches expected format

### Exercise 2: Collections ✓

- [ ] Created `ArrayList<Rover>` fleet
- [ ] Implemented `addRover()` method
- [ ] Implemented `removeRover()` with `Iterator.remove()`
- [ ] Implemented `findRoversByZone()` filter method
- [ ] Implemented `countRoversByStatus()` aggregation
- [ ] Created `HashMap<String, SensorReading>` registry
- [ ] Implemented `registerSensor()` method
- [ ] Implemented `getSensorReading()` with null-check
- [ ] Implemented `getAverageSensorValue()` aggregation
- [ ] Tested all operations with diverse data

### Exercise 3: JUnit Testing ✓

- [ ] Created `MissionSystemTest` class
- [ ] Wrote `testRoverImplementsIMissionUnit()` test
- [ ] Wrote `testFleetAddRemove()` test
- [ ] Wrote `testSensorRegistryLookup()` test
- [ ] Wrote `testCalculateDistance()` test
- [ ] Wrote `testAggregateEnergy()` test
- [ ] Created `setUp()` test fixture
- [ ] Practiced TDD: wrote `testFindNearestRover()` FIRST
- [ ] Implemented `findNearestRover()` to pass test
- [ ] All tests pass (100% success rate)

### Exercise 4: Strategy Pattern ✓

- [ ] Defined `NavigationStrategy` interface
- [ ] Implemented `AStarStrategy` class
- [ ] Implemented `GreedyStrategy` class
- [ ] Added strategy field to `Rover` class
- [ ] Implemented `setNavigationStrategy()` method
- [ ] Implemented `Rover.navigate()` with delegation
- [ ] Created `MissionControl` with fleet management
- [ ] Implemented `selectStrategyByTerrain()` method
- [ ] Wrote tests: `testStrategySwapping()`, `testTerrainBasedSelection()`
- [ ] Integration challenge: all concepts working together

---

## Learning Outcomes

By completing this lesson, you will be able to:

1. ✓ Define Java interfaces with method signatures
2. ✓ Implement interfaces using `implements` keyword
3. ✓ Create polymorphic collections with interface references
4. ✓ Use `ArrayList<E>` for dynamic data storage
5. ✓ Use `HashMap<K,V>` for keyed lookups (O(1) average)
6. ✓ Perform safe iteration with `Iterator.remove()`
7. ✓ Write JUnit tests with `@Test` annotation
8. ✓ Use assertions: `assertEquals()`, `assertTrue()`, `assertNotNull()`
9. ✓ Create test fixtures with `setUp()` methods
10. ✓ Practice TDD: write test first, implement to pass
11. ✓ Implement Strategy pattern for pluggable algorithms
12. ✓ Swap strategies at runtime to change behavior
13. ✓ Integrate interfaces, collections, testing, and patterns
14. ✓ Explain when to use interfaces vs abstract classes
15. ✓ Explain when to use ArrayList vs HashMap vs LinkedList

---

## Next Steps

### After Completing All Exercises:

1. **Study Reference Implementation**:
   - Open `MarsCollections_REFERENCE_ONLY.java`
   - Compare to your solutions
   - Observe best practices and design patterns

2. **Review Solutions**:
   - Check `/solutions/lesson-10-interfaces-collections-testing/`
   - Compare your approach to provided solutions
   - Identify areas for improvement

3. **Read Comprehensive Tutorial**:
   - Open `lesson10.md` (4,500 lines)
   - Deep dive into concepts: interfaces, collections, testing, patterns
   - Read "Common Pitfalls" and "When to Use Which Collection"

4. **Practice Integration**:
   - Combine concepts in a mini-project
   - Example: "Build a complete Mars mission registry"
     - Use interfaces for mission units
     - Store in ArrayList and HashMap
     - Write comprehensive test suite
     - Apply Strategy pattern for mission selection

5. **Prepare for Advanced Topics**:
   - Lesson 11+: More design patterns (Observer, Factory, Singleton)
   - Advanced collections (TreeSet, TreeMap, PriorityQueue)
   - Streams API (functional programming with collections)
   - Real-world software engineering practices

---

## Additional Resources

### Within This Lesson:

- `lesson10.md`: Comprehensive tutorial with detailed explanations
- `MarsCollections_REFERENCE_ONLY.java`: Complete reference implementation
- Solution files: Step-by-step solutions with annotations

### External Resources:

**Interfaces**:
- Oracle Java Tutorials: Interfaces
- Head First Design Patterns (Strategy pattern chapter)

**Collections**:
- Oracle Java Tutorials: Collections Framework
- Effective Java (Item 28: Prefer lists to arrays)

**Testing**:
- JUnit 5 User Guide
- Test-Driven Development by Kent Beck

**Design Patterns**:
- Design Patterns: Elements of Reusable Object-Oriented Software (Gang of Four)
- Head First Design Patterns (Strategy, Factory)

---

## Contact & Support

**Questions?**
- Review `lesson10.md` comprehensive tutorial
- Check "Common Issues & Troubleshooting" section above
- Study solution files in `/solutions/` directory
- Compare with `MarsCollections_REFERENCE_ONLY.java`

**Found a Bug?**
- Check if issue covered in "Common Issues" section
- Verify JUnit setup if test-related
- Ensure all files compile successfully

---

## License & Attribution

**Mars Mission Programming Academy**
Lesson 10: Interfaces, Collections, Testing & Intro Design Patterns
© 2025 Mars Mission Programming Academy

Part of comprehensive Java programming curriculum using Mars exploration theme.

---

**Ready to Launch?**

Start with Exercise 1, follow the progression, and build professional-grade mission systems!

```
[SOL 411] MISSION STATUS: Ready for interface protocols
→ Open Exercise01.java and begin!
```
