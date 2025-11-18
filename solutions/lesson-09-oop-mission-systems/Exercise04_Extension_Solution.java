/**
 * Mars Mission Programming Academy
 * Lektion 9: Objektorientierte Programmierung (Aufbau von Missionsystemen)
 * Exercise 4 SOLUTION: Integration Challenge - Life Support System
 *
 * Mission Brief: Complete OOP System Design
 * Sol-Bereich: 405-410
 *
 * SOLUTION CHOICE: Life Support System
 * ====================================
 * This solution demonstrates a complete LifeSupportUnit hierarchy with
 * three specialized components managed by a polymorphic controller.
 *
 * DESIGN RATIONALE:
 * - Life support is critical for Mars missions (high stakes, clear purpose)
 * - Emergency protocols provide excellent polymorphism demonstration
 * - Each component has distinct specialized behavior
 * - System extensibility is clear (can add CO2Scrubber, HumidityControl, etc.)
 *
 * OOP PRINCIPLES APPLIED:
 * =======================
 * 1. ENCAPSULATION: All fields private/protected, controlled access via methods
 * 2. INHERITANCE: LifeSupportUnit base class, three specialized subclasses
 * 3. POLYMORPHISM: LifeSupportControl manages diverse components uniformly
 * 4. ABSTRACTION: performEmergencyProtocol() is abstract, forcing specialized responses
 */

public class Exercise04_Extension_Solution {

    /**
     * LifeSupportUnit - Abstract base class for all life support components
     *
     * COMMON FIELDS (all components need):
     * - unitID: Unique identifier
     * - powerLevel: Current power (0-100%)
     * - operationalStatus: AKTIV, STANDBY, MAINTENANCE, EMERGENCY
     * - alertLevel: 0=normal, 1=caution, 2=critical
     *
     * WHY ABSTRACT?
     * - Cannot instantiate generic "life support unit"
     * - Forces all subclasses to implement emergency protocol
     * - Provides polymorphic base type for controller
     */
    public static abstract class LifeSupportUnit {

        // PROTECTED - accessible by subclasses
        protected String unitID;
        protected int powerLevel;           // 0-100%
        protected String operationalStatus;
        protected int alertLevel;           // 0=normal, 1=caution, 2=critical

        /**
         * Constructor - Initialize common fields
         *
         * WHY VALIDATION? Prevents invalid states (negative power, null IDs)
         */
        public LifeSupportUnit(String id, int power, String status) {
            this.unitID = (id != null && !id.isEmpty()) ? id : "UNKNOWN";
            this.powerLevel = (power < 0) ? 0 : (power > 100) ? 100 : power;
            this.operationalStatus = (status != null) ? status : "UNKNOWN";
            this.alertLevel = 0;  // Start normal
        }

        /**
         * Display status - Concrete method (inherited by all)
         *
         * DESIGN DECISION: Base class shows common info, subclasses can override
         * to add specialized information via super.displayStatus() + specialized fields
         */
        public void displayStatus() {
            System.out.println("  Unit ID: " + unitID);
            System.out.println("  Power: " + powerLevel + "%");
            System.out.println("  Status: " + operationalStatus);
            String alert = (alertLevel == 0) ? "NORMAL" : (alertLevel == 1) ? "CAUTION" : "CRITICAL";
            System.out.println("  Alert Level: " + alert);
        }

        // Getters/Setters for controlled access (ENCAPSULATION)
        public int getPower() { return powerLevel; }
        public void setPower(int power) {
            this.powerLevel = (power < 0) ? 0 : (power > 100) ? 100 : power;
        }
        public String getUnitID() { return unitID; }
        public String getStatus() { return operationalStatus; }
        public int getAlertLevel() { return alertLevel; }

        /**
         * Abstract method - Each component has unique emergency response
         *
         * WHY ABSTRACT? Each life support component responds differently to emergencies:
         * - OxygenGenerator: Increase production
         * - WaterRecycler: Conservation mode
         * - TemperatureRegulator: Maintain stability
         *
         * Forces all subclasses to implement, ensuring polymorphic consistency
         */
        public abstract void performEmergencyProtocol();
    }


    /**
     * OxygenGenerator - Generates breathable oxygen
     *
     * SPECIALIZED FIELDS:
     * - productionRate: L/min output
     * - purityLevel: oxygen purity percentage
     * - tankCapacity: storage capacity in liters
     */
    public static class OxygenGenerator extends LifeSupportUnit {

        private double productionRate;  // L/min
        private double purityLevel;     // percentage
        private int tankCapacity;       // liters

        /**
         * Constructor with super() chaining
         *
         * PATTERN: Call super() FIRST to initialize base class fields,
         * then initialize subclass-specific fields
         */
        public OxygenGenerator(String id, int power, String status,
                             double rate, double purity, int capacity) {
            super(id, power, status);  // Initialize base class
            this.productionRate = rate;
            this.purityLevel = purity;
            this.tankCapacity = capacity;
        }

        /**
         * Specialized method - Generate oxygen
         */
        public void generateOxygen() {
            if (powerLevel < 20) {
                System.out.println("  ERROR: Insufficient power for oxygen generation.");
                return;
            }
            System.out.println("  Generating oxygen at " + productionRate + " L/min...");
            System.out.println("  Purity: " + purityLevel + "%");
            powerLevel -= 5;  // Consumes power
            System.out.println("  Power remaining: " + powerLevel + "%");
        }

        /**
         * Override displayStatus to add specialized information
         *
         * PATTERN: Call super.displayStatus() first (shows common fields),
         * then add specialized fields
         */
        @Override
        public void displayStatus() {
            super.displayStatus();  // Show common fields
            System.out.println("  Production Rate: " + productionRate + " L/min");
            System.out.println("  Purity Level: " + purityLevel + "%");
            System.out.println("  Tank Capacity: " + tankCapacity + " L");
        }

        /**
         * Implement abstract method - Oxygen emergency protocol
         *
         * DESIGN: In emergency, OxygenGenerator increases production to 150%
         */
        @Override
        public void performEmergencyProtocol() {
            System.out.println("EMERGENCY: OxygenGenerator " + unitID);
            System.out.println("  → Increasing production to 150%");
            System.out.println("  → Priority oxygen allocation activated");
            this.productionRate *= 1.5;
            this.alertLevel = 2;  // Critical
            this.operationalStatus = "EMERGENCY";
        }
    }


    /**
     * WaterRecycler - Recycles and purifies water
     */
    public static class WaterRecycler extends LifeSupportUnit {

        private double recoveryRate;      // percentage
        private String filterCondition;   // GOOD, FAIR, POOR
        private int waterQuality;         // 0-100

        public WaterRecycler(String id, int power, String status,
                           double recovery, String filter, int quality) {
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
            System.out.println("  Recycling water at " + recoveryRate + "% efficiency...");
            System.out.println("  Water quality: " + waterQuality + "/100");
            powerLevel -= 3;
            System.out.println("  Power remaining: " + powerLevel + "%");
        }

        public void replaceFilter() {
            System.out.println("  Replacing water filter...");
            this.filterCondition = "GOOD";
            System.out.println("  Filter condition: " + filterCondition);
        }

        @Override
        public void displayStatus() {
            super.displayStatus();
            System.out.println("  Recovery Rate: " + recoveryRate + "%");
            System.out.println("  Filter Condition: " + filterCondition);
            System.out.println("  Water Quality: " + waterQuality + "/100");
        }

        @Override
        public void performEmergencyProtocol() {
            System.out.println("EMERGENCY: WaterRecycler " + unitID);
            System.out.println("  → Entering conservation mode");
            System.out.println("  → Emergency filtration enabled");
            this.recoveryRate *= 0.7;  // Reduce rate to conserve power
            this.alertLevel = 2;
            this.operationalStatus = "EMERGENCY";
        }
    }


    /**
     * TemperatureRegulator - Maintains habitat temperature
     */
    public static class TemperatureRegulator extends LifeSupportUnit {

        private double currentTemp;       // Celsius
        private double targetTemp;        // Celsius
        private String adjustmentMode;    // AUTO, MANUAL

        public TemperatureRegulator(String id, int power, String status,
                                   double current, double target, String mode) {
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
                System.out.println("  New temperature: " + currentTemp + "°C | Power: " + powerLevel + "%");
            } else {
                System.out.println("  Temperature stable at " + currentTemp + "°C");
            }
        }

        public void setTargetTemp(double target) {
            System.out.println("  Setting target temperature: " + target + "°C");
            this.targetTemp = target;
        }

        @Override
        public void displayStatus() {
            super.displayStatus();
            System.out.println("  Current Temp: " + currentTemp + "°C");
            System.out.println("  Target Temp: " + targetTemp + "°C");
            System.out.println("  Adjustment Mode: " + adjustmentMode);
        }

        @Override
        public void performEmergencyProtocol() {
            System.out.println("EMERGENCY: TemperatureRegulator " + unitID);
            System.out.println("  → Maintaining stable temperature");
            System.out.println("  → Switching to backup power");
            this.adjustmentMode = "AUTO";  // Force auto mode
            this.alertLevel = 2;
            this.operationalStatus = "EMERGENCY";
        }
    }


    /**
     * LifeSupportControl - Polymorphic system controller
     *
     * KEY POLYMORPHISM CONCEPT:
     * - units[] array is type LifeSupportUnit[] (BASE CLASS)
     * - Can hold ANY subclass: OxygenGenerator, WaterRecycler, TemperatureRegulator
     * - Method calls dispatch to correct subclass at RUNTIME
     *
     * DESIGN BENEFITS:
     * - Controller doesn't need to know specific component types
     * - Easy to add new component types (CO2Scrubber, HumidityControl)
     * - Uniform interface for diverse components
     */
    public static class LifeSupportControl {

        private LifeSupportUnit[] units;  // POLYMORPHIC ARRAY!
        private int unitCount;
        private int capacity;

        public LifeSupportControl(int capacity) {
            this.capacity = capacity;
            this.units = new LifeSupportUnit[capacity];
            this.unitCount = 0;
        }

        /**
         * Add component - Polymorphic parameter
         *
         * POLYMORPHISM: Parameter type is LifeSupportUnit (base class),
         * but can accept ANY subclass!
         */
        public void addUnit(LifeSupportUnit unit) {
            if (unitCount >= capacity) {
                System.out.println("  ERROR: System at capacity.");
                return;
            }
            units[unitCount] = unit;  // Polymorphic assignment!
            unitCount++;
            System.out.println("  + Added: " + unit.getUnitID());
        }

        public void removeUnit(String unitID) {
            int index = -1;
            for (int i = 0; i < unitCount; i++) {
                if (units[i].getUnitID().equals(unitID)) {
                    index = i;
                    break;
                }
            }
            if (index == -1) {
                System.out.println("  ERROR: Unit not found.");
                return;
            }
            for (int i = index; i < unitCount - 1; i++) {
                units[i] = units[i + 1];
            }
            units[unitCount - 1] = null;
            unitCount--;
            System.out.println("  - Removed: " + unitID);
        }

        /**
         * Status check for all units - POLYMORPHIC METHOD
         *
         * RUNTIME DISPATCH: units[i].displayStatus() calls the OVERRIDDEN
         * method in the actual subclass (OxygenGenerator, WaterRecycler, etc.)
         */
        public void statusCheckAll() {
            System.out.println("\nLIFE SUPPORT STATUS:");
            System.out.println("================================================");
            for (int i = 0; i < unitCount; i++) {
                System.out.println("\n" + units[i].getUnitID() + ":");
                units[i].displayStatus();  // POLYMORPHIC CALL!
            }
        }

        /**
         * Emergency protocol for all units - ABSTRACT METHOD POLYMORPHISM
         *
         * RUNTIME DISPATCH: units[i].performEmergencyProtocol() calls the
         * IMPLEMENTED abstract method in each subclass
         */
        public void emergencyProtocolAll() {
            System.out.println("\nEMERGENCY PROTOCOL ACTIVATION:");
            System.out.println("================================================");
            for (int i = 0; i < unitCount; i++) {
                units[i].performEmergencyProtocol();  // POLYMORPHIC ABSTRACT METHOD!
                System.out.println();
            }
        }

        public void displaySystemSummary() {
            System.out.println("\nSystem: " + unitCount + "/" + capacity + " units");
            for (int i = 0; i < unitCount; i++) {
                System.out.println("  [" + (i+1) + "] " + units[i].getUnitID() +
                                 " (Power: " + units[i].getPower() + "%)");
            }
        }
    }


    // ============================================================================
    // TESTS UND DEMONSTRATIONEN
    // ============================================================================

    public static void main(String[] args) {
        System.out.println("[SOL 405] INTEGRATION CHALLENGE - Life Support System");
        System.out.println("================================================");
        System.out.println("System design: LifeSupportUnit base class");
        System.out.println("Subclasses: OxygenGenerator, WaterRecycler, TemperatureRegulator\n");

        // Create controller
        System.out.println("[SOL 406] SYSTEM INITIALIZATION:");
        LifeSupportControl controller = new LifeSupportControl(5);

        // Create components
        System.out.println("Creating life support components:");
        OxygenGenerator primaryO2 = new OxygenGenerator("LSU-O2-001", 95, "AKTIV", 25.0, 99.8, 1000);
        WaterRecycler aquaRestore = new WaterRecycler("LSU-H2O-001", 90, "AKTIV", 93.0, "GOOD", 98);
        TemperatureRegulator climateControl = new TemperatureRegulator("LSU-TEMP-001", 85, "AKTIV", 21.0, 22.0, "AUTO");

        // Add to controller - POLYMORPHIC CALLS!
        controller.addUnit(primaryO2);
        controller.addUnit(aquaRestore);
        controller.addUnit(climateControl);

        controller.displaySystemSummary();

        // Test status check - POLYMORPHIC DISPATCH
        System.out.println("\n[SOL 408] SYSTEM STATUS CHECK:");
        controller.statusCheckAll();

        // Test emergency protocol - ABSTRACT METHOD POLYMORPHISM
        System.out.println("\n\n[SOL 409] EMERGENCY PROTOCOL TEST:");
        System.out.println("Simulating pressure drop...");
        controller.emergencyProtocolAll();

        // Final status
        System.out.println("\n[SOL 410] MISSION STATUS: Life support system operational and extensible");
        System.out.println("================================================");

        // REFLECTION
        System.out.println("\n[SOL 410] REFLECTION:");
        System.out.println("================================================");
        System.out.println("Design Decisions:");
        System.out.println("  - LifeSupportUnit base class ensures all components share monitoring interface");
        System.out.println("  - Encapsulation protects critical life support parameters");
        System.out.println("  - Polymorphism allows SystemController to manage diverse components uniformly");
        System.out.println("  - Each subclass implements performEmergencyProtocol() differently");
        System.out.println("  - Easy to extend: future components (CO2Scrubber) fit seamlessly into hierarchy");
        System.out.println("\nWICHTIGE ERKENNTNISSE:");
        System.out.println("  1. Abstract base classes force subclass implementation of critical methods");
        System.out.println("  2. Polymorphic arrays enable uniform management of diverse types");
        System.out.println("  3. Encapsulation protects system integrity with validation");
        System.out.println("  4. Inheritance eliminates code duplication for common functionality");
        System.out.println("  5. OOP design makes systems extensible and maintainable");
        System.out.println("\nYOU HAVE MASTERED OBJECT-ORIENTED PROGRAMMING!");
        System.out.println("Ready for Lesson 10: Data Structures & Design Patterns!");
    }
}
