/**
 * Mars Rover Sensors - Lektion 1: Variables and Sensor Data
 *
 * This program demonstrates how to declare and use Variables to store
 * Sensor readings from a Marsrover. As a Mission engineer, you'll learn
 * to track Temperatur, Druck, and atmospheric composition data that
 * die Besatzung auf dem Roten Planeten sicher halten.
 *
 * Learning Objectives:
 * - Declare and initialize Variables
 * - Use different data types appropriately
 * - Perform basic arithmetic operations
 * - Format output for readability
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class MarsRoverSensors_Solution {

    /**
     * Main-Methode - Einstiegspunkt for the Mars Sensor monitoring program.
     * Demonstriert Variable Deklaration, Initialisierung, and formatted output.
     *
     * @param args Befehlszeilenargumente (nicht verwendet)
     */
    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSIONSMETADATEN
        // ===================================================================
        // The Mission day (Sol) tells us which day of the Mission we're on.
        // Marstage werden "Sols" genannt und sind etwas länger als Erdentage.
        // We use 'int' because Mission days are whole numbers (no decimals).
        int missionDay = 42;

        // Each Sensor on the rover has a unique identifier (ID) for tracking.
        // Wir verwenden 'String', um Textdaten wie Namen und Bezeichnungen zu speichern.
        String sensorId = "ROVER-TEMP-01";


        // ===================================================================
        // ABSCHNITT 2: UMWELTSENSORMESSUNGEN
        // ===================================================================
        // Mars surface Temperatur varies dramatically zwischen Tag und Nacht.
        // Die Temperatur kann zwischen -60°C to 20°C je nach Ort und Zeit liegen.
        // Wir verwenden 'double' für präzise Dezimalmessungen.
        double temperatureCelsius = -45.3;

        // Die Marsatmosphäre ist sehr dünn - about 0.6% of Earth's Druck.
        // Atmospheric Druck on Mars ranges from 600 to 700 Pascals (Pa).
        // Vergleich: Erde ~101.000 Pa auf Meereshöhe!
        double pressurePascals = 650.0;

        // Die Marsatmosphäre besteht hauptsächlich aus Kohlendioxid (CO₂).
        // CO₂ macht etwa 95-96% der Marsatmosphäre aus.
        // Wir verwenden 'double' für Prozentwerte, die Dezimalgenauigkeit benötigen.
        double co2LevelPercent = 95.2;


        // ===================================================================
        // ABSCHNITT 3: SENSOR-BETRIEBSSTATUS
        // ===================================================================
        // We track whether each Sensor is working correctly.
        // Ein 'boolean' kann nur true oder false sein - perfect for yes/no Status.
        // true = Sensor is operational, false = Sensor is offline
        boolean sensorOperational = true;


        // ===================================================================
        // ABSCHNITT 4: TEMPERATURBERECHNUNGEN
        // ===================================================================
        // Mars Temperatur changes throughout the day.
        // Let's calculate the average Temperatur from morning and afternoon readings.

        // Morning Temperatur reading (kurz nach Sonnenaufgang)
        double morningTemp = -48.5;

        // Afternoon Temperatur reading (wärmster Teil des Tages)
        double afternoonTemp = -42.1;

        // Berechne den Durchschnitt Temperatur for the day
        // WICHTIG: Wir dividieren durch 2.0 (nicht 2), um Dezimalgenauigkeit zu bewahren!
        // Mit 2.0 wird das Ergebnis ein double, nicht ein Integer.
        double avgTemperature = (morningTemp + afternoonTemp) / 2.0;


        // ===================================================================
        // ABSCHNITT 5: MISSIONSSTATUSBERICHT AUSGABE
        // ===================================================================
        // Display a comprehensive Sensor report in Mission control format.
        // This combines all our Variables into one readable Status line.

        System.out.println("[SOL " + missionDay + "] SENSOR REPORT: " +
                           "Temperature " + temperatureCelsius + " C | " +
                           "Pressure " + pressurePascals + " Pa | " +
                           "CO₂ " + co2LevelPercent + "% | " +
                           "Status: " + (sensorOperational ? "FUNKTIONSFÄHIG" : "OFFLINE"));

        // Der Ternär-Operator (? :) above funktioniert so:
        // If SensorOperational is true, print "FUNKTIONSFÄHIG"
        // If SensorOperational is false, print "OFFLINE"

        // Display the calculated daily average Temperatur
        System.out.println("Tägliche Durchschnittstemperatur: " + avgTemperature + " C");
    }
}
