/**
 * Mars Mission Programming Academy
 * Lektion 9: Objektorientierte Programmierung (Aufbau von Missionssystemen)
 * COMPREHENSIVE REFERENCE IMPLEMENTATION
 *
 * PURPOSE: Demonstrate all OOP-Konzepte in one cohesive file
 * =========================================================
 * This file serves as a complete reference showing:
 * - Klassen und Objekte
 * - Encapsulation mit getters/setters
 * - Inheritance mit extends und super
 * - Polymorphism mit abstract classes
 * - Polymorphic collections und runtime dispatch
 * - Best practices for OOP design
 *
 * DO NOT MODIFY THIS FILE
 * Dies ist a reference implementation for study und comparison
 *
 * CONTENTS:
 * =========
 * Part 1: MissionEquipment Hierarchy (Rovers, Drills, SolarPanels)
 * Part 2: Life Support System (Alternative hierarchy example)
 * Part 3: Testing und demonstrations
 */

public class MarsRoverOOP_REFERENCE_ONLY {

    // ============================================================================
    // PART 1: MISSION EQUIPMENT HIERARCHY
    // ============================================================================

    /**
     * MissionEquipment - Abstract Basisklasse for all mission equipment
     *
     * ENCAPSULATION: Fields sind protected (accessible by Unterklassees)
     * ABSTRACTION: performMaintenanceCheck() ist abstract (Unterklassees muss implement)
     * POLYMORPHISM: This Basisklasse type enables polymorphic collections
     */
    public static abstract class MissionEquipment {

        // Protected Felds - accessible by Unterklassees
        protected String equipmentID;
        protected int energyLevel;          // 0-100%
        protected String operationalStatus;  // ACTIVE, STANDBY, MAINTENANCE

        /**
         * Constructor - Initialize common Felds
         */
        public MissionEquipment(String id, int energy, String status) {
            this.equipmentID = id;
            this.energyLevel = (energy < 0) ? 0 : (energy > 100) ? 100 : energy;
            this.operationalStatus = status;
        }

        // Concrete methods (have implementation, inherited by all Unterklassees)
        public void displayStatus() {
            System.out.println("  Equipment ID: " + equipmentID);
            System.out.println("  Energielevel: " + energyLevel + "%");
            System.out.println("  Status: " + operationalStatus);
        }

        public int getEnergy() { return energyLevel; }
        public void setEnergy(int energy) {
            this.energyLevel = (energy < 0) ? 0 : (energy > 100) ? 100 : energy;
        }
        public String getEquipmentID() { return equipmentID; }
        public String getStatus() { return operationalStatus; }

        // Abstract method - Unterklassees MUST implement
        public abstract void performMaintenanceCheck();
    }


    /**
     * Rover - Unterklasse for mobile exploration vehicles
     *
     * INHERITANCE: Extends MissionEquipment (IS-A relationship)
     * SPECIALIZATION: Adds terrain navigation und scanning capabilities
     */
    public static class Rover extends MissionEquipment {

        private String terrainType;
        private int speedKph;
        private String navigationSystem;

        /**
         * Constructor mit super() chaining
         */
        public Rover(String id, int energy, String status, String terrain, int speed, String navSys) {
            super(id, energy, status);  // Initialize Basisklasse Felds
            this.terrainType = terrain;
            this.speedKph = speed;
            this.navigationSystem = navSys;
        }

        // Rover-specific methods
        public void move(String destination) {
            if (energyLevel < 15) {
                System.out.println("  ERROR: Insufficient energy for movement.");
                return;
            }
            System.out.println("  Rover moving to: " + destination);
            System.out.println("  Terrain: " + terrainType + " | Speed: " + speedKph + " kph");
            energyLevel -= 15;
            System.out.println("  Energy remaining: " + energyLevel + "%");
        }

        public void scan() {
            if (energyLevel < 5) {
                System.out.println("  ERROR: Insufficient energy for scan.");
                return;
            }
            System.out.println("  Performing terrain scan mit " + navigationSystem + "...");
            energyLevel -= 5;
            System.out.println("  Scan complete. Energy: " + energyLevel + "%");
        }

        // Override Basisklasse method zu add specialized information
        @Override
        public void displayStatus() {
            super.displayStatus();  // Call Basisklasse version first
            System.out.println("  Terrain Type: " + terrainType);
            System.out.println("  Speed: " + speedKph + " kph");
            System.out.println("  Navigation: " + navigationSystem);
        }

        // Implementierung abstract method von Basisklasse
        @Override
        public void performMaintenanceCheck() {
            System.out.println("Maintenance check for " + equipmentID + " (Rover):");
            System.out.println("  ✓ Navigation system calibrated");
            int wheelIntegrity = 70 + (energyLevel / 4);
            System.out.println("  ✓ Wheel integrity: " + wheelIntegrity + "%");
            if (wheelIntegrity < 80) {
                System.out.println("  ⚠ Recommend inspection");
            }
        }
    }


    /**
     * Drill - Unterklasse for core sample extraction
     */
    public static class Drill extends MissionEquipment {

        private int drillDepth;        // meters
        private int rockHardness;      // 1-10 scale
        private int sampleCapacity;    // kg
        private int currentLoad;

        public Drill(String id, int energy, String status, int depth, int hardness, int capacity) {
            super(id, energy, status);
            this.drillDepth = depth;
            this.rockHardness = hardness;
            this.sampleCapacity = capacity;
            this.currentLoad = 0;
        }

        public void drill(int targetDepth) {
            if (energyLevel < 30) {
                System.out.println("  ERROR: Insufficient energy for drilling.");
                return;
            }
            int actualDepth = Math.min(targetDepth, drillDepth);
            System.out.println("  Drilling zu " + actualDepth + "m (hardness: " + rockHardness + "/10)...");
            energyLevel -= 30;
            System.out.println("  Drilling complete. Energy: " + energyLevel + "%");
        }

        public void extractSample() {
            if (energyLevel < 10) {
                System.out.println("  ERROR: Insufficient energy for extraction.");
                return;
            }
            if (currentLoad >= sampleCapacity) {
                System.out.println("  ERROR: Sample storage full.");
                return;
            }
            System.out.println("  Extracting core sample...");
            currentLoad += 3;
            energyLevel -= 10;
            System.out.println("  Sample stored. Load: " + currentLoad + "/" + sampleCapacity + " kg");
        }

        @Override
        public void displayStatus() {
            super.displayStatus();
            System.out.println("  Drill Depth: " + drillDepth + "m | Hardness: " + rockHardness + "/10");
            System.out.println("  Sample Load: " + currentLoad + "/" + sampleCapacity + " kg");
        }

        @Override
        public void performMaintenanceCheck() {
            System.out.println("Maintenance check for " + equipmentID + " (Drill):");
            int bitCondition = 100 - (rockHardness * 3);
            System.out.println("  ✓ Drill bit condition: " + bitCondition + "%");
            double loadPercentage = (currentLoad * 100.0) / sampleCapacity;
            System.out.println("  ✓ Sample storage: " + (int)loadPercentage + "% full");
            if (loadPercentage > 80) {
                System.out.println("  ⚠ Nearly full, recommend emptying");
            }
        }
    }


    /**
     * SolarPanel - Unterklasse for energy generation
     */
    public static class SolarPanel extends MissionEquipment {

        private double surfaceArea;    // m²
        private double efficiency;     // percentage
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
            System.out.println("  Generating " + energyGenerated + "% energy...");
            energyLevel += energyGenerated;
            if (energyLevel > 100) { energyLevel = 100; }
            System.out.println("  Neues Energielevel: " + energyLevel + "%");
            return energyGenerated;
        }

        public void adjust(String newOrientation) {
            System.out.println("  Adjusting von " + orientation + " zu " + newOrientation);
            this.orientation = newOrientation;
        }

        @Override
        public void displayStatus() {
            super.displayStatus();
            System.out.println("  Surface Area: " + surfaceArea + " m² | Efficiency: " + efficiency + "%");
            System.out.println("  Orientation: " + orientation);
        }

        @Override
        public void performMaintenanceCheck() {
            System.out.println("Maintenance check for " + equipmentID + " (SolarPanel):");
            System.out.println("  ✓ Panel alignment optimal");
            System.out.println("  ✓ Efficiency: " + efficiency + "%");
            if (efficiency < 85) {
                System.out.println("  ⚠ Recommend cleaning");
            }
        }
    }


    /**
     * MissionControl - Polymorphic fleet manager
     *
     * POLYMORPHISM KEY CONCEPT:
     * - fleet array ist type MissionEquipment[] (Basisklasse)
     * - Can hold ANY Unterklasse: Rover, Drill, SolarPanel
     * - Method calls dispatch zu correct Unterklasse bei RUNTIME
     */
    public static class MissionControl {

        private MissionEquipment[] fleet;  // POLYMORPHIC ARRAY!
        private int fleetSize;
        private int capacity;

        public MissionControl(int capacity) {
            this.capacity = capacity;
            this.fleet = new MissionEquipment[capacity];
            this.fleetSize = 0;
        }

        // Polymorphic parameter - accepts ANY MissionEquipment Unterklasse
        public void addEquipment(MissionEquipment equipment) {
            if (fleetSize >= capacity) {
                System.out.println("  ERROR: Fleet bei capacity.");
                return;
            }
            fleet[fleetSize] = equipment;
            fleetSize++;
            System.out.println("  + Added: " + equipment.getEquipmentID());
        }

        public void removeEquipment(String equipmentID) {
            int index = -1;
            for (int i = 0; i < fleetSize; i++) {
                if (fleet[i].getEquipmentID().equals(equipmentID)) {
                    index = i;
                    break;
                }
            }
            if (index == -1) {
                System.out.println("  ERROR: Equipment not found.");
                return;
            }
            for (int i = index; i < fleetSize - 1; i++) {
                fleet[i] = fleet[i + 1];
            }
            fleet[fleetSize - 1] = null;
            fleetSize--;
            System.out.println("  - Removed: " + equipmentID);
        }

        // POLYMORPHIC METHOD: Calls overridden displayStatus() auf each equipment
        public void statusReportAll() {
            System.out.println("\nSTATUS REPORT:");
            System.out.println("================================================");
            for (int i = 0; i < fleetSize; i++) {
                System.out.println("\n" + fleet[i].getEquipmentID() + ":");
                fleet[i].displayStatus();  // Runtime dispatch zu correct Unterklasse!
            }
        }

        // POLYMORPHIC METHOD: Calls abstract method implementation auf each equipment
        public void maintenanceCheckAll() {
            System.out.println("\nMAINTENANCE CHECK:");
            System.out.println("================================================");
            for (int i = 0; i < fleetSize; i++) {
                fleet[i].performMaintenanceCheck();  // Runtime dispatch!
                System.out.println();
            }
        }

        public void displayFleetSummary() {
            System.out.println("\nFleet: " + fleetSize + "/" + capacity + " units");
            for (int i = 0; i < fleetSize; i++) {
                System.out.println("  [" + (i+1) + "] " + fleet[i].getEquipmentID() +
                                 " (Energy: " + fleet[i].getEnergy() + "%)");
            }
        }
    }


    // ============================================================================
    // PART 2: LIFE SUPPORT SYSTEM (Alternative hierarchy example)
    // ============================================================================

    /**
     * LifeSupportUnit - Abstract Basisklasse for life support components
     *
     * This demonstriert that OOP patterns apply zu ANY domain!
     */
    public static abstract class LifeSupportUnit {

        protected String unitID;
        protected int powerLevel;          // 0-100%
        protected String operationalStatus;
        protected int alertLevel;          // 0=normal, 1=caution, 2=critical

        public LifeSupportUnit(String id, int power, String status) {
            this.unitID = id;
            this.powerLevel = (power < 0) ? 0 : (power > 100) ? 100 : power;
            this.operationalStatus = status;
            this.alertLevel = 0;
        }

        public void displayStatus() {
            System.out.println("  Unit ID: " + unitID);
            System.out.println("  Power: " + powerLevel + "%");
            System.out.println("  Status: " + operationalStatus);
            String alert = (alertLevel == 0) ? "NORMAL" : (alertLevel == 1) ? "CAUTION" : "CRITICAL";
            System.out.println("  Alert Level: " + alert);
        }

        public int getPower() { return powerLevel; }
        public void setPower(int power) {
            this.powerLevel = (power < 0) ? 0 : (power > 100) ? 100 : power;
        }
        public String getUnitID() { return unitID; }

        // Abstract method - each component hat unique emergency response
        public abstract void performEmergencyProtocol();
    }


    /**
     * OxygenGenerator - Generates breathable oxygen
     */
    public static class OxygenGenerator extends LifeSupportUnit {

        private double productionRate;  // L/min
        private double purityLevel;     // percentage
        private int tankCapacity;       // liters

        public OxygenGenerator(String id, int power, String status, double rate, double purity, int capacity) {
            super(id, power, status);
            this.productionRate = rate;
            this.purityLevel = purity;
            this.tankCapacity = capacity;
        }

        public void generateOxygen() {
            if (powerLevel < 20) {
                System.out.println("  ERROR: Insufficient power for oxygen generation.");
                return;
            }
            System.out.println("  Generating oxygen bei " + productionRate + " L/min...");
            System.out.println("  Purity: " + purityLevel + "%");
            powerLevel -= 5;
        }

        @Override
        public void displayStatus() {
            super.displayStatus();
            System.out.println("  Production Rate: " + productionRate + " L/min");
            System.out.println("  Purity Level: " + purityLevel + "%");
        }

        @Override
        public void performEmergencyProtocol() {
            System.out.println("EMERGENCY: OxygenGenerator " + unitID);
            System.out.println("  → Increasing production zu 150%");
            System.out.println("  → Priority oxygen allocation activated");
            alertLevel = 2;
        }
    }


    /**
     * WaterRecycler - Recycles und purifies water
     */
    public static class WaterRecycler extends LifeSupportUnit {

        private double recoveryRate;    // percentage
        private String filterCondition;
        private int waterQuality;       // 0-100

        public WaterRecycler(String id, int power, String status, double recovery, String filter, int quality) {
            super(id, power, status);
            this.recoveryRate = recovery;
            this.filterCondition = filter;
            this.waterQuality = quality;
        }

        public void recycleWater() {
            if (powerLevel < 15) {
                System.out.println("  ERROR: Insufficient power for water recycling.");
                return;
            }
            System.out.println("  Recycling water bei " + recoveryRate + "% efficiency...");
            System.out.println("  Water quality: " + waterQuality + "/100");
            powerLevel -= 3;
        }

        @Override
        public void displayStatus() {
            super.displayStatus();
            System.out.println("  Recovery Rate: " + recoveryRate + "%");
            System.out.println("  Filter: " + filterCondition);
            System.out.println("  Water Quality: " + waterQuality + "/100");
        }

        @Override
        public void performEmergencyProtocol() {
            System.out.println("EMERGENCY: WaterRecycler " + unitID);
            System.out.println("  → Entering conservation mode");
            System.out.println("  → Emergency filtration enabled");
            alertLevel = 2;
        }
    }


    /**
     * TemperatureRegulator - Maintains habitat temperature
     */
    public static class TemperatureRegulator extends LifeSupportUnit {

        private double currentTemp;
        private double targetTemp;
        private String adjustmentMode;  // AUTO, MANUAL

        public TemperatureRegulator(String id, int power, String status, double current, double target, String mode) {
            super(id, power, status);
            this.currentTemp = current;
            this.targetTemp = target;
            this.adjustmentMode = mode;
        }

        public void regulate() {
            if (powerLevel < 10) {
                System.out.println("  ERROR: Insufficient power for temperature regulation.");
                return;
            }
            double difference = Math.abs(currentTemp - targetTemp);
            if (difference > 1.0) {
                System.out.println("  Adjusting temperature: " + currentTemp + "°C → " + targetTemp + "°C");
                currentTemp += (currentTemp < targetTemp) ? 0.5 : -0.5;
                powerLevel -= 2;
            } else {
                System.out.println("  Temperature stable bei " + currentTemp + "°C");
            }
        }

        @Override
        public void displayStatus() {
            super.displayStatus();
            System.out.println("  Current Temp: " + currentTemp + "°C");
            System.out.println("  Target Temp: " + targetTemp + "°C");
            System.out.println("  Mode: " + adjustmentMode);
        }

        @Override
        public void performEmergencyProtocol() {
            System.out.println("EMERGENCY: TemperatureRegulator " + unitID);
            System.out.println("  → Maintaining stable temperature");
            System.out.println("  → Switching zu backup power");
            alertLevel = 2;
        }
    }


    /**
     * LifeSupportControl - Polymorphic life support manager
     */
    public static class LifeSupportControl {

        private LifeSupportUnit[] units;
        private int unitCount;
        private int capacity;

        public LifeSupportControl(int capacity) {
            this.capacity = capacity;
            this.units = new LifeSupportUnit[capacity];
            this.unitCount = 0;
        }

        public void addUnit(LifeSupportUnit unit) {
            if (unitCount >= capacity) {
                System.out.println("  ERROR: System bei capacity.");
                return;
            }
            units[unitCount] = unit;
            unitCount++;
            System.out.println("  + Added: " + unit.getUnitID());
        }

        public void statusCheckAll() {
            System.out.println("\nLIFE SUPPORT STATUS:");
            System.out.println("================================================");
            for (int i = 0; i < unitCount; i++) {
                System.out.println("\n" + units[i].getUnitID() + ":");
                units[i].displayStatus();
            }
        }

        public void emergencyProtocolAll() {
            System.out.println("\nEMERGENCY PROTOCOL ACTIVATION:");
            System.out.println("================================================");
            for (int i = 0; i < unitCount; i++) {
                units[i].performEmergencyProtocol();
                System.out.println();
            }
        }
    }


    // ============================================================================
    // PART 3: TESTS UND DEMONSTRATIONEN
    // ============================================================================

    public static void demonstrateMissionEquipment() {
        System.out.println("=================================================================");
        System.out.println("DEMONSTRATION 1: MISSION EQUIPMENT HIERARCHY");
        System.out.println("=================================================================\n");

        MissionControl missionControl = new MissionControl(6);

        System.out.println("Building fleet:");
        missionControl.addEquipment(new Rover("ROV-001", 100, "ACTIVE", "Rocky", 15, "GPS+IMU"));
        missionControl.addEquipment(new Drill("DRL-001", 80, "ACTIVE", 50, 7, 10));
        missionControl.addEquipment(new SolarPanel("SOL-001", 100, "ACTIVE", 25.0, 92.0, "South"));

        missionControl.displayFleetSummary();
        missionControl.statusReportAll();
        missionControl.maintenanceCheckAll();
    }

    public static void demonstrateLifeSupport() {
        System.out.println("\n\n=================================================================");
        System.out.println("DEMONSTRATION 2: LIFE SUPPORT SYSTEM HIERARCHY");
        System.out.println("=================================================================\n");

        LifeSupportControl lifeSupportControl = new LifeSupportControl(5);

        System.out.println("Building life support system:");
        lifeSupportControl.addUnit(new OxygenGenerator("LSU-O2-001", 95, "ACTIVE", 25.0, 99.8, 1000));
        lifeSupportControl.addUnit(new WaterRecycler("LSU-H2O-001", 90, "ACTIVE", 93.0, "GOOD", 98));
        lifeSupportControl.addUnit(new TemperatureRegulator("LSU-TEMP-001", 85, "ACTIVE", 21.0, 22.0, "AUTO"));

        lifeSupportControl.statusCheckAll();

        System.out.println("\n\nSimulating emergency scenario...");
        lifeSupportControl.emergencyProtocolAll();
    }

    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║   MARS MISSION OOP - COMPREHENSIVE REFERENCE IMPLEMENTATION   ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        demonstrateMissionEquipment();
        demonstrateLifeSupport();

        System.out.println("\n\n=================================================================");
        System.out.println("KEY OOP CONCEPTS DEMONSTRATED:");
        System.out.println("=================================================================");
        System.out.println("1. ENCAPSULATION: Private/protected Felds, public methods");
        System.out.println("2. INHERITANCE: extends keyword, super() chaining, IS-A relationships");
        System.out.println("3. POLYMORPHISM: Basisklasse arrays, runtime method dispatch");
        System.out.println("4. ABSTRACTION: Abstract classes und methods");
        System.out.println("5. EXTENSIBILITY: Easy zu add new equipment/component types");
        System.out.println("=================================================================\n");
    }
}
