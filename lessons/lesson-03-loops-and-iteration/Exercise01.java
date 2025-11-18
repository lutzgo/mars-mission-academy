/**
 * Übung 1: Abstiegszähler für Systemstart-Sequenz
 *
 * FORTSCHRITT: Dies ist Übung 1 von 4. Beginne mit dieser Übung.
 *              Danach gehe zu Exercise02.java über.
 *
 * Mission Context: Als Ingenieur für die Marsmissions-Systeme musst du
 * die Abstiegszähler-Sequenz des Rovers implementieren. Vor Beginn der
 * täglichen Operationen werden kritische Systeme mit Abstiegszählern
 * initialisiert, um richtige Reihenfolge zu sichern. Deine Aufgabe ist es,
 * Abstiegszähler-Sequenzen zu implementieren, die jeden Schritt ankündigen
 * und den Abschluss bestätigen.
 *
 * Lernziele:
 * - while-Schleife Syntax und Struktur
 * - Schleifen-Steuer-Variableninitialisierung
 * - Dekrementoperator und Abstiegszählermuster
 * - Schleifenbeendigungsbedingungen
 * - Vermeidung von Endlosschleifen
 *
 * Geschätzte Zeit: 15-20 Minuten
 *
 * ===================================================================
 * KRITISCH: Endlosschleifen vermeiden!
 * ===================================================================
 * Eine Endlosschleife läuft ewig, weil die Schleifenbedingung nie falsch
 * wird. Dies passiert, wenn man vergisst, die Schleifensteuer-Variable
 * zu ändern.
 *
 * Für ABSTIEGSZÄHLER: Du MUSST countdown-- verwenden, um den Wert zu
 * verringern
 * Für HOCHZÄHLER: Du MUSST counter++ verwenden, um den Wert zu erhöhen
 *
 * Ohne dies wird deine Schleife nie enden!
 *
 * Wenn dein Programm stecken bleibt:
 * - In BlueJ klicke auf die "Terminate"-Schaltfläche im Terminal-Fenster
 * - Oder schließe das Terminal-Fenster, um das Programm zu stoppen
 * ===================================================================
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01 {

    /**
     * Hauptmethode - Implementiere den Abstiegszähler für die Rover-Systeminitialisierung.
     *
     * @param args Befehlszeilenargumente (nicht verwendet)
     */
    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSIONSHEADER
        // ===================================================================
        // Dieser Abschnitt ist vorgegeben - zeigt Missionssinformationen

        System.out.println("[SOL 90] ROVER SYSTEM INITIALIZATION SEQUENCE");
        System.out.println("================================================");

        // ===================================================================
        // ABSCHNITT 2: HAUPTABSTIEGSZÄHLER-SEQUENZ
        // ===================================================================
        // Deine Aufgabe: Implementiere einen Abstiegszähler von 10 bis 1 mit
        // einer while-Schleife. Jede Iteration zeigt den aktuellen Zählwert.

        System.out.println("[SOL 90] PRIMARY SYSTEMS COUNTDOWN:");

        // TODO: [Übung 1.1] Deklariere und initialisiere eine int-Variable
        // namens 'countdown' und setze sie auf 10 (der Startzählwert)


        // TODO: [Übung 1.2] Schreibe eine while-Schleife, die läuft, solange
        // countdown > 0. HINWEIS: while (bedingung) { ... }
        // Die Bedingung sollte sein: countdown > 0


            // TODO: [Übung 1.3] Zeige die Abstiegszähl-Nachricht an
            // Format: "[SOL 90] T-minus " + countdown + " seconds..."
            // HINWEIS: Verwende System.out.println()


            // TODO: [Übung 1.4] Dekrementiere die countdown-Variable
            // WICHTIG: Ohne diese Zeile läuft die Schleife EWIG!
            // HINWEIS: Verwende countdown-- um den Wert um 1 zu verringern


        // Ende der while-Schleife

        // TODO: [Übung 1.5] Zeige nach Schleifenende die Abschlussmeldung
        // Nachricht: "[SOL 90] PRIMARY SYSTEMS INITIALIZATION COMPLETE"
        // Füge eine Leerzeile nach (verwende System.out.println();)



        // ===================================================================
        // ABSCHNITT 3: KOMPONENTEN-AKTIVIERUNGS-ABSTIEGSZÄHLER
        // ===================================================================
        // Deine Aufgabe: Implementiere einen weiteren Abstiegszähler von 5
        // bis 1 für die Komponentenaktivierung.

        System.out.println("[SOL 90] COMPONENT ACTIVATION SEQUENCE:");

        // TODO: [Übung 1.6] Deklariere und initialisiere eine int-Variable
        // namens 'component' und setze sie auf 5 (aktiviere 5 Komponenten
        // in umgekehrter Reihenfolge)


        // TODO: [Übung 1.7] Schreibe eine while-Schleife, die läuft, solange
        // component > 0. Dies ist ähnlich wie die vorherige Schleife mit
        // einer anderen Variablen


            // TODO: [Übung 1.8] Zeige die Aktivierungsmeldung an
            // Format: "[SOL 90] Activating component " + component + "..."


            // Vergiss nicht zu dekrementieren! (component--)


        // Ende der while-Schleife

        System.out.println("[SOL 90] ALL COMPONENTS ACTIVATED");
        System.out.println();

        // ===================================================================
        // ABSCHNITT 4: MISSIONSSTATUS-ZUSAMMENFASSUNG
        // ===================================================================
        // Dieser Abschnitt ist vorgegeben - zeigt den Endstatus

        System.out.println("================================================");
        System.out.println("[SOL 90] MISSION STATUS: ROVER OPERATIONAL");
    }
}

/*
 * ERWARTETE AUSGABE (wenn alle TODOs abgeschlossen sind):
 * ================================================
 * [SOL 90] ROVER SYSTEM INITIALIZATION SEQUENCE
 * ================================================
 * [SOL 90] PRIMARY SYSTEMS COUNTDOWN:
 * [SOL 90] T-minus 10 seconds...
 * [SOL 90] T-minus 9 seconds...
 * [SOL 90] T-minus 8 seconds...
 * [SOL 90] T-minus 7 seconds...
 * [SOL 90] T-minus 6 seconds...
 * [SOL 90] T-minus 5 seconds...
 * [SOL 90] T-minus 4 seconds...
 * [SOL 90] T-minus 3 seconds...
 * [SOL 90] T-minus 2 seconds...
 * [SOL 90] T-minus 1 seconds...
 * [SOL 90] PRIMARY SYSTEMS INITIALIZATION COMPLETE
 *
 * [SOL 90] COMPONENT ACTIVATION SEQUENCE:
 * [SOL 90] Activating component 5...
 * [SOL 90] Activating component 4...
 * [SOL 90] Activating component 3...
 * [SOL 90] Activating component 2...
 * [SOL 90] Activating component 1...
 * [SOL 90] ALL COMPONENTS ACTIVATED
 *
 * ================================================
 * [SOL 90] MISSION STATUS: ROVER OPERATIONAL
 *
 *
 * REFLEXIONSFRAGEN:
 * =====================
 * Überlege dir nach dieser Übung folgende Fragen:
 *
 * 1. Was würde passieren, wenn du die countdown-- Anweisung in der
 *    while-Schleife vergisst? Warum ist das gefährlich?
 *
 * 2. Warum verwenden wir countdown > 0 statt countdown >= 0 als
 *    Schleifenbedingung? Welchen Unterschied macht das?
 *    HINWEIS: Versuche es zu ändern und schau, was passiert!
 *
 * 3. Wie oft führt die while-Schleife aus? Kannst du dies vorhersagen,
 *    bevor du das Programm ausführst?
 *    HINWEIS: Der Abstiegszähler startet bei 10 und läuft solange
 *    countdown > 0
 *
 * 4. Was musst du ändern, um von 20 statt von 10 abwärts zu zählen?
 *
 * 5. Könntest du statt einer while-Schleife eine for-Schleife für diesen
 *    Abstiegszähler verwenden? Wäre das besser oder schlechter? Warum?
 */
