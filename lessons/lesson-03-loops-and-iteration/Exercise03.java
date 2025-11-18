/**
 * Übung 3: Datenmuster-Analyse mit bedingter Logik
 *
 * FORTSCHRITT: Schließe Exercise02.java ab, bevor du anfängst. Dies ist
 * Übung 3 von 4. Danach gehe optional zu Exercise04_Extension.java über.
 *
 * Mission Context: Der Rover muss erweiterte Sensordaten analysieren, um
 * besorgniserregende Muster im Laufe der Zeit zu identifizieren:
 * gefährliche Temperaturen, niedrige Batteriephasen und Hochstrahlungs-
 * ereignisse. Dies erfordert das Kombinieren von Schleifeniterationen mit
 * bedingter Entscheidungsfindung, um verschiedene Ereignistypen zu
 * kategorisieren und zu zählen.
 *
 * INTEGRATIONSMERKMAL: Diese Übung kombiniert Konzepte aus allen drei
 * Lektionen!
 * - Lektion 1: Variablen (Temperatur, Batterie, Strahlung)
 * - Lektion 2: Bedingungen (if/else-if Ketten, Schwellenwerte)
 * - Lektion 3: Schleifen (for-Schleife mit mehreren Akkulatoren)
 *
 * Lernziele:
 * - Integration von for-Schleifen mit if/else-Bedingungen
 * - Mehrere Akkulatoren für verschiedene Kategorien
 * - Bedingte Zählung und Klassifizierung
 * - Berechnung von Prozentsätzen und Statistiken
 * - Umfassende Datenberichterstellung
 *
 * Geschätzte Zeit: 25-30 Minuten
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise03 {

    /**
     * Hauptmethode - Analysiere Sensordatenmuster über einen längeren Zeitraum.
     *
     * @param args Befehlszeilenargumente (nicht verwendet)
     */
    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSIONSHEADER
        // ===================================================================
        // Dieser Abschnitt ist vorgegeben - zeigt Missionssinformationen

        System.out.println("[SOL 102] EXTENDED SENSOR PATTERN ANALYSIS");
        System.out.println("================================================");
        System.out.println("Analyzing 20 Sols of sensor data (Sol 102-121)...");
        System.out.println();

        // ===================================================================
        // ABSCHNITT 2: KATEGORIEZÄHLER INITIALISIEREN
        // ===================================================================
        // Du brauchst separate Zähler für jede Ereigniskategorie.
        // Alle Zähler müssen auf 0 initialisiert werden, bevor die Schleife
        // startet.

        // TODO: [Übung 3.1] Deklariere und initialisiere eine int-Variable
        // namens 'extremeColdCount' und setze sie auf 0
        // Dies zählt Sols mit Temperatur < -60°C


        // TODO: [Übung 3.2] Deklariere und initialisiere eine int-Variable
        // namens 'lowBatteryCount' und setze sie auf 0
        // Dies zählt Sols mit Batterie < 20%


        // TODO: [Übung 3.3] Deklariere und initialisiere eine int-Variable
        // namens 'highRadiationCount' und setze sie auf 0
        // Dies zählt Sols mit Strahlung >= 0.3


        // TODO: [Übung 3.4] Deklariere und initialisiere eine int-Variable
        // namens 'normalOpsCount' und setze sie auf 0
        // Dies zählt Sols mit normalen Bedingungen


        // ===================================================================
        // ABSCHNITT 3: MEHRFACH-SOL SENSORDATEN ANALYSIEREN
        // ===================================================================
        // Deine Aufgabe: Verarbeite 20 Sols Daten (Sol 102 bis 121) und
        // klassifiziere jeden Sol basierend auf Sensorablesungen.

        // TODO: [Übung 3.5] Schreibe eine for-Schleife, um Sol 102 bis Sol
        // 121 zu verarbeiten
        // Initialisierung: int sol = 102
        // Bedingung: sol <= 121
        // Inkrementierung: sol++


            // Simuliere Sensorablesungen für diesen Sol
            // (Diese Formeln erzeugen unterschiedliche aber realistische Werte)

            // TODO: [Übung 3.6] Hole Sensorablesungen für diesen Sol:
            // Deklariere diese drei Variablen mit diesen Formeln:
            //
            // double temperature = -50.0 + ((sol % 10) - 5) * 3;
            // int battery = 30 + (sol % 40);
            // double radiation = 0.15 + (sol % 8) * 0.03;
            //
            // (Kopiere diese drei Zeilen - diese simulieren realistische
            // Sensordaten)




            // Jetzt klassifiziere diesen Sol basierend auf den
            // Sensorablesungen
            // Verwende die bedingte Logik aus Lektion 2 mit if/else-if Kette!

            // TODO: [Übung 3.7] Implementiere die bedingte Logik, um diesen Sol
            // zu klassifizieren
            // Verwende eine if/else-if/else Kette, um Bedingungen IN DIESER
            // REIHENFOLGE zu überprüfen:
            //
            // 1. if temperature < -60
            //    - Inkrementiere extremeColdCount
            //    - Setze String status = "EXTREME COLD EVENT"
            //
            // 2. else if battery < 20
            //    - Inkrementiere lowBatteryCount
            //    - Setze String status = "LOW BATTERY EVENT"
            //
            // 3. else if radiation >= 0.3
            //    - Inkrementiere highRadiationCount
            //    - Setze String status = "HIGH RADIATION EVENT"
            //
            // 4. else
            //    - Inkrementiere normalOpsCount
            //    - Setze String status = "NORMAL OPERATIONS"
            //
            // HINWEIS: Deklariere String status vor der if-Anweisung, dann
            //          weise es in jedem Zweig zu

            String status;  // Deklariere hier, weise in if/else Blöcken zu








            // TODO: [Übung 3.8] Zeige Pro-Sol-Klassifizierungsmeldung an
            // Format: "[SOL " + sol + "] Temp: " + temperature + "°C | Battery: "
            // + battery + "% | Radiation: " + radiation + " | Status: " + status
            // Dies zeigt die Sensorablesungen und Klassifizierung für jeden Sol


        // Ende der for-Schleife

        // ===================================================================
        // ABSCHNITT 4: STATISTISCHE ZUSAMMENFASSUNGSBERICHT
        // ===================================================================
        // Jetzt berechne Statistiken aus den angesammelten Kategoriezählungen.

        System.out.println();
        System.out.println("================================================");
        System.out.println("[SOL 121] PATTERN ANALYSIS SUMMARY:");
        System.out.println("Total Sols analyzed: 20");
        System.out.println();

        // TODO: [Übung 3.9] Berechne Prozentsätze für jede Kategorie
        // Für jede Kategorie berechne: (count / 20.0) * 100
        //
        // WICHTIG: Verwende 20.0 (nicht 20) für double-Division!
        //
        // Deklariere diese vier double-Variablen:
        // - extremeColdPercent
        // - lowBatteryPercent
        // - highRadiationPercent
        // - normalOpsPercent
        //
        // Berechne jeden mit der obigen Formel





        // TODO: [Übung 3.10] Zeige den umfassenden Analysebericht an
        // Zeige vier Zeilen mit Anzahl und Prozentsatz für jede Kategorie:
        //
        //       "Extreme cold events: " + extremeColdCount + " (" + extremeColdPercent + "%)"
        //       "Low battery events: " + lowBatteryCount + " (" + lowBatteryPercent + "%)"
        //       "High radiation events: " + highRadiationCount + " (" + highRadiationPercent + "%)"
        //       "Normal operations: " + normalOpsCount + " (" + normalOpsPercent + "%)"





        System.out.println();

        // TODO: [Übung 3.11] Zeige Sicherheitsempfehlungen basierend auf den Daten an
        // Füge einige bedingte Empfehlungen hinzu. Zum Beispiel:
        //
        //       if (extremeColdCount > 0) {
        //           System.out.println("RECOMMENDATION: Extreme cold events detected - Monitor heating systems");
        //       }
        //
        // Füge ähnliche Empfehlungen für lowBatteryCount und highRadiationCount hinzu





        // ===================================================================
        // ABSCHNITT 5: MISSIONSSTATUS
        // ===================================================================
        // Dieser Abschnitt ist vorgegeben - zeigt den Endstatus

        System.out.println("================================================");
        System.out.println("[SOL 121] MISSION STATUS: ANALYSIS COMPLETE");
    }
}

/*
 * ERWARTETE AUSGABE (wenn alle TODOs abgeschlossen sind):
 * ================================================
 * [SOL 102] EXTENDED SENSOR PATTERN ANALYSIS
 * ================================================
 * Analyzing 20 Sols of sensor data (Sol 102-121)...
 *
 * [SOL 102] Temp: -56.0°C | Battery: 32% | Radiation: 0.21 | Status: NORMAL OPERATIONS
 * [SOL 103] Temp: -59.0°C | Battery: 33% | Radiation: 0.24 | Status: NORMAL OPERATIONS
 * [SOL 104] Temp: -62.0°C | Battery: 34% | Radiation: 0.27 | Status: EXTREME COLD EVENT
 * [SOL 105] Temp: -65.0°C | Battery: 35% | Radiation: 0.3 | Status: EXTREME COLD EVENT
 * [SOL 106] Temp: -68.0°C | Battery: 36% | Radiation: 0.33 | Status: EXTREME COLD EVENT
 * [SOL 107] Temp: -65.0°C | Battery: 37% | Radiation: 0.36 | Status: EXTREME COLD EVENT
 * [SOL 108] Temp: -62.0°C | Battery: 38% | Radiation: 0.39 | Status: EXTREME COLD EVENT
 * [SOL 109] Temp: -59.0°C | Battery: 39% | Radiation: 0.27 | Status: NORMAL OPERATIONS
 * [SOL 110] Temp: -56.0°C | Battery: 30% | Radiation: 0.3 | Status: HIGH RADIATION EVENT
 * [SOL 111] Temp: -53.0°C | Battery: 31% | Radiation: 0.33 | Status: HIGH RADIATION EVENT
 * [SOL 112] Temp: -56.0°C | Battery: 32% | Radiation: 0.21 | Status: NORMAL OPERATIONS
 * [SOL 113] Temp: -59.0°C | Battery: 33% | Radiation: 0.24 | Status: NORMAL OPERATIONS
 * [SOL 114] Temp: -62.0°C | Battery: 34% | Radiation: 0.27 | Status: EXTREME COLD EVENT
 * [SOL 115] Temp: -65.0°C | Battery: 35% | Radiation: 0.3 | Status: EXTREME COLD EVENT
 * [SOL 116] Temp: -68.0°C | Battery: 36% | Radiation: 0.33 | Status: EXTREME COLD EVENT
 * [SOL 117] Temp: -65.0°C | Battery: 37% | Radiation: 0.36 | Status: EXTREME COLD EVENT
 * [SOL 118] Temp: -62.0°C | Battery: 38% | Radiation: 0.39 | Status: EXTREME COLD EVENT
 * [SOL 119] Temp: -59.0°C | Battery: 39% | Radiation: 0.27 | Status: NORMAL OPERATIONS
 * [SOL 120] Temp: -56.0°C | Battery: 30% | Radiation: 0.3 | Status: HIGH RADIATION EVENT
 * [SOL 121] Temp: -53.0°C | Battery: 31% | Radiation: 0.33 | Status: HIGH RADIATION EVENT
 *
 * ================================================
 * [SOL 121] PATTERN ANALYSIS SUMMARY:
 * Total Sols analyzed: 20
 *
 * Extreme cold events: 10 (50.0%)
 * Low battery events: 0 (0.0%)
 * High radiation events: 4 (20.0%)
 * Normal operations: 6 (30.0%)
 *
 * RECOMMENDATION: Extreme cold events detected - Monitor heating systems
 * RECOMMENDATION: High radiation events detected - Review shielding protocols
 * ================================================
 * [SOL 121] MISSION STATUS: ANALYSIS COMPLETE
 *
 *
 * REFLEXIONSFRAGEN:
 * =====================
 * Überlege dir nach dieser Übung folgende Fragen:
 *
 * 1. Warum initialisieren wir alle Kategoriezähler auf 0, bevor die
 *    Schleife startet? Was würde passieren, wenn du einen vergisst zu
 *    initialisieren?
 *
 * 2. Was würde passieren, wenn du die Reihenfolge der if/else-if
 *    Bedingungen änderst? Wenn du zum Beispiel zuerst die Batterie
 *    überprüfst, dann die Temperatur? Würden einige Sols anders
 *    klassifiziert?
 *
 * 3. Wie kombiniert diese Übung Konzepte aus allen drei Lektionen?
 *    - Was hast du aus Lektion 1 (Variablen) verwendet?
 *    - Was hast du aus Lektion 2 (Bedingungen) verwendet?
 *    - Was hast du aus Lektion 3 (Schleifen) verwendet?
 *
 * 4. Wenn du die GESAMTTEMPERATUR über alle 20 Sols verfolgen möchtest
 *    (um einen Durchschnitt zu berechnen), was müsstest du hinzufügen?
 *    HINWEIS: Denke an das Akkumulatormuster von Übung 2
 *
 * 5. Warum Prozentsätze nach Schleifenabschluss berechnen, nicht
 *    innerhalb der Schleife?
 *
 * 6. Die Formel (count / 20.0) * 100 berechnet Prozentsätze.
 *    Warum 20.0 statt 20 verwenden? Was ist der Unterschied?
 *    HINWEIS: Dies bezieht sich auf Integer- vs. Double-Division
 */
