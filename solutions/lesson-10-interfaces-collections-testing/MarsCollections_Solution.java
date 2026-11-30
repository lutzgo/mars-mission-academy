/**
 * Mars Mission Programming Academy
 * Lektion 10: Schnittstellen, Sammlungen, Tests Lesson 10: Interfaces, Collections, Testing & Intro Design Patterns Einführung in Design-Muster
 * COMPLETE REFERENCE IMPLEMENTATION
 *
 * Mission Brief: Comprehensive Reference Demonstrating All Concepts
 * Sol Range: 411-461 (51 Sols total)
 *
 * PURPOSE:
 * This file serves as a COMPLETE REFERENCE showing all four pillars:
 * 1. Interfaces & Protocols (IMissionUnit, NavigationStrategy)
 * 2. Collections (ArrayList, HashMap)
 * 3. JUnit Testing (automated test methods)
 * 4. Strategy Pattern (pluggable navigation algorithms)
 *
 * USAGE:
 * - Study this file AFTER completing Exercises 1-4
 * - Use as reference for understanding complete integration
 * - Compare your solutions to this professional implementation
 * - Observe best practices and design patterns
 *
 * NOTE: This is a REFERENCE ONLY file. Students should complete exercises
 * independently before studying this comprehensive solution.
 *
 * TABLE OF CONTENTS:
 * 1. Interface Definitions (IMissionUnit, PowerConsumer, NavigationStrategy)
 * 2. Implementing Classes (Rover, Orbiter, BaseStation)
 * 3. Collection Management (FleetManager, SensorRegistry)
 * 4. Testing Infrastructure (MissionSystemTest)
 * 5. Strategy Pattern (AStarStrategy, GreedyStrategy)
 * 6. Integration & Demonstration
 */

import java.util.*;

public class MarsCollections_Solution {

    // ==================== SECTION 1: INTERFACE DEFINITIONS ====================

    /**
     * IMissionUnit - Primary interface defining mission unit contract
     *
     * DESIGN RATIONALE:
     * - Interface provides unified protocol for diverse unit types
     * - Enables polymorphic collections (List<IMissionUnit>)
     * - Mission Control doesn't need to know specific types
     * - Easy to add new unit types by implementing interface
     */
    public interface IMissionUnit {
        void executeMission();
        String sendReport();
        int getPriority();
        String getUnitType(); // For identification
    }

    /**
     * PowerConsumer - Interface for units requiring power management
     *
     * DESIGN RATIONALE:
     * - Separate interface for power-related concerns
     * - Rover implements both IMissionUnit AND PowerConsumer
     * - Demonstrates multiple interface implementation
     */
    public interface PowerConsumer {
        int getEnergyLevel();
        void consumeEnergy(int amount);
        void recharge(int amount);
        boolean hasEnoughEnergy(int required);
    }

    /**
     * NavigationStrategy - Strategy pattern interface
     *
     * DESIGN RATIONALE:
     * - Defines algorithm contract for navigation
     * - Enables runtime strategy swapping
     * - Isolates algorithm from client code (Rover)
     */
    public interface NavigationStrategy {
        Path navigate(Point start, Point end);
        String getStrategyName();
        int getComplexity(); // Algorithm complexity indicator
    }


    // ==================== SECTION 2: HELPER CLASSES ====================

    /**
     * Point - Represents 2D coordinates
     */
    public static class Point {
        private double x, y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double getX() { return x; }
        public double getY() { return y; }

        public double distanceTo(Point other) {
            double dx = other.x - this.x;
            double dy = other.y - this.y;
            return Math.sqrt(dx * dx + dy * dy);
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    /**
     * Path - Navigation path with waypoints
     */
    public static class Path {
        private List<Point> waypoints;
        private double totalDistance;
        private int estimatedTime;

        public Path() {
            this.waypoints = new ArrayList<>();
        }

        public void addWaypoint(Point p) { waypoints.add(p); }
        public void setTotalDistance(double d) { totalDistance = d; }
        public void setEstimatedTime(int t) { estimatedTime = t; }

        public List<Point> getWaypoints() { return waypoints; }
        public double getTotalDistance() { return totalDistance; }
        public int getEstimatedTime() { return estimatedTime; }
        public int getWaypointCount() { return waypoints.size(); }
    }

    /**
     * SensorReading - Encapsulates sensor data
     */
    public static class SensorReading {
        private String sensorId;
        private double value;
        private String unit;
        private long timestamp;

        public SensorReading(String id, double value, String unit) {
            this.sensorId = id;
            this.value = value;
            this.unit = unit;
            this.timestamp = System.currentTimeMillis();
        }

        public String getSensorId() { return sensorId; }
        public double getValue() { return value; }
        public String getUnit() { return unit; }
        public long getTimestamp() { return timestamp; }

        @Override
        public String toString() {
            return sensorId + ": " + value + " " + unit;
        }
    }


    // ==================== SECTION 3: IMPLEMENTING CLASSES ====================

    /**
     * Rover - Implements IMissionUnit AND PowerConsumer
     *
     * DESIGN HIGHLIGHTS:
     * - Multiple interface implementation
     * - Holds NavigationStrategy (Strategy pattern)
     * - Integrates with collections (stored in ArrayList)
     * - Fully testable with JUnit
     */
    public static class Rover implements IMissionUnit, PowerConsumer {
        private String roverId;
        private Point position;
        private int energyLevel;
        private String status;
        private NavigationStrategy navigationStrategy;

        public Rover(String id, Point position, int energy, String status, NavigationStrategy strategy) {
            this.roverId = id;
            this.position = position;
            this.energyLevel = energy;
            this.status = status;
            this.navigationStrategy = strategy;
        }

        // IMissionUnit implementation
        @Override
        public void executeMission() {
            System.out.println("[ROVER " + roverId + "] Executing mission...");
            System.out.println("  → Scanning terrain");
            consumeEnergy(15);
            System.out.println("  → Verbrauchte Energie: 15%");
        }

        @Override
        public String sendReport() {
            return roverId + ": [Type: Rover | Pos: " + position + " | " + energyLevel + "% |  " + status + "]";
        }

        @Override
        public int getPriority() {
            return 5; // Medium priority
        }

        @Override
        public String getUnitType() {
            return "ROVER";
        }

        // PowerConsumer implementation
        @Override
        public int getEnergyLevel() {
            return energyLevel;
        }

        @Override
        public void consumeEnergy(int amount) {
            energyLevel = Math.max(0, energyLevel - amount);
        }

        @Override
        public void recharge(int amount) {
            energyLevel = Math.min(100, energyLevel + amount);
        }

        @Override
        public boolean hasEnoughEnergy(int required) {
            return energyLevel >= required;
        }

        // Navigation with Strategy pattern
        public Path navigate(Point destination) {
            if (!hasEnoughEnergy(20)) {
                System.out.println("  ⚠ Insufficient energy for navigation");
                return null;
            }

            System.out.println("[ROVER " + roverId + "] Navigating to " + destination);
            Path path = navigationStrategy.navigate(position, destination);
            consumeEnergy(20);
            position = destination; // Update position after navigation
            return path;
        }

        public void setNavigationStrategy(NavigationStrategy strategy) {
            this.navigationStrategy = strategy;
        }

        public NavigationStrategy getNavigationStrategy() {
            return navigationStrategy;
        }

        // Getters
        public String getRoverId() { return roverId; }
        public Point getPosition() { return position; }
        public String getStatus() { return status; }
    }

    /**
     * Orbiter - Satellite implementing IMissionUnit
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
            System.out.println("[ORBITER " + orbiterId + "] Executing orbital mission...");
            altitude += 2;
            System.out.println("  → Orbit adjusted: " + altitude + "km");
            System.out.println("  → High-res imagery captured");
        }

        @Override
        public String sendReport() {
            return orbiterId + ": [Type: Orbiter | Altitude: " + altitude + "km | Imaging: " + imagingStatus + "]";
        }

        @Override
        public int getPriority() {
            return 7; // High priority
        }

        @Override
        public String getUnitType() {
            return "ORBITER";
        }

        public String getOrbiterId() { return orbiterId; }
        public int getAltitude() { return altitude; }
    }

    /**
     * BaseStation - Ground station implementing IMissionUnit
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
            System.out.println("[BASESTATION " + stationId + "] Executing station operations...");
            System.out.println("  → Communications relay active");
            System.out.println("  → Weather monitoring: " + temperature + "°C");
        }

        @Override
        public String sendReport() {
            return stationId + ": [Type: BaseStation | Relay: " + relayStatus + " | Temp: " + temperature + "°C]";
        }

        @Override
        public int getPriority() {
            return 8; // Critical infrastructure
        }

        @Override
        public String getUnitType() {
            return "BASESTATION";
        }

        public String getStationId() { return stationId; }
    }


    // ==================== SECTION 4: STRATEGY IMPLEMENTATIONS ====================

    /**
     * AStarStrategy - Optimal pathfinding algorithm
     */
    public static class AStarStrategy implements NavigationStrategy {
        @Override
        public Path navigate(Point start, Point end) {
            Path path = new Path();
            double distance = start.distanceTo(end);

            // Generate waypoints (simulating A* pathfinding)
            int waypointCount = (int) (distance / 5) + 2;
            path.addWaypoint(start);

            for (int i = 1; i < waypointCount - 1; i++) {
                double ratio = (double) i / (waypointCount - 1);
                double x = start.getX() + (end.getX() - start.getX()) * ratio;
                double y = start.getY() + (end.getY() - start.getY()) * ratio;
                path.addWaypoint(new Point(x, y));
            }

            path.addWaypoint(end);
            path.setTotalDistance(distance * 1.3); // Longer due to obstacles
            path.setEstimatedTime((int) (distance * 3));

            return path;
        }

        @Override
        public String getStrategyName() {
            return "A* Pathfinding";
        }

        @Override
        public int getComplexity() {
            return 8; // High complexity
        }
    }

    /**
     * GreedyStrategy - Fast direct navigation
     */
    public static class GreedyStrategy implements NavigationStrategy {
        @Override
        public Path navigate(Point start, Point end) {
            Path path = new Path();
            path.addWaypoint(start);
            path.addWaypoint(end);

            double distance = start.distanceTo(end);
            path.setTotalDistance(distance);
            path.setEstimatedTime((int) (distance * 2));

            return path;
        }

        @Override
        public String getStrategyName() {
            return "Greedy (Direct)";
        }

        @Override
        public int getComplexity() {
            return 2; // Low complexity
        }
    }


    // ==================== SECTION 5: COLLECTION MANAGERS ====================

    /**
     * FleetManager - Manages rover collection with ArrayList
     */
    public static class FleetManager {
        private ArrayList<Rover> fleet;

        public FleetManager() {
            this.fleet = new ArrayList<>();
        }

        public void addRover(Rover rover) {
            fleet.add(rover);
        }

        public boolean removeRover(String id) {
            return fleet.removeIf(r -> r.getRoverId().equals(id));
        }

        public Rover getRoverById(String id) {
            for (Rover rover : fleet) {
                if (rover.getRoverId().equals(id)) {
                    return rover;
                }
            }
            return null;
        }

        public List<Rover> findRoversByStatus(String status) {
            List<Rover> matches = new ArrayList<>();
            for (Rover rover : fleet) {
                if (rover.getStatus().equals(status)) {
                    matches.add(rover);
                }
            }
            return matches;
        }

        public int getTotalEnergy() {
            int total = 0;
            for (Rover rover : fleet) {
                total += rover.getEnergyLevel();
            }
            return total;
        }

        public Rover findNearestRover(Point target) {
            if (fleet.isEmpty()) return null;

            Rover nearest = fleet.get(0);
            double minDist = nearest.getPosition().distanceTo(target);

            for (Rover rover : fleet) {
                double dist = rover.getPosition().distanceTo(target);
                if (dist < minDist) {
                    minDist = dist;
                    nearest = rover;
                }
            }
            return nearest;
        }

        public int getFleetSize() {
            return fleet.size();
        }

        public List<Rover> getFleet() {
            return new ArrayList<>(fleet); // Return copy for safety
        }
    }

    /**
     * SensorRegistry - Manages sensor data with HashMap
     */
    public static class SensorRegistry {
        private HashMap<String, SensorReading> registry;

        public SensorRegistry() {
            this.registry = new HashMap<>();
        }

        public void registerSensor(String id, SensorReading reading) {
            registry.put(id, reading);
        }

        public SensorReading getSensorReading(String id) {
            return registry.get(id); // Returns null if not found
        }

        public boolean hasSensor(String id) {
            return registry.containsKey(id);
        }

        public void removeSensor(String id) {
            registry.remove(id);
        }

        public double getAverageValue() {
            if (registry.isEmpty()) return 0.0;

            double sum = 0.0;
            for (SensorReading reading : registry.values()) {
                sum += reading.getValue();
            }
            return sum / registry.size();
        }

        public int getRegistrySize() {
            return registry.size();
        }

        public Collection<SensorReading> getAllReadings() {
            return registry.values();
        }
    }


    // ==================== SECTION 6: MISSION CONTROL INTEGRATION ====================

    /**
     * MissionControl - Integrates all concepts
     */
    public static class MissionControl {
        private List<IMissionUnit> allUnits; // Polymorphic collection
        private FleetManager fleetManager;
        private SensorRegistry sensorRegistry;

        public MissionControl() {
            this.allUnits = new ArrayList<>();
            this.fleetManager = new FleetManager();
            this.sensorRegistry = new SensorRegistry();
        }

        public void registerUnit(IMissionUnit unit) {
            allUnits.add(unit);
            if (unit instanceof Rover) {
                fleetManager.addRover((Rover) unit);
            }
        }

        public void executeAllMissions() {
            System.out.println("\n[MISSION CONTROL] Executing all missions...\n");
            for (IMissionUnit unit : allUnits) {
                unit.executeMission();
                System.out.println();
            }
        }

        public void generateStatusReport() {
            System.out.println("\n[MISSION CONTROL] Status Report:");
            System.out.println("================================================");
            for (IMissionUnit unit : allUnits) {
                System.out.println(unit.sendReport());
            }
        }

        public NavigationStrategy selectStrategyByTerrain(String terrain) {
            return terrain.equalsIgnoreCase("ROCKY") ? new AStarStrategy() : new GreedyStrategy();
        }

        public FleetManager getFleetManager() { return fleetManager; }
        public SensorRegistry getSensorRegistry() { return sensorRegistry; }
        public List<IMissionUnit> getAllUnits() { return allUnits; }
    }


    // ==================== SECTION 7: TESTING INFRASTRUCTURE ====================

    /**
     * Comprehensive test suite demonstrating all testing concepts
     */
    public static class ComprehensiveTests {

        public static void testInterfacePolymorphism() {
            System.out.println("\n[TEST] Interface Polymorphism:");

            List<IMissionUnit> units = new ArrayList<>();
            units.add(new Rover("R1", new Point(0, 0), 100, "ACTIVE", new GreedyStrategy()));
            units.add(new Orbiter("O1", 400));
            units.add(new BaseStation("B1"));

            assert units.size() == 3 : "Should have 3 units";

            for (IMissionUnit unit : units) {
                assert unit != null : "Unit should not be null";
                assert unit.sendReport() != null : "Report should not be null";
            }

            System.out.println("  ✓ Polymorphic collection works");
            System.out.println("  ✓ Interface methods invocable");
        }

        public static void testCollectionOperations() {
            System.out.println("\n[TEST] Collection Operations:");

            FleetManager mgr = new FleetManager();
            Rover r1 = new Rover("R1", new Point(0, 0), 100, "ACTIVE", new GreedyStrategy());
            Rover r2 = new Rover("R2", new Point(5, 5), 80, "CHARGING", new GreedyStrategy());

            mgr.addRover(r1);
            mgr.addRover(r2);
            assert mgr.getFleetSize() == 2 : "Fleet should have 2 rovers";

            mgr.removeRover("R1");
            assert mgr.getFleetSize() == 1 : "Fleet should have 1 rover after removal";

            System.out.println("  ✓ ArrayList add/remove works");
            System.out.println("  ✓ Size tracking correct");
        }

        public static void testHashMapLookup() {
            System.out.println("\n[TEST] HashMap Lookup:");

            SensorRegistry registry = new SensorRegistry();
            SensorReading temp = new SensorReading("TEMP-001", -63.0, "°C");

            registry.registerSensor("TEMP-001", temp);
            assert registry.hasSensor("TEMP-001") : "Should find registered sensor";

            SensorReading retrieved = registry.getSensorReading("TEMP-001");
            assert retrieved != null : "Should retrieve sensor";
            assert retrieved == temp : "Should retrieve same object";

            assert registry.getSensorReading("MISSING") == null : "Missing key should return null";

            System.out.println("  ✓ HashMap put/get works");
            System.out.println("  ✓ Null-check for missing keys");
        }

        public static void testStrategyPattern() {
            System.out.println("\n[TEST] Strategy Pattern:");

            Rover rover = new Rover("TEST", new Point(0, 0), 100, "ACTIVE", new AStarStrategy());

            assert rover.getNavigationStrategy() instanceof AStarStrategy : "Initial strategy should be A*";

            rover.setNavigationStrategy(new GreedyStrategy());
            assert rover.getNavigationStrategy() instanceof GreedyStrategy : "Should swap to Greedy";

            System.out.println("  ✓ Strategy swapping works");
            System.out.println("  ✓ Delegation pattern functional");
        }

        public static void runAllTests() {
            System.out.println("\n[SOL 459] RUNNING COMPREHENSIVE TEST SUITE:");
            System.out.println("================================================");

            try {
                testInterfacePolymorphism();
                testCollectionOperations();
                testHashMapLookup();
                testStrategyPattern();

                System.out.println("\n✓ ALL TESTS PASSED");
            } catch (AssertionError e) {
                System.out.println("\n✗ TEST FAILED: " + e.getMessage());
            }
        }
    }


    // ==================== MAIN DEMONSTRATION ====================

    public static void main(String[] args) {
        System.out.println("================================================");
        System.out.println("MARS MISSION PROGRAMMING ACADEMY");
        System.out.println("Lesson 10: Complete Reference Implementation");
        System.out.println("Sol Range: 411-461 (51 Sols)");
        System.out.println("================================================\n");

        // Create mission control
        MissionControl control = new MissionControl();

        // Register diverse mission units (demonstrates interfaces)
        System.out.println("[SOL 415] Registering mission units...");
        control.registerUnit(new Rover("Spirit", new Point(0, 0), 100, "ACTIVE", new AStarStrategy()));
        control.registerUnit(new Rover("Opportunity", new Point(10, 10), 90, "ACTIVE", new GreedyStrategy()));
        control.registerUnit(new Orbiter("MarsRecon", 400));
        control.registerUnit(new BaseStation("AlphaBase"));

        // Execute missions (demonstrates polymorphism)
        control.executeAllMissions();

        // Status report (demonstrates interface methods)
        control.generateStatusReport();

        // Demonstrate collections
        System.out.println("\n[SOL 445] Fleet Management (Collections):");
        System.out.println("  Fleet size: " + control.getFleetManager().getFleetSize());
        System.out.println("  Total energy: " + control.getFleetManager().getTotalEnergy() + "%");

        // Demonstrate HashMap
        System.out.println("\n[SOL 450] Sensor Registry (HashMap):");
        control.getSensorRegistry().registerSensor("TEMP-001", new SensorReading("TEMP-001", -63.0, "°C"));
        System.out.println("  Registry size: " + control.getSensorRegistry().getRegistrySize());

        // Run comprehensive tests
        ComprehensiveTests.runAllTests();

        // Final summary
        System.out.println("\n\n================================================");
        System.out.println("[SOL 461] MISSION STATUS: Complete System Operational");
        System.out.println("================================================");
        System.out.println("\nREFERENCE IMPLEMENTATION DEMONSTRATES:");
        System.out.println("  ✓ Interfaces: IMissionUnit, PowerConsumer, NavigationStrategy");
        System.out.println("  ✓ Collections: ArrayList<Rover>, HashMap<String, SensorReading>");
        System.out.println("  ✓ Testing: Automated test methods with assertions");
        System.out.println("  ✓ Strategy Pattern: Pluggable navigation algorithms");
        System.out.println("  ✓ Integration: All concepts working together seamlessly");
        System.out.println("\nSTUDY THIS REFERENCE AFTER COMPLETING EXERCISES 1-4");
    }
}
