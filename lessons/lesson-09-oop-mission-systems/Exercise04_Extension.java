/**
 * Mars Mission Programming Academy
 * Lesson 9: Object-Oriented Programming (Building Mission Systems)
 * Exercise 4: Integration Challenge - Complete OOP System Design
 *
 * Mission Brief: Design Your Own Intelligent System Using All OOP Principles
 * Sol Range: 405-410 (6 Sols, extendable to 413 if needed)
 * Scaffolding Level: 10% provided
 *
 * LEARNING OBJECTIVES:
 * - Design complete OOP system from requirements
 * - Apply encapsulation, inheritance, and polymorphism cohesively
 * - Make architectural decisions about class structure
 * - Create polymorphic system controller
 * - Justify design choices and understand trade-offs
 * - Demonstrate mastery of all OOP concepts from Exercises 1-3
 *
 * MISSION CONTEXT:
 * Mission Control needs another intelligent system to support Mars operations.
 * You will design and implement either a Life Support System or Navigation System
 * using all OOP principles you've learned. This is YOUR design - think through
 * the class hierarchy, choose appropriate fields and methods, and create a
 * cohesive, extensible system.
 *
 * DESIGN CHALLENGE:
 * ================
 * Apply everything you've learned:
 * - Classes & Objects: What objects exist in your system?
 * - Encapsulation: What data needs protection? What's the public interface?
 * - Inheritance: What features are shared? What's specialized?
 * - Polymorphism: How can your controller manage diverse components uniformly?
 *
 * SYSTEM OPTIONS:
 * ==============
 *
 * OPTION A: Life Support System
 * ------------------------------
 * Base Class: LifeSupportUnit
 * - Common fields: unitID, powerLevel, operationalStatus, alertLevel
 * - Abstract method: performEmergencyProtocol()
 *
 * Subclasses:
 * 1. OxygenGenerator
 *    - Fields: productionRate (L/min), purityLevel (%), tankCapacity
 *    - Methods: generateOxygen(), adjustProductionRate(), checkPurity()
 *
 * 2. WaterRecycler
 *    - Fields: recoveryRate (%), filterCondition, waterQuality
 *    - Methods: recycleWater(), replaceFilter(), testWaterQuality()
 *
 * 3. TemperatureRegulator
 *    - Fields: currentTemp, targetTemp, adjustmentMode (AUTO/MANUAL)
 *    - Methods: regulate(), setTargetTemp(), switchMode()
 *
 * System Controller: LifeSupportControl
 * - Manages LifeSupportUnit[] array polymorphically
 * - Commands: activateAll(), statusCheckAll(), emergencyProtocolAll()
 *
 *
 * OPTION B: Navigation System
 * ----------------------------
 * Base Class: NavigationModule
 * - Common fields: moduleID, accuracy, calibrationStatus, powerDraw
 * - Abstract method: performCalibration()
 *
 * Subclasses:
 * 1. GPSModule
 *    - Fields: satelliteCount, signalStrength, coordinatePrecision
 *    - Methods: acquirePosition(), updateSatellites(), getCoordinates()
 *
 * 2. CompassModule
 *    - Fields: heading, magneticDeviation, stability
 *    - Methods: getHeading(), compensateMagnetic(), stabilize()
 *
 * 3. TerrainMapper
 *    - Fields: mappingResolution, scanRange, dataStorage
 *    - Methods: scanTerrain(), processData(), exportMap()
 *
 * System Controller: NavigationControl
 * - Manages NavigationModule[] array polymorphically
 * - Commands: calibrateAll(), navigationUpdate(), diagnosticsAll()
 *
 *
 * EXPECTED OUTPUT (Example for Life Support System):
 * ==================================================
 * [SOL 405] INTEGRATION CHALLENGE - Life Support System
 * ================================================
 * System design: LifeSupportUnit base class
 * Subclasses: OxygenGenerator, WaterRecycler, TemperatureRegulator
 *
 * [SOL 406] SYSTEM INITIALIZATION:
 * Creating life support components:
 *   + OxygenGenerator: Primary-O2 (LSU-001)
 *   + WaterRecycler: AquaRestore (LSU-002)
 *   + TemperatureRegulator: ClimateControl (LSU-003)
 *
 * [SOL 408] SYSTEM STATUS CHECK:
 * [Status reports showing polymorphic behavior...]
 *
 * [SOL 409] EMERGENCY PROTOCOL TEST:
 * Simulating pressure drop...
 *   → OxygenGenerator: Increasing production to 150%
 *   → WaterRecycler: Entering conservation mode
 *   → TemperatureRegulator: Maintaining stable temperature
 * All systems responding correctly to emergency
 *
 * [SOL 410] REFLECTION:
 * Design Decisions:
 *   - LifeSupportUnit base class ensures all components share monitoring interface
 *   - Encapsulation protects critical life support parameters
 *   - Polymorphism allows SystemController to manage diverse components uniformly
 *   - Each subclass implements performEmergencyProtocol() differently
 *   - Easy to extend: future components (CO2Scrubber) fit seamlessly into hierarchy
 */

public class Exercise04_Extension {

    /**
     * TODO 4.1: Choose your system design
     * ==================================
     * Decision: I choose to implement: [ LIFE SUPPORT SYSTEM / NAVIGATION SYSTEM ]
     *
     * Rationale: [Explain why you chose this system]
     *
     * Document your choice here before proceeding with implementation.
     */


    /**
     * TODO 4.2: Design your base class
     * =================================
     *
     * DESIGN SPECIFICATION (Complete BEFORE coding):
     * ---------------------------------------------
     * Base Class Name: _________________
     *
     * Common Fields (all subclasses share):
     * 1. _________________  (type: _______, purpose: _________________)
     * 2. _________________  (type: _______, purpose: _________________)
     * 3. _________________  (type: _______, purpose: _________________)
     * 4. _________________  (type: _______, purpose: _________________)
     *
     * Abstract Methods (subclasses must implement):
     * 1. _________________  (purpose: _________________)
     *
     * Concrete Methods (inherited by all subclasses):
     * 1. _________________  (purpose: _________________)
     * 2. _________________  (purpose: _________________)
     *
     * Access Modifiers:
     * - Fields should be: [ private / protected ] because _________________
     * - Methods should be: [ private / public / protected ] because _________________
     *
     * Why abstract class? _________________
     */

    // TODO 4.4: Implement your base class here
    // HINT: Review Exercise02.java MissionEquipment pattern
    // HINT: Review Exercise03.java abstract class and abstract methods


    /**
     * TODO 4.3: Design your three subclasses
     * ======================================
     *
     * SUBCLASS 1 DESIGN:
     * -----------------
     * Class Name: _________________
     * Purpose: _________________
     *
     * Specialized Fields:
     * 1. _________________  (type: _______, purpose: _________________)
     * 2. _________________  (type: _______, purpose: _________________)
     * 3. _________________  (type: _______, purpose: _________________)
     *
     * Specialized Methods:
     * 1. _________________  (purpose: _________________)
     * 2. _________________  (purpose: _________________)
     *
     * Abstract Method Implementation:
     * - How will this subclass implement the abstract method? _________________
     *
     *
     * SUBCLASS 2 DESIGN:
     * -----------------
     * Class Name: _________________
     * Purpose: _________________
     *
     * Specialized Fields:
     * 1. _________________  (type: _______, purpose: _________________)
     * 2. _________________  (type: _______, purpose: _________________)
     * 3. _________________  (type: _______, purpose: _________________)
     *
     * Specialized Methods:
     * 1. _________________  (purpose: _________________)
     * 2. _________________  (purpose: _________________)
     *
     * Abstract Method Implementation:
     * - How will this subclass implement the abstract method? _________________
     *
     *
     * SUBCLASS 3 DESIGN:
     * -----------------
     * Class Name: _________________
     * Purpose: _________________
     *
     * Specialized Fields:
     * 1. _________________  (type: _______, purpose: _________________)
     * 2. _________________  (type: _______, purpose: _________________)
     * 3. _________________  (type: _______, purpose: _________________)
     *
     * Specialized Methods:
     * 1. _________________  (purpose: _________________)
     * 2. _________________  (purpose: _________________)
     *
     * Abstract Method Implementation:
     * - How will this subclass implement the abstract method? _________________
     */

    // TODO 4.5: Implement your three subclasses here
    // HINT: Review Exercise02.java for inheritance patterns (extends, super)
    // HINT: Each subclass needs constructor, specialized methods, abstract method implementation
    // HINT: Override displayStatus() or equivalent to show specialized information


    /**
     * TODO 4.6: Design your system controller
     * =======================================
     *
     * CONTROLLER DESIGN:
     * -----------------
     * Controller Class Name: _________________
     * Purpose: _________________
     *
     * Fields:
     * 1. _________________ [] components;  // Polymorphic array
     * 2. int componentCount;
     * 3. int capacity;
     *
     * Methods:
     * 1. Constructor - _________________
     * 2. addComponent() - _________________
     * 3. removeComponent() - _________________
     * 4. Polymorphic Command 1: _________________ (does what? _________________)
     * 5. Polymorphic Command 2: _________________ (does what? _________________)
     * 6. Polymorphic Command 3: _________________ (does what? _________________)
     *
     * How does polymorphism help here? _________________
     */

    // TODO 4.7: Implement your system controller here
    // HINT: Review Exercise03.java MissionControl pattern
    // HINT: Use base class type for array: BaseClass[] array
    // HINT: Polymorphic methods iterate through array and call methods on base class references


    /**
     * TODO 4.8: BlueJ Object Bench Testing Instructions
     * =================================================
     *
     * TESTING WORKFLOW:
     * ----------------
     * 1. Compile all classes (base class, subclasses, controller)
     * 2. Create controller instance:
     *    Right-click [YourController] → new [YourController](10)
     * 3. Create subclass instances:
     *    - new [Subclass1](...parameters...)
     *    - new [Subclass2](...parameters...)
     *    - new [Subclass3](...parameters...)
     * 4. Add components to controller:
     *    - controller.addComponent(component1)
     *    - controller.addComponent(component2)
     *    - etc.
     * 5. Test polymorphic commands:
     *    - Invoke command methods on controller
     *    - Observe how each component responds differently
     * 6. Test edge cases:
     *    - Invalid parameters
     *    - Capacity limits
     *    - Emergency scenarios
     * 7. Inspect objects to verify encapsulation
     *
     * TEST SCENARIOS TO TRY:
     * ---------------------
     * - Normal operation test
     * - Edge case test (zero values, max capacity)
     * - Emergency scenario test
     * - Adding/removing components dynamically
     * - Verify polymorphism (same command, different behaviors)
     *
     * DOCUMENT YOUR TEST RESULTS:
     * --------------------------
     * Test 1 - Normal Operation:
     * Result: _________________
     *
     * Test 2 - Edge Cases:
     * Result: _________________
     *
     * Test 3 - Emergency Scenario:
     * Result: _________________
     */


    /**
     * TODO 4.9: Reflection on your design
     * ===================================
     *
     * Answer these questions to demonstrate your understanding:
     *
     * 1. ENCAPSULATION:
     *    Q: Why did you make your fields private/protected?
     *    A: _________________
     *
     *    Q: How does encapsulation protect your system?
     *    A: _________________
     *
     *    Q: What would happen if fields were public?
     *    A: _________________
     *
     *
     * 2. INHERITANCE:
     *    Q: Why did you choose these common fields for the base class?
     *    A: _________________
     *
     *    Q: How does inheritance reduce code duplication in your design?
     *    A: _________________
     *
     *    Q: Could you have designed this without inheritance? What would be different?
     *    A: _________________
     *
     *
     * 3. POLYMORPHISM:
     *    Q: How does your controller use polymorphism?
     *    A: _________________
     *
     *    Q: What happens at runtime when you call a polymorphic method?
     *    A: _________________
     *
     *    Q: How would you add a 4th component type to your system?
     *    A: _________________
     *
     *
     * 4. EXTENSIBILITY:
     *    Q: If requirements change, which parts of your design are easy to modify?
     *    A: _________________
     *
     *    Q: Which parts would be hard to change?
     *    A: _________________
     *
     *    Q: How did OOP principles make your system more maintainable?
     *    A: _________________
     *
     *
     * 5. REAL-WORLD APPLICATION:
     *    Q: How would you apply these OOP concepts to a non-Mars project?
     *    A: _________________
     *
     *    Q: What real-world systems could benefit from polymorphic design?
     *    A: _________________
     */


    /**
     * Main method - Test your complete system
     */
    public static void main(String[] args) {
        System.out.println("[SOL 405] INTEGRATION CHALLENGE - [Your System Name]");
        System.out.println("================================================");
        System.out.println("System design: [Base Class Name]");
        System.out.println("Subclasses: [List your subclasses]");
        System.out.println();

        // TODO: Implement your testing code here
        // 1. Create controller instance
        // 2. Create component instances
        // 3. Add components to controller
        // 4. Test polymorphic commands
        // 5. Display results

        System.out.println("\n[SOL 410] MISSION STATUS: [Your system] operational and extensible");
        System.out.println("================================================");
        System.out.println("\nKEY LEARNINGS:");
        System.out.println("  1. [Your learning 1]");
        System.out.println("  2. [Your learning 2]");
        System.out.println("  3. [Your learning 3]");
        System.out.println("  4. [Your learning 4]");
        System.out.println("  5. [Your learning 5]");
        System.out.println("\nYOU HAVE MASTERED OBJECT-ORIENTED PROGRAMMING!");
        System.out.println("Ready for Lesson 10: Data Structures & Design Patterns!");
    }


    /**
     * IMPLEMENTATION GUIDANCE:
     * =======================
     *
     * Step-by-step approach:
     * ---------------------
     * 1. Complete ALL design specification comments FIRST (TODO 4.1-4.3, 4.6)
     * 2. Review Exercise02.java and Exercise03.java for patterns
     * 3. Implement base class (abstract, with common fields/methods)
     * 4. Implement first subclass completely and test it
     * 5. Implement remaining subclasses following the same pattern
     * 6. Implement controller class with polymorphic array
     * 7. Implement polymorphic command methods in controller
     * 8. Test on BlueJ object bench interactively
     * 9. Write main() method demonstrating system functionality
     * 10. Complete reflection questions (TODO 4.9)
     *
     * Common pitfalls to avoid:
     * ------------------------
     * - Forgetting to call super() in subclass constructors
     * - Not implementing all abstract methods in subclasses
     * - Making base class concrete instead of abstract
     * - Public fields instead of private/protected
     * - Forgetting @Override annotation
     * - Not validating inputs in setters
     * - Hard-coding types instead of using polymorphism
     *
     * Success criteria:
     * ----------------
     * ✓ Base class is abstract with at least one abstract method
     * ✓ All three subclasses extend base class correctly
     * ✓ All subclasses implement abstract methods
     * ✓ Controller uses polymorphic array (base class type)
     * ✓ Polymorphic commands work on diverse component types
     * ✓ Encapsulation enforced (private/protected fields)
     * ✓ System compiles without errors
     * ✓ Testing demonstrates polymorphic behavior
     * ✓ Reflection answers demonstrate understanding
     * ✓ Design is cohesive and extensible
     */
}
