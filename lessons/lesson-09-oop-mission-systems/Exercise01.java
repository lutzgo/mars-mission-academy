/**
 * Mars Mission Programming Academy
 * Lektion 9: Objektorientierte Programmierung (Aufbau von Missionssystemen)
 * Übung 1: Rover-Sensormodul - Klassen & Kapselung
 *
 * Missionsbeschreibung: Entwurf einer Rover-Klasse mit intelligentem Zustandsmanagement
 * Sol-Bereich: 359-380 (22 Sols)
 * Gerüst-Level: 60% bereitgestellt
 *
 * LERNZIELE:
 * - Definition einer Klasse mit privaten Feldern, öffentlichen Methoden und Konstruktoren
 * - Verständnis des Unterschieds zwischen Klassen (Bauplänen) und Objekten (Instanzen)
 * - Implementierung der Kapselung mittels privater Felder und öffentlicher Getter/Setter
 * - Erstellung von Objekten mittels Konstruktoren und Aufruf von Methoden
 * - Anwendung von Validierung in Settern zum Schutz der Datenintegrität
 * - Verwendung der BlueJ-Objektbank für interaktive Objekterstellung und Tests
 *
 * MISSIONSKONTEXT:
 * Dein Mars-Rover benötigt einen Software-Bauplan, der seine Fähigkeiten und seinen Zustand definiert.
 * Die Rover-Klasse kapselt Sensordaten und bietet kontrollierten Zugriff über
 * öffentliche Methoden. Dies schützt die Datenintegrität und schafft eine klare Schnittstelle.
 *
 * SCHLÜSSELKONZEPTE:
 * - Klasse: Ein Bauplan, der Felder (Daten) und Methoden (Verhalten) definiert
 * - Objekt: Eine spezifische Instanz, die aus einer Klasse erstellt wurde
 * - Kapselung: Verbergen interner Details, nur Notwendiges wird offengelegt
 * - Konstruktor: Spezielle Methode zur Initialisierung von Objektfeldern
 * - this: Schlüsselwort, das sich auf die aktuelle Objektinstanz bezieht
 *
 * ERWARTETE AUSGABE:
 * [SOL 359] ROVER-SENSORMODUL - Klassen & Encapsulation
 * ================================================
 * Erstelle Rover Instanz: Spirit
 *
 * [SOL 361] Anfangsstatus:
 *   Rover ID: Spirit
 *   Energielevel: 100%
 *   Standort: Base Camp Alpha
 *   Betriebsstatus: ACTIVE
 *
 * [SOL 365] Führe aus move() Befehl...
 *   Bewege zu Exploration Zone Delta...
 *   Energieverbrauch: 15%
 *   Neues Energielevel: 85%
 *
 * [SOL 370] Führe aus recharge() Befehl...
 *   Solarpaneele ausgefahren...
 *   Energie wiederhergestellt: +20%
 *   Neues Energielevel: 100%
 *
 * [SOL 375] KAPSELUNGSTEST:
 *   - Private Felds können nicht zugegriffen werden directly (compiler error)
 *   - Must use getters/setters for kontrollierter Zugriff
 *   - Setters validate input (negative energy rejected)
 *
 * ================================================
 * [SOL 380] MISSIONSSTATUS: Rover-Klasse entworfen und getestet
 */

public class Exercise01 {

    /**
     * Rover-Klasse - Repräsentiert a Mars exploration Rover mit Sensordaten
     *
     * Diese Klasse demonstriert die grundlegenden OOP-Konzepte:
     * - Kapselung: Private Felds schützenDatenintegrität
     * - Konstruktor: Initialisiert Objektzustand
     * - Methoden: Provide kontrollierter Zugriff und Verhalten
     */
    public static class Rover {

        // ==================== FIELDS (Private for Encapsulation) ====================

        // TODO 1.1: Definiere private Felds for Rover properties
        // Diese Felder sind PRIVATE - sie können nicht zugegriffen werden direkt von außerhalb der Klasse
        // Dies schützt die Datenintegrität und erzwingt kontrollierten Zugriff über Methoden

        private String roverId;           // Eindeutiger Bezeichner für diesen Rover
        private int energyLevel;          // Aktuelles Energielevel (0-100%)
        private String location;          // Aktueller Standort Beschreibung
        private String operationalStatus; // Aktueller Betriebsstatus (ACTIVE, STANDBY, MAINTENANCE)


        // ==================== CONSTRUCTOR ====================

        /**
         * Constructor - Initialisiert a new Rover object
         *
         * TODO 1.2: Implementierung constructor zu initialize all Felds
         *
         * A constructor hat the same name as der Klasse und no return type.
         * It's called automatically when you create a new object mit 'new Rover(...)'.
         *
         * @param id     Unique Rover identifier
         * @param energy Initial energy level (0-100)
         * @param loc    Initial location
         * @param status Initial operational status
         */
        public Rover(String id, int energy, String loc, String status) {
            // Validate parameters before initializing
            if (id == null || id.isEmpty()) {
                System.out.println("ERROR: Rover ID kann nicht sein null oder empty. Using default.");
                this.roverId = "UNKNOWN";
            } else {
                this.roverId = id;
            }

            // Validate energy level (must sein 0-100)
            if (energy < 0) {
                System.out.println("ERROR: Energy kann nicht sein negative. Setting zu 0.");
                this.energyLevel = 0;
            } else if (energy > 100) {
                System.out.println("WARNING: Energy capped bei 100%.");
                this.energyLevel = 100;
            } else {
                this.energyLevel = energy;
            }

            // Validate location
            if (loc == null || loc.isEmpty()) {
                System.out.println("ERROR: Location kann nicht sein null. Using default.");
                this.location = "Unknown Location";
            } else {
                this.location = loc;
            }

            // Validate status
            if (status == null || status.isEmpty()) {
                System.out.println("ERROR: Status kann nicht sein null. Using default.");
                this.operationalStatus = "UNKNOWN";
            } else {
                this.operationalStatus = status;
            }

            // NOTE: 'this' keyword refers zu the current object Instanz
            // It's used zu distinguish between Feld names und parameter names
        }


        // ==================== GETTER METHODS ====================

        /**
         * TODO 1.3: Implementierung getter methods for all Felds
         *
         * Getters provide READ-ONLY access zu private Felds.
         * They follow the naming convention: get + FieldName (capitalized)
         */

        /**
         * Get the Rover's unique identifier
         * @return The Rover ID
         */
        public String getRoverId() {
            return roverId;
        }

        /**
         * Get the Rover's current energy level
         * @return Energy level (0-100%)
         */
        public int getEnergyLevel() {
            return energyLevel;
        }

        /**
         * Get the Rover's current location
         * @return Location Beschreibung
         */
        public String getLocation() {
            return location;
        }

        /**
         * Get the Rover's operational status
         * @return Operational status (ACTIVE, STANDBY, etc.)
         */
        public String getOperationalStatus() {
            return operationalStatus;
        }


        // ==================== SETTER METHODS ====================

        /**
         * TODO 1.4: Implementierung setter methods mit validation
         *
         * Setters provide CONTROLLED WRITE access zu private Felds.
         * They sollte validate inputs before modifying Felds.
         * Dies ist a key benefit of encapsulation!
         */

        /**
         * Set the Rover's energy level mit validation
         * @param energy Neues Energielevel (must sein 0-100)
         */
        public void setEnergyLevel(int energy) {
            if (energy < 0) {
                System.out.println("ERROR: Energy kann nicht sein negative. Rejected.");
                return; // Don't modify the Feld
            }
            if (energy > 100) {
                System.out.println("WARNING: Energy capped bei 100%.");
                this.energyLevel = 100;
            } else {
                this.energyLevel = energy;
            }
        }

        /**
         * Set the Rover's location mit validation
         * @param loc New location Beschreibung
         */
        public void setLocation(String loc) {
            if (loc == null || loc.isEmpty()) {
                System.out.println("ERROR: Location kann nicht sein null oder empty. Rejected.");
                return;
            }
            this.location = loc;
        }

        /**
         * Set the Rover's operational status mit validation
         * @param status New operational status
         */
        public void setOperationalStatus(String status) {
            if (status == null || status.isEmpty()) {
                System.out.println("ERROR: Status kann nicht sein null oder empty. Rejected.");
                return;
            }
            this.operationalStatus = status;
        }


        // ==================== BEHAVIOR METHODS ====================

        /**
         * TODO 1.5: Implementierung move() method that reduces energy
         *
         * Behavior methods define what the object kann DO.
         * Diese Methode moves the Rover zu a new location und consumes energy.
         *
         * @param destination Where the Rover sollte move to
         */
        public void move(String destination) {
            System.out.println("\n[SOL 365] Führe aus move() Befehl...");

            // Validate destination
            if (destination == null || destination.isEmpty()) {
                System.out.println("ERROR: Invalid destination. Move cancelled.");
                return;
            }

            // Check if Rover hat enough energy
            if (energyLevel < 15) {
                System.out.println("ERROR: Insufficient energy for movement. Current: " + energyLevel + "%");
                return;
            }

            // Execute move
            System.out.println("  Bewege zu " + destination + "...");
            this.location = destination;

            // Consume energy (15% per move)
            this.energyLevel -= 15;
            System.out.println("  Energieverbrauch: 15%");
            System.out.println("  Neues Energielevel: " + energyLevel + "%");
        }

        /**
         * TODO 1.6: Implementierung recharge() method that increases energy
         *
         * Diese Methode simulates solar panel recharging.
         * Energy ist capped bei 100%.
         *
         * @param amount Amount of energy zu restore
         */
        public void recharge(int amount) {
            System.out.println("\n[SOL 370] Führe aus recharge() Befehl...");

            // Validate amount
            if (amount <= 0) {
                System.out.println("ERROR: Recharge amount muss sein positive.");
                return;
            }

            // Deploy solar panels
            System.out.println("  Solarpaneele ausgefahren...");

            // Increase energy (but cap bei 100)
            int previousEnergy = energyLevel;
            energyLevel += amount;
            if (energyLevel > 100) {
                energyLevel = 100;
            }

            int actualRecharge = energyLevel - previousEnergy;
            System.out.println("  Energie wiederhergestellt: +" + actualRecharge + "%");
            System.out.println("  Neues Energielevel: " + energyLevel + "%");
        }

        /**
         * TODO 1.7: Implementierung displayStatus() method showing all Rover info
         *
         * Diese Methode bietet a formatted view of the Rover's current state.
         */
        public void displayStatus() {
            System.out.println("  Rover ID: " + roverId);
            System.out.println("  Energielevel: " + energyLevel + "%");
            System.out.println("  Standort: " + location);
            System.out.println("  Betriebsstatus: " + operationalStatus);
        }
    }


    // ==================== TESTS UND DEMONSTRATIONEN ====================

    /**
     * Testmethode demonstrating Rover-Klasse functionality
     */
    public static void testRoverBasics() {
        System.out.println("[SOL 359] ROVER-SENSORMODUL - Klassen & Encapsulation");
        System.out.println("================================================");

        // Erstellung a Rover object (instantiation)
        System.out.println("Erstelle Rover Instanz: Spirit\n");
        Rover spirit = new Rover("Spirit", 100, "Base Camp Alpha", "ACTIVE");

        // Display initial status using getter methods
        System.out.println("[SOL 361] Anfangsstatus:");
        spirit.displayStatus();

        // Test move() method
        spirit.move("Exploration Zone Delta");

        // Test recharge() method
        spirit.recharge(20);

        System.out.println("\n[SOL 375] Final Status:");
        spirit.displayStatus();
    }

    /**
     * Testmethode demonstrating encapsulation principles
     */
    public static void testEncapsulation() {
        System.out.println("\n\n[SOL 375] KAPSELUNGSTEST:");
        System.out.println("================================================");

        Rover testRover = new Rover("Test-Rover", 50, "Test Site", "ACTIVE");

        System.out.println("  - Private Felds können nicht zugegriffen werden directly (compiler error)");
        System.out.println("    Try: testRover.energyLevel = 200; // COMPILER ERROR!");
        System.out.println("  - Must use getters/setters for kontrollierter Zugriff");

        // Test getter
        System.out.println("    Current energy: " + testRover.getEnergyLevel() + "%");

        // Test setter mit valid value
        System.out.println("\n  - Testing setter mit valid value (75):");
        testRover.setEnergyLevel(75);
        System.out.println("    New energy: " + testRover.getEnergyLevel() + "%");

        // Test setter mit invalid value (should reject)
        System.out.println("\n  - Testing setter mit invalid value (-50):");
        testRover.setEnergyLevel(-50);
        System.out.println("    Energy unchanged: " + testRover.getEnergyLevel() + "%");

        System.out.println("\n  ✓ Encapsulation schützt die Datenintegrität!");
    }

    /**
     * Testmethode for edge cases
     */
    public static void testEdgeCases() {
        System.out.println("\n\n[SOL 378] EDGE CASE TESTING:");
        System.out.println("================================================");

        // Test 1: Zero energy Rover
        System.out.println("Test 1: Erstelle Rover mit zero energy");
        Rover lowEnergyRover = new Rover("LowPower", 0, "Remote Site", "STANDBY");
        lowEnergyRover.displayStatus();
        System.out.println("Attempting zu move mit zero energy:");
        lowEnergyRover.move("Nearby Location");

        // Test 2: Over-cap energy
        System.out.println("\nTest 2: Setting energy over 100%");
        Rover chargedRover = new Rover("Charged", 50, "Base", "ACTIVE");
        chargedRover.setEnergyLevel(150); // Should cap bei 100
        System.out.println("Energy after setting zu 150: " + chargedRover.getEnergyLevel() + "%");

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
     * 1. Kompiliere diese Klasse (Klicke "Compile" button)
     * 2. Rechtsklick auf Exercise01 class
     * 3. Wähle "new Rover(...)" zu create an Instanz
     * 4. Enter parameters in dialog:
     *    - RoverId: "Spirit"
     *    - energy: 100
     *    - loc: "Base Camp"
     *    - status: "ACTIVE"
     * 5. Object appears auf bench mit Instanz name (e.g., "rover1")
     * 6. Rechtsklick the object auf bench
     * 7. Rufe auf methods:
     *    - displayStatus()
     *    - move("Exploration Zone")
     *    - recharge(20)
     *    - getEnergyLevel()
     * 8. Rechtsklick object → "Inspect" zu view Feld values
     * 9. Beobachte state changes after each method invocation
     *
     * EXPERIMENT:
     * - Erstellung multiple Rover objects mit different states
     * - Versuche zu access private Felds directly (you can't!)
     * - Test validation by passing invalid values zu setters
     * - Beobachte how encapsulation schützt die Datenintegrität
     */

    /**
     * Hauptmethode - Führe alle Tests aus
     */
    public static void main(String[] args) {
        // Test 1: Basic Rover functionality
        testRoverBasics();

        // Test 2: Encapsulation principles
        testEncapsulation();

        // Test 3: Edge cases
        testEdgeCases();

        // Final mission status
        System.out.println("\n\n================================================");
        System.out.println("[SOL 380] MISSIONSSTATUS: Rover-Klasse entworfen und getestet");
        System.out.println("================================================");
        System.out.println("\nKEY LEARNINGS:");
        System.out.println("  1. Klassen sind blueprints; objects sind Instanzs");
        System.out.println("  2. Private Felds schützenDatenintegrität");
        System.out.println("  3. Public methods provide kontrollierter Zugriff");
        System.out.println("  4. Constructors initialize Objektzustand");
        System.out.println("  5. Validation in setters prevents invalid states");
        System.out.println("  6. 'this' keyword refers zu current object");
        System.out.println("\nREADY FOR EXERCISE 2: Inheritance und class hierarchies!");
    }
}
