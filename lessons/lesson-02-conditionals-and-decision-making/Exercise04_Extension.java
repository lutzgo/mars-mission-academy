/**
 * Übung 4: Integrierte Missionslogik (Erweiterungsaufgabe)
 *
 * PROGRESSION: Führen Sie Übungen 01-03 aus, bevor Sie diese Übung versuchen.
 *              Dies ist Übung 4 von 4 - OPTIONALE ERWEITERUNG.
 *
 * ⭐ ERWEITERUNGSAUFGABE: Diese Übung ist optional und anspruchsvoller.
 * Sie integriert alle Konzepte aus Übungen 1-3 in ein reales Missionszenario.
 * Nehmen Sie sich Zeit und verwenden Sie die Referenzimplementierung als Anleitung!
 *
 * Missionskontext: Sie implementieren das Probensammlungssystem des Rovers,
 * das die Überprüfung mehrerer komplexer Bedingungen vor dem Fortfahren erfordert.
 * Der Rover muss den Batteriepegel (äußere Bedingung) prüfen, dann den
 * Temperaturbereich (verschachtelt), dann die Terrain-Stabilität und den
 * Gefahrenstatus (tiefer verschachtelt), bevor er bestimmt, ob die Probensammlung
 * sicher ist.
 *
 * Aufgabe: Erstellen Sie einen vollständigen verschachtelten Bedingungsentscheidungsbaum,
 * der alle booleschen Operatoren (&&, ||, !) kombiniert, um ein professionelles
 * Missionsprotokoll zu implementieren.
 *
 * Lernfokus:
 * - Verschachtelte Bedingungen (Bedingungen in Bedingungen)
 * - Kombinieren aller booleschen Operatoren (&&, ||, !)
 * - Komplexe Entscheidungsbäume
 * - Verständnis der Reihenfolge der Bewertung
 * - Reale integrierte Szenarien
 *
 * Integration: Verwendet ALLE Operatoren aus Übungen 1-3
 * - Vergleichsoperatoren: ==, !=, <, >, <=, >= (Übung 1)
 * - UND-Operator && (Übung 2)
 * - ODER-Operator || (Übung 3)
 * - NICHT-Operator ! (Übung 2-3)
 *
 * Geschätzte Zeit: 30-45 Minuten
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension {

    public static void main(String[] args) {

        System.out.println("[SOL 89] PROBENSAMMLUNGSPROTOKOLL EINGELEITET");
        System.out.println("==================================================");


        // ===================================================================
        // ABSCHNITT 1: MISSIONSPARAMETER
        // ===================================================================
        // Diese Variablen stellen alle Bedingungen dar, die für die sichere
        // Probensammlung erforderlich sind. Werte sind eingestellt, um erfolgreiche
        // Sammlung zu ermöglichen.

        int battery = 65;                      // Prozentanteil
        double temperature = -35.2;            // Celsius
        boolean terrainStable = true;          // Terrain-Analyseergebnis
        boolean hazardDetected = false;        // Gefahrenerkennung Status
        boolean sampleTargetNearby = true;     // Proben-Nähe
        boolean emergencyOverride = false;     // Notfallprotokoll

        System.out.println("Missionsparameter:");
        System.out.println("  Batteriepegel: " + battery + "%");
        System.out.println("  Temperatur: " + temperature + " C");
        System.out.println("  Terrain stabil: " + terrainStable);
        System.out.println("  Gefahren erkannt: " + hazardDetected);
        System.out.println("  Probenziel in der Nähe: " + sampleTargetNearby);
        System.out.println();
        System.out.println("Bewertet Sammlungsbedingungen...");
        System.out.println();


        // ===================================================================
        // ABSCHNITT 2: PROBENSAMMLUNGS-ENTSCHEIDUNGSBAUM (Verschachtelte Bedingungen)
        // ===================================================================
        // Dies ist ein komplexer verschachtelter Entscheidungsbaum. Jede innere
        // Bedingung wird nur geprüft, wenn die äußere Bedingung erfüllt ist.
        // Dies erzeugt effiziente Logik, die kritische Ressourcen zuerst prüft.
        //
        // Strukturübersicht:
        // IF Batterie ausreichend
        //   IF Temperatur im Bereich
        //     IF Terrain sicher UND keine Gefahren
        //       IF Probe in der Nähe
        //         → Mit Sammlung fortfahren
        //       ELSE → Probe zu weit weg
        //     ELSE → Terrain unsicher
        //   ELSE → Temperatur außerhalb des Bereichs
        // ELSE → Batterie unzureichend

        // TODO: [Übung 4.1] Schreiben Sie die ÄUSSERE Bedingung zur Überprüfung der Batterie:
        // IF Batterie > 50:
        //   Geben Sie aus: "✓ Batterie-Prüfung: " + battery + "% - BESTANDEN (Ausreichend für Operationen)"
        //
        // Dies ist die erste Prüfung, da die Batterie die kritischste Ressource ist.
        // Es hat keinen Sinn, andere Bedingungen zu prüfen, wenn wir keinen Strom haben!


            // TODO: [Übung 4.2] Schreiben Sie VERSCHACHTELTE Bedingung zur Überprüfung des Temperaturbereichs:
            // IF Temperatur > -40 UND Temperatur < 10:
            //   Geben Sie aus: "✓ Temperatur-Prüfung: " + temperature + " C - BESTANDEN (Im Betriebsbereich)"
            //
            // Dies prüft, ob die Temperatur im sicheren Bereich zwischen -40 und 10 liegt.
            // Beachten Sie: Wir benötigen BEIDE Bedingungen als wahr (Temperatur im Bereich).


                // TODO: [Übung 4.3] Schreiben Sie TIEFER VERSCHACHTELTE Bedingung für Terrain und Gefahren:
                // IF Terrain stabil UND !Gefahr erkannt:
                //   Geben Sie aus: "✓ Terrain-Stabilität: STABIL - BESTANDEN"
                //   Geben Sie aus: "✓ Gefahrenerkennung: Keine Gefahren erkannt - BESTANDEN"
                //
                // Sowohl das Terrain muss stabil sein ALS AUCH keine Gefahren erkannt.
                // Der ! Operator kehrt hazardDetected um (wir möchten, dass es falsch/nicht erkannt ist).


                    // TODO: [Übung 4.4] Schreiben Sie TIEFSTE VERSCHACHTELTE Bedingung für Proben-Nähe:
                    // IF Probenziel in der Nähe:
                    //   Geben Sie aus: "✓ Proben-Nähe: Ziel innerhalb von 5m - BESTANDEN"
                    //   Geben Sie aus: ""  (leere Zeile)
                    //   Geben Sie aus: "=================================================="
                    //   Geben Sie aus: "ENTSCHEIDUNG: ALLE BEDINGUNGEN ERFÜLLT"
                    //   Geben Sie aus: "=================================================="
                    //   Geben Sie aus: "→ Starte Probensammlungs-Sequenz"
                    //   Geben Sie aus: "→ Sammelarm wird ausgefahren"
                    //   Geben Sie aus: "→ Probe gesichert - Sammlung erfolgreich"
                    //
                    // ELSE (Probe nicht in der Nähe):
                    //   Geben Sie aus: "✗ Proben-Nähe: Ziel außerhalb des Bereichs - NICHT BESTANDEN"
                    //   Geben Sie aus: ""  (leere Zeile)
                    //   Geben Sie aus: "ENTSCHEIDUNG: Probenziel zu weit weg"
                    //   Geben Sie aus: "→ Navigation zum Probenort erforderlich"
                    //
                    // Dies ist die innerste Prüfung - nur erreichbar, wenn alle äußeren Bedingungen erfüllt sind.




                // TODO: [Übung 4.5] Schreiben Sie ELSE für Terrain/Gefahren-Fehler:
                // ELSE (Terrain- oder Gefahren-Problem):
                //   Geben Sie aus: "✗ Terrain/Gefahren-Prüfung: NICHT BESTANDEN"
                //   Geben Sie aus: ""  (leere Zeile)
                //   Geben Sie aus: "ENTSCHEIDUNG: Terrain unsicher für Probensammlung"
                //   Geben Sie aus: "→ Sammlungsverfahren wird abgebrochen"
                //
                // Dies behandelt den Fall, in dem das Terrain instabil ODER Gefahr erkannt.




            // TODO: [Übung 4.6] Schreiben Sie ELSE für Temperatur-Fehler:
            // ELSE (Temperatur außerhalb des Bereichs):
            //   Geben Sie aus: "✗ Temperatur-Prüfung: " + temperature + " C - NICHT BESTANDEN"
            //   Geben Sie aus: "  (Betriebsbereich: -40 bis 10 C)"
            //   Geben Sie aus: ""  (leere Zeile)
            //   Geben Sie aus: "ENTSCHEIDUNG: Temperatur außerhalb des sicheren Betriebsbereichs"
            //   Geben Sie aus: "→ Probensammlung verschoben"
            //
            // Dies behandelt Temperaturen, die zu kalt (< -40) oder zu warm (> 10) sind.




        // TODO: [Übung 4.7] Schreiben Sie ELSE für Batterie-Fehler:
        // ELSE (Batterie unzureichend):
        //   Geben Sie aus: "✗ Batterie-Prüfung: " + battery + "% - NICHT BESTANDEN (Mindestens 50% erforderlich)"
        //   Geben Sie aus: ""  (leere Zeile)
        //   Geben Sie aus: "ENTSCHEIDUNG: Unzureichende Batterie für Probensammlung"
        //   Geben Sie aus: "→ Rückkehr zur Ladestation"
        //
        // Dies ist die äußerste else - Batterie zu niedrig, um Sammlung überhaupt in Betracht zu ziehen.




        // ===================================================================
        // ABSCHNITT 3: NOTFALLÜBERSCHREIBUNGS-LOGIK (Komplexer boolescher Ausdruck)
        // ===================================================================
        // Manchmal kann die Missionsleitung normale Protokolle im Notfall
        // außer Kraft setzen. Dies demonstriert komplexe boolesche Ausdrücke.

        System.out.println();
        System.out.println("--- Notfallprotokoll-Prüfung ---");

        // TODO: [Übung 4.8] Schreiben Sie eine komplexe Bedingung mit Klammern:
        // IF (Batterie > 30 UND Probenziel in der Nähe) ODER Notfallüberschreibung:
        //   Geben Sie aus: "Notfallüberschreibung: Verfügbar, falls erforderlich"
        //   Geben Sie aus: "  → Missionsleitung kann riskante Sammlung genehmigen"
        // ELSE:
        //   Geben Sie aus: "Notfallüberschreibung: Nicht verfügbar"
        //   Geben Sie aus: "  → Bedingungen zu gefährlich für jeden Sammlungsversuch"
        //
        // Hinweis: Verwenden Sie Klammern, um die UND-Bedingungen vor dem ODER zu gruppieren.
        // Die Logik ist: (gute Batterie UND Ziel in der Nähe) ODER Überschreibung genehmigt
        // Dies zeigt, wie Sie && und || mit korrekter Priorität kombinieren.








        // ===================================================================
        // AUSGABEABSCHNITT (BEREITGESTELLT - NICHT ÄNDERN)
        // ===================================================================
        System.out.println();
        System.out.println("==================================================");
        System.out.println("[SOL 89] MISSIONSPROTOKOLL-EVALUIERUNG ABGESCHLOSSEN");
        System.out.println("==================================================");
    }
}

/*
 * ERWARTETE AUSGABE (wenn alle TODOs korrekt mit Standardwerten abgeschlossen sind):
 * ==============================================================================
 * [SOL 89] PROBENSAMMLUNGSPROTOKOLL EINGELEITET
 * ==================================================
 * Missionsparameter:
 *   Batteriepegel: 65%
 *   Temperatur: -35.2 C
 *   Terrain stabil: true
 *   Gefahren erkannt: false
 *   Probenziel in der Nähe: true
 *
 * Bewertet Sammlungsbedingungen...
 *
 * ✓ Batterie-Prüfung: 65% - BESTANDEN (Ausreichend für Operationen)
 * ✓ Temperatur-Prüfung: -35.2 C - BESTANDEN (Im Betriebsbereich)
 * ✓ Terrain-Stabilität: STABIL - BESTANDEN
 * ✓ Gefahrenerkennung: Keine Gefahren erkannt - BESTANDEN
 * ✓ Proben-Nähe: Ziel innerhalb von 5m - BESTANDEN
 *
 * ==================================================
 * ENTSCHEIDUNG: ALLE BEDINGUNGEN ERFÜLLT
 * ==================================================
 * → Starte Probensammlungs-Sequenz
 * → Sammelarm wird ausgefahren
 * → Probe gesichert - Sammlung erfolgreich
 *
 * --- Notfallprotokoll-Prüfung ---
 * Notfallüberschreibung: Verfügbar, falls erforderlich
 *   → Missionsleitung kann riskante Sammlung genehmigen
 *
 * ==================================================
 * [SOL 89] MISSIONSPROTOKOLL-EVALUIERUNG ABGESCHLOSSEN
 * ==================================================
 *
 * REFLEXIONSFRAGEN:
 * =====================
 * 1. Verfolgen Sie den Ausführungspfad mit den angegebenen Werten. Welche Bedingungen
 *    werden in welcher Reihenfolge ausgewertet? Zeichnen Sie ein Baumdiagramm, das
 *    den genommenen Pfad zeigt.
 *
 * 2. Warum ist es wichtig, den Batteriepegel VOR detaillierteren Bedingungen wie
 *    der Terrain-Stabilität zu prüfen? (Hinweis: Effizienz und Early-Exit-Logik)
 *
 * 3. Ändern Sie die Temperatur auf -50. Was ändert sich in der Ausgabe? Welche
 *    verschachtelten Bedingungen werden nie ausgewertet? Warum?
 *
 * 4. Wie würden Sie tief verschachtelte Bedingungen umgestalten, um den Code lesbarer
 *    zu machen? (Fortgeschritten: Recherchieren Sie "Guard Clauses" oder "Early Return"
 *    Muster)
 *
 * 5. Was passiert, wenn Sie die Klammern aus der Notfallüberschreibungs-Bedingung
 *    entfernen? Ist die Operator-Priorität wichtig?
 *
 * GLÜCKWUNSCH!
 * Sie haben alle 4 Übungen abgeschlossen und beherrschen die Bedingungslogik in Java!
 * Sie können jetzt dem Mars-Rover intelligente autonome Entscheidungen treffen lassen,
 * die auf komplexen Sensordaten und Missionsbeschränkungen basieren.
 */
