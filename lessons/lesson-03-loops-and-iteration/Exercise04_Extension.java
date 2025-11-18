/**
 * Übung 4: Grid-Scan und Mehrfach-Sensor-Datenbeschaffung
 *
 * ERWEITERUNGSHERAUSFORDERUNG - OPTIONAL
 *
 * FORTSCHRITT: Schließe zuerst Übungen 01-03 ab. Dies ist eine OPTIONALE
 * Erweiterungsübung für Schüler, die eine zusätzliche Herausforderung
 * wünschen.
 *
 * Mission Context: Der Rover muss systematische geologische Vermessungen
 * durchführen, indem er Rasterflächen scannt und Mehrfach-Tage-,
 * Mehrfach-Sensor-Datensätze sammelt. Dies erfordert verschachtelte
 * Schleifen, um durch Zeilen und Spalten oder Tage und Sensoren zu
 * iterieren. Dies stellt die reale Komplexität in autonomen
 * Roveroperationen dar.
 *
 * INTEGRATIONSMERKMAL: Diese Übung verwendet ALLE Konzepte des
 * Lehrplans!
 * - Lektion 1: Variablen (Sensordaten, Zähler, Akkulatoren)
 * - Lektion 2: Bedingungen (Klassifizierung von Befunden)
 * - Lektion 3: Schleifen (verschachtelte Schleifen für
 * mehrdimensionale Operationen)
 *
 * Lernziele:
 * - Verschachtelte Schleife Struktur (Schleife innerhalb einer anderen
 * Schleife)
 * - Verschachtelte Schleife Ausführungsreihenfolge verstehen
 * - Mehrdimensionale Iterationsmuster
 * - Berechnung der Gesamtiterationen (äußer × inner)
 * - Integration aller bislang gelernten Programmierkonzepte
 *
 * Geschätzte Zeit: 30-45 Minuten
 *
 * ===================================================================
 * Verständnis der Ausführungsreihenfolge verschachtelter Schleifen
 * ===================================================================
 * Eine verschachtelte Schleife hat eine äußere Schleife und eine innere
 * Schleife.
 *
 * Schlüsselkonzept: Für JEDE Iteration der äußeren Schleife, vollendet
 * die innere Schleife ALLE ihre Iterationen.
 *
 * Beispiel:
 *   for (int row = 1; row <= 3; row++) {      // Äußer: 3 Iterationen
 *       for (int col = 1; col <= 4; col++) {  // Inner: 4 Iterationen
 *           // Dieser Code läuft 3 × 4 = 12 Mal insgesamt
 *       }
 *   }
 *
 * Gesamtiterationen = äußere Iterationen × innere Iterationen
 *
 * WICHTIG: Verwende unterschiedliche Variablennamen für äußere und innere
 * Schleifen!
 * - Gut: row und col, day und sensor, sol und reading
 * - Schlecht: i und i (Scope-Konflikt!), x und x
 * ===================================================================
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension {

    /**
     * Hauptmethode - Implementiere Grid-Scan und Mehrfach-Tages-Datenbeschaffung.
     *
     * @param args Befehlszeilenargumente (nicht verwendet)
     */
    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSIONSHEADER
        // ===================================================================
        // Dieser Abschnitt ist vorgegeben - zeigt Missionssinformationen

        System.out.println("[SOL 122] GEOLOGICAL SURVEY SYSTEM INITIATED");
        System.out.println("================================================");
        System.out.println("Mission: Systematic grid scanning and multi-day data collection");
        System.out.println();

        // ===================================================================
        // TEIL A: GRID-FLÄCHENSCAN
        // ===================================================================
        // Deine Aufgabe: Scanne eine 4×5 Rasterfläche (4 Zeilen, 5 Spalten pro
        // Zeile) mit verschachtelten Schleifen.

        System.out.println("[SOL 122] PART A: GRID AREA SCAN");
        System.out.println("------------------------------------------------");
        System.out.println("Scanning geological grid: 4 rows × 5 columns\n");

        // TODO: [Übung 4.1] Initialisiere einen Zähler für Gesamtscans
        // Deklariere int totalScans = 0
        // Dies verfolgt, wie viele Rasterpositionen wir scannen


        // TODO: [Übung 4.2] Implementiere die ÄUßERE Schleife für Zeilen
        // Diese Schleife sollte durch Zeilen 1 bis 4 iterieren
        // Verwende einen aussagekräftigen Variablennamen: 'row' (nicht 'i')
        //
        // for (int row = 1; row <= 4; row++) {


            // TODO: [Übung 4.3] Implementiere die INNERE Schleife für Spalten
            // Diese Schleife sollte durch Spalten 1 bis 5 iterieren
            // Verwende einen aussagekräftigen Variablennamen: 'col'
            // (nicht 'j')
            // WICHTIG: Muss unterschiedlich von der äußeren Schleife sein!
            //
            // for (int col = 1; col <= 5; col++) {


                // Simuliere Geländeerkennung für diese Rasterposition
                // (Diese Formel erzeugt unterschiedliche Geländetypen)

                // TODO: [Übung 4.4] Klassifiziere Gelände und zeige Scanmeldung
                // Verwende diese bedingte Logik:
                //
                // String terrainType;
                // if ((row + col) % 3 == 0) {
                //     terrainType = "Rocky";
                // } else if ((row + col) % 3 == 1) {
                //     terrainType = "Sandy";
                // } else {
                //     terrainType = "Mixed";
                // }
                //
                // Zeige dann:
                // "[SOL 122] Scanning position [" + row + "," + col + "]: " +
                // terrainType + " terrain detected"






                // TODO: [Übung 4.5] Inkrementiere den totalScans-Zähler
                // Jede gescannte Position erhöht die Anzahl


            // Ende der inneren Schleife (Spalten)

        // Ende der äußeren Schleife (Zeilen)

        // TODO: [Übung 4.6] Zeige Zusammenfassung des Grid-Scans
        // Nach Abschluss beider Schleifen anzeigen:
        // - Leerzeile
        // - "[SOL 122] Grid scan complete."
        // - "Total positions scanned: " + totalScans
        // - "Expected: 4 rows × 5 columns = 20 positions"
        // - Trennlinie (48 Bindestriche)
        //
        // Dies hilft zu überprüfen, ob deine verschachtelten Schleifen
        // richtig funktioniert haben!






        System.out.println();

        // ===================================================================
        // TEIL B: MEHRFACH-TAGES MEHRFACH-SENSOR-DATENBESCHAFFUNG
        // ===================================================================
        // Deine Aufgabe: Sammle 3 Sensorablesungen pro Sol für 7 Sols
        // (Sol 123-129) mit verschachtelten Schleifen und bedingter Logik.

        System.out.println("[SOL 123] PART B: MULTI-DAY DATA COLLECTION");
        System.out.println("------------------------------------------------");
        System.out.println("Collecting 3 sensor readings per Sol for 7 Sols (Sol 123-129)...\n");

        // TODO: [Übung 4.7] Initialisiere Zähler für Datenbeschaffung
        // Deklariere und initialisiere:
        // - int totalReadings = 0 (zähle alle Ablesungen)
        // - int interestingFindings = 0 (zähle Ablesungen über dem Schwellenwert)



        // TODO: [Übung 4.8] Implementiere die ÄUßERE Schleife für Sols
        // Diese Schleife sollte durch Sol 123 bis Sol 129 iterieren (7 Sols)
        // Verwende Variablennamen: 'sol'
        //
        // for (int sol = 123; sol <= 129; sol++) {


            // Zeige täglichen Header
            System.out.println("[SOL " + sol + "] Daily sensor collection:");

            // TODO: [Übung 4.9] Implementiere die INNERE Schleife für Sensoren
            // Diese Schleife sollte durch Sensoren 1 bis 3 iterieren
            // Verwende Variablennamen: 'sensor' (unterschiedlich von 'sol'!)
            //
            // for (int sensor = 1; sensor <= 3; sensor++) {


                // Simuliere eine Sensorablesung für diesen Sol und Sensor

                // TODO: [Übung 4.10] Generiere Sensorablesung
                // Deklariere: double reading = 25.0 + (sol * sensor % 15);
                // Diese Formel erzeugt unterschiedliche realistische Ablesungen


                // TODO: [Übung 4.11] Wende bedingte Logik an, um
                // Ablesung zu klassifizieren
                // Deklariere String classification
                //
                // if (reading > 35.0) {
                //     classification = "INTERESTING";
                //     // Inkrementiere auch interestingFindings hier
                // } else {
                //     classification = "NORMAL";
                // }






                // TODO: [Übung 4.12] Zeige Pro-Sensor-Meldung mit Einrückung an
                // Format: "  [SOL " + sol + "] Sensor " + sensor + ": " + reading +
                // " (" + classification + ")"
                // Beachte die zwei Leerzeichen am Anfang zur Einrückung


                // TODO: [Übung 4.13] Inkrementiere totalReadings-Zähler


            // Ende der inneren Schleife (Sensoren)

            // Füge Leerzeile nach jedem Sol's Ablesungen hinzu
            System.out.println();

        // Ende der äußeren Schleife (Sols)

        // ===================================================================
        // ABSCHNITT 4: UMFASSENDER MISSIONSBERICHT
        // ===================================================================
        // Zeige Gesamtstatistiken aus beiden Teilen

        System.out.println("================================================");
        System.out.println("[SOL 129] COMPREHENSIVE MISSION REPORT");
        System.out.println("================================================");
        System.out.println();

        // TODO: [Übung 4.14] Zeige TEIL A Statistiken an
        // Zeige:
        // "PART A - Grid Survey Results:"
        // "  Total positions scanned: " + totalScans
        // "  Grid dimensions: 4 rows × 5 columns"
        // Leerzeile




        // TODO: [Übung 4.15] Zeige TEIL B Statistiken und berechne Prozentsatz
        // Deklariere: double interestingPercent = (interestingFindings /
        // (double)totalReadings) * 100;
        //
        // Zeige:
        // "PART B - Multi-Day Collection Results:"
        // "  Total Sols monitored: 7"
        // "  Total readings collected: " + totalReadings
        // "  Expected: 7 Sols × 3 sensors = 21 readings"
        // "  Interesting findings: " + interestingFindings + " (" +
        // interestingPercent + "%)"
        // Leerzeile








        // TODO: [Übung 4.16] Generiere Missionsempfehlungen
        // Basierend auf den Daten Empfehlungen geben. Zum Beispiel:
        //
        // if (interestingPercent > 30.0) {
        //     System.out.println("RECOMMENDATION: High percentage of interesting findings");
        //     System.out.println("                Recommend extended monitoring in this area");
        // } else if (interestingPercent > 10.0) {
        //     System.out.println("RECOMMENDATION: Moderate interesting findings detected");
        //     System.out.println("                Continue standard monitoring protocols");
        // } else {
        //     System.out.println("RECOMMENDATION: Low interesting findings");
        //     System.out.println("                Area suitable for routine operations");
        // }








        // ===================================================================
        // ABSCHNITT 5: MISSIONSSTATUS
        // ===================================================================
        // Dieser Abschnitt ist vorgegeben - zeigt den Endstatus

        System.out.println();
        System.out.println("================================================");
        System.out.println("[SOL 129] MISSION STATUS: GEOLOGICAL SURVEY COMPLETE");
        System.out.println("All systems nominal. Rover ready for next mission phase.");
        System.out.println("================================================");
    }
}

/*
 * ERWARTETE AUSGABE (wenn alle TODOs abgeschlossen sind):
 * ================================================
 * [SOL 122] GEOLOGICAL SURVEY SYSTEM INITIATED
 * ================================================
 * Mission: Systematic grid scanning and multi-day data collection
 *
 * [SOL 122] PART A: GRID AREA SCAN
 * ------------------------------------------------
 * Scanning geological grid: 4 rows × 5 columns
 *
 * [SOL 122] Scanning position [1,1]: Sandy terrain detected
 * [SOL 122] Scanning position [1,2]: Rocky terrain detected
 * [SOL 122] Scanning position [1,3]: Mixed terrain detected
 * [SOL 122] Scanning position [1,4]: Sandy terrain detected
 * [SOL 122] Scanning position [1,5]: Rocky terrain detected
 * [SOL 122] Scanning position [2,1]: Rocky terrain detected
 * [SOL 122] Scanning position [2,2]: Mixed terrain detected
 * ... (continues for all 20 positions)
 * [SOL 122] Scanning position [4,5]: Mixed terrain detected
 *
 * [SOL 122] Grid scan complete.
 * Total positions scanned: 20
 * Expected: 4 rows × 5 columns = 20 positions
 * ------------------------------------------------
 *
 * [SOL 123] PART B: MULTI-DAY DATA COLLECTION
 * ------------------------------------------------
 * Collecting 3 sensor readings per Sol for 7 Sols (Sol 123-129)...
 *
 * [SOL 123] Daily sensor collection:
 *   [SOL 123] Sensor 1: 28.0 (NORMAL)
 *   [SOL 123] Sensor 2: 31.0 (NORMAL)
 *   [SOL 123] Sensor 3: 34.0 (NORMAL)
 *
 * [SOL 124] Daily sensor collection:
 *   [SOL 124] Sensor 1: 29.0 (NORMAL)
 *   [SOL 124] Sensor 2: 33.0 (NORMAL)
 *   [SOL 124] Sensor 3: 37.0 (INTERESTING)
 *
 * ... (continues for all 7 Sols)
 *
 * [SOL 129] Daily sensor collection:
 *   [SOL 129] Sensor 1: 34.0 (NORMAL)
 *   [SOL 129] Sensor 2: 38.0 (INTERESTING)
 *   [SOL 129] Sensor 3: 27.0 (NORMAL)
 *
 * ================================================
 * [SOL 129] COMPREHENSIVE MISSION REPORT
 * ================================================
 *
 * PART A - Grid Survey Results:
 *   Total positions scanned: 20
 *   Grid dimensions: 4 rows × 5 columns
 *
 * PART B - Multi-Day Collection Results:
 *   Total Sols monitored: 7
 *   Total readings collected: 21
 *   Expected: 7 Sols × 3 sensors = 21 readings
 *   Interesting findings: 8 (38.095238095238095%)
 *
 * RECOMMENDATION: High percentage of interesting findings
 *                 Recommend extended monitoring in this area
 *
 * ================================================
 * [SOL 129] MISSION STATUS: GEOLOGICAL SURVEY COMPLETE
 * All systems nominal. Rover ready for next mission phase.
 * ================================================
 *
 *
 * REFLEXIONSFRAGEN:
 * =====================
 * Überlege dir nach dieser Übung folgende Fragen:
 *
 * 1. Verfolge die Ausführung: Wenn die äußere Schleife bei row=2 ist,
 *    welche Werte nimmt die innere Schleifenvariable (col) an? Listenliste
 *    sie der Reihe nach auf.
 *
 * 2. Wie oft führt der Schleifenkörper insgesamt in Teil A (Grid-Scan) aus?
 *    Kannst du dies VOR dem Ausführen des Programms vorhersagen?
 *    HINWEIS: äußere Iterationen × innere Iterationen
 *
 * 3. Was würde passieren, wenn du denselben Variablennamen für die äußere
 *    und innere Schleife verwendest (z.B. beide heißen 'i')? Warum ist das
 *    ein Problem? HINWEIS: Denke über Variablenbereich nach
 *
 * 4. In Teil B, wie viele Ablesungen insgesamt werden gesammelt? Zeige
 *    deine Berechnung. Passt der totalReadings-Zähler zu deiner
 *    Vorhersage?
 *
 * 5. Wie kombiniert diese Übung Konzepte aus allen drei Lektionen?
 *    Gebe spezifische Beispiele für:
 *    - Lektion 1 Konzepte (Variablen)
 *    - Lektion 2 Konzepte (Bedingungen)
 *    - Lektion 3 Konzepte (Schleifen)
 *
 * 6. Wenn du statt einer 4×5 ein 10×10 Raster scannen möchtest, was
 *    müsstest du ändern? Wie viele Positionen würden insgesamt gescannt?
 *
 * 7. Herausforderung: Kannst du die durchschnittliche Sensorablesung aus
 *    Teil B berechnen? Welche zusätzliche(n) Variable(n) brauchst du?
 *    HINWEIS: Denke an das Akkumulatormuster von Übung 2
 *
 * 8. Warum ist es wichtig, aussagekräftige Variablennamen wie 'row' und
 *    'col' statt generischer Namen wie 'i' und 'j' in verschachtelten
 *    Schleifen zu verwenden?
 */
