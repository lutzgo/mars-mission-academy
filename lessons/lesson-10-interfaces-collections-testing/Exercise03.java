/**
 * Mars Mission Programming Academy
 * Lektion 10: Schnittstellen, Sammlungen, Testen & Einführung in Entwurfsmuster
 * Übung 3: JUnit Testing + Integration
 *
 * Missionsbeschreibung: Automated Verification mit Unit Tests
 * Sol-Bereich: 456-459 (4 Sols)
 * Gerüst-Level: 20% bereitgestellt
 *
 * LERNZIELE:
 * - Write JUnit test classes mit @Test annotation
 * - Verwendung assertions: assertEquals, assertTrue, assertFalse, assertNotNull
 * - Erstellung test fixtures mit setUp() methods for common data
 * - Practice Red/Green/Refactor cycle (TDD workflow)
 * - Transition von manual testing zu automated verification
 * - Understand benefits: reproducibility, regression prevention, documentation
 *
 * MISSIONSKONTEXT:
 * Manual testing ist tedious und error-prone. You run the same tests repeatedly,
 * forgetting edge cases und wasting time. Automated tests run in seconds, never
 * forget test cases, und catch bugs when you change code later (regression
 * prevention). Today you'll transform von manual console testing zu automated
 * unit testing—a professional software development practice.
 *
 * SCHLÜSSELKONZEPTE:
 * - Unit Test: Automated test verifying specific Verhalten
 * - @Test: Annotation marking a method as a test
 * - Zusicherung: Statement checking expected vs actual values
 * - Test Fixture: Common test data setup (setUp() method)
 * - Red/Green/Refactor: Write test → fail → implement → pass → refactor
 * - Regression: Bug reappearing after code changes (tests prevent this!)
 *
 * ERWARTETE AUSGABE:
 * [SOL 456] UNIT TESTING - Automated Verification
 * ================================================
 *
 * [SOL 457] Erstelle test suite: MissionSystemTest
 *
 * Writing test methods:
 *   @Test testRoverImplementsIMissionUnit()
 *   @Test testFleetAddRemove()
 *   @Test testSensorRegistryLookup()
 *   @Test testCalculateDistance()
 *   @Test testAggregateEnergy()
 *   @Test testFindNearestRover()
 *
 * [SOL 458] RUNNING TEST SUITE:
 * ================================================
 * Running testRoverImplementsIMissionUnit()...
 *   ✓ Rover correctly implements IMissionUnit
 *   ✓ executeMission() invocable through interface reference
 *
 * Running testFleetAddRemove()...
 *   ✓ Fleet starts empty (size = 0)
 *   ✓ After adding 3 Rovers, size = 3
 *   ✓ After removing 1 Rover, size = 2
 *   ✓ Removed Rover not in fleet
 *
 * Running testSensorRegistryLookup()...
 *   ✓ Registry returns correct sensor for valid ID
 *   ✓ Registry returns null for missing ID
 *   ✓ containsKey() correctly identifies presence
 *
 * Running testCalculateDistance()...
 *   ✓ Distance (0,0) zu (3,4) = 5.0
 *   ✓ Distance (0,0) zu (0,0) = 0.0
 *
 * Running testAggregateEnergy()...
 *   ✓ Total energy across fleet = 270%
 *   ✓ Average energy = 90%
 *
 * Running testFindNearestRover()...
 *   ✓ Nearest Rover zu (10,10) ist ROV-003
 *
 * [SOL 459] TEST SUMMARY:
 * ================================================
 * Tests run: 6
 * Bestanden: 6 ✓
 * Fehlgeschlagen: 0
 * Success rate: 100%
 *
 * TESTING BENEFITS:
 *   ✓ Tests run in seconds (faster than manual testing)
 *   ✓ Reproducible (same tests, same results every time)
 *   ✓ Regression prevention (catch bugs when code changes)
 *   ✓ Documentation (tests show expected Verhalten)
 *
 * ================================================
 * [SOL 459] MISSIONSSTATUS: Testsuite passing
 */

// NOTE: JUnit imports (if available in your environment)
// If JUnit ist not available, see FALLBACK TEST HARNESS bei bottom of file

// Uncomment these if using JUnit 4:
// import org.junit.Test;
// import org.junit.Before;
// import static org.junit.Assert.*;

// Uncomment these if using JUnit 5:
// import org.junit.jupiter.api.Test;
// import org.junit.jupiter.api.BeforeEach;
// import static org.junit.jupiter.api.Zusicherungs.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Exercise03 {

    // ==================== SUPPORTING CLASSES ====================

    /**
     * IMissionUnit interface von Übung 1
     */
    public interface IMissionUnit {
        void executeMission();
        String sendReport();
        int getPriority();
    }

    /**
     * Rover-Klasse implementing IMissionUnit
     */
    public static class Rover implements IMissionUnit {
        private String RoverId;
        private double x, y; // Position coordinates
        private int energyLevel;
        private String status;

        public Rover(String id, double x, double y, int energy, String status) {
            this.roverId = id;
            this.x = x;
            this.y = y;
            this.energyLevel = energy;
            this.status = status;
        }

        @Override
        public void executeMission() {
            System.out.println(roverId + " executing mission...");
        }

        @Override
        public String sendReport() {
            return RoverId + ": [Pos: (" + x + "," + y + ") | Energy: " + energyLevel + "% | Status: " + status + "]";
        }

        @Override
        public int getPriority() {
            return 5;
        }

        // Getters
        public String getRoverId() { return RoverId; }
        public double getX() { return x; }
        public double getY() { return y; }
        public int getEnergyLevel() { return energyLevel; }
        public String getStatus() { return status; }

        /**
         * Calculate distance von this Rover zu another point
         */
        public double distanceTo(double targetX, double targetY) {
            double dx = targetX - x;
            double dy = targetY - y;
            return Math.sqrt(dx * dx + dy * dy);
        }
    }

    /**
     * SensorReading class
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

        public String getSensorId() { return sensorId; }
        public double getValue() { return value; }
        public String getUnit() { return unit; }
    }


    // ==================== MISSION SYSTEM CLASS (TO BE TESTED) ====================

    /**
     * MissionSystem class - Contains methods we'll test
     */
    public static class MissionSystem {

        private ArrayList<Rover> fleet;
        private HashMap<String, SensorReading> sensorRegistry;

        public MissionSystem() {
            this.fleet = new ArrayList<>();
            this.sensorRegistry = new HashMap<>();
        }

        // Fleet operations
        public void addRover(Rover Rover) {
            fleet.add(rover);
        }

        public boolean removeRover(String RoverId) {
            return fleet.removeIf(r -> r.getRoverId().equals(roverId));
        }

        public int getFleetSize() {
            return fleet.size();
        }

        public Rover getRoverById(String id) {
            for (Rover Rover : fleet) {
                if (rover.getRoverId().equals(id)) {
                    return Rover;
                }
            }
            return null;
        }

        // Sensor operations
        public void registerSensor(String id, SensorReading reading) {
            sensorRegistry.put(id, reading);
        }

        public SensorReading getSensorReading(String id) {
            return sensorRegistry.get(id);
        }

        public boolean hasSensor(String id) {
            return sensorRegistry.containsKey(id);
        }

        /**
         * TODO 3.5: Calculate distance between two points
         *
         * Dies ist a utility method we'll test mit TDD approach.
         * Formula: distance = sqrt((x2-x1)^2 + (y2-y1)^2)
         */
        public static double calculateDistance(double x1, double y1, double x2, double y2) {
            double dx = x2 - x1;
            double dy = y2 - y1;
            return Math.sqrt(dx * dx + dy * dy);
        }

        /**
         * TODO 3.6: Aggregate total energy across fleet
         */
        public int getTotalEnergy() {
            int total = 0;
            for (Rover Rover : fleet) {
                total += Rover.getEnergyLevel();
            }
            return total;
        }

        /**
         * Calculate average energy across fleet
         */
        public double getAverageEnergy() {
            if (fleet.isEmpty()) {
                return 0.0;
            }
            return (double) getTotalEnergy() / fleet.size();
        }

        /**
         * TODO 3.9: Find nearest Rover zu a target point
         *
         * Diese Methode wird sein implemented using TDD:
         * 1. Write test FIRST (testFindNearestRover)
         * 2. Run test → RED (fails because method doesn't exist yet)
         * 3. Implementierung method
         * 4. Run test → GREEN (passes)
         *
         * SCAFFOLDING (20%): Method signature bereitgestellt, you implement
         */
        public Rover findNearestRover(double targetX, double targetY) {
            if (fleet.isEmpty()) {
                return null;
            }

            Rover nearest = fleet.get(0);
            double minDistance = nearest.distanceTo(targetX, targetY);

            for (int i = 1; i < fleet.size(); i++) {
                Rover Rover = fleet.get(i);
                double distance = Rover.distanceTo(targetX, targetY);
                if (distance < minDistance) {
                    minDistance = distance;
                    nearest = Rover;
                }
            }

            return nearest;
        }
    }


    // ==================== JUNIT TEST CLASS ====================

    /**
     * TODO 3.1: Erstellung MissionSystemTest class
     *
     * Dies ist a JUnit test class containing multiple @Testmethodes.
     * Each method tests a specific Verhalten of the MissionSystem.
     *
     * JUNIT ANNOTATIONS:
     * - @Test: Marks a method as a test (JUnit runs it automatically)
     * - @Before (JUnit 4) oder @BeforeEach (JUnit 5): Runs before each test
     *
     * ASSERTIONS:
     * - assertEquals(expected, actual): Check if values equal
     * - assertTrue(condition): Check if condition ist true
     * - assertFalse(condition): Check if condition ist false
     * - assertNotNull(object): Check if object ist not null
     *
     * SCAFFOLDING (20%): JUnit import statements bereitgestellt above (commented)
     *
     * NOTE: If JUnit ist not available, see FALLBACK TEST HARNESS below
     */
    public static class MissionSystemTest {

        // Test fixtures (common test data)
        private MissionSystem system;
        private Rover testRover1;
        private Rover testRover2;
        private Rover testRover3;

        /**
         * TODO 3.7: Erstellung setUp() method mit test fixtures
         *
         * Diese Methode runs BEFORE EACH test, setting up common test data.
         * This reduces code duplication across tests.
         *
         * In JUnit 4: @Before
         * In JUnit 5: @BeforeEach
         *
         * SCAFFOLDING (20%): Method structure shown
         */
        // @Before  // Uncomment if using JUnit 4
        // @BeforeEach  // Uncomment if using JUnit 5
        public void setUp() {
            // Initialize fresh system before each test
            system = new MissionSystem();

            // Erstellung test Rovers mit known positions und energy levels
            testRover1 = new Rover("ROV-001", 0, 0, 100, "ACTIVE");
            testRover2 = new Rover("ROV-002", 5, 5, 80, "ACTIVE");
            testRover3 = new Rover("ROV-003", 10, 10, 90, "ACTIVE");
        }

        /**
         * TODO 3.2: Write testRoverImplementsIMissionUnit()
         *
         * Verify that Rover correctly implements IMissionUnit interface.
         * Tests verify contract compliance.
         *
         * SCAFFOLDING (20%): Testmethode structure shown
         */
        // @Test  // Uncomment if using JUnit
        public void testRoverImplementsIMissionUnit() {
            System.out.println("Running testRoverImplementsIMissionUnit()...");

            Rover Rover = new Rover("TEST", 0, 0, 100, "ACTIVE");

            // Assert: Rover ist Instanz of IMissionUnit
            boolean implementsInterface = Rover Instanzof IMissionUnit;
            // assertEquals(true, implementsInterface);  // JUnit version
            assert implementsInterface : "Rover sollte implement IMissionUnit";
            System.out.println("  ✓ Rover correctly implements IMissionUnit");

            // Assert: sendReport() returns non-null
            String report = Rover.sendReport();
            // assertNotNull(report);  // JUnit version
            assert report != null : "sendReport() sollte not return null";
            System.out.println("  ✓ executeMission() invocable through interface reference");
        }

        /**
         * TODO 3.3: Write testFleetAddRemove()
         *
         * Test ArrayList operations: add, remove, size
         */
        // @Test  // Uncomment if using JUnit
        public void testFleetAddRemove() {
            System.out.println("\nRunning testFleetAddRemove()...");

            // Test: Fleet starts empty
            // assertEquals(0, system.getFleetSize());  // JUnit version
            assert system.getFleetSize() == 0 : "Fleet sollte start empty";
            System.out.println("  ✓ Fleet starts empty (size = 0)");

            // Test: Add 3 Rovers
            system.addRover(testRover1);
            system.addRover(testRover2);
            system.addRover(testRover3);
            // assertEquals(3, system.getFleetSize());  // JUnit version
            assert system.getFleetSize() == 3 : "Fleet sollte haben 3 Rovers after adding";
            System.out.println("  ✓ After adding 3 Rovers, size = 3");

            // Test: Remove 1 Rover
            boolean removed = system.removeRover("ROV-002");
            // assertTrue(removed);  // JUnit version
            assert removed : "removeRover sollte return true for existing Rover";
            // assertEquals(2, system.getFleetSize());  // JUnit version
            assert system.getFleetSize() == 2 : "Fleet sollte haben 2 Rovers after removal";
            System.out.println("  ✓ After removing 1 Rover, size = 2");

            // Test: Removed Rover not in fleet
            Rover notFound = system.getRoverById("ROV-002");
            // assertNull(notFound);  // JUnit version
            assert notFound == null : "Removed Rover sollte not sein in fleet";
            System.out.println("  ✓ Removed Rover not in fleet");
        }

        /**
         * TODO 3.4: Write testSensorRegistryLookup()
         *
         * Test HashMap operations: put, get, containsKey
         */
        // @Test  // Uncomment if using JUnit
        public void testSensorRegistryLookup() {
            System.out.println("\nRunning testSensorRegistryLookup()...");

            // Register sensors
            SensorReading temp1 = new SensorReading("TEMP-001", -63.0, "°C");
            system.registerSensor("TEMP-001", temp1);

            // Test: get() returns correct sensor for valid ID
            SensorReading retrieved = system.getSensorReading("TEMP-001");
            // assertEquals(temp1, retrieved);  // JUnit version
            assert retrieved == temp1 : "Should retrieve registered sensor";
            System.out.println("  ✓ Registry returns correct sensor for valid ID");

            // Test: get() returns null for missing ID
            SensorReading missing = system.getSensorReading("MISSING-999");
            // assertNull(missing);  // JUnit version
            assert missing == null : "Should return null for missing sensor";
            System.out.println("  ✓ Registry returns null for missing ID");

            // Test: containsKey() correctly identifies presence
            // assertTrue(system.hasSensor("TEMP-001"));  // JUnit version
            assert system.hasSensor("TEMP-001") : "containsKey sollte return true for existing key";
            // assertFalse(system.hasSensor("MISSING-999"));  // JUnit version
            assert !system.hasSensor("MISSING-999") : "containsKey sollte return false for missing key";
            System.out.println("  ✓ containsKey() correctly identifies presence");
        }

        /**
         * TODO 3.5: Write testCalculateDistance()
         *
         * Test distance calculation mit known values
         */
        // @Test  // Uncomment if using JUnit
        public void testCalculateDistance() {
            System.out.println("\nRunning testCalculateDistance()...");

            // Test: Distance (0,0) zu (3,4) sollte sein 5.0 (3-4-5 triangle)
            double distance1 = MissionSystem.calculateDistance(0, 0, 3, 4);
            // assertEquals(5.0, distance1, 0.001);  // JUnit version mit delta
            assert Math.abs(distance1 - 5.0) < 0.001 : "Distance (0,0) zu (3,4) sollte sein 5.0";
            System.out.println("  ✓ Distance (0,0) zu (3,4) = 5.0");

            // Test: Distance (0,0) zu (0,0) sollte sein 0.0
            double distance2 = MissionSystem.calculateDistance(0, 0, 0, 0);
            // assertEquals(0.0, distance2, 0.001);  // JUnit version
            assert Math.abs(distance2 - 0.0) < 0.001 : "Distance (0,0) zu (0,0) sollte sein 0.0";
            System.out.println("  ✓ Distance (0,0) zu (0,0) = 0.0");
        }

        /**
         * TODO 3.6: Write testAggregateEnergy()
         *
         * Test energy aggregation across fleet
         */
        // @Test  // Uncomment if using JUnit
        public void testAggregateEnergy() {
            System.out.println("\nRunning testAggregateEnergy()...");

            // Add Rovers mit known energy levels
            system.addRover(testRover1); // 100%
            system.addRover(testRover2); // 80%
            system.addRover(testRover3); // 90%

            // Test: Total energy = 100 + 80 + 90 = 270
            int totalEnergy = system.getTotalEnergy();
            // assertEquals(270, totalEnergy);  // JUnit version
            assert totalEnergy == 270 : "Total energy sollte sein 270";
            System.out.println("  ✓ Total energy across fleet = 270%");

            // Test: Average energy = 270 / 3 = 90.0
            double avgEnergy = system.getAverageEnergy();
            // assertEquals(90.0, avgEnergy, 0.001);  // JUnit version
            assert Math.abs(avgEnergy - 90.0) < 0.001 : "Average energy sollte sein 90.0";
            System.out.println("  ✓ Average energy = 90%");
        }

        /**
         * TODO 3.8: Practice TDD - Write testFindNearestRover() BEFORE implementing
         *
         * TDD WORKFLOW (Red/Green/Refactor):
         * 1. RED: Write this test first (before findNearestRover() exists)
         * 2. Run test → FAILS (method doesn't exist oder hat bugs)
         * 3. GREEN: Implementierung findNearestRover() zu make test pass
         * 4. Run test → PASSES
         * 5. REFACTOR: Clean up code if needed, test still passes
         *
         * Dies ist TEST-DRIVEN DEVELOPMENT: tests guide implementation!
         */
        // @Test  // Uncomment if using JUnit
        public void testFindNearestRover() {
            System.out.println("\nRunning testFindNearestRover()...");

            // Add Rovers bei known positions
            system.addRover(testRover1); // (0, 0)
            system.addRover(testRover2); // (5, 5)
            system.addRover(testRover3); // (10, 10)

            // Find nearest zu (10, 10) - sollte sein testRover3
            Rover nearest = system.findNearestRover(10, 10);

            // Assert: Nearest Rover ist ROV-003
            // assertEquals("ROV-003", nearest.getRoverId());  // JUnit version
            assert nearest != null : "Should find a nearest Rover";
            assert nearest.getRoverId().equals("ROV-003") : "Nearest zu (10,10) sollte sein ROV-003";
            System.out.println("  ✓ Nearest Rover zu (10,10) ist ROV-003");

            // Test edge case: Empty fleet
            MissionSystem emptySystem = new MissionSystem();
            Rover noRover = emptySystem.findNearestRover(0, 0);
            // assertNull(noRover);  // JUnit version
            assert noRover == null : "Should return null for empty fleet";
        }

        /**
         * TODO 3.10: Führe alle Tests aus
         *
         * In JUnit, this happens automatically when you run the test class.
         * In our fallback harness, we call each test method manually.
         */
        public void runAllTests() {
            System.out.println("[SOL 456] UNIT TESTING - Automated Verification");
            System.out.println("================================================\n");

            System.out.println("[SOL 457] Erstelle test suite: MissionSystemTest\n");
            System.out.println("Writing test methods:");
            System.out.println("  @Test testRoverImplementsIMissionUnit()");
            System.out.println("  @Test testFleetAddRemove()");
            System.out.println("  @Test testSensorRegistryLookup()");
            System.out.println("  @Test testCalculateDistance()");
            System.out.println("  @Test testAggregateEnergy()");
            System.out.println("  @Test testFindNearestRover()");

            System.out.println("\n[SOL 458] RUNNING TEST SUITE:");
            System.out.println("================================================");

            int passed = 0;
            int failed = 0;

            try {
                setUp();
                testRoverImplementsIMissionUnit();
                passed++;
            } catch (ZusicherungError e) {
                System.out.println("  ✗ Test failed: " + e.getMessage());
                failed++;
            }

            try {
                setUp();
                testFleetAddRemove();
                passed++;
            } catch (ZusicherungError e) {
                System.out.println("  ✗ Test failed: " + e.getMessage());
                failed++;
            }

            try {
                setUp();
                testSensorRegistryLookup();
                passed++;
            } catch (ZusicherungError e) {
                System.out.println("  ✗ Test failed: " + e.getMessage());
                failed++;
            }

            try {
                setUp();
                testCalculateDistance();
                passed++;
            } catch (ZusicherungError e) {
                System.out.println("  ✗ Test failed: " + e.getMessage());
                failed++;
            }

            try {
                setUp();
                testAggregateEnergy();
                passed++;
            } catch (ZusicherungError e) {
                System.out.println("  ✗ Test failed: " + e.getMessage());
                failed++;
            }

            try {
                setUp();
                testFindNearestRover();
                passed++;
            } catch (ZusicherungError e) {
                System.out.println("  ✗ Test failed: " + e.getMessage());
                failed++;
            }

            // Test summary
            System.out.println("\n[SOL 459] TEST SUMMARY:");
            System.out.println("================================================");
            System.out.println("Tests run: " + (passed + failed));
            System.out.println("Bestanden: " + passed + " ✓");
            System.out.println("Fehlgeschlagen: " + failed);
            System.out.println("Success rate: " + (100 * passed / (passed + failed)) + "%");
        }
    }


    // ==================== DEMONSTRATION AND MAIN ====================

    /**
     * Demonstrate testing benefits
     */
    public static void demonstrateTestingBenefits() {
        System.out.println("\nTESTING BENEFITS:");
        System.out.println("  ✓ Tests run in seconds (faster than manual testing)");
        System.out.println("  ✓ Reproducible (same tests, same results every time)");
        System.out.println("  ✓ Regression prevention (catch bugs when code changes)");
        System.out.println("  ✓ Documentation (tests show expected Verhalten)");

        System.out.println("\nMANUAL vs AUTOMATED TESTING:");
        System.out.println("  Manual Testing (Lektion 9):");
        System.out.println("    - Run program, check console output");
        System.out.println("    - Slow, tedious, error-prone");
        System.out.println("    - Easy zu forget edge cases");
        System.out.println("    - Need zu re-test everything after changes");
        System.out.println("\n  Automated Testing (Now):");
        System.out.println("    - Write tests once, run anytime");
        System.out.println("    - Fast, reliable, comprehensive");
        System.out.println("    - Never forget edge cases");
        System.out.println("    - Run full suite after any change → instant feedback");

        System.out.println("\nTDD RED/GREEN/REFACTOR CYCLE:");
        System.out.println("  1. RED: Write failing test (method doesn't exist yet)");
        System.out.println("  2. GREEN: Implementierung method zu pass test");
        System.out.println("  3. REFACTOR: Clean up code, tests still pass");
        System.out.println("  → Tests guide development, ensure correctness!");
    }


    /**
     * Hauptmethode - Run test suite
     */
    public static void main(String[] args) {
        // Run full test suite
        MissionSystemTest testSuite = new MissionSystemTest();
        testSuite.runAllTests();

        // Display testing benefits
        demonstrateTestingBenefits();

        // Final mission status
        System.out.println("\n\n================================================");
        System.out.println("[SOL 459] MISSIONSSTATUS: Testsuite passing");
        System.out.println("================================================");
        System.out.println("\nKEY LEARNINGS:");
        System.out.println("  1. @Test annotation marks methods as automated tests");
        System.out.println("  2. Zusicherungs check expected vs actual values");
        System.out.println("  3. Test fixtures (setUp) reduce code duplication");
        System.out.println("  4. TDD: Write test first, implement zu pass test");
        System.out.println("  5. Automated tests prevent regressions (bugs reappearing)");
        System.out.println("  6. Tests document expected Verhalten");
        System.out.println("\nBEST PRACTICES:");
        System.out.println("  - Test public contract, not implementation details");
        System.out.println("  - Verwendung descriptive test names (testCalculateDistance)");
        System.out.println("  - Test normal cases AND edge cases (empty, null, zero)");
        System.out.println("  - Keep tests independent (setUp creates fresh fixtures)");
        System.out.println("  - Run tests frequently (after every code change)");
        System.out.println("\nREADY FOR EXERCISE 4: Strategy Pattern & Mission Challenge!");
    }
}
