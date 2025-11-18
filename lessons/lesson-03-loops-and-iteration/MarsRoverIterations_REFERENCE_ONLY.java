/**
 * Mars-Rover Iterationen - NUR REFERENZIMPLEMENTIERUNG
 *
 * ===================================================================
 * DIESE DATEI IST ZUM STUDIUM UND ALS REFERENZ - NICHT BEARBEITEN
 * ===================================================================
 *
 * Diese Referenzimplementierung demonstriert alle in Lektion 3
 * behandelten Schleifenkonzepte. Studiere diesen Code, um arbeitende
 * Beispiele zu sehen für:
 *
 * 1. while-Schleifen (Abstiegszähler-Sequenzen)
 * 2. for-Schleifen (bekannte Iterationszahlen)
 * 3. do-while-Schleifen (nur Syntax-Einführung)
 * 4. Verschachtelte Schleifen (mehrdimensionale Operationen)
 * 5. Integration mit Variablen (Lektion 1) und Bedingungen (Lektion 2)
 * 6. Akkumulatormuster für Datenaggregation
 *
 * Mission Context: Dieses Programm demonstriert verschiedene
 * wiederholte Operationen, die ein Mars-Rover durchführt:
 * Systeminitialisierung, Sensorüberwachung über mehrere Sols,
 * Datenmuster-Analyse und Raster-Scanning für geologische Vermessungen.
 *
 * Demonstrierte Lernziele:
 * - Schleife Initialisierung, Bedingung und Inkrementierung/Dekrementierung
 * - Auswahl geeigneter Schleifentypen für verschiedene Szenarien
 * - Vermeidung häufiger Fallstricke (Endlosschleifen, Off-by-One-Fehler,
 *   Scope-Probleme)
 * - Akkumulatormuster für laufende Summen und Durchschnitte
 * - Ausführungsreihenfolge verschachtelter Schleifen
 * - Integration von Schleifen mit Bedingungen und Variablen
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverIterations_REFERENCE_ONLY {

    public static void main(String[] args) {

        System.out.println("================================================");
        System.out.println("MARS-ROVER ITERATIONEN - REFERENZIMPLEMENTIERUNG");
        System.out.println("Demonstration von Schleifenkonzepten (Lektion 3)");
        System.out.println("================================================\n");

        // ===============================================================
        // ABSCHNITT 1: WHILE-SCHLEIFEN - System-Initialisierungs-Abstiegszähler
        // ===============================================================
        // Demonstriert: while-Schleife mit Abstiegszählermuster
        // Use Case: Wenn du bedingungsgesteuerte Iteration brauchst
        // Häufiger Fallstrick: Vergessen, die Schleifensteuer-Variable zu
        //                      ändern (countdown-- ist kritisch!)

        System.out.println("[SOL 90] ABSCHNITT 1: WHILE-SCHLEIFE DEMONSTRATION");
        System.out.println("================================================");
        System.out.println("[SOL 90] HAUPTSYSTEMABSTIEGSZÄHLER:\n");

        // Initialisiere Abstiegszähler-Variable - das MUSS vor der Schleife
        // geschehen
        int countdown = 10;

        // while-Schleife überprüft Bedingung VOR jeder Iteration
        // Schleife wiederholt sich, solange countdown > 0 wahr ist
        while (countdown > 0) {
            System.out.println("[SOL 90] T-minus " + countdown + " seconds...");

            // KRITISCH: Muss die Schleifensteuer-Variable ändern
            // Ohne diese Zeile würde die Schleife für immer laufen
            // (Endlosschleife!)
            countdown--;
        }

        System.out.println("[SOL 90] PRIMARY SYSTEMS INITIALIZATION COMPLETE\n");

        // Zweites while-Schleife Beispiel: Komponentenaktivierung
        System.out.println("[SOL 90] KOMPONENTENAKTIVIERUNGSSEQUENZ:\n");

        int componentNumber = 5;
        while (componentNumber > 0) {
            System.out.println("[SOL 90] Activating component " + componentNumber + "...");
            componentNumber--;
        }

        System.out.println("[SOL 90] ALL COMPONENTS ACTIVATED\n");
        System.out.println("================================================\n\n");

        // ===============================================================
        // ABSCHNITT 2: FOR-SCHLEIFEN - Mehrfach-Sol Sensordaten-Verarbeitung
        // ===============================================================
        // Demonstriert: for-Schleife mit Akkumulatormuster
        // Use Case: Wenn du die genaue Anzahl der Iterationen kennst
        // Häufiger Fallstrick: Off-by-One-Fehler (< vs <=)

        System.out.println("[SOL 92] ABSCHNITT 2: FOR-SCHLEIFE DEMONSTRATION");
        System.out.println("================================================");
        System.out.println("Processing temperature data from Sol 92 to Sol 101...\n");

        // Initialisiere Akkulatoren VOR der Schleife
        // Warum auf 0 initialisieren? So fangen wir mit leerer Ansammlung an
        double temperatureTotal = 0.0;
        int readingsCount = 0;

        // for-Schleife hat drei Teile:
        // 1. Initialisierung: int sol = 92 (Startwert)
        // 2. Bedingung: sol <= 101 (Fortsetzung, während wahr)
        // 3. Inkrementierung: sol++ (nach jeder Iteration)
        //
        // Hinweis: sol <= 101 schließt Sol 101 ein (10 Sols insgesamt)
        //          sol < 101 würde bei Sol 100 stoppen (nur 9 Sols) -
        //          Off-by-One-Fehler!
        for (int sol = 92; sol <= 101; sol++) {
            // Simuliere Temperaturablesung für diesen Sol
            double temperature = -45.0 + (sol % 5);

            // Zeige Pro-Iterations-Fortschritt
            System.out.println("[SOL " + sol + "] Processing reading " +
                             (readingsCount + 1) + ": " + temperature + " °C");

            // Aktualisiere Akkulatoren innerhalb der Schleife
            temperatureTotal += temperature;  // Dasselbe wie:
                                             // temperatureTotal =
                                             // temperatureTotal +
                                             // temperature
            readingsCount++;
        }

        // Berechne Statistiken, NACHDEM die Schleife abgeschlossen ist
        // Verwende Akkulatoren, um Durchschnitt zu berechnen
        double averageTemperature = temperatureTotal / readingsCount;

        System.out.println("\n================================================");
        System.out.println("[SOL 101] STATUS: Data processing complete");
        System.out.println("Total readings processed: " + readingsCount);
        System.out.println("Total accumulated temperature: " + temperatureTotal + " °C");
        System.out.println("Average temperature: " + averageTemperature + " °C");
        System.out.println("================================================\n\n");

        // ===============================================================
        // ABSCHNITT 3: DO-WHILE-SCHLEIFEN - Syntax-Einführung
        // ===============================================================
        // Demonstriert: do-while-Schleife Syntax
        // Use Case: Wenn Schleife mindestens einmal ausgeführt werden muss
        // Schlüsselunterschied: Überprüft Bedingung NACH jeder Iteration
        //
        // HINWEIS: Schüler sollten Syntax verstehen, werden aber nicht
        //          in Übungen implementieren. Nur zur Awareness eingefügt.

        System.out.println("[SOL 103] ABSCHNITT 3: DO-WHILE-SCHLEIFE (NUR SYNTAX)");
        System.out.println("================================================");
        System.out.println("Communication link retry sequence:\n");

        int attempt = 1;

        // do-while führt Körper zuerst aus, dann überprüft Bedingung
        // Garantiert mindestens eine Ausführung, auch wenn Bedingung falsch
        do {
            System.out.println("[SOL 103] Attempt " + attempt + " to establish communication link");
            attempt++;
        } while (attempt <= 3);

        System.out.println("[SOL 103] Communication link established");
        System.out.println("================================================\n\n");

        // ===============================================================
        // ABSCHNITT 4: FOR-SCHLEIFEN + BEDINGUNGEN - Datenmuster-Analyse
        // ===============================================================
        // Demonstriert: Integration von Schleifen (Lektion 3) mit Bedingungen
        // (Lektion 2)
        // Use Case: Analyse von Datenmustern mit mehreren Kategorien
        // Häufiger Fallstrick: Nicht alle Zähler vor der Schleife initialisieren

        System.out.println("[SOL 105] ABSCHNITT 4: FOR-SCHLEIFE + BEDINGTE LOGIK");
        System.out.println("================================================");
        System.out.println("Analyzing 20 Sols of sensor data (Sol 105-124)...\n");

        // Initialisiere Kategoriezähler - alle starten bei 0
        // Warum 0? Wir haben noch nichts gezählt!
        int extremeColdCount = 0;
        int lowBatteryCount = 0;
        int highRadiationCount = 0;
        int normalOpsCount = 0;

        // Verarbeite 20 Sols Daten
        for (int sol = 105; sol <= 124; sol++) {
            // Simuliere Sensorablesungen (verwende Formeln für Vielfalt)
            double temperature = -50.0 + ((sol % 10) - 5) * 3;
            int battery = 30 + (sol % 40);
            double radiation = 0.15 + (sol % 8) * 0.03;

            // Klassifiziere diesen Sol basierend auf Bedingungen
            // (integriert Lektion 2!)
            String status;
            if (temperature < -60) {
                extremeColdCount++;
                status = "EXTREME COLD EVENT";
            } else if (battery < 20) {
                lowBatteryCount++;
                status = "LOW BATTERY EVENT";
            } else if (radiation >= 0.3) {
                highRadiationCount++;
                status = "HIGH RADIATION EVENT";
            } else {
                normalOpsCount++;
                status = "NORMAL OPERATIONS";
            }

            // Zeige Pro-Sol-Klassifizierung
            System.out.println("[SOL " + sol + "] Temp: " + temperature + "°C | " +
                             "Battery: " + battery + "% | " +
                             "Radiation: " + radiation + " | " +
                             "Status: " + status);
        }

        // Berechne Prozentsätze (20 Sols insgesamt)
        // Verwende 20.0 (nicht 20) für double-Division, um Dezimalergebnisse zu
        // erhalten
        double extremeColdPercent = (extremeColdCount / 20.0) * 100;
        double lowBatteryPercent = (lowBatteryCount / 20.0) * 100;
        double highRadiationPercent = (highRadiationCount / 20.0) * 100;
        double normalOpsPercent = (normalOpsCount / 20.0) * 100;

        System.out.println("\n================================================");
        System.out.println("[SOL 124] PATTERN ANALYSIS SUMMARY:");
        System.out.println("Total Sols analyzed: 20");
        System.out.println("Extreme cold events: " + extremeColdCount + " (" + extremeColdPercent + "%)");
        System.out.println("Low battery events: " + lowBatteryCount + " (" + lowBatteryPercent + "%)");
        System.out.println("High radiation events: " + highRadiationCount + " (" + highRadiationPercent + "%)");
        System.out.println("Normal operations: " + normalOpsCount + " (" + normalOpsPercent + "%)");
        System.out.println("================================================\n\n");

        // ===============================================================
        // ABSCHNITT 5: VERSCHACHTELTE SCHLEIFEN - Grid-Scanning
        // ===============================================================
        // Demonstriert: Verschachtelte Schleife Struktur und Ausführungsreihenfolge
        // Use Case: Mehrdimensionale Operationen (Zeilen und Spalten)
        // Häufiger Fallstrick: Denselben Variablennamen für beide Schleifen
        // verwenden (Scope-Problem)
        // Schlüsselkonzept: Innere Schleife vollendet sich vollständig für jede
        // äußere Iterations-Iteration

        System.out.println("[SOL 126] ABSCHNITT 5: VERSCHACHTELTE SCHLEIFEN - GRID-SCANNING");
        System.out.println("================================================");
        System.out.println("Geological grid survey: 4 rows x 5 columns\n");

        int totalScans = 0;

        // Äußere Schleife: iteriert durch Zeilen
        // Verwende aussagekräftigen Namen 'row' (nicht 'i') zur Klarheit
        for (int row = 1; row <= 4; row++) {

            // Innere Schleife: iteriert durch Spalten
            // MUSS unterschiedlichen Variablennamen als äußere Schleife verwenden!
            // Verwende aussagekräftigen Namen 'col' (nicht 'j') zur Klarheit
            for (int col = 1; col <= 5; col++) {

                // Simuliere Geländeklassifizierung
                String terrainType;
                if ((row + col) % 3 == 0) {
                    terrainType = "Rocky";
                } else if ((row + col) % 3 == 1) {
                    terrainType = "Sandy";
                } else {
                    terrainType = "Mixed";
                }

                System.out.println("[SOL 126] Scanning position [" + row + "," + col + "]: " +
                                 terrainType + " terrain detected");

                totalScans++;
            }
        }

        // Wie oft wurde der innerste Code ausgeführt?
        // äußere Iterationen × innere Iterationen = 4 Zeilen × 5 Spalten =
        // 20 Scans insgesamt
        System.out.println("\n[SOL 126] Grid scan complete.");
        System.out.println("Total positions scanned: " + totalScans);
        System.out.println("Expected: 4 rows × 5 columns = 20 positions");
        System.out.println("================================================\n\n");

        // ===============================================================
        // ABSCHNITT 6: VERSCHACHTELTE SCHLEIFEN - Mehrfach-Tages
        // Mehrfach-Sensor-Sammlung
        // ===============================================================
        // Demonstriert: Verschachtelte Schleifen mit bedingter Logik
        // Use Case: Sammlung mehrerer Sensorablesungen pro Sol über mehrere Sols

        System.out.println("[SOL 127] ABSCHNITT 6: MEHRFACH-TAGES-DATENBESCHAFFUNG");
        System.out.println("================================================");
        System.out.println("Collecting 3 sensor readings per Sol for 4 Sols (Sol 127-130)...\n");

        int totalReadings = 0;
        int interestingFindings = 0;

        // Äußere Schleife: iteriere durch Sols
        for (int sol = 127; sol <= 130; sol++) {
            System.out.println("[SOL " + sol + "] Daily sensor collection:");

            // Innere Schleife: sammle Ablesungen von 3 Sensoren pro Sol
            for (int sensor = 1; sensor <= 3; sensor++) {

                // Simuliere Sensorablesung
                double reading = 25.0 + (sol * sensor % 15);

                // Wende bedingte Logik an, um interessante Befunde zu
                // identifizieren
                String classification;
                if (reading > 35.0) {
                    classification = "INTERESTING";
                    interestingFindings++;
                } else {
                    classification = "NORMAL";
                }

                System.out.println("  [SOL " + sol + "] Sensor " + sensor + ": " +
                                 reading + " (" + classification + ")");

                totalReadings++;
            }
            System.out.println();
        }

        // Berechne Zusammenfassungsstatistiken
        // Gesamtablesungen = 4 Sols × 3 Sensoren = 12 Ablesungen
        double interestingPercent = (interestingFindings / (double)totalReadings) * 100;

        System.out.println("================================================");
        System.out.println("[SOL 130] COLLECTION SUMMARY:");
        System.out.println("Total Sols monitored: 4");
        System.out.println("Total readings collected: " + totalReadings);
        System.out.println("Expected: 4 Sols × 3 sensors = 12 readings");
        System.out.println("Interesting findings: " + interestingFindings +
                         " (" + String.format("%.1f", interestingPercent) + "%)");
        System.out.println("================================================\n\n");

        // ===============================================================
        // MISSION ABGESCHLOSSEN
        // ===============================================================

        System.out.println("================================================");
        System.out.println("[SOL 130] REFERENZIMPLEMENTIERUNG ABGESCHLOSSEN");
        System.out.println("================================================");
        System.out.println("Du hast Demonstrationen gesehen von:");
        System.out.println("✓ while-Schleifen (Abstiegszähler-Sequenzen)");
        System.out.println("✓ for-Schleifen (bekannte Iterationszahlen)");
        System.out.println("✓ do-while-Schleifen (Syntax-Awareness)");
        System.out.println("✓ Verschachtelte Schleifen (mehrdimensionale Operationen)");
        System.out.println("✓ Akkulatoren (laufende Summen und Durchschnitte)");
        System.out.println("✓ Integration mit Bedingungen und Variablen");
        System.out.println("\nÜbe diese Konzepte jetzt in Übungen 01-04!");
        System.out.println("================================================");
    }
}

/*
 * SCHLÜSSELKONZEPTE DEMONSTRIERT:
 *
 * 1. WHILE-SCHLEIFEN
 *    - Verwende, wenn bedingungsgesteuerte Iteration nötig ist
 *    - Überprüfe Bedingung VOR jeder Iteration
 *    - Muss Steuer-Variable ändern, um Endlosschleifen zu vermeiden
 *
 * 2. FOR-SCHLEIFEN
 *    - Verwende, wenn du die genaue Anzahl der Iterationen kennst
 *    - Drei Teile: Initialisierung; Bedingung; Inkrementierung
 *    - Natürliche Wahl zum Durchzählen von Bereichen
 *
 * 3. DO-WHILE-SCHLEIFEN
 *    - Führe Körper zuerst aus, überprüfe dann Bedingung
 *    - Garantiert mindestens eine Ausführung
 *    - Weniger häufig als while/for, aber für spezifische Fälle nützlich
 *
 * 4. VERSCHACHTELTE SCHLEIFEN
 *    - Schleife innerhalb einer anderen Schleife
 *    - Innere Schleife vollendet sich vollständig für jede äußere
 *    Iterations-Iteration
 *    - Gesamtiterationen = äußere Anzahl × innere Anzahl
 *    - Verwende unterschiedliche Variablennamen für äußer und inner!
 *
 * 5. AKKUMULATORMUSTER
 *    - Initialisiere vor Schleife (normalerweise auf 0)
 *    - Aktualisiere innerhalb Schleife (addiere/zähle bei jeder Iteration)
 *    - Verwende nach Schleife (berechne Durchschnitte, zeige Summen an)
 *
 * 6. HÄUFIGE FALLSTRICKE ZUM VERMEIDEN
 *    - Endlosschleifen: Ändere immer die Schleifensteuer-Variable
 *    - Off-by-One-Fehler: Sei vorsichtig mit < vs <=
 *    - Scope-Probleme: Schleifen-Variablen existieren nur innerhalb der Schleife
 *    - Falsche Schleifenwahl: Verwende for, wenn Anzahl bekannt ist,
 *    sonst while
 *    - Schleifen-Variable falsch ändern: Lass for-Schleife Inkrementierung
 *    handhaben
 *    - Akkulatoren nicht zurücksetzen: Initialisiere vor jeder neuen Verwendung
 */
