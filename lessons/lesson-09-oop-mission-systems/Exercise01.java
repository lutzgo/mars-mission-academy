/**
 * Mars Mission Programming Academy
 * Lesson 9: Object-Oriented Programming (Building Mission Systems)
 * Exercise 1: Rover Sensor Module - Classes & Encapsulation
 *
 * Mission Brief: Designing a Rover Class with Intelligent State Management
 * Sol Range: 359-380 (22 Sols)
 * Scaffolding Level: 60% provided
 *
 * LEARNING OBJECTIVES:
 * - Define a class with private fields, public methods, and constructors
 * - Understand the difference between classes (blueprints) and objects (instances)
 * - Implement encapsulation using private fields and public getters/setters
 * - Create objects using constructors and invoke methods
 * - Apply validation in setters to protect data integrity
 * - Use BlueJ object bench for interactive object creation and testing
 *
 * MISSION CONTEXT:
 * Your Mars rover needs a software blueprint that defines its capabilities and state.
 * The Rover class will encapsulate sensor data and provide controlled access through
 * public methods. This protects data integrity and creates a clean interface.
 *
 * KEY CONCEPTS:
 * - Class: A blueprint defining fields (data) and methods (behavior)
 * - Object: A specific instance created from a class
 * - Encapsulation: Hiding internal details, exposing only what's necessary
 * - Constructor: Special method to initialize object fields
 * - this: Keyword referring to the current object instance
 *
 * EXPECTED OUTPUT:
 * [SOL 359] ROVER SENSOR MODULE - Classes & Encapsulation
 * ================================================
 * Creating Rover instance: Spirit
 *
 * [SOL 361] Initial Status:
 *   Rover ID: Spirit
 *   Energy Level: 100%
 *   Location: Base Camp Alpha
 *   Operational Status: ACTIVE
 *
 * [SOL 365] Executing move() command...
 *   Moving to Exploration Zone Delta...
 *   Energy consumption: 15%
 *   New energy level: 85%
 *
 * [SOL 370] Executing recharge() command...
 *   Solar panels deployed...
 *   Energy restored: +20%
 *   New energy level: 100%
 *
 * [SOL 375] ENCAPSULATION TEST:
 *   - Private fields cannot be accessed directly (compiler error)
 *   - Must use getters/setters for controlled access
 *   - Setters validate input (negative energy rejected)
 *
 * ================================================
 * [SOL 380] MISSION STATUS: Rover class designed and tested
 */

public class Exercise01 {

    /**
     * Rover class - Represents a Mars exploration rover with sensor data
     *
     * This class demonstrates the fundamental OOP concepts:
     * - Encapsulation: Private fields protect data integrity
     * - Constructor: Initializes object state
     * - Methods: Provide controlled access and behavior
     */
    public static class Rover {

        // ==================== FIELDS (Private for Encapsulation) ====================

        // TODO 1.1: Define private fields for rover properties
        // These fields are PRIVATE - they cannot be accessed directly from outside the class
        // This protects data integrity and forces controlled access through methods

        private String roverId;           // Unique identifier for this rover
        private int energyLevel;          // Current energy level (0-100%)
        private String location;          // Current location description
        private String operationalStatus; // Current operational status (ACTIVE, STANDBY, MAINTENANCE)


        // ==================== CONSTRUCTOR ====================

        /**
         * Constructor - Initializes a new Rover object
         *
         * TODO 1.2: Implement constructor to initialize all fields
         *
         * A constructor has the same name as the class and no return type.
         * It's called automatically when you create a new object with 'new Rover(...)'.
         *
         * @param id     Unique rover identifier
         * @param energy Initial energy level (0-100)
         * @param loc    Initial location
         * @param status Initial operational status
         */
        public Rover(String id, int energy, String loc, String status) {
            // Validate parameters before initializing
            if (id == null || id.isEmpty()) {
                System.out.println("ERROR: Rover ID cannot be null or empty. Using default.");
                this.roverId = "UNKNOWN";
            } else {
                this.roverId = id;
            }

            // Validate energy level (must be 0-100)
            if (energy < 0) {
                System.out.println("ERROR: Energy cannot be negative. Setting to 0.");
                this.energyLevel = 0;
            } else if (energy > 100) {
                System.out.println("WARNING: Energy capped at 100%.");
                this.energyLevel = 100;
            } else {
                this.energyLevel = energy;
            }

            // Validate location
            if (loc == null || loc.isEmpty()) {
                System.out.println("ERROR: Location cannot be null. Using default.");
                this.location = "Unknown Location";
            } else {
                this.location = loc;
            }

            // Validate status
            if (status == null || status.isEmpty()) {
                System.out.println("ERROR: Status cannot be null. Using default.");
                this.operationalStatus = "UNKNOWN";
            } else {
                this.operationalStatus = status;
            }

            // NOTE: 'this' keyword refers to the current object instance
            // It's used to distinguish between field names and parameter names
        }


        // ==================== GETTER METHODS ====================

        /**
         * TODO 1.3: Implement getter methods for all fields
         *
         * Getters provide READ-ONLY access to private fields.
         * They follow the naming convention: get + FieldName (capitalized)
         */

        /**
         * Get the rover's unique identifier
         * @return The rover ID
         */
        public String getRoverId() {
            return roverId;
        }

        /**
         * Get the rover's current energy level
         * @return Energy level (0-100%)
         */
        public int getEnergyLevel() {
            return energyLevel;
        }

        /**
         * Get the rover's current location
         * @return Location description
         */
        public String getLocation() {
            return location;
        }

        /**
         * Get the rover's operational status
         * @return Operational status (ACTIVE, STANDBY, etc.)
         */
        public String getOperationalStatus() {
            return operationalStatus;
        }


        // ==================== SETTER METHODS ====================

        /**
         * TODO 1.4: Implement setter methods with validation
         *
         * Setters provide CONTROLLED WRITE access to private fields.
         * They should validate inputs before modifying fields.
         * This is a key benefit of encapsulation!
         */

        /**
         * Set the rover's energy level with validation
         * @param energy New energy level (must be 0-100)
         */
        public void setEnergyLevel(int energy) {
            if (energy < 0) {
                System.out.println("ERROR: Energy cannot be negative. Rejected.");
                return; // Don't modify the field
            }
            if (energy > 100) {
                System.out.println("WARNING: Energy capped at 100%.");
                this.energyLevel = 100;
            } else {
                this.energyLevel = energy;
            }
        }

        /**
         * Set the rover's location with validation
         * @param loc New location description
         */
        public void setLocation(String loc) {
            if (loc == null || loc.isEmpty()) {
                System.out.println("ERROR: Location cannot be null or empty. Rejected.");
                return;
            }
            this.location = loc;
        }

        /**
         * Set the rover's operational status with validation
         * @param status New operational status
         */
        public void setOperationalStatus(String status) {
            if (status == null || status.isEmpty()) {
                System.out.println("ERROR: Status cannot be null or empty. Rejected.");
                return;
            }
            this.operationalStatus = status;
        }


        // ==================== BEHAVIOR METHODS ====================

        /**
         * TODO 1.5: Implement move() method that reduces energy
         *
         * Behavior methods define what the object can DO.
         * This method moves the rover to a new location and consumes energy.
         *
         * @param destination Where the rover should move to
         */
        public void move(String destination) {
            System.out.println("\n[SOL 365] Executing move() command...");

            // Validate destination
            if (destination == null || destination.isEmpty()) {
                System.out.println("ERROR: Invalid destination. Move cancelled.");
                return;
            }

            // Check if rover has enough energy
            if (energyLevel < 15) {
                System.out.println("ERROR: Insufficient energy for movement. Current: " + energyLevel + "%");
                return;
            }

            // Execute move
            System.out.println("  Moving to " + destination + "...");
            this.location = destination;

            // Consume energy (15% per move)
            this.energyLevel -= 15;
            System.out.println("  Energy consumption: 15%");
            System.out.println("  New energy level: " + energyLevel + "%");
        }

        /**
         * TODO 1.6: Implement recharge() method that increases energy
         *
         * This method simulates solar panel recharging.
         * Energy is capped at 100%.
         *
         * @param amount Amount of energy to restore
         */
        public void recharge(int amount) {
            System.out.println("\n[SOL 370] Executing recharge() command...");

            // Validate amount
            if (amount <= 0) {
                System.out.println("ERROR: Recharge amount must be positive.");
                return;
            }

            // Deploy solar panels
            System.out.println("  Solar panels deployed...");

            // Increase energy (but cap at 100)
            int previousEnergy = energyLevel;
            energyLevel += amount;
            if (energyLevel > 100) {
                energyLevel = 100;
            }

            int actualRecharge = energyLevel - previousEnergy;
            System.out.println("  Energy restored: +" + actualRecharge + "%");
            System.out.println("  New energy level: " + energyLevel + "%");
        }

        /**
         * TODO 1.7: Implement displayStatus() method showing all rover info
         *
         * This method provides a formatted view of the rover's current state.
         */
        public void displayStatus() {
            System.out.println("  Rover ID: " + roverId);
            System.out.println("  Energy Level: " + energyLevel + "%");
            System.out.println("  Location: " + location);
            System.out.println("  Operational Status: " + operationalStatus);
        }
    }


    // ==================== TESTING AND DEMONSTRATIONS ====================

    /**
     * Test method demonstrating Rover class functionality
     */
    public static void testRoverBasics() {
        System.out.println("[SOL 359] ROVER SENSOR MODULE - Classes & Encapsulation");
        System.out.println("================================================");

        // Create a Rover object (instantiation)
        System.out.println("Creating Rover instance: Spirit\n");
        Rover spirit = new Rover("Spirit", 100, "Base Camp Alpha", "ACTIVE");

        // Display initial status using getter methods
        System.out.println("[SOL 361] Initial Status:");
        spirit.displayStatus();

        // Test move() method
        spirit.move("Exploration Zone Delta");

        // Test recharge() method
        spirit.recharge(20);

        System.out.println("\n[SOL 375] Final Status:");
        spirit.displayStatus();
    }

    /**
     * Test method demonstrating encapsulation principles
     */
    public static void testEncapsulation() {
        System.out.println("\n\n[SOL 375] ENCAPSULATION TEST:");
        System.out.println("================================================");

        Rover testRover = new Rover("Test-Rover", 50, "Test Site", "ACTIVE");

        System.out.println("  - Private fields cannot be accessed directly (compiler error)");
        System.out.println("    Try: testRover.energyLevel = 200; // COMPILER ERROR!");
        System.out.println("  - Must use getters/setters for controlled access");

        // Test getter
        System.out.println("    Current energy: " + testRover.getEnergyLevel() + "%");

        // Test setter with valid value
        System.out.println("\n  - Testing setter with valid value (75):");
        testRover.setEnergyLevel(75);
        System.out.println("    New energy: " + testRover.getEnergyLevel() + "%");

        // Test setter with invalid value (should reject)
        System.out.println("\n  - Testing setter with invalid value (-50):");
        testRover.setEnergyLevel(-50);
        System.out.println("    Energy unchanged: " + testRover.getEnergyLevel() + "%");

        System.out.println("\n  ✓ Encapsulation protects data integrity!");
    }

    /**
     * Test method for edge cases
     */
    public static void testEdgeCases() {
        System.out.println("\n\n[SOL 378] EDGE CASE TESTING:");
        System.out.println("================================================");

        // Test 1: Zero energy rover
        System.out.println("Test 1: Creating rover with zero energy");
        Rover lowEnergyRover = new Rover("LowPower", 0, "Remote Site", "STANDBY");
        lowEnergyRover.displayStatus();
        System.out.println("Attempting to move with zero energy:");
        lowEnergyRover.move("Nearby Location");

        // Test 2: Over-cap energy
        System.out.println("\nTest 2: Setting energy over 100%");
        Rover chargedRover = new Rover("Charged", 50, "Base", "ACTIVE");
        chargedRover.setEnergyLevel(150); // Should cap at 100
        System.out.println("Energy after setting to 150: " + chargedRover.getEnergyLevel() + "%");

        // Test 3: Invalid location
        System.out.println("\nTest 3: Setting null location");
        chargedRover.setLocation(null); // Should reject
        System.out.println("Location unchanged: " + chargedRover.getLocation());

        System.out.println("\n  ✓ All edge cases handled correctly!");
    }

    /**
     * TODO 1.8: BlueJ Object Bench Testing Instructions
     *
     * BLUEJI OBJECT BENCH WORKFLOW:
     * =============================
     * 1. Compile this class (Click "Compile" button)
     * 2. Right-click on Exercise01 class
     * 3. Select "new Rover(...)" to create an instance
     * 4. Enter parameters in dialog:
     *    - roverId: "Spirit"
     *    - energy: 100
     *    - loc: "Base Camp"
     *    - status: "ACTIVE"
     * 5. Object appears on bench with instance name (e.g., "rover1")
     * 6. Right-click the object on bench
     * 7. Invoke methods:
     *    - displayStatus()
     *    - move("Exploration Zone")
     *    - recharge(20)
     *    - getEnergyLevel()
     * 8. Right-click object → "Inspect" to view field values
     * 9. Observe state changes after each method invocation
     *
     * EXPERIMENT:
     * - Create multiple rover objects with different states
     * - Try to access private fields directly (you can't!)
     * - Test validation by passing invalid values to setters
     * - Watch how encapsulation protects data integrity
     */

    /**
     * Main method - Run all tests
     */
    public static void main(String[] args) {
        // Test 1: Basic rover functionality
        testRoverBasics();

        // Test 2: Encapsulation principles
        testEncapsulation();

        // Test 3: Edge cases
        testEdgeCases();

        // Final mission status
        System.out.println("\n\n================================================");
        System.out.println("[SOL 380] MISSION STATUS: Rover class designed and tested");
        System.out.println("================================================");
        System.out.println("\nKEY LEARNINGS:");
        System.out.println("  1. Classes are blueprints; objects are instances");
        System.out.println("  2. Private fields protect data integrity");
        System.out.println("  3. Public methods provide controlled access");
        System.out.println("  4. Constructors initialize object state");
        System.out.println("  5. Validation in setters prevents invalid states");
        System.out.println("  6. 'this' keyword refers to current object");
        System.out.println("\nREADY FOR EXERCISE 2: Inheritance and class hierarchies!");
    }
}
