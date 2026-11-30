/**
 * Mars Mission Programming Academy
 * Lektion 9: Objektorientierte Programmierung (Aufbau von Missionsystemen)
 * Exercise 3: Fleet Management System - Polymorphism
 *
 * Mission Brief: Managing Diverse Equipment Through Polymorphic Design
 * Sol-Bereich: 394-404 (11 Sols)
 * Gerüstbau-Ebene: 20% provided
 *
 * LERNZIELE:
 * - Understand polymorphism and runtime method resolution
 * - Create abstract classes and abstract methods
 * - Implement polymorphic collections (MissionEquipment[] array)
 * - Use method overriding for polymorphic behavior
 * - Build MissionControl class that manages diverse equipment uniformly
 * - Understand benefits of polymorphism for extensibility
 *
 * MISSIONSHINTERGRUND:
 * Mission Control needs to manage a diverse fleet of equipment (Rovers, Drills,
 * SolarPanels) without knowing specific types. Polymorphism allows treating all
 * equipment uniformly through a common base class interface, while each type
 * responds with specialized behavior at runtime.
 *
 * KEY CONCEPT - POLYMORPHISM:
 * "Many forms" - Same method call produces different behavior depending on
 * the actual object type at runtime. MissionControl calls equipment.performMaintenanceCheck(),
 * and each equipment type executes its own specialized maintenance routine.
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
 * Runtime determines which method executes based on actual object type!
 *
 * EXPECTED OUTPUT:
 * [SOL 394] FLEET MANAGEMENT SYSTEM - Polymorphism
 * ================================================
 * Mission Control initializing...
 *
 * [SOL 396] Adding equipment to fleet:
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
 *   - Runtime method resolution dispatches to correct subclass method
 *   - Easy to add new equipment types without changing MissionControl
 */

public class Exercise03_Solution {

    /**
     * TODO 3.1: Make MissionEquipment abstract with abstract method
     *
     * ABSTRACT CLASS:
     * - Cannot be instantiated directly (no 'new MissionEquipment()')
     * - Can have concrete methods (with implementation)
     * - Can have abstract methods (no implementation, subclasses must provide)
     * - Serves as blueprint for subclasses
     *
     * ABSTRACT METHOD:
     * - Declared but not implemented in base class
     * - Forces all subclasses to provide implementation
     * - Ensures polymorphic behavior consistency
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
        // (Have implementation, inherited by all subclasses)

        public void displayStatus() {
            System.out.println("  Equipment ID: " + equipmentID);
            System.out.println("  Energy Level: " + energyLevel + "%");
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
        // (No implementation, subclasses MUST provide)

        /**
         * TODO 3.1: Declare abstract method performMaintenanceCheck()
         *
         * This method has NO implementation here. Each subclass must provide
         * its own specialized maintenance check routine.
         *
         * This forces polymorphic behavior: all equipment can be checked for
         * maintenance, but each type performs different checks.
         */
        public abstract void performMaintenanceCheck();
    }


    /**
     * TODO 3.2: Rover subclass with performMaintenanceCheck() implementation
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
         * TODO 3.2: Implement performMaintenanceCheck() for Rover
         *
         * Rover-specific maintenance: check navigation system, wheel integrity
         */
        @Override
        public void performMaintenanceCheck() {
            System.out.println("Maintenance check for " + equipmentID + " (Rover):");
            System.out.println("  ✓ Navigation system calibrated");

            // Simulate wheel integrity check based on energy
            int wheelIntegrity = 70 + (energyLevel / 4);
            System.out.println("  ✓ Wheel integrity: " + wheelIntegrity + "%");

            if (wheelIntegrity < 80) {
                System.out.println("  ⚠ Wheel integrity below optimal, recommend inspection");
            }
        }
    }


    /**
     * TODO 3.3: Drill subclass with performMaintenanceCheck() implementation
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
            System.out.println("  Drilling to " + targetDepth + "m...");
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
         * TODO 3.3: Implement performMaintenanceCheck() for Drill
         *
         * Drill-specific maintenance: check drill bit condition, sample capacity
         */
        @Override
        public void performMaintenanceCheck() {
            System.out.println("Maintenance check for " + equipmentID + " (Drill):");

            // Simulate drill bit condition based on usage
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
     * TODO 3.4: SolarPanel subclass with performMaintenanceCheck() implementation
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
            System.out.println("  Adjusting from " + orientation + " to " + newOrientation);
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
         * TODO 3.4: Implement performMaintenanceCheck() for SolarPanel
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
     * TODO 3.5: MissionControl class - Fleet management with polymorphism
     *
     * This class demonstrates the POWER of polymorphism:
     * - Manages diverse equipment types uniformly
     * - Doesn't need to know specific types
     * - Polymorphic dispatch handles specialized behaviors automatically
     */
    public static class MissionControl {

        // ==================== FIELDS ====================

        private MissionEquipment[] fleet;  // POLYMORPHIC ARRAY!
        private int fleetSize;
        private int capacity;


        // ==================== CONSTRUCTOR ====================

        /**
         * TODO 3.5: Constructor initializes fleet array
         *
         * @param capacity Maximum number of equipment units to manage
         */
        public MissionControl(int capacity) {
            this.capacity = capacity;
            this.fleet = new MissionEquipment[capacity]; // Array of base class type
            this.fleetSize = 0;
        }


        // ==================== FLEET MANAGEMENT METHODS ====================

        /**
         * TODO 3.6: Add equipment to fleet
         *
         * Notice: parameter type is MissionEquipment (base class).
         * This method can accept ANY subclass: Rover, Drill, SolarPanel, etc.
         * This is POLYMORPHISM in action!
         *
         * @param equipment Equipment to add (can be any MissionEquipment subclass)
         */
        public void addEquipment(MissionEquipment equipment) {
            if (fleetSize >= capacity) {
                System.out.println("  ERROR: Fleet at capacity. Cannot add " + equipment.getEquipmentID());
                return;
            }

            fleet[fleetSize] = equipment; // Polymorphic assignment!
            fleetSize++;
            System.out.println("  + Added: " + equipment.getEquipmentID());
        }

        /**
         * TODO 3.6: Remove equipment from fleet by ID
         *
         * @param equipmentID ID of equipment to remove
         */
        public void removeEquipment(String equipmentID) {
            int indexToRemove = -1;

            // Find equipment with matching ID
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
         * Notice: This method doesn't check types. It just calls methods
         * on MissionEquipment references, and runtime dispatch ensures the
         * correct subclass method executes!
         */
        public void activateAll() {
            System.out.println("\n[SOL 398] COMMAND: Activate All Equipment");
            System.out.println("================================================");

            for (int i = 0; i < fleetSize; i++) {
                MissionEquipment equipment = fleet[i];

                System.out.print("Activating " + equipment.getEquipmentID());

                // Determine type and simulate activation
                // In real polymorphism, we'd have an activate() method in base class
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
         * - fleet[i] is declared as MissionEquipment
         * - Actual object might be Rover, Drill, or SolarPanel
         * - displayStatus() call dispatches to correct overridden method AT RUNTIME
         * - This is the essence of polymorphism!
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
         * TODO 3.9: Perform maintenance check on all equipment polymorphically
         *
         * ABSTRACT METHOD POLYMORPHISM:
         * - performMaintenanceCheck() is abstract in MissionEquipment
         * - Each subclass provides its own implementation
         * - MissionControl doesn't know or care about specifics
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

        // Create MissionControl
        MissionControl missionControl = new MissionControl(10);

        // Create diverse equipment
        System.out.println("[SOL 396] Adding equipment to fleet:");
        Rover spirit = new Rover("ROV-001", 100, "AKTIV", "Rocky", 15, "GPS+IMU");
        Drill deepCore = new Drill("DRL-002", 80, "AKTIV", 50, 7, 10);
        SolarPanel solarWing = new SolarPanel("SOL-003", 100, "AKTIV", 25.0, 92.0, "South");
        Rover opportunity = new Rover("ROV-004", 92, "AKTIV", "Sandy", 18, "GPS+LIDAR");

        // Add to fleet - POLYMORPHIC CALLS!
        missionControl.addEquipment(spirit);      // Rover IS-A MissionEquipment
        missionControl.addEquipment(deepCore);    // Drill IS-A MissionEquipment
        missionControl.addEquipment(solarWing);   // SolarPanel IS-A MissionEquipment
        missionControl.addEquipment(opportunity); // Rover IS-A MissionEquipment

        // Display fleet
        missionControl.displayFleetSummary();

        // Test polymorphic commands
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

        System.out.println("WICHTIGE KONZEPTE:");
        System.out.println("  1. MissionControl doesn't know specific equipment types");
        System.out.println("     - Works with MissionEquipment references only");
        System.out.println("     - Type-agnostic fleet management");
        System.out.println();

        System.out.println("  2. Fleet array holds MissionEquipment references");
        System.out.println("     - Can store ANY subclass (Rover, Drill, SolarPanel)");
        System.out.println("     - MissionEquipment[] fleet = new MissionEquipment[10];");
        System.out.println("     - fleet[0] = new Rover(...);  // Valid!");
        System.out.println("     - fleet[1] = new Drill(...);  // Valid!");
        System.out.println();

        System.out.println("  3. Runtime method resolution (dynamic dispatch)");
        System.out.println("     - Compiler knows: fleet[i] is MissionEquipment");
        System.out.println("     - Runtime knows: fleet[i] is ACTUALLY a Rover");
        System.out.println("     - fleet[i].displayStatus() calls Rover.displayStatus()");
        System.out.println("     - Decision made at RUNTIME based on actual object type!");
        System.out.println();

        System.out.println("  4. Easy to extend - Add new equipment without changing MissionControl");
        System.out.println("     - Create new subclass: class Excavator extends MissionEquipment");
        System.out.println("     - Implement abstract methods: performMaintenanceCheck()");
        System.out.println("     - Add to fleet: missionControl.addEquipment(new Excavator(...))");
        System.out.println("     - MissionControl commands work automatically!");
        System.out.println();

        System.out.println("  ✓ This is the POWER of polymorphism!");
    }

    /**
     * Test abstract class restrictions
     */
    public static void testAbstractClassRestrictions() {
        System.out.println("\n\n[SOL 403] ABSTRACT CLASS TEST:");
        System.out.println("================================================");

        System.out.println("Attempting to instantiate abstract class:");
        System.out.println("  Code: MissionEquipment generic = new MissionEquipment(\"GEN\", 100, \"AKTIV\");");
        System.out.println("  Result: COMPILER ERROR!");
        System.out.println("  Error message: 'MissionEquipment is abstract; cannot be instantiated'");
        System.out.println();

        System.out.println("Why abstract classes cannot be instantiated:");
        System.out.println("  - Abstract methods have no implementation");
        System.out.println("  - What would performMaintenanceCheck() do on generic equipment?");
        System.out.println("  - Abstract class is incomplete - subclasses complete it");
        System.out.println();

        // Uncomment to see compiler error:
        // MissionEquipment generic = new MissionEquipment("GEN", 100, "AKTIV");

        System.out.println("  ✓ Abstract classes serve as blueprints, not instantiable objects");
    }

    /**
     * TODO 3.10: BlueJ Object Bench Test-Anleitung
     *
     * POLYMORPHISM TESTING WORKFLOW:
     * =============================
     * 1. Compile all classes
     * 2. Create MissionControl:
     *    Right-click MissionControl → new MissionControl(10)
     * 3. Create equipment instances:
     *    - new Rover("ROV-001", 100, "AKTIV", "Rocky", 15, "GPS")
     *    - new Drill("DRL-001", 80, "AKTIV", 50, 7, 10)
     *    - new SolarPanel("SOL-001", 100, "AKTIV", 25.0, 92.0, "South")
     * 4. Add equipment to MissionControl:
     *    - Right-click missionControl object
     *    - Invoke addEquipment(equipment)
     *    - Pass each equipment object as parameter
     * 5. Test polymorphic commands:
     *    - activateAll() - observe different activation messages
     *    - statusReportAll() - observe polymorphic displayStatus() calls
     *    - maintenanceCheckAll() - observe abstract method implementations
     * 6. Try to create abstract class:
     *    - Attempt: new MissionEquipment(...)
     *    - Observe: COMPILER ERROR (abstract class cannot be instantiated)
     *
     * OBSERVE:
     * - MissionControl manages diverse types uniformly
     * - Runtime dispatches to correct subclass methods
     * - Easy to add new equipment types
     */

    /**
     * Main-Methode - Führe alle Tests aus
     */
    public static void main(String[] args) {
        // Test 1: Polymorphic fleet management
        testPolymorphism();

        // Test 2: Abstract class restrictions
        testAbstractClassRestrictions();

        // Test 3: Demonstrate polymorphism principles
        demonstratePolymorphismPrinciples();

        // Endgültiger Missionsstatus
        System.out.println("\n\n================================================");
        System.out.println("[SOL 404] MISSION STATUS: Fleet management operational");
        System.out.println("================================================");
        System.out.println("\nWICHTIGE ERKENNTNISSE:");
        System.out.println("  1. Abstract classes cannot be instantiated directly");
        System.out.println("  2. Abstract methods force subclasses to provide implementations");
        System.out.println("  3. Polymorphic collections hold base class references to subclass objects");
        System.out.println("  4. Runtime method resolution dispatches to correct subclass method");
        System.out.println("  5. Polymorphism enables extensible, maintainable system design");
        System.out.println("  6. MissionControl is type-agnostic - works with any MissionEquipment subclass");
        System.out.println("\nREADY FOR EXERCISE 4: Integration challenge - Design your own system!");
    }
}
