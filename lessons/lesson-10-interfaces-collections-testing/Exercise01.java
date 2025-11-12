/**
 * Mars Mission Programming Academy
 * Lesson 10: Interfaces, Collections, Testing & Intro Design Patterns
 * Exercise 1: Interfaces & Mission Protocols
 *
 * Mission Brief: Define Common Protocols for Diverse Mission Units
 * Sol Range: 411-435 (25 Sols)
 * Scaffolding Level: 60% provided
 *
 * LEARNING OBJECTIVES:
 * - Define Java interfaces with method signatures
 * - Implement interfaces using the 'implements' keyword
 * - Create polymorphic collections using interface references (List<IMissionUnit>)
 * - Invoke methods through interface references (polymorphic method calls)
 * - Understand the difference between interfaces and abstract classes
 * - Recognize when to use interfaces for contract-based design
 *
 * MISSION CONTEXT:
 * Your Mars mission has grown complex. Multiple types of units—rovers, orbiters,
 * and base stations—all need to execute missions and report status. Rather than
 * treating each type separately, you'll define a common protocol (interface) that
 * all mission units speak. This creates flexible, extensible systems where new
 * unit types can be added without rewriting mission control logic.
 *
 * KEY CONCEPTS:
 * - Interface: A contract defining method signatures without implementation
 * - implements: Keyword indicating a class fulfills an interface contract
 * - Polymorphism: Interface references can hold any implementing type
 * - Contract enforcement: Compiler ensures all interface methods are implemented
 * - Flexibility: New types can be added by implementing the interface
 *
 * EXPECTED OUTPUT:
 * [SOL 411] MISSION CONTROL - Interface Protocols
 * ================================================
 *
 * [SOL 413] Defining IMissionUnit interface:
 *   - executeMission() : void
 *   - sendReport() : String
 *   - getPriority() : int
 *
 * [SOL 415] Creating mission units implementing IMissionUnit:
 *   + Rover: Spirit (ROV-001)
 *   + Orbiter: MarsRecon (ORB-002)
 *   + BaseStation: AlphaCamp (BASE-003)
 *
 * [SOL 420] COMMAND: Execute All Missions (Polymorphic)
 * ================================================
 * Executing mission for ROV-001 (Rover)...
 *   → Moving to waypoint: Zone Delta
 *   → Terrain scan initiated
 *   → Energy consumed: 15%
 *
 * Executing mission for ORB-002 (Orbiter)...
 *   → Orbit adjusted: +2km altitude
 *   → High-res imagery captured
 *   → Data transmitted to base
 *
 * Executing mission for BASE-003 (BaseStation)...
 *   → Communications relay active
 *   → Weather monitoring operational
 *   → Resource inventory updated
 *
 * [SOL 425] MISSION REPORTS:
 * ROV-001: [Position: Zone Delta | Energy: 85% | Status: ACTIVE]
 * ORB-002: [Altitude: 402km | Imaging: Online | Status: ACTIVE]
 * BASE-003: [Relay: Online | Weather: -63°C | Status: ACTIVE]
 *
 * [SOL 430] INTERFACE BENEFITS DEMONSTRATED:
 *   ✓ Mission Control doesn't know specific unit types
 *   ✓ Interface references enable polymorphic collections
 *   ✓ New unit types can be added without changing control logic
 *   ✓ Contract enforcement: all units guaranteed to have executeMission()
 *
 * ================================================
 * [SOL 435] MISSION STATUS: Interface protocols established
 */

import java.util.ArrayList;
import java.util.List;

public class Exercise01 {

    // ==================== INTERFACE DEFINITION ====================

    /**
     * TODO 1.1: Define IMissionUnit interface
     *
     * An interface is a CONTRACT that defines method signatures without implementation.
     * Any class that implements this interface MUST provide implementations for all methods.
     *
     * INTERFACE vs ABSTRACT CLASS:
     * - Interface: Pure contract, no fields (except constants), no implementation
     * - Abstract Class: Can have fields, partial implementation, and constructors
     * - Use Interface: When you need to define "what" something can do (capability)
     * - Use Abstract Class: When you need shared behavior and state
     *
     * SCAFFOLDING (60%): Interface skeleton provided below
     */
    public interface IMissionUnit {

        /**
         * Execute the mission assigned to this unit
         * Each unit type implements this differently
         */
        void executeMission();

        /**
         * Send a status report with current unit state
         * @return Status report string
         */
        String sendReport();

        /**
         * Get the mission priority level for this unit
         * Higher numbers = higher priority
         * @return Priority level (1-10)
         */
        int getPriority();
    }


    // ==================== IMPLEMENTING CLASSES ====================

    /**
     * TODO 1.2: Create Rover class implementing IMissionUnit
     *
     * The Rover class fulfills the IMissionUnit contract by implementing all three methods.
     * Use the 'implements' keyword to declare contract fulfillment.
     *
     * SCAFFOLDING (60%): Class structure and fields provided
     */
    public static class Rover implements IMissionUnit {

        // Rover-specific fields
        private String roverId;
        private String position;
        private int energyLevel;
        private String zone;

        /**
         * Constructor to initialize Rover
         */
        public Rover(String id, String initialPosition, int energy, String zone) {
            this.roverId = id;
            this.position = initialPosition;
            this.energyLevel = energy;
            this.zone = zone;
        }

        /**
         * TODO 1.3: Implement executeMission() in Rover
         *
         * Rovers execute missions by moving to waypoints and scanning terrain.
         * This implementation is specific to rovers.
         *
         * SCAFFOLDING (60%): Method signature provided, implement the body
         */
        @Override
        public void executeMission() {
            System.out.println("Executing mission for " + roverId + " (Rover)...");
            System.out.println("  → Moving to waypoint: " + zone);
            System.out.println("  → Terrain scan initiated");

            // Simulate energy consumption
            energyLevel -= 15;
            System.out.println("  → Energy consumed: 15%");
        }

        /**
         * TODO 1.4: Implement sendReport() in Rover
         *
         * Return a status string with rover position, energy, and operational status.
         * Format: "[Position: X | Energy: Y% | Status: Z]"
         *
         * SCAFFOLDING (60%): Method signature and format hint provided
         */
        @Override
        public String sendReport() {
            return roverId + ": [Position: " + position + " | Energy: " + energyLevel + "% | Status: ACTIVE]";
        }

        /**
         * TODO 1.4 (continued): Implement getPriority() in Rover
         *
         * Rovers have medium priority (5)
         */
        @Override
        public int getPriority() {
            return 5; // Medium priority
        }

        // Getters for testing
        public String getRoverId() { return roverId; }
        public int getEnergyLevel() { return energyLevel; }
    }


    /**
     * TODO 1.5: Create Orbiter class implementing IMissionUnit
     *
     * Orbiters are satellites that adjust orbit and capture imagery.
     * They implement the same interface but with different behavior.
     *
     * SCAFFOLDING (60%): Follow the Rover pattern above
     */
    public static class Orbiter implements IMissionUnit {

        private String orbiterId;
        private int altitude;
        private String imagingStatus;

        public Orbiter(String id, int altitude) {
            this.orbiterId = id;
            this.altitude = altitude;
            this.imagingStatus = "Online";
        }

        /**
         * TODO 1.6: Implement executeMission() in Orbiter
         *
         * Orbiters adjust orbit altitude and capture high-resolution imagery.
         */
        @Override
        public void executeMission() {
            System.out.println("Executing mission for " + orbiterId + " (Orbiter)...");

            // Adjust orbit
            altitude += 2;
            System.out.println("  → Orbit adjusted: +2km altitude");
            System.out.println("  → High-res imagery captured");
            System.out.println("  → Data transmitted to base");
        }

        @Override
        public String sendReport() {
            return orbiterId + ": [Altitude: " + altitude + "km | Imaging: " + imagingStatus + " | Status: ACTIVE]";
        }

        @Override
        public int getPriority() {
            return 7; // High priority for orbital assets
        }

        public String getOrbiterId() { return orbiterId; }
    }


    /**
     * TODO 1.7: Create BaseStation class implementing IMissionUnit
     *
     * Base stations manage communications relay and weather monitoring.
     *
     * SCAFFOLDING (60%): Follow established implementation pattern
     */
    public static class BaseStation implements IMissionUnit {

        private String stationId;
        private String relayStatus;
        private int temperature;

        public BaseStation(String id) {
            this.stationId = id;
            this.relayStatus = "Online";
            this.temperature = -63; // Mars surface temperature
        }

        /**
         * TODO 1.7 (continued): Implement all interface methods for BaseStation
         */
        @Override
        public void executeMission() {
            System.out.println("Executing mission for " + stationId + " (BaseStation)...");
            System.out.println("  → Communications relay active");
            System.out.println("  → Weather monitoring operational");
            System.out.println("  → Resource inventory updated");
        }

        @Override
        public String sendReport() {
            return stationId + ": [Relay: " + relayStatus + " | Weather: " + temperature + "°C | Status: ACTIVE]";
        }

        @Override
        public int getPriority() {
            return 8; // Critical infrastructure, highest priority
        }

        public String getStationId() { return stationId; }
    }


    // ==================== MISSION CONTROL - POLYMORPHIC OPERATIONS ====================

    /**
     * TODO 1.8: Create List<IMissionUnit> and add diverse units
     *
     * This demonstrates POLYMORPHIC COLLECTIONS:
     * - List<IMissionUnit> can hold ANY object implementing IMissionUnit
     * - Rover, Orbiter, BaseStation are all valid elements
     * - Mission Control doesn't need to know specific types
     *
     * SCAFFOLDING (60%): Import statements and list initialization shown
     */
    public static void demonstrateInterfaceProtocols() {
        System.out.println("[SOL 411] MISSION CONTROL - Interface Protocols");
        System.out.println("================================================\n");

        System.out.println("[SOL 413] Defining IMissionUnit interface:");
        System.out.println("  - executeMission() : void");
        System.out.println("  - sendReport() : String");
        System.out.println("  - getPriority() : int\n");

        System.out.println("[SOL 415] Creating mission units implementing IMissionUnit:");

        // Create polymorphic collection: List<INTERFACE_TYPE>
        List<IMissionUnit> missionUnits = new ArrayList<>();

        // Add diverse unit types - all implement IMissionUnit
        Rover spirit = new Rover("ROV-001", "Base Camp", 100, "Zone Delta");
        System.out.println("  + Rover: Spirit (ROV-001)");
        missionUnits.add(spirit);

        Orbiter recon = new Orbiter("ORB-002", 400);
        System.out.println("  + Orbiter: MarsRecon (ORB-002)");
        missionUnits.add(recon);

        BaseStation alpha = new BaseStation("BASE-003");
        System.out.println("  + BaseStation: AlphaCamp (BASE-003)");
        missionUnits.add(alpha);

        /**
         * TODO 1.9: Iterate and invoke executeMission() polymorphically
         *
         * The for-each loop iterates over interface references.
         * Each call to executeMission() invokes the SPECIFIC implementation
         * for that object's type (Rover, Orbiter, or BaseStation).
         *
         * This is POLYMORPHISM through interface contracts!
         *
         * SCAFFOLDING (60%): Loop structure provided
         */
        System.out.println("\n[SOL 420] COMMAND: Execute All Missions (Polymorphic)");
        System.out.println("================================================");

        for (IMissionUnit unit : missionUnits) {
            unit.executeMission(); // Polymorphic method invocation
            System.out.println();
        }

        // Collect and display status reports
        System.out.println("[SOL 425] MISSION REPORTS:");
        for (IMissionUnit unit : missionUnits) {
            System.out.println(unit.sendReport());
        }

        // Display interface benefits
        System.out.println("\n[SOL 430] INTERFACE BENEFITS DEMONSTRATED:");
        System.out.println("  ✓ Mission Control doesn't know specific unit types");
        System.out.println("  ✓ Interface references enable polymorphic collections");
        System.out.println("  ✓ New unit types can be added without changing control logic");
        System.out.println("  ✓ Contract enforcement: all units guaranteed to have executeMission()");
    }


    // ==================== TESTING METHODS ====================

    /**
     * Test 1: Verify interface implementation
     */
    public static void testInterfaceImplementation() {
        System.out.println("\n\n[TEST 1] Interface Implementation Test:");
        System.out.println("================================================");

        // Create instances
        Rover rover = new Rover("TEST-ROV", "Test Site", 100, "Zone Alpha");
        Orbiter orbiter = new Orbiter("TEST-ORB", 400);
        BaseStation station = new BaseStation("TEST-BASE");

        // Verify instanceof checks
        boolean roverImplements = rover instanceof IMissionUnit;
        boolean orbiterImplements = orbiter instanceof IMissionUnit;
        boolean stationImplements = station instanceof IMissionUnit;

        System.out.println("Rover implements IMissionUnit: " + roverImplements);
        System.out.println("Orbiter implements IMissionUnit: " + orbiterImplements);
        System.out.println("BaseStation implements IMissionUnit: " + stationImplements);

        if (roverImplements && orbiterImplements && stationImplements) {
            System.out.println("✓ All classes correctly implement IMissionUnit");
        } else {
            System.out.println("✗ Implementation error detected");
        }
    }

    /**
     * Test 2: Verify polymorphic collections
     */
    public static void testPolymorphicCollection() {
        System.out.println("\n\n[TEST 2] Polymorphic Collection Test:");
        System.out.println("================================================");

        List<IMissionUnit> units = new ArrayList<>();
        units.add(new Rover("R1", "Base", 100, "Zone A"));
        units.add(new Orbiter("O1", 400));
        units.add(new BaseStation("B1"));

        System.out.println("Created List<IMissionUnit> with 3 diverse types");
        System.out.println("Collection size: " + units.size());

        System.out.println("\nInvoking interface methods through interface references:");
        for (IMissionUnit unit : units) {
            System.out.println("  - " + unit.sendReport());
        }

        System.out.println("✓ Polymorphic collection works correctly");
    }

    /**
     * Test 3: Verify method invocation through interface
     */
    public static void testInterfaceMethodInvocation() {
        System.out.println("\n\n[TEST 3] Interface Method Invocation Test:");
        System.out.println("================================================");

        // Create object but store in interface reference
        IMissionUnit unit = new Rover("TEST", "Base", 100, "Zone");

        System.out.println("Created Rover, stored in IMissionUnit reference");
        System.out.println("Invoking methods through interface reference:");

        unit.executeMission();
        String report = unit.sendReport();
        int priority = unit.getPriority();

        System.out.println("Report: " + report);
        System.out.println("Priority: " + priority);
        System.out.println("✓ Interface method invocation successful");
    }


    /**
     * TODO 1.10: BlueJ Object Bench Testing Instructions
     *
     * BLUEJ INTERFACE TESTING WORKFLOW:
     * ===================================
     * 1. Compile this class (Click "Compile" button)
     * 2. Observe class diagram showing implementation arrows:
     *    - Rover → IMissionUnit (implements)
     *    - Orbiter → IMissionUnit (implements)
     *    - BaseStation → IMissionUnit (implements)
     *
     * 3. Create instances on object bench:
     *    Right-click Exercise01 → new Rover("ROV-001", "Base", 100, "Zone A")
     *    Right-click Exercise01 → new Orbiter("ORB-001", 400)
     *    Right-click Exercise01 → new BaseStation("BASE-001")
     *
     * 4. Test polymorphic behavior:
     *    - Right-click each object → Inspect
     *    - Invoke executeMission() on each
     *    - Invoke sendReport() on each
     *    - Compare behavior differences
     *
     * 5. Test interface references (advanced):
     *    - Create List<IMissionUnit> (you'll need a test method)
     *    - Add diverse types to list
     *    - Iterate and invoke interface methods
     *
     * EXPERIMENT:
     * - Try to instantiate IMissionUnit directly (you can't!)
     * - Create a new class implementing IMissionUnit
     * - Add it to the polymorphic collection
     * - Observe how Mission Control doesn't need to change
     */


    /**
     * Main method - Run all demonstrations and tests
     */
    public static void main(String[] args) {
        // Main demonstration
        demonstrateInterfaceProtocols();

        // Automated tests
        testInterfaceImplementation();
        testPolymorphicCollection();
        testInterfaceMethodInvocation();

        // Final mission status
        System.out.println("\n\n================================================");
        System.out.println("[SOL 435] MISSION STATUS: Interface protocols established");
        System.out.println("================================================");
        System.out.println("\nKEY LEARNINGS:");
        System.out.println("  1. Interfaces define contracts (method signatures)");
        System.out.println("  2. Classes fulfill contracts with 'implements' keyword");
        System.out.println("  3. Interface references enable polymorphic collections");
        System.out.println("  4. Polymorphism: same method call, different behavior");
        System.out.println("  5. Flexibility: new types added without changing control logic");
        System.out.println("  6. Contract enforcement: compiler ensures all methods implemented");
        System.out.println("\nINTERFACE vs ABSTRACT CLASS:");
        System.out.println("  - Interface: Pure contract, defines 'what' (capabilities)");
        System.out.println("  - Abstract Class: Partial implementation, defines 'what' and 'how'");
        System.out.println("  - Use Interface: For flexible, multi-type protocols");
        System.out.println("  - Use Abstract: For shared behavior in class hierarchies");
        System.out.println("\nREADY FOR EXERCISE 2: Collections & Lookup!");
    }
}
