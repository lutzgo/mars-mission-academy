/**
 * Übung 1: Grundlegende Bedingungen und Sicherheitsprüfungen
 *
 * PROGRESSION: Dies ist Übung 1 von 4. Führen Sie diese Übung zuerst aus,
 *              bevor Sie zu Exercise02.java übergehen.
 *
 * Missionskontext: Als Mars-Missionen-Sicherheitsingenieur müssen Sie
 * automatisierte Sicherheitsprüfungen implementieren, die kritische Sensordaten
 * überwachen. Der Rover muss erkennen, wenn Temperatur-, Batterie- oder
 * Strahlungswerte Sicherheitsschwellen überschreiten und automatisch
 * entsprechende Warnungen ausgeben.
 *
 * Aufgabe: Implementieren Sie grundlegende if-Anweisungen, um Sensordaten
 * gegen Sicherheitsschwellen zu überprüfen. Jede Bedingung sollte eine
 * entsprechende Warnmeldung auslösen.
 *
 * ⚠️ KRITISCH: Achten Sie auf = vs ==
 * - = ist ZUWEISUNG (battery = 50 speichert einen Wert)
 * - == ist VERGLEICH (battery == 50 prüft auf Gleichheit)
 * - Die Verwendung von = in einer Bedingung ist ein häufiger Fehler!
 *
 * Lernfokus:
 * - Grundlegende if-Anweisung Syntax
 * - Einzelne Bedingungen und Entscheidungen
 * - Vergleichsoperatoren (<, >, <=, >=, ==, !=)
 * - Verständnis der Fallstricke = vs ==
 *
 * Geschätzte Zeit: 15-20 Minuten
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01 {

    public static void main(String[] args) {

        System.out.println("[SOL 52] SICHERHEITSPRÜFUNG EINGELEITET");
        System.out.println("==================================================");


        // ===================================================================
        // ABSCHNITT 1: SENSORDATEN
        // ===================================================================
        // Diese Sensordaten sind die gleichen Typen, die Sie in
        // Lektion 1 verwendet haben. Jetzt verwenden Sie sie, um
        // Sicherheitsentscheidungen zu treffen.

        double temperature = -65.3;    // Celsius (extrem kalt!)
        int battery = 8;               // Prozentanteil (kritisch niedrig!)
        double radiation = 0.35;       // mSv/Tag (erhöhte Werte!)

        System.out.println("Sensordaten geladen:");
        System.out.println("  Temperatur: " + temperature + " C");
        System.out.println("  Batterie: " + battery + "%");
        System.out.println("  Strahlung: " + radiation + " mSv/Tag");
        System.out.println();
        System.out.println("Analysiere Sicherheitsschwellen...");
        System.out.println();


        // ===================================================================
        // ABSCHNITT 2: TEMPERATUR-SICHERHEITSPRÜFUNGEN
        // ===================================================================
        // Die Mars-Temperaturen können von -125 C bis 20 C reichen. Geräte haben
        // Betriebsgrenzen, die überwacht werden müssen, um Schäden zu vermeiden.

        // TODO: [Übung 1.1] Schreiben Sie eine if-Anweisung, um zu prüfen, ob Temperatur < -60
        // Falls wahr, geben Sie aus: "WARNUNG: Extrem kalte Bedingungen erkannt - Temperatur: " + temperature + " C"
        // Hinweis: Verwenden Sie den < Operator für "kleiner als"




        // TODO: [Übung 1.2] Schreiben Sie eine if-Anweisung, um zu prüfen, ob Temperatur > 20
        // Falls wahr, geben Sie aus: "WARNUNG: Ungewöhnliche Hitze erkannt - Temperatur: " + temperature + " C"
        // Hinweis: Verwenden Sie den > Operator für "größer als"




        // ===================================================================
        // ABSCHNITT 3: BATTERIE-SICHERHEITSPRÜFUNGEN
        // ===================================================================
        // Der Batteriepegel des Rovers muss über kritischen Schwellen bleiben.
        // Unter 10% riskiert das Verlieren von Strom vor der Rückkehr zur Ladestation.

        // TODO: [Übung 1.3] Schreiben Sie eine if-Anweisung, um zu prüfen, ob Batterie < 10
        // Falls wahr, geben Sie aus: "KRITISCH: Niedrige Batterie - Batterie: " + battery + "%"
        // Hinweis: Batterie ist ein int, daher ist kein Dezimalzeichen erforderlich




        // TODO: [Übung 1.4] Schreiben Sie eine if-Anweisung, um zu prüfen, ob Batterie == 100
        // Falls wahr, geben Sie aus: "STATUS: Batterie vollständig geladen - 100%"
        // WICHTIG: Verwenden Sie == (zwei Gleichheitszeichen) zum Vergleich, nicht = (ein Gleichheitszeichen)
        // Denken Sie daran: = weist einen Wert zu, == prüft auf Gleichheit!




        // ===================================================================
        // ABSCHNITT 4: STRAHLUNGS-SICHERHEITSPRÜFUNGEN
        // ===================================================================
        // Strahlungswerte über 0,3 mSv/Tag erfordern Schutzmaßnahmen
        // um sicherzustellen, dass empfindliche Elektronik nicht beschädigt wird.

        // TODO: [Übung 1.5] Schreiben Sie eine if-Anweisung, um zu prüfen, ob Strahlung >= 0,3
        // Falls wahr, geben Sie aus: "WARNUNG: Erhöhte Strahlungswerte - " + radiation + " mSv/Tag"
        // Hinweis: >= bedeutet "größer als oder gleich" (schließt den Grenzwert ein)




        // ===================================================================
        // AUSGABEABSCHNITT (BEREITGESTELLT - NICHT ÄNDERN)
        // ===================================================================
        System.out.println();
        System.out.println("==================================================");
        System.out.println("[SOL 52] SICHERHEITSPRÜFUNG ABGESCHLOSSEN");
    }
}

/*
 * ERWARTETE AUSGABE (wenn alle TODOs korrekt abgeschlossen sind):
 * ==========================================================
 * [SOL 52] SICHERHEITSPRÜFUNG EINGELEITET
 * ==================================================
 * Sensordaten geladen:
 *   Temperatur: -65.3 C
 *   Batterie: 8%
 *   Strahlung: 0.35 mSv/Tag
 *
 * Analysiere Sicherheitsschwellen...
 *
 * WARNUNG: Extrem kalte Bedingungen erkannt - Temperatur: -65.3 C
 * KRITISCH: Niedrige Batterie - Batterie: 8%
 * WARNUNG: Erhöhte Strahlungswerte - 0.35 mSv/Tag
 *
 * ==================================================
 * [SOL 52] SICHERHEITSPRÜFUNG ABGESCHLOSSEN
 *
 * HINWEIS: Die Warnung "Ungewöhnliche Hitze" wird nicht angezeigt, da die Temperatur
 *       -65.3 (nicht > 20) beträgt. Der Status "vollständig geladen" wird nicht angezeigt,
 *       da die Batterie 8 (nicht == 100) beträgt. Das ist korrekt!
 */
