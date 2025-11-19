/**
 * Übung 2: Einfache Berechnungen
 *
 * PROGRESSION: Dies ist Übung 2 von 4. Beenden Sie zunächst Exercise01.java.
 *              Fahren Sie dann mit Exercise03.java fort.
 *
 * Mission Context: Die Marstemperaturen schwanken dramatisch im Laufe des Tages.
 * Die Mission Control möchte, dass Sie Temperaturdaten durch Berechnung von Durchschnitten
 * und Bereichen analysieren. Diese Berechnungen helfen Wissenschaftlern, das raue Marsklima
 * zu verstehen und Aktivitäten der Besatzung für optimale Zeiten zu planen.
 *
 * Task: Vervollständigen Sie die Berechnungen zur Verarbeitung mehrerer Temperaturmessungen.
 * Achten Sie besonders darauf, 2,0 (nicht 2) für die Division zu verwenden, um die Genauigkeit zu bewahren.
 *
 * Learning Focus:
 * - Arithmetische Operationen auf numerischen Variablen
 * - Berechnung von Durchschnitten und Bereichen
 * - Verständnis der Dezimalgenauigkeit bei der Division
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise02 {

    /**
     * Main method - Üben Sie die Durchführung von Berechnungen mit Variablen.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: TEMPERATURMESSUNGEN (BEREITGESTELLT)
        // ===================================================================
        // Drei Temperaturmessungen zu verschiedenen Zeiten während Missionstag 22

        double morningTemp = -58.4;      // Frühmessung (kälteste)
        double noonTemp = -35.2;         // Mittagsmessung (wärmste)
        double eveningTemp = -47.9;      // Abendmessung (kühlt ab)


        // ===================================================================
        // ABSCHNITT 2: DURCHSCHNITTLICHE TEMPERATUR BERECHNEN
        // ===================================================================
        // Der Durchschnitt (Mittel) wird berechnet, indem alle Werte addiert und dann
        // durch die Anzahl der Werte dividiert werden.
        //
        // Formel: average = (value1 + value2 + value3) / 3.0
        //
        // WICHTIG: Verwenden Sie 3.0 (nicht 3), um sicherzustellen, dass das Ergebnis Dezimalgenauigkeit behält!

        // TODO: [Übung 2.1] Berechnen Sie den Durchschnitt der drei Temperaturmessungen
        // Deklarieren Sie eine double-Variable namens 'avgTemperature' und setzen Sie sie auf den Durchschnitt
        // von morningTemp, noonTemp und eveningTemp



        // ===================================================================
        // ABSCHNITT 3: TEMPERATURBEREICH BERECHNEN
        // ===================================================================
        // Der Temperaturbereich zeigt, wie sehr die Temperatur schwankt.
        // Bereich = höchste Temperatur - niedrigste Temperatur
        //
        // Hinweis: Schauen Sie sich die drei Temperaturwerte an, um zu bestimmen, welcher
        // das Maximum (wärmste) und welcher das Minimum (kälteste) ist.

        // TODO: [Übung 2.2] Berechnen Sie den Temperaturbereich (Unterschied zwischen wärmste und kälteste)
        // Deklarieren Sie eine double-Variable namens 'tempRange' und setzen Sie sie auf den Unterschied
        // zwischen der maximalen und minimalen Temperatur
        // Hinweis: noonTemp ist die wärmste, morningTemp ist die kälteste



        // ===================================================================
        // AUSGABEABSCHNITT (BEREITGESTELLT - NICHT ÄNDERN)
        // ===================================================================
        // Zeigen Sie alle Temperaturmessungen und berechneten Werte an

        System.out.println("[MISSIONSTAG 22] TEMPERATURANALYSE");
        System.out.println("Frühe Temperatur: " + morningTemp + " C");
        System.out.println("Mittagstemperatur: " + noonTemp + " C");
        System.out.println("Abendtemperatur: " + eveningTemp + " C");
        System.out.println("---");
        System.out.println("Durchschnittstemperatur: " + avgTemperature + " C");
        System.out.println("Temperaturbereich: " + tempRange + " C");
    }
}

/*
 * ERWARTETE AUSGABE (wenn alle TODO-Aufgaben abgeschlossen sind):
 * ================================================
 * [MISSIONSTAG 22] TEMPERATURANALYSE
 * Frühe Temperatur: -58.4 C
 * Mittagstemperatur: -35.2 C
 * Abendtemperatur: -47.9 C
 * ---
 * Durchschnittstemperatur: -47.166666666666664 C
 * Temperaturbereich: 23.200000000000003 C
 *
 * HINWEIS: Die Dezimalstellen können aufgrund der Art und Weise, wie Computer
 * Gleitkommaarithmetik behandeln, leicht variieren. Das ist normal!
 */
