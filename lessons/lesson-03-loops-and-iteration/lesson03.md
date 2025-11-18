# Lektion 3: Schleifen und Iteration - Vollständige Anleitung

================================================================================
     MARS MISSION PROGRAMMING ACADEMY - LEKTION 03: SCHLEIFEN & ITERATION
                         PFADPLANUNG & ITERATIVE OPERATIONEN
================================================================================
        [o-->]              SOL 90-130 (40 SOLS)
                     Systematisches Scannen | Wiederholte Erkundung
================================================================================

## Übersicht

Willkommen zu Lektion 3 der Mars Mission Programming Academy! Du hast das Speichern von Daten (Lektion 1) und das Treffen von Entscheidungen (Lektion 2) gemeistert. Jetzt bringst du dem Rover bei, sich wiederholende Operationen effizient durchzuführen - eine kritische Fähigkeit für autonome Mars-Erkundung.

**Was du bauen wirst:**
In dieser Lektion implementierst du Systeme, die es dem Rover ermöglichen:
- Countdown-Sequenzen für Systeminitialisierung auszuführen
- Sensormessungen über mehrere Marstage (Sols) zu verarbeiten
- Datenmuster über längere Zeiträume zu analysieren
- Rasterbereiche systematisch für geologische Untersuchungen zu scannen

**Kernkonzept:**
Schleifen ermöglichen es deinem Programm, Operationen zu wiederholen, ohne Code zu kopieren. Anstatt 100 Zeilen zu schreiben, um 100 Sensormessungen zu prüfen, schreibst du eine Schleife, die 100 Mal iteriert. So handhaben echte Mars-Rover Langzeitüberwachung und systematische Datenerfassung.

**Lernziele:**
Durch das Abschließen dieser Lektion beherrschst du die grundlegenden Iterationsstrukturen, die alle sich wiederholenden Berechnungen ermöglichen, vom Verarbeiten von Sensordaten bis zum Analysieren von Mustern über die Zeit.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Missionskontext

### Aufbauend auf Lektionen 1 und 2

**Lektion 1 Rückblick:** Du hast gelernt, Sensordaten in Variablen zu **speichern**:
```java
double temperature = -45,3;
int battery = 65;
double radiation = 0,18;
```

**Lektion 2 Rückblick:** Du hast gelernt, **Entscheidungen** basierend auf diesen Daten zu treffen:
```java
if (temperature < -60) {
    System.out.println("Extreme Kältewarnung");
}
if (battery < 20 && !isCharging) {
    System.out.println("Strom sparen");
}
```

**Lektion 3 Herausforderung:** Führe diese Operationen jetzt **wiederholt** über die Zeit aus:
```java
// Verarbeite Temperaturmessungen für 10 Sols und berechne Durchschnitt
double temperatureTotal = 0,0;
for (int sol = 92; sol <= 101; sol++) {
    double temperature = /* Messung für diesen Sol */;
    temperatureTotal += temperature;
}
double average = temperatureTotal / 10;

// Analysiere 20 Sols Daten und zähle, wie oft Bedingungen wahr sind
int extremeColdCount = 0;
for (int sol = 102; sol <= 121; sol++) {
    double temperature = /* Messung für diesen Sol */;
    if (temperature < -60) {
        extremeColdCount++;
    }
}
```

**Programmieren ist kumulativ** - jede Lektion baut auf vorherigen Konzepten auf. Schleifen ermöglichen es dir, deine Variablen- und Bedingungs-Fähigkeiten über längere Zeiträume anzuwenden, genau wie echte Mars-Rover.

### Sol-Nummerierungs-Kontinuität

Der Mars-Missions-Zeitstrahl setzt sich fort:
- **Lektion 1:** Sol 1-50 (anfängliche Datenerfassungssysteme)
- **Lektion 2:** Sol 51-89 (Entscheidungsfähigkeiten)
- **Lektion 3:** Sol 90-130 (iterative Operationen für erweiterte Überwachung)

Diese Kontinuität verstärkt die Erzählung des Aufbaus zunehmend ausgeklügelter autonomer Rover-Systeme über die Zeit.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Wie man diese Lektion absolviert

### Empfohlener Lernpfad

1. **Lies zuerst die Konzeptabschnitte** (30-40 Minuten)
   - Schleifen verstehen
   - While-Schleifen, For-Schleifen, Do-While-Schleifen, Verschachtelte Schleifen
   - Akkumulator-Muster und häufige Fallstricke

2. **Studiere die Referenzimplementierung** (20-25 Minuten)
   - Öffne `MarsRoverIterations_REFERENCE_ONLY.java`
   - Lies die Lehrkommentare sorgfältig
   - Führe es in BlueJ aus, um Schleifen in Aktion zu sehen
   - Vergleiche Abschnitte mit Übungsanforderungen

3. **Vervollständige Übungen in Reihenfolge** (90-120 Minuten)
   - Übung 1: while-Schleifen (15-20 Min)
   - Übung 2: for-Schleifen und Akkumulator-Muster (20-25 Min)
   - Übung 3: Schleifen + Bedingungs-Integration (25-30 Min)
   - Übung 4: verschachtelte Schleifen OPTIONAL (30-45 Min)

4. **Beantworte Reflexionsfragen** (15-20 Minuten)
   - Teste dein konzeptionelles Verständnis
   - Übe das Verfolgen der Schleifenausführung
   - Sage Iterationsanzahlen vorher

**Gesamtzeit:** 2,5-3,5 Stunden für vollständige Beherrschung

### Lerntipps

- **Überspringe nicht die Warnungen zu Endlosschleifen!** Das ist der häufigste Schleifenfehler.
- **Übe das Vorhersagen von Iterationsanzahlen** bevor du Code ausführst - das baut Intuition auf.
- **Verfolge die Ausführung verschachtelter Schleifen von Hand**, um die Ausführungsreihenfolge tief zu verstehen.
- **Verbinde mit vorherigen Lektionen** - erkenne, wo du Lektion 1 Variablen und Lektion 2 Bedingungen verwendest.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- Schleifen verstehen ----------------------------------------------------------

## Schleifen verstehen

### Was sind Schleifen?

**Definition:** Eine Schleife ist eine Programmierstruktur, die einen Codeblock mehrmals wiederholt.

**Warum Schleifen wichtig sind:**
Stell dir vor, du musst Temperaturmessungen für 100 Sols prüfen. Ohne Schleifen:
```java
// Sol 1
double temp1 = -45,3;
System.out.println("[SOL 1] Temp: " + temp1);

// Sol 2
double temp2 = -46,7;
System.out.println("[SOL 2] Temp: " + temp2);

// ... 98 weitere Male!
```

Mit Schleifen:
```java
for (int sol = 1; sol <= 100; sol++) {
    double temperature = /* hole Messung für diesen Sol */;
    System.out.println("[SOL " + sol + "] Temp: " + temperature);
}
// Nur 4 Zeilen behandeln alle 100 Sols!
```

**Verbindung zur realen Welt:**
Die Mars-Rover Curiosity und Perseverance verwenden ständig Schleifen:
- Überwachung atmosphärischer Bedingungen jede Stunde
- Scannen von Panoramabildern Pixel für Pixel
- Überprüfung der Systemgesundheit über alle Komponenten
- Verarbeitung wissenschaftlicher Daten von mehreren Instrumenten

Ohne Schleifen würden diese Rover Tausende von Zeilen sich wiederholenden Codes benötigen. Schleifen machen autonomen Betrieb praktikabel.

### Die drei Schleifentypen

**1. while-Schleifen** - Bedingungsbasierte Wiederholung
```java
while (bedingung) {
    // Wiederhole solange Bedingung wahr ist
}
```
Verwenden wenn: Iterationsanzahl unbekannt, bedingungsbasierte Logik, Countdowns

**2. for-Schleifen** - Zählgesteuerte Wiederholung
```java
for (initialisierung; bedingung; inkrement) {
    // Wiederhole für bekannten Bereich
}
```
Verwenden wenn: Exakte Iterationsanzahl bekannt, Durchzählen von Bereichen

**3. do-while-Schleifen** - Ausführen-dann-prüfen
```java
do {
    // Führe mindestens einmal aus
} while (bedingung);
```
Verwenden wenn: Schleifenkörper muss mindestens einmal ausgeführt werden (weniger gebräuchlich)

**Wir konzentrieren uns hauptsächlich auf while- und for-Schleifen**, mit do-while als Einführung.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- While-Schleifen --------------------------------------------------------------

## While-Schleifen

### Konzept und Syntax

**Denk an eine while-Schleife als wiederholte Anweisungen an den Rover:**

"**Solange** der Countdown größer als 0 ist, verkünde weiter die verbleibende Zeit."

Der Rover prüft die Bedingung **vor jeder Iteration**:
- Wenn WAHR: Führe den Schleifenkörper erneut aus
- Wenn FALSCH: Stoppe Schleife, mache mit Rest des Programms weiter

**Syntax:**
```java
while (bedingung) {
    // Zu wiederholender Code
    // Muss Bedingungsvariable irgendwann ändern!
}
```


[ASCII-Diagramm-Beschreibung: While-Schleife Flussdiagramm zeigt bedingungszuerst-Struktur mit möglichen Null-Iterationen wenn Bedingung anfänglich falsch.]

    +------------------+
    | Bedingung prüfen? |  <--------+
    +------------------+           |
             |                     |
        +----+----+                |
        |         |                |
      wahr      falsch             |
        |         |                |
        v         v                |
   +----------+  (beenden)         |
   | Führe    |                    |
   | Körper aus|                   |
   +----------+                    |
        |                          |
        +--------------------------+
        (zurück zur Bedingung)

**Beschriftung:** While-Schleifen prüfen die Bedingung VOR jeder Iteration. Wenn die Bedingung anfänglich falsch ist, wird der Körper nie ausgeführt. Dies unterscheidet sich von for-Schleifen, die mindestens den Initialisierungsschritt garantieren.


### Mars-Missions-Beispiel: System-Countdown

```java
System.out.println("[SOL 90] COUNTDOWN DER PRIMÄRSYSTEME:");

int countdown = 10;  // Initialisiere Schleifenkontrollvariable

while (countdown > 0) {  // Prüfe Bedingung VOR jeder Iteration
    System.out.println("[SOL 90] T-minus " + countdown + " Sekunden...");
    countdown--;  // KRITISCH: Ändere Kontrollvariable um Endlosschleife zu vermeiden
}

System.out.println("[SOL 90] START ABGESCHLOSSEN");
```

**Ausgabe:**
```
[SOL 90] COUNTDOWN DER PRIMÄRSYSTEME:
[SOL 90] T-minus 10 Sekunden...
[SOL 90] T-minus 9 Sekunden...
[SOL 90] T-minus 8 Sekunden...
[SOL 90] T-minus 7 Sekunden...
[SOL 90] T-minus 6 Sekunden...
[SOL 90] T-minus 5 Sekunden...
[SOL 90] T-minus 4 Sekunden...
[SOL 90] T-minus 3 Sekunden...
[SOL 90] T-minus 2 Sekunden...
[SOL 90] T-minus 1 Sekunden...
[SOL 90] START ABGESCHLOSSEN
```

**Ausführungsablauf:**
1. `countdown = 10`, prüfe `10 > 0` → WAHR, führe Körper aus
2. Gib "T-minus 10..." aus, dekrementiere auf 9
3. Prüfe `9 > 0` → WAHR, führe Körper aus
4. Gib "T-minus 9..." aus, dekrementiere auf 8
5. ...setzt sich fort...
10. `countdown = 1`, prüfe `1 > 0` → WAHR, führe Körper aus
11. Gib "T-minus 1..." aus, dekrementiere auf 0
12. Prüfe `0 > 0` → FALSCH, verlasse Schleife

**Schleife wurde insgesamt 10 Mal ausgeführt.**

### Wann while-Schleifen verwenden

✅ **Gute Anwendungsfälle:**
- Countdown-Sequenzen (Startwert → 0)
- Bedingungsbasierte Iteration (wiederhole bis Erfolg)
- Unbekannte Iterationsanzahl (warte bis Temperatur sich stabilisiert)
- Eingabevalidierungs-Schleifen (wiederhole bis gültige Eingabe - spätere Lektion)

❌ **Vermeide while-Schleifen wenn:**
- Du exakte Iterationsanzahl kennst (verwende stattdessen for-Schleife)
- Du durch einen bestimmten Bereich zählst (for-Schleife ist klarer)

### Wichtige Punkte

1. **Bedingung wird VOR jeder Iteration geprüft** - Schleife wird möglicherweise gar nicht ausgeführt wenn anfänglich falsch
2. **Muss Schleifenkontrollvariable ändern** - Sonst Endlosschleife!
3. **Natürlich für Countdowns** - Starte hoch, dekrementiere, stoppe bei Schwellwert
4. **Flexible Beendigung** - Kann komplexe Bedingungen haben (`while (temp > -60 && attempts < 10)`)

**Verbindung zu Übung 1:** Du wirst while-Schleifen für Rover-System-Initialisierungs-Countdowns implementieren.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- For-Schleifen ----------------------------------------------------------------

## For-Schleifen

### Konzept und Syntax

**Denk an eine for-Schleife als Durchzählen einer Sequenz:**

"**Für** jeden Sol von 92 bis 101, verarbeite die Sensormessung dieses Sols."

Eine for-Schleife hat **drei Teile**, die zusammenarbeiten:

**Syntax:**
```java
for (initialisierung; bedingung; inkrement) {
    // Zu wiederholender Code
}
```

**Drei Teile:**
1. **Initialisierung** - Deklariere und setze Startwert (`int sol = 92`)
2. **Bedingung** - Fahre fort solange dies wahr ist (`sol <= 101`)
3. **Inkrement** - Wie zur nächsten Iteration bewegen (`sol++`)


[ASCII-Diagramm-Beschreibung: For-Schleife Flussdiagramm zeigt Initialisierung, Bedingungsprüfung, Körperausführung, Inkrement und Rücksprung mit Ausgangsweg.]

    +----------------------+
    | 1. Initialisierung   |
    |    int i = 0         |
    +----------+-----------+
               |
               v
    +----------------------+
    | 2. Bedingungsprüfung |  <-----------+
    |    i < 10 ?          |              |
    +----------+-----------+              |
               |                          |
        +------+------+                   |
        |             |                   |
      wahr          falsch                |
        |             |                   |
        v             v                   |
   +----------+    (Schleife              |
   | 3. Körper|     beenden)              |
   | Führe    |                           |
   | Code aus |                           |
   +----------+                           |
        |                                 |
        v                                 |
   +----------+                           |
   | 4. i++   |                           |
   +----------+                           |
        |                                 |
        +---------------------------------+
        (zurück zur Bedingung)

**Beschriftung:** For-Schleifen wiederholen: prüfe Bedingung → führe Körper aus → inkrementiere → springe zurück. Dieses Muster verarbeitet jeden Wert im Bereich genau einmal.


### Mars-Missions-Beispiel: Multi-Sol Temperaturverarbeitung

```java
System.out.println("[SOL 92] MULTI-SOL TEMPERATURANALYSE");

double temperatureTotal = 0,0;  // Akkumulator initialisiert VOR Schleife
int readingsCount = 0;

// Drei Teile arbeiten zusammen:
//   1. int sol = 92    → Starte bei Sol 92
//   2. sol <= 101      → Fahre fort bis Sol 101 (inklusiv)
//   3. sol++           → Inkrementiere um 1 jedes Mal
for (int sol = 92; sol <= 101; sol++) {
    double temperature = -45,0 + (sol % 5);  // Simuliere Messung

    System.out.println("[SOL " + sol + "] Verarbeite Messung " +
                      (readingsCount + 1) + ": " + temperature + " °C");

    temperatureTotal += temperature;  // Akkumuliere
    readingsCount++;
}

// Berechne Durchschnitt NACH Schleifenabschluss
double averageTemperature = temperatureTotal / readingsCount;
System.out.println("Durchschnittstemperatur: " + averageTemperature + " °C");
```

**Ausführungsablauf:**
1. Initialisiere: `sol = 92`
2. Prüfe `92 <= 101` → WAHR, führe Körper aus (verarbeite Sol 92)
3. Inkrementiere: `sol++` macht `sol = 93`
4. Prüfe `93 <= 101` → WAHR, führe Körper aus (verarbeite Sol 93)
5. Inkrementiere: `sol++` macht `sol = 94`
6. ...setzt sich fort...
10. Prüfe `101 <= 101` → WAHR, führe Körper aus (verarbeite Sol 101)
11. Inkrementiere: `sol++` macht `sol = 102`
12. Prüfe `102 <= 101` → FALSCH, verlasse Schleife

**Schleife wurde insgesamt 10 Mal ausgeführt (Sol 92 bis 101 inklusiv).**

### Die drei Teile im Detail

**Teil 1: Initialisierung** - `int sol = 92`
- Deklariert Schleifenzählervariable
- Setzt Startwert
- Wird nur einmal am Anfang ausgeführt
- Variablenbereich: existiert nur innerhalb der Schleife (es sei denn außerhalb deklariert)

**Teil 2: Bedingung** - `sol <= 101`
- Wird VOR jeder Iteration geprüft (einschließlich erster)
- Wenn WAHR: führe Schleifenkörper aus
- Wenn FALSCH: verlasse Schleife
- Sei vorsichtig mit `<` vs `<=` (Off-by-One-Fehler!)

**Teil 3: Inkrement** - `sol++`
- Wird NACH jedem Schleifenkörper ausgeführt
- Bewegt zur nächsten Iterationswert
- Normalerweise `++` (inkrementieren) oder `--` (dekrementieren)
- Kann komplexer sein: `sol += 2` (zähle in 2er-Schritten)

### Wann for-Schleifen verwenden

✅ **Gute Anwendungsfälle:**
- Durchzählen eines Bereichs (Sol 92 bis 101)
- Bekannte Anzahl von Iterationen (verarbeite 10 Messungen)
- Array-Durchlauf (spätere Lektion)
- Systematisches Scannen (Rasterzeilen/-spalten)

❌ **Vermeide for-Schleifen wenn:**
- Bedingung komplex und nicht zählbasiert ist
- Iterationsanzahl unbekannt ist
- While-Schleife natürlicher wäre

### Häufige For-Schleife Muster

**Muster 1: Hochzählen**
```java
for (int i = 0; i < 10; i++) {  // 0,1,2,3,4,5,6,7,8,9 (10 Iterationen)
}
```

**Muster 2: Hochzählen inklusiv**
```java
for (int i = 1; i <= 10; i++) {  // 1,2,3,4,5,6,7,8,9,10 (10 Iterationen)
}
```

**Muster 3: Runterzählen**
```java
for (int i = 10; i > 0; i--) {  // 10,9,8,7,6,5,4,3,2,1 (10 Iterationen)
}
```

**Muster 4: Zählen in 2er-Schritten**
```java
for (int i = 0; i < 10; i += 2) {  // 0,2,4,6,8 (5 Iterationen)
}
```

### Wichtige Punkte

1. **Alle drei Teile arbeiten zusammen** - Initialisierung setzt Start, Bedingung kontrolliert Fortsetzung, Inkrement bewegt vorwärts
2. **Kompakte Syntax** - Alles Notwendige fürs Zählen ist in einer Zeile
3. **Natürlich für bekannte Bereiche** - "Verarbeite Sol 92 bis 101" wird direkt auf for-Schleife abgebildet
4. **Zählervariablenbereich** - In Initialisierung deklarierte Variable existiert nur innerhalb der Schleife

**Verbindung zu Übungen 2 & 3:** Du wirst for-Schleifen verwenden, um Multi-Sol-Daten zu verarbeiten und mit Bedingungen zu integrieren.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- Do-While-Schleifen -----------------------------------------------------------

## Do-While-Schleifen

### Syntax-Einführung

**do-while-Schleifen** sind ähnlich wie while-Schleifen, prüfen aber die Bedingung **NACH** jeder Iteration statt vorher.

**Syntax:**
```java
do {
    // Code wird mindestens einmal ausgeführt
} while (bedingung);
```

**Hauptunterschied:**
- **while-Schleife:** Prüfe Bedingung ZUERST → wird möglicherweise gar nicht ausgeführt
- **do-while-Schleife:** Führe ZUERST aus → dann prüfe Bedingung → garantiert mindestens eine Ausführung

### Mars-Missions-Beispiel: Kommunikationswiederholung

```java
System.out.println("[SOL 103] Versuche Kommunikationsverbindung");

int attempt = 1;

do {
    System.out.println("[SOL 103] Versuch " + attempt + " Verbindung herzustellen");
    attempt++;
} while (attempt <= 3);

System.out.println("[SOL 103] Kommunikationsverbindung hergestellt");
```

**Ausgabe:**
```
[SOL 103] Versuche Kommunikationsverbindung
[SOL 103] Versuch 1 Verbindung herzustellen
[SOL 103] Versuch 2 Verbindung herzustellen
[SOL 103] Versuch 3 Verbindung herzustellen
[SOL 103] Kommunikationsverbindung hergestellt
```

**Warum dies funktioniert:** Selbst wenn `attempt <= 3` anfänglich falsch wäre, würde der Schleifenkörper trotzdem einmal ausgeführt. Dies ist nützlich für Operationen, die mindestens einmal passieren müssen (Menü anzeigen, Eingabe validieren, Verbindung wiederholen).

### Wann du do-while verwenden könntest

✅ **Anwendungsfälle:**
- Menüsysteme (zeige Menü mindestens einmal)
- Eingabevalidierung (frage mindestens einmal, dann erneut bei ungültig)
- Wiederholungslogik (versuche Operation, dann wiederhole bei Fehler)
- Jedes "tue zuerst, prüfe nachher" Szenario

### Wichtiger Hinweis

**In den Übungen dieser Lektion wirst du KEINE do-while-Schleifen implementieren.** Wir führen die Syntax ein, damit du sie erkennst wenn du sie siehst, aber du wirst dich auf while- und for-Schleifen konzentrieren. Do-while ist in der Praxis weniger gebräuchlich und wir wollen dich nicht mit zu vielen Schleifentypen auf einmal überfordern.

**Ziel:** Verstehe die Syntax und das Konzept, wisse wann es nützlich sein könnte, aber sorge dich noch nicht darum es zu implementieren.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- Verschachtelte Schleifen -----------------------------------------------------

## Verschachtelte Schleifen

### Konzept und Ausführungsreihenfolge

**Verschachtelte Schleifen** treten auf, wenn du eine Schleife in eine andere platzierst. Dies ermöglicht mehrdimensionale Operationen wie das Scannen eines Rasters (Zeilen und Spalten) oder das Sammeln mehrerer Sensormessungen pro Sol über mehrere Sols.

**Kernkonzept:** Für **JEDE** Iteration der äußeren Schleife, vervollständigt die innere Schleife **ALLE** ihrer Iterationen.


[ASCII-Diagramm-Beschreibung: Verschachtelte Schleifen Visualisierung zeigt äußere Schleife, die innere Schleife steuert mit Iterationsanzahlen und Ausführungsfluss.]

  ÄUSSERE SCHLEIFE (3 Iterationen)  INNERE SCHLEIFE (4 Iterationen pro äußere)
  +--------------------+
  | row = 1            |       +------------------------+
  |                    |------>| col = 1, 2, 3, 4       |
  | (innere endet)     |       | 4 Iterationen gesamt   |
  +----------+---------+       +------------------------+
             |
             v
  +--------------------+
  | row = 2            |       +------------------------+
  |                    |------>| col = 1, 2, 3, 4       |
  | (innere endet)     |       | 4 Iterationen gesamt   |
  +----------+---------+       +------------------------+
             |
             v
  +--------------------+
  | row = 3            |       +------------------------+
  |                    |------>| col = 1, 2, 3, 4       |
  | (innere endet)     |       | 4 Iterationen gesamt   |
  +--------------------+       +------------------------+

  Gesamt Iterationen: 3 Zeilen × 4 Spalten = 12 Ausführungen

  Ausführungssequenz:
  [1,1] [1,2] [1,3] [1,4] [2,1] [2,2] [2,3] [2,4] [3,1] [3,2] [3,3] [3,4]
   +---- Zeile 1 ---+ +---- Zeile 2 ---+ +---- Zeile 3 ---+

**Beschriftung:** Verschachtelte Schleifen multiplizieren Iterationen. Für jede äußere Iteration läuft die innere Schleife vollständig. Dieses Muster ermöglicht Rasterscannen und mehrdimensionale Datenverarbeitung.


### Grundbeispiel: Rasterscannen

```java
System.out.println("[SOL 122] Rasterscan: 3 Zeilen × 4 Spalten");

// Äußere Schleife: iteriere durch Zeilen
for (int row = 1; row <= 3; row++) {

    // Innere Schleife: iteriere durch Spalten
    for (int col = 1; col <= 4; col++) {
        System.out.println("Scanne Position [" + row + "," + col + "]");
    }
}
```

**Ausgabe:**
```
[SOL 122] Rasterscan: 3 Zeilen × 4 Spalten
Scanne Position [1,1]
Scanne Position [1,2]
Scanne Position [1,3]
Scanne Position [1,4]
Scanne Position [2,1]
Scanne Position [2,2]
Scanne Position [2,3]
Scanne Position [2,4]
Scanne Position [3,1]
Scanne Position [3,2]
Scanne Position [3,3]
Scanne Position [3,4]
```

### Ausführungsablauf (Schritt für Schritt)

1. Äußere Schleife: `row = 1`
2. Innere Schleife startet: `col = 1` → Gib [1,1] aus
3. Innere Schleife: `col = 2` → Gib [1,2] aus
4. Innere Schleife: `col = 3` → Gib [1,3] aus
5. Innere Schleife: `col = 4` → Gib [1,4] aus
6. Innere Schleife endet für Zeile 1
7. Äußere Schleife: `row = 2`
8. Innere Schleife startet neu: `col = 1` → Gib [2,1] aus
9. Innere Schleife: `col = 2` → Gib [2,2] aus
10. Innere Schleife: `col = 3` → Gib [2,3] aus
11. Innere Schleife: `col = 4` → Gib [2,4] aus
12. Innere Schleife endet für Zeile 2
13. Äußere Schleife: `row = 3`
14. Innere Schleife startet neu: `col = 1` → Gib [3,1] aus
15. Innere Schleife: `col = 2` → Gib [3,2] aus
16. Innere Schleife: `col = 3` → Gib [3,3] aus
17. Innere Schleife: `col = 4` → Gib [3,4] aus
18. Innere Schleife endet für Zeile 3
19. Äußere Schleife endet

**Gesamtiterationen des innersten Codes: 3 Zeilen × 4 Spalten = 12 Mal**

### Berechnung der Gesamtiterationen

**Formel:**
```
Gesamtiterationen = (äußere Schleifeniterationen) × (innere Schleifeniterationen)
```

**Beispiele:**
- 4 Zeilen × 5 Spalten = 20 Rasterpositionen
- 7 Sols × 3 Sensoren = 21 Gesamtmessungen
- 10 Tage × 24 Stunden = 240 stündliche Prüfungen

### Mars-Missions-Beispiel: Mehrtägige Multi-Sensor-Erfassung

```java
System.out.println("[SOL 123] Mehrtägige Sensorerfassung");

int totalReadings = 0;

// Äußere Schleife: iteriere durch Sols
for (int sol = 123; sol <= 125; sol++) {
    System.out.println("[SOL " + sol + "] Tägliche Erfassung:");

    // Innere Schleife: erfasse von 3 Sensoren jeden Sol
    for (int sensor = 1; sensor <= 3; sensor++) {
        double reading = 25,0 + (sol * sensor % 10);
        System.out.println("  Sensor " + sensor + ": " + reading);
        totalReadings++;
    }
}

System.out.println("Gesamtmessungen: " + totalReadings);
// Erwartet: 3 Sols × 3 Sensoren = 9 Messungen
```

### Kritische Regeln für verschachtelte Schleifen

1. **Verwende unterschiedliche Variablennamen** für äußere und innere Schleifen
   - ✅ Gut: `row` und `col`, `sol` und `sensor`, `day` und `hour`
   - ❌ Schlecht: `i` und `i` (Bereichskonflikt!), `x` und `x`

2. **Innere Schleife endet vollständig** für jede äußere Iteration
   - Denke nicht, dass sie parallel ausgeführt werden
   - Äußere bewegt einmal → Innere endet komplett → Äußere bewegt wieder → Innere endet komplett

3. **Gesamtiterationen multiplizieren**
   - Nicht addiert: 3 + 4 = 7
   - Multipliziert: 3 × 4 = 12

4. **Einrückung ist wichtig** für Lesbarkeit
   - Rücke inneren Schleifenkörper innerhalb äußerer Schleife ein
   - Macht Ausführungsreihenfolge visuell klar

### Wann verschachtelte Schleifen verwenden

✅ **Gute Anwendungsfälle:**
- Rasterscannen (Zeilen und Spalten)
- Mehrtägige Multi-Sensor-Datenerfassung
- Verarbeitung 2D-Strukturen (spätere Arrays-Lektion)
- Systematische mehrdimensionale Operationen

❌ **Vermeide verschachtelte Schleifen wenn:**
- Eindimensionale Iteration ausreicht
- Schleifen nicht wirklich verwandt sind (führe sie einfach separat aus)
- Komplexität schwer nachzuvollziehen wird (beschränke auf maximal 2-3 Ebenen)

**Verbindung zu Übung 4:** Du wirst verschachtelte Schleifen für geologisches Rasterscannen und mehrtägige Datenerfassung implementieren.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- Schleifenkomponenten ---------------------------------------------------------

## Schleifenkomponenten

### Detaillierte Aufschlüsselung

Jede Schleife hat diese wesentlichen Komponenten, obwohl ihre Syntax je nach Schleifentyp variiert.

### Initialisierung

**Zweck:** Setze Startwerte für Schleifenkontrollvariablen

**while-Schleife:**
```java
int countdown = 10;  // Initialisierung passiert VOR Schleife
while (countdown > 0) {
    // ...
}
```

**for-Schleife:**
```java
for (int sol = 92; sol <= 101; sol++) {
    //   ↑ Initialisierung ist erster Teil
}
```

**Wichtige Punkte:**
- Muss vor (while) oder in (for) der Schleife passieren
- Setzt den Schleifenzähler oder die Kontrollvariable auf
- Bestimmt wo Iteration startet

### Bedingung

**Zweck:** Bestimme ob Schleife fortgesetzt werden soll

**while-Schleife:**
```java
while (countdown > 0) {
    //    ↑ Bedingung
}
```

**for-Schleife:**
```java
for (int sol = 92; sol <= 101; sol++) {
    //                ↑ Bedingung ist zweiter Teil
}
```

**Wichtige Punkte:**
- Wird VOR jeder Iteration geprüft (einschließlich erster)
- Muss irgendwann falsch werden (oder Endlosschleife)
- Boolescher Ausdruck (wird zu wahr oder falsch ausgewertet)
- Achte auf < vs <= (Off-by-One-Fehler)

### Inkrement/Dekrement

**Zweck:** Bewege zum nächsten Iterationswert

**while-Schleife:**
```java
while (countdown > 0) {
    System.out.println(countdown);
    countdown--;  // Inkrement/Dekrement innerhalb Körper
}
```

**for-Schleife:**
```java
for (int sol = 92; sol <= 101; sol++) {
    //                           ↑ Inkrement ist dritter Teil
}
```

**Häufige Muster:**
- `counter++` - Inkrementiere um 1
- `counter--` - Dekrementiere um 1
- `counter += 2` - Inkrementiere um 2
- `counter *= 2` - Verdopple jedes Mal

**Wichtige Punkte:**
- Bewegt Schleife zur Abbruchbedingung
- Muss enthalten sein oder Schleife läuft ewig
- Wird NACH Schleifenkörper ausgeführt (for-Schleifen)
- Kann komplexer sein als einfaches +1

### Schleifenkörper

**Zweck:** Code der jede Iteration ausgeführt wird

```java
for (int sol = 92; sol <= 101; sol++) {
    // Dies ist der Schleifenkörper
    // Alles innerhalb der { } Klammern
    // Wird einmal pro Iteration ausgeführt
    double temperature = getReading(sol);
    System.out.println("[SOL " + sol + "] Temp: " + temperature);
}
```

**Wichtige Punkte:**
- Enthält die wiederholten Operationen
- Kann beliebigen Code enthalten (Berechnungen, Bedingungen, sogar mehr Schleifen)
- Hat Zugriff auf Schleifenzählervariable
- Änderungen am Zähler innerhalb des Körpers können Probleme verursachen (lass die Schleife damit umgehen)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- Akkumulator-Muster ----------------------------------------------------------

## Akkumulator-Muster

### Konzept: Daten über Zeit sammeln

Das **Akkumulator-Muster** ist eines der wichtigsten Konzepte in der iterativen Programmierung. Es ermöglicht dir, Werte über mehrere Schleifeniterationen zu sammeln (akkumulieren) und sie nach Schleifenabschluss zu verwenden.

**Häufige Verwendungen:**
- Gesamtsummen berechnen (Summe aller Temperaturen)
- Durchschnitte berechnen (Gesamttemperatur / Anzahl Messungen)
- Vorkommen zählen (wie oft war Temperatur < -60?)
- Min/Max-Werte finden (was war die kälteste Temperatur?)


[ASCII-Diagramm-Beschreibung: Akkumulator-Muster zeigt schrittweise Werteakkumulation über Schleifeniterationen mit laufender Summe.]

  AKKUMULATOR-MUSTER: Schrittweise Wertänderungen

  VOR SCHLEIFE:
  +----------------------+
  | total = 0,0          |  <-- Initialisiere auf Null
  +----------------------+

  ITERATION 1:
  +----------------------+
  | value = -45,0        |  <-- Erste Messung
  | total += value       |
  | total = -45,0        |  <-- Laufende Summe
  +----------------------+

  ITERATION 2:
  +----------------------+
  | value = -43,0        |  <-- Zweite Messung
  | total += value       |
  | total = -88,0        |  <-- Laufende Summe
  +----------------------+

  ITERATION 3:
  +----------------------+
  | value = -47,0        |  <-- Dritte Messung
  | total += value       |
  | total = -135,0       |  <-- Laufende Summe
  +----------------------+

  ITERATION 4:
  +----------------------+
  | value = -46,0        |  <-- Vierte Messung
  | total += value       |
  | total = -181,0       |  <-- Laufende Summe
  +----------------------+

  ... (setze fort für verbleibende Iterationen)

  NACH SCHLEIFE:
  +----------------------+
  | average = total / n  |  <-- Berechne Endergebnis
  +----------------------+

**Beschriftung:** Das Akkumulator-Muster baut Werte über Iterationen auf. Initialisiere vor der Schleife, aktualisiere innerhalb der Schleife und verwende das akkumulierte Ergebnis nach Schleifenabschluss.


### Die drei Schritte

**Schritt 1: Initialisiere VOR der Schleife**
```java
double temperatureTotal = 0,0;  // Starte mit leerer Akkumulation
int readingsCount = 0;          // Starte Zählung bei 0
```

Warum 0? Weil du noch nichts akkumuliert hast!

**Schritt 2: Aktualisiere INNERHALB der Schleife**
```java
for (int sol = 92; sol <= 101; sol++) {
    double temperature = /* Messung für diesen Sol */;

    temperatureTotal += temperature;  // Addiere zu Akkumulator
    readingsCount++;                   // Inkrementiere Zähler
}
```

Jede Iteration addiert zur laufenden Summe.

**Schritt 3: Verwende NACH der Schleife**
```java
double averageTemperature = temperatureTotal / readingsCount;
System.out.println("Durchschnitt: " + averageTemperature + " °C");
```

Berechne finale Statistiken aus akkumulierten Werten.

### Vollständiges Beispiel: Temperaturanalyse

```java
System.out.println("[SOL 92] Analysiere 10 Sols Temperaturdaten");

// SCHRITT 1: Initialisiere Akkumulatoren VOR Schleife
double temperatureTotal = 0,0;
int readingsCount = 0;

// SCHRITT 2: Akkumuliere IN Schleife
for (int sol = 92; sol <= 101; sol++) {
    double temperature = -45,0 + (sol % 5);  // Simuliere Messung

    System.out.println("[SOL " + sol + "] Temp: " + temperature + " °C");

    temperatureTotal += temperature;  // Akkumuliere
    readingsCount++;                   // Zähle
}

// SCHRITT 3: Verwende Akkumulatoren NACH Schleife
double averageTemperature = temperatureTotal / readingsCount;

System.out.println("\nZusammenfassung:");
System.out.println("Verarbeitete Messungen: " + readingsCount);
System.out.println("Gesamttemperatur: " + temperatureTotal + " °C");
System.out.println("Durchschnittstemperatur: " + averageTemperature + " °C");
```

### Mehrere Akkumulatoren-Muster

Du kannst mehrere Akkumulatoren gleichzeitig verwenden, um verschiedene Kategorien zu verfolgen:

```java
double[] temperatures = {-42,5, -38,7, -45,2, -40,1, -43,8};

double totalTemp = 0,0;
int coldCount = 0;     // Zähle unter -42
int moderateCount = 0; // Zähle zwischen -42 und -40
int warmCount = 0;     // Zähle über -40

for (double temp : temperatures) {
    totalTemp += temp;

    if (temp < -42,0) {
        coldCount++;
    } else if (temp < -40,0) {
        moderateCount++;
    } else {
        warmCount++;
    }
}

double average = totalTemp / temperatures.length;
System.out.println("Durchschnitt: " + average);
System.out.println("Kalt: " + coldCount + ", Mittel: " + moderateCount + ", Warm: " + warmCount);
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

--- Schleifentypen wählen --------------------------------------------------------

## Schleifentypen wählen

### Entscheidungsleitfaden

**Verwende eine for-Schleife wenn:**
- ✅ Du die exakte Anzahl der Iterationen kennst
- ✅ Du durch einen Bereich zählst (1 bis 10, Sol 92 bis 101)
- ✅ Du eine Iterationszählervariable benötigst
- ✅ Das Muster ist "tue dies N Mal" oder "für jedes X von A bis B"

**Verwende eine while-Schleife wenn:**
- ✅ Iterationsanzahl im Voraus unbekannt ist
- ✅ Schleifen auf einer Bedingung basiert (während Temperatur unsicher ist)
- ✅ Countdown-Muster natürlich wirken
- ✅ Das Muster ist "mache dies weiter bis Bedingung falsch wird"

### Vergleichstabelle


[ASCII-Diagramm-Beschreibung: Vergleichstabelle zeigt Merkmale von for-Schleifen, while-Schleifen und do-while-Schleifen nebeneinander.]

  +-------------------+-------------------+-------------------+-------------------+
  | ASPEKT            | FOR-SCHLEIFE      | WHILE-SCHLEIFE    | DO-WHILE-SCHLEIFE |
  +-------------------+-------------------+-------------------+-------------------+
  | Am besten für     | Bekannte Anzahl   | Bedingungsbasierte| Ausführe-zuerst   |
  |                   | Bereiche          | Wiederholung      | Szenarien         |
  +-------------------+-------------------+-------------------+-------------------+
  | Syntax            | Kompakte 3-Teile  | Explizite         | Ausführe-dann-    |
  |                   | im Kopf           | Bedingung nur     | prüfe             |
  +-------------------+-------------------+-------------------+-------------------+
  | Häufiger Einsatz  | Bereiche zählen   | Countdowns        | Menüsysteme       |
  |                   | Arrays verarbeiten| Bedingungsprüfung | Eingabevalidierung|
  +-------------------+-------------------+-------------------+-------------------+
  | Zählervariable    | Im Schleifenkopf  | Vor Schleife      | Vor Schleife      |
  +-------------------+-------------------+-------------------+-------------------+
  | Natürliche        | Verarbeite 10     | Zähle auf Null    | Zeige Menü einmal |
  | Passform          | Elemente          | Warte auf Signal  | Wiederhole        |
  |                   | Sol 92 bis 101    |                   | Operation         |
  +-------------------+-------------------+-------------------+-------------------+
  | Garantierte Ausf. | Nein (wenn Bed.   | Nein (wenn Bed.   | JA (wird mind.    |
  |                   | anfangs falsch)   | anfangs falsch)   | einmal ausgeführt)|
  +-------------------+-------------------+-------------------+-------------------+
  | Beispiel          | for(i=0;i<10;i++) | while(count > 0)  | do {...}          |
  |                   |                   |                   | while(again);     |
  +-------------------+-------------------+-------------------+-------------------+

**Beschriftung:** Wähle den Schleifentyp, der zu deinem Iterationsmuster passt. For-Schleifen eignen sich hervorragend für das Zählen durch bekannte Bereiche, while-Schleifen drücken natürlich bedingungsbasierte Wiederholung aus, und do-while garantiert mindestens eine Ausführung.


### Können sie ausgetauscht werden?

**Ja!** Jede for-Schleife kann als while-Schleife umgeschrieben werden und umgekehrt. Die Wahl geht um Klarheit und natürliche Passform.

**Beispiel: Gleiche Operation, verschiedene Schleifentypen**

**for-Schleife Version (natürlicher):**
```java
for (int sol = 92; sol <= 101; sol++) {
    System.out.println("[SOL " + sol + "] Verarbeite...");
}
```

**while-Schleife Version (funktioniert aber weniger klar):**
```java
int sol = 92;
while (sol <= 101) {
    System.out.println("[SOL " + sol + "] Verarbeite...");
    sol++;
}
```

**Warum for-Schleife hier besser ist:** Du weißt, dass du Sol 92 bis 101 verarbeitest - exakte Anzahl bekannt. Die for-Schleife macht dies kristallklar in einer Zeile.

**Beispiel: Countdown**

**while-Schleife Version (natürlicher):**
```java
int countdown = 10;
while (countdown > 0) {
    System.out.println("T-minus " + countdown);
    countdown--;
}
```

**for-Schleife Version (funktioniert aber weniger klar):**
```java
for (int countdown = 10; countdown > 0; countdown--) {
    System.out.println("T-minus " + countdown);
}
```

**Warum while-Schleife hier besser ist:** Countdown ist konzeptionell "mache weiter während countdown > 0", was direkt auf while-Schleife Struktur abgebildet wird.

### Auswahlregeln

1. **Wenn du von A bis B zählst, verwende for-Schleife**
2. **Wenn du auf 0 dekrementierst, ist while-Schleife natürlich**
3. **Wenn Iterationsanzahl unbekannt ist, verwende while-Schleife**
4. **Im Zweifel funktioniert beides - wähle was klarer wirkt**

**Fazit:** Beide Schleifentypen sind mächtig. Die richtige Wahl macht deinen Code lesbarer und wartbarer.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Häufige Fallstricke

### Fallstrick 1: Endlosschleifen (Fehlendes/Falsches Inkrement)

**Das Problem:**
Eine Endlosschleife läuft ewig, weil die Schleifenbedingung nie falsch wird. Dies passiert, wenn du vergisst die Schleifenkontrollvariable zu ändern, oder sie in die falsche Richtung änderst.

**Beispiel - FALSCH:**
```java
int countdown = 10;
while (countdown > 0) {
    System.out.println("T-minus " + countdown);
    // VERGESSEN countdown--! Schleife endet nie!
}
```

**Was passiert:**
- Gibt "T-minus 10" ewig aus
- Programm endet nie
- Muss zwangsweise gestoppt werden (Terminal → Beenden in BlueJ)

**Beispiel - Auch FALSCH:**
```java
int countdown = 10;
while (countdown > 0) {
    System.out.println("T-minus " + countdown);
    countdown++;  // FALSCHE RICHTUNG! Macht es schlimmer!
}
```

**Was passiert:**
- countdown erhöht sich (11, 12, 13...)
- Bedingung countdown > 0 bleibt ewig wahr
- Endet nie

**Korrekte Version:**
```java
int countdown = 10;
while (countdown > 0) {
    System.out.println("T-minus " + countdown);
    countdown--;  // Bewegt sich zur Beendigung!
}
```

**Präventionsstrategien:**
1. **Ändere immer** Schleifenkontrollvariable innerhalb Schleifenkörper
2. **Ändere in korrekte Richtung** - verringere für Countdown, erhöhe für Hochzählen
3. **Frage dich:** "Wird diese Variable irgendwann die Bedingung falsch machen?"
4. **Teste mit kleinen Zahlen** - Schleife 3 Mal zuerst, nicht 100

**So stoppst du Endlosschleifen:**
- In BlueJ: Klicke "Beenden"-Button im Terminalfenster
- Oder schließe das Terminalfenster
- Dein Code braucht Reparatur vor erneutem Ausführen!

### Fallstrick 2: Off-by-One-Fehler (< vs <=)

**Das Problem:**
Schleife läuft ein Mal zu oft oder zu wenig wegen falscher Grenzbedingung. Meist Verwechslung zwischen < und <=.

**Beispiel - Sol 92 bis 101 verarbeiten:**

**FALSCH (zu wenige Iterationen):**
```java
for (int sol = 92; sol < 101; sol++) {
    // Verarbeitet Sol 92-100 (9 Sols)
    // Fehlt Sol 101!
}
```

**KORREKT (beabsichtigtes Verhalten):**
```java
for (int sol = 92; sol <= 101; sol++) {
    // Verarbeitet Sol 92-101 (10 Sols)
    // Enthält Sol 101!
}
```

**Die zu stellende Frage:**
**"Soll der Endwert ENTHALTEN sein?"**
- Wenn JA: Verwende `<=` (oder `>=` für Countdown)
- Wenn NEIN: Verwende `<` (oder `>` für Countdown)

**Prävention:**
1. **Frage immer:** "Soll Endwert enthalten sein?"
2. **Zähle Iterationen von Hand** für kleine Beispiele
3. **Verfolge Ausführung** mit spezifischen Werten (sol = 100, 101, 102...)
4. **Teste mit kleinen Zahlen** - Verarbeite zuerst 3 Sols zur Verifizierung

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Integration mit vorherigen Lektionen

### Integration mit Lektion 1: Variablen

**Wie Schleifen auf Variablen aufbauen:**

**Lektion 1 Grundlage:**
Du hast gelernt Sensordaten in Variablen zu **speichern**:
```java
double temperature = -45,3;
int battery = 65;
double radiation = 0,18;
System.out.println("Temperatur: " + temperature + " °C");
```

**Lektion 3 Erweiterung:**
Du verwendest dieselben Variablentypen **wiederholt** in Schleifen:
```java
// Verarbeite mehrere Temperaturmessungen
for (int sol = 92; sol <= 101; sol++) {
    double temperature = -45,0 + (sol % 5);  // Gleicher Typ wie Lektion 1
    System.out.println("[SOL " + sol + "] Temperatur: " + temperature + " °C");
}

// Akkumuliere Batterieniveaus
int lowBatteryCount = 0;  // Zählervariable
for (int sol = 102; sol <= 121; sol++) {
    int battery = 30 + (sol % 40);  // Gleicher Typ wie Lektion 1
    if (battery < 20) {
        lowBatteryCount++;
    }
}
```

**Progression:**
- **Lektion 1:** Speichere EINEN Temperaturwert
- **Lektion 3:** Verarbeite VIELE Temperaturwerte über Zeit
- **Lektion 1:** Zeige EINE Sensormessung an
- **Lektion 3:** Berechne STATISTIKEN aus mehreren Messungen (Summen, Durchschnitte, Prozentsätze)

**Wiederverwendete Variablenfähigkeiten:**
- Variablen deklarieren (int, double, String)
- Variablen initialisieren (besonders Akkumulatoren auf 0)
- Berechnungen durchführen (+, -, *, /)
- Werte mit System.out.println anzeigen

**Neue Variablenkonzepte:**
- **Akkumulatoren:** Variablen die Werte über Iterationen sammeln
- **Zähler:** Verfolgen Anzahl Iterationen oder Vorkommen
- **Schleifenkontrollvariablen:** Spezielle Variablen die Iteration steuern (sol, countdown, row, col)

### Integration mit Lektion 2: Bedingungen

**Wie Schleifen auf Bedingungen aufbauen:**

**Lektion 2 Grundlage:**
Du hast gelernt **Entscheidungen** basierend auf Sensordaten zu treffen:
```java
double temperature = -63,5;

if (temperature < -60) {
    System.out.println("Extreme Kältewarnung");
} else if (temperature < -40) {
    System.out.println("Normalbetrieb");
} else {
    System.out.println("Warme Bedingungen");
}
```

**Lektion 3 Erweiterung:**
Du wendest dieselben Bedingungen **innerhalb von Schleifen** an, um wiederholte Entscheidungen zu treffen:
```java
// Zähle wie oft jede Bedingung wahr ist
int extremeColdCount = 0;
int normalCount = 0;
int warmCount = 0;

for (int sol = 102; sol <= 121; sol++) {
    double temperature = /* Messung für diesen Sol */;

    // Gleiche bedingte Logik aus Lektion 2, jetzt 20 Mal wiederholt!
    if (temperature < -60) {
        System.out.println("[SOL " + sol + "] Extreme Kältewarnung");
        extremeColdCount++;
    } else if (temperature < -40) {
        System.out.println("[SOL " + sol + "] Normalbetrieb");
        normalCount++;
    } else {
        System.out.println("[SOL " + sol + "] Warme Bedingungen");
        warmCount++;
    }
}

// Zusammenfassende Statistiken aus akkumulierten Zählungen
System.out.println("Extreme Kältetage: " + extremeColdCount + " von 20");
System.out.println("Normale Tage: " + normalCount + " von 20");
System.out.println("Warme Tage: " + warmCount + " von 20");
```

**Progression:**
- **Lektion 2:** Treffe EINE Entscheidung über EINE Sensormessung
- **Lektion 3:** Treffe WIEDERHOLTE Entscheidungen über VIELE Messungen und ZÄHLE Ergebnisse

**Wiederverwendete Bedingungs-Fähigkeiten:**
- Vergleichsoperatoren (<, >, ==, !=, <=, >=)
- Boolesche Operatoren (&&, ||, !)
- if/else-if/else Ketten
- Schwellwertprüfung

**Neue Bedingungs-Konzepte:**
- **Bedingtes Zählen:** Verfolge wie oft jede Bedingung wahr ist
- **Musteranalyse:** Identifiziere Trends über mehrere Datenpunkte
- **Klassifizierung:** Kategorisiere jede Iteration basierend auf Bedingungen

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Zusammenfassung

### Was du gelernt hast

Glückwunsch! Du hast die grundlegenden Iterationsstrukturen gemeistert, die sich wiederholende Operationen in der Programmierung ermöglichen.

**Behandelte Schleifentypen:**
- ✅ **while-Schleifen** - Bedingungsbasierte Iteration für Countdowns und unbekannte Iterationsanzahlen
- ✅ **for-Schleifen** - Zählgesteuerte Iteration für bekannte Bereiche und systematische Verarbeitung
- ✅ **do-while-Schleifen** - Syntax-Bewusstsein für ausführe-zuerst-prüfe-nachher Muster
- ✅ **Verschachtelte Schleifen** - Mehrdimensionale Operationen für Raster und komplexe Datenstrukturen

**Gemeisterte Schlüsselmuster:**
- ✅ **Akkumulator-Muster** - Initialisiere vor Schleife, aktualisiere in Schleife, verwende nach Schleife
- ✅ **Zähler-Muster** - Verfolge Anzahl Iterationen oder Vorkommen
- ✅ **Mehrere Akkumulatoren** - Kategorisiere und zähle verschiedene Ereignistypen
- ✅ **Schleifenintegration** - Kombiniere Schleifen mit Variablen (L1) und Bedingungen (L2)

**Entwickelte kritische Fähigkeiten:**
- ✅ Wähle geeignete Schleifentypen für verschiedene Szenarien
- ✅ Erkenne und verhindere Endlosschleifen
- ✅ Behebe Off-by-One-Fehler
- ✅ Verstehe Schleifenvariablen-Bereich
- ✅ Verfolge und sage Iterationsanzahlen vorher
- ✅ Verstehe verschachtelte Schleifen-Ausführungsreihenfolge

**Häufige Fallstricke die du jetzt vermeiden kannst:**
1. Endlosschleifen (fehlendes/falsches Inkrement)
2. Off-by-One-Fehler (< vs <=)
3. Schleifenzähler-Bereichsprobleme
4. Falsche Schleifentyp-Wahl
5. Versehentliche Schleifenvariablen-Änderung
6. Akkumulatoren nicht zurücksetzen

### Die drei fundamentalen Strukturen

Du verstehst jetzt die **drei fundamentalen Programmierstrukturen**, die ALLE Programmierung ermöglichen:

1. **Sequentielle Ausführung** - Code läuft Zeile für Zeile (alle Lektionen)
2. **Selektion** - if/else-Anweisungen treffen Entscheidungen (Lektion 2)
3. **Iteration** - Schleifen wiederholen Operationen (Lektion 3)

Mit diesen drei Strukturen kannst du JEDES Berechnungsproblem lösen! Das ist die Grundlage der Programmierung.

### Auswirkung auf die reale Welt

Die Schleifen, die du gelernt hast, treiben echte Mars-Rover-Operationen an:
- **Curiosity Rover** verwendet Schleifen um atmosphärische Messungen jede Stunde zu verarbeiten
- **Perseverance Rover** verwendet verschachtelte Schleifen um Panoramabilder Pixel für Pixel zu scannen
- **Ingenuity Helicopter** verwendet Schleifen um Telemetrie während des Flugs zu überwachen
- Alle autonomen Systeme verwenden Schleifen zur kontinuierlichen Überwachung und Datenerfassung

Du programmierst mit denselben Konzepten, die in echter Weltraumforschung verwendet werden!

### Was kommt als Nächstes

**Lektion 4 Vorschau: Arrays und Sammlungen**

Jetzt da du Operationen mit Schleifen wiederholen kannst, wird Lektion 4 dir beibringen mehrere Werte in Arrays zu speichern:
- Speichere 100 Temperaturmessungen in einer Array-Variable
- Verwende Schleifen um Array-Elemente effizient zu verarbeiten
- Erweiterte for-each-Schleifen für einfachere Array-Iteration
- Mehrdimensionale Arrays für Rasterdaten

Schleifen (Lektion 3) sind essentiell für Arrays (Lektion 4), weil du Schleifen verwenden wirst um durch Array-Elemente zu iterieren!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

**Glückwunsch zum Abschluss von Lektion 3!**

Du hast mächtige Programmierfähigkeiten erlangt. Schleifen ermöglichen es dir Programme zu schreiben, die große Datenmengen effizient verarbeiten, Systeme kontinuierlich überwachen und sich wiederholende Aufgaben automatisch handhaben. Diese Fähigkeiten bilden das Rückgrat aller realen Programmierung.

Baue weiter - du machst ausgezeichnete Fortschritte auf deiner Mars-Mission!

   [o-->]     [o-->]     [o-->]
  Systematische Erkundung durch wiederholte Pfade

*Mars Mission Programming Academy - Lektion 3: Schleifen und Iteration*
*Autonome Iterative Systeme Aufbauen*
