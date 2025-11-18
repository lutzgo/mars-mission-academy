# Lektion 2: Bedingte Anweisungen und Entscheidungsfindung

================================================================================
     MARS-MISSION-PROGRAMMIERAKADEMIE - LEKTION 02: BEDINGUNGEN
                           SICHERHEITSSYSTEME & ENTSCHEIDUNGSLOGIK
================================================================================
        [o==o]              SOL 51-100 (50 SOLS)
                        Sicherheitsüberwachung | Autonome Entscheidungen
================================================================================

## Inhaltsverzeichnis
1. [Überblick](#überblick)
2. [Missionskontext](#missionskontext)
3. [Wie du diese Lektion abschließt](#wie-du-diese-lektion-abschließt)
4. [Bedingte Anweisungen verstehen](#bedingte-anweisungen-verstehen)
5. [Vergleichsoperatoren](#vergleichsoperatoren)
6. [Boolesche Operatoren](#boolesche-operatoren)
7. [Bedingte Strukturen](#bedingte-strukturen)
8. [Auswertungsreihenfolge](#auswertungsreihenfolge)
9. [Vollständiges Codebeispiel](#vollständiges-codebeispiel)
10. [Geführte Übungen](#geführte-übungen)
11. [Häufige Fehlerquellen](#häufige-fehlerquellen)
12. [Reflexionsfragen](#reflexionsfragen)
13. [Zusammenfassung](#zusammenfassung)
14. [Hilfe bekommen](#hilfe-bekommen)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Überblick

Willkommen zu Lektion 2! In Lektion 1 hast du gelernt, wie man Sensordaten in Variablen speichert. Jetzt wirst du dem Mars-Rover beibringen, **intelligente Entscheidungen** basierend auf diesen Daten zu treffen.

### Was du lernen wirst

In dieser Lektion wirst du meistern:
- Schreiben von **if-Anweisungen**, um Bedingungen zu prüfen und Code selektiv auszuführen
- Verwendung von **if-else** für binäre (Ja/Nein-) Entscheidungen
- Aufbau von **else-if-Ketten** für mehrere exklusive Entscheidungspfade
- Erstellung **verschachtelter Bedingungen** für komplexe Entscheidungsbäume
- Anwendung von **Vergleichsoperatoren** (==, !=, <, >, <=, >=) zum Vergleichen von Werten
- Verwendung **boolescher Operatoren** (&&, ||, !) zum Kombinieren mehrerer Bedingungen
- Verständnis der **Auswertungsreihenfolge** in bedingter Logik
- Vermeidung häufiger Fehler wie Verwechslung von = (Zuweisung) mit == (Vergleich)

### Warum Bedingungen wichtig sind

Bedingte Anweisungen sind die Grundlage der Entscheidungsfindung in der Programmierung. Sie ermöglichen es Programmen:
- **Auf verschiedene Situationen zu reagieren** (wenn die Temperatur zu kalt ist, Heizungen aktivieren)
- **Zwischen Alternativen zu wählen** (wenn die Batterie schwach ist, in den Energiesparmodus wechseln, sonst normal weitermachen)
- **Mehrere Szenarien zu handhaben** (wenn Hindernis voraus, stopp; sonst wenn raues Gelände, verlangsamen; sonst volle Geschwindigkeit)
- **Intelligente autonome Entscheidungen zu treffen** (der Mars-Rover kann nicht auf Befehle von der Erde warten - er muss sofort entscheiden!)

Echte Mars-Rover wie Curiosity und Perseverance verwenden ständig bedingte Logik, um sicher Millionen Kilometer von der Erde entfernt zu operieren.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Missionskontext

### Aufbauend auf Lektion 1

In **Lektion 1** hast du gelernt, Sensordaten zu speichern:
```java
int missionDay = 15;
double temperature = -52.7;
int battery = 65;
```

In **Lektion 2** wirst du diese Daten verwenden, um Entscheidungen zu treffen:
```java
if (temperature < -50) {
    System.out.println("WARNUNG: Extreme Kälte erkannt");
}

if (battery < 20) {
    System.out.println("Wechsle in Energiesparmodus");
}
```

**Programmieren ist kumulativ** - jede Lektion baut auf den vorherigen auf!

### Die Herausforderung des Mars-Rovers

Der Mars-Rover operiert in einer Umgebung, wo:
- Kommunikation mit der Erde eine Verzögerung von über 20 Minuten hat (kann nicht auf Anweisungen warten)
- Bedingungen sich schnell ändern (Temperaturschwankungen, Staubstürme, Batteriestand)
- Fehler tödlich sein können (von Klippen fallen, Energie ausgehen, Ausrüstungsschäden)

**Deine Mission:** Programmiere den Rover so, dass er sichere, intelligente Entscheidungen autonom mit bedingter Logik trifft.

### Lektion-2-Szenarien

Du wirst Entscheidungssysteme implementieren für:
1. **Sicherheitsüberwachung** (Übung 1): Prüfung von Temperatur-, Batterie- und Strahlungsschwellenwerten
2. **Energieverwaltung** (Übung 2): Entscheidung über Betriebsmodi basierend auf Batterie UND Ladestatus
3. **Navigation** (Übung 3): Verarbeitung mehrerer Sensoren zur Gefahrenerkennung mit ODER-Logik
4. **Missionsoperationen** (Übung 4): Komplexe verschachtelte Entscheidungen für Probensammlung

### Sol-Nummern-Kontinuität

Lektion 1 verwendete Missionstage (Sols) 1-50. Diese Lektion verwendet Sols 51-100 und zeigt den Fortschritt der Mars-Missions-Zeitlinie!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Wie du diese Lektion abschließt

### Empfohlene Reihenfolge

Folge diesen Schritten in der Reihenfolge für die beste Lernerfahrung:

1. **Lies zuerst diese Dokumentation** (30-45 Minuten)
   - Überspringe keine Abschnitte - sie bauen aufeinander auf
   - Achte besonders auf den Abschnitt = vs ==
   - Studiere die Codebeispiele

2. **Studiere die Referenzimplementierung** (15-20 Minuten)
   - Öffne MarsRoverDecisions_REFERENCE_ONLY.java
   - Lies die Lehrkommentare
   - Führe es aus, um bedingte Logik in Aktion zu sehen
   - Vergleiche Abschnitte mit Übungsanforderungen

3. **Vervollständige Übungen in Reihenfolge** (90-120 Minuten insgesamt)
   - Übung 1: Grundlegende if-Anweisungen (15-20 Min)
   - Übung 2: if-else und &&-Operator (20-25 Min)
   - Übung 3: else-if und ||-Operator (25-30 Min)
   - Übung 4: Verschachtelte Bedingungen - OPTIONAL (30-45 Min)

4. **Beantworte Reflexionsfragen** (15-20 Minuten)
   - Teste dein konzeptionelles Verständnis
   - Denke über die Syntax hinaus zum "Warum"

5. **Überprüfe bei Bedarf mit Lösungen**
   - Im Verzeichnis solutions/
   - Schaue erst nach, nachdem du selbst versucht hast!

### Lerntipps

- **Nimm dir Zeit für Übung 1** - sie ist grundlegend
- **Überspringe nicht die Warnung "= vs =="** - das verwirrt anfangs jeden
- **Führe deinen Code häufig aus** - kompiliere und teste nach jedem TODO
- **Lies Fehlermeldungen sorgfältig** - BlueJ sagt dir, was falsch ist
- **Verwende die erwartete Ausgabe zur Selbstkontrolle** - stimmt deine Ausgabe überein?

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Bedingte Anweisungen verstehen

### Was sind bedingte Anweisungen?

**Bedingte Anweisungen** ermöglichen es deinem Programm, unterschiedlichen Code auszuführen, basierend darauf, ob Bedingungen wahr oder falsch sind.

Denke an sie als **Entscheidungspunkte** in deinem Code:
- "WENN die Temperatur unter dem Gefrierpunkt ist, aktiviere Heizungen"
- "WENN die Batterie schwach ist, wechsle in den Energiesparmodus"
- "WENN ein Hindernis erkannt wird, stoppe den Rover"

### Reale Analogie

Stell dir vor, du steuerst einen Mars-Rover manuell. Du triffst ständig Entscheidungen:

```
Du: "Ist ein Hindernis voraus?"
Sensor: "Ja"
Du: "Dann STOPPE sofort!"

Du: "Ist die Batterie unter 20%?"
Sensor: "Ja"
Du: "Lädt sie?"
Sensor: "Nein"
Du: "Dann wechsle in den Sparmodus!"
```

Bedingte Anweisungen ermöglichen es dir, diese Entscheidungsregeln im Code zu schreiben, damit der Rover sie automatisch treffen kann.

### Die Grundstruktur

Jede bedingte Anweisung hat zwei Teile:

1. **Bedingung** - Eine Frage, die zu wahr oder falsch ausgewertet wird
2. **Aktion** - Code, der ausgeführt wird, wenn die Bedingung wahr ist


[ASCII-Diagramm-Beschreibung: Flussdiagramm zeigt grundlegenden if-Anweisungs-Entscheidungspfad mit Bedingungs-Raute, wahrem Pfad zur Aktionsausführung, falschen Pfad zum Überspringen zur Fortsetzung.]

         +-------------------+
         | temperature < -50 |
         +-------------------+
                 |
         +-------+-------+
         |               |
       true            false
         |               |
         v               v
   +-----------+    +-----------+
   | Zeige     |    | Überspringe |
   | Warnung   |    | zu nächstem |
   | an        |    | Code        |
   +-----------+    +-----------+
         |               |
         +-------+-------+
                 |
                 v
         (Programm fährt fort)

**Beschriftung:** Wenn die Bedingung zu wahr ausgewertet wird, wird die Warnung angezeigt; andernfalls überspringt das Programm die Aktion und fährt fort. Beide Pfade konvergieren nach dem Entscheidungspunkt.


```java
if (bedingung) {
    // Aktion - Code der ausgeführt wird, wenn Bedingung wahr ist
}
```

Beispiel:
```java
if (temperature < -60) {
    System.out.println("WARNUNG: Extreme Kälte!");
}
```

**Wie es funktioniert:**
- Java wertet `temperature < -60` aus
- Wenn temperature -65 ist, ist die Bedingung **wahr**, also wird die Warnung ausgegeben
- Wenn temperature -45 ist, ist die Bedingung **falsch**, also passiert nichts

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Vergleichsoperatoren

--- Vergleichsoperatoren ------------------------------------------------------

Vergleichsoperatoren ermöglichen es dir, Werte zu vergleichen und Bedingungen zu erstellen. Sie geben immer `true` oder `false` (boolesche Werte) zurück.

### Alle sechs Vergleichsoperatoren

| Operator | Bedeutung | Beispiel | Wann wahr | Mars-Missions-Anwendungsfall |
|----------|---------|---------|-----------|----------------------|
| `==` | Gleich | `battery == 100` | battery ist genau 100 | Prüfe ob vollständig geladen |
| `!=` | Ungleich | `status != "OFFLINE"` | status ist nicht "OFFLINE" | Verifiziere dass Sensor funktioniert |
| `<` | Kleiner als | `temperature < -50` | temperature ist unter -50 | Extreme-Kälte-Warnung |
| `>` | Größer als | `battery > 80` | battery ist über 80 | Ausreichende-Energie-Prüfung |
| `<=` | Kleiner oder gleich | `pressure <= 600` | pressure ist 600 oder niedriger | Niedrigdruck-Alarm |
| `>=` | Größer oder gleich | `radiation >= 0.3` | radiation ist 0,3 oder höher | Strahlungssicherheitsschwelle |


[ASCII-Diagramm-Beschreibung: Zahlenlinie zeigt Vergleichsoperatoren mit Beispieltemperaturwerten, die kleiner-als-, gleich- und größer-als-Beziehungen mit Sicherheitsschwellenwerten demonstrieren.]

     <          ==         >
     |-----------|---------|
   -60°C      -50°C      -40°C
     |           |         |
  (zu kalt) (Schwelle)  (sicher)

  temperature < -50  -->  true wenn temperature ist -60
  temperature == -50 -->  true wenn temperature ist genau -50
  temperature > -50  -->  true wenn temperature ist -40

  -70    -60    -50    -40    -30    -20    -10     0
   |------|------|------|------|------|------|------|
     ^                    ^                    ^
   < -50             >= -50 && <= -20        > -20
  EXTREM            AKZEPTABEL              WARM

**Beschriftung:** Vergleichsoperatoren helfen, Sicherheitsschwellenwerte für Entscheidungsfindung festzulegen. Die Zahlenlinie zeigt, wie verschiedene Temperaturbereiche unterschiedliche Rover-Reaktionen im Sicherheitssystem auslösen.


### Beispiele im Kontext

```java
// Exakte Gleichheitsprüfung (==)
if (battery == 100) {
    System.out.println("Batterie vollständig geladen!");
}

// Ungleichheitsprüfung (!=)
if (battery != 0) {
    System.out.println("Batterie hat noch Ladung");
}

// Kleiner als (<)
if (temperature < -60) {
    System.out.println("Gefährlich kalt!");
}

// Größer als (>)
if (radiation > 0.5) {
    System.out.println("Strahlung zu hoch!");
}

// Kleiner oder gleich (<=)
if (battery <= 20) {
    System.out.println("Batterie niedrig oder kritisch niedrig");
}

// Größer oder gleich (>=)
if (temperature >= -40) {
    System.out.println("Temperatur akzeptabel für Operationen");
}
```

### Bereichsprüfungen (Operatoren kombinieren)

Um zu prüfen, ob ein Wert innerhalb eines Bereichs liegt, kombiniere Operatoren mit &&:

```java
// Prüfe ob Temperatur zwischen -40 und 10 ist
if (temperature >= -40 && temperature <= 10) {
    System.out.println("Temperatur im sicheren Betriebsbereich");
}

// Prüfe ob Batterie in Warnzone ist (zwischen 10 und 20)
if (battery > 10 && battery < 20) {
    System.out.println("Batterie geht in Warnzone");
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Boolesche Operatoren

--- Boolesche Logikgatter -------------------------------------------------------

Boolesche Operatoren ermöglichen es dir, **mehrere Bedingungen** zu komplexerer Entscheidungslogik zu kombinieren.

### Die drei booleschen Operatoren

Denke an boolesche Operatoren als **Wörter, die Bedingungen verbinden**:

#### && (UND) - "Beide Bedingungen müssen wahr sein"

```java
if (battery < 20 && !isCharging) {
    System.out.println("Niedrige Batterie UND lädt nicht - Notfall!");
}
```


[ASCII-Diagramm-Beschreibung: UND-Gatter-Wahrheitstabelle zeigt, dass beide Eingänge wahr sein müssen, damit die Ausgabe wahr ist, mit Beispiel unter Verwendung von Batterie- und Ladestatus.]

  UND-Gatter (&&) - Beide erforderlich

  +----------+
  | Eingabe A  |---\
  +----------+    \
                   +----> Ausgabe
  +----------+    /
  | Eingabe B  |---/
  +----------+

  Wahrheitstabelle:
  +-------+-------+----------+
  |   A   |   B   | Ergebnis |
  +-------+-------+----------+
  | false | false | false    |
  | false | true  | false    |
  | true  | false | false    |
  | true  | true  | TRUE     | <-- Nur dieser Fall!
  +-------+-------+----------+

  Beispiel: battery < 20 && !isCharging
  Beide "niedrige Batterie" UND "lädt nicht" müssen wahr sein
  um den Notfallmodus auszulösen

**Beschriftung:** UND-Operator erfordert, dass beide Bedingungen wahr sind. Verwende ihn, wenn alle Anforderungen gleichzeitig erfüllt sein müssen, wie die Prüfung von sowohl Batteriestand UND Ladestatus in Sicherheitssystemen.


**Wahrheitstabelle für &&:**
- `true && true` → **true**
- `true && false` → false
- `false && true` → false
- `false && false` → false

**Nur wahr, wenn BEIDE Seiten wahr sind!**

**Mars-Missions-Beispiel:**
"Können wir nach Proben bohren? Wir brauchen SOWOHL ausreichend Batterie UND stabiles Gelände."
```java
if (battery > 50 && terrainStable) {
    System.out.println("Bedingungen erfüllt - Mit Bohren fortfahren");
}
```

#### || (ODER) - "Eine der Bedingungen kann wahr sein"

```java
if (obstacleLeft || obstacleRight) {
    System.out.println("Hindernis auf einer Seite erkannt - Stopp!");
}
```


[ASCII-Diagramm-Beschreibung: ODER-Gatter-Wahrheitstabelle zeigt, dass jede wahre Eingabe zu wahrer Ausgabe führt, mit Beispiel unter Verwendung von Hinderniserkennungssensoren.]

  ODER-Gatter (||) - Eines funktioniert

  +----------+
  | Eingabe A  |---\
  +----------+    \
                   +----> Ausgabe
  +----------+    /
  | Eingabe B  |---/
  +----------+

  Wahrheitstabelle:
  +-------+-------+----------+
  |   A   |   B   | Ergebnis |
  +-------+-------+----------+
  | false | false | false    | <-- Nur dieser Fall ist falsch
  | false | true  | TRUE     |
  | true  | false | TRUE     |
  | true  | true  | TRUE     |
  +-------+-------+----------+

  Beispiel: obstacleLeft || obstacleRight
  Jeder Sensor, der ein Hindernis erkennt, löst Stopp aus
  Sicherheitssysteme verwenden ODER für Gefahrenerkennung

**Beschriftung:** ODER-Operator erfordert, dass mindestens eine Bedingung wahr ist. Verwende ihn, wenn mehrere alternative Auslöser dieselbe Reaktion erzeugen sollen, wie Gefahrenerkennung von jedem Sensor im Sicherheitssystem.


**Wahrheitstabelle für ||:**
- `true || true` → **true**
- `true || false` → **true**
- `false || true` → **true**
- `false || false` → false

**Wahr, wenn EINE Seite wahr ist (eine oder beide)!**

**Mars-Missions-Beispiel:**
"Sollen wir stoppen? Ja, wenn IRGENDEIN Gefahrensensor auslöst."
```java
if (cliffAhead || obstacleDetected || unstableTerrain) {
    System.out.println("Gefahr erkannt - Stoppe");
}
```

#### ! (NICHT) - "Kehre den wahr/falsch-Wert um"

```java
if (!isCharging) {
    System.out.println("Lädt nicht - Prüfe Solarpanels");
}
```


[ASCII-Diagramm-Beschreibung: NICHT-Gatter-Wahrheitstabelle zeigt logische Negation, die boolesche Werte umkehrt, mit Beispiel zur Prüfung des Ladestatus.]

  NICHT-Gatter (!) - Umkehrung

  +----------+
  |  Eingabe   |----+  NICHT  +----> Ausgabe
  +----------+

  Wahrheitstabelle:
  +----------+----------+
  | Eingabe  | Ergebnis |
  +----------+----------+
  | true     | false    | <-- Umgekehrt
  | false    | true     | <-- Umgekehrt
  +----------+----------+

  Beispiel: !isCharging
  Wenn charging true ist,  ist !isCharging false
  Wenn charging false ist, ist !isCharging true

  Sicherheitssysteme prüfen auf Abwesenheit erforderlicher Bedingungen

**Beschriftung:** NICHT-Operator kehrt boolesche Werte um. Verwende ihn, um auf die Abwesenheit einer Bedingung zu prüfen, wie zu prüfen, dass ein System NICHT in einem bestimmten Zustand ist oder dass eine Sicherheitsanforderung NICHT erfüllt ist.


**Wahrheitstabelle für !:**
- `!true` → **false**
- `!false` → **true**

**Kehrt den booleschen Wert um!**

**Mars-Missions-Beispiel:**
"Wenn der Sensor NICHT offline ist, können wir der Messung vertrauen."
```java
if (!sensorOffline) {
    System.out.println("Sensor funktionsfähig - Messung gültig");
}
```

### Alle drei Operatoren kombinieren

Echte Missionslogik kombiniert oft mehrere Operatoren:

```java
// Können wir eine Probe sammeln?
// Ja wenn: (gute Batterie UND sichere Temp) ODER Notfallüberschreibung autorisiert
if ((battery > 50 && temperature > -40) || emergencyOverride) {
    System.out.println("Probensammlung autorisiert");
}

// Sollen wir stoppen?
// Ja wenn: irgendeine Gefahr erkannt UND NICHT im Überschreibungsmodus
if ((cliffAhead || obstacleDetected) && !overrideMode) {
    System.out.println("Stoppe aufgrund von Gefahr");
}
```

**Verwende Klammern**, um komplexe Bedingungen klar zu machen!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Bedingte Strukturen

--- Entscheidungsmuster --------------------------------------------------

### Grundlegende if-Anweisung

**Verwende wenn:** Du etwas tun willst, WENN eine Bedingung wahr ist

**Struktur:**
```java
if (bedingung) {
    // Code läuft nur wenn Bedingung wahr ist
}
```

**Beispiel:**
```java
if (battery < 10) {
    System.out.println("KRITISCH: Batterie fast leer!");
}
```

**Was passiert:**
- Wenn battery 8 ist → gibt "KRITISCH" aus
- Wenn battery 65 ist → passiert nichts, Code fährt fort

**Verwende immer geschweifte Klammern { }** auch für einzelne Anweisungen - das ist beste Praxis!

### if-else-Anweisung

**Verwende wenn:** Du zwei exklusive Pfade hast (mache das eine ODER das andere)

**Struktur:**
```java
if (bedingung) {
    // Läuft wenn Bedingung WAHR ist
} else {
    // Läuft wenn Bedingung FALSCH ist
}
```


[ASCII-Diagramm-Beschreibung: Flussdiagramm zeigt if-else-Anweisung mit zwei unterschiedlichen Ausführungspfaden, die nach der Ausführung konvergieren und sich gegenseitig ausschließende Entscheidungszweige demonstrieren.]

              +-------------------+
              | Bedingung ist wahr?|
              +-------------------+
                      |
              +-------+-------+
              |               |
            true            false
              |               |
              v               v
       +-------------+  +-------------+
       | Führe       |  | Führe       |
       | if-Körper   |  | else-Körper |
       | aus         |  | aus         |
       +-------------+  +-------------+
              |               |
              +-------+-------+
                      |
                      v
              (Programm fährt fort)

**Beschriftung:** If-else bietet zwei sich gegenseitig ausschließende Pfade. Genau ein Zweig wird basierend auf der Bedingungsauswertung ausgeführt, dann konvergieren beide Pfade. Dies ist grundlegend für binäre Entscheidungsfindung in Sicherheitssystemen.


**Beispiel:**
```java
if (battery < 20) {
    System.out.println("Wechsle in Energiesparmodus");
} else {
    System.out.println("Batterie ausreichend - Normalbetrieb");
}
```

**Was passiert:**
- Wenn battery 15 ist → gibt "Wechsle in Energiesparmodus" aus
- Wenn battery 65 ist → gibt "Batterie ausreichend - Normalbetrieb" aus
- **Genau EINER der Blöcke wird immer ausgeführt**

**Mars-Missions-Verwendung:** Binäre Entscheidungen - lädt oder lädt nicht, sicher oder unsicher, gehe oder stoppe.

### else-if-Kette

**Verwende wenn:** Du mehrere exklusive Pfade hast (prüfe mehrere Bedingungen in Reihenfolge)

**Struktur:**
```java
if (bedingung1) {
    // Läuft wenn bedingung1 WAHR ist
} else if (bedingung2) {
    // Läuft wenn bedingung1 FALSCH und bedingung2 WAHR ist
} else if (bedingung3) {
    // Läuft wenn bedingung1 und bedingung2 FALSCH und bedingung3 WAHR ist
} else {
    // Läuft wenn alle Bedingungen FALSCH sind (optionaler Catch-all)
}
```

**Beispiel:**
```java
if (temperature < -60) {
    System.out.println("EXTREME KÄLTE");
} else if (temperature < -40) {
    System.out.println("Sehr kalt");
} else if (temperature < -20) {
    System.out.println("Kalt");
} else if (temperature < 0) {
    System.out.println("Unter Gefrierpunkt");
} else {
    System.out.println("Über Gefrierpunkt");
}
```

**Was passiert:**
- Prüft Bedingungen **von oben nach unten**
- **Erste wahre Bedingung gewinnt** - führt ihren Block aus und überspringt den Rest
- Wenn temperature -50 ist, gibt "Sehr kalt" aus und stoppt Prüfung
- **Nur EIN Block wird jemals ausgeführt**

**WICHTIG:** Reihenfolge ist wichtig! Setze spezifischste Bedingungen zuerst.

### Verschachtelte Bedingungen

**Verwende wenn:** Du Bedingungen innerhalb anderer Bedingungen prüfen musst (Entscheidungsbäume)

**Struktur:**
```java
if (äußereBedingung) {
    // Läuft wenn äußereBedingung wahr ist

    if (innereBedingung) {
        // Läuft wenn SOWOHL äußereBedingung ALS AUCH innereBedingung wahr sind
    } else {
        // Läuft wenn äußereBedingung wahr aber innereBedingung falsch ist
    }
} else {
    // Läuft wenn äußereBedingung falsch ist
}
```


[ASCII-Diagramm-Beschreibung: Verschachtelte Bedingungen-Entscheidungsbaum zeigt mehrstufige Entscheidungsfindung mit äußeren und inneren Bedingungsprüfungen, demonstriert hierarchische Sicherheitssystemlogik.]

                    +--------------------+
                    | battery > 50 ?     |
                    | (Äußere Bedingung) |
                    +--------------------+
                            |
                    +-------+-------+
                    |               |
                  true            false
                    |               |
                    v               v
         +---------------------+   +-------------------+
         | Prüfe Temperatur    |   | Batterie zu       |
         | (Innere Bedingung)  |   | niedrig           |
         | -40 < temp < 10 ?   |   | Sicherheit: Kehre |
         +---------------------+   | sofort zur Basis  |
                    |               | zurück            |
         +----------+----------+    +-------------------+
         |                     |
       true                  false
         |                     |
         v                     v
  +--------------+      +--------------------+
  | Alles sicher |      | Batterie OK aber   |
  | Fahre mit    |      | Temperatur         |
  | Proben-      |      | unsicher           |
  | sammlung fort|      | Warte auf bessere  |
  +--------------+      | Bedingungen        |
                        +--------------------+

**Beschriftung:** Verschachtelte Bedingungen erstellen Entscheidungsbäume, bei denen innere Prüfungen nur erfolgen, wenn äußere Bedingungen erfüllt sind. Dies ermöglicht effiziente "Early-Exit"-Logik durch zuerst kritische Anforderungen zu prüfen - ein Schlüsselmuster in Sicherheitssystemen.


**Beispiel:**
```java
if (battery > 50) {
    System.out.println("Batterie ausreichend");

    if (temperature > -40 && temperature < 10) {
        System.out.println("Temperatur auch OK");
        System.out.println("Alle Systeme GO - Sammle Probe");
    } else {
        System.out.println("Aber Temperatur außerhalb des Bereichs");
    }
} else {
    System.out.println("Batterie zu niedrig - Kehre zur Basis zurück");
}
```

**Was passiert:**
- Innere Bedingungen werden nur geprüft, wenn äußere Bedingung wahr ist
- Erstellt eine Entscheidungsbaumstruktur
- Nützlich für "Early-Exit"-Logik (prüfe kritische Dinge zuerst)

**Mars-Missions-Verwendung:** Probensammlungsprotokoll - prüfe ZUERST Batterie (am kritischsten), erst dann prüfe Temperatur, Gelände usw.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Auswertungsreihenfolge

--- Auswertungsreihenfolge und Kurzschlussauswertung -------------------------------------

### Warum Reihenfolge in else-if-Ketten wichtig ist

In einer else-if-Kette werden Bedingungen **von oben nach unten** ausgewertet. Die **erste wahre Bedingung gewinnt** und alle anderen werden übersprungen.

**FALSCHE REIHENFOLGE (unerreichbarer Code):**
```java
if (battery < 100) {
    System.out.println("Batterie nicht voll");
} else if (battery < 50) {  // Dies wird NIEMALS ausgeführt!
    System.out.println("Batterie niedrig");
}
```

**Warum fehlerhaft:** Wenn battery 30 ist:
- Erste Bedingung `battery < 100` ist wahr (30 < 100)
- Gibt "Batterie nicht voll" aus
- Überspringt den Rest
- Die Prüfung `battery < 50` ist **unerreichbar** (wird nie ausgeführt)

**KORREKTE REIHENFOLGE:**
```java
if (battery < 50) {
    System.out.println("Batterie niedrig");
} else if (battery < 100) {
    System.out.println("Batterie nicht voll");
}
```

**Warum korrekt:**
- Spezifischste Bedingung zuerst (< 50)
- Wenn battery 30 ist, fängt es in erster Bedingung ab
- Wenn battery 75 ist, überspringt erste, fängt in zweiter ab
- **Alle Fälle korrekt behandelt**

### Beste Praktiken für Reihenfolge

1. **Spezifischste Bedingungen zuerst**
   ```java
   if (temperature < -70) { ... }       // Am spezifischsten
   else if (temperature < -50) { ... }
   else if (temperature < 0) { ... }
   else { ... }                         // Am allgemeinsten
   ```

2. **Kritischste Prüfungen zuerst**
   ```java
   if (cliffAhead) { ... }        // Am gefährlichsten
   else if (obstacleNear) { ... }
   else if (roughTerrain) { ... }
   else { ... }                   // Sicher
   ```

3. **Gleichheitsprüfungen vor Bereichsprüfungen**
   ```java
   if (battery == 100) { ... }    // Exakte Übereinstimmung zuerst
   else if (battery > 80) { ... } // Bereich zweitens
   ```

### Kurzschlussauswertung

Boolesche Operatoren werten **von links nach rechts** aus und stoppen, sobald das Ergebnis feststeht:

**&& macht Kurzschluss bei false:**
```java
if (battery > 50 && temperature > -40) { ... }
```
- Wenn `battery > 50` falsch ist, prüft Java nicht einmal temperature
- Warum? Weil false && irgendetwas = false

**|| macht Kurzschluss bei true:**
```java
if (obstacleLeft || obstacleRight) { ... }
```
- Wenn `obstacleLeft` wahr ist, prüft Java nicht obstacleRight
- Warum? Weil true || irgendetwas = true

**Praktischer Nutzen:** Effizienterer und sichererer Code!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Vollständiges Codebeispiel

Die Referenzimplementierung `MarsRoverDecisions_REFERENCE_ONLY.java` demonstriert ALLE Konzepte in dieser Lektion:

### Was demonstriert wird

**Abschnitt 1: Grundlegende if-Anweisungen**
- Einzelne Bedingungen mit Vergleichsoperatoren
- Temperatur-, Batterie- und Strahlungsprüfungen
- Korrekte Verwendung von == für Gleichheit (nicht =)

**Abschnitt 2: if-else mit &&-Operator**
- Binäre Entscheidungen
- Bedingungen mit UND kombinieren
- Boolesche Negation mit !

**Abschnitt 3: else-if-Ketten mit ||-Operator**
- Mehrere exklusive Pfade
- Alternative Bedingungen mit ODER
- Korrekte Reihenfolge von spezifisch zu allgemein

**Abschnitt 4: Verschachtelte Bedingungen**
- Entscheidungsbäume
- Alle Operatoren kombiniert
- Echtes Probensammlungsprotokoll

**Abschnitt 5: Komplexe boolesche Ausdrücke**
- Klammern für Vorrang
- Mehrere Operatoren zusammen
- Notfallüberschreibungslogik

### Wie man die Referenz studiert

1. **Öffne die Datei** in BlueJ
2. **Lies Abschnitt für Abschnitt** - übereile nichts
3. **Führe den Code aus** und beobachte die Ausgabe
4. **Versuche Werte zu ändern** und erneut auszuführen
5. **Vergleiche mit Übungen** - finde ähnliche Muster

Die Referenz ist dein **Wegweiser** zum Vervollständigen der Übungen!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Geführte Übungen

### Übung 1: Grundlegende Bedingungen und Sicherheitsprüfungen

**Datei:** Exercise01.java
**Zeit:** 15-20 Minuten
**Schwierigkeit:** Einfach

**Was du üben wirst:**
- Schreiben grundlegender if-Anweisungen
- Verwendung aller sechs Vergleichsoperatoren (<, >, <=, >=, ==, !=)
- Verständnis des kritischen Unterschieds zwischen = und ==

**Missionsszenario:**
Implementiere automatische Sicherheitsschwellenwertüberwachung für Temperatur-, Batterie- und Strahlungswerte.


+-----------------------------------------------------------------------------+
| WARNUNG: = vs == ist DER häufigste Fehler! Verwende immer == für Vergleich! |
+-----------------------------------------------------------------------------+


**Wichtiger Lernpunkt:**
- **=** weist einen Wert zu: `battery = 50` (speichert 50 in battery)
- **==** vergleicht Werte: `battery == 50` (prüft ob battery gleich 50 ist)
- Verwendung von = in einer Bedingung verursacht Fehler!

**Erwartete Ausgabevorschau:**
```
[SOL 52] SICHERHEITSPRÜFUNG INITIIERT
WARNUNG: Extreme Kälte erkannt - Temperatur: -65,3 C
KRITISCH: Niedrige Batterie - Batterie: 8%
ALARM: Erhöhte Strahlungswerte - 0,35 mSv/Tag
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Übung 2: Energieverwaltung mit zusammengesetzten Bedingungen

**Datei:** Exercise02.java
**Zeit:** 20-25 Minuten
**Schwierigkeit:** Mittel

**Was du üben wirst:**
- if-else-Anweisungen für binäre Entscheidungen
- &&-Operator (UND) zum Kombinieren von Bedingungen
- !-Operator (NICHT) für Negation
- Beginn von else-if-Ketten

**Missionsszenario:**
Implementiere Energieverwaltungslogik, die Betriebsmodi basierend auf Batteriestand UND Ladestatus entscheidet.

**Neues eingeführtes Konzept:** &&-Operator (UND)
- BEIDE Bedingungen müssen wahr sein
- Beispiel: `battery < 20 && !isCharging` bedeutet "niedrige Batterie UND lädt nicht"

**Erwartete Ausgabevorschau:**
```
[SOL 63] ENERGIEVERWALTUNGSSYSTEM
Entscheidungslog: Batterie unter 20% und lädt nicht - Wechsle in Energiesparmodus
Entscheidungslog: Bedingungen nicht erfüllt für energieintensive Operationen
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Übung 3: Navigation mit Mehrsensor-Logik

**Datei:** Exercise03.java
**Zeit:** 25-30 Minuten
**Schwierigkeit:** Mittel

**Was du üben wirst:**
- else-if-Ketten für mehrere exklusive Pfade
- ||-Operator (ODER) für alternative Bedingungen
- Kombinieren von &&- und ||-Operatoren
- Verständnis der Wichtigkeit der Auswertungsreihenfolge

**Missionsszenario:**
Verarbeite mehrere Navigationssensoren, um Gefahren zu erkennen und geeignete Reaktionen zu wählen.

**Neues eingeführtes Konzept:** ||-Operator (ODER)
- JEDE wahre Bedingung löst die Aktion aus
- Beispiel: `obstacleLeft || obstacleRight` bedeutet "Hindernis auf einer der Seiten"

**Wichtige Reflexion:**
Überlege nach Abschluss: "Was wenn du die Reihenfolge der Bedingungen tauschst? Können einige unerreichbar werden?"

**Erwartete Ausgabevorschau:**
```
[SOL 74] NAVIGATIONSSYSTEM AKTIV
Gefahrenerkennung: Hindernis erkannt - STOPPE
  → Hindernis auf RECHTER Seite
Sensorfusion: 1 von 4 Sensoren melden Gefahren
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Übung 4: Integrierte Missionslogik (Erweiterungsherausforderung)

**Datei:** Exercise04_Extension.java
**Zeit:** 30-45 Minuten
**Schwierigkeit:** Herausfordernd (OPTIONAL)

**Was du üben wirst:**
- Verschachtelte Bedingungen (Bedingungen innerhalb von Bedingungen)
- Alle drei booleschen Operatoren (&&, ||, !) kombiniert
- Komplexe Entscheidungsbäume
- Klammern zur Kontrolle der Auswertungsreihenfolge
- Professionelle Missionsprotokollimplementierung

**Missionsszenario:**
Implementiere das vollständige Probensammlungsprotokoll mit mehreren verschachtelten Prüfungen: Batterie → Temperatur → Gelände → Gefahr → Nähe.

**Integration:** Diese Übung kombiniert ALLES aus den Übungen 1-3!

**Warum verschachtelt?**
- Prüfe zuerst kritische Ressourcen (Batterie)
- Prüfe Details nur, wenn Ressourcen verfügbar (effizient!)
- "Early-Exit"-Muster - scheitere schnell bei großen Problemen

**Erwartete Ausgabevorschau:**
```
[SOL 89] PROBENSAMMLUNGSPROTOKOLL INITIIERT
✓ Batterieprüfung: 65% - BESTANDEN
✓ Temperaturprüfung: -35,2 C - BESTANDEN
✓ Geländestabilität: STABIL - BESTANDEN
✓ Gefahrenerkennung: Keine Gefahren erkannt - BESTANDEN
✓ Probennähe: Ziel innerhalb 5m - BESTANDEN

ENTSCHEIDUNG: ALLE BEDINGUNGEN ERFÜLLT
→ Initiiere Probensammlungssequenz
```

**Mehrere Reflexionsfragen** enthalten, um Verständnis zu vertiefen!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Häufige Fehlerquellen

### Fehlerquelle 1: Zuweisung vs Vergleich (= vs ==)

+-----------------------------------------------------------------------------+
| WARNUNG: Dies ist der häufigste Fehler Nr. 1 für Anfänger!                 |
+-----------------------------------------------------------------------------+

**Das Problem:**
```java
// FALSCH - Dies weist 20 zu battery zu!
if (battery = 20) {  // Kompilierungsfehler oder unerwartetes Verhalten
    System.out.println("Batterie ist 20%");
}

// KORREKT - Dies prüft ob battery gleich 20 ist
if (battery == 20) {
    System.out.println("Batterie ist 20%");
}
```

**Warum es passiert:**
- = ist für Zuweisung (Speichern von Werten)
- == ist für Vergleich (Prüfen auf Gleichheit)
- Sie sehen ähnlich aus, machen aber völlig unterschiedliche Dinge!

**Wie man es sich merkt:**
- Denke "= legt einen Wert IN die Variable"
- Denke "== prüft ob Werte GLEICH sind"

**Prävention:**
- Verwende immer == in Bedingungen
- Wenn du `if (variable = wert)` siehst, ist es falsch!
- Dies wird in Übung 1 mit einem Warnkasten betont

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Fehlerquelle 2: Fehlende Klammern in Bedingungen

**Das Problem:**
```java
// RISKANT - Funktioniert, kann aber Fehler verursachen beim Erweitern
if (battery < 20)
    System.out.println("Niedrige Batterie");
    System.out.println("Prüfe Energie");  // Dies läuft IMMER!

// Die zweite Zeile ist NICHT Teil des if!
```

**Warum es schlecht ist:**
- Ohne Klammern ist nur die ERSTE Zeile Teil des if
- Leicht Fehler zu machen beim Hinzufügen von mehr Code
- Schwer zu lesen und zu verstehen

**EMPFOHLEN - Verwende immer Klammern:**
```java
if (battery < 20) {
    System.out.println("Niedrige Batterie");
    System.out.println("Prüfe Energie");  // Jetzt sind beide im if
}
```

**Beste Praxis:** Verwende { } auch für einzelne Anweisungen!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Fehlerquelle 3: Falsche else-if-Reihenfolge (Unerreichbarer Code)

**Das Problem:**
```java
// FALSCH - Zweite Bedingung ist unerreichbar!
if (battery < 100) {  // Dies fängt alles < 100 ab
    System.out.println("Batterie nicht voll");
} else if (battery < 50) {  // Dies wird NIEMALS ausgeführt!
    System.out.println("Batterie niedrig");
}

// Wenn battery 30 ist:
// - Erste Bedingung (30 < 100) ist wahr
// - Gibt "Batterie nicht voll" aus
// - Überspringt das else-if
// - "Batterie niedrig" wird nie ausgegeben!
```

**KORREKT - Spezifischstes zuerst:**
```java
if (battery < 50) {  // Prüfe spezifischen Fall zuerst
    System.out.println("Batterie niedrig");
} else if (battery < 100) {  // Dann allgemeineren Fall
    System.out.println("Batterie nicht voll");
}
```

**Regel:** Ordne else-if von **spezifischstem zu allgemeinstem**

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Fehlerquelle 4: Verwirrung bei booleschen Ausdrücken

**Das Problem:**
```java
// VERWIRREND - Zu viele Negationen
if (!(battery < 20 || temperature < -50)) {
    // Schwer zu verstehen, wann dies läuft
}

// KLARER - Verwende positive Logik
if (battery >= 20 && temperature >= -50) {
    // Viel leichter zu verstehen!
}
```

**De-Morgan-Gesetze** (fortgeschritten):
- `!(A || B)` ist dasselbe wie `!A && !B`
- `!(A && B)` ist dasselbe wie `!A || !B`

**Beste Praxis:** Verwende positive Logik wenn möglich - es ist leichter zu verstehen!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### Fehlerquelle 5: Gleitkomma-Vergleichsprobleme (Kurze Warnung)

**Das Problem:**
```java
double temp = 0.1 + 0.2;  // Könnte 0,30000000000000004 sein wegen Rundung!

if (temp == 0.3) {  // Funktioniert möglicherweise nicht wie erwartet!
    System.out.println("Temp ist 0,3");
}
```

**Warum es passiert:**
- Computer speichern Dezimalzahlen binär (nicht perfekt)
- Rundungsfehler können sich anhäufen
- Exakte Gleichheit (==) kann unzuverlässig für doubles sein

**Für diese Lektion:**
- Wir verwenden sichere Vergleiche wie `temperature > -50` (funktioniert gut!)
- Vermeide exakte Gleichheit (==) mit doubles, wenn Präzision wichtig ist

**Fortgeschrittene Lösung (jetzt nicht erforderlich):**
Verwende toleranzbasierten Vergleich (das lernst du in fortgeschrittenen Lektionen).

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Reflexionsfragen

Beantworte diese Fragen, um dein Verständnis über Syntax hinaus zu testen:

### Konzeptionelles Verständnis

**Frage 1: = vs == Erklärung**
Erkläre den Unterschied zwischen = und == in Java. Warum würde die Verwendung von = anstelle von == in einer Bedingung Probleme verursachen? Gib ein Beispiel aus deinem Mars-Rover-Code, wo dieser Fehler die Logik brechen würde.

**Frage 2: UND vs ODER Logik**
Wann solltest du && versus || verwenden? Beschreibe ein Mars-Rover-Szenario, wo && geeignet ist, und ein anderes, wo || geeignet ist. Erkläre, warum jeder Operator zu seinem Szenario passt.

**Frage 3: Auswertungsreihenfolge**
Schaue dir diesen Code an:
```java
if (battery < 100) {
    System.out.println("Nicht voll");
} else if (battery < 20) {
    System.out.println("Niedrig");
} else if (battery < 50) {
    System.out.println("Mittel");
}
```
Was ist falsch mit dieser Reihenfolge? Wenn battery 30 ist, was wird ausgegeben? Was SOLLTE ausgegeben werden? Korrigiere die Reihenfolge.

**Frage 4: Verschachtelt vs Flache Bedingungen**
Warum würdest du verschachtelte Bedingungen anstelle einer flachen if-else-Kette verwenden? Was ist der Vorteil, Batteriestand VOR Temperatur im Probensammlungsprotokoll zu prüfen?

### Ausführungsverfolgung

**Frage 5: Verfolge Code**
Gegeben diese Werte: `battery = 45`, `temperature = -35`, `terrainStable = true`, `hazardDetected = false`

Verfolge diesen Code und sage vorher, was ausgegeben wird:
```java
if (battery > 50) {
    if (temperature > -40) {
        System.out.println("A");
    }
} else if (battery > 30) {
    if (temperature > -40 && terrainStable) {
        System.out.println("B");
    } else {
        System.out.println("C");
    }
}
```

### Anwendung

**Frage 6: Entwerfe einen Entscheidungsbaum**
Entwerfe eine else-if-Kette zur Kategorisierung der Windgeschwindigkeit auf dem Mars:
- Ruhig: < 10 m/s
- Luftig: 10-20 m/s
- Windig: 20-30 m/s
- Starker Wind: 30-40 m/s
- Gefährlich: > 40 m/s

Schreibe den Code mit korrekter Reihenfolge. Warum muss er so geordnet sein?

**Frage 7: Verbindung zur realen Welt**
Wie baut Lektion 2 auf Lektion 1 auf? Was kann der Rover jetzt tun, was er vorher nicht konnte? Vorschau: Wie könnten Bedingungen mit Schleifen verwendet werden (Lektion 3)?

### Kritisches Denken

**Frage 8: Debugging-Herausforderung**
Ein Schüler schreibt:
```java
if (battery < 20 || isCharging) {
    System.out.println("Sparmodus");
}
```

Sie wollten: "Wechsle in Sparmodus, wenn Batterie niedrig ist UND nicht lädt"
Was ist falsch mit ihrem Code? Wie sollten sie es korrigieren?

**Frage 9: Vereinfachung boolescher Logik**
Kannst du diese Bedingung vereinfachen?
```java
if (battery > 20 && battery > 30) { ... }
```
Warum funktioniert deine vereinfachte Version genauso?

**Frage 10: Missionsszenario-Entwurf**
Erstelle ein neues Missionsszenario, das erfordert:
- Mindestens eine if-else-Anweisung
- Verwendung sowohl von &&- als auch ||-Operatoren
- Verschachtelte Bedingungen
Beschreibe das Szenario und schreibe den Pseudocode.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Zusammenfassung

Herzlichen Glückwunsch zum Abschluss von Lektion 2! Lass uns überprüfen, was du gemeistert hast:

### Gelernte Schlüsselkonzepte

**Bedingte Strukturen:**
- Grundlegende **if-Anweisungen** für einzelne Bedingungen
- **if-else** für binäre (Ja/Nein-) Entscheidungen
- **else-if-Ketten** für mehrere exklusive Pfade
- **Verschachtelte Bedingungen** für komplexe Entscheidungsbäume

**Gemeisterte Operatoren:**
- **Vergleich:** ==, !=, <, >, <=, >= (alle sechs!)
- **Boolesches UND (&&):** Beide Bedingungen müssen wahr sein
- **Boolesches ODER (||):** Jede Bedingung kann wahr sein
- **Boolesches NICHT (!):** Kehrt wahr/falsch um

**Wichtige Konzepte:**
- **= vs ==** - Zuweisung vs Vergleich (kritisch!)
- **Auswertungsreihenfolge** - Erste wahre Bedingung gewinnt in else-if
- **Kurzschlussauswertung** - Operatoren stoppen früh, wenn Ergebnis bekannt
- **Verschachtelungslogik** - Prüfe kritische Bedingungen zuerst

### Fähigkeiten, die du jetzt demonstrieren kannst

Du kannst jetzt:
1. Bedingte Anweisungen schreiben, um Entscheidungen basierend auf Sensordaten zu treffen
2. Mehrere Bedingungen mit booleschen Operatoren kombinieren
3. Komplexe Entscheidungsbäume mit verschachtelter Logik aufbauen
4. Häufige Fehler bei bedingten Anweisungen debuggen
5. Bedingungen auf reale Mars-Rover-Szenarien anwenden
6. Den Rover **autonom** basierend auf Bedingungen handeln lassen

### Von Lektion 1 zu Lektion 2

- **Lektion 1:** Du hast gelernt, Daten zu SPEICHERN (Variablen)
- **Lektion 2:** Du hast gelernt, ENTSCHEIDUNGEN basierend auf diesen Daten zu treffen (Bedingungen)
- **Nächste (Lektion 3):** Du wirst lernen, Entscheidungen zu WIEDERHOLEN (Schleifen)

Jede Lektion baut auf der vorherigen auf - **Programmieren ist kumulativ!**

### Das große Ganze

Bedingte Anweisungen sind **fundamental für alle Programmierung**. Jedes Programm, das du jemals schreiben wirst, verwendet sie:
- Web-Apps: "Wenn Benutzer angemeldet ist, zeige Dashboard"
- Spiele: "Wenn Spielergesundheit < 0, Spiel vorbei"
- Roboter: "Wenn Hindernis erkannt, stopp"
- Raumfahrzeuge: "Wenn Temperatur zu hoch, aktiviere Kühlung"

Du lernst die Entscheidungslogik, die in **jedem realen System** verwendet wird!

### Missionserfolg

**Sol 52-89:** Du hast den Mars-Rover erfolgreich programmiert, um:
- Sicherheitsschwellenwerte automatisch zu überwachen
- Energiesysteme intelligent zu verwalten
- Mit mehreren Sensoren zu navigieren
- Komplexe Missionsprotokolle auszuführen

Der Rover kann jetzt **selbst denken** und sichere Entscheidungen autonom Millionen Kilometer von der Erde entfernt treffen!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Hilfe bekommen

### Wenn du feststeckst

**1. Überprüfe die TODO-Hinweise**
- Jedes TODO enthält Anleitung
- Lies die Kommentare sorgfältig - sie enthalten oft die Antwort

**2. Studiere die Referenzimplementierung**
- Suche nach ähnlichen Mustern
- Lies die Lehrkommentare
- Führe sie aus, um zu sehen, wie es funktioniert

**3. Überprüfe diese Dokumentation**
- Konzepterklärungen mit Beispielen
- Abschnitt zu häufigen Fehlerquellen
- Codebeispiele für jede Struktur

**4. Vergleiche deine Ausgabe**
- Schau dir erwartete Ausgabe in Übungskommentaren an
- Was ist anders bei deiner?
- Verfolge deinen Code Schritt für Schritt

**5. Verwende die Lösungen (letzter Ausweg)**
- Versuche zuerst hart - Kämpfen hilft beim Lernen!
- Lösungen sind im Verzeichnis solutions/
- Verstehe WARUM, kopiere nicht nur

### Fehlermeldungen verstehen

**"cannot find symbol"**
- Du hast eine Variable verwendet, die nicht existiert
- Überprüfe Rechtschreibung (Groß-/Kleinschreibung!)
- Stelle sicher, dass Variable deklariert ist

**"= cannot be converted to boolean"**
- Du hast = anstelle von == in einer Bedingung verwendet
- Ändere zu ==

**"'}' expected"**
- Fehlende schließende Klammer
- Zähle { und } - sie müssen übereinstimmen

**"unreachable statement"**
- Toter Code, der nie ausgeführt werden kann
- Überprüfe else-if-Reihenfolge
- Vereinfache Logik

### Zusätzliche Ressourcen

- **Mars-Missions-Kontext:** Jedes Beispiel bezieht sich auf echte Rover-Operationen
- **Vergleichsoperatoren-Tabelle:** Abschnitt 5 dieses Dokuments
- **Boolesche-Operatoren-Leitfaden:** Abschnitt 6 dieses Dokuments
- **Häufige Fehlerquellen:** Abschnitt 11 dieses Dokuments
- **Reflexionsfragen:** Abschnitt 12 testet Verständnis

### Denk dran

- **Jeder kämpft mit = vs ==** - du bist nicht allein!
- **Reihenfolge ist wichtig in else-if** - das verwirrt selbst erfahrene Programmierer
- **Nimm dir Zeit** - Verständnis ist wichtiger als Geschwindigkeit
- **Übung macht den Meister** - versuche die Übungen nach Abschluss zu modifizieren

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

**Du machst ausgezeichnete Fortschritte! Mach weiter - du baust echte Programmierfähigkeiten auf, die überall gelten!**

*Mars-Mission-Programmierakademie - Lektion 2: Bedingte Anweisungen und Entscheidungsfindung*
