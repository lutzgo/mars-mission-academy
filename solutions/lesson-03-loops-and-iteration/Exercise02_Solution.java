/**
 * Übung 2: Multi-Sol-Sensordatenverarbeitung - LÖSUNG
 *
 * This solution demonstrates the Akkumulator-Muster zum Verarbeiten mehrerer
 * Datenpunkte und Statistikberechnung. This is a grundlegendes Muster verwendet
 * durchgehend Datenverarbeitung und wissenschaftliche Informatik.
 *
 * Key Concepts Demonstrated:
 * - for-Schleife mit drei Teilen (Initialisierung; Bedingung; Erhöhung)
 * - Akkumulator-Muster: vorher initialisieren, innen aktualisieren, nachher verwenden
 * - Berechnung von Laufsummen und Durchschnittswerten
 * - Off-by-One-Bewusstsein (sol <= 101 schließt Sol 101 ein)
 * - Doppelteilung für genaue Durchschnittswerte
 *
 * @author Mars Mission Programming Academy - Lösung
 * @version 1.0
 */
public class Exercise02_Solution {

    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSION HEADER
        // ===================================================================

        System.out.println("[SOL 92] MULTI-SOL-TEMPERATURANALYSE EINGELEITET");
        System.out.println("================================================");
        System.out.println("Verarbeite Temperaturdaten von Sol 92 to Sol 101...");
        System.out.println();

        // ===================================================================
        // ABSCHNITT 2: INITIALIZE ACCUMULATORS
        // ===================================================================

        // [Übung 2.1] Initialize temperature total accumulator
        // WARUM: Start bei 0,0, weil wir noch keine Temperaturen akkumuliert haben
        // Verwendung von double für Dezimalgenauigkeit bei Temperaturwerten
        double temperatureTotal = 0.0;

        // [Übung 2.2] Initialisiere Lesezähler
        // WARUM: Start bei 0, weil wir noch keine Lesevorgänge verarbeitet haben
        // Dies verfolgt, wie viele Lesevorgänge wir verarbeiten
        int readingsCount = 0;

        // ===================================================================
        // ABSCHNITT 3: PROCESS MULTI-SOL TEMPERATURE DATA
        // ===================================================================

        // [Übung 2.3] for-Schleife mit drei Teilen
        // Teil 1 (Initialisierung): int sol = 92 → Starten Sie bei Sol 92
        // Teil 2 (Bedingung): sol <= 101 → Weiterführung bis Sol 101 (inklusive!)
        // Teil 3 (Erhöhung): sol++ → Erhöhe Sol um 1 bei jeder Iteration
        //
        // WARUM <= instead of <:
        // - sol <= 101 verarbeitet Sol 92, 93, 94, 95, 96, 97, 98, 99, 100, 101 (10 Sols)
        // - sol < 101 würde bei Sol 100 stoppen (nur 9 Sols) - Off-by-One-Fehler!
        for (int sol = 92; sol <= 101; sol++) {

            // [Übung 2.4] Simuliere Temperaturlesung
            // Formula erstellt abwechslungsreiche, aber realistische Marstemperaturen
            // Ergebnis liegt zwischen -45,0 und -41,0 °C
            double temperature = -45.0 + (sol % 5);

            // [Übung 2.5] Zeige Pro-Sol-Verarbeitungsnachricht
            // Zeigt Echtzeit-Fortschritt während jede Sol verarbeitet wird
            // readingsCount + 1 zeigt "reading 1" (nicht "reading 0")
            System.out.println("[SOL " + sol + "] Processing reading " +
                             (readingsCount + 1) + ": " + temperature + " °C");

            // [Übung 2.6] Addiere Temperatur zum Akkumulator
            // WARUM: Akkumuliere Summe aller Temperaturen um später Durchschnitt zu berechnen
            // += bedeutet: temperatureTotal = temperatureTotal + temperature
            temperatureTotal += temperature;

            // [Übung 2.7] Erhöhe Lesezähler
            // WARUM: Verfolge, wie viele Lesevorgänge wir für Durchschnittsberechnung verarbeitet haben
            readingsCount++;
        }

        // Ende der for-Schleife - wir haben alle verarbeitet 10 Sols

        // ===================================================================
        // ABSCHNITT 4: STATISTIKEN BERECHNEN UND ANZEIGEN
        // ===================================================================

        System.out.println();
        System.out.println("================================================");
        System.out.println("[SOL 101] STATUS: Datenverarbeitung abgeschlossen");

        // [Übung 2.8] Calculate average temperature
        // WARUM NACH Schleife: Benötigt zunächst alle angesammelten Temperaturen
        // Formel: Durchschnitt = Gesamtsumme / Anzahl Elemente
        // temperatureTotal ist double, readingsCount ist int
        // Division verwendet automatisch Doppelteilung (kein Cast erforderlich)
        double averageTemperature = temperatureTotal / readingsCount;

        // [Übung 2.9] Zeige umfassenden Zusammenfassungsbericht
        // Zeigt akkumulierte Statistiken aus allen verarbeiteten Sols
        System.out.println("Gesamtlesevorgänge verarbeitet: " + readingsCount);
        System.out.println("Gesamtakkumulierte Temperatur: " + temperatureTotal + " °C");
        System.out.println("Durchschnittstemperatur: " + averageTemperature + " °C");

        // ===================================================================
        // ABSCHNITT 5: MISSION STATUS
        // ===================================================================

        System.out.println("================================================");
        System.out.println("[SOL 101] MISSIONSSTATUS: ANALYSE ABGESCHLOSSEN");
    }
}

/*
 * LÖSUNG NOTES:
 * ===============
 *
 * For Schleifenausführungs-Rückverfolgung:
 * 1. Initialisiere: sol = 92
 * 2. Prüfe: 92 <= 101 → WAHR, führe Text aus (temp = -43.0, total = -43.0, count = 1)
 * 3. Erhöhe: sol++ → sol = 93
 * 4. Prüfe: 93 <= 101 → WAHR, führe Text aus (temp = -42.0, total = -85.0, count = 2)
 * 5. Erhöhe: sol++ → sol = 94
 * 6. Prüfe: 94 <= 101 → WAHR, führe Text aus (temp = -41.0, total = -126.0, count = 3)
 * 7. Erhöhe: sol++ → sol = 95
 * 8. Prüfe: 95 <= 101 → WAHR, führe Text aus (temp = -45.0, total = -171.0, count = 4)
 * 9. Erhöhe: sol++ → sol = 96
 * 10. Prüfe: 96 <= 101 → WAHR, führe Text aus (temp = -44.0, total = -215.0, count = 5)
 * 11. Erhöhe: sol++ → sol = 97
 * 12. Prüfe: 97 <= 101 → WAHR, führe Text aus (temp = -43.0, total = -258.0, count = 6)
 * 13. Erhöhe: sol++ → sol = 98
 * 14. Prüfe: 98 <= 101 → WAHR, führe Text aus (temp = -42.0, total = -300.0, count = 7)
 * 15. Erhöhe: sol++ → sol = 99
 * 16. Prüfe: 99 <= 101 → WAHR, führe Text aus (temp = -41.0, total = -341.0, count = 8)
 * 17. Erhöhe: sol++ → sol = 100
 * 18. Prüfe: 100 <= 101 → WAHR, führe Text aus (temp = -45.0, total = -386.0, count = 9)
 * 19. Erhöhe: sol++ → sol = 101
 * 20. Prüfe: 101 <= 101 → WAHR, führe Text aus (temp = -44.0, total = -430.0, count = 10)
 * 21. Erhöhe: sol++ → sol = 102
 * 22. Prüfe: 102 <= 101 → FALSCH, Schleife beenden
 *
 * Endgültige Werte:
 * - temperatureTotal = -430.0
 * - readingsCount = 10
 * - averageTemperature = -430.0 / 10 = -43.0 °C
 *
 * Gesamtiterationen: 10 (Sol 92 through 101 inclusive)
 *
 * Akkumulator-Muster Drei Schritte:
 * 1. INITIALISIERE vor Schleife: temperatureTotal = 0.0, readingsCount = 0
 * 2. AKTUALISIERE innere Schleife: temperatureTotal += temperature, readingsCount++
 * 3. VERWENDE nach Schleife: averageTemperature = temperatureTotal / readingsCount
 *
 * Häufige Fehler vermieden:
 * 1. ✅ Used sol <= 101 (not sol < 101) to include Sol 101 (10 Sols total)
 * 2. ✅ Initialized accumulators to 0 BEFORE loop (not inside loop)
 * 3. ✅ Updated accumulators INSIDE loop body
 * 4. ✅ Calculated average AFTER loop completes (not inside loop)
 * 5. ✅ Used double division (temperatureTotal is double, result is double)
 * 6. ✅ Incremented readingsCount after displaying message (correct numbering)
 *
 * Why Double Division Works:
 * - temperatureTotal is double type
 * - readingsCount is int type
 * - When dividing double / int, Java automatically converts int to double
 * - Result: double / double = double (accurate decimal result)
 * - If both were int: 430 / 10 = 43 (integer division, loses decimals)
 *
 * Off-By-One Prevention:
 * - Question: "Should Sol 101 be included?"
 * - Answer: YES (exercise says "Sol 92 to Sol 101")
 * - Therefore: Use <= (sol <= 101), not < (sol < 101)
 * - Test: Count on fingers: 92,93,94,95,96,97,98,99,100,101 = 10 Sols ✓
 *
 * Alternative Ansätze:
 * - Could use while loop, but for loop is clearer for known range
 * - Could calculate average inside loop, but wasteful (recalculates every iteration)
 * - Could use separate variable for each Sol's temperature, but accumulator pattern is standard
 */
