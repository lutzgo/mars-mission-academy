/**
 * Mars Mission Programming Academy
 * Lektion 10: Schnittstellen, Sammlungen, Testen & Einführung in Entwurfsmuster
 * Übung 1: Interfaces & Mission Protocols
 *
 * Missionsbeschreibung: Definiere Common Protocols for Diverse Mission Units
 * Sol-Bereich: 411-435 (25 Sols)
 * Gerüst-Level: 60% bereitgestellt
 *
 * LERNZIELE:
 * - Definiere Java interfaces mit method signatures
 * - Implementierung interfaces using the 'implements' keyword
 * - Erstellung polymorphic collections using interface references (List<IMissionUnit>)
 * - Rufe auf methods through interface references (polymorphic method calls)
 * - Understand the difference between interfaces und abstract classes
 * - Recognize when zu use interfaces for contract-based design
 *
 * MISSIONSKONTEXT:
 * Your Mars mission hat grown complex. Multiple types of units—rovers, orbiters,
 * und base stations—all need zu execute missions und report status. Rather than
 * treating each type separately, you'll define a common protocol (interface) that
 * all mission units speak. This creates flexible, extensible systems where new
 * unit types kann sein added without rewriting mission control logic.
 *
 * SCHLÜSSELKONZEPTE:
 * - Schnittstelle: A contract defining method signatures without implementation
 * - implements: Keyword indicating a class fulfills an interface contract
 * - Polymorphismus: Interface references kann hold any implementing type
 * - Contract enforcement: Compiler ensures all interface methods sind implemented
 * - Flexibility: New types kann sein added by implementing the interface
 *
 * ERWARTETE AUSGABE:
 * [SOL 411] MISSION CONTROL - Interface Protocols
 * ================================================
 *
 * [SOL 413] Defining IMissionUnit interface:
 *   - executeMission() : void
 *   - sendReport() : String
 *   - getPriority() : int
 *
 * [SOL 415] Erstelle mission units implementing IMissionUnit:
 *   + Rover: Spirit (ROV-001)
 *   + Orbiter: MarsRecon (ORB-002)
 *   + BaseStation: AlphaCamp (BASE-003)
 *
 * [SOL 420] COMMAND: Execute All Missions (Polymorphic)
 * ================================================
 * Führe aus mission for ROV-001 (Rover)...
 *   → Bewege zu waypoint: Zone Delta
 *   → Terrain scan initiated
 *   → Energy consumed: 15%
 *
 * Führe aus mission for ORB-002 (Orbiter)...
 *   → Orbit adjusted: +2km altitude
 *   → High-res imagery captured
 *   → Data transmitted zu base
 *
 * Führe aus mission for BASE-003 (BaseStation)...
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
 *   ✓ New unit types kann sein added without changing control logic
 *   ✓ Contract enforcement: all units guaranteed zu haben executeMission()
 *
 * ================================================
 * [SOL 435] MISSIONSSTATUS: Interface protocols established
 */

import java.util.ArrayList;
import java.util.List;

public class Exercise01 {

    // ==================== INTERFACE DEFINITION ====================

    /**
     * TODO 1.1: Definiere IMissionUnit interface
     *
     * An interface ist a CONTRACT that defines method signatures without implementation.
     * Any class that implements this interface MUST provide implementations for all methods.
     *
     * INTERFACE vs ABSTRACT CLASS:
     * - Schnittstelle: Pure contract, no Felds (except constants), no implementation
     * - Abstract Klasse: Can haben Felds, partial implementation, und constructors
     * - Verwendung Schnittstelle: When you need zu define "what" something kann do (capability)
     * - Verwendung Abstract Klasse: When you need shared Verhalten und state
     *
     * SCAFFOLDING (60%): Interface skeleton bereitgestellt below
     */
    public interface IMissionUnit {

        /**
         * Execute the mission assigned zu this unit
         * Each unit type implements this differently
         */
        void executeMission();

        /**
         * Send a status report mit current unit state
         * @return Status report string
         */
        String sendReport();

        /**
         * Get the mission priority level für diesen unit
         * Higher numbers = higher priority
         * @return Priority level (1-10)
         */
        int getPriority();
    }


    // ==================== IMPLEMENTING CLASSES ====================

    /**
     * TODO 1.2: Erstellung Rover-Klasse implementing IMissionUnit
     *
     * The Rover-Klasse fulfills the IMissionUnit contract by implementing all three methods.
     * Verwendung the 'implements' keyword zu declare contract fulfillment.
     *
     * SCAFFOLDING (60%): Class structure und Felds bereitgestellt
     */
    public static class Rover implements IMissionUnit {

        // Rover-specific Felds
        private String roverId;
        private String position;
        private int energyLevel;
        private String zone;

        /**
         * Constructor zu initialize Rover
         */
        public Rover(String id, String initialPosition, int energy, String zone) {
            this.roverId = id;
            this.position = initialPosition;
            this.energyLevel = energy;
            this.zone = zone;
        }

        /**
         * TODO 1.3: Implementierung executeMission() in Rover
         *
         * Rovers execute missions by moving zu waypoints und scanning terrain.
         * This implementation ist specific zu Rovers.
         *
         * SCAFFOLDING (60%): Method signature bereitgestellt, implement the body
         */
        @Override
        public void executeMission() {
            System.out.println("Führe aus mission for " + roverId + " (Rover)...");
            System.out.println("  → Bewege zu waypoint: " + zone);
            System.out.println("  → Terrain scan initiated");

            // Simulate energy consumption
            energyLevel -= 15;
            System.out.println("  → Energy consumed: 15%");
        }

        /**
         * TODO 1.4: Implementierung sendReport() in Rover
         *
         * Return a status string mit Rover position, energy, und operational status.
         * Format: "[Position: X | Energy: Y% | Status: Z]"
         *
         * SCAFFOLDING (60%): Method signature und format hint bereitgestellt
         */
        @Override
        public String sendReport() {
            return roverId + ": [Position: " + position + " | Energy: " + energyLevel + "% | Status: ACTIVE]";
        }

        /**
         * TODO 1.4 (continued): Implementierung getPriority() in Rover
         *
         * Rovers haben medium priority (5)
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
     * TODO 1.5: Erstellung Orbiter class implementing IMissionUnit
     *
     * Orbiters sind satellites that adjust orbit und capture imagery.
     * They implement the same interface but mit different Verhalten.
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
         * TODO 1.6: Implementierung executeMission() in Orbiter
         *
         * Orbiters adjust orbit altitude und capture high-resolution imagery.
         */
        @Override
        public void executeMission() {
            System.out.println("Führe aus mission for " + orbiterId + " (Orbiter)...");

            // Adjust orbit
            altitude += 2;
            System.out.println("  → Orbit adjusted: +2km altitude");
            System.out.println("  → High-res imagery captured");
            System.out.println("  → Data transmitted zu base");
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
     * TODO 1.7: Erstellung BaseStation class implementing IMissionUnit
     *
     * Base stations manage communications relay und weather monitoring.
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
         * TODO 1.7 (continued): Implementierung all interface methods for BaseStation
         */
        @Override
        public void executeMission() {
            System.out.println("Führe aus mission for " + stationId + " (BaseStation)...");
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
     * TODO 1.8: Erstellung List<IMissionUnit> und add diverse units
     *
     * This demonstriert POLYMORPHIC COLLECTIONS:
     * - List<IMissionUnit> kann hold ANY object implementing IMissionUnit
     * - Rover, Orbiter, BaseStation sind all valid elements
     * - Mission Control doesn't need zu know specific types
     *
     * SCAFFOLDING (60%): Import statements und list initialization shown
     */
    public static void demonstrateInterfaceProtocols() {
        System.out.println("[SOL 411] MISSION CONTROL - Interface Protocols");
        System.out.println("================================================\n");

        System.out.println("[SOL 413] Defining IMissionUnit interface:");
        System.out.println("  - executeMission() : void");
        System.out.println("  - sendReport() : String");
        System.out.println("  - getPriority() : int\n");

        System.out.println("[SOL 415] Erstelle mission units implementing IMissionUnit:");

        // Erstellung polymorphic collection: List<INTERFACE_TYPE>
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
         * TODO 1.9: Iterate und invoke executeMission() polymorphically
         *
         * The for-each loop iterates over interface references.
         * Each call zu executeMission() invokes the SPECIFIC implementation
         * for that object's type (Rover, Orbiter, oder BaseStation).
         *
         * Dies ist POLYMORPHISM through interface contracts!
         *
         * SCAFFOLDING (60%): Loop structure bereitgestellt
         */
        System.out.println("\n[SOL 420] COMMAND: Execute All Missions (Polymorphic)");
        System.out.println("================================================");

        for (IMissionUnit unit : missionUnits) {
            unit.executeMission(); // Polymorphic method invocation
            System.out.println();
        }

        // Collect und display status reports
        System.out.println("[SOL 425] MISSION REPORTS:");
        for (IMissionUnit unit : missionUnits) {
            System.out.println(unit.sendReport());
        }

        // Display interface benefits
        System.out.println("\n[SOL 430] INTERFACE BENEFITS DEMONSTRATED:");
        System.out.println("  ✓ Mission Control doesn't know specific unit types");
        System.out.println("  ✓ Interface references enable polymorphic collections");
        System.out.println("  ✓ New unit types kann sein added without changing control logic");
        System.out.println("  ✓ Contract enforcement: all units guaranteed zu haben executeMission()");
    }


    // ==================== TESTING METHODS ====================

    /**
     * Test 1: Verify interface implementation
     */
    public static void testInterfaceImplementation() {
        System.out.println("\n\n[TEST 1] Interface Implementierung Test:");
        System.out.println("================================================");

        // Erstellung Instanzs
        Rover rover = new Rover("TEST-ROV", "Test Site", 100, "Zone Alpha");
        Orbiter orbiter = new Orbiter("TEST-ORB", 400);
        BaseStation station = new BaseStation("TEST-BASE");

        // Verify Instanzof checks
        boolean roverImplements = rover instanceof IMissionUnit;
        boolean orbiterImplements = orbiter instanceof IMissionUnit;
        boolean stationImplements = station instanceof IMissionUnit;

        System.out.println("Rover implements IMissionUnit: " + roverImplements);
        System.out.println("Orbiter implements IMissionUnit: " + orbiterImplements);
        System.out.println("BaseStation implements IMissionUnit: " + stationImplements);

        if (roverImplements && orbiterImplements && stationImplements) {
            System.out.println("✓ All classes correctly implement IMissionUnit");
        } else {
            System.out.println("✗ Implementierung error detected");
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

        System.out.println("Created List<IMissionUnit> mit 3 diverse types");
        System.out.println("Collection size: " + units.size());

        System.out.println("\nInvoking interface methods through interface references:");
        for (IMissionUnit unit : units) {
            System.out.println("  - " + unit.sendReport());
        }

        System.out.println("✓ Polymorphic collection funktioniert korrekt");
    }

    /**
     * Test 3: Verify method invocation through interface
     */
    public static void testInterfaceMethodInvocation() {
        System.out.println("\n\n[TEST 3] Interface Method Invocation Test:");
        System.out.println("================================================");

        // Erstellung object but store in interface reference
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
     * 1. Kompiliere diese Klasse (Klicke "Compile" button)
     * 2. Beobachte class diagram showing implementation arrows:
     *    - Rover → IMissionUnit (implements)
     *    - Orbiter → IMissionUnit (implements)
     *    - BaseStation → IMissionUnit (implements)
     *
     * 3. Erstellung Instanzs auf object bench:
     *    Rechtsklick Exercise01 → new Rover("ROV-001", "Base", 100, "Zone A")
     *    Rechtsklick Exercise01 → new Orbiter("ORB-001", 400)
     *    Rechtsklick Exercise01 → new BaseStation("BASE-001")
     *
     * 4. Test polymorphic Verhalten:
     *    - Rechtsklick each object → Inspect
     *    - Rufe auf executeMission() auf each
     *    - Rufe auf sendReport() auf each
     *    - Compare Verhalten differences
     *
     * 5. Test interface references (advanced):
     *    - Erstellung List<IMissionUnit> (you'll need a test method)
     *    - Add diverse types zu list
     *    - Iterate und invoke interface methods
     *
     * EXPERIMENT:
     * - Versuche zu instantiate IMissionUnit directly (you can't!)
     * - Erstellung a new class implementing IMissionUnit
     * - Add it zu the polymorphic collection
     * - Beobachte how Mission Control doesn't need zu change
     */


    /**
     * Hauptmethode - Run all demonstrations und tests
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
        System.out.println("[SOL 435] MISSIONSSTATUS: Interface protocols established");
        System.out.println("================================================");
        System.out.println("\nKEY LEARNINGS:");
        System.out.println("  1. Interfaces define contracts (method signatures)");
        System.out.println("  2. Klassen fulfill contracts mit 'implements' keyword");
        System.out.println("  3. Interface references enable polymorphic collections");
        System.out.println("  4. Polymorphismus: same method call, different Verhalten");
        System.out.println("  5. Flexibility: new types added without changing control logic");
        System.out.println("  6. Contract enforcement: compiler ensures all methods implemented");
        System.out.println("\nINTERFACE vs ABSTRACT CLASS:");
        System.out.println("  - Schnittstelle: Pure contract, defines 'what' (capabilities)");
        System.out.println("  - Abstract Klasse: Partial implementation, defines 'what' und 'how'");
        System.out.println("  - Verwendung Schnittstelle: For flexible, multi-type protocols");
        System.out.println("  - Verwendung Abstrakt: For shared Verhalten in class hierarchies");
        System.out.println("\nREADY FOR EXERCISE 2: Collections & Lookup!");
    }
}
