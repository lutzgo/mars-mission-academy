/**
 * Mars Mission Programming Academy
 * Lesson 10: Interfaces, Collections, Testing & Intro Design Patterns
 * Exercise 1 SOLUTION: Interfaces & Mission Protocols
 *
 * SOLUTION OVERVIEW:
 * This solution demonstrates complete interface implementation including:
 * - Interface definition with method signatures
 * - Multiple classes implementing same interface
 * - Polymorphic collections using interface references
 * - Polymorphic method invocation
 * - Interface vs abstract class comparison
 *
 * KEY LEARNING POINTS ADDRESSED:
 * 1. Interfaces define contracts (method signatures only)
 * 2. implements keyword declares contract fulfillment
 * 3. Interface references enable polymorphism
 * 4. Compiler enforces complete interface implementation
 * 5. Flexibility: new types added without changing control logic
 */

import java.util.ArrayList;
import java.util.List;

public class Exercise01_Solution {

    // ==================== INTERFACE DEFINITION (SOLUTION) ====================

    /**
     * SOLUTION: Complete IMissionUnit interface
     *
     * EXPLANATION:
     * - Interface declares method signatures (no implementation)
     * - public abstract implied for interface methods
     * - All implementing classes MUST provide these methods
     * - Provides contract: "Any IMissionUnit can execute missions and report"
     */
    public interface IMissionUnit {
        void executeMission();      // Execute assigned mission
        String sendReport();         // Report current status
        int getPriority();           // Mission priority level
    }

    // ==================== IMPLEMENTING CLASSES (SOLUTION) ====================

    /**
     * SOLUTION: Rover implementing IMissionUnit
     *
     * EXPLANATION:
     * - 'implements IMissionUnit' declares contract fulfillment
     * - Must implement ALL three methods from interface
     * - Can add rover-specific fields and methods
     * - Rover behavior differs from Orbiter, but both fulfill same contract
     */
    public static class Rover implements IMissionUnit {
        private String roverId;
        private String position;
        private int energyLevel;
        private String zone;

        public Rover(String id, String initialPosition, int energy, String zone) {
            this.roverId = id;
            this.position = initialPosition;
            this.energyLevel = energy;
            this.zone = zone;
        }

        /**
         * SOLUTION: Rover-specific mission execution
         *
         * EXPLANATION:
         * - @Override annotation indicates method implements interface
         * - Implementation is rover-specific (move and scan)
         * - Different implementations = polymorphic behavior
         */
        @Override
        public void executeMission() {
            System.out.println("Executing mission for " + roverId + " (Rover)...");
            System.out.println("  → Moving to waypoint: " + zone);
            System.out.println("  → Terrain scan initiated");
            energyLevel -= 15;
            System.out.println("  → Energy consumed: 15%");
        }

        @Override
        public String sendReport() {
            return roverId + ": [Position: " + position + " | Energy: " + energyLevel + "% | Status: ACTIVE]";
        }

        @Override
        public int getPriority() {
            return 5; // Medium priority
        }

        public String getRoverId() { return roverId; }
        public int getEnergyLevel() { return energyLevel; }
    }

    /**
     * SOLUTION: Orbiter implementing IMissionUnit
     *
     * EXPLANATION:
     * - Same interface, different implementation
     * - Orbiter behavior differs from Rover
     * - Mission Control can treat both uniformly via interface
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

        @Override
        public void executeMission() {
            System.out.println("Executing mission for " + orbiterId + " (Orbiter)...");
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
            return 7; // High priority
        }

        public String getOrbiterId() { return orbiterId; }
    }

    /**
     * SOLUTION: BaseStation implementing IMissionUnit
     */
    public static class BaseStation implements IMissionUnit {
        private String stationId;
        private String relayStatus;
        private int temperature;

        public BaseStation(String id) {
            this.stationId = id;
            this.relayStatus = "Online";
            this.temperature = -63;
        }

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
            return 8; // Critical infrastructure
        }

        public String getStationId() { return stationId; }
    }

    // ==================== POLYMORPHIC OPERATIONS (SOLUTION) ====================

    /**
     * SOLUTION: Complete interface protocol demonstration
     *
     * EXPLANATION:
     * - List<IMissionUnit> holds diverse types (polymorphic collection)
     * - Mission Control doesn't need instanceof checks
     * - Iterating through interface references invokes specific implementations
     * - This is the POWER of interfaces: unified handling of diverse types
     */
    public static void demonstrateInterfaceProtocols() {
        System.out.println("[SOL 411] MISSION CONTROL - Interface Protocols");
        System.out.println("================================================\n");

        System.out.println("[SOL 413] Defining IMissionUnit interface:");
        System.out.println("  - executeMission() : void");
        System.out.println("  - sendReport() : String");
        System.out.println("  - getPriority() : int\n");

        System.out.println("[SOL 415] Creating mission units implementing IMissionUnit:");

        // POLYMORPHIC COLLECTION: List of interface type
        List<IMissionUnit> missionUnits = new ArrayList<>();

        // Add diverse types - all fulfill IMissionUnit contract
        Rover spirit = new Rover("ROV-001", "Base Camp", 100, "Zone Delta");
        System.out.println("  + Rover: Spirit (ROV-001)");
        missionUnits.add(spirit);

        Orbiter recon = new Orbiter("ORB-002", 400);
        System.out.println("  + Orbiter: MarsRecon (ORB-002)");
        missionUnits.add(recon);

        BaseStation alpha = new BaseStation("BASE-003");
        System.out.println("  + BaseStation: AlphaCamp (BASE-003)");
        missionUnits.add(alpha);

        // POLYMORPHIC METHOD INVOCATION
        System.out.println("\n[SOL 420] COMMAND: Execute All Missions (Polymorphic)");
        System.out.println("================================================");
        for (IMissionUnit unit : missionUnits) {
            unit.executeMission(); // Invokes specific implementation
            System.out.println();
        }

        // Collect status reports
        System.out.println("[SOL 425] MISSION REPORTS:");
        for (IMissionUnit unit : missionUnits) {
            System.out.println(unit.sendReport());
        }

        // Display benefits
        System.out.println("\n[SOL 430] INTERFACE BENEFITS DEMONSTRATED:");
        System.out.println("  ✓ Mission Control doesn't know specific unit types");
        System.out.println("  ✓ Interface references enable polymorphic collections");
        System.out.println("  ✓ New unit types can be added without changing control logic");
        System.out.println("  ✓ Contract enforcement: all units guaranteed to have executeMission()");
    }

    // ==================== COMPREHENSIVE TESTS (SOLUTION) ====================

    public static void testInterfaceImplementation() {
        System.out.println("\n\n[TEST 1] Interface Implementation Test:");
        System.out.println("================================================");

        Rover rover = new Rover("TEST-ROV", "Test Site", 100, "Zone Alpha");
        Orbiter orbiter = new Orbiter("TEST-ORB", 400);
        BaseStation station = new BaseStation("TEST-BASE");

        boolean roverImplements = rover instanceof IMissionUnit;
        boolean orbiterImplements = orbiter instanceof IMissionUnit;
        boolean stationImplements = station instanceof IMissionUnit;

        System.out.println("Rover implements IMissionUnit: " + roverImplements);
        System.out.println("Orbiter implements IMissionUnit: " + orbiterImplements);
        System.out.println("BaseStation implements IMissionUnit: " + stationImplements);

        if (roverImplements && orbiterImplements && stationImplements) {
            System.out.println("✓ All classes correctly implement IMissionUnit");
        }
    }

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

    public static void testInterfaceMethodInvocation() {
        System.out.println("\n\n[TEST 3] Interface Method Invocation Test:");
        System.out.println("================================================");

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

    // ==================== MAIN METHOD ====================

    public static void main(String[] args) {
        demonstrateInterfaceProtocols();
        testInterfaceImplementation();
        testPolymorphicCollection();
        testInterfaceMethodInvocation();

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
