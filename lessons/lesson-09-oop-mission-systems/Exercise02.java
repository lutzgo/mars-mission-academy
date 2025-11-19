/**
 * Mars Mission Programming Academy
 * Lektion 9: Objektorientierte Programmierung (Aufbau von Missionssystemen)
 * Übung 2: MissionEquipment Hierarchy - Inheritance
 *
 * Missionsbeschreibung: Erstelle Specialized Equipment Klassen mit Shared Features
 * Sol-Bereich: 381-393 (13 Sols)
 * Gerüst-Level: 40% bereitgestellt
 *
 * LERNZIELE:
 * - Erstellung Basisklasse (MissionEquipment) mit common Felds und methods
 * - Erstellung Unterklassees (Rover, Drill, SolarPanel) using 'extends' keyword
 * - Implementierung constructor chaining mit 'super' keyword
 * - Override methods in Unterklassees for specialized Verhalten
 * - Understand IS-A relationship (Rover IS-A MissionEquipment)
 * - Verwendung BlueJ class diagram zu visualize inheritance relationships
 *
 * MISSIONSKONTEXT:
 * All mission equipment shares core properties (ID, energy level, status),
 * but each type hat specialized functionality. Inheritance lets us define
 * common features once in a Basisklasse, then create specialized versions
 * that inherit these features und add their own unique capabilities.
 *
 * CLASS HIERARCHY:
 *
 *                    MissionEquipment (Basisklasse)
 *                           |
 *         +-----------------+-----------------+
 *         |                 |                 |
 *       Rover             Drill           SolarPanel
 *    (Unterklasse)        (Unterklasse)         (Unterklasse)
 *
 * INHERITANCE RELATIONSHIPS:
 * - Rover IS-A MissionEquipment
 * - Drill IS-A MissionEquipment
 * - SolarPanel IS-A MissionEquipment
 * - All Unterklassees inherit: equipmentID, energyLevel, operationalStatus
 * - Each Unterklasse adds specialized Felds und methods
 *
 * ERWARTETE AUSGABE:
 * [SOL 381] MISSION EQUIPMENT HIERARCHY - Inheritance
 * ================================================
 * Erstelle MissionEquipment Instanzs:
 *
 * [SOL 383] Rover: Spirit
 *   Equipment ID: ROV-001
 *   Energielevel: 100%
 *   Status: ACTIVE
 *   Terrain Type: Rocky
 *   Speed: 15 kph
 *   Capability: Mobile exploration und scanning
 *
 * [SOL 386] Drill: DeepCore
 *   Equipment ID: DRL-002
 *   Energielevel: 80%
 *   Status: ACTIVE
 *   Drill Depth: 50 meters
 *   Sample Capacity: 10 kg
 *   Capability: Core sample extraction
 *
 * [SOL 389] SolarPanel: SolarWing-Alpha
 *   Equipment ID: SOL-003
 *   Energielevel: 100%
 *   Status: ACTIVE
 *   Surface Area: 25.0 m²
 *   Efficiency: 92.0%
 *   Capability: Energy generation
 *
 * [SOL 391] INHERITANCE TEST:
 *   - All Unterklassees inherit Basisklasse Felds und methods
 *   - Unterklassees add specialized Felds und methods
 *   - Constructor chaining mit super() initialisiert Basisklasse
 *   - Method overriding bietet specialized Verhalten
 *
 * ================================================
 * [SOL 393] MISSIONSSTATUS: Equipment hierarchy established
 */

public class Exercise02 {

    /**
     * TODO 2.1: MissionEquipment Basisklasse
     *
     * This Basisklasse contains Felds und methods COMMON zu all equipment types.
     * Unterklassees wird inherit these und add their own specialized features.
     */
    public static class MissionEquipment {

        // ==================== PROTECTED FIELDS ====================
        // Protected means: accessible by this class AND its Unterklassees
        // (Private would prevent Unterklasse access)

        protected String equipmentID;
        protected int energyLevel;           // 0-100%
        protected String operationalStatus;  // ACTIVE, STANDBY, MAINTENANCE


        // ==================== CONSTRUCTOR ====================

        /**
         * Constructor for MissionEquipment Basisklasse
         *
         * @param id     Equipment identifier
         * @param energy Initial energy level (0-100)
         * @param status Initial operational status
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
         * (Unterklassees kann override this zu add specialized info)
         */
        public void displayStatus() {
            System.out.println("  Equipment ID: " + equipmentID);
            System.out.println("  Energielevel: " + energyLevel + "%");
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
         * Set energy level mit validation
         * @param energy Neues Energielevel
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
     * TODO 2.2, 2.3, 2.6, 2.7: Rover Unterklasse extending MissionEquipment
     *
     * Rover adds specialized Felds for mobile exploration:
     * - terrainType: Type of terrain being navigated
     * - speedKph: Movement speed in kilometers per hour
     * - navigationSystem: Navigation system Beschreibung
     */
    public static class Rover extends MissionEquipment {

        // ==================== ROVER-SPECIFIC FIELDS ====================

        private String terrainType;
        private int speedKph;
        private String navigationSystem;


        // ==================== CONSTRUCTOR ====================

        /**
         * TODO 2.3: Implementierung Rover constructor using 'super' zu initialize Basisklasse
         *
         * Constructor chaining: Call super() FIRST zu initialize Basisklasse Felds,
         * then initialize Rover-specific Felds.
         */
        public Rover(String id, int energy, String status, String terrain, int speed, String navSys) {
            // Call Basisklasse constructor zu initialize common Felds
            super(id, energy, status);

            // Initialize Rover-specific Felds
            this.terrainType = terrain;
            this.speedKph = speed;
            this.navigationSystem = navSys;
        }


        // ==================== ROVER-SPECIFIC METHODS ====================

        /**
         * Move Rover zu new location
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
         * TODO 2.7: Override displayStatus() zu show Rover-specific info
         *
         * @Override annotation indicates we're intentionally overriding a Basisklasse method
         */
        @Override
        public void displayStatus() {
            // Call Basisklasse displayStatus() first zu show common info
            super.displayStatus();

            // Then add Rover-specific information
            System.out.println("  Terrain Type: " + terrainType);
            System.out.println("  Speed: " + speedKph + " kph");
            System.out.println("  Navigation System: " + navigationSystem);
            System.out.println("  Capability: Mobile exploration und scanning");
        }
    }


    /**
     * TODO 2.4, 2.5, 2.6: Drill Unterklasse extending MissionEquipment
     *
     * Drill adds specialized Felds for core sample extraction:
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
         * Constructor mit super() chaining
         */
        public Drill(String id, int energy, String status, int depth, int hardness, int capacity) {
            // Initialize Basisklasse Felds
            super(id, energy, status);

            // Initialize Drill-specific Felds
            this.drillDepth = depth;
            this.rockHardness = hardness;
            this.sampleCapacity = capacity;
        }


        // ==================== DRILL-SPECIFIC METHODS ====================

        /**
         * Perform drilling operation
         * @param targetDepth Depth zu drill to
         */
        public void drill(int targetDepth) {
            if (energyLevel < 30) {
                System.out.println("  ERROR: Insufficient energy for drilling.");
                return;
            }

            if (targetDepth > drillDepth) {
                System.out.println("  WARNING: Target depth exceeds maximum. Drilling zu " + drillDepth + "m.");
                targetDepth = drillDepth;
            }

            System.out.println("  Drilling zu depth: " + targetDepth + "m");
            System.out.println("  Rock hardness: " + rockHardness + "/10");
            System.out.println("  Drill bit engaged...");
            energyLevel -= 30; // Drilling ist energy-intensive
            System.out.println("  Drilling complete. Energy: " + energyLevel + "%");
        }

        /**
         * Extract sample von drilled core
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
         * Override displayStatus() zu show Drill-specific info
         */
        @Override
        public void displayStatus() {
            super.displayStatus(); // Show common Felds

            // Add Drill-specific information
            System.out.println("  Drill Depth: " + drillDepth + " meters");
            System.out.println("  Rock Hardness: " + rockHardness + "/10");
            System.out.println("  Sample Capacity: " + sampleCapacity + " kg");
            System.out.println("  Capability: Core sample extraction");
        }
    }


    /**
     * TODO 2.5, 2.6: SolarPanel Unterklasse extending MissionEquipment
     *
     * SolarPanel adds specialized Felds for energy generation:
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
         * Constructor mit super() chaining
         */
        public SolarPanel(String id, int energy, String status, double area, double eff, String orient) {
            // Initialize Basisklasse Felds
            super(id, energy, status);

            // Initialize SolarPanel-specific Felds
            this.surfaceArea = area;
            this.efficiency = eff;
            this.orientation = orient;
        }


        // ==================== SOLARPANEL-SPECIFIC METHODS ====================

        /**
         * Generate energy von solar radiation
         * @return Amount of energy generated
         */
        public int generateEnergy() {
            // Calculate energy generation based auf surface area und efficiency
            double generated = (surfaceArea * efficiency) / 10.0;
            int energyGenerated = (int) generated;

            System.out.println("  Generating energy...");
            System.out.println("  Surface area: " + surfaceArea + " m²");
            System.out.println("  Efficiency: " + efficiency + "%");
            System.out.println("  Energy generated: +" + energyGenerated + "%");

            // Add zu energy level (cap bei 100)
            energyLevel += energyGenerated;
            if (energyLevel > 100) {
                energyLevel = 100;
            }

            System.out.println("  Neues Energielevel: " + energyLevel + "%");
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
         * Override displayStatus() zu show SolarPanel-specific info
         */
        @Override
        public void displayStatus() {
            super.displayStatus(); // Show common Felds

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
        System.out.println("Erstelle MissionEquipment Instanzs:\n");

        // Erstellung Rover Instanz
        System.out.println("[SOL 383] Rover: Spirit");
        Rover spirit = new Rover("ROV-001", 100, "ACTIVE", "Rocky", 15, "GPS+IMU");
        spirit.displayStatus();
        System.out.println();

        // Erstellung Drill Instanz
        System.out.println("[SOL 386] Drill: DeepCore");
        Drill deepCore = new Drill("DRL-002", 80, "ACTIVE", 50, 7, 10);
        deepCore.displayStatus();
        System.out.println();

        // Erstellung SolarPanel Instanz
        System.out.println("[SOL 389] SolarPanel: SolarWing-Alpha");
        SolarPanel solarWing = new SolarPanel("SOL-003", 100, "ACTIVE", 25.0, 92.0, "South-facing");
        solarWing.displayStatus();
    }

    /**
     * Test inherited methods
     */
    public static void testInheritedMethods() {
        System.out.println("\n\n[SOL 391] INHERITANCE TEST:");
        System.out.println("================================================");

        Rover testRover = new Rover("ROV-TEST", 100, "ACTIVE", "Sandy", 20, "GPS");

        System.out.println("Testing inherited methods von MissionEquipment:");
        System.out.println("  - getEnergy() [inherited]: " + testRover.getEnergy() + "%");
        System.out.println("  - getEquipmentID() [inherited]: " + testRover.getEquipmentID());
        System.out.println("  - getStatus() [inherited]: " + testRover.getStatus());

        System.out.println("\n  - setEnergy(75) [inherited]");
        testRover.setEnergy(75);
        System.out.println("    New energy: " + testRover.getEnergy() + "%");

        System.out.println("\nTesting Rover-specific methods:");
        System.out.println("  - move() [Rover-specific]:");
        testRover.move("Research Station Beta");

        System.out.println("\n  - scan() [Rover-specific]:");
        testRover.scan();

        System.out.println("\n  ✓ All Unterklassees inherit Basisklasse Felds und methods");
        System.out.println("  ✓ Unterklassees add specialized Felds und methods");
        System.out.println("  ✓ Constructor chaining mit super() initialisiert Basisklasse");
        System.out.println("  ✓ Method overriding bietet specialized Verhalten");
    }

    /**
     * Test specialized Verhaltens
     */
    public static void testSpecializedBehaviors() {
        System.out.println("\n\n[SOL 392] SPECIALIZED BEHAVIOR TEST:");
        System.out.println("================================================");

        // Test Drill
        System.out.println("Testing Drill operations:");
        Drill drill = new Drill("DRL-TEST", 100, "ACTIVE", 75, 8, 15);
        drill.drill(60);
        System.out.println();
        drill.extractSample();

        // Test SolarPanel
        System.out.println("\n\nTesting SolarPanel operations:");
        SolarPanel panel = new SolarPanel("SOL-TEST", 50, "ACTIVE", 30.0, 95.0, "East");
        panel.generateEnergy();
        System.out.println();
        panel.adjust("West");

        System.out.println("\n  ✓ Each equipment type hat unique specialized Verhaltens!");
    }

    /**
     * TODO 2.7: BlueJ Object Bench Testing Instructions
     *
     * BLUEJI CLASS DIAGRAM:
     * ====================
     * - Compile all classes
     * - Beobachte class diagram showing inheritance arrows:
     *   MissionEquipment → Rover
     *   MissionEquipment → Drill
     *   MissionEquipment → SolarPanel
     *
     * OBJECT BENCH WORKFLOW:
     * =====================
     * 1. Rechtsklick Rover → new Rover(...)
     *    Parameters: "ROV-001", 100, "ACTIVE", "Rocky", 15, "GPS"
     * 2. Rechtsklick Drill → new Drill(...)
     *    Parameters: "DRL-001", 80, "ACTIVE", 50, 7, 10
     * 3. Rechtsklick SolarPanel → new SolarPanel(...)
     *    Parameters: "SOL-001", 100, "ACTIVE", 25.0, 92.0, "South"
     *
     * TEST INHERITANCE:
     * ================
     * - Rufe auf getEnergy() auf Rover (inherited method works!)
     * - Rufe auf move() auf Rover (specialized method)
     * - Rufe auf displayStatus() auf all objects (overridden methods show specialized info)
     * - Inspect objects zu see both Basisklasse und Unterklasse Felds
     */

    /**
     * Hauptmethode - Führe alle Tests aus
     */
    public static void main(String[] args) {
        // Test 1: Erstellung equipment hierarchy
        testInheritance();

        // Test 2: Test inherited methods
        testInheritedMethods();

        // Test 3: Test specialized Verhaltens
        testSpecializedBehaviors();

        // Final mission status
        System.out.println("\n\n================================================");
        System.out.println("[SOL 393] MISSIONSSTATUS: Equipment hierarchy established");
        System.out.println("================================================");
        System.out.println("\nKEY LEARNINGS:");
        System.out.println("  1. Basisklasse defines common Felds und methods");
        System.out.println("  2. Unterklassees extend Basisklasse mit 'extends' keyword");
        System.out.println("  3. Constructor chaining uses 'super()' zu initialize Basisklasse");
        System.out.println("  4. Unterklassees inherit all Basisklasse Felds und methods");
        System.out.println("  5. Method overriding customizes Verhalten in Unterklassees");
        System.out.println("  6. IS-A relationship: Rover IS-A MissionEquipment");
        System.out.println("\nREADY FOR EXERCISE 3: Polymorphism und fleet management!");
    }
}
