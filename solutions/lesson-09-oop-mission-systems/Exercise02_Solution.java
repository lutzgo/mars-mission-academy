/**
 * Mars Mission Programming Academy
 * Lektion 9: Objektorientierte Programmierung (Aufbau von Missionsystemen)
 * Exercise 2: MissionEquipment Hierarchy - Inheritance
 *
 * Mission Brief: Creating Specialized Equipment Classes with Shared Features
 * Sol-Bereich: 381-393 (13 Sols)
 * Gerüstbau-Ebene: 40% provided
 *
 * LERNZIELE:
 * - Create base class (MissionEquipment) with common fields and methods
 * - Create subclasses (Rover, Drill, SolarPanel) using 'extends' keyword
 * - Implement constructor chaining with 'super' keyword
 * - Override methods in subclasses for specialized behavior
 * - Understand IS-A relationship (Rover IS-A MissionEquipment)
 * - Use BlueJ class diagram to visualize inheritance relationships
 *
 * MISSIONSHINTERGRUND:
 * All mission equipment shares core properties (ID, energy level, status),
 * but each type has specialized functionality. Inheritance lets us define
 * common features once in a base class, then create specialized versions
 * that inherit these features and add their own unique capabilities.
 *
 * CLASS HIERARCHY:
 *
 *                    MissionEquipment (base class)
 *                           |
 *         +-----------------+-----------------+
 *         |                 |                 |
 *       Rover             Drill           SolarPanel
 *    (subclass)        (subclass)         (subclass)
 *
 * INHERITANCE RELATIONSHIPS:
 * - Rover IS-A MissionEquipment
 * - Drill IS-A MissionEquipment
 * - SolarPanel IS-A MissionEquipment
 * - All subclasses inherit: equipmentID, energyLevel, operationalStatus
 * - Each subclass adds specialized fields and methods
 *
 * EXPECTED OUTPUT:
 * [SOL 381] MISSION EQUIPMENT HIERARCHY - Inheritance
 * ================================================
 * Creating MissionEquipment instances:
 *
 * [SOL 383] Rover: Spirit
 *   Equipment ID: ROV-001
 *   Energy Level: 100%
 *   Status: AKTIV
 *   Terrain Type: Rocky
 *   Speed: 15 kph
 *   Capability: Mobile exploration and scanning
 *
 * [SOL 386] Drill: DeepCore
 *   Equipment ID: DRL-002
 *   Energy Level: 80%
 *   Status: AKTIV
 *   Drill Depth: 50 meters
 *   Sample Capacity: 10 kg
 *   Capability: Core sample extraction
 *
 * [SOL 389] SolarPanel: SolarWing-Alpha
 *   Equipment ID: SOL-003
 *   Energy Level: 100%
 *   Status: AKTIV
 *   Surface Area: 25.0 m²
 *   Efficiency: 92.0%
 *   Capability: Energy generation
 *
 * [SOL 391] INHERITANCE TEST:
 *   - All subclasses inherit base class fields and methods
 *   - Subclasses add specialized fields and methods
 *   - Constructor chaining with super() initializes base class
 *   - Method overriding provides specialized behavior
 *
 * ================================================
 * [SOL 393] MISSION STATUS: Equipment hierarchy established
 */

public class Exercise02_Solution {

    /**
     * TODO 2.1: MissionEquipment base class
     *
     * This base class contains fields and methods COMMON to all equipment types.
     * Subclasses will inherit these and add their own specialized features.
     */
    public static class MissionEquipment {

        // ==================== PROTECTED FIELDS ====================
        // Protected means: accessible by this class AND its subclasses
        // (Private would prevent subclass access)

        protected String equipmentID;
        protected int energyLevel;           // 0-100%
        protected String operationalStatus;  // AKTIV, STANDBY, MAINTENANCE


        // ==================== CONSTRUCTOR ====================

        /**
         * Constructor for MissionEquipment base class
         *
         * @param id     Equipment identifier
         * @param energy Initiale Energielevel (0-100)
         * @param status Initiale Betriebsstatus
         */
        public MissionEquipment(String id, int energy, String status) {
            this.equipmentID = id;

            // Validate energy
            if (energy < 0) {
                this.energyLevel = 0;
            } else if (energy > 100) {
                this.energyLevel = 100;
            } else {
                this.energyLevel = energy;
            }

            this.operationalStatus = status;
        }


        // ==================== COMMON METHODS ====================

        /**
         * Display basic equipment status
         * (Subclasses can override this to add specialized info)
         */
        public void displayStatus() {
            System.out.println("  Equipment ID: " + equipmentID);
            System.out.println("  Energy Level: " + energyLevel + "%");
            System.out.println("  Status: " + operationalStatus);
        }

        /**
         * Get current energy level
         * @return Energy level (0-100)
         */
        public int getEnergy() {
            return energyLevel;
        }

        /**
         * Set energy level with validation
         * @param energy New energy level
         */
        public void setEnergy(int energy) {
            if (energy < 0) {
                this.energyLevel = 0;
            } else if (energy > 100) {
                this.energyLevel = 100;
            } else {
                this.energyLevel = energy;
            }
        }

        /**
         * Get equipment ID
         * @return Equipment identifier
         */
        public String getEquipmentID() {
            return equipmentID;
        }

        /**
         * Get operational status
         * @return Current status
         */
        public String getStatus() {
            return operationalStatus;
        }
    }


    /**
     * TODO 2.2, 2.3, 2.6, 2.7: Rover subclass extending MissionEquipment
     *
     * Rover adds specialized fields for mobile exploration:
     * - terrainType: Type of terrain being navigated
     * - speedKph: Movement speed in kilometers per hour
     * - navigationSystem: Navigation system description
     */
    public static class Rover extends MissionEquipment {

        // ==================== ROVER-SPECIFIC FIELDS ====================

        private String terrainType;
        private int speedKph;
        private String navigationSystem;


        // ==================== CONSTRUCTOR ====================

        /**
         * TODO 2.3: Implement Rover constructor using 'super' to initialize base class
         *
         * Constructor chaining: Call super() FIRST to initialize base class fields,
         * then initialize Rover-specific fields.
         */
        public Rover(String id, int energy, String status, String terrain, int speed, String navSys) {
            // Call base class constructor to initialize common fields
            super(id, energy, status);

            // Initialize Rover-specific fields
            this.terrainType = terrain;
            this.speedKph = speed;
            this.navigationSystem = navSys;
        }


        // ==================== ROVER-SPECIFIC METHODS ====================

        /**
         * Move rover to new location
         * @param destination Target location
         */
        public void move(String destination) {
            if (energyLevel < 15) {
                System.out.println("  ERROR: Insufficient energy for movement.");
                return;
            }

            System.out.println("  Rover moving to: " + destination);
            System.out.println("  Terrain type: " + terrainType);
            System.out.println("  Speed: " + speedKph + " kph");
            energyLevel -= 15; // Consume energy
            System.out.println("  Energy remaining: " + energyLevel + "%");
        }

        /**
         * Perform terrain scan
         */
        public void scan() {
            if (energyLevel < 5) {
                System.out.println("  ERROR: Insufficient energy for scan.");
                return;
            }

            System.out.println("  Initiating terrain scan...");
            System.out.println("  Navigation system: " + navigationSystem);
            System.out.println("  Analyzing " + terrainType + " terrain...");
            energyLevel -= 5; // Scanning consumes energy
            System.out.println("  Scan complete. Energy: " + energyLevel + "%");
        }


        // ==================== OVERRIDDEN METHOD ====================

        /**
         * TODO 2.7: Override displayStatus() to show Rover-specific info
         *
         * @Override annotation indicates we're intentionally overriding a base class method
         */
        @Override
        public void displayStatus() {
            // Call base class displayStatus() first to show common info
            super.displayStatus();

            // Then add Rover-specific information
            System.out.println("  Terrain Type: " + terrainType);
            System.out.println("  Speed: " + speedKph + " kph");
            System.out.println("  Navigation System: " + navigationSystem);
            System.out.println("  Capability: Mobile exploration and scanning");
        }
    }


    /**
     * TODO 2.4, 2.5, 2.6: Drill subclass extending MissionEquipment
     *
     * Drill adds specialized fields for core sample extraction:
     * - drillDepth: Maximum drilling depth in meters
     * - rockHardness: Hardness of rock being drilled (1-10 scale)
     * - sampleCapacity: Storage capacity for samples in kg
     */
    public static class Drill extends MissionEquipment {

        // ==================== DRILL-SPECIFIC FIELDS ====================

        private int drillDepth;        // meters
        private int rockHardness;      // 1-10 scale
        private int sampleCapacity;    // kg


        // ==================== CONSTRUCTOR ====================

        /**
         * Constructor with super() chaining
         */
        public Drill(String id, int energy, String status, int depth, int hardness, int capacity) {
            // Initialize base class fields
            super(id, energy, status);

            // Initialize Drill-specific fields
            this.drillDepth = depth;
            this.rockHardness = hardness;
            this.sampleCapacity = capacity;
        }


        // ==================== DRILL-SPECIFIC METHODS ====================

        /**
         * Perform drilling operation
         * @param targetDepth Depth to drill to
         */
        public void drill(int targetDepth) {
            if (energyLevel < 30) {
                System.out.println("  ERROR: Insufficient energy for drilling.");
                return;
            }

            if (targetDepth > drillDepth) {
                System.out.println("  WARNING: Target depth exceeds maximum. Drilling to " + drillDepth + "m.");
                targetDepth = drillDepth;
            }

            System.out.println("  Drilling to depth: " + targetDepth + "m");
            System.out.println("  Rock hardness: " + rockHardness + "/10");
            System.out.println("  Drill bit engaged...");
            energyLevel -= 30; // Drilling is energy-intensive
            System.out.println("  Drilling complete. Energy: " + energyLevel + "%");
        }

        /**
         * Extract sample from drilled core
         */
        public void extractSample() {
            if (energyLevel < 10) {
                System.out.println("  ERROR: Insufficient energy for sample extraction.");
                return;
            }

            System.out.println("  Extracting core sample...");
            System.out.println("  Sample capacity: " + sampleCapacity + " kg");
            System.out.println("  Sample secured in storage.");
            energyLevel -= 10;
            System.out.println("  Energy remaining: " + energyLevel + "%");
        }


        // ==================== OVERRIDDEN METHOD ====================

        /**
         * Override displayStatus() to show Drill-specific info
         */
        @Override
        public void displayStatus() {
            super.displayStatus(); // Show common fields

            // Add Drill-specific information
            System.out.println("  Drill Depth: " + drillDepth + " meters");
            System.out.println("  Rock Hardness: " + rockHardness + "/10");
            System.out.println("  Sample Capacity: " + sampleCapacity + " kg");
            System.out.println("  Capability: Core sample extraction");
        }
    }


    /**
     * TODO 2.5, 2.6: SolarPanel subclass extending MissionEquipment
     *
     * SolarPanel adds specialized fields for energy generation:
     * - surfaceArea: Panel surface area in square meters
     * - efficiency: Energy conversion efficiency (0-100%)
     * - orientation: Current panel orientation
     */
    public static class SolarPanel extends MissionEquipment {

        // ==================== SOLARPANEL-SPECIFIC FIELDS ====================

        private double surfaceArea;    // m²
        private double efficiency;     // percentage
        private String orientation;    // direction panel faces


        // ==================== CONSTRUCTOR ====================

        /**
         * Constructor with super() chaining
         */
        public SolarPanel(String id, int energy, String status, double area, double eff, String orient) {
            // Initialize base class fields
            super(id, energy, status);

            // Initialize SolarPanel-specific fields
            this.surfaceArea = area;
            this.efficiency = eff;
            this.orientation = orient;
        }


        // ==================== SOLARPANEL-SPECIFIC METHODS ====================

        /**
         * Generate energy from solar radiation
         * @return Amount of energy generated
         */
        public int generateEnergy() {
            // Calculate energy generation based on surface area and efficiency
            double generated = (surfaceArea * efficiency) / 10.0;
            int energyGenerated = (int) generated;

            System.out.println("  Generating energy...");
            System.out.println("  Surface area: " + surfaceArea + " m²");
            System.out.println("  Efficiency: " + efficiency + "%");
            System.out.println("  Energy generated: +" + energyGenerated + "%");

            // Add to energy level (cap at 100)
            energyLevel += energyGenerated;
            if (energyLevel > 100) {
                energyLevel = 100;
            }

            System.out.println("  Neuer Energielevel: " + energyLevel + "%");
            return energyGenerated;
        }

        /**
         * Adjust panel orientation for optimal sun exposure
         * @param newOrientation New orientation direction
         */
        public void adjust(String newOrientation) {
            System.out.println("  Adjusting panel orientation...");
            System.out.println("  Previous: " + orientation);
            this.orientation = newOrientation;
            System.out.println("  New orientation: " + orientation);
            System.out.println("  Optimization complete.");
        }


        // ==================== OVERRIDDEN METHOD ====================

        /**
         * Override displayStatus() to show SolarPanel-specific info
         */
        @Override
        public void displayStatus() {
            super.displayStatus(); // Show common fields

            // Add SolarPanel-specific information
            System.out.println("  Surface Area: " + surfaceArea + " m²");
            System.out.println("  Efficiency: " + efficiency + "%");
            System.out.println("  Orientation: " + orientation);
            System.out.println("  Capability: Energy generation");
        }
    }


    // ==================== TESTS UND DEMONSTRATIONEN ====================

    /**
     * Test inheritance functionality
     */
    public static void testInheritance() {
        System.out.println("[SOL 381] MISSION EQUIPMENT HIERARCHY - Inheritance");
        System.out.println("================================================");
        System.out.println("Creating MissionEquipment instances:\n");

        // Create Rover instance
        System.out.println("[SOL 383] Rover: Spirit");
        Rover spirit = new Rover("ROV-001", 100, "AKTIV", "Rocky", 15, "GPS+IMU");
        spirit.displayStatus();
        System.out.println();

        // Create Drill instance
        System.out.println("[SOL 386] Drill: DeepCore");
        Drill deepCore = new Drill("DRL-002", 80, "AKTIV", 50, 7, 10);
        deepCore.displayStatus();
        System.out.println();

        // Create SolarPanel instance
        System.out.println("[SOL 389] SolarPanel: SolarWing-Alpha");
        SolarPanel solarWing = new SolarPanel("SOL-003", 100, "AKTIV", 25.0, 92.0, "South-facing");
        solarWing.displayStatus();
    }

    /**
     * Test inherited methods
     */
    public static void testInheritedMethods() {
        System.out.println("\n\n[SOL 391] INHERITANCE TEST:");
        System.out.println("================================================");

        Rover testRover = new Rover("ROV-TEST", 100, "AKTIV", "Sandy", 20, "GPS");

        System.out.println("Testing inherited methods from MissionEquipment:");
        System.out.println("  - getEnergy() [inherited]: " + testRover.getEnergy() + "%");
        System.out.println("  - getEquipmentID() [inherited]: " + testRover.getEquipmentID());
        System.out.println("  - getStatus() [inherited]: " + testRover.getStatus());

        System.out.println("\n  - setEnergy(75) [inherited]");
        testRover.setEnergy(75);
        System.out.println("    Neue Energie: " + testRover.getEnergy() + "%");

        System.out.println("\nTesting Rover-specific methods:");
        System.out.println("  - move() [Rover-specific]:");
        testRover.move("Research Station Beta");

        System.out.println("\n  - scan() [Rover-specific]:");
        testRover.scan();

        System.out.println("\n  ✓ All subclasses inherit base class fields and methods");
        System.out.println("  ✓ Subclasses add specialized fields and methods");
        System.out.println("  ✓ Constructor chaining with super() initializes base class");
        System.out.println("  ✓ Method overriding provides specialized behavior");
    }

    /**
     * Test specialized behaviors
     */
    public static void testSpecializedBehaviors() {
        System.out.println("\n\n[SOL 392] SPECIALIZED BEHAVIOR TEST:");
        System.out.println("================================================");

        // Test Drill
        System.out.println("Testing Drill operations:");
        Drill drill = new Drill("DRL-TEST", 100, "AKTIV", 75, 8, 15);
        drill.drill(60);
        System.out.println();
        drill.extractSample();

        // Test SolarPanel
        System.out.println("\n\nTesting SolarPanel operations:");
        SolarPanel panel = new SolarPanel("SOL-TEST", 50, "AKTIV", 30.0, 95.0, "East");
        panel.generateEnergy();
        System.out.println();
        panel.adjust("West");

        System.out.println("\n  ✓ Each equipment type has unique specialized behaviors!");
    }

    /**
     * TODO 2.7: BlueJ Object Bench Test-Anleitung
     *
     * BLUEJI CLASS DIAGRAM:
     * ====================
     * - Compile all classes
     * - Observe class diagram showing inheritance arrows:
     *   MissionEquipment → Rover
     *   MissionEquipment → Drill
     *   MissionEquipment → SolarPanel
     *
     * OBJECT BENCH WORKFLOW:
     * =====================
     * 1. Right-click Rover → new Rover(...)
     *    Parameters: "ROV-001", 100, "AKTIV", "Rocky", 15, "GPS"
     * 2. Right-click Drill → new Drill(...)
     *    Parameters: "DRL-001", 80, "AKTIV", 50, 7, 10
     * 3. Right-click SolarPanel → new SolarPanel(...)
     *    Parameters: "SOL-001", 100, "AKTIV", 25.0, 92.0, "South"
     *
     * TEST INHERITANCE:
     * ================
     * - Invoke getEnergy() on Rover (inherited method works!)
     * - Invoke move() on Rover (specialized method)
     * - Invoke displayStatus() on all objects (overridden methods show specialized info)
     * - Inspect objects to see both base class and subclass fields
     */

    /**
     * Main-Methode - Führe alle Tests aus
     */
    public static void main(String[] args) {
        // Test 1: Create equipment hierarchy
        testInheritance();

        // Test 2: Test inherited methods
        testInheritedMethods();

        // Test 3: Test specialized behaviors
        testSpecializedBehaviors();

        // Endgültiger Missionsstatus
        System.out.println("\n\n================================================");
        System.out.println("[SOL 393] MISSION STATUS: Equipment hierarchy established");
        System.out.println("================================================");
        System.out.println("\nWICHTIGE ERKENNTNISSE:");
        System.out.println("  1. Base class defines common fields and methods");
        System.out.println("  2. Subclasses extend base class with 'extends' keyword");
        System.out.println("  3. Constructor chaining uses 'super()' to initialize base class");
        System.out.println("  4. Subclasses inherit all base class fields and methods");
        System.out.println("  5. Method overriding customizes behavior in subclasses");
        System.out.println("  6. IS-A relationship: Rover IS-A MissionEquipment");
        System.out.println("\nREADY FOR EXERCISE 3: Polymorphism and fleet management!");
    }
}
