/**
 * Übung 3: Ausgabeformatierung
 *
 * PROGRESSION: Dies ist Übung 3 von 4. Beenden Sie zunächst Exercise02.java.
 *              Fahren Sie dann mit Exercise04_Extension.java fort.
 *
 * Mission Context: Die Mission Control erhält täglich Hunderte von Sensormeldungen.
 * Um die Datenanalyse effizient zu gestalten, müssen alle Meldungen einem standardisierten
 * Format folgen. Ihre Aufgabe ist es, die Sensormessungen in einen professionellen
 * Missionsgebundenen Statusbericht zu formatieren, den Ingenieure schnell lesen und verstehen können.
 *
 * Task: Erstellen Sie einen umfassenden formatierten Sensorbericht unter Verwendung von String-Verkettung.
 * Achten Sie besonders auf Abstände, Symbole (Rohre |, Klammern []) und Einheiten.
 *
 * Learning Focus:
 * - String-Verkettung mit dem +-Operator
 * - Erstellen von formatierten Ausgabezeichenfolgen
 * - Achtsamkeit auf Details bei Abstände und Symbolen
 * - Erstellen von professionell aussehenden Meldungen
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise03 {

    /**
     * Main method - Üben Sie die Formatierung von Ausgabezeichenfolgen.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: SENSORDATEN (BEREITGESTELLT)
        // ===================================================================
        // Alle Sensormessungen wurden erfasst und in Variablen gespeichert.
        // Ihre Aufgabe ist es, sie in einen professionellen Bericht zu formatieren.

        int missionDay = 38;
        String sensorId = "ROVER-ENV-01";
        double temperature = -43.7;
        double pressure = 665.0;
        double co2Level = 95.8;
        boolean sensorOperational = true;


        // ===================================================================
        // ABSCHNITT 2: FORMATIEREN SIE EINEN MISSIONSGEBUNDENEN STATUSBERICHT
        // ===================================================================
        // Mission Control erfordert dieses spezifische Format:
        //
        // [MISSIONSTAG 38] SENSORMELDUNG: Temperatur -43.7 C | Druck 665.0 Pa | CO2 95.8% | Status: BETRIEBSBEREIT
        //
        // Wichtige Formatierungsanforderungen:
        // - Missionstag in Klammern: [MISSIONSTAG 38]
        // - Abschnittsbeschriftung: SENSORMELDUNG:
        // - Datenfelder durch Rohre mit Leerzeichen getrennt: " | "
        // - Jedes Feldformat: Beschriftung Wert Einheit
        // - Status zeigt "BETRIEBSBEREIT" oder "OFFLINE" basierend auf boolesch
        //
        // Verwenden Sie den ternären Operator für Status: (sensorOperational ? "BETRIEBSBEREIT" : "OFFLINE")
        // Dies prüft, ob das boolesch wahr ist (BETRIEBSBEREIT) oder falsch (OFFLINE)

        // TODO: [Übung 3.1] Erstellen Sie einen formatierten Sensorbericht mit System.out.println()
        // Kombinieren Sie alle obigen Variablen in eine Ausgabezeile, die dem angezeigten Format entspricht
        // Beginnen Sie mit: System.out.println("[MISSIONSTAG " + missionDay + "] SENSORMELDUNG: " + ...
        // Fahren Sie fort, indem Sie jede Sensormessung mit angemessenen Beschriftungen und Trennzeichen hinzufügen
        // Endet mit: ... + "Status: " + (sensorOperational ? "BETRIEBSBEREIT" : "OFFLINE"));






        // ===================================================================
        // ABSCHNITT 3: SENSERKENNUNGS-LINIE FORMATIEREN
        // ===================================================================
        // Fügen Sie eine zweite Zeile hinzu, die die Sensor-ID zur Nachverfolgung zeigt
        //
        // Erwartetes Format: Sensor ID: ROVER-ENV-01

        // TODO: [Übung 3.2] Erstellen Sie eine formatierte Sensor-ID-Zeile
        // Verwenden Sie System.out.println(), um "Sensor ID: " gefolgt von der sensorId-Variable anzuzeigen



    }
}

/*
 * ERWARTETE AUSGABE (wenn alle TODO-Aufgaben abgeschlossen sind):
 * ================================================
 * [MISSIONSTAG 38] SENSORMELDUNG: Temperatur -43.7 C | Druck 665.0 Pa | CO2 95.8% | Status: BETRIEBSBEREIT
 * Sensor ID: ROVER-ENV-01
 *
 * WICHTIG: Stellen Sie sicher, dass Ihre Ausgabe genau dem oben angezeigten Format entspricht!
 * - Überprüfen Sie Abstände um die Rohre: " | " (Leerzeichen, Rohr, Leerzeichen)
 * - Überprüfen Sie Abstände in Klammern: [MISSIONSTAG 38] nicht [MISSIONSTAG38]
 * - Überprüfen Sie Beschriftungen: "Temperatur" nicht "Temp", "CO2" nicht "CO₂"
 * - Überprüfen Sie Status-Schreibweise: "BETRIEBSBEREIT" nicht "Betriebsbereit"
 */
