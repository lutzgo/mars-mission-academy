/**
 * Übung 1: Grundlegende Variablendeklaration
 *
 * PROGRESSION: Dies ist Übung 1 von 4. Schließe diese Übung zuerst ab.
 *              Fahre danach mit Exercise02.java fort.
 *
 * Missionskontext: Als Mars-Missionsingenieur musst du kritische
 * Sensormesswerte speichern, um die Umgebung des Rovers zu überwachen. Diese Übung
 * trainiert die grundlegende Fähigkeit, Variablen zu deklarieren und zu initialisieren,
 * um verschiedene Datentypen zu speichern.
 *
 * Aufgabe: Vervollständige die Variablendeklarationen unten, um Mars-Sensordaten zu speichern.
 * Folge den TODO-Anweisungen sorgfältig und achte auf die Datentypen.
 *
 * Lernfokus:
 * - Syntax der Variablendeklaration
 * - Auswahl geeigneter Datentypen
 * - Initialisierung von Variablen mit Werten
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise01 {

    /**
     * Main-Methode - Übe das Deklarieren und Initialisieren von Variablen.
     *
     * @param args Kommandozeilenargumente (nicht verwendet)
     */
    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSIONS-METADATEN
        // ===================================================================
        // Missionstage sind ganze Zahlen (keine Dezimalstellen erforderlich).
        // Verwende 'int' für ganze Zahlen.

        // TODO: [Übung 1.1] Deklariere eine int-Variable namens 'missionDay' und setze sie auf 15


        // Sensor-IDs sind Textlabels zur Identifizierung von Geräten.
        // Verwende 'String' für Textdaten.

        // TODO: [Übung 1.2] Deklariere eine String-Variable namens 'sensorId' und setze sie auf "TEMP-ALPHA"



        // ===================================================================
        // ABSCHNITT 2: UMWELTSENSOR-MESSWERTE
        // ===================================================================
        // Temperaturmessungen benötigen Dezimalpräzision.
        // Verwende 'double' für Zahlen mit Dezimalstellen.

        // TODO: [Übung 1.3] Deklariere eine double-Variable namens 'temperature' und setze sie auf -52.7


        // Auch der atmosphärische Druck erfordert Dezimalpräzision.

        // TODO: [Übung 1.4] Deklariere eine double-Variable namens 'pressure' und setze sie auf 620.5


        // CO₂-Werte werden als Prozentsätze mit Dezimalpräzision gemessen.

        // TODO: [Übung 1.5] Deklariere eine double-Variable namens 'co2Level' und setze sie auf 96.1



        // ===================================================================
        // AUSGABEABSCHNITT (VORGEGEBEN - NICHT ÄNDERN)
        // ===================================================================
        // Dieser Abschnitt gibt deine Variablen aus, um zu überprüfen, ob sie korrekt deklariert sind.
        // Sobald du die TODOs oben vervollständigst, werden die Sensormesswerte angezeigt.

        System.out.println("Missionstag: " + missionDay);
        System.out.println("Sensor-ID: " + sensorId);
        System.out.println("Temperatur: " + temperature + " C");
        System.out.println("Druck: " + pressure + " Pa");
        System.out.println("CO2-Wert: " + co2Level + "%");
    }
}

/*
 * ERWARTETE AUSGABE (wenn alle TODOs vervollständigt sind):
 * =========================================================
 * Missionstag: 15
 * Sensor-ID: TEMP-ALPHA
 * Temperatur: -52.7 C
 * Druck: 620.5 Pa
 * CO2-Wert: 96.1%
 */
