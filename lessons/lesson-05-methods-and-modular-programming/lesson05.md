# Lektion 5: Methoden und modulare Programmierung

================================================================================
   MARS MISSION PROGRAMMING ACADEMY - LEKTION 05: METHODEN & MODULARE PROGRAMMIERUNG
================================================================================
        [o==o]              SOL 172-212 (41 SOLS)
================================================================================

## Mars Mission Programming Academy

**Sol-Bereich:** 172-212 (41 Sols)
**Voraussetzung-Lektionen:** 1 (Variablen), 2 (Bedingungen), 3 (Schleifen), 4 (Arrays)
**Geschätzter Zeitaufwand:** 4-6 Stunden

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\ 


## Inhaltsverzeichnis

1. [Lektionsübersicht und Ziele](#1-lektionsübersicht-und-ziele)
2. [Was sind Methoden?](#2-was-sind-methoden)
3. [Methodensignaturen](#3-methodensignaturen-aufbau-einer-methode)
4. [Void-Methoden ohne Parameter](#4-void-methoden-ohne-parameter)
5. [Void-Methoden mit Parametern](#5-void-methoden-mit-parametern)
6. [Methoden mit Rückgabewerten (keine Parameter)](#6-methoden-mit-rückgabewerten-keine-parameter)
7. [Methoden mit Parametern und Rückgabewerten](#7-methoden-mit-parametern-und-rückgabewerten)
8. [Lokale Variablen und Gültigkeitsbereich](#8-lokale-variablen-und-gültigkeitsbereich)
9. [Parameterübergabe (Übergabe nach Wert)](#9-parameterübergabe-übergabe-nach-wert)
10. [Rückgabe vs. Ausgabe (Wann man jede nutzt)](#10-rückgabe-vs-ausgabe-wann-man-jede-nutzt)
11. [Methodenkomposition (Methoden aufrufen Methoden)](#11-methodenkomposition-methoden-aufrufen-methoden)
12. [Hilfsmethoden und modulares Design](#12-hilfsmethoden-und-modulares-design)
13. [Integration mit vorherigen Lektionen](#13-integration-mit-vorherigen-lektionen)
14. [7 häufige Methoden-Fallstricke](#14-7-häufige-methoden-fallstricke)
15. [Aufgabenbeschreibungen](#15-aufgabenbeschreibungen)
16. [Reflexionsfragen](#16-reflexionsfragen)
17. [Zusätzliche Herausforderungen](#17-zusätzliche-herausforderungen)
18. [Sol-Nummerierungsreferenz](#18-sol-nummerierungsreferenz)
19. [Glossar der Methoden-Begriffe](#19-glossar-der-methoden-begriffe)
20. [Vorschau auf Lektion 6](#20-vorschau-auf-lektion-6)

---

## 1. Lektionsübersicht und Ziele

Willkommen zur Lektion 5! Bis jetzt hast du Code sequenziell in der `main()`-Methode geschrieben. Jetzt lernst du, komplexe Probleme in **Methoden** zu unterteilen - benannte, wiederverwendbare Codeblöcke, die Programme organisierter, wartbar und professionell machen.

### Warum Methoden wichtig sind

Stell dir vor, du planst die Mars-Mission. Anstatt dass eine Person alles macht, organisierst du das Team in Spezialisten:
- **Kommunikationsspezialist** kümmert sich um alle Übertragungen
- **Navigationsspezialist** berechnet Routen
- **Lebenserhaltungsspezialist** überwacht Sauerstoff, Temperatur usw.

Methoden funktionieren genauso - jede Methode ist ein Spezialist, der eine klare Aufgabe erfüllt!

### Lernziele

Am Ende dieser Lektion kannst du:

1. **Void-Methoden ohne Parameter definieren und aufrufen** - Wiederholte Aktionen kapseln
2. **Void-Methoden mit Parametern definieren und aufrufen** - Verhalten mit Eingaben anpassen
3. **Methoden mit Rückgabewerten definieren und aufrufen (keine Parameter)** - Ergebnisse berechnen und zurückgeben
4. **Methoden mit Parametern und Rückgabewerten definieren und aufrufen** - Eingaben verarbeiten, Ausgaben zurückgeben
5. **Methodensignaturen verstehen** - Rückgabetyp, Name, Parameterliste
6. **Lokale Variablen in Methoden nutzen** - Gültigkeitsbereich und Lebensdauer
7. **Parameterübergabe verstehen** - Übergabe nach Wert für primitive Typen
8. **Zwischen Ausgabe und Rückgabe unterscheiden** - "Berechnung = Rückgabe, Anzeige = Ausgabe"
9. **Komplexe Probleme aufteilen** in mehrere koordinierte Methoden
10. **Hilfsmethoden implementieren**, die größere Koordinatormethoden unterstützen
11. **Methoden mit Arrays integrieren** - Sammlungen mit Methoden verarbeiten
12. **Häufige Methoden-Fallstricke vermeiden** - 7 Fallstricke explizit behandelt
13. **Methoden interaktiv testen** mit BlueJs Objektbank
14. **Vorteile modularen Designs erklären** - Wiederverwendbarkeit, Klarheit, Testbarkeit, Wartbarkeit

### Lektionsstruktur

**Vierstufiger Methoden-Fortschritt:**
1. Void-Methoden ohne Parameter (Aufgabe 1)
2. Void-Methoden mit Parametern (Aufgabe 1)
3. Methoden mit Rückgabewerten, keine Parameter (Aufgabe 2)
4. Methoden mit Parametern und Rückgabewerten (Aufgabe 2)

**Integration und Beherrschung:**
- Aufgabe 3: Methodenkomposition und Integration
- Aufgabe 4: Schüler-entworfene modulare Lösung (alle Lektionen 1-5)

---

## 2. Was sind Methoden?

### Definition

Eine **Methode** ist ein benannter Codeblock, der eine bestimmte Aufgabe ausführt. Methoden sind die Bausteine der modularen Programmierung.

### Zweck

Methoden ermöglichen es dir:
- **Aktionen** in logische Einheiten zu **organisieren**
- Code **wiederzuverwenden** statt ihn zu wiederholen
- **Einzelne Komponenten unabhängig zu testen**
- Code **leichter zu warten** (ändere einmal, wirkt überall)

### Realwelt-Analogie: Missionsverfahren

Denke an Methoden wie **Verfahren** im Mars-Missionshandbuch:

**Ohne Methoden (Verfahren):**
```
Missionstag 172:
1. Sauerstofftank-Druckventil überprüfen
2. Sauerstoffstand aufzeichnen
3. Sauerstoff mit Mindestsicherheitsniveau 19,5% vergleichen
4. Sauerstoff mit Maximalsicherheitsniveau 23,5% vergleichen
5. Falls zwischen Grenzwerten, als sicher kennzeichnen; sonst Alarm auslösen

Missionstag 173:
1. Sauerstofftank-Druckventil überprüfen (wiederholt!)
2. Sauerstoffstand aufzeichnen (wiederholt!)
3. Sauerstoff mit Mindestsicherheitsniveau 19,5% vergleichen (wiederholt!)
4. Sauerstoff mit Maximalsicherheitsniveau 23,5% vergleichen (wiederholt!)
5. Falls zwischen Grenzwerten, als sicher kennzeichnen; sonst Alarm auslösen (wiederholt!)
```

**Mit Methoden (Verfahren):**
```
Verfahren: checkOxygenLevel(oxygenPercent)
1. Sauerstoff mit Mindestsicherheitsniveau 19,5% vergleichen
2. Sauerstoff mit Maximalsicherheitsniveau 23,5% vergleichen
3. true zurückgeben falls sicher, sonst false

Missionstag 172:
- checkOxygenLevel(21,2) aufrufen

Missionstag 173:
- checkOxygenLevel(20,8) aufrufen
```

Viel besser organisiert! Definiere einmal, nutze mehrmals.

### Vorteile von Methoden

**1. Wiederverwendbarkeit**
Schreibe einmal, nutze mehrmals. Statt Code zu kopieren, rufe die Methode auf.

**2. Klarheit**
Methoden mit guten Namen sind selbstdokumentierend. `checkOxygenLevel()` ist klarer als inline Conditional-Logik.

**3. Testbarkeit**
Teste Methoden einzeln. Falls Sauerstoffchecks fehlschlagen, teste `checkOxygenLevel()` isoliert.

**4. Wartbarkeit**
Ändere Code an EINER Stelle. Falls Sicherheitsschwelle sich ändert, aktualisiere EINE Methode, nicht mehrere Kopien.

**5. Organisation**
Teile komplexe Programme in verwaltbare Teile auf. Leichter zu verstehen und logisch zu erfassen.

---

## 3. Methodensignaturen (Aufbau einer Methode)

### Komponenten einer Methodensignatur

Jede Methode hat vier Teile:

```java
[1]      [2]            [3]         [4]
public   double   calculateSpeed   (double distance, double time)   {
    // Methodenrumpf
    return distance / time;
}
```

**[1] Zugriffsspezifizierer:** `public` (im Moment sind alle Methoden public)
**[2] Rückgabetyp:** `double` (Typ des zurückgegebenen Wertes, oder `void` für keine Rückgabe)
**[3] Methodenname:** `calculateSpeed` (beschreibend, camelCase, beginnt mit Verb)
**[4] Parameterliste:** `(double distance, double time)` (Eingaben zur Methode)


/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

[ASCII-Diagramm-Beschreibung: Methodensignatur-Anatomie-Diagramm, das jede Komponente einer Methodendeklaration mit Beschriftungen für Zugriffsspezifizierer, Rückgabetyp, Methodenname und Parameter aufschlüsselt.]

Methodensignatur-Anatomie:

public  static  double  calculateDistance  (int x1, int y1, int x2, int y2)
  |       |       |            |                      |
  |       |       |            |                      |
  v       v       v            v                      v
[1]     [2]     [3]          [4]                    [5]
Zugriffs-Static  Rückgabe- Methodenname          Parameter
spezifizierer  Schlüssel  typ

[1] Zugriffsspezifizierer: public (von überall zugänglich)
[2] Static-Schlüsselwort: static (gehört zur Klasse, nicht zur Instanz)
[3] Rückgabetyp: double (gibt eine Dezimalzahl zurück)
[4] Methodenname: calculateDistance (beschreibend, verb-basiert, camelCase)
[5] Parameter: (int x1, int y1, int x2, int y2) - vier int Eingaben

**Beschriftung:** Jede Methodensignatur hat diese Komponenten. Der Rückgabetyp sagt, was die Methode zurückgibt, der Name beschreibt, was sie tut, und Parameter geben an, welche Eingaben sie benötigt.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Detaillierte Aufschlüsselung

#### Rückgabetyp

Der **Rückgabetyp** spezifiziert, welchen Typ von Wert die Methode zurückgibt:

- `void` - Gibt nichts zurück (führt Aktion aus, berechnet nichts)
- `int` - Gibt eine Ganzzahl zurück
- `double` - Gibt eine Dezimalzahl zurück
- `boolean` - Gibt true oder false zurück
- `String` - Gibt Text zurück
- Jeder andere Typ

**Regel:** Wenn der Rückgabetyp NICHT `void` ist, MUSS die Methode eine `return`-Anweisung enthalten.

#### Methodenname

Methodennamen folgen diesen Konventionen:

- **camelCase** - Mit Kleinbuchstabe beginnen, jeden weiteren Wort kapitalisieren
- **Beschreibend** - Zeigt klar, was die Methode tut
- **Verb-basiert** - Methoden führen Aktionen oder Berechnungen aus

**Gute Beispiele:**
- `calculateDistance`
- `displayStatus`
- `checkOxygenLevel`
- `findMaximum`
- `isTemperatureSafe`

**Schlechte Beispiele:**
- `calc` (zu vage)
- `method1` (nicht beschreibend)
- `ProcessData` (sollte mit Kleinbuchstabe beginnen)

#### Parameterliste

Parameter sind Eingaben zur Methode:

```java
public void displaySensorReading(String sensorName, double value, String unit)
```

- Jeder Parameter hat einen **Typ** und einen **Namen**
- Mehrere Parameter durch Kommas getrennt
- Parameter funktionieren wie Variablen innerhalb der Methode
- Leere Klammern `()` bedeuten keine Parameter

#### Methodenrumpf

Der Code zwischen Klammern `{ }`:

```java
{
    // Lokale Variablen
    double speed = distance / time;

    // Logik
    if (speed > 100) {
        System.out.println("Schnell!");
    }

    // Return-Anweisung (wenn nicht void)
    return speed;
}
```

---

## 4. Void-Methoden ohne Parameter

### Wann du das nutzen solltest

Nutze **Void-Methoden ohne Parameter**, wenn du willst:
- Eine wiederholte Aktion kapseln
- Code in logische Einheiten organisieren
- Eine bestimmte Aufgabe ausführen, die keine Eingaben oder Ausgaben braucht

### Syntax

```java
public void methodName() {
    // Auszuführender Code
}
```

### Beispiel: Missionsbannerausgabe

```java
/**
 * Zeige das Missionsbanner an
 * Keine Parameter nötig - Banner ist immer gleich
 * Kein Rückgabewert - führt nur eine Aktion aus
 */
public void displayMissionBanner() {
    System.out.println("╔════════════════════════════════╗");
    System.out.println("║   MARS ROVER MISSION CONTROL   ║");
    System.out.println("╚════════════════════════════════╝");
}
```

### Aufrufen der Methode

```java
public static void main(String[] args) {
    Exercise01 mission = new Exercise01();

    // Methode aufrufen
    mission.displayMissionBanner();

    // Kann mehrmals aufgerufen werden
    mission.displayMissionBanner();
}
```

### Warum dieses Design?

**F: Warum nicht einfach die println-Anweisungen in main() einfügen?**

**A:** Mehrere Gründe:
1. **Wiederverwendbarkeit** - Kann mehrmals aufgerufen werden, ohne Code zu kopieren
2. **Wartung** - Um das Banner zu ändern, ändere eine Methode
3. **Organisation** - Trennt "Banner anzeigen" von anderer Logik
4. **Klarheit** - `displayMissionBanner()` ist klarer als drei println-Anweisungen

### Übungsbeispiel

```java
/**
 * Zeige eine Trennlinie zur Formatierung an
 */
public void displaySeparator() {
    System.out.println("================================================");
}

// Verwendung:
mission.displaySeparator();
```

Einfach, aber mächtig! Häufig nutzt, einmal definiert.

---

## 5. Void-Methoden mit Parametern

### Wann du das nutzen solltest

Nutze **Void-Methoden mit Parametern**, wenn du willst:
- Eine Aktion ausführen, die je nach Eingaben variiert
- Verhalten anpassen, ohne mehrere ähnliche Methoden zu erstellen
- Methoden flexibel und wiederverwendbar machen

### Syntax

```java
public void methodName(type1 param1, type2 param2) {
    // Nutze param1 und param2 im Code
}
```

### Beispiel: Sol-Status anzeigen

```java
/**
 * Zeige Sol-spezifische Statusmeldung an
 * Parameter ermöglichen Anpassung für jeden Sol
 *
 * @param solNumber Die Sol (Marsianischer Tag) Nummer
 * @param status Die anzuzeigende Statusmeldung
 */
public void displaySolStatus(int solNumber, String status) {
    System.out.println("[SOL " + solNumber + "] STATUS: " + status);
}
```

### Aufrufen mit Argumenten

```java
// Mit verschiedenen Argumenten aufrufen
mission.displaySolStatus(172, "COMMUNICATIONS ONLINE");
mission.displaySolStatus(173, "ALL SYSTEMS NOMINAL");
mission.displaySolStatus(174, "DATA TRANSMISSION IN PROGRESS");
```

**Ausgabe:**
```
[SOL 172] STATUS: COMMUNICATIONS ONLINE
[SOL 173] STATUS: ALL SYSTEMS NOMINAL
[SOL 174] STATUS: DATA TRANSMISSION IN PROGRESS
```

### Mehrere Parameter

Methoden können mehrere Parameter verschiedener Typen haben:

```java
/**
 * Zeige Sensoralarm mit Name, Wert und Einheit an
 *
 * @param sensorName Name des Sensors (z.B. "Temperatur")
 * @param value Der numerische Messwert
 * @param unit Die Messeinheit (z.B. "°C")
 */
public void displaySensorAlert(String sensorName, double value, String unit) {
    System.out.println("[ALERT] " + sensorName + ": " + value + " " + unit);
}

// Aufrufen:
mission.displaySensorAlert("Temperature", -42.5, "°C");
mission.displaySensorAlert("Battery", 87.5, "%");
mission.displaySensorAlert("Radiation", 0.23, "mSv/h");
```

**Ausgabe:**
```
[ALERT] Temperature: -42,5 °C
[ALERT] Battery: 87,5 %
[ALERT] Radiation: 0,23 mSv/h
```

### Warum Parameter nutzen?

**Ohne Parameter (SCHLECHT):**
```java
public void displayTemperatureAlert() {
    System.out.println("[ALERT] Temperatur: -42,5 °C");
}

public void displayBatteryAlert() {
    System.out.println("[ALERT] Akku: 87,5 %");
}

public void displayRadiationAlert() {
    System.out.println("[ALERT] Strahlung: 0,23 mSv/h");
}
```

Viel repetitiver Code!

**Mit Parametern (GUT):**
```java
public void displaySensorAlert(String sensorName, double value, String unit) {
    System.out.println("[ALERT] " + sensorName + ": " + value + " " + unit);
}
```

EINE Methode bearbeitet ALLE Sensortypen!

### Parameter vs. Argumente

**Wichtige Unterscheidung:**

- **Parameter** - Variablen in der Methodendefinition
- **Argumente** - Echte Werte, die beim Aufrufen übergeben werden

```java
// "solNumber" und "status" sind PARAMETER
public void displaySolStatus(int solNumber, String status) {
    System.out.println("[SOL " + solNumber + "] STATUS: " + status);
}

// 172 und "ONLINE" sind ARGUMENTE
displaySolStatus(172, "ONLINE");
```

---

## 6. Methoden mit Rückgabewerten (keine Parameter)

### Wann du das nutzen solltest

Nutze **Methoden mit Rückgabewerten**, wenn du willst:
- Ein Ergebnis berechnen und dem Aufrufer verfügbar machen
- Daten abrufen, ohne Eingaben zu benötigen
- Berechnung von Anzeige trennen
- Ergebnisse wiederverwendbar machen

### Syntax

```java
public returnType methodName() {
    // Ergebnis berechnen
    return value;
}
```

### Beispiel: Aktuellen Sol abrufen

```java
/**
 * Hole die aktuelle Mission-Sol-Nummer
 * Keine Parameter nötig - gibt festen Wert zurück
 *
 * @return Die aktuelle Sol-Nummer
 */
public int getCurrentSol() {
    return 172;
}
```

### Aufrufen und Rückgabewert nutzen

```java
// Rückgabewert in Variable speichern
int sol = mission.getCurrentSol();
System.out.println("Aktueller Sol: " + sol);

// Oder direkt nutzen
System.out.println("Sol: " + mission.getCurrentSol());
```

### Beispiel: Durchschnittstemperatur abrufen

```java
/**
 * Berechne und gebe Durchschnittstemperatur zurück
 *
 * @return Durchschnittstemperatur in Celsius
 */
public double getAverageTemperature() {
    // In echtem Szenario könnte aus Sensor-Array berechnet werden
    return -41.5;
}

// Verwendung:
double temp = mission.getAverageTemperature();
if (temp < -40.0) {
    System.out.println("Sehr kalt!");
}
```

### Warum Rückgabe statt Ausgabe?

**Rückgabe ist flexibler:**

```java
// Rückgabewert (FLEXIBEL):
public double getAverageTemperature() {
    return -41.5;
}

// Kann auf viele Arten genutzt werden:
double temp = getAverageTemperature();

// Anzeigen
System.out.println("Temperatur: " + temp);

// In Berechnungen nutzen
double tempFahrenheit = temp * 9/5 + 32;

// In Bedingungen nutzen
if (temp < -40) { ... }

// Für später speichern
double[] temperatures = new double[10];
temperatures[0] = temp;
```

**Ausgabe ist begrenzt:**

```java
// Wert ausgeben (BEGRENZT):
public void getAverageTemperature() {
    System.out.println(-41.5);
}

// Kann nur anzeigen - kann Ergebnis nirgends sonst nutzen!
getAverageTemperature();  // Gibt aus, aber kann Wert nicht erfassen
```

**Regel:** Wenn eine Methode etwas berechnet, sollte sie den Wert **zurückgeben**, nicht ausgeben.

### Return-Anweisung erforderlich

**Wichtig:** Wenn eine Methode einen Rückgabetyp hat (nicht void), MUSS sie eine return-Anweisung haben.

```java
// FALSCH - Compiler-Fehler:
public double calculateSpeed(double distance, double time) {
    double speed = distance / time;
    // return fehlt!
}

// RICHTIG:
public double calculateSpeed(double distance, double time) {
    double speed = distance / time;
    return speed;
}
```

---

## 7. Methoden mit Parametern und Rückgabewerten

### Wann du das nutzen solltest

Dies ist der **vielseitigste** Methodentyp. Nutze ihn, wenn du willst:
- Eingabewerte verarbeiten
- Ein Ergebnis berechnen
- Das berechnete Ergebnis dem Aufrufer zurückgeben

### Syntax

```java
public returnType methodName(type1 param1, type2 param2) {
    // Parameter verarbeiten
    // Ergebnis berechnen
    return result;
}
```

### Beispiel: Entfernung berechnen

```java
/**
 * Berechne Reisedistanz basierend auf Odometer-Messwerten
 *
 * @param startOdometer Anfangs-Odometer-Messwert in Metern
 * @param endOdometer End-Odometer-Messwert in Metern
 * @return Zurückgelegte Entfernung in Metern
 */
public double calculateDistance(double startOdometer, double endOdometer) {
    return endOdometer - startOdometer;
}

// Verwendung:
double distance = mission.calculateDistance(123456.78, 123856.45);
System.out.println("Entfernung: " + distance + " Meter");
```

### Beispiel: Geschwindigkeit berechnen

```java
/**
 * Berechne Durchschnittsgeschwindigkeit
 *
 * @param distance Zurückgelegte Entfernung in Metern
 * @param timeHours Verflossene Zeit in Stunden
 * @return Durchschnittsgeschwindigkeit in Metern pro Stunde
 */
public double calculateSpeed(double distance, double timeHours) {
    return distance / timeHours;
}

// Verwendung:
double distance = calculateDistance(123456.78, 123856.45);
double speed = calculateSpeed(distance, 5.5);
System.out.println("Geschwindigkeit: " + speed + " m/h");
```

### Beispiel: Temperatursicherheit überprüfen

```java
/**
 * Überprüfe, ob Temperatur im sicheren Bereich liegt
 *
 * @param tempCelsius Temperatur in Celsius
 * @return true falls sicher, sonst false
 */
public boolean isTemperatureSafe(double tempCelsius) {
    return (tempCelsius >= -50.0 && tempCelsius <= 0.0);
}

// Verwendung:
double temp = -42.5;
boolean safe = isTemperatureSafe(temp);

if (safe) {
    System.out.println("Temperatur ist sicher");
} else {
    System.out.println("Temperatur außerhalb des Bereichs!");
}
```

### Warum dieses Design mächtig ist

**Flexibilität durch Komposition:**

```java
// Kombiniere Methoden zur Lösung komplexer Probleme:
double start = getStartingOdometer();        // Methode 1
double end = getEndingOdometer();            // Methode 2
double distance = calculateDistance(start, end);  // Methode 3
double speed = calculateSpeed(distance, 5.5);     // Methode 4
double km = convertMetersToKilometers(distance);  // Methode 5

// Jede Methode:
// - Hat eine klare Aufgabe
// - Kann unabhängig getestet werden
// - Kann in verschiedenen Kontexten wiederverwendet werden
// - Gibt einen Wert zur weiteren Verwendung zurück
```

Das ist **Methodenkomposition** - Aufbau komplexer Funktionalität aus einfachen, wiederverwendbaren Methoden!

---

## 8. Lokale Variablen und Gültigkeitsbereich

### Was sind lokale Variablen?

**Lokale Variablen** sind Variablen, die innerhalb einer Methode deklariert werden. Sie:
- Existieren nur während die Methode ausgeführt wird
- Sind außerhalb der Methode nicht zugänglich
- Sind in jeder Methode unabhängig

### Gültigkeitsbereich-Definition

**Gültigkeitsbereich** ist der Bereich des Codes, in dem auf eine Variable zugegriffen werden kann.

### Visuelles Beispiel: Gültigkeitsbereich-Grenzen

```java
public void methodA() {
    int x = 10;  // x ist LOCAL zu methodA
    System.out.println(x);  // OK - x ist im Gültigkeitsbereich
}

public void methodB() {
    System.out.println(x);  // FEHLER - x nicht im Gültigkeitsbereich!
    // x existiert nur innerhalb von methodA
}
```

### Gültigkeitsbereich-Visualisierung

```
┌─────────────────────────────────────┐
│ Klasse: Exercise02                  │
│                                     │
│  ┌──────────────────────────────┐  │
│  │ Methode: methodA()           │  │
│  │                              │  │
│  │  int x = 10;  ← Gültigkeitsbereich von x  │  │
│  │  System.out.println(x);      │  │
│  │                              │  │
│  └──────────────────────────────┘  │
│                                     │
│  ┌──────────────────────────────┐  │
│  │ Methode: methodB()           │  │
│  │                              │  │
│  │  // x ist NICHT hier sichtbar│  │
│  │                              │  │
│  └──────────────────────────────┘  │
│                                     │
└─────────────────────────────────────┘
```


/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

[ASCII-Diagramm-Beschreibung: Gültigkeitsbereich-Visualisierung zeigt Variablen sichtbar in Methoden-Gültigkeitsbereich versus Klassen-Gültigkeitsbereich, nutzt Kästen um Gültigkeitsbereich-Grenzen zu zeigen und markiert Variablen als zugänglich oder unzugänglich.]

Gültigkeitsbereich-Visualisierung:

+---------------------------------------------------------------+
| Klasse: MissionControl                                        |
|                                                               |
|  +---------------------------+  +--------------------------+  |
|  | Methode: calculateSpeed() |  | Methode: displayReport() |  |
|  |                           |  |                          |  |
|  | double distance = 100.0;  |  | // distance NICHT sichtbar|
|  | double time = 5.0;        |  | // time NICHT sichtbar   |  |
|  | double speed = dist/time; |  | // speed NICHT sichtbar  |  |
|  |                           |  |                          |  |
|  | [LOKALER BEREICH]         |  | [ANDERER BEREICH]        |  |
|  | Variablen existieren NUR  |  | Kann nicht auf andere    |  |
|  | HIER                      |  | Methoden-Variablen       |  |
|  |                           |  | zugreifen                |  |
|  +---------------------------+  +--------------------------+  |
|                                                               |
+---------------------------------------------------------------+

**Beschriftung:** Variablen, die innerhalb einer Methode deklariert werden (lokale Variablen) existieren nur innerhalb des Gültigkeitsbereichs dieser Methode. Andere Methoden können sie nicht sehen oder darauf zugreifen. Nutze Parameter um Daten HINEIN zu übergeben und Rückgabewerte um Daten HINAUS zu übergeben.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Parameter sind auch lokal

Parameter sind auch lokale Variablen:

```java
public double calculateSpeed(double distance, double time) {
    // distance und time sind LOCAL zu dieser Methode
    // Sie existieren nicht außerhalb dieser Methode
    double speed = distance / time;  // speed ist auch lokal
    return speed;
}

public void displayResults() {
    System.out.println(distance);  // FEHLER - distance nicht im Bereich
    System.out.println(speed);     // FEHLER - speed nicht im Bereich
}
```

### Wie man Daten zwischen Methoden teilt

**Option 1: Parameter**
```java
public void methodA() {
    double result = 42.0;
    methodB(result);  // Über Parameter übergeben
}

public void methodB(double value) {
    System.out.println(value);  // value ist jetzt Parameter, im Bereich
}
```

**Option 2: Rückgabewerte**
```java
public double methodA() {
    double result = 42.0;
    return result;  // Gebe den Wert zurück
}

public void methodB() {
    double value = methodA();  // Erfasse Rückgabewert
    System.out.println(value);
}
```

### Variable Lebensdauer

Lokale Variablen existieren nur während Methodenausführung:

```java
public void processData() {
    int count = 0;  // Erstellt, wenn Methode aufgerufen wird

    for (int i = 0; i < 10; i++) {
        count++;
    }

    System.out.println(count);
    // count zerstört wenn Methode zurückkehrt
}
```

Jedes Mal wenn du die Methode aufrufst, werden Variablen neu erstellt!

---

## 9. Parameterübergabe (Übergabe nach Wert)

### Was ist Übergabe nach Wert?

In Java sind **Parameter Kopien** der Originalwerte. Änderungen an Parametern innerhalb einer Methode beeinflussen NICHT die Originalvariablen.


/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

[ASCII-Diagramm-Beschreibung: Parameterübergabe-Visualisierung zeigt die Unterscheidung zwischen Argumenten und Parametern, demonstriert Wertkopie für primitive Typen mit Vor-/Während-/Nach-Zuständen.]

Parameterübergabe (Übergabe nach Wert) für primitive Typen:

VOR METHODENAUFRUF:
+-----------------+
| Aufrufer        |
| int x = 5;      |    Tatsächlicher Parameter (Argument)
+-----------------+

METHODENAUFRUF: doubleValue(x)
        |
        | Wert KOPIERT
        v

WÄHREND METHODENAUSFÜHRUNG:
+-----------------+          +--------------------+
| Aufrufer        |          | doubleValue Methode|
| int x = 5;      |   -->    | int number = 5;    |  Formaler Parameter
| (UNVERÄNDERT)   |          | number = number*2; |  (erhält Kopie)
+-----------------+          | number = 10;       |
                             +--------------------+
    Original                      Lokale Kopie

NACH METHODENRÜCKKEHR:
+-----------------+
| Aufrufer        |
| int x = 5;      |    Original UNVERÄNDERT!
+-----------------+    (Kopie war modifiziert, nicht Original)

**Beschriftung:** Java übergibt primitive Parameter nach Wert, das bedeutet Methoden erhalten eine KOPIE des Originalwertes. Änderungen am Parameter innerhalb der Methode beeinflussen NICHT die Originalvariable. Um einen Wert zu modifizieren, gebe den neuen Wert zurück und weise ihn zurück.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Visuelles Beispiel

```java
public void doubleValue(int number) {
    number = number * 2;  // Ändert nur LOKALE Kopie
    System.out.println("In Methode: " + number);
}

// Aufrufender Code:
int x = 5;
doubleValue(x);
System.out.println("Nach Methode: " + x);
```

**Ausgabe:**
```
In Methode: 10
Nach Methode: 5      ← Original x unverändert!
```

### Was ist passiert?

```
Vor Aufruf:
┌─────────────┐
│ x = 5       │  (Originalvariable)
└─────────────┘

Methodenaufruf: doubleValue(x)

Während Methodenausführung:
┌─────────────┐          ┌─────────────┐
│ x = 5       │          │ number = 5  │  (Kopie erstellt)
└─────────────┘          └─────────────┘
  Original                  Parameter (lokale Kopie)

In Methode: number = number * 2

┌─────────────┐          ┌─────────────┐
│ x = 5       │          │ number = 10 │  (Kopie modifiziert)
└─────────────┘          └─────────────┘
  Original unverändert     Lokale Kopie geändert

Nach Methodenrückkehr:
┌─────────────┐
│ x = 5       │  (Original noch 5)
└─────────────┘
  Lokale Kopie zerstört
```

### Wie man den modifizierten Wert zurückbekommt

**Nutze Rückgabewerte:**

```java
public int doubleValue(int number) {
    number = number * 2;
    return number;  // Gebe modifizierten Wert zurück
}

// Aufrufender Code:
int x = 5;
x = doubleValue(x);  // Weise Rückgabewert zurück zu x
System.out.println("Nach Methode: " + x);  // Jetzt 10!
```

### Warum Übergabe nach Wert gut ist

**Verhindert versehentliche Änderungen:**
```java
public void processData(int count) {
    count = 0;  // Modifiziert nur lokale Kopie
    // Original count unverändert - sicher!
}
```

Wenn Parameteränderungen Originale beeinflussen würden, wäre Debugging ein Albtraum!

### Wichtiger Hinweis: Objekte verhalten sich anders

Übergabe nach Wert gilt für **primitive Typen** (int, double, boolean, usw.). Objekte und Arrays verhalten sich anders - wir behandeln das in Lektion 9 (Objektorientierte Programmierung).

Für jetzt merke dir: **Primitive Parameter sind Kopien.**

---

## 10. Rückgabe vs. Ausgabe (Wann man jede nutzt)

### Die goldene Regel

**"Berechnung = Rückgabe, Anzeige = Ausgabe"**

- Methoden, die **berechnen**, sollten Werte **zurückgeben**
- Methoden, die **anzeigen**, sollten Werte **ausgeben**


/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

[ASCII Diagram Description: Return value flow diagram showing a value being calculated in a method, the return statement, value flowing back to caller, and caller receiving and using the value with directional arrows.]

Return Value Flow:

STEP 1: Method is called
+------------------+          +------------------------+
| main()           |          | calculateSpeed()       |
|                  |  Call    |                        |
| double speed =   | -------> | double dist = 100.0;   |
| calculateSpeed() |          | double time = 5.0;     |
+------------------+          |                        |
                              | STEP 2: Calculate      |
                              | double result =        |
                              |    dist / time;        |
                              |    // result = 20.0    |
                              +------------------------+

STEP 3: Return statement sends value back
+------------------+          +------------------------+
| main()           |  Return  | calculateSpeed()       |
|                  | <------- |                        |
| double speed =   |   20.0   | return result;         |
| calculateSpeed() |          | // Sends 20.0 back     |
+------------------+          +------------------------+

STEP 4: Caller uses the returned value
+---------------------------+
| main()                    |
| double speed = 20.0;      |  Value received!
| // Now can use speed:     |
| System.out.println(speed);|  Display it
| if (speed > 15) { ... }   |  Use in decision
| double fast = speed * 2;  |  Use in calculation
+---------------------------+

**Caption:** Return values flow from the method back to the caller. The caller can then use the value in multiple ways: store it, display it, use it in calculations, or make decisions based on it. This flexibility is why returning is better than printing for calculation methods.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Warum das wichtig ist

**Rückgabewerte sind flexibel:**

```java
public double calculateSpeed(double distance, double time) {
    return distance / time;  // Rückgabe für Flexibilität
}

// Aufrufer kann:
// 1. Anzeigen
System.out.println("Geschwindigkeit: " + calculateSpeed(100, 5));

// 2. Speichern
double speed = calculateSpeed(100, 5);

// 3. In Berechnungen nutzen
double doubleSpeed = calculateSpeed(100, 5) * 2;

// 4. In Bedingungen nutzen
if (calculateSpeed(100, 5) > 20) { ... }
```

**Ausgabewerte sind begrenzt:**

```java
public void calculateSpeed(double distance, double time) {
    System.out.println(distance / time);  // Gibt nur aus
}

// Aufrufer kann nur:
calculateSpeed(100, 5);  // Gibt aus, kann Wert nicht erfassen!

// Kann nicht speichern
double speed = calculateSpeed(100, 5);  // FEHLER - void Methode

// Kann nicht in Berechnungen nutzen
double doubleSpeed = calculateSpeed(100, 5) * 2;  // FEHLER

// Kann nicht in Bedingungen nutzen
if (calculateSpeed(100, 5) > 20) { ... }  // FEHLER
```

### Trennung von Belangen

**Gutes Design trennt Berechnung von Präsentation:**

```java
// BERECHNUNG Methode - gibt Wert zurück
public double calculateSpeed(double distance, double time) {
    return distance / time;
}

// ANZEIGE Methode - gibt formatierte Ausgabe aus
public void displaySpeed(double speed) {
    System.out.println("Geschwindigkeit: " + String.format("%.2f", speed) + " m/h");
}

// Beide nutzen:
double speed = calculateSpeed(100, 5);  // Berechne
displaySpeed(speed);                    // Zeige an

// Oder kombiniere:
displaySpeed(calculateSpeed(100, 5));
```

### Häufiger Fehler: Ausgabe statt Rückgabe

**Falsch:**
```java
public double calculateAverage(double[] data) {
    double sum = 0;
    for (double value : data) {
        sum += value;
    }
    double avg = sum / data.length;
    System.out.println(avg);  // FALSCH - sollte zurückgeben!
    // return-Anweisung fehlt
}
```

**Richtig:**
```java
public double calculateAverage(double[] data) {
    double sum = 0;
    for (double value : data) {
        sum += value;
    }
    return sum / data.length;  // Rückgabe für Flexibilität
}

// Aufrufer entscheidet wie Ergebnis genutzt wird:
double avg = calculateAverage(temperatures);
System.out.println("Durchschnitt: " + avg);  // Jetzt geben wir aus
```

### Wann man Void nutzt (Ausgabe)

Nutze **void** Methoden, wenn der Hauptzweck **Anzeige oder Aktion** ist:

```java
// Anzeige-Methoden - void ist angemessen
public void displayMissionBanner() {
    System.out.println("=== MARS MISSION ===");
}

public void displaySystemStatus(String system, boolean safe) {
    if (safe) {
        System.out.println("[" + system + "] SICHER");
    } else {
        System.out.println("[" + system + "] UNSICHER");
    }
}
```

### Wann man Rückgabewerte nutzt

Nutze **Rückgabewerte**, wenn die Methode etwas **berechnet oder abruft**:

```java
// Berechnungs-Methoden - geben Wert zurück
public double calculateDistance(double start, double end) {
    return end - start;
}

public int countAboveThreshold(double[] data, double threshold) {
    int count = 0;
    for (double value : data) {
        if (value > threshold) count++;
    }
    return count;
}

public boolean isSystemSafe(double value, double min, double max) {
    return (value >= min && value <= max);
}
```

### Entscheidungsbaum

```
Berechnet oder ruft die Methode einen Wert ab?
├─ JA → Gebe den Wert zurück (nicht void)
│       Beispiel: calculateSpeed, findMaximum, isTemperatureSafe
│
└─ NEIN → Ist es hauptsächlich Anzeige oder Aktion?
          └─ JA → Nutze void (nicht zurückgeben)
                  Beispiel: displayStatus, printReport
```

---

## 11. Methodenkomposition (Methoden aufrufen Methoden)

### Was ist Methodenkomposition?

**Methodenkomposition** ist wenn Methoden andere Methoden aufrufen, um komplexe Aufgaben zu erfüllen. Das ist das Herzstück der modularen Programmierung!


/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

[ASCII Diagram Description: Method call stack diagram showing main() calling calculateDistance() with parameters, the method executing, return value flowing back, and main() continuing with the result using vertical stack visualization.]

Method Call Stack Visualization:

EXECUTION TIMELINE (top to bottom):

1. main() starts
+--------------------------------+
| main()                         |
| {                              |
|   double start = 123456.78;    |
|   double end = 123856.45;      |
|                                |
|   // Call calculateDistance    |
+--------------------------------+
         |
         | CALL with arguments (start, end)
         v

2. calculateDistance() executes
+--------------------------------+
| calculateDistance()            |
| Parameters received:           |
|   double startOdometer=123456.78|
|   double endOdometer=123856.45  |
| {                              |
|   double distance =            |
|     endOdometer - startOdometer|
|   // distance = 399.67         |
|                                |
|   return 399.67;  <-- RETURN   |
| }                              |
+--------------------------------+
         |
         | RETURN 399.67
         v

3. main() receives result and continues
+--------------------------------+
| main()                         |
| {                              |
|   double start = 123456.78;    |
|   double end = 123856.45;      |
|   double distance = 399.67;    | <-- Result stored
|                                |
|   // Use distance value:       |
|   System.out.println(distance);|
| }                              |
+--------------------------------+

**Caption:** Methods create a call stack. When main() calls calculateDistance(), execution transfers to that method. Parameters receive copies of argument values. The method executes, calculates the result, and returns it. Execution returns to main(), which continues with the returned value.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Einfaches Beispiel

```java
public void generateMissionReport() {
    displayMissionBanner();    // Rufe Methode 1 auf
    displaySeparator();        // Rufe Methode 2 auf
    displaySystemStatus();     // Rufe Methode 3 auf
    displaySeparator();        // Rufe Methode 4 auf
}
```

Eine Methode koordiniert andere!

### Integrations-Beispiel

```java
public void generateDistanceReport() {
    // Schritt 1: Daten abrufen (Methoden aufrufen)
    double start = getStartingOdometer();
    double end = getEndingOdometer();

    // Schritt 2: Berechnen (Methoden mit Parametern aufrufen)
    double distance = calculateDistance(start, end);
    double speed = calculateSpeed(distance, 5.5);
    double km = convertMetersToKilometers(distance);

    // Schritt 3: Ergebnisse anzeigen
    System.out.println("Entfernung: " + distance + " m");
    System.out.println("Entfernung: " + km + " km");
    System.out.println("Geschwindigkeit: " + speed + " m/h");
}
```

### Vorteile der Komposition

**1. Teilt komplexe Aufgaben in verwaltbare Stücke auf**

Anstatt einer 100-Zeilen-Methode, 10 Methoden mit je 10 Zeilen. Viel leichter zu verstehen!

**2. Wiederverwendbarkeit**

```java
// Diese Methoden können einzeln ODER in Komposition genutzt werden:
double distance = calculateDistance(start, end);  // Nutze allein

// Oder in Bericht:
public void generateReport() {
    double distance = calculateDistance(start, end);  // Nutze in Komposition
    ...
}
```

**3. Testbarkeit**

Teste jede Methode unabhängig:
```java
// Teste calculateDistance separat
double result = calculateDistance(100, 150);
assert result == 50;

// Teste calculateSpeed separat
double speed = calculateSpeed(50, 2.5);
assert speed == 20;

// Dann teste Komposition
generateReport();  // Zuversicht, dass jedes Stück funktioniert!
```

**4. Wartbarkeit**

Ändere eine Methode, ohne andere zu brechen:
```java
// Ändere Distanzberechnung
public double calculateDistance(double start, double end) {
    // Neue Formel oder Validierung
    return end - start;
}

// generateReport() funktioniert noch - es ruft die aktualisierte Methode auf!
```

### "Eine Methode, eine Aufgabe" Prinzip

Jede Methode sollte **eine klare Verantwortung** haben:

**Schlecht - Eine Methode macht alles:**
```java
public void processEverything() {
    // Überprüfe Sauerstoff
    double oxygen = 21.2;
    boolean oxygenSafe = (oxygen >= 19.5 && oxygen <= 23.5);

    // Überprüfe Temperatur
    double temp = 22.5;
    boolean tempSafe = (temp >= 18.0 && temp <= 27.0);

    // Überprüfe Druck
    double pressure = 98.7;
    boolean pressureSafe = (pressure >= 95.0 && pressure <= 105.0);

    // Berechne Gesundheit
    int health = 0;
    if (oxygenSafe) health += 25;
    if (tempSafe) health += 25;
    if (pressureSafe) health += 25;

    // Zeige alles an
    System.out.println("Sauerstoff: " + (oxygenSafe ? "SICHER" : "UNSICHER"));
    System.out.println("Temperatur: " + (tempSafe ? "SICHER" : "UNSICHER"));
    System.out.println("Druck: " + (pressureSafe ? "SICHER" : "UNSICHER"));
    System.out.println("Gesundheit: " + health);
}
```

**Gut - Mehrere fokussierte Methoden:**
```java
public boolean checkOxygenLevel(double oxygenPercent) {
    return (oxygenPercent >= 19.5 && oxygenPercent <= 23.5);
}

public boolean checkTemperature(double tempCelsius) {
    return (tempCelsius >= 18.0 && tempCelsius <= 27.0);
}

public boolean checkPressure(double pressureKPa) {
    return (pressureKPa >= 95.0 && pressureKPa <= 105.0);
}

public int calculateSystemHealth(boolean oxygen, boolean temp, boolean pressure) {
    int health = 0;
    if (oxygen) health += 25;
    if (temp) health += 25;
    if (pressure) health += 25;
    return health;
}

public void displaySystemStatus(String system, boolean safe) {
    System.out.println(system + ": " + (safe ? "SICHER" : "UNSICHER"));
}

public void generateLifeSupportReport() {
    // Koordiniere alle Überprüfungen
    boolean oxygenSafe = checkOxygenLevel(21.2);
    boolean tempSafe = checkTemperature(22.5);
    boolean pressureSafe = checkPressure(98.7);

    int health = calculateSystemHealth(oxygenSafe, tempSafe, pressureSafe);

    displaySystemStatus("Sauerstoff", oxygenSafe);
    displaySystemStatus("Temperatur", tempSafe);
    displaySystemStatus("Druck", pressureSafe);
    System.out.println("Gesundheit: " + health);
}
```

Viel klarer! Jede Methode hat eine Aufgabe, und die Koordinator-Methode orchestriert sie.

---

## 12. Hilfsmethoden und modulares Design

### Was sind Hilfsmethoden?

**Hilfsmethoden** sind Methoden, die andere Methoden unterstützen, indem sie spezifische Unteraufgaben handhaben. Sie sind die "hinter den Kulissen" Arbeiter, die die Arbeit der Haupt-Koordinator-Methode einfacher machen.

### Koordinator vs. Hilfsmuster

**Koordinator-Methode:**
- Orchestriert den Gesamtworkflow
- Ruft Hilfsmethoden in Sequenz auf
- Kombiniert Ergebnisse
- Oft void (zeigt Endergebnis an)

**Hilfsmethoden:**
- Handhaben spezifische Unteraufgaben
- Geben oft Werte zurück (damit Koordinator sie nutzen kann)
- Fokussierte Verantwortung
- Wiederverwendbar

### Beispiel: Lebenserhaltungs-Analyse

```java
// KOORDINATOR-METHODE
public void generateLifeSupportReport() {
    // 1. Überprüfe jedes Subsystem (rufe Hilfsmethoden auf)
    boolean oxygenSafe = checkOxygenLevel(21.2);
    boolean tempSafe = checkTemperature(22.5);
    boolean pressureSafe = checkPressure(98.7);
    boolean co2Safe = checkCO2Level(4200);

    // 2. Berechne Gesamtgesundheit (rufe Hilfsmethode auf)
    int health = calculateSystemHealth(oxygenSafe, tempSafe, pressureSafe, co2Safe);

    // 3. Zeige jedes System an (rufe Hilfsmethode auf)
    displaySystemStatus("Sauerstoff", oxygenSafe);
    displaySystemStatus("Temperatur", tempSafe);
    displaySystemStatus("Druck", pressureSafe);
    displaySystemStatus("CO2", co2Safe);

    // 4. Zeige Gesamtstatus an
    System.out.println("System-Gesundheit: " + health + "/100");
}

// HILFSMETHODE 1
public boolean checkOxygenLevel(double oxygenPercent) {
    return (oxygenPercent >= 19.5 && oxygenPercent <= 23.5);
}

// HILFSMETHODE 2
public int calculateSystemHealth(boolean o, boolean t, boolean p, boolean c) {
    int count = 0;
    if (o) count++;
    if (t) count++;
    if (p) count++;
    if (c) count++;
    return count * 25;
}

// HILFSMETHODE 3
public void displaySystemStatus(String systemName, boolean isSafe) {
    System.out.println("[" + systemName + "] " + (isSafe ? "SICHER" : "UNSICHER"));
}
```

### Vorteile modularen Designs

**1. Leichter zu verstehen**
- Lies Koordinator-Methode um Gesamtfluss zu verstehen
- Lies einzelne Hilfsmethoden um spezifische Logik zu verstehen
- Klare Trennung von Belangen

**2. Leichter zu testen**
- Teste jede Hilfsmethode unabhängig
- Überprüfe dass checkOxygenLevel(21.2) true zurückgibt
- Überprüfe dass calculateSystemHealth(true, true, false, true) 75 zurückgibt
- Teste dann Koordinator wissend dass Hilfsmethoden funktionieren

**3. Leichter wiederzuverwenden**
- Hilfsmethoden können aus verschiedenen Koordinatoren aufgerufen werden
- `displaySystemStatus()` funktioniert für jeden Systemtyp
- `calculateSystemHealth()` kann allein oder in Komposition aufgerufen werden

**4. Leichter zu warten**
- Ändere Sauerstoffschwelle: ändere EINE Methode (checkOxygenLevel)
- Füge neues System hinzu: füge neue Hilfsmethode hinzu, aktualisiere Koordinator
- Bug in CO2 Überprüfung: behebe EINE Methode, andere unbeein flusst

**5. Leichter zu erweitern**
- Willst du Feuchtigkeitsüberwachung hinzufügen?
  - Füge `checkHumidity()` Hilfsmethode hinzu
  - Aktualisiere `calculateSystemHealth()` um sie einzubeziehen
  - Rufe in `generateLifeSupportReport()` auf
- Meiste Code bleibt unverändert!

### Top-Down Design-Prozess

Wenn du einem komplexen Problem gegenüber stehst:

1. **Identifiziere die Hauptaufgabe** (Koordinator)
2. **Teile in Unteraufgaben** (Hilfsmethoden)
3. **Implementiere jede Unteraufgabe** als separate Methode
4. **Koordinator ruft Hilfsmethoden** in geeigneter Reihenfolge auf
5. **Teste jedes Stück** unabhängig
6. **Teste komplett System** (Koordinator)

**Beispiel: Missionsdata-Analyse**

1. Hauptaufgabe: Analysiere Temperatur-, Strahlungs-, Druckdaten
2. Unteraufgaben:
   - Berechne Durchschnitt (Hilfsmethode)
   - Finde Minimum (Hilfsmethode)
   - Finde Maximum (Hilfsmethode)
   - Zähle über Schwelle (Hilfsmethode)
   - Zeige Statistiken an (Hilfsmethode)
3. Implementiere jede Hilfsmethode
4. Koordinator ruft Hilfsmethoden für jeden Datentyp auf
5. Teste jede Hilfsmethode mit Beispieldaten
6. Teste Koordinator mit vollständigem Dataset

### Sichtbarkeit-Hinweis

Im Moment sind alle Methoden `public`. In Lektion 9 (Objektorientierte Programmierung) lernst du über `private` Hilfsmethoden, die nur innerhalb derselben Klasse aufgerufen werden können. Dies kapselt Implementierungsdetails weiter ein!

---

## 13. Integration mit vorherigen Lektionen

Methoden sind nicht eigenständig - sie integrieren sich mit allem, was du gelernt hast!

### Integration mit Lektion 1: Variablen und Datentypen

**Lokale Variablen in Methoden:**
```java
public double calculateSpeed(double distance, double time) {
    double speed = distance / time;  // Lokale Variable
    return speed;
}
```

**Parameter sind typisierte Variablen:**
```java
public void displayStatus(int sol, String status) {
    // sol ist int, status ist String
    System.out.println("[SOL " + sol + "] " + status);
}
```

**Rückgabetypen entsprechen Variablentypen:**
```java
public double getTemperature() {
    return -41.5;  // double Rückgabewert
}

double temp = getTemperature();  // Speichern in double Variable
```

### Integration mit Lektion 2: Bedingungen

**Bedingungen innerhalb Methoden:**
```java
public boolean isTemperatureSafe(double tempCelsius) {
    if (tempCelsius >= -50.0 && tempCelsius <= 0.0) {
        return true;
    } else {
        return false;
    }

    // Oder prägnanter:
    // return (tempCelsius >= -50.0 && tempCelsius <= 0.0);
}
```

**Boolesche Rückgabewerte für Entscheidungen:**
```java
public boolean checkOxygenLevel(double oxygenPercent) {
    return (oxygenPercent >= 19.5 && oxygenPercent <= 23.5);
}

// In Bedingung nutzen:
if (checkOxygenLevel(21.2)) {
    System.out.println("Sauerstoffniveau sicher");
} else {
    System.out.println("Sauerstoffniveau UNSICHER!");
}
```

**Multi-Pfad Logik in Methoden:**
```java
public String determineStatus(int healthScore) {
    if (healthScore >= 90) {
        return "AUSGEZEICHNET";
    } else if (healthScore >= 75) {
        return "GUT";
    } else if (healthScore >= 50) {
        return "BEFRIEDIGEND";
    } else {
        return "KRITISCH";
    }
}
```

### Integration mit Lektion 3: Schleifen

**Schleifen innerhalb Methoden:**
```java
public double calculateAverage(double[] data) {
    double sum = 0.0;

    for (double value : data) {  // Erweiterte for-each Schleife
        sum += value;
    }

    return sum / data.length;
}
```

**Akkumulator-Muster in Methoden:**
```java
public int countAboveThreshold(double[] data, double threshold) {
    int count = 0;  // Akkumulator

    for (double value : data) {
        if (value > threshold) {
            count++;  // Akkumuliere
        }
    }

    return count;
}
```

**Standard For-Schleife in Methoden:**
```java
public double findMaximum(double[] data) {
    double max = data[0];

    for (int i = 1; i < data.length; i++) {
        if (data[i] > max) {
            max = data[i];
        }
    }

    return max;
}
```

### Integration mit Lektion 4: Arrays

**Arrays als Methoden-Parameter:**
```java
public double calculateAverage(double[] data) {
    // data ist ein Array-Parameter
    // Kann data.length zugreifen
    // Kann durch Elemente iterieren
    double sum = 0.0;
    for (double value : data) {
        sum += value;
    }
    return sum / data.length;
}

// Aufrufen:
double[] temperatures = {-42.5, -38.9, -45.1};
double avg = calculateAverage(temperatures);
```

**Array-Elemente verarbeiten:**
```java
public int countInRange(double[] data, double min, double max) {
    int count = 0;

    for (double value : data) {  // Array-Durchlauf
        if (value >= min && value <= max) {  // Bedingte Überprüfung
            count++;
        }
    }

    return count;
}
```

**Array-Verarbeitungsmuster:**
```java
// Finde Minimum
public double findMinimum(double[] data) {
    double min = data[0];
    for (int i = 1; i < data.length; i++) {
        if (data[i] < min) {
            min = data[i];
        }
    }
    return min;
}

// Finde Maximum
public double findMaximum(double[] data) {
    double max = data[0];
    for (int i = 1; i < data.length; i++) {
        if (data[i] > max) {
            max = data[i];
        }
    }
    return max;
}
```

### Vollständiges Integrations-Beispiel

Dieses Beispiel kombiniert ALLE Lektionen (1-5):

```java
/**
 * Analysiere Temperaturdaten und bestimme Status
 *
 * INTEGRATION:
 * - Lektion 1 (Variablen): Lokale Variablen, Typen
 * - Lektion 2 (Bedingungen): Sicherheitsüberprüfungen, Entscheidungen
 * - Lektion 3 (Schleifen): Array-Durchlauf, Akkumulation
 * - Lektion 4 (Arrays): Array-Parameter, Verarbeitung
 * - Lektion 5 (Methoden): Modulare Organisation
 */
public void analyzeTemperatureData(double[] temperatures) {
    // Lektion 1: Variablen mit angemessenen Typen
    double sum = 0.0;
    double min = temperatures[0];
    double max = temperatures[0];
    int dangerousCount = 0;

    // Lektion 3: Schleife zur Datenverarbeitung
    // Lektion 4: Array-Durchlauf
    for (double temp : temperatures) {
        // Lektion 3: Akkumulator-Muster
        sum += temp;

        // Lektion 2: Bedingte Vergleiche
        if (temp < min) {
            min = temp;
        }
        if (temp > max) {
            max = temp;
        }

        // Lektion 2: Bedingte Zählung
        if (temp < -45.0 || temp > 0.0) {
            dangerousCount++;
        }
    }

    // Lektion 1: Berechne Durchschnitt
    double average = sum / temperatures.length;

    // Zeige Ergebnisse an (Lektion 5: void Methode zeigt an)
    System.out.println("Temperatur-Analyse:");
    System.out.println("  Minimum: " + min + " °C");
    System.out.println("  Maximum: " + max + " °C");
    System.out.println("  Durchschnitt: " + String.format("%.1f", average) + " °C");
    System.out.println("  Gefährliche Messwerte: " + dangerousCount);

    // Lektion 2: Entscheidung basierend auf Analyse
    if (dangerousCount > 0) {
        System.out.println("  STATUS: WARNUNG - Extreme Temperaturen erkannt");
    } else {
        System.out.println("  STATUS: Alle Temperaturen im sicheren Bereich");
    }
}
```

Diese eine Methode zeigt Beherrschung aller fünf Lektionen!

---

## 14. 7 häufige Methoden-Fallstricke

Das Verständnis häufiger Fehler hilft dir, sie zu vermeiden. Hier sind die 7 häufigsten Methoden-Fallstricke mit Präventionsstrategien.

### Fallstrick 1: Return-Anweisung in Nicht-Void-Methoden vergessen

**Was es ist:**
Methode hat einen Rückgabetyp, aber keine return-Anweisung.

**Warum es passiert:**
Schüler konzentrieren sich auf die Berechnung, vergessen aber das Ergebnis zurückzugeben.

**Beispiel (Falsch):**
```java
public double calculateSpeed(double distance, double time) {
    double speed = distance / time;
    // return-Anweisung fehlt!
}
```

**Compiler-Fehler:**
```
error: missing return statement
}
^
```

**Wie man es behebt:**
1. Überprüfe den Rückgabetyp in der Methodensignatur
2. Wenn es NICHT `void` ist, MUSST du eine return-Anweisung haben
3. Return-Anweisung muss einen Wert zurückgeben, der dem Rückgabetyp entspricht
4. Jeder Ausführungspfad muss eine return-Anweisung erreichen

**Beispiel (Richtig):**
```java
public double calculateSpeed(double distance, double time) {
    double speed = distance / time;
    return speed;  // Muss einen Wert zurückgeben!
}

// Oder prägnanter:
public double calculateSpeed(double distance, double time) {
    return distance / time;
}
```

**Präventions-Tipps:**
- Wenn der Rückgabetyp nicht void ist, schreibe sofort `return ...;` als Platzhalter
- Compiler fängt diesen Fehler - lese Fehlermeldungen sorgfältig
- Denke: "Welcher Wert sollte diese Methode zurückgeben?"
- Teste jede Methode während du sie schreibst

**Reflexions-Frage:**
Warum verlangt Java eine return-Anweisung für Nicht-Void-Methoden? (Antwort: Die Methode verspricht, einen Wert zurückzugeben - der Aufrufer ist darauf angewiesen!)

---

### Pitfall 2: Mismatched Parameter Types

**What It Is:**
Calling a method with arguments of the wrong type.

**Why It Happens:**
Not paying attention to the method signature, or confusing similar types (int vs. double, String vs. char).

**Example (Wrong):**
```java
// Method signature expects int and String:
public void displaySolStatus(int solNumber, String status) {
    System.out.println("[SOL " + solNumber + "] " + status);
}

// Wrong: passing String instead of int!
displaySolStatus("172", "ONLINE");  // ERROR

// Wrong: wrong order!
displaySolStatus("ONLINE", 172);  // ERROR
```

**Compiler Error:**
```
error: incompatible types: String cannot be converted to int
displaySolStatus("172", "ONLINE");
                 ^
```

**How to Fix It:**
1. Check method signature for parameter types
2. Match argument types exactly
3. Match argument order exactly
4. Use type conversion if needed (e.g., parse String to int)

**Example (Correct):**
```java
// Correct: int and String
displaySolStatus(172, "ONLINE");

// If you have String "172", convert it:
String solString = "172";
int solNumber = Integer.parseInt(solString);
displaySolStatus(solNumber, "ONLINE");
```

**Prevention Tips:**
- Always check method signature before calling
- Use BlueJ parameter dialog - it shows expected types
- Compiler error messages are helpful - read them!
- Be aware of similar types: int vs. double, String vs. char

**Reflection Question:**
Why is Java strict about parameter types? (Answer: Type safety prevents bugs - ensures method gets data it can handle correctly!)

---

### Pitfall 3: Ignoring Return Values

**What It Is:**
Calling a method that returns a value but not capturing or using the result.

**Why It Happens:**
Not understanding that the returned value needs to be stored or used.

**Example (Wrong):**
```java
public double calculateAverage(double[] data) {
    double sum = 0.0;
    for (double value : data) {
        sum += value;
    }
    return sum / data.length;
}

// Wrong: result is calculated but immediately lost!
calculateAverage(temperatures);

// Wrong: can't use result later
System.out.println("Average was: " + ???);  // We lost it!
```

**How to Fix It:**
1. Store return value in a variable
2. Or use return value directly in expression

**Example (Correct):**
```java
// Correct: store result
double avg = calculateAverage(temperatures);
System.out.println("Average: " + avg);

// Correct: use directly
System.out.println("Average: " + calculateAverage(temperatures));

// Correct: use in calculation
double totalDeviation = Math.abs(temperature - calculateAverage(temperatures));
```

**Prevention Tips:**
- If method returns a value, there's a reason - use it!
- Think: "What am I supposed to do with this result?"
- BlueJ shows return values in dialogs - pay attention
- Methods that calculate should return values

**Reflection Question:**
What's the point of a calculation method if you don't use the result? (Answer: None! Always capture return values.)

---

### Pitfall 4: Printing vs. Returning Confusion

**What It Is:**
Printing a value inside a method instead of returning it, or vice versa.

**Why It Happens:**
Not understanding the distinction between "calculate" (return) and "display" (print).

**Example (Wrong):**
```java
// Wrong: Should return, not print
public double calculateSpeed(double distance, double time) {
    double speed = distance / time;
    System.out.println(speed);  // Prints instead of returning
    // Missing return statement!
}

// Can't use result:
double speed = calculateSpeed(100, 5);  // ERROR - void method
if (calculateSpeed(100, 5) > 20) { ... }  // ERROR
```

**How to Fix It:**
1. **Calculation methods should RETURN values**
2. **Display methods should PRINT values**
3. Separate calculation from presentation

**Example (Correct):**
```java
// Correct: Calculation method returns value
public double calculateSpeed(double distance, double time) {
    return distance / time;  // Return for flexibility
}

// Correct: Display method prints formatted output
public void displaySpeed(double speed) {
    System.out.println("Speed: " + String.format("%.2f", speed) + " m/h");
}

// Using both:
double speed = calculateSpeed(100, 5);  // Calculate
displaySpeed(speed);                    // Display

// Or combine:
displaySpeed(calculateSpeed(100, 5));
```

**Mnemonic:**
**"Calculate = return, Display = print"**

**Why Returning Is Better for Calculations:**
```java
// Return value can be:
double speed = calculateSpeed(100, 5);

// 1. Stored
double mySpeed = speed;

// 2. Displayed (caller decides format)
System.out.println("Speed: " + speed);

// 3. Used in calculations
double doubleSpeed = speed * 2;

// 4. Used in conditionals
if (speed > 20) { ... }

// 5. Passed to other methods
analyzeSpeed(speed);
```

**Prevention Tips:**
- Ask: "Is this method calculating or displaying?"
- Calculation → return
- Display → print (void)
- Keep them separate!
- Read method names: "calculate" suggests return, "display" suggests print

**Reflection Question:**
Why is returning more flexible than printing for calculation methods? (Answer: Caller can use result many ways - print, store, calculate, decide. Printing limits use to display only.)

---

### Pitfall 5: Variable Scope Errors

**What It Is:**
Trying to access local variables outside their scope (outside the method where declared).

**Why It Happens:**
Not understanding that local variables only exist inside their method.

**Example (Wrong):**
```java
public void methodA() {
    double result = calculateSomething();
    // result only exists inside methodA
}

public void methodB() {
    System.out.println(result);  // ERROR: cannot find symbol 'result'
    // result is not in scope here!
}
```

**Compiler Error:**
```
error: cannot find symbol
    System.out.println(result);
                       ^
  symbol:   variable result
  location: class Exercise02
```

**How to Fix It:**
**Option 1: Pass via parameter**
```java
public void methodA() {
    double result = calculateSomething();
    methodB(result);  // Pass as argument
}

public void methodB(double value) {  // Receive as parameter
    System.out.println(value);  // Now in scope
}
```

**Option 2: Return and capture**
```java
public double methodA() {
    double result = calculateSomething();
    return result;  // Return the value
}

public void methodB() {
    double value = methodA();  // Capture return value
    System.out.println(value);
}
```

**Visual Scope Diagram:**
```
┌─────────────────────────────────────┐
│ Method: methodA()                   │
│  ┌───────────────────────────────┐  │
│  │ double result = 42.0;         │  │
│  │ ← result exists HERE          │  │
│  └───────────────────────────────┘  │
└─────────────────────────────────────┘

┌─────────────────────────────────────┐
│ Method: methodB()                   │
│  ┌───────────────────────────────┐  │
│  │ System.out.println(result);   │  │
│  │ ← result does NOT exist here! │  │
│  └───────────────────────────────┘  │
└─────────────────────────────────────┘
```

**Prevention Tips:**
- Local variables only exist in their method
- Use parameters to pass data INTO methods
- Use return values to pass data OUT OF methods
- Compiler error "cannot find symbol" usually means scope issue
- Visual diagrams help - draw scope boundaries

**Reflection Question:**
Why does Java enforce local variable scope? (Answer: Encapsulation - methods are independent units. Prevents unintended interactions between methods.)

---

### Pitfall 6: Pass-By-Value Misunderstanding

**What It Is:**
Expecting parameter changes inside a method to affect the original variable.

**Why It Happens:**
Not understanding that primitive parameters are copies.

**Example (Wrong Understanding):**
```java
public void doubleValue(int number) {
    number = number * 2;  // Changes LOCAL copy only
    System.out.println("Inside method: " + number);
}

// Calling code:
int x = 5;
doubleValue(x);
System.out.println("After method: " + x);  // Still 5, not 10!
```

**Output:**
```
Inside method: 10
After method: 5      ← Original unchanged!
```

**Why This Happens:**
```
Original variable:  x = 5
                    ↓ (copy value)
Parameter:          number = 5  ← This is a COPY
                    ↓ (modify copy)
                    number = 10  ← Copy changed
                    ↓ (method returns)
Original variable:  x = 5  ← Original unchanged
```

**How to Fix It:**
Use return values to get modified data:

```java
public int doubleValue(int number) {
    return number * 2;  // Return modified value
}

// Calling code:
int x = 5;
x = doubleValue(x);  // Assign return value back to x
System.out.println("After method: " + x);  // Now 10!
```

**Prevention Tips:**
- Parameters are copies (for primitives: int, double, boolean, char)
- To modify a value, return the new value
- Can't change original by modifying parameter
- Objects/arrays behave differently (covered in Lesson 9)

**Clarification:**
This applies to **primitives**. Objects and arrays have reference behavior (Lesson 9).

**Reflection Question:**
Why is pass-by-value safer than pass-by-reference? (Answer: Prevents accidental modifications - method can't change original unless you explicitly assign return value.)

---

### Pitfall 7: Shadowing Parameters with Local Variables

**What It Is:**
Declaring a local variable with the same name as a parameter.

**Why It Happens:**
Accidentally reusing a parameter name for a local variable.

**Example (Wrong):**
```java
public double calculateArea(double radius) {
    double radius = 10.0;  // Shadows parameter!
    // Now 'radius' refers to local variable (10.0), not parameter
    return Math.PI * radius * radius;
}

// Calling:
double area = calculateArea(5.0);  // Expects area for radius 5.0
// But always calculates for radius 10.0!
```

**Compiler Warning:**
```
warning: local variable radius hides a parameter
    double radius = 10.0;
           ^
```

**Why This Is Bad:**
- Parameter `radius` is hidden by local variable
- Method ignores the passed argument
- Very confusing and error-prone

**How to Fix It:**
Use distinct names:

```java
public double calculateArea(double radius) {
    double area = Math.PI * radius * radius;  // Different name
    return area;
}

// Or directly:
public double calculateArea(double radius) {
    return Math.PI * radius * radius;  // No local variable needed
}
```

**Prevention Tips:**
- Use distinct names for parameters and local variables
- Parameters: describe input (radius, distance, value)
- Local variables: describe result (area, speed, result)
- Compiler warnings help - don't ignore them!
- Think: "Is this name already used as a parameter?"

**Reflection Question:**
What happens when a local variable shadows a parameter? (Answer: Local variable "wins" - parameter becomes inaccessible, leading to bugs.)

---

### Zusammenfassung der 7 Fallstricke

| # | Fallstrick | Prävention |
|---|-----------|------------|
| 1 | Return-Anweisung fehlt | Wenn nicht void, MUSS passenden Typ zurückgeben |
| 2 | Nicht übereinstimmende Parameter-Typen | Überprüfe Signatur, stimme Typen genau ab |
| 3 | Rückgabewerte ignorieren | Erfasse oder nutze immer Rückgabewerte |
| 4 | Ausgabe vs. Rückgabe | Berechnung = Rückgabe, Anzeige = Ausgabe |
| 5 | Variable Gültigkeitsbereich-Fehler | Nutze Parameter/Rückgaben um Daten zu übergeben |
| 6 | Übergabe-nach-Wert-Verwirrung | Gebe modifizierte Werte zurück, erwarte keine Parameteränderungen |
| 7 | Parameter verschatten | Nutze verschiedene Namen für Parameter und lokale Variablen |

Studiere diese sorgfältig! Sie sind die häufigsten Methoden-Fehler.

---

## 15. Aufgabenbeschreibungen

### Aufgabe 1: Missionssteuerungs-Kommunikation

**Datei:** `Exercise01.java`
**Sol-Bereich:** Sol 172-178 (7 Sols)
**Zeitschätzung:** 30-40 Minuten
**Gerüstbau:** Umfangreich (60% bereitgestellt)

**Lern-Fokus:**
- Void-Methoden ohne Parameter
- Void-Methoden mit Parametern
- Methoden-Aufrufe
- Wiederholte Aktionen organisieren

**Missionskontext:**
Erstelle Missionssteuerungs-Kommunikationsmethoden, die formatierte Statusmeldungen anzeigen. Du wirst wiederholte Anzeige-Muster in wiederverwendbaren Methoden kapseln.

**Erforderliche Methoden:**

1. **`displayMissionBanner()`** - Void, keine Parameter
   - Zeige Missionssteuerungs-Header an
   - Immer gleiche Ausgabe
   - Demonstriert grundlegende Methoden-Kapselung

2. **`displaySeparator()`** - Void, keine Parameter
   - Gib Trennlinie aus (48 Gleichheitszeichen)
   - Wiederverwendbares Format-Element

3. **`displaySolStatus(int solNumber, String status)`** - Void, mit Parametern
   - Zeige Sol-spezifischen Status an
   - Parameter passen Ausgabe an
   - Format: `[SOL ###] STATUS: Nachricht`

4. **`displaySensorAlert(String sensorName, double value, String unit)`** - Void, mit Parametern
   - Zeige Sensor-Alarm mit allen Details an
   - Drei Parameter verschiedener Typen
   - Format: `[ALERT] SensorName: Wert Einheit`

**Was du lernen wirst:**
- Wie man Void-Methoden definiert
- Wann man Parameter nutzt
- Wie Methoden Code besser organisieren
- Wie eine Methode mehrere Fälle handhaben kann (via Parameter)

**Erwartete Fertigstellung:**
- 4 Methoden implementiert
- Programm kompiliert ohne Fehler
- Ausgabe entspricht erwartetes Format
- Reflexions-Fragen beantwortet

---

### Aufgabe 2: Rover-Entfernungs-Berechnungen

**Datei:** `Exercise02.java`
**Sol-Bereich:** Sol 179-188 (10 Sols)
**Zeitschätzung:** 35-45 Minuten
**Gerüstbau:** Moderat (40% bereitgestellt)

**Lern-Fokus:**
- Methoden mit Rückgabewerten (keine Parameter)
- Methoden mit Parametern und Rückgabewerten
- Rückgabewerte in Berechnungen nutzen
- Rückgabe vs. Ausgabe unterscheiden

**Missionskontext:**
Erstelle Berechnungs-Methoden für Rover-Navigation. Methoden berechnen Entfernungen, Geschwindigkeiten und Reisezeiten basierend auf Sensordaten.

**Erforderliche Methoden:**

1. **`getStartingOdometer()`** - Gibt double zurück, keine Parameter (BEISPIEL BEREITGESTELLT)
   - Gibt Anfangs-Odometer-Messwert zurück
   - Demonstriert einfache Rückgabe

2. **`getEndingOdometer()`** - Gibt double zurück, keine Parameter
   - Gibt End-Odometer-Messwert zurück
   - DU implementierst nach dem Muster

3. **`calculateDistance(double start, double end)`** - Gibt double zurück (BEISPIEL BEREITGESTELLT)
   - Berechnet zurückgelegte Entfernung
   - Zeigt Parameter + Rückgabewert

4. **`calculateSpeed(double distance, double time)`** - Gibt double zurück
   - Berechnet Durchschnittsgeschwindigkeit
   - Formel: Geschwindigkeit = Entfernung / Zeit
   - DU implementierst

5. **`convertMetersToKilometers(double meters)`** - Gibt double zurück
   - Einheiten-Konvertierung
   - Formel: km = Meter / 1000
   - DU implementierst

6. **`calculateFuelEfficiency(double distance, double fuel)`** - Gibt double zurück
   - Berechnet Meter pro Liter
   - Formel: Effizienz = Entfernung / Treibstoff
   - DU implementierst

7. **`displayDistanceReport()`** - Void-Methode
   - KOORDINATOR-Methode
   - Ruft ALLE Berechnungs-Methoden auf
   - Demonstriert Methodenkomposition
   - DU implementierst

**Was du lernen wirst:**
- Wie man Werte aus Methoden zurückgibt
- Warum Rückgabe flexibler ist als Ausgabe
- Wie man Rückgabewerte in anderen Berechnungen nutzt
- Methodenkomposition (Methoden rufen Methoden auf)

**Schlüssel-Konzept:**
"Berechnung = Rückgabe, Anzeige = Ausgabe"

**Erwartete Fertigstellung:**
- 5 TODOs implementiert
- Alle Berechnungen korrekt
- Rückgabewerte richtig genutzt
- Vollständiger Entfernungs-Bericht generiert

---

### Aufgabe 3: Lebenserhaltungs-System-Manager

**Datei:** `Exercise03.java`
**Sol-Bereich:** Sol 189-203 (15 Sols)
**Zeitschätzung:** 45-60 Minuten
**Gerüstbau:** Leicht (20% bereitgestellt)

**Lern-Fokus:**
- Komplexe Systeme in mehrere Methoden aufteilen
- Methoden rufen andere Methoden auf (Komposition)
- Boolesche Rückgabewerte für Entscheidungslogik
- Integration mit Bedingungen aus Lektion 2

**Missionskontext:**
Erstelle ein modulares Lebenserhaltungs-Überwachungs-System mit mehreren Subsystemen (Sauerstoff, Temperatur, Druck, CO2). Jedes Subsystem hat seine eigene Check-Methode, und eine Koordinator-Methode kombiniert alle Überprüfungen in einen umfassenden Bericht.

**Bereitgestellte System-Konstanten:**
- Sauerstoff-Bereich: 19,5% - 23,5%
- Temperatur-Bereich: 18,0°C - 27,0°C
- Druck-Bereich: 95,0 kPa - 105,0 kPa
- CO2-Maximum: 5000 PPM
- Notfall-Schwelle: 75

**Required Methods:**

1. **`checkOxygenLevel(double oxygenPercent)`** - Returns boolean
   - Safe if between min and max
   - Demonstrates range checking

2. **`checkTemperature(double tempCelsius)`** - Returns boolean
   - Similar pattern to oxygen

3. **`checkPressure(double pressureKPa)`** - Returns boolean
   - Consistent pattern

4. **`checkCO2Level(double co2PPM)`** - Returns boolean
   - Safe if BELOW maximum (different logic)

5. **`calculateSystemHealth(boolean o, boolean t, boolean p, boolean c)`** - Returns int
   - 25 points per safe system
   - All safe = 100 points

6. **`isEmergencyStatus(int healthScore)`** - Returns boolean
   - Emergency if health < 75

7. **`displaySystemStatus(String systemName, boolean isSafe)`** - Void
   - Display SAFE ✓ or UNSAFE ✗

8. **`generateLifeSupportReport()`** - Void, COORDINATOR
   - Calls ALL helper methods
   - Generates comprehensive report
   - Demonstrates method composition

**What You'll Learn:**
- How to break complex problems into multiple methods
- Boolean return values for clear yes/no answers
- Method composition (coordinator + helpers)
- "One method, one job" principle
- Integration with conditionals from Lesson 2

**Design Challenge:**
You'll create a modular system where each piece can be tested independently, then combined into a comprehensive report.

**Expected Completion:**
- 8 methods implemented
- Each subsystem check works correctly
- Health calculation accurate
- Complete life support report generated
- Reflection on modular design benefits

---

### Exercise 4: Mission Data Analyzer (Extension Challenge)

**File:** `Exercise04_Extension.java`
**Sol Range:** Sol 204-212 (9 Sols)
**Time Estimate:** 55-70 minutes
**Scaffolding:** Minimal (10% provided)

**Learning Focus:**
- Full integration of Lessons 1-5
- Student-designed modular solution
- Arrays processed with methods
- Demonstrating cumulative mastery

**Mission Context:**
**THIS IS YOUR CHALLENGE!** You are given three arrays of mission data (temperature, radiation, pressure) collected over 9 Sols. Design your own modular solution to analyze this data comprehensively.

**Data Provided:**
- Temperature array (9 readings in °C)
- Radiation array (9 readings in mSv/h)
- Pressure array (9 readings in kPa)

**Required Analysis Operations:**

**For Each Data Type:**
1. Calculate average
2. Find minimum value
3. Find maximum value
4. Count values meeting specific threshold

**Specific Requirements:**
- Temperature: Count readings below -43°C
- Radiation: Count readings above 0.23 mSv/h
- Pressure: Count readings in safe range 98.0-99.5 kPa

**Overall:**
- Display all statistics in organized format
- Generate comprehensive mission summary

**Design Freedom:**
YOU decide:
- How many methods to create
- What each method does
- How to organize the solution
- Which methods are reusable
- How to coordinate everything

**Suggested Methods (not required - design your own!):**
- `calculateAverage(double[] data)` - Works for any array
- `findMinimum(double[] data)` - Reusable
- `findMaximum(double[] data)` - Reusable
- `countAboveThreshold(double[] data, double threshold)` - Flexible
- `countBelowThreshold(double[] data, double threshold)` - Flexible
- `countInRange(double[] data, double min, double max)` - For pressure
- `displayStatistics(String type, double min, double max, double avg)` - Display helper
- `generateAnalysisReport(...)` - Main coordinator

**What You'll Learn:**
- How to design modular solutions independently
- Which methods should be reusable
- How to coordinate multiple methods
- Full integration of all five lessons
- Design thinking and decision making

**Integration Points:**
- **Lesson 1 (Variables):** Store calculated results
- **Lesson 2 (Conditionals):** Threshold filtering and counting
- **Lesson 3 (Loops):** Process array elements
- **Lesson 4 (Arrays):** Data structures holding sensor readings
- **Lesson 5 (Methods):** Modular organization of all logic

**Expected Completion:**
- 6-10 methods created
- Reusable methods identified
- Complete analysis for all three data types
- Comprehensive report generated
- Reflection on design decisions

**Success Criteria:**
- Demonstrates mastery of modular design
- Shows reusability (same methods work for different data)
- Separates calculation from display
- Integrates all previous lessons successfully

This exercise demonstrates you've mastered the fundamentals of programming!

---

## 16. Reflexionsfragen

Reflection questions help you think about WHY, not just HOW. Answer these thoughtfully after completing each exercise.

### Exercise 1 Reflection

**Q1: What is the benefit of using methods instead of writing the same `System.out.println()` code multiple times?**

Think about:
- Code organization and clarity
- Maintenance (what if the format needs to change?)
- Reusability across the program

**Q2: How do parameters make methods more flexible?**

Think about:
- How many Sols do we need to handle?
- Would you want a separate method for each Sol number?
- What if we need to display 100 different status messages?

**Q3: Can a void method call another void method? Give an example from your code.**

Think about:
- Method composition
- Could `displayMissionBanner()` call `displaySeparator()` at the end?
- What would that look like?

---

### Exercise 2 Reflection

**Q1: Why should calculation methods return values instead of printing them?**

Think about:
- What if you need the distance value for other calculations?
- Can you use a printed value in a conditional?
- Which is more flexible: return or print?

**Q2: What happens if you call a method that returns a value but don't store or use the result?**

Think about:
- The method still executes
- The value is calculated
- But then what happens to that value?

**Q3: Could you combine all calculations into one big method? What would be the disadvantages?**

Think about:
- Testing individual calculations
- Reusing calculations in different contexts
- Clarity and readability
- "One method, one job" principle

---

### Exercise 3 Reflection

**Q1: Why create separate check methods for each system instead of one big method?**

Think about:
- Testing each check independently
- Modifying one system without affecting others
- Clarity of code
- "One method, one job" principle

**Q2: How does returning boolean values make your code more readable?**

Think about:
- `if (oxygenSafe)` vs `if (oxygenStatus == 1)`
- Self-documenting code
- Clear yes/no answers

**Q3: If you needed to add a new subsystem (e.g., humidity), what would you need to modify?**

Think about:
- Would you need to change existing check methods?
- How many methods would you add?
- How does modular design make this easier?

---

### Exercise 4 Reflection

**Q1: How did you decide which methods to create?**

Think about:
- What operations are repeated?
- What could be reused for different data types?
- Breaking the problem into manageable pieces

**Q2: Which methods could be reused for all three data types (temperature, radiation, pressure)?**

Think about:
- Generic vs. specific methods
- Parameters that make methods flexible
- "Write once, use many times"

**Q3: How does breaking the problem into methods make debugging easier?**

Think about:
- Testing individual methods
- Isolating problems
- Verifying each piece works before combining

**Q4: If you needed to add a fourth data type (battery levels), how many new methods would you need to write?**

Think about:
- Which existing methods could you reuse?
- What demonstrates good modular design?
- How does reusability save time?

**Q5: What did you learn about modular design from this exercise?**

Think about:
- Benefits of breaking problems into methods
- Separation of concerns
- Reusability
- "One method, one job" principle
- Integration of all lessons

---

### General Method Design Reflection

**Q: When should you create a new method?**

Consider creating a method when:
- You're repeating the same code
- A task has one clear responsibility
- You want to test a piece independently
- The code would be clearer with a descriptive method name
- You want to reuse logic in multiple places

**Q: How do you know if a method should return a value or be void?**

Think about:
- Is it calculating something? → Return
- Is it displaying something? → Void
- "Calculate = return, Display = print"

**Q: What makes a good method name?**

Good method names:
- Start with a verb (action)
- Are descriptive (clear what method does)
- Use camelCase
- Examples: `calculateSpeed`, `displayStatus`, `checkOxygenLevel`, `isTemperatureSafe`

---

## 17. Zusätzliche Herausforderungen

Nach Abschluss aller vier Aufgaben fordere dich mit diesen Erweiterungen selbst heraus!

### Challenge 1: Enhanced Communications

Extend Exercise 1 with additional features:

**Add Color-Coded Alerts:**
```java
/**
 * Display sensor alert with severity-based formatting
 * @param sensorName Sensor name
 * @param value Reading value
 * @param unit Unit of measurement
 * @param severity "LOW", "MEDIUM", or "HIGH"
 */
public void displaySensorAlertWithSeverity(String sensorName, double value,
                                           String unit, String severity) {
    // Add different formatting based on severity
    // LOW: [INFO] ...
    // MEDIUM: [CAUTION] ...
    // HIGH: [CRITICAL] ...
}
```

**Multi-Line Formatted Banner:**
```java
public void displayEnhancedBanner() {
    // Create more elaborate banner
    // Include mission details, current Sol, system status
}
```

**Timestamp Formatting:**
```java
/**
 * Display message with Sol and time
 * @param sol Sol number
 * @param hour Hour (0-23)
 * @param minute Minute (0-59)
 * @param message Message to display
 */
public void displayTimestampedMessage(int sol, int hour, int minute, String message) {
    // Format: [SOL ### - HH:MM] message
}
```

---

### Challenge 2: Advanced Calculations

Extend Exercise 2 with more complex calculations:

**Acceleration Calculation:**
```java
/**
 * Calculate acceleration (change in speed over time)
 * @param initialSpeed Starting speed (m/h)
 * @param finalSpeed Ending speed (m/h)
 * @param time Time period (hours)
 * @return Acceleration in m/h²
 */
public double calculateAcceleration(double initialSpeed, double finalSpeed, double time) {
    // Formula: acceleration = (finalSpeed - initialSpeed) / time
}
```

**Estimated Arrival Time:**
```java
/**
 * Estimate arrival time at destination
 * @param currentDistance Distance to destination (meters)
 * @param averageSpeed Current average speed (m/h)
 * @return Estimated time to arrival (hours)
 */
public double estimateArrivalTime(double currentDistance, double averageSpeed) {
    // Formula: time = distance / speed
}
```

**Multiple Unit Conversions:**
```java
public double convertMetersToFeet(double meters) { ... }
public double convertKilometersToMiles(double km) { ... }
public double convertSpeedToMPH(double metersPerHour) { ... }
```

---

### Challenge 3: Complex Life Support

Extend Exercise 3 with advanced features:

**Trending Analysis:**
```java
/**
 * Determine if value is improving or worsening
 * @param currentValue Current reading
 * @param previousValue Previous reading
 * @param isLowerBetter true if lower values are better
 * @return "IMPROVING", "STABLE", or "WORSENING"
 */
public String analyzeTrend(double currentValue, double previousValue, boolean isLowerBetter) {
    // Compare values and determine trend
}
```

**Predictive Analysis:**
```java
/**
 * Predict future value based on trend
 * @param current Current value
 * @param previous Previous value
 * @param timeSteps Number of time periods into future
 * @return Predicted value
 */
public double predictFutureValue(double current, double previous, int timeSteps) {
    // Calculate rate of change
    // Project into future
}
```

**Emergency Response Recommendations:**
```java
/**
 * Generate emergency response recommendations
 * @param oxygenSafe Is oxygen safe?
 * @param tempSafe Is temperature safe?
 * @param pressureSafe Is pressure safe?
 * @param co2Safe Is CO2 safe?
 */
public void generateEmergencyRecommendations(boolean oxygenSafe, boolean tempSafe,
                                             boolean pressureSafe, boolean co2Safe) {
    // Display specific actions for each unsafe system
}
```

---

### Challenge 4: Statistical Analysis

Extend Exercise 4 with advanced statistics:

**Median Calculation:**
```java
/**
 * Calculate median value (requires sorting)
 * @param data Array of values
 * @return Median value
 */
public double calculateMedian(double[] data) {
    // Sort array (Arrays.sort or implement bubble sort)
    // Find middle value
    // If even length, average two middle values
}
```

**Standard Deviation:**
```java
/**
 * Calculate standard deviation
 * @param data Array of values
 * @return Standard deviation
 */
public double calculateStandardDeviation(double[] data) {
    // 1. Calculate mean
    // 2. Calculate squared differences from mean
    // 3. Calculate average of squared differences (variance)
    // 4. Take square root of variance
}
```

**Outlier Detection:**
```java
/**
 * Identify outliers (values far from average)
 * @param data Array of values
 * @param threshold How many standard deviations away
 * @return Count of outliers
 */
public int countOutliers(double[] data, double threshold) {
    // Calculate mean and standard deviation
    // Count values more than threshold std devs from mean
}
```

**Data Comparison Across Sols:**
```java
/**
 * Compare two data sets
 * @param set1 First data set
 * @param set2 Second data set
 * @return "IMPROVING", "STABLE", or "DECLINING"
 */
public String compareDataSets(double[] set1, double[] set2) {
    // Compare averages, trends, variability
}
```

---

### Challenge 5: Method Efficiency Analysis

Compare different approaches:

**Iterative vs. Method-Based:**
```java
// Approach 1: Everything in one method (no helpers)
public void analyzeDataIterative(double[] temps, double[] radiation, double[] pressure) {
    // All logic inline - no helper methods
}

// Approach 2: Modular with helper methods
public void analyzeDataModular(double[] temps, double[] radiation, double[] pressure) {
    // Uses calculateAverage(), findMinimum(), findMaximum(), etc.
}
```

**Reflection:**
- Which is more readable?
- Which is easier to test?
- Which is easier to maintain?
- Which would you prefer for a real project?

---

## 18. Sol-Nummerierungsreferenz

Diese Lektion setzt die Mars-Missions-Erzählung chronologisch fort.

### Vollständige Missions-Zeitleiste

| Lektion | Sol-Bereich | Dauer | Thema |
|---------|-------------|-------|-------|
| Lektion 1 | Sol 1-30 | 30 Sols | Variablen und Datentypen |
| Lektion 2 | Sol 31-60 | 30 Sols | Bedingungen und Boolesche Logik |
| Lektion 3 | Sol 90-130 | 41 Sols | Schleifen und Iteration |
| Lektion 4 | Sol 131-171 | 41 Sols | Arrays und Sammlungen |
| **Lektion 5** | **Sol 172-212** | **41 Sols** | **Methoden und modulare Programmierung** |
| Lektion 6 | Sol 213+ | TBD | Such-Algorithmen |

### Lektion 5 Aufschlüsselung

| Aufgabe | Sol-Bereich | Dauer | Lern-Fokus | Gerüstbau |
|---------|-------------|-------|-----------|----------|
| Aufgabe 1 | Sol 172-178 | 7 Sols | Void-Methoden (ohne/mit Parametern) | 60% |
| Aufgabe 2 | Sol 179-188 | 10 Sols | Rückgabewerte | 40% |
| Aufgabe 3 | Sol 189-203 | 15 Sols | Methodenkomposition, Integration | 20% |
| Aufgabe 4 | Sol 204-212 | 9 Sols | Vollständige Integration, Schüler-Design | 10% |

**Gesamt:** 41 Sols (konsistent mit Lektionen 3 und 4)

### Erzählungs-Kontinuität

**Missions-Fortschritt:**
- Sols 1-171: Etablierte fundamentale Programmierfertigkeiten
- **Sols 172-212: Lernen Code modular zu organisieren**
  - Sol 172-178: Kommunikationssysteme
  - Sol 179-188: Navigations-Berechnungen
  - Sol 189-203: Lebenserhaltungs-Überwachung
  - Sol 204-212: Umfassende Daten-Analyse
- Sol 213+: Erweiterte Algorithmen und Datenverarbeitung

Die Mission wächst in Komplexität, während deine Programmierfertigkeiten voranschreiten!

---

## 19. Glossar der Methoden-Begriffe

**Methode**
Ein benannter Codeblock, der eine bestimmte Aufgabe ausführt. Kann mehrmals aufgerufen (aufgefordert) werden.

**Methodensignatur**
Die Deklaration einer Methode einschließlich Rückgabetyp, Name und Parameterliste.
Beispiel: `public double calculateSpeed(double distance, double time)`

**Parameter**
Eine Variable in einer Methodensignatur, die Eingabewerte akzeptiert. Definiert mit Typ und Name.
Beispiel: In `displayStatus(int sol, String message)`, sind `sol` und `message` Parameter.

**Argument**
Der tatsächliche Wert, der beim Aufrufen an eine Methode übergeben wird.
Beispiel: In `displayStatus(172, "ONLINE")`, sind `172` und `"ONLINE"` Argumente.

**Rückgabetyp**
Der Datentyp des Wertes, den eine Methode zurückgibt. Kann void (keine Rückgabe), int, double, boolean, String usw. sein.

**Rückgabewert**
Das Ergebnis, das eine Methode über eine return-Anweisung an ihren Aufrufer zurücksendet.

**Return-Anweisung**
Das `return` Schlüsselwort gefolgt von einem Wert (für Nicht-Void-Methoden).
Beispiel: `return distance / time;`

**Void-Methode**
Eine Methode, die Aktionen ausführt, aber keinen Wert zurückgibt.
Beispiel: `public void displayBanner() { ... }`

**Lokale Variable**
Eine Variable, die innerhalb einer Methode deklariert wird. Nur innerhalb dieser Methode zugänglich. Zerstört wenn Methode zurückkehrt.

**Gültigkeitsbereich**
Der Bereich des Codes, in dem auf eine Variable zugegriffen werden kann. Lokale Variablen haben Methoden-Gültigkeitsbereich.

**Übergabe nach Wert**
Wenn Parameter Kopien von Originalwerten sind. Gilt für primitive Typen (int, double, boolean, char). Änderungen an Parametern beeinflussen Originale nicht.

**Hilfsmethode**
Eine Methode, die eine andere Methode unterstützt, indem sie eine bestimmte Unteraufgabe verwaltet. Wird oft von einer Koordinator-Methode aufgerufen.

**Methodenkomposition**
Wenn Methoden andere Methoden aufrufen, um komplexe Aufgaben zu erfüllen. Demonstriert modulares Design.

**Modulares Design**
Aufteilen eines Programms in separate, wiederverwendbare Methoden, bei denen jede Methode eine klare Verantwortung hat.

**Trennung von Belangen**
Aufteilung der Funktionalität, so dass jede Methode einen spezifischen Zweck hat (z.B. Berechnung von Anzeige trennen).

**Methodenaufruf / Aufrufen**
Verwendung einer Methode durch Schreiben ihres Namens und Übergeben von Argumenten (falls nötig).
Beispiel: `double speed = calculateSpeed(100.0, 5.0);`

**Methodenrumpf**
Der Codeblock innerhalb der Methode, zwischen den öffnenden und schließenden Klammern `{ }`.

**Koordinator-Methode**
Eine Methode, die mehrere Hilfsmethoden orchestriert, um eine komplexe Aufgabe zu erfüllen.
Beispiel: `generateLifeSupportReport()` ruft mehrere Check-Methoden auf.

**Boolesche Methode**
Eine Methode, die einen booleschen (true/false) Wert zurückgibt. Oft mit is/has/can Präfix benannt.
Beispiel: `isTemperatureSafe()`, `hasValidData()`, `canProceed()`

**camelCase**
Benennungskonvention für Methoden und Variablen. Mit Kleinbuchstabe beginnen, jeden weiteren Wort kapitalisieren.
Beispiel: `calculateAverageSpeed`, `displaySensorAlert`

---

## 20. Vorschau auf Lektion 6

Jetzt, wo du Methoden und modulare Programmierung beherrschst, bist du bereit für die nächste Herausforderung: **Such-Algorithmen**!

### Lektion 6: Such-Algorithmen

**Was du lernen wirst:**

**Lineare Suche**
- Durchsuche Daten sequenziell
- Überprüfe jedes Element bis Ziel gefunden
- Funktioniert mit unsortierten Daten
- Einfach aber möglicherweise langsam für große Datensets

**Binäre Suche**
- Durchsuche sortierte Daten effizient
- Teile-und-herrsche Strategie
- Viel schneller für große sortierte Datensets
- Erfordert dass Daten zuerst sortiert werden

**Wann man jede nutzt**
- Lineare Suche: Unsortierte Daten, kleine Datensets
- Binäre Suche: Sortierte Daten, große Datensets
- Leistungs-Vergleiche
- Big-O Notation Einführung (O(n) vs. O(log n))

**Such-Methoden Design**
- Methoden, die Ergebnisse zurückgeben (Index, Wert, Boolean)
- Such-Methoden als wiederverwendbare Komponenten
- Integration mit Arrays und Methoden

### Warum Methoden für Suche wichtig sind

**Modulare Such-Algorithmen:**
```java
/**
 * Lineare Suche - finde Ziel in Array
 * @param data Array zum Durchsuchen
 * @param target Zu findeneder Wert
 * @return Index wo gefunden, oder -1 falls nicht gefunden
 */
public int linearSearch(int[] data, int target) {
    for (int i = 0; i < data.length; i++) {
        if (data[i] == target) {
            return i;  // Gefunden! Gebe Index zurück
        }
    }
    return -1;  // Nicht gefunden
}
```

Such-Algorithmen werden als Methoden implementiert, weil:
- **Wiederverwendbar** - Durchsuche verschiedene Arrays mit gleicher Methode
- **Testbar** - Überprüfe dass Suche mit verschiedenen Test-Fällen funktioniert
- **Klar** - Methodenname dokumentiert was es tut
- **Flexibel** - Rückgabewert kann auf verschiedene Arten genutzt werden

### Integration mit vorherigen Lektionen

Lektion 6 baut auf allem, das du gelernt hast:
- **Lektion 1 (Variablen):** Index-Variablen, Zielwerte
- **Lektion 2 (Bedingungen):** Vergleichslogik, gefunden/nicht gefunden Entscheidungen
- **Lektion 3 (Schleifen):** Iteriere durch Array zum Durchsuchen
- **Lektion 4 (Arrays):** Suche operiert auf Array-Datenstrukturen
- **Lektion 5 (Methoden):** Algorithmen implementiert als wiederverwendbare Methoden

### Was nach Lektion 6 kommt

**Lektion 7: Sortier-Algorithmen**
- Bubble Sort, Selection Sort
- Komplexere Methoden-Koordination
- Algorithmen-Effizienz

**Lektion 8: Rekursion**
- Methoden, die sich selbst aufrufen!
- Rekursive Problemlösung
- Basis-Fälle und rekursive Fälle

**Lektion 9: Objektorientierte Programmierung**
- Instanz-Methoden (Methoden die zu Objekten gehören)
- Konstruktoren (spezielle Methoden)
- `this` Schlüsselwort
- Zugriffs-Modifizierer (public vs. private Methoden)
- Übergang von prozeduralem zu objektorientierten Design

**Lektion 10: Datei-Ein-/Ausgabe und Daten-Persistenz**
- Methoden zum Lesen und Schreiben von Dateien
- Daten-Persistenz zwischen Programm-Läufen
- Real-World-Anwendungs-Integration

### Bereit!

Du hast jetzt die Grundlage zum Bau ausgefeilter Programme:
- ✓ Variablen zum Speichern von Daten
- ✓ Bedingungen zum Treffen von Entscheidungen
- ✓ Schleifen zum wiederholten Verarbeiten
- ✓ Arrays zum Organisieren von Sammlungen
- ✓ Methoden zum Modulisieren von Code

Du bist bereit für Algorithmen, Rekursion und objektorientierte Programmierung!

---

## Fazit

Glückwunsch zum Abschluss von Lektion 5: Methoden und modulare Programmierung!

Du hast gelernt:
- Komplexe Probleme in handhabbare Methoden aufzuteilen
- Code professionell zu organisieren
- Wiederverwendbar, testbar, wartbaren Code zu schreiben
- Zwischen Berechnung (Rückgabe) und Anzeige (Ausgabe) zu unterscheiden
- Alle vorherigen Lektionen in kohärente Programme zu integrieren

**Methoden sind die Grundlage der professionellen Programmierung.** Jedes Programm, das du von jetzt an schreibst, wird Methoden umfangreich nutzen.

Übe weiter, experimentiere weiter und bereite dich auf Lektion 6 vor!

**Viel Glück bei deiner Mars-Missions-Programmierung!**

---

*Mars Mission Programming Academy*
*Lektion 5: Methoden und modulare Programmierung*
*Sol 172-212*
