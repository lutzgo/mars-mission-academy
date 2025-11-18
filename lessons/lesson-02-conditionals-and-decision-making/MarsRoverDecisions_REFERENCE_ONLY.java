/**
 * Mars-Rover-Entscheidungssystem - REFERENZIMPLEMENTIERUNG
 *
 * ⚠️ DIES IST EINE LEHR-REFERENZ - BEARBEITEN SIE DIESE DATEI NICHT
 *
 * Zweck: Dieses vollständige funktionierende Beispiel demonstriert alle
 * Bedingungslogik-Konzepte aus Lektion 2. Studieren Sie diesen Code, um zu verstehen,
 * wie Sie verwenden:
 * - Grundlegende if-Anweisungen für einzelne Bedingungen
 * - if-else-Anweisungen für binäre Entscheidungen
 * - else-if-Ketten für mehrere exklusive Pfade
 * - Verschachtelte Bedingungen für komplexe Entscheidungsbäume
 * - Alle Vergleichsoperatoren (==, !=, <, >, <=, >=)
 * - Boolesche Operatoren (&&, ||, !) für zusammengesetzte Bedingungen
 *
 * Missionskontext: Dieser Code simuliert das autonome Entscheidungssystem des
 * Mars-Rovers, das Sensordaten und Missionsparameter auswertet, um sichere
 * und angemessene operative Maßnahmen ohne Echtzeit-Menschenkontrolle zu bestimmen.
 *
 * Demonstrierte Lernziele:
 * 1. Grundlegende if-Anweisungen (Abschnitt 2)
 * 2. if-else binäre Entscheidungen (Abschnitt 3)
 * 3. else-if-Ketten mit korrekter Reihenfolge (Abschnitt 4)
 * 4. Verschachtelte Bedingungen für komplexe Logik (Abschnitt 5)
 * 5. Alle Vergleichsoperatoren im Kontext
 * 6. Boolesche Operatoren: && (UND), || (ODER), ! (NICHT)
 * 7. Ordnungsgemäße Formatierung und Best Practices für Bedingungsanweisungen
 * 8. Reihenfolge der Bewertung in Entscheidungsbäumen
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverDecisions_REFERENCE_ONLY {

    public static void main(String[] args) {

        System.out.println("[SOL 55] AUTONOMES MARS-ROVER-ENTSCHEIDUNGSSYSTEM");
        System.out.println("==================================================");


        // ===================================================================
        // ABSCHNITT 1: SENSORDATEN UND MISSIONSPARAMETER
        // ===================================================================
        // Dies sind die gleichen Variablentypen, die Sie in Lektion 1 verwendet haben.
        // Jetzt werden wir sie verwenden, um Entscheidungen zu treffen, nicht nur sie anzuzeigen.

        // Umweltsensoren (aus Lektion 1)
        double temperature = -45.8;      // Celsius
        double pressure = 610.2;         // Pascal
        double radiation = 0.28;         // mSv/Tag

        // Stromversorgungssystem-Status
        int battery = 65;                // Prozentanteil (0-100)
        boolean isCharging = false;      // Status der Solarpanel-Aufladung

        // Navigationssensoren
        boolean obstacleLeft = false;
        boolean obstacleRight = true;
        boolean cliffAhead = false;
        boolean terrainStable = true;

        // Missionsparameter
        boolean hazardDetected = false;
        boolean sampleTargetNearby = true;

        System.out.println("Sensordaten geladen - Beginne Entscheidungsanalyse");
        System.out.println();


        // ===================================================================
        // ABSCHNITT 2: GRUNDLEGENDE IF-ANWEISUNGEN (Einzelne Bedingungen)
        // ===================================================================
        // Grundlegende if-Anweisungen prüfen eine einzelne Bedingung und führen Code nur
        // aus, wenn diese Bedingung wahr ist. Diese werden für einfache Schwellenwert-Prüfungen verwendet.
        //
        // LERNPUNKT: Beachten Sie, dass wir == für den Vergleich verwenden, NICHT = (das ist Zuweisung).
        // Dies ist einer der häufigsten Fehler, die Anfänger machen!

        System.out.println("--- SICHERHEITSPRÜFUNGEN (Grundlegende If-Anweisungen) ---");

        // Temperatur-Sicherheitsprüfung - unter Verwendung des < Operators
        if (temperature < -60) {  // Läuft nur, wenn Temperatur kleiner als -60 ist
            System.out.println("WARNUNG: Extrem kalte Bedingungen erkannt - Temperatur: " + temperature + " C");
            System.out.println("  → Risiko für Geräteschäden. Heizungen aktiviert.");
        }

        // Ungewöhnliche Hitze-Erkennung - unter Verwendung des > Operators
        if (temperature > 20) {  // Läuft nur, wenn Temperatur größer als 20 ist
            System.out.println("WARNUNG: Ungewöhnliche Hitze erkannt - Temperatur: " + temperature + " C");
        }

        // Kritische Batterie-Prüfung - unter Verwendung des < Operators
        if (battery < 10) {
            System.out.println("KRITISCH: Batterie kritisch niedrig - " + battery + "%");
            System.out.println("  → Tritt sofort in den sicheren Modus ein");
        }

        // Benachrichtigung über vollständige Aufladung - unter Verwendung von == für genaue Gleichheit
        // WICHTIG: == prüft auf Gleichheit, = würde den Wert zuweisen!
        if (battery == 100) {  // Läuft nur, wenn Batterie genau 100 ist
            System.out.println("STATUS: Batterie vollständig geladen - 100%");
        }

        // Strahlungs-Schwellenwert-Prüfung - unter Verwendung des >= Operators
        if (radiation >= 0.3) {  // Läuft, wenn Strahlung 0,3 ODER höher ist
            System.out.println("WARNUNG: Erhöhte Strahlungswerte - " + radiation + " mSv/Tag");
        }

        System.out.println();


        // ===================================================================
        // ABSCHNITT 3: IF-ELSE-ANWEISUNGEN (Binäre Entscheidungen)
        // ===================================================================
        // if-else bietet zwei exklusive Pfade: tue eine Sache ODER die andere.
        // Dies ist perfekt für binäre (ja/nein, an/aus) Entscheidungen.
        //
        // LERNPUNKT: Wir führen hier den && (UND) Operator ein.
        // BEIDE Bedingungen müssen wahr sein, damit die kombinierte Bedingung wahr ist.

        System.out.println("--- STROMVERWALTUNG (if-else mit &&) ---");

        // Stromsparmodus-Logik - unter Verwendung des && Operators
        // BEIDE Batterie < 20 UND !isCharging müssen wahr sein
        if (battery < 20 && !isCharging) {  // Hinweis: ! bedeutet NICHT (Negation)
            System.out.println("Entscheidungsprotokoll: Batterie unter 20% und wird nicht geladen");
            System.out.println("  → TRITT IN STROMSPARMODUS EIN");
        } else {
            System.out.println("Entscheidungsprotokoll: Stromsysteme normal - " + battery + "%");
            System.out.println("  → Normaler Betrieb läuft weiter");
        }

        // Genehmigung von Hochenergie-Experimenten
        // Benötigt SOWOHL ausreichende Batterie ALS AUCH sichere Temperatur
        if (battery > 80 && temperature > -30) {
            System.out.println("Entscheidungsprotokoll: Batterie und Temperatur optimal");
            System.out.println("  → HOCHENERGIE-EXPERIMENTE GENEHMIGT");
        } else {
            System.out.println("Entscheidungsprotokoll: Bedingungen für Hochenergie-Operationen nicht erfüllt");
            System.out.println("  → Experimente verschoben");
        }

        System.out.println();


        // ===================================================================
        // ABSCHNITT 4: ELSE-IF-KETTEN (Mehrere exklusive Pfade)
        // ===================================================================
        // else-if-Ketten ermöglichen die Überprüfung mehrerer Bedingungen der Reihe nach.
        // Die ERSTE Bedingung, die wahr ist, gewinnt - alle anderen werden übersprungen.
        //
        // LERNPUNKT: REIHENFOLGE IST WICHTIG! Setzen Sie die spezifischsten Bedingungen zuerst.
        // Einführung des || (ODER) Operators - jede wahr werdende Bedingung ist ausreichend.

        System.out.println("--- NAVIGATIONSSYSTEM (else-if mit ||) ---");

        // Hindernis-Erkennung - unter Verwendung des || Operators
        // Wenn ENTWEDER linker ODER rechter Sensor ein Hindernis erkennt, stoppe
        if (obstacleLeft || obstacleRight) {  // JEDER erkannte Sensor = stoppe
            System.out.println("Gefahrenerkennung: Hindernis erkannt");
            if (obstacleLeft && obstacleRight) {
                System.out.println("  → Hindernisse auf BEIDEN Seiten - VOLLSTÄNDIGER STOPP");
            } else if (obstacleLeft) {
                System.out.println("  → Hindernis auf LINKER Seite - Lenke nach rechts");
            } else {
                System.out.println("  → Hindernis auf RECHTER Seite - Lenke nach links");
            }
        } else if (cliffAhead) {  // Zweite Prüfung (kritischste zuerst behandelt)
            System.out.println("Gefahrenerkennung: Abgrund voraus erkannt");
            System.out.println("  → NOTFALLSTOPP - Rückwärts");
        } else if (!terrainStable) {  // Prüfe Terrain, wenn keine Hindernisse/Abgründe
            System.out.println("Terrain-Analyse: Instabiler Grund erkannt");
            System.out.println("  → Reduktion der Geschwindigkeit auf 25%");
        } else {  // Alle Prüfungen bestanden - sicher zum Fortfahren
            System.out.println("Navigation: Weg frei - Alle Sensoren nominal");
            System.out.println("  → Fahrt mit voller Geschwindigkeit");
        }

        // Temperatur-Klassifizierung unter Verwendung von else-if-Kette
        // Demonstriert Wichtigkeit der Reihenfolge (spezifischste zuerst)
        System.out.println();
        System.out.println("Temperatur-Klassifizierung:");
        if (temperature < -60) {
            System.out.println("  → EXTREM KALT (< -60 C)");
        } else if (temperature < -40) {
            System.out.println("  → Sehr Kalt (-60 bis -40 C)");
        } else if (temperature < -20) {
            System.out.println("  → Kalt (-40 bis -20 C) - Aktuell: " + temperature + " C");
        } else if (temperature < 0) {
            System.out.println("  → Moderat Kalt (-20 bis 0 C) - Aktuell: " + temperature + " C");
        } else {
            System.out.println("  → Über dem Gefrierpunkt (> 0 C)");
        }

        System.out.println();


        // ===================================================================
        // ABSCHNITT 5: VERSCHACHTELTE BEDINGUNGEN (Komplexe Entscheidungsbäume)
        // ===================================================================
        // Verschachtelte Bedingungen ermöglichen die Überprüfung mehrerer Bedingungsebenen.
        // Jede innere Bedingung wird nur überprüft, wenn die äußere Bedingung wahr ist.
        // Dies erzeugt eine Entscheidungsbaumstruktur.
        //
        // LERNPUNKT: Alle drei Operatoren (&&, ||, !) werden zusammen verwendet.
        // Prüfen Sie zuerst die kritischsten Bedingungen (Batterie) vor detaillierten Prüfungen.

        System.out.println("--- PROBENSAMMLUNGSPROTOKOLL (Verschachtelte Bedingungen) ---");
        System.out.println("Bewertet Bedingungen für geologische Probensammlung...");
        System.out.println();

        // ÄUSSERE BEDINGUNG: Prüfe Batterie zuerst (kritischste Ressource)
        if (battery > 50) {
            System.out.println("✓ Batterie-Prüfung: " + battery + "% - BESTANDEN (Ausreichend für Operationen)");

            // VERSCHACHTELTE BEDINGUNG: Prüfe Temperaturbereich (nur wenn Batterie OK)
            if (temperature > -40 && temperature < 10) {  // Muss im Bereich sein
                System.out.println("✓ Temperatur-Prüfung: " + temperature + " C - BESTANDEN (Im Betriebsbereich)");

                // TIEFER VERSCHACHTELT: Prüfe Terrain und Gefahren (nur wenn Temp OK)
                if (terrainStable && !hazardDetected) {  // Beide Bedingungen müssen wahr sein
                    System.out.println("✓ Terrain-Stabilität: STABIL - BESTANDEN");
                    System.out.println("✓ Gefahrenerkennung: Keine Gefahren erkannt - BESTANDEN");

                    // TIEFSTE VERSCHACHTELT: Prüfe, ob Probe in der Nähe ist
                    if (sampleTargetNearby) {
                        System.out.println("✓ Proben-Nähe: Ziel innerhalb von 5m - BESTANDEN");
                        System.out.println();
                        System.out.println("==================================================");
                        System.out.println("ENTSCHEIDUNG: ALLE BEDINGUNGEN ERFÜLLT");
                        System.out.println("==================================================");
                        System.out.println("→ Starte Probensammlungs-Sequenz");
                        System.out.println("→ Sammelarm wird ausgefahren");
                        System.out.println("→ Probe gesichert - Sammlung erfolgreich");
                    } else {
                        System.out.println("✗ Proben-Nähe: Ziel außerhalb des Bereichs - NICHT BESTANDEN");
                        System.out.println();
                        System.out.println("ENTSCHEIDUNG: Probenziel zu weit weg");
                        System.out.println("→ Navigation zum Probenort erforderlich");
                    }

                } else {
                    // Terrain oder Gefahren-Problem
                    if (!terrainStable) {
                        System.out.println("✗ Terrain-Stabilität: INSTABIL - NICHT BESTANDEN");
                    }
                    if (hazardDetected) {
                        System.out.println("✗ Gefahrenerkennung: Gefahr vorhanden - NICHT BESTANDEN");
                    }
                    System.out.println();
                    System.out.println("ENTSCHEIDUNG: Terrain unsicher für Probensammlung");
                    System.out.println("→ Sammlungsverfahren wird abgebrochen");
                }

            } else {
                // Temperatur außerhalb des Bereichs
                System.out.println("✗ Temperatur-Prüfung: " + temperature + " C - NICHT BESTANDEN");
                System.out.println("  (Betriebsbereich: -40 bis 10 C)");
                System.out.println();
                System.out.println("ENTSCHEIDUNG: Temperatur außerhalb des sicheren Betriebsbereichs");
                System.out.println("→ Probensammlung verschoben");
            }

        } else {
            // Batterie unzureichend
            System.out.println("✗ Batterie-Prüfung: " + battery + "% - NICHT BESTANDEN (Mindestens 50% erforderlich)");
            System.out.println();
            System.out.println("ENTSCHEIDUNG: Unzureichende Batterie für Probensammlung");
            System.out.println("→ Rückkehr zur Ladestation");
        }

        System.out.println();


        // ===================================================================
        // ABSCHNITT 6: KOMPLEXE BOOLESCHE AUSDRÜCKE (Alle Operatoren kombiniert)
        // ===================================================================
        // Echte Missionslogik erfordert oft die Kombination mehrerer Operatoren
        // mit Klammern, um die Evaluierungsreihenfolge zu steuern.

        System.out.println("--- MISSIONSBEREITSCHAFTS-BEWERTUNG (Komplexe Logik) ---");

        // Komplexe Bedingung unter Verwendung aller Operatoren und Klammern für Klarheit
        // Kann betrieben werden, wenn: (gute Batterie UND sichere Temp) ODER (wird geladen UND keine Notfall)
        if ((battery > 30 && temperature > -50) || (isCharging && !hazardDetected)) {
            System.out.println("Missions-Status: OPERATIV");
            System.out.println("  → Rover-Systeme bereit für Missionsaufgaben");
        } else {
            System.out.println("Missions-Status: STANDBY");
            System.out.println("  → Warten auf verbesserte Bedingungen");
        }

        // Notfall-Überschreibungslogik (zeigt Operator-Priorität)
        boolean emergencyMode = false;
        if (battery < 15 || radiation > 0.5 || temperature < -70) {
            emergencyMode = true;
            System.out.println("NOTFALL-PROTOKOLLE AKTIVIERT");
            System.out.println("  → Rückkehr zu sicherem Ort");
        }

        System.out.println();
        System.out.println("==================================================");
        System.out.println("[SOL 55] ENTSCHEIDUNGSANALYSE ABGESCHLOSSEN");
        System.out.println("==================================================");


        // ===================================================================
        // WICHTIGSTE ERKENNTNISSE FÜR STUDENTEN:
        // ===================================================================
        // 1. = vs == : Verwenden Sie = zum Zuweisen, == zum Vergleichen (kritisch!)
        // 2. Vergleichsoperatoren: ==, !=, <, >, <=, >= (alle oben demonstriert)
        // 3. && bedeutet BEIDE Bedingungen müssen wahr sein
        // 4. || bedeutet JEDE Bedingung kann wahr sein (eine oder mehr)
        // 5. ! kehrt wahr/falsch um (NICHT-Operator)
        // 6. Reihenfolge ist wichtig in else-if-Ketten (erste wahre Bedingung gewinnt)
        // 7. Verschachteln Sie Bedingungen, um komplexe Entscheidungsbäume zu erstellen
        // 8. Verwenden Sie Klammern in komplexen Ausdrücken für Klarheit
        // 9. Prüfen Sie zuerst kritische Bedingungen (Batterie vor Details)
        // 10. Verwenden Sie immer Klammern { } auch für einzelne Anweisungen (Best Practice)
    }
}
