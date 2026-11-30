/**
 * Mars Mission Programming Academy
 * Lektion 9: Objektorientierte Programmierung (Aufbau von Missionssystemen)
 * Übung 3: Fleet Management System - Polymorphism
 *
 * Missionsbeschreibung: Managing Diverse Equipment Through Polymorphic Design
 * Sol-Bereich: 394-404 (11 Sols)
 * Gerüst-Level: 20% bereitgestellt
 *
 * LERNZIELE:
 * - Understand polymorphism und runtime method resolution
 * - Erstellung abstract classes und abstract methods
 * - Implementierung polymorphic collections (MissionEquipment[] array)
 * - Verwendung method overriding for polymorphic Verhalten
 * - Build MissionControl class that manages diverse equipment uniformly
 * - Understand benefits of polymorphism for extensibility
 *
 * MISSIONSKONTEXT:
 * Mission Control needs zu manage a diverse fleet of equipment (Rovers, Drills,
 * SolarPanels) without knowing specific types. Polymorphism allows treating all
 * equipment uniformly through a common Basisklasse interface, while each type
 * responds mit specialized Verhalten bei runtime.
 *
 * KEY CONCEPT - POLYMORPHISM:
 * "Many forms" - Same method call produces different Verhalten depending on
 * the actual object type bei runtime. MissionControl calls equipment.performMaintenanceCheck(),
 * und each equipment type executes its own specialized maintenance routine.
 *
 * POLYMORPHIC DISPATCH FLOW:
 *
 *     MissionControl.maintenanceCheckAll()
 *            |
 *            v
 *     For each equipment in fleet[]
 *            |
 *            v
 *     equipment.performMaintenanceCheck()  // Polymorphic call
 *            |
 *     +------+------+--------+
 *     |             |        |
 *     v             v        v
 *   Rover       Drill    SolarPanel
 * (check nav) (check bit) (check align)
 *
 * Runtime determines which method executes based auf actual object type!
 *
 * ERWARTETE AUSGABE:
 * [SOL 394] FLEET MANAGEMENT SYSTEM - Polymorphism
 * ================================================
 * Mission Control initializing...
 *
 * [SOL 396] Adding equipment zu fleet:
 *   + Rover: Spirit (ROV-001)
 *   + Drill: DeepCore (DRL-002)
 *   + SolarPanel: SolarWing-Alpha (SOL-003)
 *   + Rover: Opportunity (ROV-004)
 *
 * Fleet size: 4 equipment units
 *
 * [SOL 398] COMMAND: Activate All Equipment
 * ================================================
 * Activating ROV-001 (Rover)... Navigation system online
 * Activating DRL-002 (Drill)... Drill motor engaged
 * Activating SOL-003 (SolarPanel)... Panel orientation optimized
 * Activating ROV-004 (Rover)... Navigation system online
 *
 * [SOL 400] COMMAND: Status Report All
 * ================================================
 * [Status reports show polymorphic displayStatus() calls...]
 *
 * [SOL 402] COMMAND: Maintenance Check All
 * ================================================
 * [Maintenance checks show abstract method implementations...]
 *
 * [SOL 404] POLYMORPHISM DEMONSTRATION:
 *   - MissionControl doesn't know specific equipment types
 *   - Fleet array holds MissionEquipment references
 *   - Runtime method resolution dispatches zu correct Unterklasse method
 *   - Easy zu add new equipment types without changing MissionControl
 */

public class Exercise03 {

    /**
     * TODO 3.1: Make MissionEquipment abstract mit abstract method
     *
     * ABSTRACT CLASS:
     * - Cannot sein instantiated directly (no 'new MissionEquipment()')
     * - Can haben concrete methods (with implementation)
     * - Can haben abstract methods (no implementation, Unterklassees muss provide)
     * - Serves as blueprint for Unterklassees
     *
     * ABSTRACT METHOD:
     * - Declared but not implemented in Basisklasse
     * - Forces all Unterklassees zu provide implementation
     * - Ensures polymorphic Verhalten consistency
     */
    public static abstract class MissionEquipment {

        // ==================== PROTECTED FIELDS ====================

        protected String equipmentID;
        protected int energyLevel;
        protected String operationalStatus;


        // ==================== CONSTRUCTOR ====================

        public MissionEquipment(String id, int energy, String status) {
            this.equipmentID = id;

            if (energy < 0) {
                this.energyLevel = 0;
            } else if (energy > 100) {
                this.energyLevel = 100;
            } else {
                this.energyLevel = energy;
            }

            this.operationalStatus = status;
        }


        // ==================== CONCRETE METHODS ====================
        // (Have implementation, inherited by all Unterklassees)

        public void displayStatus() {
            System.out.println("  Equipment ID: " + equipmentID);
            System.out.println("  Energielevel: " + energyLevel + "%");
            System.out.println("  Status: " + operationalStatus);
        }

        public int getEnergy() {
            return energyLevel;
        }

        public void setEnergy(int energy) {
            if (energy < 0) {
                this.energyLevel = 0;
            } else if (energy > 100) {
                this.energyLevel = 100;
            } else {
                this.energyLevel = energy;
            }
        }

        public String getEquipmentID() {
            return equipmentID;
        }

        public String getStatus() {
            return operationalStatus;
        }


        // ==================== ABSTRACT METHOD ====================
        // (No implementation, Unterklassees MUST provide)

        /**
         * TODO 3.1: Declare abstract method performMaintenanceCheck()
         *
         * Diese Methode hat NO implementation here. Each Unterklasse muss provide
         * its own specialized maintenance check routine.
         *
         * This forces polymorphic Verhalten: all equipment kann sein checked for
         * maintenance, but each type performs different checks.
         */
        public abstract void performMaintenanceCheck();
    }


    /**
     * TODO 3.2: Rover Unterklasse mit performMaintenanceCheck() implementation
     */
    public static class Rover extends MissionEquipment {

        private String terrainType;
        private int speedKph;
        private String navigationSystem;


        public Rover(String id, int energy, String status, String terrain, int speed, String navSys) {
            super(id, energy, status);
            this.terrainType = terrain;
            this.speedKph = speed;
            this.navigationSystem = navSys;
        }


        public void move(String destination) {
            if (energyLevel < 15) {
                System.out.println("  ERROR: Insufficient energy for movement.");
                return;
            }
            System.out.println("  Rover moving to: " + destination);
            energyLevel -= 15;
        }

        public void scan() {
            if (energyLevel < 5) {
                System.out.println("  ERROR: Insufficient energy for scan.");
                return;
            }
            System.out.println("  Performing terrain scan...");
            energyLevel -= 5;
        }


        @Override
        public void displayStatus() {
            super.displayStatus();
            System.out.println("  Terrain Type: " + terrainType);
            System.out.println("  Speed: " + speedKph + " kph");
            System.out.println("  Navigation System: " + navigationSystem);
        }


        /**
         * TODO 3.2: Implementierung performMaintenanceCheck() for Rover
         *
         * Rover-specific maintenance: check navigation system, wheel integrity
         */
        @Override
        public void performMaintenanceCheck() {
            System.out.println("Maintenance check for " + equipmentID + " (Rover):");
            System.out.println("  ✓ Navigation system calibrated");

            // Simulate wheel integrity check based auf energy
            int wheelIntegrity = 70 + (energyLevel / 4);
            System.out.println("  ✓ Wheel integrity: " + wheelIntegrity + "%");

            if (wheelIntegrity < 80) {
                System.out.println("  ⚠ Wheel integrity below optimal, recommend inspection");
            }
        }
    }


    /**
     * TODO 3.3: Drill Unterklasse mit performMaintenanceCheck() implementation
     */
    public static class Drill extends MissionEquipment {

        private int drillDepth;
        private int rockHardness;
        private int sampleCapacity;
        private int currentSampleLoad; // Track how full the storage is


        public Drill(String id, int energy, String status, int depth, int hardness, int capacity) {
            super(id, energy, status);
            this.drillDepth = depth;
            this.rockHardness = hardness;
            this.sampleCapacity = capacity;
            this.currentSampleLoad = 0;
        }


        public void drill(int targetDepth) {
            if (energyLevel < 30) {
                System.out.println("  ERROR: Insufficient energy for drilling.");
                return;
            }
            System.out.println("  Drilling zu " + targetDepth + "m...");
            energyLevel -= 30;
        }

        public void extractSample() {
            if (energyLevel < 10) {
                System.out.println("  ERROR: Insufficient energy for extraction.");
                return;
            }
            System.out.println("  Extracting sample...");
            currentSampleLoad += 3; // Each extraction adds 3kg
            energyLevel -= 10;
        }


        @Override
        public void displayStatus() {
            super.displayStatus();
            System.out.println("  Drill Depth: " + drillDepth + " meters");
            System.out.println("  Rock Hardness: " + rockHardness + "/10");
            System.out.println("  Sample Capacity: " + sampleCapacity + " kg");
            System.out.println("  Current Load: " + currentSampleLoad + " kg");
        }


        /**
         * TODO 3.3: Implementierung performMaintenanceCheck() for Drill
         *
         * Drill-specific maintenance: check drill bit condition, sample capacity
         */
        @Override
        public void performMaintenanceCheck() {
            System.out.println("Maintenance check for " + equipmentID + " (Drill):");

            // Simulate drill bit condition based auf usage
            int bitCondition = 100 - (rockHardness * 3);
            System.out.println("  ✓ Drill bit condition: " + bitCondition + "%");

            if (bitCondition < 70) {
                System.out.println("  ⚠ Drill bit showing wear, recommend replacement");
            }

            // Check sample storage
            double loadPercentage = (currentSampleLoad * 100.0) / sampleCapacity;
            if (loadPercentage > 80) {
                System.out.println("  ⚠ Sample capacity nearly full (" + (int)loadPercentage + "%)");
            } else {
                System.out.println("  ✓ Sample storage capacity: " + (int)loadPercentage + "% full");
            }
        }
    }


    /**
     * TODO 3.4: SolarPanel Unterklasse mit performMaintenanceCheck() implementation
     */
    public static class SolarPanel extends MissionEquipment {

        private double surfaceArea;
        private double efficiency;
        private String orientation;


        public SolarPanel(String id, int energy, String status, double area, double eff, String orient) {
            super(id, energy, status);
            this.surfaceArea = area;
            this.efficiency = eff;
            this.orientation = orient;
        }


        public int generateEnergy() {
            double generated = (surfaceArea * efficiency) / 10.0;
            int energyGenerated = (int) generated;
            energyLevel += energyGenerated;
            if (energyLevel > 100) {
                energyLevel = 100;
            }
            return energyGenerated;
        }

        public void adjust(String newOrientation) {
            System.out.println("  Adjusting von " + orientation + " zu " + newOrientation);
            this.orientation = newOrientation;
        }


        @Override
        public void displayStatus() {
            super.displayStatus();
            System.out.println("  Surface Area: " + surfaceArea + " m²");
            System.out.println("  Efficiency: " + efficiency + "%");
            System.out.println("  Orientation: " + orientation);
        }


        /**
         * TODO 3.4: Implementierung performMaintenanceCheck() for SolarPanel
         *
         * SolarPanel-specific maintenance: check panel alignment, efficiency rating
         */
        @Override
        public void performMaintenanceCheck() {
            System.out.println("Maintenance check for " + equipmentID + " (SolarPanel):");
            System.out.println("  ✓ Panel alignment optimal");
            System.out.println("  ✓ Efficiency rating: " + efficiency + "%");

            if (efficiency < 85) {
                System.out.println("  ⚠ Efficiency below optimal, recommend cleaning");
            }
        }
    }


    /**
     * TODO 3.5: MissionControl class - Fleet management mit polymorphism
     *
     * Diese Klasse demonstriert the POWER of polymorphism:
     * - Manages diverse equipment types uniformly
     * - Doesn't need zu know specific types
     * - Polymorphic dispatch handles specialized Verhaltens automatically
     */
    public static class MissionControl {

        // ==================== FIELDS ====================

        private MissionEquipment[] fleet;  // POLYMORPHIC ARRAY!
        private int fleetSize;
        private int capacity;


        // ==================== CONSTRUCTOR ====================

        /**
         * TODO 3.5: Constructor initialisiert fleet array
         *
         * @param capacity Maximum number of equipment units zu manage
         */
        public MissionControl(int capacity) {
            this.capacity = capacity;
            this.fleet = new MissionEquipment[capacity]; // Array of Basisklasse type
            this.fleetSize = 0;
        }


        // ==================== FLEET MANAGEMENT METHODS ====================

        /**
         * TODO 3.6: Add equipment zu fleet
         *
         * Notice: parameter type ist MissionEquipment (Basisklasse).
         * Diese Methode kann accept ANY Unterklasse: Rover, Drill, SolarPanel, etc.
         * Dies ist POLYMORPHISM in action!
         *
         * @param equipment Equipment zu add (can sein any MissionEquipment Unterklasse)
         */
        public void addEquipment(MissionEquipment equipment) {
            if (fleetSize >= capacity) {
                System.out.println("  ERROR: Fleet bei capacity. Cannot add " + equipment.getEquipmentID());
                return;
            }

            fleet[fleetSize] = equipment; // Polymorphic assignment!
            fleetSize++;
            System.out.println("  + Added: " + equipment.getEquipmentID());
        }

        /**
         * TODO 3.6: Remove equipment von fleet by ID
         *
         * @param equipmentID ID of equipment zu remove
         */
        public void removeEquipment(String equipmentID) {
            int indexToRemove = -1;

            // Find equipment mit matching ID
            for (int i = 0; i < fleetSize; i++) {
                if (fleet[i].getEquipmentID().equals(equipmentID)) {
                    indexToRemove = i;
                    break;
                }
            }

            if (indexToRemove == -1) {
                System.out.println("  ERROR: Equipment " + equipmentID + " not found in fleet.");
                return;
            }

            // Shift remaining elements left
            for (int i = indexToRemove; i < fleetSize - 1; i++) {
                fleet[i] = fleet[i + 1];
            }
            fleet[fleetSize - 1] = null; // Clear last position
            fleetSize--;

            System.out.println("  - Removed: " + equipmentID);
        }


        // ==================== POLYMORPHIC COMMAND METHODS ====================

        /**
         * TODO 3.7: Activate all equipment polymorphically
         *
         * Notice: Diese Methode doesn't check types. It just calls methods
         * auf MissionEquipment references, und runtime dispatch ensures the
         * correct Unterklasse method executes!
         */
        public void activateAll() {
            System.out.println("\n[SOL 398] COMMAND: Activate All Equipment");
            System.out.println("================================================");

            for (int i = 0; i < fleetSize; i++) {
                MissionEquipment equipment = fleet[i];

                System.out.print("Activating " + equipment.getEquipmentID());

                // Determine type und simulate activation
                // In real polymorphism, we'd haben an activate() method in Basisklasse
                if (equipment instanceof Rover) {
                    System.out.println(" (Rover)... Navigation system online");
                } else if (equipment instanceof Drill) {
                    System.out.println(" (Drill)... Drill motor engaged");
                } else if (equipment instanceof SolarPanel) {
                    System.out.println(" (SolarPanel)... Panel orientation optimized");
                }
            }
        }

        /**
         * TODO 3.8: Display status for all equipment polymorphically
         *
         * POLYMORPHIC DISPATCH IN ACTION:
         * - fleet[i] ist declared as MissionEquipment
         * - Actual object might sein Rover, Drill, oder SolarPanel
         * - displayStatus() call dispatches zu correct overridden method AT RUNTIME
         * - Dies ist the essence of polymorphism!
         */
        public void statusReportAll() {
            System.out.println("\n[SOL 400] COMMAND: Status Report All");
            System.out.println("================================================");

            for (int i = 0; i < fleetSize; i++) {
                System.out.println("\nStatus for " + fleet[i].getEquipmentID() + ":");
                fleet[i].displayStatus(); // POLYMORPHIC CALL!
                System.out.println();
            }
        }

        /**
         * TODO 3.9: Perform maintenance check auf all equipment polymorphically
         *
         * ABSTRACT METHOD POLYMORPHISM:
         * - performMaintenanceCheck() ist abstract in MissionEquipment
         * - Each Unterklasse bietet its own implementation
         * - MissionControl doesn't know oder care about specifics
         * - Runtime dispatch handles everything!
         */
        public void maintenanceCheckAll() {
            System.out.println("\n[SOL 402] COMMAND: Maintenance Check All");
            System.out.println("================================================");

            for (int i = 0; i < fleetSize; i++) {
                fleet[i].performMaintenanceCheck(); // POLYMORPHIC ABSTRACT METHOD CALL!
                System.out.println();
            }
        }

        /**
         * Get current fleet size
         * @return Number of equipment units in fleet
         */
        public int getFleetSize() {
            return fleetSize;
        }

        /**
         * Display fleet summary
         */
        public void displayFleetSummary() {
            System.out.println("\nFleet size: " + fleetSize + " equipment units");
            System.out.println("Capacity: " + capacity);

            if (fleetSize > 0) {
                System.out.println("\nEquipment in fleet:");
                for (int i = 0; i < fleetSize; i++) {
                    System.out.println("  [" + (i+1) + "] " + fleet[i].getEquipmentID() +
                                     " - Energy: " + fleet[i].getEnergy() + "%");
                }
            }
        }
    }


    // ==================== TESTS UND DEMONSTRATIONEN ====================

    /**
     * Test polymorphic fleet management
     */
    public static void testPolymorphism() {
        System.out.println("[SOL 394] FLEET MANAGEMENT SYSTEM - Polymorphism");
        System.out.println("================================================");
        System.out.println("Mission Control initializing...\n");

        // Erstellung MissionControl
        MissionControl missionControl = new MissionControl(10);

        // Erstellung diverse equipment
        System.out.println("[SOL 396] Adding equipment zu fleet:");
        Rover spirit = new Rover("ROV-001", 100, "ACTIVE", "Rocky", 15, "GPS+IMU");
        Drill deepCore = new Drill("DRL-002", 80, "ACTIVE", 50, 7, 10);
        SolarPanel solarWing = new SolarPanel("SOL-003", 100, "ACTIVE", 25.0, 92.0, "South");
        Rover opportunity = new Rover("ROV-004", 92, "ACTIVE", "Sandy", 18, "GPS+LIDAR");

        // Add zu fleet - POLYMORPHIC CALLS!
        missionControl.addEquipment(spirit);      // Rover IS-A MissionEquipment
        missionControl.addEquipment(deepCore);    // Drill IS-A MissionEquipment
        missionControl.addEquipment(solarWing);   // SolarPanel IS-A MissionEquipment
        missionControl.addEquipment(opportunity); // Rover IS-A MissionEquipment

        // Display fleet
        missionControl.displayFleetSummary();

        // Test polymorphic Befehls
        missionControl.activateAll();           // Polymorphic activation
        missionControl.statusReportAll();       // Polymorphic status display
        missionControl.maintenanceCheckAll();   // Polymorphic abstract method calls
    }

    /**
     * Demonstrate polymorphism principles
     */
    public static void demonstratePolymorphismPrinciples() {
        System.out.println("\n[SOL 404] POLYMORPHISM DEMONSTRATION:");
        System.out.println("================================================");

        System.out.println("SCHLÜSSELKONZEPTE:");
        System.out.println("  1. MissionControl doesn't know specific equipment types");
        System.out.println("     - Works mit MissionEquipment references only");
        System.out.println("     - Type-agnostic fleet management");
        System.out.println();

        System.out.println("  2. Fleet array holds MissionEquipment references");
        System.out.println("     - Can store ANY Unterklasse (Rover, Drill, SolarPanel)");
        System.out.println("     - MissionEquipment[] fleet = new MissionEquipment[10];");
        System.out.println("     - fleet[0] = new Rover(...);  // Valid!");
        System.out.println("     - fleet[1] = new Drill(...);  // Valid!");
        System.out.println();

        System.out.println("  3. Runtime method resolution (dynamic dispatch)");
        System.out.println("     - Compiler knows: fleet[i] ist MissionEquipment");
        System.out.println("     - Runtime knows: fleet[i] ist ACTUALLY a Rover");
        System.out.println("     - fleet[i].displayStatus() calls Rover.displayStatus()");
        System.out.println("     - Decision made bei RUNTIME based auf actual object type!");
        System.out.println();

        System.out.println("  4. Easy zu extend - Add new equipment without changing MissionControl");
        System.out.println("     - Erstellung new Unterklasse: class Excavator extends MissionEquipment");
        System.out.println("     - Implementierung abstract methods: performMaintenanceCheck()");
        System.out.println("     - Add zu fleet: missionControl.addEquipment(new Excavator(...))");
        System.out.println("     - MissionControl Befehls work automatically!");
        System.out.println();

        System.out.println("  ✓ Dies ist the POWER of polymorphism!");
    }

    /**
     * Test abstract class restrictions
     */
    public static void testAbstractClassRestrictions() {
        System.out.println("\n\n[SOL 403] ABSTRACT CLASS TEST:");
        System.out.println("================================================");

        System.out.println("Attempting zu instantiate abstract class:");
        System.out.println("  Code: MissionEquipment generic = new MissionEquipment(\"GEN\", 100, \"ACTIVE\");");
        System.out.println("  Result: COMPILER ERROR!");
        System.out.println("  Error message: 'MissionEquipment ist abstract; kann nicht sein instantiated'");
        System.out.println();

        System.out.println("Why abstract classes kann nicht sein instantiated:");
        System.out.println("  - Abstract methods haben no implementation");
        System.out.println("  - What would performMaintenanceCheck() do auf generic equipment?");
        System.out.println("  - Abstract class ist incomplete - Unterklassees complete it");
        System.out.println();

        // Uncomment zu see compiler error:
        // MissionEquipment generic = new MissionEquipment("GEN", 100, "ACTIVE");

        System.out.println("  ✓ Abstract classes serve as blueprints, not instantiable objects");
    }

    /**
     * TODO 3.10: BlueJ Object Bench Testing Instructions
     *
     * POLYMORPHISM TESTING WORKFLOW:
     * =============================
     * 1. Compile all classes
     * 2. Erstellung MissionControl:
     *    Rechtsklick MissionControl → new MissionControl(10)
     * 3. Erstellung equipment Instanzs:
     *    - new Rover("ROV-001", 100, "ACTIVE", "Rocky", 15, "GPS")
     *    - new Drill("DRL-001", 80, "ACTIVE", 50, 7, 10)
     *    - new SolarPanel("SOL-001", 100, "ACTIVE", 25.0, 92.0, "South")
     * 4. Add equipment zu MissionControl:
     *    - Rechtsklick missionControl object
     *    - Rufe auf addEquipment(equipment)
     *    - Pass each equipment object as parameter
     * 5. Test polymorphic Befehls:
     *    - activateAll() - observe different activation messages
     *    - statusReportAll() - observe polymorphic displayStatus() calls
     *    - maintenanceCheckAll() - observe abstract method implementations
     * 6. Versuche zu create abstract class:
     *    - Attempt: new MissionEquipment(...)
     *    - Observe: COMPILER ERROR (abstract class kann nicht sein instantiated)
     *
     * OBSERVE:
     * - MissionControl manages diverse types uniformly
     * - Runtime dispatches zu correct Unterklasse methods
     * - Easy zu add new equipment types
     */

    /**
     * Hauptmethode - Führe alle Tests aus
     */
    public static void main(String[] args) {
        // Test 1: Polymorphic fleet management
        testPolymorphism();

        // Test 2: Abstract class restrictions
        testAbstractClassRestrictions();

        // Test 3: Demonstrate polymorphism principles
        demonstratePolymorphismPrinciples();

        // Final mission status
        System.out.println("\n\n================================================");
        System.out.println("[SOL 404] MISSIONSSTATUS: Fleet management operational");
        System.out.println("================================================");
        System.out.println("\nKEY LEARNINGS:");
        System.out.println("  1. Abstract classes kann nicht sein instantiated directly");
        System.out.println("  2. Abstract methods force Unterklassees zu provide implementations");
        System.out.println("  3. Polymorphic collections hold Basisklasse references zu Unterklasse objects");
        System.out.println("  4. Runtime method resolution dispatches zu correct Unterklasse method");
        System.out.println("  5. Polymorphism enables extensible, maintainable system design");
        System.out.println("  6. MissionControl ist type-agnostic - works mit any MissionEquipment Unterklasse");
        System.out.println("\nREADY FOR EXERCISE 4: Integration challenge - Design your own system!");
    }
}
