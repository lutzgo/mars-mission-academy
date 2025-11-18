/**
 * Übung 1: Systemstart-Countdown-Sequenz - LÖSUNG
 *
 * This solution demonstrates one correct approach to implementing while loops
 * for countdown sequences. Your solution may vary slightly in formatting or
 * variable names while still being completely correct.
 *
 * Key Concepts Demonstrated:
 * - while-Schleife mit richtiger Bedingung
 * - Initialisierung der Schleifensteuer-Variable vor der Schleife
 * - Dekrementoperator (countdown--) um Endlosschleifen zu vermeiden
 * - Ordnungsgemäße Beendigungsbedingungen
 * - Missionsroboter-Ausgabeformatierung
 *
 * @author Mars Mission Programming Academy - Lösung
 * @version 1.0
 */
public class Exercise01_Solution {

    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSION HEADER
        // ===================================================================

        System.out.println("[SOL 90] ROVER SYSTEM INITIALIZATION SEQUENCE");
        System.out.println("================================================");

        // ===================================================================
        // ABSCHNITT 2: PRIMARY COUNTDOWN SEQUENCE
        // ===================================================================

        System.out.println("[SOL 90] PRIMARY SYSTEMS COUNTDOWN:");

        // [Übung 1.1] Initialize countdown variable
        // WARUM: Die Schleifensteuer-Variable muss vor Beginn der while-Schleife initialisiert werden
        // Start bei 10, um von 10 bis 1 herunterzuzählen
        int countdown = 10;

        // [Übung 1.2] while-Schleife Bedingung
        // WARUM: countdown > 0 bedeutet "Fortfahren, solange Countdown größer als 0 ist"
        // Dies wird ausgeführt für Countdown-Werte: 10, 9, 8, 7, 6, 5, 4, 3, 2, 1
        // Stoppt, wenn Countdown 0 erreicht (Bedingung wird falsch)
        while (countdown > 0) {

            // [Übung 1.3] Zeige Countdown-Nachricht
            // Zeigt aktuellen Countdown-Wert für jede Iteration
            System.out.println("[SOL 90] T-minus " + countdown + " seconds...");

            // [Übung 1.4] Dekrementiere Countdown-Variable
            // KRITISCH: Ohne diese Zeile bleibt der Countdown für immer 10 (Endlosschleife!)
            // countdown-- verringert den Wert um 1 bei jeder Iteration
            // Dies bewegt den Countdown in Richtung der Beendigungsbedingung (0)
            countdown--;
        }

        // [Übung 1.5] Zeige Abschlussnachricht
        // Führt aus, nachdem Schleife beendet wird (countdown ist jetzt 0)
        System.out.println("[SOL 90] PRIMARY SYSTEMS INITIALIZATION COMPLETE");
        System.out.println();

        // ===================================================================
        // ABSCHNITT 3: COMPONENT ACTIVATION COUNTDOWN
        // ===================================================================

        System.out.println("[SOL 90] COMPONENT ACTIVATION SEQUENCE:");

        // [Übung 1.6] Initialisiere Komponentenzähler
        // WARUM: Aktiviere 5 Komponenten in umgekehrter Reihenfolge (5, 4, 3, 2, 1)
        int component = 5;

        // [Übung 1.7] while-Schleife für Komponentenaktivierung
        // Gleiches Muster wie oben: while component > 0, weiter loopen
        while (component > 0) {

            // [Übung 1.8] Display activation message
            System.out.println("[SOL 90] Activating component " + component + "...");

            // Decrement component counter
            // WICHTIG: Must-Schleifensteuer-Variable ändern, um Endlosschleife zu vermeiden
            component--;
        }

        System.out.println("[SOL 90] ALL COMPONENTS ACTIVATED");
        System.out.println();

        // ===================================================================
        // ABSCHNITT 4: MISSION STATUS SUMMARY
        // ===================================================================

        System.out.println("================================================");
        System.out.println("[SOL 90] MISSIONSSTATUS: ROVER OPERATIONAL");
    }
}

/*
 * LÖSUNG NOTES:
 * ===============
 *
 * Schleifenausführungs-Rückverfolgung (Primary Countdown):
 * 1. countdown = 10, check 10 > 0 → TRUE, print "T-minus 10", decrement to 9
 * 2. countdown = 9, check 9 > 0 → TRUE, print "T-minus 9", decrement to 8
 * 3. countdown = 8, check 8 > 0 → TRUE, print "T-minus 8", decrement to 7
 * 4. countdown = 7, check 7 > 0 → TRUE, print "T-minus 7", decrement to 6
 * 5. countdown = 6, check 6 > 0 → TRUE, print "T-minus 6", decrement to 5
 * 6. countdown = 5, check 5 > 0 → TRUE, print "T-minus 5", decrement to 4
 * 7. countdown = 4, check 4 > 0 → TRUE, print "T-minus 4", decrement to 3
 * 8. countdown = 3, check 3 > 0 → TRUE, print "T-minus 3", decrement to 2
 * 9. countdown = 2, check 2 > 0 → TRUE, print "T-minus 2", decrement to 1
 * 10. countdown = 1, check 1 > 0 → TRUE, print "T-minus 1", decrement to 0
 * 11. countdown = 0, check 0 > 0 → FALSCH, Schleife beenden
 *
 * Gesamtiterationen: 10 (exactly as expected)
 *
 * Warum countdown > 0 statt countdown >= 0?
 * - countdown > 0 stoppt bei 1 und zählt: 10, 9, 8, 7, 6, 5, 4, 3, 2, 1 (10 iterations)
 * - countdown >= 0 würde 0 einschließen und zählen: 10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 0 (11 iterations)
 * - Wir wollen, dass "T-minus 1" die letzte Nachricht ist, nicht "T-minus 0"
 *
 * Häufige Fehler vermieden:
 * 1. ✅ Initialisierte countdown VOR der Schleife (nicht innen)
 * 2. ✅ Verwendete countdown-- zur Änderung der Steuer-Variable (verhindert Endlosschleife)
 * 3. ✅ Verwendete countdown > 0 Bedingung (nicht >= 0, die 11 Mal ausgeführt würde)
 * 4. ✅ Dekrementiert NACH dem Drucken (so "T-minus 10" appears first, not "T-minus 9")
 * 5. ✅ Verwendete separate Variablennamen für zwei Schleifen (countdown and component)
 * 6. ✅ Gezeigte Abschlussnachricht NACH Schleifenende (außerhalb Schleifentext)
 *
 * Alternative Ansätze:
 * - Könnte for-Schleife verwenden: for (int countdown = 10; countdown > 0; countdown--)
 * - while-Schleife fühlt sich natürlicher für Countdown-Sequenzen an
 * - Beide Ansätze sind gültig; diese Lösung verwendet while wie angegeben
 */
