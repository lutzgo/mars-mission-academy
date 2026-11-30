/**
 * Mars Mission Programming Academy
 * Lektion 9: Objektorientierte Programmierung (Aufbau von Missionsystemen)
 * Exercise 1: Rover Sensor Module - Classes & Encapsulation
 *
 * Mission Brief: Designing a Rover Class with Intelligent State Management
 * Sol-Bereich: 359-380 (22 Sols)
 * Gerüstbau-Ebene: 60% provided
 *
 * LERNZIELE:
 * - Definiere eine Klasse mit privaten Feldern, öffentlichen Methoden und Konstruktoren
 * - Verstehe den Unterschied zwischen Klassen (Pläne) und Objekten (Instanzen)
 * - Implementiere Kapselung mit privaten Feldern und öffentlichen Gettern/Settern
 * - Erstelle Objekte mit Konstruktoren und rufe Methoden auf
 * - Wende Validierung in Settern an, um Datenintegrität zu schützen
 * - Verwende BlueJ-Objektbank für interaktive Objekterstellung und Tests
 *
 * MISSIONSHINTERGRUND:
 * Ihr Marsrover benötigt einen Softwareplan, der seine Funktionen und seinen Zustand definiert.
 * Die Rover-Klasse kapselt Sensordaten ein und bietet kontrollierten Zugriff durch
 * öffentliche Methoden. Dies schützt Datenintegrität und schafft eine saubere Schnittstelle.
 *
 * WICHTIGE KONZEPTE:
 * - Klasse: Ein Plan, der Felder (Daten) und Methoden (Verhalten) definiert
 * - Objekt: Eine spezifische Instanz, die aus einer Klasse erstellt wird
 * - Kapselung: Verstecke interne Details, stelle nur das Notwendige zur Verfügung
 * - Konstruktor: Spezielle Methode zur Initialisierung von Objektfeldern
 * - this: Schlüsselwort, das auf die aktuelle Objektinstanz verweist
 *
 * EXPECTED OUTPUT:
 * [SOL 359] ROVER-SENSORMODUL - Klassen ROVER SENSOR MODULE - Classes & Encapsulation Kapselung
 * ================================================
 * Erstelle Rover-Instanz: Spirit
 *
 * [SOL 361] Anfangsstatus:
 *   Rover ID: Spirit
 *   Energy Level: 100%
 *   Location: Basislager Alpha
 *   Operational Status: AKTIV
 *
 * [SOL 365] Executing move() command...
 *   Bewege zu Exploration Zone Delta...
 *   Energieverbrauch: 15%
 *   Neuer Energielevel: 85%
 *
 * [SOL 370] Executing recharge() command...
 *   Solarplatten bereitgestellt...
 *   Energie wiederhergestellt: +20%
 *   Neuer Energielevel: 100%
 *
 * [SOL 375] KAPSELUNGS-TEST:
 *   - Private Felder können nicht direkt aufgerufen werden (Compilerfehler)
 *   - Muss Getter/Setter für kontrollierten Zugriff verwenden
 *   - Setter validieren Eingabe (negative Energie wird abgelehnt)
 *
 * ================================================
 * [SOL 380] MISSIONSSTATUS: Rover-Klasse entworfen und getestet
 */

public class Exercise01_Solution {

    /**
     * Rover-Klasse - Repräsentiert einen Mars-Explorationsrover mit Sensordaten
     *
     * Diese Klasse demonstriert grundlegende OOP-Konzepte:
     * - Kapselung: Privat Felder schützen Datenintegrität
     * - Konstruktor: Initialisiert Objektzustand
     * - Methoden: Bieten kontrollierten Zugriff und Verhalten
     */
    public static class Rover {

        // ==================== FELDER (Privat für Kapselung) ====================

        // TODO 1.1: Define private fields for rover properties
        // Diese Felder sind PRIVAT - sie können nicht direkt von außerhalb der Klasse zugegriffen werden
        // Dies schützt Datenintegrität und erzwingt kontrollierten Zugriff durch Methoden

        private String roverId;           // Eindeutige Kennung für diesen Rover
        private int energyLevel;          // Aktueller Energielevel (0-100%)
        private String location;          // Aktuelle Standortbeschreibung
        private String operationalStatus; // Aktueller Betriebsstatus (AKTIV, STANDBY, WARTUNG)


        // ==================== CONSTRUCTOR ====================

        /**
         * Konstruktor - Initialisiert ein neues Rover-Objekt
         *
         * TODO 1.2: Implement constructor to initialize all fields
         *
         * Ein Konstruktor hat denselben Namen wie die Klasse und keinen Rückgabtyp.
         * Er wird automatisch aufgerufen, wenn Sie ein neues Objekt mit 'new Rover(...)' erstellen.
         *
         * @param id     Eindeutige Rover-Kennung
         * @param energy Initiale Energielevel (0-100)
         * @param loc    Initiale Position
         * @param status Initiale Betriebsstatus
         */
        public Rover(String id, int energy, String loc, String status) {
            // Validiere Parameter vor der Initialisierung
            if (id == null || id.isEmpty()) {
                System.out.println("FEHLER: Rover-ID kann nicht null oder leer sein. Verwende Standard.");
                this.roverId = "UNKNOWN";
            } else {
                this.roverId = id;
            }

            // Validate energy level (must be 0-100)
            if (energy < 0) {
                System.out.println("FEHLER: Energie kann nicht negativ sein. Setze auf 0.");
                this.energyLevel = 0;
            } else if (energy > 100) {
                System.out.println("WARNUNG: Energie auf 100% begrenzt.");
                this.energyLevel = 100;
            } else {
                this.energyLevel = energy;
            }

            // Validate location
            if (loc == null || loc.isEmpty()) {
                System.out.println("FEHLER: Position kann nicht null sein. Verwende Standard.");
                this.location = "Unbekannte Position";
            } else {
                this.location = loc;
            }

            // Validate status
            if (status == null || status.isEmpty()) {
                System.out.println("FEHLER: Status kann nicht null sein. Verwende Standard.");
                this.operationalStatus = "UNKNOWN";
            } else {
                this.operationalStatus = status;
            }

            // NOTE: 'this'-Schlüsselwort bezieht sich auf die aktuelle Objektinstanz
            // Es wird verwendet, um zwischen Feldnamen und Parameternamen zu unterscheiden
        }


        // ==================== GETTER-METHODEN ====================

        /**
         * TODO 1.3: Implement getter methods for all fields
         *
         * Getter bieten SCHREIBGESCHÜTZT Zugriff auf private Felder.
         * They follow the naming convention: get + FieldName (capitalized)
         */

        /**
         * Rufe die eindeutige Kennung des Rovers auf
         * @return The rover ID
         */
        public String getRoverId() {
            return roverId;
        }

        /**
         * Rufe den aktuellen Energielevel des Rovers auf
         * @return Energielevel (0-100%)
         */
        public int getEnergyLevel() {
            return energyLevel;
        }

        /**
         * Rufe die aktuelle Position des Rovers auf
         * @return Standortbeschreibung
         */
        public String getLocation() {
            return location;
        }

        /**
         * Rufe den Betriebsstatus des Rovers auf
         * @return Betriebsstatus (AKTIV, STANDBY, usw.)
         */
        public String getOperationalStatus() {
            return operationalStatus;
        }


        // ==================== SETTER-METHODEN ====================

        /**
         * TODO 1.4: Implement setter methods with validation
         *
         * Setter bieten KONTROLLIERTEN SCHREIBZUGRIFF auf private Felder.
         * Sie sollten Eingaben validieren, bevor Sie Felder ändern.
         * Dies ist ein wichtiger Vorteil der Kapselung!
         */

        /**
         * Setze den Energielevel des Rovers mit Validierung
         * @param energy Neuer Energielevel (muss 0-100 sein)
         */
        public void setEnergyLevel(int energy) {
            if (energy < 0) {
                System.out.println("FEHLER: Energie kann nicht negativ sein. Abgelehnt.");
                return; // Ändera nicht das Feld
            }
            if (energy > 100) {
                System.out.println("WARNUNG: Energie auf 100% begrenzt.");
                this.energyLevel = 100;
            } else {
                this.energyLevel = energy;
            }
        }

        /**
         * Setze die Position des Rovers mit Validierung
         * @param loc Neue Standortbeschreibung
         */
        public void setLocation(String loc) {
            if (loc == null || loc.isEmpty()) {
                System.out.println("FEHLER: Position kann nicht null oder leer sein. Abgelehnt.");
                return;
            }
            this.location = loc;
        }

        /**
         * Setze den Betriebsstatus des Rovers mit Validierung
         * @param status Neuer Betriebsstatus
         */
        public void setOperationalStatus(String status) {
            if (status == null || status.isEmpty()) {
                System.out.println("FEHLER: Status kann nicht null oder leer sein. Abgelehnt.");
                return;
            }
            this.operationalStatus = status;
        }


        // ==================== VERHALTENSMETHODEN ====================

        /**
         * TODO 1.5: Implement move() method that reduces energy
         *
         * Verhaltensmethoden definieren, was das Objekt TUN kann.
         * Diese Methode bewegt den Rover zu einem neuen Ort und verbraucht Energie.
         *
         * @param destination Wohin sich der Rover bewegen sollte
         */
        public void move(String destination) {
            System.out.println("\n[SOL 365] Executing move() command...");

            // Validiere Ziel
            if (destination == null || destination.isEmpty()) {
                System.out.println("FEHLER: Ungültiges Ziel. Bewegung abgebrochen.");
                return;
            }

            // Prüfe, ob Rover genug Energie hat
            if (energyLevel < 15) {
                System.out.println("FEHLER: Unzureichende Energie für Bewegung. Aktuell: " + energyLevel + "%");
                return;
            }

            // Führe Bewegung aus
            System.out.println("  Bewege zu " + destination + "...");
            this.location = destination;

            // Consume energy (15% pro Bewegung)
            this.energyLevel -= 15;
            System.out.println("  Energieverbrauch: 15%");
            System.out.println("  Neuer Energielevel: " + energyLevel + "%");
        }

        /**
         * TODO 1.6: Implement recharge() method that increases energy
         *
         * Diese Methode simuliert Solarladung.
         * Energie ist auf 100% begrenzt.
         *
         * @param amount Menge der wiederherzustellenden Energie
         */
        public void recharge(int amount) {
            System.out.println("\n[SOL 370] Executing recharge() command...");

            // Validate amount
            if (amount <= 0) {
                System.out.println("FEHLER: Lademenge muss positiv sein.");
                return;
            }

            // Stelle Solarplatten bereit
            System.out.println("  Solarplatten bereitgestellt...");

            // Erhöhe Energie (aber begrenzt auf 100)
            int previousEnergy = energyLevel;
            energyLevel += amount;
            if (energyLevel > 100) {
                energyLevel = 100;
            }

            int actualRecharge = energyLevel - previousEnergy;
            System.out.println("  Energie wiederhergestellt: +" + actualRecharge + "%");
            System.out.println("  Neuer Energielevel: " + energyLevel + "%");
        }

        /**
         * TODO 1.7: Implement displayStatus() method showing all rover info
         *
         * Diese Methode bietet eine formatierte Ansicht des aktuellen Zustands des Rovers.
         */
        public void displayStatus() {
            System.out.println("  Rover ID: " + roverId);
            System.out.println("  Energy Level: " + energyLevel + "%");
            System.out.println("  Location: " + location);
            System.out.println("  Operational Status: " + operationalStatus);
        }
    }


    // ==================== TESTS UND DEMONSTRATIONEN ====================

    /**
     * Testmethode, die Rover-Klassenfunktionalität demonstriert
     */
    public static void testRoverBasics() {
        System.out.println("[SOL 359] ROVER-SENSORMODUL - Klassen ROVER SENSOR MODULE - Classes & Encapsulation Kapselung");
        System.out.println("================================================");

        // Create a Rover object (instantiation)
        System.out.println("Erstelle Rover-Instanz: Spirit\n");
        Rover spirit = new Rover("Spirit", 100, "Basislager Alpha", "AKTIV");

        // Zeige Anfangsstatus mit Getter-Methoden
        System.out.println("[SOL 361] Anfangsstatus:");
        spirit.displayStatus();

        // Teste move() Methode
        spirit.move("Exploration Zone Delta");

        // Teste recharge() Methode
        spirit.recharge(20);

        System.out.println("\n[SOL 375] Endstatus:");
        spirit.displayStatus();
    }

    /**
     * Testmethode, die Kapselungsprinzipien demonstriert
     */
    public static void testEncapsulation() {
        System.out.println("\n\n[SOL 375] KAPSELUNGS-TEST:");
        System.out.println("================================================");

        Rover testRover = new Rover("Test-Rover", 50, "Test Site", "AKTIV");

        System.out.println("  - Private Felder können nicht direkt aufgerufen werden (Compilerfehler)");
        System.out.println("    Versuch: testRover.energyLevel = 200; // COMPILERFEHLER!");
        System.out.println("  - Muss Getter/Setter für kontrollierten Zugriff verwenden");

        // Test getter
        System.out.println("    Aktuelle Energie: " + testRover.getEnergyLevel() + "%");

        // Test setter with valid value
        System.out.println("\n  - Teste Setter mit gültigem Wert (75):");
        testRover.setEnergyLevel(75);
        System.out.println("    Neue Energie: " + testRover.getEnergyLevel() + "%");

        // Test setter with invalid value (should reject)
        System.out.println("\n  - Teste Setter mit ungültigem Wert (-50):");
        testRover.setEnergyLevel(-50);
        System.out.println("    Energie unverändert: " + testRover.getEnergyLevel() + "%");

        System.out.println("\n  ✓ Kapselung schützt Datenintegrität!");
    }

    /**
     * Testmethode für Grenzfälle
     */
    public static void testEdgeCases() {
        System.out.println("\n\n[SOL 378] GRENZFALL-TESTS:");
        System.out.println("================================================");

        // Test 1: Null-Energie-Rover
        System.out.println("Test 1: Erstelle Rover mit Null-Energie");
        Rover lowEnergyRover = new Rover("LowPower", 0, "Fernstandort", "STANDBY");
        lowEnergyRover.displayStatus();
        System.out.println("Versuche, mit Null-Energie zu bewegen:");
        lowEnergyRover.move("Naher Ort");

        // Test 2: Über-Energie
        System.out.println("\nTest 2: Setze Energie über 100%");
        Rover chargedRover = new Rover("Charged", 50, "Base", "AKTIV");
        chargedRover.setEnergyLevel(150); // Should cap at 100
        System.out.println("Energie nach Setzen auf 150: " + chargedRover.getEnergyLevel() + "%");

        // Test 3: Ungültige Position
        System.out.println("\nTest 3: Setze Null-Position");
        chargedRover.setLocation(null); // Should reject
        System.out.println("Position unverändert: " + chargedRover.getLocation());

        System.out.println("\n  ✓ Alle Grenzfälle korrekt verarbeitet!");
    }

    /**
     * TODO 1.8: BlueJ Object Bench Test-Anleitung
     *
     * BLUEJI OBJEKTBANK-ARBEITSABLAUF:
     * =============================
     * 1. Kompiliere diese Klasse (Klicke auf "Kompilieren"-Schaltfläche)
     * 2. Rechtsklick auf Exercise01-Klasse
     * 3. Wähle "new Rover(...)" aus, um eine Instanz zu erstellen
     * 4. Gebe Parameter in Dialog ein:
     *    - roverId: "Spirit"
     *    - energy: 100
     *    - loc: "Basislager"
     *    - status: "AKTIV"
     * 5. Objekt wird auf Bank mit Instanznamen angezeigt (z.B. "rover1")
     * 6. Rechtsklick auf das Objekt auf der Bank
     * 7. Rufe Methoden auf:
     *    - displayStatus()
     *    - move("Exploration Zone")
     *    - recharge(20)
     *    - getEnergyLevel()
     * 8. Rechtsklick auf Objekt → "Inspizieren" zum Anzeigen von Feldwerten
     * 9. Beobachte Zustandsänderungen nach jeder Methodenaufrufen
     *
     * EXPERIMENT:
     * - Erstelle mehrere Rover-Objekte mit unterschiedlichen Zuständen
     * - Versuche, auf private Felder direkt zuzugreifen (das kannst du nicht!)
     * - Teste Validierung durch Übergabe ungültiger Werte an Setter
     * - Beobachte, wie Kapselung Datenintegrität schützt
     */

    /**
     * Main-Methode - Führe alle Tests aus
     */
    public static void main(String[] args) {
        // Test 1: Grundlegende Rover-Funktionalität
        testRoverBasics();

        // Test 2: Kapselungsprinzipien
        testEncapsulation();

        // Test 3: Grenzfälle
        testEdgeCases();

        // Endgültiger Missionsstatus
        System.out.println("\n\n================================================");
        System.out.println("[SOL 380] MISSIONSSTATUS: Rover-Klasse entworfen und getestet");
        System.out.println("================================================");
        System.out.println("\nWICHTIGE ERKENNTNISSE:");
        System.out.println("  1. Klassen sind Pläne; Objekte sind Instanzen");
        System.out.println("  2. Private Felder schützen Datenintegrität");
        System.out.println("  3. Öffentliche Methoden bieten kontrollierten Zugriff");
        System.out.println("  4. Konstruktoren initialisieren Objektzustand");
        System.out.println("  5. Validierung in Setter verhindert ungültige Zustände");
        System.out.println("  6. 'this'-Schlüsselwort bezieht sich auf aktuelles Objekt");
        System.out.println("\nBEREIT FÜR ÜBUNG 2: Vererbung und Klassenhierarchien!");
    }
}
