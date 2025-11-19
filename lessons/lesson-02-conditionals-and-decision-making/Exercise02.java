/**
 * Übung 2: Stromverwaltung mit zusammengesetzten Bedingungen
 *
 * PROGRESSION: Führen Sie Exercise01.java aus, bevor Sie diese Übung starten.
 *              Dies ist Übung 2 von 4.
 *
 * Missionskontext: Das Stromverwaltungssystem des Rovers muss intelligente
 * Entscheidungen über Betriebsmodi treffen, basierend auf Batteriepegel UND
 * Ladestatus. Ihre Aufgabe ist es, die Logik zu implementieren, die bestimmt,
 * ob in den Stromsparenmodus eingetreten wird, der normale Betrieb fortgesetzt
 * wird oder Hochenergie-Experimente aktiviert werden.
 *
 * Aufgabe: Implementieren Sie if-else-Anweisungen und zusammengesetzte
 * Bedingungen mit dem && (UND) Operator, um Stromverwaltungsentscheidungen
 * basierend auf mehreren Faktoren zu treffen.
 *
 * Lernfokus:
 * - if-else-Anweisungen für binäre Entscheidungen
 * - Logischer UND-Operator (&&) zum Kombinieren von Bedingungen
 * - Boolesche Variablen in Bedingungen
 * - Negationsoperator (!) zum Umkehren von booleschen Werten
 *
 * Neues Konzept: && (UND) Operator
 * - BEIDE Bedingungen müssen wahr sein, damit die kombinierte Bedingung wahr ist
 * - Beispiel: if (battery < 20 && !isCharging) bedeutet
 *   "wenn Batterie niedrig ist UND Rover NICHT lädt"
 * - Falls eine Bedingung falsch ist, ist die gesamte Bedingung falsch
 *
 * Geschätzte Zeit: 20-25 Minuten
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise02 {

    public static void main(String[] args) {

        System.out.println("[SOL 63] STROMVERWALTUNGSSYSTEM");
        System.out.println("==================================================");


        // ===================================================================
        // ABSCHNITT 1: STROMVERSORGUNGSSTATUS
        // ===================================================================
        // Diese Variablen stellen den aktuellen Stromzustand des Rovers dar.

        int battery = 18;                 // Prozentanteil (niedrig!)
        boolean isCharging = false;       // Solarpanels laden nicht
        double temperature = -35.2;       // Celsius

        System.out.println("Stromversorgungsstatus:");
        System.out.println("  Batteriepegel: " + battery + "%");
        System.out.println("  Wird geladen: " + isCharging);
        System.out.println("  Temperatur: " + temperature + " C");
        System.out.println();
        System.out.println("Bewerte Betriebsmodi...");
        System.out.println();


        // ===================================================================
        // ABSCHNITT 2: STROMSPARMODUS-LOGIK
        // ===================================================================
        // Der Rover sollte in den Stromsparenmodus eintreten, wenn die Batterie
        // niedrig ist (< 20%) UND nicht gerade geladen wird. Wenn die Batterie
        // ausreichend ist ODER gerade geladen wird, kann der normale Betrieb fortgesetzt werden.

        // TODO: [Übung 2.1] Schreiben Sie eine if-else-Anweisung:
        // IF Batterie < 20 UND !isCharging (beide Bedingungen müssen wahr sein):
        //   Geben Sie aus: "Entscheidungsprotokoll: Batterie unter 20% und wird nicht geladen - Stromsparmodus wird aktiviert"
        // ELSE:
        //   Geben Sie aus: "Entscheidungsprotokoll: Strom reicht für normale Operationen"
        //
        // Hinweis: Verwenden Sie && zum Kombinieren von Bedingungen. Verwenden Sie ! vor isCharging, um es zu negieren.
        // Der ! Operator bedeutet NICHT, also bedeutet !isCharging "wird nicht geladen"







        // ===================================================================
        // ABSCHNITT 3: HOCHENERGIE-OPERATIONEN PRÜFUNG
        // ===================================================================
        // Hochenergie-Experimente (wie Bohren oder Spektrometer-Analyse)
        // erfordern SOWOHL ausreichende Batterie (> 80%) ALS AUCH sichere Temperatur (> -30 C).

        // TODO: [Übung 2.2] Schreiben Sie eine if-else-Anweisung:
        // IF Batterie > 80 UND Temperatur > -30 (beide müssen wahr sein):
        //   Geben Sie aus: "Entscheidungsprotokoll: Bedingungen optimal für Hochenergie-Experimente"
        //   Geben Sie aus: "  → Experimente GENEHMIGT"
        // ELSE:
        //   Geben Sie aus: "Entscheidungsprotokoll: Bedingungen nicht erfüllt für Hochenergie-Operationen"
        //   Geben Sie aus: "  → Experimente VERSCHOBEN"
        //
        // Hinweis: Beide Bedingungen müssen erfüllt sein, damit Experimente fortgesetzt werden







        // ===================================================================
        // ABSCHNITT 4: LADESTATUS-BERICHT
        // ===================================================================
        // Stellen Sie einen detaillierten Ladestatus basierend auf dem Batteriepegel
        // und dem Ladezustand bereit. Dies führt die else-if-Struktur ein.

        // TODO: [Übung 2.3] Schreiben Sie eine if-else-if-else-Kette:
        // IF Batterie < 100 UND isCharging:
        //   Geben Sie aus: "Ladestatus: Laden läuft - Aktueller Wert: " + battery + "%"
        // ELSE IF Batterie == 100:
        //   Geben Sie aus: "Ladestatus: Vollständig geladen - 100%"
        // ELSE:
        //   Geben Sie aus: "Ladestatus: Wird nicht geladen - Aktueller Wert: " + battery + "%"
        //
        // Hinweis: Dies erzeugt drei exklusive Pfade. NUR EINER wird ausgeführt.
        // Beachten Sie, wie else-if das Überprüfen mehrerer spezifischer Bedingungen ermöglicht.









        // ===================================================================
        // AUSGABEABSCHNITT (BEREITGESTELLT - NICHT ÄNDERN)
        // ===================================================================
        System.out.println();
        System.out.println("==================================================");
        System.out.println("[SOL 63] STROMVERWALTUNGSANALYSE ABGESCHLOSSEN");

        // Zusammenfassung basierend auf aktuellen Werten
        if (battery < 20) {
            System.out.println("SYSTEMMODUS: STROMSPARMODUS");
        } else {
            System.out.println("SYSTEMMODUS: NORMAL");
        }
    }
}

/*
 * ERWARTETE AUSGABE (wenn alle TODOs korrekt abgeschlossen sind):
 * ==========================================================
 * [SOL 63] STROMVERWALTUNGSSYSTEM
 * ==================================================
 * Stromversorgungsstatus:
 *   Batteriepegel: 18%
 *   Wird geladen: false
 *   Temperatur: -35.2 C
 *
 * Bewerte Betriebsmodi...
 *
 * Entscheidungsprotokoll: Batterie unter 20% und wird nicht geladen - Stromsparmodus wird aktiviert
 * Entscheidungsprotokoll: Bedingungen nicht erfüllt für Hochenergie-Operationen
 *   → Experimente VERSCHOBEN
 * Ladestatus: Wird nicht geladen - Aktueller Wert: 18%
 *
 * ==================================================
 * [SOL 63] STROMVERWALTUNGSANALYSE ABGESCHLOSSEN
 * SYSTEMMODUS: STROMSPARMODUS
 *
 * VERSTÄNDNIS DER AUSGABE:
 * - Stromsparmodus aktiviert, weil Batterie < 20 UND nicht geladen wird (beide wahr)
 * - Experimente verschoben, weil Batterie NICHT > 80 (nur 18%)
 * - Status "wird nicht geladen" angezeigt, weil Batterie ≠ 100 und isCharging = false
 */
