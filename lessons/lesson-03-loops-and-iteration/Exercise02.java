/**
 * Übung 2: Mehrfach-Sol Sensordaten-Verarbeitung
 *
 * FORTSCHRITT: Schließe Exercise01.java ab, bevor du anfängst. Dies ist
 * Übung 2 von 4. Danach gehe zu Exercise03.java über.
 *
 * Mission Context: Der Rover sammelt jeden Sol Temperaturdaten für
 * wissenschaftliche Analyse. Deine Aufgabe ist es, Temperaturablesungen
 * von 10 aufeinanderfolgenden Sols zu verarbeiten, laufende Statistiken
 * (Summen, Durchschnitte) zu berechnen und umfassende Berichte zu
 * generieren. Dies ist wichtig, um Marsklimatrends im Laufe der Zeit
 * zu verstehen.
 *
 * Lernziele:
 * - for-Schleife Syntax und Struktur (Initialisierung; Bedingung;
 * Inkrementierung)
 * - Zählgesteuerte Iteration mit bekannten Grenzen
 * - Akkumulatormuster für laufende Summen
 * - Berechnung von Durchschnitten aus akkumulierten Daten
 * - Pro-Iterations-Ausgabe vs. Zusammenfassungsbericht
 *
 * Geschätzte Zeit: 20-25 Minuten
 *
 * ===================================================================
 * Achtung vor Off-By-One-Fehlern!
 * ===================================================================
 * Off-By-One-Fehler treten auf, wenn deine Schleife ein- oder zweimal
 * zu oft oder zu wenig läuft. Dies passiert normalerweise mit der
 * Schleifenbedingung.
 *
 * Der Unterschied zwischen < und <= ist wichtig:
 * - sol < 101 bedeutet "solange sol kleiner als 101 ist" (stoppt bei 100)
 * - sol <= 101 bedeutet "solange sol kleiner als oder gleich 101 ist"
 * (einschließlich 101)
 *
 * Frage dich selbst: "Sollte der Endwert eingeschlossen sein?"
 * - Verarbeitung von Sol 92 bis Sol 101 einschließlich = verwende
 * sol <= 101 (10 Sols)
 * - Verarbeitung von Sol 92 bis Sol 101 ausschließlich = verwende
 * sol < 101 (9 Sols)
 * ===================================================================
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise02 {

    /**
     * Hauptmethode - Verarbeite Mehrfach-Sol-Temperaturdaten.
     *
     * @param args Befehlszeilenargumente (nicht verwendet)
     */
    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSIONSHEADER
        // ===================================================================
        // Dieser Abschnitt ist vorgegeben - zeigt Missionssinformationen

        System.out.println("[SOL 92] MULTI-SOL TEMPERATURE ANALYSIS INITIATED");
        System.out.println("================================================");
        System.out.println("Processing temperature data from Sol 92 to Sol 101...");
        System.out.println();

        // ===================================================================
        // ABSCHNITT 2: AKKULATOREN INITIALISIEREN
        // ===================================================================
        // Akkulatoren sind Variablen, die über Zeit Werte ansammeln.
        // Sie müssen VOR der Schleife initialisiert werden.
        //
        // Warum mit 0 anfangen? Weil wir noch nichts angesammelt haben!

        // TODO: [Übung 2.1] Deklariere und initialisiere eine double-Variable
        // namens 'temperatureTotal' und setze sie auf 0.0
        // Dies wird die Summe aller Temperaturablesungen ansammeln


        // TODO: [Übung 2.2] Deklariere und initialisiere eine int-Variable
        // namens 'readingsCount' und setze sie auf 0
        // Dies zählt, wie viele Ablesungen wir verarbeitet haben


        // ===================================================================
        // ABSCHNITT 3: MEHRFACH-SOL TEMPERATURDATEN VERARBEITEN
        // ===================================================================
        // Deine Aufgabe: Verwende eine for-Schleife, um Daten von Sol 92 bis
        // Sol 101 zu verarbeiten (10 Sols insgesamt, einschließlich beider
        // Endpunkte)

        // TODO: [Übung 2.3] Schreibe eine for-Schleife mit drei Teilen:
        // 1. Initialisierung: int sol = 92  (Start-Sol)
        // 2. Bedingung: sol <= 101  (Fortsetzung durch Sol 101)
        // 3. Inkrementierung: sol++  (Wechsel zum nächsten Sol)
        //
        // HINWEIS: for (initialisierung; bedingung; inkrementierung) { ... }
        // WICHTIG: Verwende <=, um Sol 101 EINZUSCHLIESSEN (sonst nur 9 Sols!)


            // Innerhalb der Schleife verarbeitest du die Temperaturablesung
            // jedes Sols

            // TODO: [Übung 2.4] Simuliere eine Temperaturablesung für diesen Sol
            // Deklariere eine double-Variable namens 'temperature'
            // Verwende diese Formel: -45.0 + (sol % 5)
            // (Dies simuliert realistische Marstemperaturen zwischen -45 und
            // -41 °C)


            // TODO: [Übung 2.5] Zeige eine Pro-Sol-Verarbeitungsmeldung an
            // Format: "[SOL " + sol + "] Processing reading " + readingsCount +
            // ": " + temperature + " °C"
            // HINWEIS: readingsCount wurde noch nicht inkrementiert, also
            // addiere 1 für die Anzeige
            // Beispiel: "[SOL 92] Processing reading 1: -45.0 °C"


            // TODO: [Übung 2.6] Addiere die aktuelle Temperatur zum
            // temperatureTotal Akkumulator
            // HINWEIS: temperatureTotal += temperature;
            // Das ist dasselbe wie: temperatureTotal = temperatureTotal +
            // temperature


            // TODO: [Übung 2.7] Inkrementiere die readingsCount-Variable
            // HINWEIS: readingsCount++;


        // Ende der for-Schleife

        // ===================================================================
        // ABSCHNITT 4: STATISTIKEN BERECHNEN UND ANZEIGEN
        // ===================================================================
        // Jetzt, wo wir alle Daten angesammelt haben, berechne
        // zusammenfassende Statistiken. Dies passiert, NACHDEM die Schleife
        // abgeschlossen ist.

        System.out.println();
        System.out.println("================================================");
        System.out.println("[SOL 101] STATUS: Data processing complete");

        // TODO: [Übung 2.8] Berechne die durchschnittliche Temperatur
        // Deklariere eine double-Variable namens 'averageTemperature'
        // Berechne: temperatureTotal / readingsCount
        //
        // WICHTIG: Stelle sicher, dass du double-Division verwendest!
        // Da readingsCount ein int ist, brauchst du möglicherweise:
        // (double)readingsCount
        // Oder, da temperatureTotal bereits double ist, wird die Division
        // automatisch sein


        // TODO: [Übung 2.9] Zeige den umfassenden Zusammenfassungsbericht an
        // Zeige diese drei Zeilen:
        // 1. "Total readings processed: " + readingsCount
        // 2. "Total accumulated temperature: " + temperatureTotal + " °C"
        // 3. "Average temperature: " + averageTemperature + " °C"




        // ===================================================================
        // ABSCHNITT 5: MISSIONSSTATUS
        // ===================================================================
        // Dieser Abschnitt ist vorgegeben - zeigt den Endstatus

        System.out.println("================================================");
        System.out.println("[SOL 101] MISSION STATUS: ANALYSIS COMPLETE");
    }
}

/*
 * ERWARTETE AUSGABE (wenn alle TODOs abgeschlossen sind):
 * ================================================
 * [SOL 92] MULTI-SOL TEMPERATURE ANALYSIS INITIATED
 * ================================================
 * Processing temperature data from Sol 92 to Sol 101...
 *
 * [SOL 92] Processing reading 1: -43.0 °C
 * [SOL 93] Processing reading 2: -42.0 °C
 * [SOL 94] Processing reading 3: -41.0 °C
 * [SOL 95] Processing reading 4: -45.0 °C
 * [SOL 96] Processing reading 5: -44.0 °C
 * [SOL 97] Processing reading 6: -43.0 °C
 * [SOL 98] Processing reading 7: -42.0 °C
 * [SOL 99] Processing reading 8: -41.0 °C
 * [SOL 100] Processing reading 9: -45.0 °C
 * [SOL 101] Processing reading 10: -44.0 °C
 *
 * ================================================
 * [SOL 101] STATUS: Data processing complete
 * Total readings processed: 10
 * Total accumulated temperature: -430.0 °C
 * Average temperature: -43.0 °C
 * ================================================
 * [SOL 101] MISSION STATUS: ANALYSIS COMPLETE
 *
 *
 * REFLEXIONSFRAGEN:
 * =====================
 * Überlege dir nach dieser Übung folgende Fragen:
 *
 * 1. Was sind die drei Teile einer for-Schleife (in den Klammern)?
 *    Was tut jeder Teil?
 *    HINWEIS: Initialisierung; Bedingung; Inkrementierung
 *
 * 2. Warum initialisieren wir temperatureTotal auf 0.0, bevor die
 *    Schleife startet? Was würde passieren, wenn wir es innerhalb
 *    der Schleife initialisieren?
 *
 * 3. Was würde passieren, wenn du den Durchschnitt INNERHALB des
 *    Schleifenkörpers berechnest, anstatt danach? Wäre das Ergebnis
 *    korrekt?
 *
 * 4. Wenn du die Schleifenbedingung zu sol < 101 statt sol <= 101
 *    änderst, wie viele Ablesungen würden verarbeitet? Würden die
 *    Sol-Nummern anders sein? HINWEIS: Versuche es und vergleiche
 *    die Ausgabe!
 *
 * 5. Warum verwenden wir eine for-Schleife statt einer while-Schleife
 *    für diese Aufgabe? Könntest du dies mit einer while-Schleife
 *    umschreiben? Welche ist klarer?
 *
 * 6. Das Akkumulatormuster hat drei Schritte:
 *    a) Initialisierung vor der Schleife
 *    b) Aktualisierung innerhalb der Schleife
 *    c) Verwendung nach der Schleife
 *    Kannst du identifizieren, wo jeder Schritt in deinem Code auftritt?
 */
