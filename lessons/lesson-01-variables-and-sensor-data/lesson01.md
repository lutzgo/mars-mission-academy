# Lektion 1: Variablen und Sensordaten

================================================================================
     MARS-MISSION-PROGRAMMIERAKADEMIE - LEKTION 01: VARIABLEN
================================================================================
        [o==o]              SOL 1-30 (30 SOLS)
================================================================================

## Überblick

Willkommen zu deiner ersten Lektion in der Mars-Mission-Programmierakademie! In dieser praxisorientierten Lektion lernst du, wie man Variablen verwendet, um kritische Sensordaten von einem Mars-Rover zu speichern und zu verarbeiten. Am Ende wirst du in der Lage sein, Variablen zu deklarieren, Berechnungen durchzuführen und professionelle Missionsberichte zu erstellen - alles während du die raue Mars-Umgebung durch Code erkundest.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Missionskontext

Du bist ein Mars-Missionsingenieur, der für die Überwachung wichtiger Umweltdaten vom Rover verantwortlich ist. Das Überleben der Besatzung hängt von deiner Fähigkeit ab, Temperatur, Atmosphärendruck und CO₂-Werte genau zu verfolgen. Jede Sensormessung, die du verarbeitest, hilft Wissenschaftlern, kritische Entscheidungen über die Sicherheit der Besatzung und Missionsoperationen auf dem Roten Planeten zu treffen.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Wie du diese Lektion abschließt

Folge diesem Ablauf, um das Beste aus Lektion 1 herauszuholen:

### Schritt 1: Lies die Konzepte

Beginne damit, den Abschnitt "Variablen und Datentypen verstehen" unten zu lesen, um die grundlegenden Konzepte zu lernen.

### Schritt 2: Studiere den Referenzcode

Überprüfe das vollständige Beispiel `MarsRoverSensors_REFERENCE_ONLY.java`, um alle Konzepte in Aktion zu sehen. Dies ist ein Lehrbeispiel - studiere es, aber bearbeite es nicht!

### Schritt 3: Absolviere die Übungen der Reihe nach

Arbeite die Übungen sequenziell durch. Jede baut auf der vorherigen auf:

**Übung 1: Grundlegende Variablendeklaration** (Niedrige Schwierigkeit)
- Datei: `Exercise01.java`
- Fokus: Deklaration von Variablen mit korrekten Datentypen
- Zeit: 10-15 Minuten

**Übung 2: Einfache Berechnungen** (Mittlere Schwierigkeit)
- Datei: `Exercise02.java`
- Fokus: Arithmetische Operationen und Berechnungen
- Zeit: 15-20 Minuten
- Voraussetzung: Schließe zuerst Übung 1 ab

**Übung 3: Ausgabeformatierung** (Mittlere bis hohe Schwierigkeit)
- Datei: `Exercise03.java`
- Fokus: String-Konkatenation und professionelle Formatierung
- Zeit: 20-25 Minuten
- Voraussetzung: Schließe zuerst Übungen 1-2 ab

**Übung 4: Erweiterungsherausforderung** (Hohe Schwierigkeit - Optional)
- Datei: `Exercise04_Extension.java`
- Fokus: Kreative Anwendung aller Konzepte
- Zeit: 30-60 Minuten
- Voraussetzung: Schließe zuerst Übungen 1-3 ab

### Schritt 4: Überprüfe deine Arbeit

Nach dem Abschluss jeder Übung:
1. Führe deinen Code aus und vergleiche die Ausgabe mit den erwarteten Ergebnissen
2. Wenn korrekt, gehe zur nächsten Übung
3. Wenn du feststeckst, überprüfe die Referenzimplementierung auf Muster
4. Überprüfe Lösungsdateien erst, nachdem du die Übung selbst versucht hast

### Schritt 5: Beantworte Reflexionsfragen

Teste dein konzeptionelles Verständnis mit den Reflexionsfragen am Ende dieses Dokuments.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Verweis auf Algorithmen.pdf

> **Verweis:** Diese Lektion entspricht den Abschnitten 2.1-2.3 in Algorithmen.pdf und behandelt Variablen und grundlegende Datentypen. Verwende das PDF als ergänzende Ressource, um die hier präsentierten Konzepte zu vertiefen.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Variablen und Datentypen verstehen

### Was sind Variablen?

**Variablen** sind benannte Container, die Daten im Speicher deines Programms speichern. Denke an sie wie beschriftete Boxen, in die du verschiedene Arten von Informationen legen kannst. Genau wie du eine Box mit "Temperatur" beschriften würdest, um Thermometermessungen zu speichern, erstellst du eine Variable namens `temperatureCelsius`, um Temperaturwerte in deinem Code zu speichern.


[ASCII-Diagramm-Beschreibung: Drei Variablen-Speicherboxen zeigen die drei Komponenten einer Variable - Name, Datentyp und Wert - mit Mars-Missions-Beispielen.]

Variablenname    Datentyp         Wert
+-------------+  +-----------+  +------------+
| temperature |  |   double  |  |   -42,5    |
+-------------+  +-----------+  +------------+

+-------------+  +-----------+  +------------+
|  solNumber  |  |    int    |  |    135     |
+-------------+  +-----------+  +------------+

+-------------+  +-----------+  +------------+
|  missionID  |  |  String   |  | "MARS-01"  |
+-------------+  +-----------+  +------------+

**Beschriftung:** Jede Variable hat drei Komponenten: einen beschreibenden Namen, einen Datentyp, der bestimmt, welche Art von Daten sie speichern kann, und den tatsächlichen Wert, den sie enthält.


### Warum unterschiedliche Datentypen?

Java erfordert, dass du angibst, welchen **Typ** von Daten jede Variable enthalten wird. Dies dient drei wichtigen Zwecken:

1. **Präzision** - Verschiedene Typen speichern Daten mit unterschiedlichen Genauigkeitsgraden
2. **Effizienz** - Java kann die Speichernutzung optimieren, wenn es den Datentyp kennt
3. **Bedeutung** - Der Datentyp kommuniziert die Absicht und Verwendung der Variable

### Datentypen-Überblick

Hier sind die Datentypen, die du in dieser Lektion verwenden wirst, mit Mars-Missions-Beispielen:

| Datentyp | Zweck | Beispielwerte | Mars-Missions-Anwendungsfall |
|-----------|---------|----------------|----------------------|
| `int` | Ganzzahlen (keine Dezimalstellen) | `42`, `-15`, `0` | Missionstag (Sol-Nummer), Sensorzahl |
| `double` | Dezimalzahlen (hohe Präzision) | `-45,3`, `650,0`, `95,2` | Temperatur (°C), Druck (Pa), CO₂-Prozentsatz |
| `String` | Textdaten | `"ROVER-TEMP-01"`, `"Mars"` | Sensor-ID, Standortbezeichnungen |
| `boolean` | Wahr/Falsch-Werte | `true`, `false` | Sensor-Betriebsstatus (funktionierend/offline) |


[ASCII-Diagramm-Beschreibung: Datentyp-Vergleichstabelle zeigt Typname, Bereich, Beispielwerte und Mars-Missions-Anwendungsfälle für int, double, boolean und String-Typen.]

+----------+----------------------+------------------+--------------------+
| Typ      | Bereich              | Beispiele        | Mars-Missions-     |
|          |                      |                  | Verwendung         |
+----------+----------------------+------------------+--------------------+
| int      | -2,1B bis 2,1B       | 42, -15, 0       | Sol-Nummern,       |
|          | (Ganzzahlen)         |                  | Sensorzahlen       |
+----------+----------------------+------------------+--------------------+
| double   | ±4,9E-324 bis        | -45,3; 650,0;    | Temperatur,        |
|          | ±1,8E+308            | 95,2             | Druck, CO2         |
|          | (Dezimalzahlen)      |                  |                    |
+----------+----------------------+------------------+--------------------+
| boolean  | true oder false      | true, false      | Sensorstatus,      |
|          | (nur 2 Werte)        |                  | Systemprüfungen    |
+----------+----------------------+------------------+--------------------+
| String   | Textsequenzen        | "ROVER-TEMP-01", | Sensor-IDs,        |
|          | (beliebige Länge)    | "Mars"           | Standortbezeich-   |
|          |                      |                  | nungen             |
+----------+----------------------+------------------+--------------------+

**Beschriftung:** Jeder Datentyp dient einem bestimmten Zweck. Verwende int für Zählungen und Ganzzahlen, double für präzise Messungen, boolean für Ja/Nein-Werte und String für Text.


### Zuweisungsoperations-Ablauf


[ASCII-Diagramm-Beschreibung: Visuelles Flussdiagramm, das zeigt, wie der Zuweisungsoperator einen Wert in einer Variable speichert, und den Rechts-nach-Links-Ablauf der Zuweisung demonstriert.]

Zuweisung: temperature = -42,5;

      -42,5  ----------------->  [temperature]
     (Wert)      (=)           (Variablenbox)

Schritt 1: Werte rechte Seite aus       -42,5
Schritt 2: Zuweisungsoperator    =     (speichert Wert)
Schritt 3: Speichere in Variable        temperature enthält jetzt -42,5

**Beschriftung:** Der Zuweisungsoperator (=) nimmt den Wert auf der rechten Seite und speichert ihn in der Variable auf der linken Seite. Denke daran als "temperature bekommt den Wert -42,5", nicht "temperature ist gleich -42,5".


### String-Konkatenation


[ASCII-Diagramm-Beschreibung: Diagramm zeigt, wie der +-Operator Strings zusammenfügt, mit mehreren Beispielen, die String-Konkatenation demonstrieren.]

String-Konkatenation: Strings mit dem +-Operator verbinden

Beispiel 1:  "Mars " + "Mission"  -->  "Mars Mission"
             -------   --------        --------------
            (string1)  (string2)       (kombiniert)

Beispiel 2:  "Sol " + 42  -->  "Sol 42"
             -----   --        ------
           (string) (int)     (Ergebnis)
                     ^
                     |
           (int automatisch in String konvertiert)

Beispiel 3:  "Temp: " + -42,5 + " C"  -->  "Temp: -42,5 C"
             --------   -----   ----       ---------------
            (string1) (double) (string2)   (volles Ergebnis)

**Beschriftung:** Der +-Operator verbindet Strings und konvertiert Zahlen automatisch in Strings. Dies ist wichtig für die Erstellung lesbarer Ausgabemeldungen.


### Realistische Mars-Sensor-Wertebereiche

Wenn du mit Mars-Sensordaten arbeitest, verwende diese wissenschaftlich genauen Bereiche:

| Sensortyp | Datentyp | Realistischer Bereich | Einheit |
|-------------|-----------|-----------------|------|
| Temperatur | `double` | -60 bis 20 | °C |
| Atmosphärendruck | `double` | 600 bis 700 | Pa (Pascal) |
| CO₂-Gehalt | `double` | 95 bis 96 | % |
| Missionstag (Sol) | `int` | 1 bis 100+ | sol |
| Sensor-ID | `String` | z.B. "ROVER-TEMP-01" | - |
| Sensorstatus | `boolean` | true (funktionierend) / false (offline) | - |

**Zum Kontext:** Der Mars-Atmosphärendruck beträgt etwa 0,6% des Erddrucks (~101.000 Pa auf Meereshöhe). Die dünne Atmosphäre besteht hauptsächlich aus CO₂, was den Mars zu einer herausfordernden Umgebung für menschliche Erkundung macht!

### Benennungskonventionen für Variablen

Befolge diese Benennungsregeln, um klaren, professionellen Code zu schreiben:

- **Verwende camelCase** - Erstes Wort kleingeschrieben, großgeschriebenes Anfangszeichen für jedes nachfolgende Wort: `temperatureCelsius`, `pressurePascals`, `co2Level`
- **Sei beschreibend** - Verwende aussagekräftige Namen, die erklären, was die Variable speichert
- **Füge Einheiten hinzu, wenn hilfreich** - `temperatureCelsius` ist klarer als nur `temp`
- **Vermeide Abkürzungen** - Außer für Standardabkürzungen wie `co2` (Kohlendioxid)

**Gute Variablennamen:**
```java
int missionDay = 42;
double temperatureCelsius = -45.3;
String sensorId = "ROVER-TEMP-01";
```

**Schlechte Variablennamen (vermeide diese):**
```java
int d = 42;              // Was bedeutet 'd'?
double t = -45.3;        // Zu vage
String s = "ROVER-TEMP-01"; // Nicht beschreibend
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Vollständiges Codebeispiel: Mars-Rover-Sensoren (nur Referenz)

**Hinweis:** Diese vollständige Referenzimplementierung ist als `MarsRoverSensors_REFERENCE_ONLY.java` gespeichert. Studiere dieses Beispiel, um die Konzepte zu verstehen, aber vervollständige deine Übungen in den separaten Übungsdateien!

Hier ist ein vollständiges Programm, das alle Konzepte in dieser Lektion demonstriert. Studiere, wie jeder Datentyp verwendet wird und warum:

```java
/**
 * Mars-Rover-Sensoren - REFERENZIMPLEMENTIERUNG
 * Lektion 1: Variablen und Sensordaten
 *
 * HINWEIS: Dies ist ein Lehrbeispiel. Studiere diesen Code, um Konzepte zu lernen,
 * und vervollständige dann die Übungsdateien (Exercise01-04.java) zum Üben!
 *
 * Dieses Programm demonstriert, wie man Variablen deklariert und verwendet, um
 * Sensormessungen von einem Mars-Rover zu speichern. Als Missionsingenieur lernst du,
 * Temperatur-, Druck- und Atmosphärenzusammensetzungsdaten zu verfolgen, die
 * die Besatzung auf dem Roten Planeten sicher halten.
 *
 * Lernziele:
 * - Variablen deklarieren und initialisieren
 * - Verschiedene Datentypen angemessen verwenden
 * - Grundlegende arithmetische Operationen durchführen
 * - Ausgabe für Lesbarkeit formatieren
 *
 * @author Mars-Mission-Programmierakademie
 * @version 1.0
 */
public class MarsRoverSensors_REFERENCE_ONLY {

    /**
     * Main-Methode - Einstiegspunkt für das Mars-Sensor-Überwachungsprogramm.
     * Demonstriert Variablendeklaration, Initialisierung und formatierte Ausgabe.
     *
     * @param args Kommandozeilenargumente (nicht verwendet)
     */
    public static void main(String[] args) {

        // ===================================================================
        // ABSCHNITT 1: MISSIONS-METADATEN
        // ===================================================================
        // Der Missionstag (Sol) sagt uns, an welchem Tag der Mission wir sind.
        // Mars-Tage werden "Sols" genannt und sind etwas länger als Erdtage.
        // Wir verwenden 'int', weil Missionstage Ganzzahlen sind (keine Dezimalstellen).
        int missionDay = 42;

        // Jeder Sensor auf dem Rover hat eine eindeutige Kennung (ID) zur Verfolgung.
        // Wir verwenden 'String', um Textdaten wie Namen und Bezeichnungen zu speichern.
        String sensorId = "ROVER-TEMP-01";


        // ===================================================================
        // ABSCHNITT 2: UMWELT-SENSORMESSUNGEN
        // ===================================================================
        // Die Mars-Oberflächentemperatur variiert dramatisch zwischen Tag und Nacht.
        // Die Temperatur kann zwischen -60°C und 20°C liegen, abhängig von Standort und Zeit.
        // Wir verwenden 'double' für präzise Dezimalmessungen.
        double temperatureCelsius = -45.3;

        // Die Mars-Atmosphäre ist sehr dünn - etwa 0,6% des Erddrucks.
        // Der Atmosphärendruck auf dem Mars liegt zwischen 600 und 700 Pascal (Pa).
        // Vergleiche dies mit etwa 101.000 Pa der Erde auf Meereshöhe!
        double pressurePascals = 650.0;

        // Die Mars-Atmosphäre besteht hauptsächlich aus Kohlendioxid (CO₂).
        // CO₂ macht etwa 95-96% der Mars-Atmosphäre aus.
        // Wir verwenden 'double' für Prozentwerte, die Dezimalpräzision benötigen.
        double co2LevelPercent = 95.2;


        // ===================================================================
        // ABSCHNITT 3: SENSOR-BETRIEBSSTATUS
        // ===================================================================
        // Wir verfolgen, ob jeder Sensor korrekt funktioniert.
        // Ein 'boolean' kann nur true oder false sein - perfekt für Ja/Nein-Status.
        // true = Sensor ist funktionsfähig, false = Sensor ist offline
        boolean sensorOperational = true;


        // ===================================================================
        // ABSCHNITT 4: TEMPERATURBERECHNUNGEN
        // ===================================================================
        // Die Mars-Temperatur ändert sich im Laufe des Tages.
        // Lass uns die Durchschnittstemperatur aus Morgen- und Nachmittagsmessungen berechnen.

        // Morgentemperaturmessung (kurz nach Sonnenaufgang)
        double morningTemp = -48.5;

        // Nachmittagstemperaturmessung (wärmster Teil des Tages)
        double afternoonTemp = -42.1;

        // Berechne die durchschnittliche (mittlere) Temperatur für den Tag
        // WICHTIG: Wir teilen durch 2.0 (nicht 2), um Dezimalpräzision zu behalten!
        // Die Verwendung von 2.0 stellt sicher, dass das Ergebnis ein double ist, kein Integer.
        double avgTemperature = (morningTemp + afternoonTemp) / 2.0;


        // ===================================================================
        // ABSCHNITT 5: MISSIONS-STATUSBERICHT-AUSGABE
        // ===================================================================
        // Zeige einen umfassenden Sensorbericht im Missionskontrollformat an.
        // Dies kombiniert alle unsere Variablen in einer lesbaren Statuszeile.

        System.out.println("[SOL " + missionDay + "] SENSORBERICHT: " +
                           "Temperatur " + temperatureCelsius + " C | " +
                           "Druck " + pressurePascals + " Pa | " +
                           "CO₂ " + co2LevelPercent + "% | " +
                           "Status: " + (sensorOperational ? "FUNKTIONSFÄHIG" : "OFFLINE"));

        // Der ternäre Operator (? :) oben funktioniert so:
        // Wenn sensorOperational true ist, gib "FUNKTIONSFÄHIG" aus
        // Wenn sensorOperational false ist, gib "OFFLINE" aus

        // Zeige die berechnete tägliche Durchschnittstemperatur an
        System.out.println("Tägliche Durchschnittstemperatur: " + avgTemperature + " C");
    }
}
```

### Code-Erklärung

Lass uns die Schlüsselkonzepte aufschlüsseln, die in diesem Code demonstriert werden:

#### Variablendeklaration und Initialisierung

```java
int missionDay = 42;
```
- **`int`** - Der Datentyp (Ganzzahlen)
- **`missionDay`** - Der Variablenname (mit camelCase)
- **`=`** - Der Zuweisungsoperator
- **`42`** - Der Anfangswert
- **`;`** - Anweisungsabschluss (erforderlich!)

#### Datentypauswahl

- **`int missionDay = 42;`** - Verwende `int` für Ganzzahlen wie Tageszählungen
- **`double temperatureCelsius = -45.3;`** - Verwende `double` für präzise Messungen mit Dezimalstellen
- **`String sensorId = "ROVER-TEMP-01";`** - Verwende `String` für Text (beachte die Anführungszeichen!)
- **`boolean sensorOperational = true;`** - Verwende `boolean` für Ja/Nein-, Wahr/Falsch-Werte

#### Arithmetische Operationen

```java
double avgTemperature = (morningTemp + afternoonTemp) / 2.0;
```
- Klammern stellen sicher, dass Addition vor Division erfolgt
- **Verwende `2.0` anstelle von `2`**, um Dezimalpräzision zu erhalten
- Das Ergebnis wird in einer neuen `double`-Variable gespeichert

#### String-Konkatenation

```java
System.out.println("Temperatur " + temperatureCelsius + " C");
```
- Der `+`-Operator kombiniert (konkateniert) Strings und Variablen
- Variablen werden automatisch in Text konvertiert, wenn sie mit Strings kombiniert werden
- Ergebnis: `Temperatur -45,3 C`

#### Der ternäre Operator

```java
(sensorOperational ? "FUNKTIONSFÄHIG" : "OFFLINE")
```
- Format: `(Bedingung ? WertWennWahr : WertWennFalsch)`
- Wenn `sensorOperational` `true` ist, verwende "FUNKTIONSFÄHIG"
- Wenn `sensorOperational` `false` ist, verwende "OFFLINE"
- Eine kompakte Möglichkeit, zwischen zwei Werten basierend auf einem boolean zu wählen

### Erwartete Ausgabe

Wenn du dieses Programm ausführst, solltest du sehen:

```
[SOL 42] SENSORBERICHT: Temperatur -45,3 C | Druck 650,0 Pa | CO₂ 95,2% | Status: FUNKTIONSFÄHIG
Tägliche Durchschnittstemperatur: -45,3 C
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Geführte Übungen

Jetzt bist du dran! Vervollständige diese Übungen, um das Gelernte zu üben. Jede Übung baut auf der vorherigen auf und steigert sich allmählich in der Schwierigkeit.

### Übung 1: Grundlegende Variablendeklaration

**Schwierigkeit:** Niedrig
**Fokus:** Variablendeklarationssyntax, Auswahl geeigneter Datentypen
**Datei:** `Exercise01.java`

**Aufgabe:** Vervollständige die Variablendeklarationen, um Mars-Sensordaten zu speichern. Diese Übung bietet umfangreiche Unterstützung mit TODO-Markierungen, die genau zeigen, wo du deinen Code hinzufügen sollst.

**Was du üben wirst:**
- Deklaration von `int`-, `double`- und `String`-Variablen
- Initialisierung von Variablen mit spezifischen Werten
- Verwendung der richtigen Syntax (Datentyp, Name, Zuweisung, Semikolon)

**Zu vervollständigende TODO-Markierungen:**
1. Deklariere `int missionDay` und setze es auf `15`
2. Deklariere `String sensorId` und setze es auf `"TEMP-ALPHA"`
3. Deklariere `double temperature` und setze es auf `-52.7`
4. Deklariere `double pressure` und setze es auf `620.5`
5. Deklariere `double co2Level` und setze es auf `96.1`

**Erwartete Ausgabe:**
```
Mission Day: 15
Sensor ID: TEMP-ALPHA
Temperature: -52,7 C
Pressure: 620,5 Pa
CO2 Level: 96,1%
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Übung 2: Einfache Berechnungen

**Schwierigkeit:** Mittel
**Fokus:** Arithmetische Operationen, Berechnung von Durchschnitten und Bereichen
**Datei:** `Exercise02.java`

**Aufgabe:** Verarbeite mehrere Temperaturmessungen durch Berechnung der Durchschnittstemperatur und des Temperaturbereichs. Diese Übung bietet die Struktur, erfordert aber, dass du die Berechnungsformeln schreibst.

**Was du üben wirst:**
- Addition mehrerer Variablen
- Division zur Berechnung von Durchschnitten (denk daran, `3.0` zu verwenden, nicht `3`!)
- Subtraktion zur Ermittlung von Bereichen (max - min)
- Verständnis von Dezimalpräzision in Berechnungen

**Zu vervollständigende TODO-Markierungen:**
1. Berechne den Durchschnitt von drei Temperaturmessungen: `morningTemp`, `noonTemp`, `eveningTemp`
2. Berechne den Temperaturbereich (Differenz zwischen wärmster und kältester)

**Hinweise:**
- Durchschnittsformel: `(wert1 + wert2 + wert3) / 3.0`
- Bereichsformel: `maxWert - minWert`
- Schau dir die Temperaturwerte an, um zu identifizieren, welche die wärmste (Mittag) und kälteste (Morgen) ist

**Erwartete Ausgabe:**
```
[SOL 22] TEMPERATURANALYSE
Morgentemperatur: -58,4 C
Mittagstemperatur: -35,2 C
Abendtemperatur: -47,9 C
---
Durchschnittstemperatur: -47,166666666666664 C
Temperaturbereich: 23,200000000000003 C
```

**Hinweis:** Die langen Dezimalstellen sind normal! Computer handhaben Gleitkommaarithmetik auf diese Weise.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Übung 3: Ausgabeformatierung

**Schwierigkeit:** Mittel-Hoch
**Fokus:** String-Konkatenation, professionelle Berichtsformatierung
**Datei:** `Exercise03.java`

**Aufgabe:** Formatiere Sensormessungen in einen missionsartigen Statusbericht, der genau dem Format entspricht, das von der Missionskontrolle verwendet wird. Achte sorgfältig auf Abstände, Symbole und Bezeichnungen.

**Was du üben wirst:**
- String-Konkatenation mit dem `+`-Operator
- Kombination mehrerer Variablen in formatierter Ausgabe
- Liebe zum Detail (Abstände um Pipes, Klammern, Bezeichnungen)
- Verwendung des ternären Operators für Statusanzeige

**Zu vervollständigende TODO-Markierungen:**
1. Erstelle einen umfassenden Sensorbericht in diesem Format:
   `[SOL 38] SENSORBERICHT: Temperatur -43,7 C | Druck 665,0 Pa | CO2 95,8% | Status: FUNKTIONSFÄHIG`
2. Erstelle eine Sensor-ID-Zeile in diesem Format:
   `Sensor ID: ROVER-ENV-01`

**Formatierungsanforderungen:**
- Sol-Nummer in Klammern: `[SOL 38]`
- Pipe-Trennzeichen mit Leerzeichen: ` | ` (Leerzeichen-Pipe-Leerzeichen)
- Jedes Feld: `Bezeichnung Wert Einheit`
- Status verwendet ternären Operator: `(sensorOperational ? "FUNKTIONSFÄHIG" : "OFFLINE")`

**Erwartete Ausgabe:**
```
[SOL 38] SENSORBERICHT: Temperatur -43,7 C | Druck 665,0 Pa | CO2 95,8% | Status: FUNKTIONSFÄHIG
Sensor ID: ROVER-ENV-01
```

**Wichtig:** Deine Ausgabe muss **genau** übereinstimmen! Überprüfe Abstände, Großschreibung und Symbole sorgfältig.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Übung 4: Erweiterungsherausforderung (Optional)

**Schwierigkeit:** Hoch
**Fokus:** Unabhängige Anwendung von Konzepten, Kreativität
**Datei:** `Exercise04_Extension.java`

**Aufgabe:** Dies ist eine offene Herausforderung mit minimaler Anleitung. Erweitere das Sensor-Überwachungssystem des Rovers durch Hinzufügen neuer Funktionen. Wähle 2-3 Herausforderungen oder versuche alle!

**Herausforderungsoptionen:**
1. **Füge 3+ neue Sensortypen hinzu** - Erwäge: Strahlungswerte, Luftfeuchtigkeit, Windgeschwindigkeit, UV-Index, Staubkonzentration, Solarenergie, seismische Aktivität
2. **Implementiere Mehrtages-Berichterstattung** - Speichere und zeige Daten für 2-3 verschiedene Sols an
3. **Füge komplexe Berechnungen hinzu** - Tägliche Trends, Unterschiede zwischen Tagen, Mehrtages-Durchschnitte
4. **Erstelle aufwendige Berichte** - Mehrere Abschnitte, Überschriften, Trennlinien
5. **Verfolge mehrere Sensorstatus** - Verwende boolean-Flags für verschiedene Sensoren
6. **Berechne abgeleitete Metriken** - Bewohnbarkeitswerte, Korrelationen zwischen Sensoren

**Vorschläge für neue Sensortypen:**

| Sensortyp | Datentyp | Realistischer Bereich | Einheit |
|-------------|-----------|-----------------|------|
| Strahlungswert | `double` | 0,0 bis 0,3 | mSv/Tag |
| Luftfeuchtigkeit | `double` | 0,0 bis 0,1 | % |
| Windgeschwindigkeit | `double` | 0 bis 30 | m/s |
| UV-Index | `double` | 1,0 bis 9,0 | Index |
| Staubkonzentration | `double` | 0,0 bis 100,0 | μg/m³ |
| Solarenergie | `double` | 0,0 bis 100,0 | % Batterie |
| Seismische Aktivität | `double` | 0,0 bis 5,0 | Magnitude |

**Richtlinien:**
- Bleibe im Lektionsumfang (noch keine Arrays, Schleifen oder Bedingungen)
- Verwende nur die behandelten Datentypen: `int`, `double`, `String`, `boolean`
- Sei kreativ, aber behalte wissenschaftlichen Realismus bei
- Formatiere deine Ausgabe professionell

**Erweiterte Ziele für fortgeschrittene Schüler:**
- Erstelle einen "Datenqualitätsbericht", der funktionsfähige Sensoren zeigt
- Berechne prozentuale Änderungen zwischen Tagen
- Erstelle umfassende Mehrfach-Sol-Missionszusammenfassungen
- Füge Sensor-Kalibrierungsdaten hinzu (Offset-Werte, Genauigkeitsbewertungen)
- Erstelle verschiedene Berichtsformate (Zusammenfassung vs. detailliert)

**Beispielausgabe (deine Kreativität kann variieren):**
```
================================================
[SOL 10] UMFASSENDER UMWELTBERICHT
================================================
Temperatur: -45,3 C | Druck: 650 Pa | CO2: 95,2%
Strahlung: 0,15 mSv/Tag | UV-Index: 4,5
Windgeschwindigkeit: 12,3 m/s | Luftfeuchtigkeit: 0,03%
Solarenergie: 78,5% | Alle Sensoren: FUNKTIONSFÄHIG
================================================
[SOL 11] UMFASSENDER UMWELTBERICHT
================================================
Temperatur: -43,1 C | Druck: 655 Pa | CO2: 95,3%
Strahlung: 0,14 mSv/Tag | UV-Index: 4,8
Windgeschwindigkeit: 8,7 m/s | Luftfeuchtigkeit: 0,04%
Solarenergie: 82,1% | Alle Sensoren: FUNKTIONSFÄHIG
================================================
MEHRTAGES-ANALYSE:
Temperaturänderung: +2,2 C (Erwärmungstrend)
Durchschnittliche Solarenergie: 80,3%
================================================
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Reflexionsfragen

Nimm dir Zeit, um über diese konzeptionellen Fragen gründlich nachzudenken. Sie helfen dir, dein Verständnis dafür zu vertiefen, warum Variablen und Datentypen in der Programmierung wichtig sind.

### Frage 1: Datentypen auswählen

**Herausforderung:** Wann würdest du `int` versus `double` verwenden? Gib spezifische Mars-Missions-Beispiele für jeden.

Denke nach über:
- Welche Art von Werten kann jeder Typ speichern?
- Wann ist Dezimalpräzision für die Mission wichtig?
- Welche Sensormessungen sollten `int` verwenden? Was ist mit `double`?
- **Experimentiere:** Was passiert, wenn du den Missionstag als `double` anstelle von `int` speicherst? Probiere es aus!

*Hinweis: Überlege, welche Messungen Exaktheit benötigen vs. welche Präzision benötigen.*

### Frage 2: Präzision im wissenschaftlichen Rechnen

**Gedankenexperiment:** Stelle dir vor, du überwachst Lebenserhaltungssysteme in einem Mars-Habitat. Temperaturmessungen zeigen 20,1°C (komfortabel) vs. 20°C (als int gespeichert).

Warum ist Datentypenpräzision im wissenschaftlichen Rechnen und bei Weltraummissionen kritisch wichtig?

Überlege:
- Was könnte passieren, wenn Temperaturmessungen Dezimalpräzision verlieren?
- Wie könnten ungenaue Druckmessungen Entscheidungen zur Besatzungssicherheit beeinflussen?
- **Reales Szenario:** Der Mars-Rover Curiosity misst Temperatur mit 0,1°C Genauigkeit. Wenn wir Messungen als `int` speichern würden, was würden wir verlieren?
- Der Unterschied zwischen 650 Pa und 650,7 Pa könnte bestimmen, ob Ausrüstung korrekt funktioniert.

*"Im Weltraum gibt es keine Fehlertoleranz. Jede Dezimalstelle zählt."*

### Frage 3: Integer-Divisions-Rätsel

**Hands-on-Experiment:** Lass uns herausfinden, was Java mit Dezimalzahlen und Integern macht!

Probiere diese Experimente in BlueJ aus:

**Experiment A: Dezimalzahlen in Integern speichern**
```java
int temperature = 45.7;  // Was passiert hier?
System.out.println(temperature);
```
Welcher Wert wird ausgegeben? Wohin ist die `.7` gegangen?

**Experiment B: Integer-Division**
```java
double result1 = 5 / 2;     // Verwendet Integer-Division
double result2 = 5 / 2.0;   // Verwendet Dezimal-Division
System.out.println("Result 1: " + result1);
System.out.println("Result 2: " + result2);
```
Warum sind diese Ergebnisse unterschiedlich? Warum ändert das Hinzufügen von `.0` alles?

**Experiment C: Mars-Temperatur-Durchschnitt**
```java
double temp1 = -45.5;
double temp2 = -42.3;
double avgWrong = (temp1 + temp2) / 2;    // Was ist hier falsch?
double avgRight = (temp1 + temp2) / 2.0;  // Was ist anders?
```

**Herausforderungsfrage:** Welche Auswirkungen hat dies auf die Berechnung von Sensor-Durchschnittswerten in deinen Mars-Missions-Programmen?

*Tipp: Verwende immer `.0` beim Teilen, um Dezimalpräzision zu erhalten!*

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Optionale Erweiterungen und weitere Erkundung

Herzlichen Glückwunsch zum Abschluss der Kernlektion! Wenn du nach weiteren Herausforderungen hungrig bist, hier sind Möglichkeiten, dein Lernen zu erweitern:

### Kreative Herausforderungen

1. **Mehrsensor-Array-Simulation**
   Erstelle ein Überwachungssystem für 5-10 verschiedene Sensoren, jeder mit eindeutigen IDs und Messungen. Zeige sie in einem organisierten Berichtsformat an.

2. **Historische Datenverfolgung**
   Speichere Sensormessungen für 3-5 verschiedene Sols und berechne Trends (Erwärmung/Abkühlung, Druckänderungen usw.).

3. **Abgeleitete Metriken**
   Berechne zusammengesetzte Metriken wie:
   - Bewohnbarkeitswert (basierend auf Temperatur, Druck, Strahlung)
   - Tägliches Energiebudget (Solarenergie minus Energieverbrauch)
   - Wetter-Komfort-Index (Kombination mehrerer Umweltfaktoren)

4. **Erweiterte Berichtsformate**
   Erstelle verschiedene Berichtsstile:
   - Zusammenfassungsbericht (kurz, einzeilige Statusangabe)
   - Detaillierter Bericht (alle Sensoren mit Bezeichnungen und Einheiten)
   - Alarmbericht (Hervorhebung ungewöhnlicher Messungen)
   - Historischer Vergleichsbericht (heute vs. gestern)

5. **Sensor-Kalibrierungssystem**
   Füge Kalibrierungs-Offsets und Genauigkeitsbewertungen für jeden Sensor hinzu. Wende Offsets auf Rohmessungen an, um kalibrierte Werte zu erhalten.

### Erkundungsfragen

- Wie verarbeiten echte Mars-Rover wie Curiosity und Perseverance Sensordaten?
- Welche Programmiersprachen werden in tatsächlichen Weltraummissionen verwendet?
- Wie validieren Wissenschaftler Sensormessungen vom Mars?
- Was passiert, wenn Sensoren ausfallen oder widersprüchliche Daten liefern?
- Wie werden Sensordaten vom Mars zur Erde übertragen?

### Vorbereitung auf die nächste Lektion

In **Lektion 2: Bedingungen und Entscheidungsfindung** lernst du, wie du deine Programme dazu bringst, unterschiedlich auf Sensorwerte zu reagieren. Zum Beispiel:
- Warnungen anzeigen, wenn die Temperatur unter sichere Schwellenwerte fällt
- Backup-Systeme aktivieren, wenn der Druck zu niedrig ist
- CO₂-Werte als sicher, Warnung oder kritisch kategorisieren
- Entscheidungen basierend auf mehreren Sensormessungen treffen

**Vorschaufrage:** Wie könntest du Sensordaten verwenden, um automatisch zu entscheiden, ob es für Astronauten sicher ist, nach draußen zu gehen?

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Zusammenfassung: Was du gelernt hast

Durch den Abschluss dieser Lektion kannst du jetzt:

- **Variablen deklarieren und initialisieren** mit korrekter Java-Syntax
- **Geeignete Datentypen auswählen** (`int`, `double`, `String`, `boolean`) basierend auf den Daten, die du speichern musst
- **Arithmetische Operationen durchführen** auf numerischen Variablen (Addition, Subtraktion, Multiplikation, Division)
- **Ausgabestrings formatieren** mit Konkatenation, um professionelle Berichte zu erstellen
- **Dezimalpräzision verstehen** und warum man `2.0` anstelle von `2` bei der Division verwendet
- **Programmierkonzepte auf reale wissenschaftliche Szenarien anwenden**

Diese grundlegenden Fähigkeiten sind für alle Programmierung essenziell. Jede Anwendung - von Wettervorhersage über Videospiele bis zur Weltraumerkundung - verlässt sich auf Variablen, um Daten zu speichern und zu manipulieren.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Hilfe bekommen

**Wenn du feststeckst:**
1. **Lies Fehlermeldungen sorgfältig** - Sie sagen dir genau, was falsch ist
2. **Überprüfe die erwartete Ausgabe** - Vergleiche deine Ausgabe mit dem, was gezeigt wird
3. **Überprüfe das Codebeispiel** - Schau dir an, wie MarsRoverSensors_REFERENCE_ONLY.java es macht
4. **Experimentiere und beobachte** - Probiere verschiedene Werte aus und schau, was passiert
5. **Konsultiere Algorithmen.pdf** - Abschnitte 2.1-2.3 bieten zusätzliche Erklärungen
6. **Überprüfe den Fehlerbehebungsleitfaden** - Siehe `/docs/troubleshooting.md` für häufige Probleme

**Häufige Probleme:**
- **Fehler "Cannot find symbol"** - Du hast vergessen, die Variable zu deklarieren, oder sie falsch geschrieben
- **Fehler "Missing semicolon"** - Jede Anweisung muss mit `;` enden
- **Fehler "Type mismatch"** - Du versuchst, den falschen Datentyp zu speichern (z.B. Text in einem `int`)
- **Falsche Ausgabewerte** - Überprüfe deine Formeln noch einmal und stelle sicher, dass du `.0` für Dezimal-Division verwendest

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

**Nächste Lektion:** [Lektion 2: Bedingungen und Entscheidungsfindung](../lesson-02-conditionals/)

**Missionsstatus:** Lektion 1 abgeschlossen - Du bist bereit für die nächste Herausforderung!

================================================================================
                      [o==o]  LEKTION 1 ABGESCHLOSSEN
================================================================================

*Mars-Mission-Programmierakademie - Wir bilden die Ingenieure der Weltraumerkundung von morgen aus*
