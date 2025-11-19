/**
 * Mars Mission Programming Academy
 * Lektion 10: Schnittstellen, Sammlungen, Testen & Einführung in Entwurfsmuster
 * Übung 2: Collections & Lookup
 *
 * Missionsbeschreibung: Dynamic Fleet Management mit ArrayList und HashMap
 * Sol-Bereich: 436-455 (20 Sols)
 * Gerüst-Level: 40% bereitgestellt
 *
 * LERNZIELE:
 * - Verwendung ArrayList<E> for dynamic data storage (replacing fixed arrays)
 * - Master ArrayList operations: add, get, remove, contains, size
 * - Verwendung HashMap<K,V> for keyed lookups und associations
 * - Master HashMap operations: put, get, containsKey, remove, size
 * - Perform safe iteration mit for-each und Iterator.remove()
 * - Implementierung search filters und aggregation methods
 * - Understand when zu use ArrayList vs HashMap vs LinkedList
 *
 * MISSIONSKONTEXT:
 * Arrays sind rigid—they haben fixed sizes und require manual index management.
 * Collections sind flexible—they grow dynamically und provide rich APIs. Your
 * mission fleet expands constantly, und Sensordaten streams in continuously.
 * ArrayList und HashMap give you the tools zu manage this dynamic data effectively.
 *
 * SCHLÜSSELKONZEPTE:
 * - ArrayList<E>: Dynamic array that grows automatically
 * - HashMap<K,V>: Key-value storage for fast lookups (O(1) average)
 * - Generic Types: <E>, <K,V> ensure type safety bei compile time
 * - Iterator: Safe way zu remove elements during iteration
 * - Collections API: Rich set of methods for data management
 *
 * ERWARTETE AUSGABE:
 * [SOL 436] COLLECTIONS & LOOKUP - Fleet Management
 * ================================================
 *
 * [SOL 438] Erstelle dynamic Rover fleet (ArrayList):
 *   + Adding Rover: Spirit (Zone: Alpha)
 *   + Adding Rover: Opportunity (Zone: Beta)
 *   + Adding Rover: Curiosity (Zone: Alpha)
 *   + Adding Rover: Perseverance (Zone: Gamma)
 * Fleet size: 4 Rovers
 *
 * [SOL 442] FLEET OPERATIONS:
 * Finding Rovers in Zone Alpha:
 *   → Spirit (ID: ROV-001, Energy: 85%)
 *   → Curiosity (ID: ROV-003, Energy: 92%)
 * Found: 2 Rovers
 *
 * Counting Rovers by status:
 *   ACTIVE: 3
 *   CHARGING: 1
 *   TOTAL: 4
 *
 * [SOL 447] SENSOR REGISTRY (HashMap):
 * Registering sensor readings:
 *   + TEMP-001 → Temperature: -63°C
 *   + PRES-002 → Pressure: 610 Pa
 *   + WIND-003 → Wind Speed: 12 m/s
 *   + TEMP-004 → Temperature: -58°C
 * Registry size: 4 sensors
 *
 * [SOL 450] LOOKUP OPERATIONS:
 * Getting sensor reading for TEMP-001:
 *   → Temperature: -63°C ✓
 *
 * Getting sensor reading for MISSING-999:
 *   → Not found (null) ⚠ (handled safely)
 *
 * Average temperature across sensors: -60.5°C
 *
 * [SOL 453] COLLECTION BENEFITS:
 *   ✓ Dynamic sizing (no fixed array limits)
 *   ✓ Rich API (add, remove, contains in one call)
 *   ✓ Keyed lookups mit HashMap (faster than array search)
 *   ✓ Type safety mit generics (ArrayList<Rover>)
 *
 * ================================================
 * [SOL 455] MISSIONSSTATUS: Fleet und registry operational
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Exercise02 {

    // ==================== SUPPORTING CLASSES ====================

    /**
     * Rover-Klasse - Repräsentiert a Mars Rover (simplified for collections focus)
     */
    public static class Rover {
        private String RoverId;
        private String zone;
        private int energyLevel;
        private String status;

        public Rover(String id, String zone, int energy, String status) {
            this.roverId = id;
            this.zone = zone;
            this.energyLevel = energy;
            this.status = status;
        }

        // Getters
        public String getRoverId() { return RoverId; }
        public String getZone() { return zone; }
        public int getEnergyLevel() { return energyLevel; }
        public String getStatus() { return status; }

        // Setters
        public void setZone(String zone) { this.zone = zone; }
        public void setEnergyLevel(int energy) { this.energyLevel = energy; }
        public void setStatus(String status) { this.status = status; }

        @Override
        public String toString() {
            return RoverId + " (Zone: " + zone + ", Energy: " + energyLevel + "%, Status: " + status + ")";
        }
    }

    /**
     * SensorReading class - Repräsentiert a Sensordaten point
     */
    public static class SensorReading {
        private String sensorId;
        private double value;
        private String unit;

        public SensorReading(String id, double value, String unit) {
            this.sensorId = id;
            this.value = value;
            this.unit = unit;
        }

        // Getters
        public String getSensorId() { return sensorId; }
        public double getValue() { return value; }
        public String getUnit() { return unit; }

        @Override
        public String toString() {
            return sensorId + ": " + value + " " + unit;
        }
    }


    // ==================== ARRAYLIST OPERATIONS ====================

    /**
     * TODO 2.1: Erstellung ArrayList<Rover> fleet
     *
     * ArrayList ist a DYNAMIC ARRAY that grows automatically when elements sind added.
     * Unlike arrays, you don't need zu specify size upfront.
     *
     * SYNTAX: ArrayList<TYPE> name = new ArrayList<>();
     * The <TYPE> ist a GENERIC TYPE PARAMETER ensuring type safety.
     *
     * SCAFFOLDING (40%): Import statements bereitgestellt, initialize the fleet
     */
    public static class FleetManager {

        private ArrayList<Rover> fleet;

        public FleetManager() {
            // Initialize the dynamic fleet
            this.fleet = new ArrayList<>();
        }

        /**
         * TODO 2.2: Implementierung addRover() method
         *
         * Add a Rover zu the fleet using ArrayList.add()
         * Diese Methode grows the internal array automatically if needed.
         *
         * SCAFFOLDING (40%): Method signature bereitgestellt
         */
        public void addRover(Rover Rover) {
            fleet.add(rover);
            System.out.println("  + Adding Rover: " + Rover.getRoverId() + " (Zone: " + Rover.getZone() + ")");
        }

        /**
         * TODO 2.3: Implementierung removeRover(id) using Iterator
         *
         * IMPORTANT: Verwendung Iterator.remove() for SAFE DELETION during iteration.
         * Modifying a collection while iterating (without Iterator) causes
         * ConcurrentModificationException!
         *
         * PATTERN FOR SAFE REMOVAL:
         * Iterator<Rover> iterator = fleet.iterator();
         * while (iterator.hasNext()) {
         *     Rover Rover = iterator.next();
         *     if (condition) {
         *         iterator.remove(); // Safe!
         *     }
         * }
         *
         * SCAFFOLDING (40%): Method signature und pattern hint bereitgestellt
         */
        public boolean removeRover(String RoverId) {
            Iterator<Rover> iterator = fleet.iterator();
            while (iterator.hasNext()) {
                Rover Rover = iterator.next();
                if (rover.getRoverId().equals(roverId)) {
                    iterator.remove();
                    System.out.println("  - Removed Rover: " + RoverId);
                    return true;
                }
            }
            System.out.println("  ⚠ Rover not found: " + RoverId);
            return false;
        }

        /**
         * TODO 2.4: Implementierung findRoversByZone(zone) method
         *
         * Return a NEW ArrayList containing only Rovers in the specified zone.
         * Dies ist a FILTER operation—iterate through fleet, collect matches.
         *
         * STEPS:
         * 1. Erstellung new ArrayList<Rover> for results
         * 2. Iterate through fleet mit for-each loop
         * 3. If Rover.getZone() matches, add zu results
         * 4. Return results list
         *
         * SCAFFOLDING (40%): Method signature bereitgestellt, implement filter logic
         */
        public ArrayList<Rover> findRoversByZone(String zone) {
            ArrayList<Rover> matches = new ArrayList<>();

            for (Rover Rover : fleet) {
                if (rover.getZone().equals(zone)) {
                    matches.add(rover);
                }
            }

            return matches;
        }

        /**
         * TODO 2.5: Implementierung countRoversByStatus(status) aggregation
         *
         * Count how many Rovers haben the specified status.
         * Dies ist an AGGREGATION operation—iterate und accumulate count.
         *
         * SCAFFOLDING (40%): Method signature bereitgestellt
         */
        public int countRoversByStatus(String status) {
            int count = 0;

            for (Rover Rover : fleet) {
                if (rover.getStatus().equals(status)) {
                    count++;
                }
            }

            return count;
        }

        /**
         * Calculate total energy across entire fleet
         */
        public int getTotalEnergy() {
            int total = 0;
            for (Rover Rover : fleet) {
                total += Rover.getEnergyLevel();
            }
            return total;
        }

        /**
         * Get fleet size
         */
        public int getFleetSize() {
            return fleet.size();
        }

        /**
         * Display all Rovers in fleet
         */
        public void displayFleet() {
            System.out.println("Current Fleet (" + fleet.size() + " Rovers):");
            for (Rover Rover : fleet) {
                System.out.println("  " + Rover);
            }
        }

        /**
         * Get Rover by ID (linear search)
         */
        public Rover getRoverById(String id) {
            for (Rover Rover : fleet) {
                if (rover.getRoverId().equals(id)) {
                    return Rover;
                }
            }
            return null;
        }
    }


    // ==================== HASHMAP OPERATIONS ====================

    /**
     * TODO 2.6: Erstellung HashMap<String, SensorReading> registry
     *
     * HashMap stores KEY-VALUE pairs for fast lookups (O(1) average).
     * Unlike ArrayList (indexed by position), HashMap ist indexed by KEY.
     *
     * SYNTAX: HashMap<KEY_TYPE, VALUE_TYPE> name = new HashMap<>();
     * Example: HashMap<String, SensorReading> means String keys, SensorReading values
     *
     * USE CASES:
     * - Equipment registry: ID → Equipment
     * - Configuration: setting name → value
     * - Caches: query → result
     *
     * SCAFFOLDING (40%): Import bereitgestellt, create the registry
     */
    public static class SensorRegistry {

        private HashMap<String, SensorReading> registry;

        public SensorRegistry() {
            // Initialize the sensor registry
            this.registry = new HashMap<>();
        }

        /**
         * TODO 2.7: Implementierung registerSensor() method
         *
         * Add sensor reading zu map using HashMap.put(key, value)
         * If key already exists, old value ist REPLACED.
         *
         * SCAFFOLDING (40%): Method signature bereitgestellt
         */
        public void registerSensor(String sensorId, SensorReading reading) {
            registry.put(sensorId, reading);
            System.out.println("  + " + sensorId + " → " + reading);
        }

        /**
         * TODO 2.8: Implementierung getSensorReading(id) mit null-check
         *
         * CRITICAL: HashMap.get() returns NULL if key doesn't exist!
         * You MUST check for null before using the result.
         *
         * PATTERN:
         * SensorReading reading = registry.get(id);
         * if (reading == null) {
         *     // Handle missing key
         * } else {
         *     // Verwendung reading safely
         * }
         *
         * SCAFFOLDING (40%): Method signature und null-check pattern bereitgestellt
         */
        public SensorReading getSensorReading(String sensorId) {
            SensorReading reading = registry.get(sensorId);

            if (reading == null) {
                System.out.println("  → Not found (null) ⚠ (handled safely)");
                return null;
            }

            return reading;
        }

        /**
         * Check if sensor exists in registry
         */
        public boolean hasSensor(String sensorId) {
            return registry.containsKey(sensorId);
        }

        /**
         * Remove sensor von registry
         */
        public void removeSensor(String sensorId) {
            SensorReading removed = registry.remove(sensorId);
            if (removed != null) {
                System.out.println("  - Removed sensor: " + sensorId);
            } else {
                System.out.println("  ⚠ Sensor not found: " + sensorId);
            }
        }

        /**
         * TODO 2.9: Implementierung getAverageSensorValue() aggregation
         *
         * Calculate average value across ALL sensors in registry.
         * Verwendung registry.values() zu get collection of all values.
         *
         * STEPS:
         * 1. Check if registry ist empty (return 0 oder handle)
         * 2. Iterate over registry.values()
         * 3. Sum all sensor values
         * 4. Divide by count
         *
         * SCAFFOLDING (40%): Method signature bereitgestellt, implement aggregation
         */
        public double getAverageSensorValue() {
            if (registry.isEmpty()) {
                return 0.0;
            }

            double sum = 0.0;
            for (SensorReading reading : registry.values()) {
                sum += reading.getValue();
            }

            return sum / registry.size();
        }

        /**
         * Get registry size
         */
        public int getRegistrySize() {
            return registry.size();
        }

        /**
         * Display all sensors
         */
        public void displayRegistry() {
            System.out.println("Sensor Registry (" + registry.size() + " sensors):");
            for (Map.Entry<String, SensorReading> entry : registry.entrySet()) {
                System.out.println("  " + entry.getKey() + " → " + entry.getValue());
            }
        }
    }


    // ==================== DEMONSTRATION METHODS ====================

    /**
     * TODO 2.10: Demonstrate ArrayList fleet operations
     */
    public static void demonstrateFleetOperations() {
        System.out.println("[SOL 436] COLLECTIONS & LOOKUP - Fleet Management");
        System.out.println("================================================\n");

        System.out.println("[SOL 438] Erstelle dynamic Rover fleet (ArrayList):");

        // Erstellung fleet manager
        FleetManager fleetMgr = new FleetManager();

        // Add Rovers
        fleetMgr.addRover(new Rover("ROV-001", "Alpha", 85, "ACTIVE"));
        fleetMgr.addRover(new Rover("ROV-002", "Beta", 92, "ACTIVE"));
        fleetMgr.addRover(new Rover("ROV-003", "Alpha", 78, "CHARGING"));
        fleetMgr.addRover(new Rover("ROV-004", "Gamma", 95, "ACTIVE"));

        System.out.println("Fleet size: " + fleetMgr.getFleetSize() + " Rovers");

        // Fleet operations
        System.out.println("\n[SOL 442] FLEET OPERATIONS:");
        System.out.println("Finding Rovers in Zone Alpha:");
        ArrayList<Rover> alphaRovers = fleetMgr.findRoversByZone("Alpha");
        for (Rover Rover : alphaRovers) {
            System.out.println("  → " + Rover.getRoverId() + " (ID: " + Rover.getRoverId() + ", Energy: " + Rover.getEnergyLevel() + "%)");
        }
        System.out.println("Found: " + alphaRovers.size() + " Rovers");

        // Count by status
        System.out.println("\nCounting Rovers by status:");
        int activeCount = fleetMgr.countRoversByStatus("ACTIVE");
        int chargingCount = fleetMgr.countRoversByStatus("CHARGING");
        System.out.println("  ACTIVE: " + activeCount);
        System.out.println("  CHARGING: " + chargingCount);
        System.out.println("  TOTAL: " + fleetMgr.getFleetSize());

        // Test removal
        System.out.println("\n[SOL 445] Testing safe removal mit Iterator:");
        fleetMgr.removeRover("ROV-002");
        System.out.println("Fleet size after removal: " + fleetMgr.getFleetSize());
    }

    /**
     * Demonstrate HashMap sensor registry operations
     */
    public static void demonstrateSensorRegistry() {
        System.out.println("\n[SOL 447] SENSOR REGISTRY (HashMap):");
        System.out.println("Registering sensor readings:");

        // Erstellung sensor registry
        SensorRegistry registry = new SensorRegistry();

        // Register sensors
        registry.registerSensor("TEMP-001", new SensorReading("TEMP-001", -63.0, "°C"));
        registry.registerSensor("PRES-002", new SensorReading("PRES-002", 610.0, "Pa"));
        registry.registerSensor("WIND-003", new SensorReading("WIND-003", 12.0, "m/s"));
        registry.registerSensor("TEMP-004", new SensorReading("TEMP-004", -58.0, "°C"));

        System.out.println("Registry size: " + registry.getRegistrySize() + " sensors");

        // Lookup operations
        System.out.println("\n[SOL 450] LOOKUP OPERATIONS:");
        System.out.println("Getting sensor reading for TEMP-001:");
        SensorReading temp1 = registry.getSensorReading("TEMP-001");
        if (temp1 != null) {
            System.out.println("  → " + temp1 + " ✓");
        }

        System.out.println("\nGetting sensor reading for MISSING-999:");
        SensorReading missing = registry.getSensorReading("MISSING-999");

        // Average calculation
        System.out.println("\nCalculating average sensor value:");
        double avg = registry.getAverageSensorValue();
        System.out.println("  → Average across sensors: " + avg);

        // Demonstrate containsKey
        System.out.println("\n[SOL 452] Using containsKey() for safe checks:");
        System.out.println("  registry.containsKey(\"TEMP-001\"): " + registry.hasSensor("TEMP-001"));
        System.out.println("  registry.containsKey(\"MISSING-999\"): " + registry.hasSensor("MISSING-999"));
    }


    // ==================== TESTING METHODS ====================

    /**
     * Test 1: ArrayList basic operations
     */
    public static void testArrayListOperations() {
        System.out.println("\n\n[TEST 1] ArrayList Operations Test:");
        System.out.println("================================================");

        FleetManager mgr = new FleetManager();

        // Test empty fleet
        System.out.println("Empty fleet size: " + mgr.getFleetSize());
        if (mgr.getFleetSize() == 0) {
            System.out.println("✓ Fleet starts empty");
        }

        // Test add
        mgr.addRover(new Rover("R1", "Zone A", 100, "ACTIVE"));
        mgr.addRover(new Rover("R2", "Zone B", 90, "ACTIVE"));
        mgr.addRover(new Rover("R3", "Zone A", 80, "CHARGING"));

        if (mgr.getFleetSize() == 3) {
            System.out.println("✓ Added 3 Rovers successfully");
        }

        // Test filter
        ArrayList<Rover> zoneA = mgr.findRoversByZone("Zone A");
        if (zoneA.size() == 2) {
            System.out.println("✓ Filter by zone works (found 2 in Zone A)");
        }

        // Test count
        int activeCount = mgr.countRoversByStatus("ACTIVE");
        if (activeCount == 2) {
            System.out.println("✓ Count by status works (2 ACTIVE)");
        }

        // Test remove
        mgr.removeRover("R2");
        if (mgr.getFleetSize() == 2) {
            System.out.println("✓ Safe removal mit Iterator works");
        }
    }

    /**
     * Test 2: HashMap basic operations
     */
    public static void testHashMapOperations() {
        System.out.println("\n\n[TEST 2] HashMap Operations Test:");
        System.out.println("================================================");

        SensorRegistry registry = new SensorRegistry();

        // Test empty registry
        System.out.println("Empty registry size: " + registry.getRegistrySize());
        if (registry.getRegistrySize() == 0) {
            System.out.println("✓ Registry starts empty");
        }

        // Test put
        registry.registerSensor("S1", new SensorReading("S1", 100.0, "Pa"));
        registry.registerSensor("S2", new SensorReading("S2", 200.0, "Pa"));

        if (registry.getRegistrySize() == 2) {
            System.out.println("✓ Added 2 sensors successfully");
        }

        // Test get (existing key)
        SensorReading s1 = registry.getSensorReading("S1");
        if (s1 != null && s1.getValue() == 100.0) {
            System.out.println("✓ Get mit valid key works");
        }

        // Test get (missing key)
        SensorReading missing = registry.getSensorReading("NONEXISTENT");
        if (missing == null) {
            System.out.println("✓ Get mit missing key returns null");
        }

        // Test containsKey
        if (registry.hasSensor("S1") && !registry.hasSensor("MISSING")) {
            System.out.println("✓ containsKey() funktioniert korrekt");
        }

        // Test average
        double avg = registry.getAverageSensorValue();
        if (avg == 150.0) {
            System.out.println("✓ Average calculation correct: " + avg);
        }
    }

    /**
     * Test 3: Edge cases
     */
    public static void testEdgeCases() {
        System.out.println("\n\n[TEST 3] Edge Cases Test:");
        System.out.println("================================================");

        // Test empty collection operations
        FleetManager emptyMgr = new FleetManager();
        ArrayList<Rover> emptyResult = emptyMgr.findRoversByZone("Zone X");
        if (emptyResult.size() == 0) {
            System.out.println("✓ Filter auf empty collection returns empty list");
        }

        int emptyCount = emptyMgr.countRoversByStatus("ACTIVE");
        if (emptyCount == 0) {
            System.out.println("✓ Count auf empty collection returns 0");
        }

        // Test empty registry
        SensorRegistry emptyRegistry = new SensorRegistry();
        double emptyAvg = emptyRegistry.getAverageSensorValue();
        if (emptyAvg == 0.0) {
            System.out.println("✓ Average auf empty registry returns 0.0");
        }

        // Test null checks
        SensorReading nullReading = emptyRegistry.getSensorReading("MISSING");
        if (nullReading == null) {
            System.out.println("✓ Null-check prevents crashes auf missing keys");
        }

        System.out.println("✓ All edge cases handled correctly");
    }


    /**
     * Hauptmethode - Run all demonstrations und tests
     */
    public static void main(String[] args) {
        // Main demonstrations
        demonstrateFleetOperations();
        demonstrateSensorRegistry();

        // Display collection benefits
        System.out.println("\n[SOL 453] COLLECTION BENEFITS:");
        System.out.println("  ✓ Dynamic sizing (no fixed array limits)");
        System.out.println("  ✓ Rich API (add, remove, contains in one call)");
        System.out.println("  ✓ Keyed lookups mit HashMap (faster than array search)");
        System.out.println("  ✓ Type safety mit generics (ArrayList<Rover>)");

        // Automated tests
        testArrayListOperations();
        testHashMapOperations();
        testEdgeCases();

        // Final mission status
        System.out.println("\n\n================================================");
        System.out.println("[SOL 455] MISSIONSSTATUS: Fleet und registry operational");
        System.out.println("================================================");
        System.out.println("\nKEY LEARNINGS:");
        System.out.println("  1. ArrayList<E> replaces fixed arrays mit dynamic sizing");
        System.out.println("  2. HashMap<K,V> bietet fast keyed lookups (O(1) average)");
        System.out.println("  3. Generic types <E>, <K,V> ensure compile-time type safety");
        System.out.println("  4. Iterator.remove() enables safe deletion during iteration");
        System.out.println("  5. Collections API bietet rich methods (add, remove, contains, size)");
        System.out.println("  6. Always null-check HashMap.get() results!");
        System.out.println("\nWHEN TO USE WHICH COLLECTION:");
        System.out.println("  - ArrayList: Ordered list, indexed access, frequent iteration");
        System.out.println("  - HashMap: Keyed access, fast lookups, unique keys");
        System.out.println("  - LinkedList: Frequent insertion/deletion bei ends (less common)");
        System.out.println("\nREADY FOR EXERCISE 3: JUnit Testing & Integration!");
    }
}
