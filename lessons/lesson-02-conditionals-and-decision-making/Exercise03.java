/**
 * Übung 3: Navigation mit Multi-Sensor-Logik
 *
 * PROGRESSION: Führen Sie Exercise02.java aus, bevor Sie diese Übung starten.
 *              Dies ist Übung 3 von 4.
 *
 * Missionskontext: Das Navigationssystem des Rovers verwendet mehrere Sensoren
 * (Näherungssensoren, Abgrund-Erkennungen, Terrain-Analyzer), um sichere Wege
 * zu wählen. Sie implementieren Entscheidungslogik, die auf verschiedene
 * Sensorkombinationen reagiert, wobei JEDER Sensor, der eine Gefahr erkennt,
 * Schutzmaßnahmen auslösen sollte.
 *
 * Aufgabe: Erstellen Sie else-if-Ketten und verwenden Sie den || (ODER) Operator,
 * um Multi-Sensor-Navigationslogik zu erstellen, die Sicherheitsprüfungen
 * angemessen priorisiert.
 *
 * Lernfokus:
 * - else-if-Ketten für mehrere exklusive Pfade
 * - Logischer ODER-Operator (||) für alternative Bedingungen
 * - Multi-Sensor-Entscheidungsfindung
 * - Wichtigkeit der richtigen Reihenfolge von else-if-Anweisungen
 *
 * Neues Konzept: || (ODER) Operator
 * - Wenn EINE Bedingung wahr ist, ist die kombinierte Bedingung wahr
 * - Beispiel: if (obstacleLeft || obstacleRight) bedeutet
 *   "wenn auf der linken ODER rechten Seite ein Hindernis vorhanden ist (oder beide)"
 * - Nur falsch, wenn ALLE Bedingungen falsch sind
 *
 * Wichtig: Die Reihenfolge der else-if-Anweisungen ist wichtig! Setzen Sie
 * die kritischsten/spezifischsten Bedingungen zuerst, um sicherzustellen, dass
 * sie vor allgemeineren überprüft werden.
 *
 * Geschätzte Zeit: 25-30 Minuten
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise03 {

    public static void main(String[] args) {

        System.out.println("[SOL 74] NAVIGATIONSSYSTEM AKTIV");
        System.out.println("==================================================");


        // ===================================================================
        // ABSCHNITT 1: SENSORDATEN
        // ===================================================================
        // Diese booleschen Sensoren stellen die Gefahrenerkennung der Navigation dar.
        // true = Gefahr erkannt, false = keine Gefahr

        boolean obstacleLeft = false;       // Linker Näherungssensor
        boolean obstacleRight = true;       // Rechter Näherungssensor (ERKANNT!)
        boolean cliffAhead = false;         // Abgrund-Erkennungssensor
        boolean roughTerrain = false;       // Terrain-Stabilitätssensor
        boolean pathClear = true;           // Pfadanalyse-Ergebnis

        System.out.println("Navigationssensor Status:");
        System.out.println("  Hindernis links: " + obstacleLeft);
        System.out.println("  Hindernis rechts: " + obstacleRight);
        System.out.println("  Abgrund voraus: " + cliffAhead);
        System.out.println("  Raues Gelände: " + roughTerrain);
        System.out.println("  Weg frei: " + pathClear);
        System.out.println();
        System.out.println("Analysiere Navigationspfad...");
        System.out.println();


        // ===================================================================
        // ABSCHNITT 2: GEFAHRENERKENNUNG (Mit || Operator)
        // ===================================================================
        // Wenn EINER Näherungssensor ein Hindernis erkennt, muss der Rover sofort
        // anhalten. Dies ist ein perfektes Anwendungsbeispiel für den || (ODER) Operator.

        // TODO: [Übung 3.1] Schreiben Sie eine if-Anweisung:
        // IF Hindernis links ODER Hindernis rechts (eine wahr löst dies aus):
        //   Geben Sie aus: "Gefahrenerkennung: Hindernis erkannt - STOPPT"
        //   Schreiben Sie dann verschachtelte if-else, um die Seite anzugeben:
        //     IF Hindernis links UND Hindernis rechts:
        //       Geben Sie aus: "  → Hindernisse auf BEIDEN Seiten"
        //     ELSE IF Hindernis links:
        //       Geben Sie aus: "  → Hindernis auf LINKER Seite"
        //     ELSE:
        //       Geben Sie aus: "  → Hindernis auf RECHTER Seite"
        //
        // Hinweis: Verwenden Sie || für die äußere Bedingung. Die verschachtelte if-else-if liefert Details.
        // Dies zeigt, wie Sie || in der äußeren Prüfung mit && in verschachtelten Prüfungen kombinieren können.













        // ===================================================================
        // ABSCHNITT 3: NAVIGATIONSENTSCHEIDUNGSBAUM (else-if-Kette)
        // ===================================================================
        // Erstellen Sie einen umfassenden Navigationsentscheidungsbaum mit else-if.
        // WICHTIG: Die Reihenfolge ist wichtig! Prüfen Sie zuerst die kritischsten Gefahren.

        // TODO: [Übung 3.2] Schreiben Sie eine vollständige if-else-if-else-Kette:
        //
        // IF Abgrund voraus (am kritischsten - zuerst prüfen):
        //   Geben Sie aus: "Navigation: Abgrund voraus erkannt - NOTFALLSTOPP"
        //   Geben Sie aus: "  → Rückwärts auf sichere Entfernung"
        //
        // ELSE IF Hindernis links ODER Hindernis rechts (bereits oben geprüft, aber für Kette):
        //   Geben Sie aus: "Navigation: Hindernis erkannt - Route wird neu berechnet"
        //
        // ELSE IF Raues Gelände UND !Weg frei (beide Bedingungen erforderlich):
        //   Geben Sie aus: "Navigation: Raues Gelände mit unklarem Weg - LANGSAME GESCHWINDIGKEIT"
        //   Geben Sie aus: "  → Geschwindigkeit wird auf 25% reduziert"
        //
        // ELSE IF Raues Gelände (raues Gelände aber Weg ist frei):
        //   Geben Sie aus: "Navigation: Raues Gelände erkannt - Moderate Geschwindigkeit"
        //   Geben Sie aus: "  → Geschwindigkeit wird auf 50% reduziert"
        //
        // ELSE (alle Prüfungen bestanden - sicher fortzufahren):
        //   Geben Sie aus: "Navigation: Weg frei - VOLLE GESCHWINDIGKEIT"
        //   Geben Sie aus: "  → Alle Sensoren nominal"
        //
        // Hinweis: Beachten Sie die Reihenfolge - wir prüfen zuerst den Abgrund (am gefährlichsten),
        // dann Hindernisse, dann Terrain-Bedingungen, dann auf klaren Weg. Diese Reihenfolge stellt
        // sicher, dass kritische Gefahren nicht übersehen werden.























        // ===================================================================
        // ABSCHNITT 4: SENSORFUSIONS-ZUSAMMENFASSUNG
        // ===================================================================
        // Zählen Sie, wie viele Sensoren Gefahren melden (demonstriert komplexe Logik)

        // TODO: [Übung 3.3] Aktive Gefahrensensoren zählen und melden
        // Erstellen Sie eine int-Variable namens hazardCount und setzen Sie sie auf 0
        // Verwenden Sie separate if-Anweisungen (KEINE else-if), um die Anzahl für jede zu erhöhen:
        //   if Hindernis links: hazardCount++
        //   if Hindernis rechts: hazardCount++
        //   if Abgrund voraus: hazardCount++
        //   if Raues Gelände: hazardCount++
        // Geben Sie dann aus: "Sensorfusion: " + hazardCount + " von 4 Sensoren melden Gefahren"
        //
        // Hinweis: Wir verwenden separate if-Anweisungen (nicht else-if), weil wir ALLE
        // Bedingungen prüfen möchten, nicht bei der ersten wahren stoppen.













        // ===================================================================
        // AUSGABEABSCHNITT (BEREITGESTELLT - NICHT ÄNDERN)
        // ===================================================================
        System.out.println();
        System.out.println("==================================================");
        System.out.println("[SOL 74] NAVIGATIONSANALYSE ABGESCHLOSSEN");

        // Bestimmen Sie den endgültigen Rover-Status
        if (cliffAhead || (obstacleLeft && obstacleRight)) {
            System.out.println("ROVER-STATUS: NOTFALLSTOPP");
        } else if (obstacleLeft || obstacleRight || roughTerrain) {
            System.out.println("ROVER-STATUS: VORSICHTIGE NAVIGATION");
        } else {
            System.out.println("ROVER-STATUS: NORMALE NAVIGATION");
        }
    }
}

/*
 * ERWARTETE AUSGABE (wenn alle TODOs korrekt abgeschlossen sind):
 * ==========================================================
 * [SOL 74] NAVIGATIONSSYSTEM AKTIV
 * ==================================================
 * Navigationssensor Status:
 *   Hindernis links: false
 *   Hindernis rechts: true
 *   Abgrund voraus: false
 *   Raues Gelände: false
 *   Weg frei: true
 *
 * Analysiere Navigationspfad...
 *
 * Gefahrenerkennung: Hindernis erkannt - STOPPT
 *   → Hindernis auf RECHTER Seite
 * Navigation: Hindernis erkannt - Route wird neu berechnet
 * Sensorfusion: 1 von 4 Sensoren melden Gefahren
 *
 * ==================================================
 * [SOL 74] NAVIGATIONSANALYSE ABGESCHLOSSEN
 * ROVER-STATUS: VORSICHTIGE NAVIGATION
 *
 * REFLEXIONSFRAGE:
 * Was würde passieren, wenn Sie die Reihenfolge der Abgrund-Erkennung und
 * Hindernis-Erkennung in der else-if-Kette tauschen? Warum ist die Reihenfolge
 * von else-if-Anweisungen wichtig? Können einige Bedingungen unerreichbar werden,
 * wenn sie falsch angeordnet sind?
 *
 * Überlegung: Wenn Sie eine sehr allgemeine Bedingung (wie das Überprüfen
 * eines Hindernisses) vor eine spezifische Bedingung (wie Abgrund voraus)
 * setzen, könnte die spezifische Bedingung möglicherweise nie ausgeführt werden,
 * da die allgemeine sie zuerst abfängt!
 */
