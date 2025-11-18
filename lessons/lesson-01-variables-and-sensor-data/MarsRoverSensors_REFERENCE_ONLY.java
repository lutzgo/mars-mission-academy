/**
 * Mars Rover Sensoren - REFERENZIMPLEMENTIERUNG
 * Lektion 1: Variablen und Sensordaten
 *
 * HINWEIS: Dies ist ein Unterrichtsbeispiel. Untersuchen Sie diesen Code, um Konzepte zu lernen,
 * und führen Sie dann die Übungsdateien (Exercise01-04.java) aus, um zu üben!
 *
 * Dieses Programm zeigt, wie Sie Variablen deklarieren und verwenden, um
 * Sensormessungen von einem Mars-Rover zu speichern. Als Missionsflugingenieur lernen Sie,
 * Temperatur-, Druck- und Atmosphärenzusammensetzungsdaten zu verfolgen, die
 * die Besatzung auf dem Roten Planeten sicher halten.
 *
 * Lernziele:
 * - Variablen deklarieren und initialisieren
 * - Verschiedene Datentypen angemessen verwenden
 * - Grundlegende arithmetische Operationen durchführen
 * - Ausgabe zur Lesbarkeit formatieren
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverSensors_REFERENCE_ONLY {

    /**
     * Main method - Einstiegspunkt für das Mars-Sensor-Überwachungsprogramm.
     * Zeigt die Variablendeklaration, Initialisierung und formatierte Ausgabe.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSIONSMETADATEN
        // ===================================================================
        // Der Missionstag (Sol) zeigt uns, welcher Tag der Mission wir sind.
        // Marstage werden "Sols" genannt und sind etwas länger als Erdtage.
        // Wir verwenden 'int', weil Missionstage ganze Zahlen sind (keine Dezimalzahlen).
        int missionDay = 42;

        // Jeder Sensor auf dem Rover hat eine eindeutige Kennung (ID) zur Verfolgung.
        // Wir verwenden 'String', um Textdaten wie Namen und Beschriftungen zu speichern.
        String sensorId = "ROVER-TEMP-01";


        // ===================================================================
        // ABSCHNITT 2: UMWELTSENSORMESSUNGEN
        // ===================================================================
        // Die Marsbodentemperatur variiert dramatisch zwischen Tag und Nacht.
        // Die Temperatur kann je nach Ort und Zeit zwischen -60°C und 20°C liegen.
        // Wir verwenden 'double' für präzise Dezimalmessungen.
        double temperatureCelsius = -45.3;

        // Die Marsatmosphäre ist sehr dünn - etwa 0,6% des Erddrucks.
        // Der atmosphärische Druck auf dem Mars liegt zwischen 600 und 700 Pascal (Pa).
        // Vergleichen Sie dies mit Earths ~101.000 Pa auf Meereshöhe!
        double pressurePascals = 650.0;

        // Die Marsatmosphäre besteht hauptsächlich aus Kohlendioxid (CO₂).
        // CO₂ macht etwa 95-96% der Marsatmosphäre aus.
        // Wir verwenden 'double' für Prozentwerte, die Dezimalgenauigkeit benötigen.
        double co2LevelPercent = 95.2;


        // ===================================================================
        // ABSCHNITT 3: SENSORBETRIEBSSTATUS
        // ===================================================================
        // Wir verfolgten, ob jeder Sensor korrekt funktioniert.
        // Ein 'boolean' kann nur wahr oder falsch sein - perfekt für Ja/Nein-Status.
        // true = Sensor ist betriebsbereit, false = Sensor ist offline
        boolean sensorOperational = true;


        // ===================================================================
        // ABSCHNITT 4: TEMPERATURBERECHNUNGEN
        // ===================================================================
        // Die Marstemperatur ändert sich im Laufe des Tages.
        // Berechnen Sie die Durchschnittstemperatur aus den Messungen am Morgen und Nachmittag.

        // Temperaturmessung am Morgen (kurz nach Sonnenaufgang)
        double morningTemp = -48.5;

        // Temperaturmessung am Nachmittag (wärmster Teil des Tages)
        double afternoonTemp = -42.1;

        // Berechnen Sie die Durchschnittstemperatur (Mittel) für den Tag
        // WICHTIG: Wir teilen durch 2,0 (nicht 2), um die Dezimalgenauigkeit zu bewahren!
        // Die Verwendung von 2,0 stellt sicher, dass das Ergebnis ein Double ist, keine Ganzzahl.
        double avgTemperature = (morningTemp + afternoonTemp) / 2.0;


        // ===================================================================
        // ABSCHNITT 5: MISSIONSSTATUSBERICHT-AUSGABE
        // ===================================================================
        // Zeigen Sie einen umfassenden Sensorbericht im Missionssteuerungsformat an.
        // Dies kombiniert alle unsere Variablen in eine lesbare Statuszeile.

        System.out.println("[MISSIONSTAG " + missionDay + "] SENSORMELDUNG: " +
                           "Temperatur " + temperatureCelsius + " C | " +
                           "Druck " + pressurePascals + " Pa | " +
                           "CO₂ " + co2LevelPercent + "% | " +
                           "Status: " + (sensorOperational ? "BETRIEBSBEREIT" : "OFFLINE"));

        // Der ternäre Operator (? :) oben funktioniert so:
        // Wenn sensorOperational wahr ist, drucken Sie "BETRIEBSBEREIT"
        // Wenn sensorOperational falsch ist, drucken Sie "OFFLINE"

        // Zeigen Sie die berechnete tägliche Durchschnittstemperatur an
        System.out.println("Tägliche Durchschnittstemperatur: " + avgTemperature + " C");
    }
}
