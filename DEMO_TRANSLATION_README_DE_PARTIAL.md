# Mars Mission Programming Academy

**Programmieren lernen durch die Erkundung des Roten Planeten!**

Willkommen bei der Mars Mission Programming Academy, einem praxisorientierten Programmierlehrplan, der Gymnasiasten die Grundlagen der Informatik im spannenden Kontext der Mars-Erforschung vermittelt.

## Über dieses Projekt

Die Mars Mission Programming Academy verwandelt abstrakte Programmierkonzepte in konkrete, bedeutungsvolle Herausforderungen. Als studentische Ingenieurin oder studentischer Ingenieur in dieser Akademie schreibst du Code, der echte Sensordaten des Mars-Rovers verarbeitet, kritische Missionsentscheidungen trifft und die Besatzung bei der ersten interplanetaren Expedition der Menschheit schützt.

Jede Lektion baut deine Fähigkeiten schrittweise auf und bewahrt dabei eine fesselnde Erzählung, die Programmierung mit realen wissenschaftlichen Anwendungen verbindet.

## Zielgruppe

Dieser Lehrplan ist konzipiert für:
- **Gymnasiasten** (14-18 Jahre)
- **Programmieranfänger** ohne vorherige Programmiererfahrung
- **Selbstständig Lernende**, die praktische Herausforderungen wünschen
- **MINT-Enthusiasten**, die sich für Weltraumforschung und Informatik interessieren

## Technologie-Stack

- **Programmiersprache:** Java 11+
- **Entwicklungsumgebung:** BlueJ IDE 5.x+
- **Versionskontrolle:** Git
- **Dokumentation:** Markdown

## Erste Schritte

### Voraussetzungen

Bevor du mit den Lektionen beginnst, benötigst du:
1. **BlueJ IDE** installiert auf deinem Computer (Version 5.x oder höher)
2. **Java Development Kit (JDK)** Version 11 oder höher
3. **Git** zum Klonen des Repositorys (optional - du kannst es auch als ZIP herunterladen)
4. Einen **Texteditor** zum Anzeigen von Markdown-Dateien (oder lies sie auf GitHub)

### Einrichtungsanweisungen

#### Option 1: Mit Git klonen (Empfohlen)
```bash
git clone <repository-url>
cd Algorithmen
```

#### Option 2: ZIP herunterladen
1. Klicke auf die grüne Schaltfläche "Code" auf GitHub
2. Wähle "Download ZIP"
3. Entpacke die ZIP-Datei an einen Ort auf deinem Computer
4. Notiere den Ordnerpfad zum Öffnen in BlueJ

### Eine Lektion in BlueJ öffnen

1. Starte BlueJ
2. Klicke auf **Project** > **Open Project...**
3. Navigiere zum Lektionsordner (z.B. `lessons/lesson-01-variables-and-sensor-data/`)
4. Klicke auf **Open**
5. Die Lektionsdateien erscheinen in BlueJs Klassendiagramm

Für detaillierte Einrichtungsanweisungen siehe **[Erste-Schritte-Anleitung](/home/lgo/Pictures/Algorithmen/docs/getting-started.md)**.

## Lehrplan-Übersicht

### Lektion 1: Variablen und Sensordaten
**Status:** Verfügbar
**Schwierigkeit:** Anfänger
**Geschätzte Zeit:** 1-2 Stunden

Lerne die Grundlagen von Variablen und Datentypen, indem du Sensormessungen des Mars-Rovers verarbeitest. Speichere Temperatur-, Atmosphärendruck- und CO₂-Daten mit geeigneten Datentypen, führe dann Berechnungen durch und erstelle formatierte Sensorberichte.

**Was du lernen wirst:**
- Variablendeklaration und -initialisierung
- Grundlegende Datentypen (`int`, `double`, `String`, `boolean`)
- Einfache arithmetische Operationen
- String-Konkatenation und Ausgabeformatierung
- Datenpräzision im wissenschaftlichen Rechnen

**Hier beginnen:** [Lektion 1 README](/home/lgo/Pictures/Algorithmen/lessons/lesson-01-variables-and-sensor-data/README.md)

### Lektion 2: Bedingungen und Entscheidungsfindung
**Status:** Demnächst
**Schwierigkeit:** Anfänger-Fortgeschritten

Bringe deinen Mars-Rover-Programmen bei, intelligent auf Sensordaten zu reagieren, indem du Bedingungsanweisungen verwendest.

### Lektion 3: Schleifen und Wiederholung
**Status:** Geplant
**Schwierigkeit:** Fortgeschritten

Verarbeite mehrere Sensormessungen über die Zeit mit Schleifen und Iteration.

### Zukünftige Lektionen
Zusätzliche Lektionen zu Methoden, Arrays, objektorientierter Programmierung und fortgeschritteneren Themen sind in Entwicklung.

## Repository-Struktur

```
Algorithmen/
├── lessons/                          # Lektionsmaterialien für Lernende
│   └── lesson-01-variables-and-sensor-data/
│       ├── README.md                 # Schnellstart-Anleitung der Lektion
│       ├── lesson01.md               # Vollständige Lektionsdokumentation
│       ├── MarsRoverSensors.java     # Referenzimplementierung
│       ├── package.bluej             # BlueJ-Projektdatei
│       └── exercises/                # Übungsaufgaben
│           ├── Exercise01.java
│           ├── Exercise02.java
│           ├── Exercise03.java
│           └── Exercise04_Extension.java
│
├── solutions/                        # Lösungsdateien (zur Selbstkontrolle)
│   └── lesson-01-variables-and-sensor-data/
│       ├── MarsRoverSensors_Solution.java
│       └── exercises/
│
├── docs/                            # Unterstützende Dokumentation
│   ├── getting-started.md           # Einrichtungs- und Installationsanleitung
│   └── troubleshooting.md           # Häufige Probleme und Lösungen
│
├── assets/                          # Kursmaterialien und Ressourcen
│   └── Algorithmen.pdf              # Referenzbuch
│
└── agent-os/                        # Entwicklungsspezifikationen
    └── specs/                       # Technische Spezifikationen für Lektionen
```

## Lernphilosophie

Die Mars Mission Programming Academy basiert auf diesen Grundprinzipien:

### 1. Kontextgesteuertes Lernen
Jedes Programmierkonzept wird durch ein bedeutungsvolles reales Szenario eingeführt. Anstatt Variablen isoliert zu lernen, wirst du sie verwenden, um tatsächliche Probleme zu lösen, mit denen Mars-Missionsingenieure konfrontiert sind.

### 2. Progressive Schwierigkeit
Die Lektionen bauen sorgfältig aufeinander auf und führen jeweils ein neues Konzept ein. Frühe Übungen bieten umfangreiche Unterstützung, während spätere Herausforderungen zur unabhängigen Problemlösung ermutigen.

### 3. Praxisorientiertes Üben
Über Code zu lesen reicht nicht aus - du lernst durch Tun. Jede Lektion enthält mehrere Übungen, die es dir ermöglichen, Konzepte sofort zu üben.

### 4. Selbstgesteuertes Erkunden
Alle Materialien sind für selbstständiges Lernen konzipiert. Klare Dokumentation, Beispielcode und Lösungsdateien ermöglichen es dir, in deinem eigenen Tempo zu lernen.

### 5. Wissenschaftliche Authentizität
Sensorwerte, Berechnungen und Szenarien basieren auf echten Mars-Missionsdaten. Du wirst eine Wertschätzung dafür entwickeln, wie Programmierung tatsächliche wissenschaftliche Forschung unterstützt.

## Wie man diesen Lehrplan verwendet

### Für Lernende

1. **Beginne mit Lektion 1** - selbst wenn du etwas Programmiererfahrung hast, wird der Mars-Missions-Kontext es ansprechend machen
2. **Lies die Lektionsdokumentation**, bevor du in den Code eintauchst
3. **Studiere die Referenzimplementierung**, um Konzepte in Aktion zu sehen
4. **Bearbeite die Übungen der Reihe nach** - sie sind so konzipiert, dass sie schrittweise aufbauen
5. **Probiere die Erweiterungsaufgaben**, wenn du dich weiter fordern möchtest
6. **Überprüfe Lösungen erst nach dem Versuch der Übungen** - Mühe ist Teil des Lernens!
7. **Beantworte Reflexionsfragen**, um dein konzeptionelles Verständnis zu testen

### Für Pädagogen

Dieser Lehrplan kann verwendet werden:
- Als vollständiger einführender Programmierkurs
- Als ergänzendes Material für bestehende Informatikkurse
- Für Programmier-AGs oder Nachmittagsprogramme
- Für individuelle Nachhilfe oder Heimunterricht

Alle Materialien sind eigenständig und für selbstständige Nutzung durch Lernende dokumentiert, können aber auch für Klassenzimmer-Unterricht angepasst werden.

## Zusätzliche Ressourcen

- **Erste-Schritte-Anleitung:** [docs/getting-started.md](/home/lgo/Pictures/Algorithmen/docs/getting-started.md)
- **Fehlerbehebungs-Anleitung:** [docs/troubleshooting.md](/home/lgo/Pictures/Algorithmen/docs/troubleshooting.md)
- **Algorithmen.pdf:** Referenzbuch im Ordner `assets/` enthalten
- **BlueJ-Dokumentation:** [www.bluej.org/doc/documentation.html](https://www.bluej.org/doc/documentation.html)
- **Java-Tutorials:** [Oracle Java Tutorials](https://docs.oracle.com/javase/tutorial/)

## Unterstützung und Feedback

Probleme aufgetreten? Verbesserungsvorschläge?

1. Überprüfe die **[Fehlerbehebungs-Anleitung](/home/lgo/Pictures/Algorithmen/docs/troubleshooting.md)** für häufige Probleme
2. Lies die **[Erste-Schritte-Anleitung](/home/lgo/Pictures/Algorithmen/docs/getting-started.md)** für Einrichtungshilfe
3. Überprüfe lektionsspezifische README-Dateien für lektionsbezogene Fragen

## Projektstatus

**Aktuelle Version:** 1.0 (Lektion 1 Veröffentlicht)
**Zuletzt aktualisiert:** Oktober 2025

### Abgeschlossen
- Lektion 1: Variablen und Sensordaten

### In Entwicklung
- Lektion 2: Bedingungen und Entscheidungsfindung
- Lektion 3: Schleifen und Wiederholung

### Geplant
- Zusätzliche Lektionen zu Methoden, Arrays, objektorientierter Programmierung und fortgeschrittenen Themen

## Lizenz

Dieses Bildungsprojekt wurde entwickelt, um Programmierung für Gymnasiasten weltweit zugänglich und ansprechend zu machen.

---

## Schnellzugriff

- [Mit Lektion 1 beginnen](/home/lgo/Pictures/Algorithmen/lessons/lesson-01-variables-and-sensor-data/README.md)
- [Erste-Schritte-Anleitung](/home/lgo/Pictures/Algorithmen/docs/getting-started.md)
- [Fehlerbehebung](/home/lgo/Pictures/Algorithmen/docs/troubleshooting.md)

**Bereit, deine Mars-Mission zu beginnen? Starte mit Lektion 1!**

---

*Mars Mission Programming Academy - Die nächste Generation von Programmierern durch Weltraumforschung unterrichten*
