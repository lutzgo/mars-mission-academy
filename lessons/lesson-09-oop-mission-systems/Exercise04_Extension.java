/**
 * Mars Mission Programming Academy
 * Lektion 9: Objektorientierte Programmierung (Aufbau von Missionssystemen)
 * Übung 4: Integration Challenge - Complete OOP System Design
 *
 * Missionsbeschreibung: Design Your Own Intelligent System Using All OOP Principles
 * Sol-Bereich: 405-410 (6 Sols, extendable zu 413 if needed)
 * Gerüst-Level: 10% bereitgestellt
 *
 * LERNZIELE:
 * - Design complete OOP system von requirements
 * - Anwendung encapsulation, inheritance, und polymorphism cohesively
 * - Make architectural decisions about class structure
 * - Erstellung polymorphic system controller
 * - Justify design choices und understand trade-offs
 * - Demonstrate mastery of all OOP-Konzepte von Exercises 1-3
 *
 * MISSIONSKONTEXT:
 * Mission Control needs another intelligent system zu support Mars operations.
 * You wird design und implement either a Life Support System oder Navigation System
 * using all OOP principles you've learned. Dies ist YOUR design - think through
 * der Klasse hierarchy, choose appropriate Felds und methods, und create a
 * cohesive, extensible system.
 *
 * DESIGN CHALLENGE:
 * ================
 * Anwendung everything you've learned:
 * - Klassen & Objekte: What objects exist in your system?
 * - Kapselung: What data needs protection? What's the public interface?
 * - Vererbung: What features sind shared? What's specialized?
 * - Polymorphismus: How kann your controller manage diverse components uniformly?
 *
 * SYSTEM OPTIONS:
 * ==============
 *
 * OPTION A: Life Support System
 * ------------------------------
 * Base Klasse: LifeSupportUnit
 * - Common Felds: unitID, powerLevel, operationalStatus, alertLevel
 * - Abstract method: performEmergencyProtocol()
 *
 * Unterklassees:
 * 1. OxygenGenerator
 *    - Felder: productionRate (L/min), purityLevel (%), tankCapacity
 *    - Methoden: generateOxygen(), adjustProductionRate(), checkPurity()
 *
 * 2. WaterRecycler
 *    - Felder: recoveryRate (%), filterCondition, waterQuality
 *    - Methoden: recycleWater(), replaceFilter(), testWaterQuality()
 *
 * 3. TemperatureRegulator
 *    - Felder: currentTemp, targetTemp, adjustmentMode (AUTO/MANUAL)
 *    - Methoden: regulate(), setTargetTemp(), switchMode()
 *
 * System Controller: LifeSupportControl
 * - Manages LifeSupportUnit[] array polymorphically
 * - Commands: activateAll(), statusCheckAll(), emergencyProtocolAll()
 *
 *
 * OPTION B: Navigation System
 * ----------------------------
 * Base Klasse: NavigationModule
 * - Common Felds: moduleID, accuracy, calibrationStatus, powerDraw
 * - Abstract method: performCalibration()
 *
 * Unterklassees:
 * 1. GPSModule
 *    - Felder: satelliteCount, signalStrength, coordinatePrecision
 *    - Methoden: acquirePosition(), updateSatellites(), getCoordinates()
 *
 * 2. CompassModule
 *    - Felder: heading, magneticDeviation, stability
 *    - Methoden: getHeading(), compensateMagnetic(), stabilize()
 *
 * 3. TerrainMapper
 *    - Felder: mappingResolution, scanRange, dataStorage
 *    - Methoden: scanTerrain(), processData(), exportMap()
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
 * System design: LifeSupportUnit Basisklasse
 * Unterklassees: OxygenGenerator, WaterRecycler, TemperatureRegulator
 *
 * [SOL 406] SYSTEM INITIALIZATION:
 * Erstelle life support components:
 *   + OxygenGenerator: Primary-O2 (LSU-001)
 *   + WaterRecycler: AquaRestore (LSU-002)
 *   + TemperatureRegulator: ClimateControl (LSU-003)
 *
 * [SOL 408] SYSTEM STATUS CHECK:
 * [Status reports showing polymorphic Verhalten...]
 *
 * [SOL 409] EMERGENCY PROTOCOL TEST:
 * Simulating pressure drop...
 *   → OxygenGenerator: Increasing production zu 150%
 *   → WaterRecycler: Entering conservation mode
 *   → TemperatureRegulator: Maintaining stable temperature
 * All systems responding correctly zu emergency
 *
 * [SOL 410] REFLECTION:
 * Design Decisions:
 *   - LifeSupportUnit Basisklasse ensures all components share monitoring interface
 *   - Encapsulation schützt critical life support parameters
 *   - Polymorphism allows SystemController zu manage diverse components uniformly
 *   - Each Unterklasse implements performEmergencyProtocol() differently
 *   - Easy zu extend: future components (CO2Scrubber) fit seamlessly into hierarchy
 */

public class Exercise04_Erweiterung {

    /**
     * TODO 4.1: Choose your system design
     * ==================================
     * Decision: I choose zu implement: [ LIFE SUPPORT SYSTEM / NAVIGATION SYSTEM ]
     *
     * Rationale: [Explain why you chose this system]
     *
     * Document your choice here before proceeding mit implementation.
     */


    /**
     * TODO 4.2: Design your Basisklasse
     * =================================
     *
     * DESIGN SPECIFICATION (Complete BEFORE coding):
     * ---------------------------------------------
     * Base Class Name: _________________
     *
     * Common Fields (all Unterklassees share):
     * 1. _________________  (type: _______, purpose: _________________)
     * 2. _________________  (type: _______, purpose: _________________)
     * 3. _________________  (type: _______, purpose: _________________)
     * 4. _________________  (type: _______, purpose: _________________)
     *
     * Abstract Methods (Unterklassees muss implement):
     * 1. _________________  (purpose: _________________)
     *
     * Concrete Methods (inherited by all Unterklassees):
     * 1. _________________  (purpose: _________________)
     * 2. _________________  (purpose: _________________)
     *
     * Access Modifiers:
     * - Fields sollte be: [ private / protected ] because _________________
     * - Methods sollte be: [ private / public / protected ] because _________________
     *
     * Why abstract class? _________________
     */

    // TODO 4.4: Implementierung your Basisklasse here
    // HINT: Review Exercise02.java MissionEquipment pattern
    // HINT: Review Exercise03.java abstract class und abstract methods


    /**
     * TODO 4.3: Design your three Unterklassees
     * ======================================
     *
     * SUBCLASS 1 DESIGN:
     * -----------------
     * Class Name: _________________
     * Purpose: _________________
     *
     * Specialized Felder:
     * 1. _________________  (type: _______, purpose: _________________)
     * 2. _________________  (type: _______, purpose: _________________)
     * 3. _________________  (type: _______, purpose: _________________)
     *
     * Specialized Methoden:
     * 1. _________________  (purpose: _________________)
     * 2. _________________  (purpose: _________________)
     *
     * Abstract Method Implementierung:
     * - How wird this Unterklasse implement the abstract method? _________________
     *
     *
     * SUBCLASS 2 DESIGN:
     * -----------------
     * Class Name: _________________
     * Purpose: _________________
     *
     * Specialized Felder:
     * 1. _________________  (type: _______, purpose: _________________)
     * 2. _________________  (type: _______, purpose: _________________)
     * 3. _________________  (type: _______, purpose: _________________)
     *
     * Specialized Methoden:
     * 1. _________________  (purpose: _________________)
     * 2. _________________  (purpose: _________________)
     *
     * Abstract Method Implementierung:
     * - How wird this Unterklasse implement the abstract method? _________________
     *
     *
     * SUBCLASS 3 DESIGN:
     * -----------------
     * Class Name: _________________
     * Purpose: _________________
     *
     * Specialized Felder:
     * 1. _________________  (type: _______, purpose: _________________)
     * 2. _________________  (type: _______, purpose: _________________)
     * 3. _________________  (type: _______, purpose: _________________)
     *
     * Specialized Methoden:
     * 1. _________________  (purpose: _________________)
     * 2. _________________  (purpose: _________________)
     *
     * Abstract Method Implementierung:
     * - How wird this Unterklasse implement the abstract method? _________________
     */

    // TODO 4.5: Implementierung your three Unterklassees here
    // HINT: Review Exercise02.java for inheritance patterns (extends, super)
    // HINT: Each Unterklasse needs constructor, specialized methods, abstract method implementation
    // HINT: Override displayStatus() oder equivalent zu show specialized information


    /**
     * TODO 4.6: Design your system controller
     * =======================================
     *
     * CONTROLLER DESIGN:
     * -----------------
     * Controller Class Name: _________________
     * Purpose: _________________
     *
     * Felder:
     * 1. _________________ [] components;  // Polymorphic array
     * 2. int componentCount;
     * 3. int capacity;
     *
     * Methoden:
     * 1. Constructor - _________________
     * 2. addComponent() - _________________
     * 3. removeComponent() - _________________
     * 4. Polymorphic Command 1: _________________ (does what? _________________)
     * 5. Polymorphic Command 2: _________________ (does what? _________________)
     * 6. Polymorphic Command 3: _________________ (does what? _________________)
     *
     * How does polymorphism help here? _________________
     */

    // TODO 4.7: Implementierung your system controller here
    // HINT: Review Exercise03.java MissionControl pattern
    // HINT: Verwendung Basisklasse type for array: BaseClass[] array
    // HINT: Polymorphic methods iterate through array und call methods auf Basisklasse references


    /**
     * TODO 4.8: BlueJ Object Bench Testing Instructions
     * =================================================
     *
     * TESTING WORKFLOW:
     * ----------------
     * 1. Compile all classes (Basisklasse, Unterklassees, controller)
     * 2. Erstellung controller Instanz:
     *    Rechtsklick [YourController] → new [YourController](10)
     * 3. Erstellung Unterklasse Instanzs:
     *    - new [Unterklasse1](...parameters...)
     *    - new [Unterklasse2](...parameters...)
     *    - new [Unterklasse3](...parameters...)
     * 4. Add components zu controller:
     *    - controller.addComponent(component1)
     *    - controller.addComponent(component2)
     *    - etc.
     * 5. Test polymorphic Befehls:
     *    - Rufe auf Befehl methods auf controller
     *    - Beobachte how each component responds differently
     * 6. Test edge cases:
     *    - Invalid parameters
     *    - Capacity limits
     *    - Emergency scenarios
     * 7. Inspect objects zu verify encapsulation
     *
     * TEST SCENARIOS TO TRY:
     * ---------------------
     * - Normal operation test
     * - Edge case test (zero values, max capacity)
     * - Emergency scenario test
     * - Adding/removing components dynamically
     * - Verify polymorphism (same Befehl, different Verhaltens)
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
     * TODO 4.9: Reflection auf your design
     * ===================================
     *
     * Answer these questions zu demonstrate your understanding:
     *
     * 1. ENCAPSULATION:
     *    Q: Why did you make your Felds private/protected?
     *    A: _________________
     *
     *    Q: How does encapsulation schützenyour system?
     *    A: _________________
     *
     *    Q: What would happen if Felds waren public?
     *    A: _________________
     *
     *
     * 2. INHERITANCE:
     *    Q: Why did you choose these common Felds für den Basisklasse?
     *    A: _________________
     *
     *    Q: How does inheritance reduce code duplication in your design?
     *    A: _________________
     *
     *    Q: Could you haben designed this without inheritance? What would sein different?
     *    A: _________________
     *
     *
     * 3. POLYMORPHISM:
     *    Q: How does your controller use polymorphism?
     *    A: _________________
     *
     *    Q: What happens bei runtime when you call a polymorphic method?
     *    A: _________________
     *
     *    Q: How would you add a 4th component type zu your system?
     *    A: _________________
     *
     *
     * 4. EXTENSIBILITY:
     *    Q: If requirements change, which parts of your design sind easy zu modify?
     *    A: _________________
     *
     *    Q: Which parts would sein hard zu change?
     *    A: _________________
     *
     *    Q: How did OOP principles make your system more maintainable?
     *    A: _________________
     *
     *
     * 5. REAL-WORLD APPLICATION:
     *    Q: How would you apply these OOP-Konzepte zu a non-Mars project?
     *    A: _________________
     *
     *    Q: What real-world systems could benefit von polymorphic design?
     *    A: _________________
     */


    /**
     * Hauptmethode - Test your complete system
     */
    public static void main(String[] args) {
        System.out.println("[SOL 405] INTEGRATION CHALLENGE - [Your System Name]");
        System.out.println("================================================");
        System.out.println("System design: [Base Class Name]");
        System.out.println("Unterklassees: [List your Unterklassees]");
        System.out.println();

        // TODO: Implementierung your testing code here
        // 1. Erstellung controller Instanz
        // 2. Erstellung component Instanzs
        // 3. Add components zu controller
        // 4. Test polymorphic Befehls
        // 5. Display results

        System.out.println("\n[SOL 410] MISSIONSSTATUS: [Your system] operational und erweiterbar");
        System.out.println("================================================");
        System.out.println("\nKEY LEARNINGS:");
        System.out.println("  1. [Your learning 1]");
        System.out.println("  2. [Your learning 2]");
        System.out.println("  3. [Your learning 3]");
        System.out.println("  4. [Your learning 4]");
        System.out.println("  5. [Your learning 5]");
        System.out.println("\nYOU HAVE MASTERED OBJECT-ORIENTED PROGRAMMING!");
        System.out.println("Ready for Lektion 10: Data Structures & Design Patterns!");
    }


    /**
     * IMPLEMENTATION GUIDANCE:
     * =======================
     *
     * Step-by-step approach:
     * ---------------------
     * 1. Complete ALL design specification comments FIRST (TODO 4.1-4.3, 4.6)
     * 2. Review Exercise02.java und Exercise03.java for patterns
     * 3. Implementierung Basisklasse (abstract, mit common Felds/methods)
     * 4. Implementierung first Unterklasse completely und test it
     * 5. Implementierung remaining Unterklassees following the same pattern
     * 6. Implementierung controller class mit polymorphic array
     * 7. Implementierung polymorphic Befehl methods in controller
     * 8. Test auf BlueJ object bench interactively
     * 9. Write main() method demonstrating system functionality
     * 10. Complete reflection questions (TODO 4.9)
     *
     * Common pitfalls zu avoid:
     * ------------------------
     * - Forgetting zu call super() in Unterklasse constructors
     * - Not implementing all abstract methods in Unterklassees
     * - Making Basisklasse concrete instead of abstract
     * - Public Felds instead of private/protected
     * - Forgetting @Override annotation
     * - Not validating inputs in setters
     * - Hard-coding types instead of using polymorphism
     *
     * Success criteria:
     * ----------------
     * ✓ Basisklasse ist abstract mit bei least one abstract method
     * ✓ All three Unterklassees extend Basisklasse correctly
     * ✓ All Unterklassees implement abstract methods
     * ✓ Controller uses polymorphic array (Basisklasse type)
     * ✓ Polymorphic Befehls work auf diverse component types
     * ✓ Encapsulation enforced (private/protected Felds)
     * ✓ System compiles without errors
     * ✓ Testing demonstriert polymorphic Verhalten
     * ✓ Reflection answers demonstrate understanding
     * ✓ Design ist cohesive und extensible
     */
}
