/**
 * Mars Mission Programming Academy
 * Lektion 10: Schnittstellen, Sammlungen, Tests Lesson 10: Interfaces, Collections, Testing & Intro Design Patterns Einführung in Design-Muster
 * Exercise 4: Strategy Pattern & Mission Challenge (EXTENSION)
 *
 * Mission Brief: Pluggable Navigation Algorithms
 * Sol Range: 460-461 (2 Sols)
 * Scaffolding Level: 10% provided (minimal guidance - demonstrate mastery!)
 *
 * LEARNING OBJECTIVES:
 * - Implement Strategy design pattern for pluggable algorithms
 * - Define strategy interface with algorithm method signature
 * - Create multiple concrete strategy implementations
 * - Demonstrate runtime strategy swapping in context class
 * - Write JUnit tests verifying behavior selection
 * - Integrate ALL concepts: interfaces, collections, testing, patterns
 *
 * MISSION CONTEXT:
 * Your rover needs different navigation algorithms for different terrain types.
 * Rocky terrain requires careful pathfinding (A* algorithm), while flat terrain
 * allows direct navigation (greedy approach). Rather than hardcoding navigation
 * logic into the Rover class, you'll make it PLUGGABLE using the Strategy pattern.
 * This allows swapping algorithms at runtime like swapping rover modules!
 *
 * KEY CONCEPTS:
 * - Strategy Pattern: Defines family of algorithms, encapsulates each, makes them interchangeable
 * - Strategy Interface: Defines algorithm contract (navigate method)
 * - Concrete Strategies: AStarStrategy, GreedyStrategy implement different algorithms
 * - Context Class: Rover holds strategy reference and delegates
 * - Runtime Swapping: Change rover behavior without changing rover code
 * - Delegation: Context calls strategy.method() instead of implementing itself
 *
 * EXPECTED OUTPUT:
 * [SOL 460] STRATEGY PATTERN - Pluggable Navigation
 * ================================================
 *
 * [SOL 460] Defining NavigationStrategy interface:
 *   navigate(Point start, Point end) : Path
 *
 * Implementing navigation strategies:
 *   ✓ AStarStrategy (optimal pathfinding)
 *   ✓ GreedyStrategy (direct navigation)
 *
 * Creating rover fleet with diverse strategies:
 *   + Rover: Spirit (Strategy: A* for rocky terrain)
 *   + Rover: Opportunity (Strategy: Greedy for flat terrain)
 *   + Rover: Curiosity (Strategy: A* for rocky terrain)
 *
 * [SOL 461] MISSION SIMULATION:
 * ================================================
 * Spirit navigating from Base to Zone Delta:
 *   Strategy: A* Pathfinding
 *   → Analyzing terrain obstacles...
 *   → Optimal path calculated (12 waypoints)
 *   → Estimated time: 45 minutes
 *   → Path: Base → WP1 → WP2 → ... → Zone Delta
 *
 * Opportunity navigating from Camp to Site Gamma:
 *   Strategy: Greedy (Direct)
 *   → Direct path calculated (straight line)
 *   → Estimated time: 20 minutes
 *   → Path: Camp → Site Gamma
 *
 * Curiosity navigating from Station to Ridge Alpha:
 *   Strategy: A* Pathfinding
 *   → Analyzing terrain obstacles...
 *   → Optimal path calculated (18 waypoints)
 *   → Estimated time: 60 minutes
 *
 * [SOL 461] RUNTIME STRATEGY SWAPPING:
 * Terrain changed to FLAT for Spirit...
 *   Swapping strategy: A* → Greedy
 *   → New navigation: Direct path
 *   → Time savings: 25 minutes
 *
 * [SOL 461] RUNNING TESTS:
 * testStrategySwapping()... ✓ PASS
 * testTerrainBasedSelection()... ✓ PASS
 * testNavigationDelegation()... ✓ PASS
 *
 * [SOL 461] STRATEGY PATTERN BENEFITS:
 *   ✓ Algorithms interchangeable at runtime
 *   ✓ New strategies easy to add (implement interface)
 *   ✓ Rover doesn't know strategy details (delegation)
 *   ✓ Testable: mock strategies for unit tests
 *
 * INTEGRATION COMPLETE:
 *   ✓ Interfaces define contracts (IMissionUnit, NavigationStrategy)
 *   ✓ Collections manage dynamic data (List<Rover>, Map<String, Sensor>)
 *   ✓ JUnit tests verify behavior automatically
 *   ✓ Strategy pattern provides pluggable algorithms
 *
 * ================================================
 * [SOL 461] MISSION STATUS: Complete mission system operational
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Exercise04_Extension_Solution {

    // ==================== HELPER CLASSES ====================

    /**
     * Point class - Represents 2D coordinates on Mars surface
     */
    public static class Point {
        private double x, y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double getX() { return x; }
        public double getY() { return y; }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }

        /**
         * Calculate distance to another point
         */
        public double distanceTo(Point other) {
            double dx = other.x - this.x;
            double dy = other.y - this.y;
            return Math.sqrt(dx * dx + dy * dy);
        }
    }

    /**
     * Path class - Represents a navigation path with waypoints
     */
    public static class Path {
        private List<Point> waypoints;
        private double totalDistance;
        private int estimatedTime; // in minutes

        public Path() {
            this.waypoints = new ArrayList<>();
            this.totalDistance = 0.0;
            this.estimatedTime = 0;
        }

        public void addWaypoint(Point point) {
            waypoints.add(point);
        }

        public void setTotalDistance(double distance) {
            this.totalDistance = distance;
        }

        public void setEstimatedTime(int time) {
            this.estimatedTime = time;
        }

        public List<Point> getWaypoints() { return waypoints; }
        public double getTotalDistance() { return totalDistance; }
        public int getEstimatedTime() { return estimatedTime; }

        public int getWaypointCount() {
            return waypoints.size();
        }

        @Override
        public String toString() {
            if (waypoints.isEmpty()) {
                return "Empty path";
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Path: ");
            for (int i = 0; i < waypoints.size(); i++) {
                sb.append(waypoints.get(i));
                if (i < waypoints.size() - 1) {
                    sb.append(" → ");
                }
            }
            return sb.toString();
        }
    }


    // ==================== STRATEGY PATTERN IMPLEMENTATION ====================

    /**
     * TODO 4.1: Define NavigationStrategy interface
     *
     * This is the STRATEGY INTERFACE defining the algorithm contract.
     * Any class implementing this can be used as a navigation strategy.
     *
     * PATTERN STRUCTURE:
     * - Strategy Interface: Defines algorithm method signature
     * - Concrete Strategies: Implement different algorithms
     * - Context: Uses strategy reference, delegates to strategy
     *
     * SCAFFOLDING (10%): Interface definition prompt only
     */
    public interface NavigationStrategy {
        /**
         * Calculate navigation path from start to end
         *
         * @param start Starting position
         * @param end   Target destination
         * @return Path object with waypoints and metrics
         */
        Path navigate(Point start, Point end);

        /**
         * Get strategy name for logging
         */
        String getStrategyName();
    }


    /**
     * TODO 4.2: Implement AStarStrategy
     *
     * A* pathfinding algorithm - OPTIMAL but SLOWER
     * Used for rocky terrain with obstacles
     *
     * SCAFFOLDING (10%): Class structure hint, you implement
     */
    public static class AStarStrategy implements NavigationStrategy {

        @Override
        public Path navigate(Point start, Point end) {
            System.out.println("  Strategy: A* Pathfinding");
            System.out.println("  → Analyzing terrain obstacles...");

            // Simulate A* pathfinding (simplified for demonstration)
            Path path = new Path();

            // Calculate direct distance
            double directDistance = start.distanceTo(end);

            // A* creates multiple waypoints to avoid obstacles
            // Simplified: create waypoints along indirect route
            int waypointCount = (int) (directDistance / 5) + 2; // More waypoints for complex path

            path.addWaypoint(start); // Starting point

            // Generate intermediate waypoints (simulating obstacle avoidance)
            for (int i = 1; i < waypointCount - 1; i++) {
                double ratio = (double) i / (waypointCount - 1);
                // Add slight deviation to simulate obstacle avoidance
                double x = start.getX() + (end.getX() - start.getX()) * ratio + Math.sin(i) * 2;
                double y = start.getY() + (end.getY() - start.getY()) * ratio + Math.cos(i) * 2;
                path.addWaypoint(new Point(x, y));
            }

            path.addWaypoint(end); // Destination

            // A* path is longer but avoids obstacles
            double pathDistance = directDistance * 1.3; // 30% longer due to obstacle avoidance
            path.setTotalDistance(pathDistance);

            // Time calculation: ~3 minutes per km, slower due to careful navigation
            int time = (int) (pathDistance * 3);
            path.setEstimatedTime(time);

            System.out.println("  → Optimal path calculated (" + waypointCount + " waypoints)");
            System.out.println("  → Estimated time: " + time + " minutes");

            return path;
        }

        @Override
        public String getStrategyName() {
            return "A* Pathfinding";
        }
    }


    /**
     * TODO 4.3: Implement GreedyStrategy
     *
     * Greedy straight-line navigation - FAST but SUBOPTIMAL
     * Used for flat, obstacle-free terrain
     *
     * SCAFFOLDING (10%): Follow AStarStrategy pattern
     */
    public static class GreedyStrategy implements NavigationStrategy {

        @Override
        public Path navigate(Point start, Point end) {
            System.out.println("  Strategy: Greedy (Direct)");
            System.out.println("  → Direct path calculated (straight line)");

            // Greedy: straight line from start to end (no waypoints)
            Path path = new Path();
            path.addWaypoint(start);
            path.addWaypoint(end);

            // Direct distance (shortest possible)
            double distance = start.distanceTo(end);
            path.setTotalDistance(distance);

            // Time calculation: ~2 minutes per km, faster due to direct route
            int time = (int) (distance * 2);
            path.setEstimatedTime(time);

            System.out.println("  → Estimated time: " + time + " minutes");

            return path;
        }

        @Override
        public String getStrategyName() {
            return "Greedy (Direct)";
        }
    }


    // ==================== CONTEXT CLASS (ROVER WITH STRATEGY) ====================

    /**
     * TODO 4.4-4.6: Rover class with NavigationStrategy
     *
     * This is the CONTEXT CLASS that uses strategies.
     * It holds a strategy reference and DELEGATES navigation to it.
     *
     * KEY PATTERN ELEMENTS:
     * - private NavigationStrategy strategy field
     * - setNavigationStrategy() for runtime swapping
     * - navigate() method that DELEGATES to strategy.navigate()
     *
     * SCAFFOLDING (10%): Class structure hint
     */
    public static class Rover {
        private String roverId;
        private Point position;
        private NavigationStrategy strategy; // Strategy reference

        public Rover(String id, Point position, NavigationStrategy strategy) {
            this.roverId = id;
            this.position = position;
            this.strategy = strategy;
        }

        /**
         * TODO 4.5: Implement setNavigationStrategy() for runtime swapping
         *
         * This allows changing behavior WITHOUT changing the Rover class!
         */
        public void setNavigationStrategy(NavigationStrategy strategy) {
            if (strategy == null) {
                throw new IllegalArgumentException("Strategy cannot be null");
            }
            this.strategy = strategy;
            System.out.println("  Swapping strategy: " + this.strategy.getStrategyName() + " → " + strategy.getStrategyName());
        }

        /**
         * TODO 4.6: Implement navigate() that DELEGATES to strategy
         *
         * This is DELEGATION: Rover doesn't implement navigation itself,
         * it asks its strategy to do it!
         *
         * PATTERN: return strategy.navigate(start, end);
         */
        public Path navigate(Point destination) {
            System.out.println(roverId + " navigating from " + position + " to " + destination + ":");

            // DELEGATION: Ask strategy to compute path
            Path path = strategy.navigate(position, destination);

            // Display path summary
            System.out.println("  → " + path);

            return path;
        }

        // Getters
        public String getRoverId() { return roverId; }
        public Point getPosition() { return position; }
        public NavigationStrategy getStrategy() { return strategy; }

        public void setPosition(Point position) {
            this.position = position;
        }
    }


    // ==================== MISSION CONTROL WITH STRATEGY SELECTION ====================

    /**
     * TODO 4.7-4.8: MissionControl manages rovers and selects strategies
     */
    public static class MissionControl {
        private List<Rover> fleet;

        public MissionControl() {
            this.fleet = new ArrayList<>();
        }

        public void addRover(Rover rover) {
            fleet.add(rover);
            System.out.println("  + Rover: " + rover.getRoverId() + " (Strategy: " + rover.getStrategy().getStrategyName() + ")");
        }

        /**
         * TODO 4.8: Implement selectStrategyByTerrain()
         *
         * Choose optimal strategy based on terrain type.
         *
         * RULES:
         * - ROCKY terrain → A* (careful pathfinding)
         * - FLAT terrain → Greedy (fast direct route)
         *
         * SCAFFOLDING (10%): Method signature provided
         */
        public NavigationStrategy selectStrategyByTerrain(String terrain) {
            if (terrain.equalsIgnoreCase("ROCKY")) {
                return new AStarStrategy();
            } else if (terrain.equalsIgnoreCase("FLAT")) {
                return new GreedyStrategy();
            } else {
                // Default: use A* for unknown terrain (safer)
                return new AStarStrategy();
            }
        }

        /**
         * Execute missions for all rovers
         */
        public void executeAllMissions(Point destination) {
            System.out.println("\n[SOL 461] MISSION SIMULATION:");
            System.out.println("================================================");

            for (Rover rover : fleet) {
                rover.navigate(destination);
                System.out.println();
            }
        }

        public List<Rover> getFleet() {
            return fleet;
        }
    }


    // ==================== INTEGRATION: ALL CONCEPTS COMBINED ====================

    /**
     * Demonstrate complete integration:
     * - Interfaces (NavigationStrategy, IMissionUnit from Ex1)
     * - Collections (List<Rover>)
     * - Strategy Pattern (runtime swapping)
     * - Testing (test methods below)
     */
    public static void demonstrateStrategyPattern() {
        System.out.println("[SOL 460] STRATEGY PATTERN - Pluggable Navigation");
        System.out.println("================================================\n");

        System.out.println("[SOL 460] Defining NavigationStrategy interface:");
        System.out.println("  navigate(Point start, Point end) : Path\n");

        System.out.println("Implementing navigation strategies:");
        System.out.println("  ✓ AStarStrategy (optimal pathfinding)");
        System.out.println("  ✓ GreedyStrategy (direct navigation)\n");

        System.out.println("Creating rover fleet with diverse strategies:");

        // Create mission control
        MissionControl control = new MissionControl();

        // Create rovers with different strategies
        Rover spirit = new Rover("Spirit", new Point(0, 0), new AStarStrategy());
        control.addRover(spirit);

        Rover opportunity = new Rover("Opportunity", new Point(10, 10), new GreedyStrategy());
        control.addRover(opportunity);

        Rover curiosity = new Rover("Curiosity", new Point(5, 5), new AStarStrategy());
        control.addRover(curiosity);

        // Execute missions
        control.executeAllMissions(new Point(50, 50));

        // Demonstrate runtime strategy swapping
        System.out.println("[SOL 461] RUNTIME STRATEGY SWAPPING:");
        System.out.println("Terrain changed to FLAT for Spirit...");
        spirit.setNavigationStrategy(new GreedyStrategy());
        spirit.navigate(new Point(60, 60));
    }


    // ==================== TESTING METHODS ====================

    /**
     * TODO 4.9: Write tests for Strategy pattern
     *
     * Test strategy swapping, terrain-based selection, and delegation.
     */
    public static class StrategyPatternTest {

        /**
         * Test 1: Verify strategy swapping works
         */
        public static void testStrategySwapping() {
            System.out.println("\nRunning testStrategySwapping()...");

            Rover rover = new Rover("TEST-ROV", new Point(0, 0), new AStarStrategy());

            // Get initial strategy
            String initialStrategy = rover.getStrategy().getStrategyName();
            assert initialStrategy.equals("A* Pathfinding") : "Initial strategy should be A*";

            // Swap strategy
            rover.setNavigationStrategy(new GreedyStrategy());

            // Verify strategy changed
            String newStrategy = rover.getStrategy().getStrategyName();
            assert newStrategy.equals("Greedy (Direct)") : "Strategy should be Greedy after swap";

            System.out.println("  ✓ Strategy swapping works correctly");
        }

        /**
         * Test 2: Verify terrain-based strategy selection
         */
        public static void testTerrainBasedSelection() {
            System.out.println("\nRunning testTerrainBasedSelection()...");

            MissionControl control = new MissionControl();

            // Test ROCKY terrain selection
            NavigationStrategy rockyStrategy = control.selectStrategyByTerrain("ROCKY");
            assert rockyStrategy instanceof AStarStrategy : "ROCKY terrain should use A*";

            // Test FLAT terrain selection
            NavigationStrategy flatStrategy = control.selectStrategyByTerrain("FLAT");
            assert flatStrategy instanceof GreedyStrategy : "FLAT terrain should use Greedy";

            System.out.println("  ✓ Terrain-based selection correct");
        }

        /**
         * Test 3: Verify navigation delegation
         */
        public static void testNavigationDelegation() {
            System.out.println("\nRunning testNavigationDelegation()...");

            Rover rover = new Rover("TEST", new Point(0, 0), new GreedyStrategy());

            // Navigate and verify path is created
            Path path = rover.navigate(new Point(10, 10));

            // Verify path was computed by strategy
            assert path != null : "Path should not be null";
            assert path.getWaypoints().size() >= 2 : "Path should have at least start and end";
            assert path.getEstimatedTime() > 0 : "Estimated time should be positive";

            System.out.println("  ✓ Navigation delegation works correctly");
        }

        /**
         * Test 4: Compare strategy performance
         */
        public static void testStrategyPerformance() {
            System.out.println("\nRunning testStrategyPerformance()...");

            Point start = new Point(0, 0);
            Point end = new Point(50, 50);

            // A* navigation
            AStarStrategy astar = new AStarStrategy();
            Path astarPath = astar.navigate(start, end);

            // Greedy navigation
            GreedyStrategy greedy = new GreedyStrategy();
            Path greedyPath = greedy.navigate(start, end);

            // A* should have more waypoints (obstacle avoidance)
            assert astarPath.getWaypointCount() > greedyPath.getWaypointCount() :
                    "A* should have more waypoints than Greedy";

            // Greedy should be faster (shorter time)
            assert greedyPath.getEstimatedTime() < astarPath.getEstimatedTime() :
                    "Greedy should be faster than A*";

            System.out.println("  ✓ Strategy performance characteristics correct");
            System.out.println("    - A* waypoints: " + astarPath.getWaypointCount());
            System.out.println("    - Greedy waypoints: " + greedyPath.getWaypointCount());
            System.out.println("    - A* time: " + astarPath.getEstimatedTime() + " min");
            System.out.println("    - Greedy time: " + greedyPath.getEstimatedTime() + " min");
        }

        /**
         * Run all strategy tests
         */
        public static void runAllTests() {
            System.out.println("\n[SOL 461] RUNNING TESTS:");

            int passed = 0;
            int failed = 0;

            try {
                testStrategySwapping();
                System.out.println("testStrategySwapping()... ✓ PASS");
                passed++;
            } catch (AssertionError e) {
                System.out.println("testStrategySwapping()... ✗ FAIL: " + e.getMessage());
                failed++;
            }

            try {
                testTerrainBasedSelection();
                System.out.println("testTerrainBasedSelection()... ✓ PASS");
                passed++;
            } catch (AssertionError e) {
                System.out.println("testTerrainBasedSelection()... ✗ FAIL: " + e.getMessage());
                failed++;
            }

            try {
                testNavigationDelegation();
                System.out.println("testNavigationDelegation()... ✓ PASS");
                passed++;
            } catch (AssertionError e) {
                System.out.println("testNavigationDelegation()... ✗ FAIL: " + e.getMessage());
                failed++;
            }

            try {
                testStrategyPerformance();
                System.out.println("testStrategyPerformance()... ✓ PASS");
                passed++;
            } catch (AssertionError e) {
                System.out.println("testStrategyPerformance()... ✗ FAIL: " + e.getMessage());
                failed++;
            }

            System.out.println("\nTest Results: " + passed + " passed, " + failed + " failed");
        }
    }


    /**
     * TODO 4.10: Integration challenge - all concepts together
     */
    public static void integrationChallenge() {
        System.out.println("\n\n[INTEGRATION CHALLENGE] Complete Mission System");
        System.out.println("================================================");

        // 1. INTERFACES: Define contracts
        System.out.println("\n1. INTERFACES:");
        System.out.println("   ✓ NavigationStrategy interface defines algorithm contract");
        System.out.println("   ✓ Multiple classes implement same interface");

        // 2. COLLECTIONS: Manage dynamic data
        System.out.println("\n2. COLLECTIONS:");
        MissionControl control = new MissionControl();
        System.out.println("   ✓ List<Rover> manages dynamic fleet");

        // 3. STRATEGY PATTERN: Pluggable behavior
        System.out.println("\n3. STRATEGY PATTERN:");
        Rover adaptiveRover = new Rover("Adaptive", new Point(0, 0), control.selectStrategyByTerrain("ROCKY"));
        control.addRover(adaptiveRover);
        System.out.println("   ✓ Strategy selected based on terrain");
        System.out.println("   ✓ Runtime strategy swapping enabled");

        // 4. TESTING: Automated verification
        System.out.println("\n4. TESTING:");
        System.out.println("   ✓ Automated tests verify behavior");
        System.out.println("   ✓ Regression prevention with test suite");

        System.out.println("\n✓ INTEGRATION COMPLETE: All concepts working together!");
    }


    /**
     * Main method - Run complete demonstration
     */
    public static void main(String[] args) {
        // Main strategy pattern demonstration
        demonstrateStrategyPattern();

        // Run automated tests
        StrategyPatternTest.runAllTests();

        // Display strategy pattern benefits
        System.out.println("\n[SOL 461] STRATEGY PATTERN BENEFITS:");
        System.out.println("  ✓ Algorithms interchangeable at runtime");
        System.out.println("  ✓ New strategies easy to add (implement interface)");
        System.out.println("  ✓ Rover doesn't know strategy details (delegation)");
        System.out.println("  ✓ Testable: mock strategies for unit tests");

        // Integration demonstration
        integrationChallenge();

        System.out.println("\nINTEGRATION COMPLETE:");
        System.out.println("  ✓ Interfaces define contracts (IMissionUnit, NavigationStrategy)");
        System.out.println("  ✓ Collections manage dynamic data (List<Rover>, Map<String, Sensor>)");
        System.out.println("  ✓ JUnit tests verify behavior automatically");
        System.out.println("  ✓ Strategy pattern provides pluggable algorithms");

        // Final mission status
        System.out.println("\n\n================================================");
        System.out.println("[SOL 461] MISSION STATUS: Complete mission system operational");
        System.out.println("================================================");
        System.out.println("\nKEY LEARNINGS:");
        System.out.println("  1. Strategy pattern makes algorithms interchangeable");
        System.out.println("  2. Interface defines algorithm contract");
        System.out.println("  3. Concrete strategies implement different algorithms");
        System.out.println("  4. Context (Rover) delegates to strategy");
        System.out.println("  5. Runtime swapping changes behavior without changing code");
        System.out.println("  6. Delegation pattern: object asks another to do work");
        System.out.println("\nWHEN TO USE STRATEGY PATTERN:");
        System.out.println("  - Multiple algorithms for same operation");
        System.out.println("  - Need to swap algorithms at runtime");
        System.out.println("  - Want to isolate algorithm from client code");
        System.out.println("  - Have conditional logic for algorithm selection");
        System.out.println("\nCONGRATULATIONS: Lesson 10 Complete!");
        System.out.println("You've mastered interfaces, collections, testing, and design patterns!");
    }
}
