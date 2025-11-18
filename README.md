# Mars Mission Programming Academy

**Programmieren lernen durch die Erkundung des Roten Planeten!**

Willkommen bei der Mars Mission Programming Academy, einem praxisorientierten Programmierkurs, der Gymnasiasten die Grundlagen der Informatik durch den spannenden Kontext der Marserkundung vermittelt.

## Über dieses Projekt

Die Mars Mission Programming Academy verwandelt abstrakte Programmierkonzepte in konkrete, bedeutungsvolle Herausforderungen. Als Studierender Ingenieur in dieser Akademie schreibst du Code, der echte Sensordaten von Mars-Rovern verarbeitet, kritische Missionsentscheidungen trifft und die Crew bei der ersten interplanetaren Expedition der Menschheit schützt.

Jede Lektion baut deine Fähigkeiten progressiv auf und erhält dabei eine fesselnde Erzählung aufrecht, die Programmierung mit realen wissenschaftlichen Anwendungen verbindet.

## Zielgruppe

Dieser Kurs ist konzipiert für:
- **Gymnasiasten** (14-18 Jahre)
- **Programmieranfänger** ohne Vorkenntnisse
- **Selbstlernende**, die praxisorientierte Herausforderungen suchen
- **MINT-Begeisterte**, die sich für Weltraumforschung und Informatik interessieren

## Technologie-Stack

- **Programmiersprache:** Java 11+
- **Entwicklungsumgebung:** BlueJ IDE 5.x+
- **Versionsverwaltung:** Git
- **Dokumentation:** Markdown

## Erste Schritte

### Voraussetzungen

Vor Beginn der Lektionen benötigst du:
1. **BlueJ IDE** auf deinem Computer installiert (Version 5.x oder höher)
2. **Java Development Kit (JDK)** Version 11 oder höher
3. **Git** zum Klonen des Repositorys (optional - du kannst es auch als ZIP herunterladen)
4. Einen **Texteditor** zum Anzeigen von Markdown-Dateien (oder lese sie auf GitHub)

### Setup-Anleitung

#### Option 1: Mit Git klonen (Empfohlen)
```bash
git clone <repository-url>
cd Algorithmen
```

#### Option 2: ZIP herunterladen
1. Klicke auf den grünen "Code"-Button auf GitHub
2. Wähle "Download ZIP"
3. Entpacke die ZIP-Datei an einem Ort auf deinem Computer
4. Notiere dir den Ordnerpfad zum Öffnen in BlueJ

### Eine Lektion in BlueJ öffnen

1. Starte BlueJ
2. Klicke auf **Project** > **Open Project...**
3. Navigiere zum Lektionsordner (z.B. `lessons/lesson-01-variables-and-sensor-data/`)
4. Klicke auf **Open**
5. Die Lektionsdateien erscheinen in BlueJs Klassendiagramm

Für detaillierte Setup-Anweisungen siehe **[Einstiegsanleitung](/home/lgo/Pictures/Algorithmen/docs/getting-started.md)**.

## Kursübersicht

### Lektion 1: Variablen und Sensordaten
**Status:** Verfügbar
**Schwierigkeit:** Anfänger
**Geschätzte Zeit:** 1-2 Stunden

Lerne die Grundlagen von Variablen und Datentypen, indem du Sensorablesungen von Mars-Rovern verarbeitest. Speichere Temperatur, atmosphärischen Druck und CO₂-Daten mit geeigneten Datentypen, führe dann Berechnungen durch und erstelle formatierte Sensorberichte.

**Was du lernst:**
- Variablendeklaration und -initialisierung
- Grundlegende Datentypen (`int`, `double`, `String`, `boolean`)
- Einfache arithmetische Operationen
- String-Verkettung und Ausgabeformatierung
- Datenpräzision in wissenschaftlichen Berechnungen

**Hier starten:** [Lektion 1 README](/home/lgo/Pictures/Algorithmen/lessons/lesson-01-variables-and-sensor-data/README.md)

### Lektion 2: Bedingungen und Entscheidungsfindung
**Status:** Bald verfügbar
**Schwierigkeit:** Anfänger-Fortgeschrittene

Bringe deine Mars-Rover-Programme dazu, intelligent auf Sensordaten zu reagieren, indem du bedingte Anweisungen verwendest.

### Lektion 3: Schleifen und Wiederholung
**Status:** Geplant
**Schwierigkeit:** Fortgeschrittene

Verarbeite mehrere Sensorablesungen über die Zeit mithilfe von Schleifen und Iteration.

### Zukünftige Lektionen
Weitere Lektionen zu Methoden, Arrays, objektorientierter Programmierung und fortgeschritteneren Themen befinden sich in Entwicklung.

## Repository-Struktur

```
Algorithmen/
├── lessons/                          # Lektionsmaterialien für Studierende
│   └── lesson-01-variables-and-sensor-data/
│       ├── README.md                 # Lektions-Schnellstartanleitung
│       ├── lesson01.md               # Vollständige Lektionsdokumentation
│       ├── MarsRoverSensors.java     # Referenzimplementierung
│       ├── package.bluej             # BlueJ-Projektdatei
│       └── exercises/                # Übungsaufgaben
│           ├── Exercise01.java
│           ├── Exercise02.java
│           ├── Exercise03.java
│           └── Exercise04_Extension.java
│
├── solutions/                        # Lösungsdateien (zur Selbstüberprüfung)
│   └── lesson-01-variables-and-sensor-data/
│       ├── MarsRoverSensors_Solution.java
│       └── exercises/
│
├── docs/                            # Unterstützende Dokumentation
│   ├── getting-started.md           # Setup- und Installationsanleitung
│   └── troubleshooting.md           # Häufige Probleme und Lösungen
│
├── assets/                          # Kursmaterialien und Ressourcen
│   └── Algorithmen.pdf              # Referenzlehrbuch
│
└── agent-os/                        # Entwicklungsspezifikationen
    └── specs/                       # Technische Spezifikationen für Lektionen
```

## Lernphilosophie

Die Mars Mission Programming Academy basiert auf diesen Kernprinzipien:

### 1. Kontextbasiertes Lernen
Jedes Programmierkonzept wird durch ein bedeutungsvolles reales Szenario eingeführt. Anstatt Variablen isoliert zu lernen, wirst du sie verwenden, um tatsächliche Probleme zu lösen, mit denen Mars-Missionsingenieure konfrontiert sind.

### 2. Progressive Schwierigkeit
Die Lektionen bauen sorgfältig aufeinander auf und führen jeweils ein neues Konzept ein. Frühe Übungen bieten starke Unterstützung, während spätere Herausforderungen zur unabhängigen Problemlösung ermutigen.

### 3. Praktisches Üben
Code nur zu lesen reicht nicht aus - du lernst durch Handeln. Jede Lektion enthält mehrere Übungen, die es dir ermöglichen, Konzepte sofort zu praktizieren.

### 4. Selbstgesteuerte Erkundung
Alle Materialien sind für das Selbststudium konzipiert. Klare Dokumentation, Beispielcode und Lösungsdateien ermöglichen es dir, in deinem eigenen Tempo zu lernen.

### 5. Wissenschaftliche Authentizität
Sensorwerte, Berechnungen und Szenarien basieren auf echten Mars-Missionsdaten. Du entwickelst eine Wertschätzung dafür, wie Programmierung tatsächliche wissenschaftliche Forschung unterstützt.

## Wie du diesen Kurs verwendest

### Für Studierende

1. **Beginne mit Lektion 1** - auch wenn du bereits etwas Programmiererfahrung hast, wird der Mars-Mission-Kontext es spannend machen
2. **Lies die Lektionsdokumentation** vor dem Einstieg in den Code
3. **Studiere die Referenzimplementierung**, um Konzepte in Aktion zu sehen
4. **Bearbeite die Übungen der Reihe nach** - sie sind darauf ausgelegt, progressiv aufzubauen
5. **Versuche die Erweiterungsaufgaben**, wenn du dich weiter herausfordern möchtest
6. **Überprüfe Lösungen erst nach dem Versuch der Übungen** - das Ringen gehört zum Lernen!
7. **Beantworte Reflexionsfragen**, um dein konzeptuelles Verständnis zu testen

### Für Lehrkräfte

Dieser Kurs kann verwendet werden:
- Als vollständiger einführender Programmierkurs
- Als Ergänzungsmaterial für bestehende Informatikkurse
- Für Programmier-AGs oder Nachmittagsprogramme
- Für individuellen Unterricht oder Heimunterricht

Alle Materialien sind eigenständig und für die unabhängige Nutzung durch Studierende dokumentiert, können aber auch für den Klassenunterricht angepasst werden.

## Zusätzliche Ressourcen

- **Einstiegsanleitung:** [docs/getting-started.md](/home/lgo/Pictures/Algorithmen/docs/getting-started.md)
- **Fehlerbehebungsanleitung:** [docs/troubleshooting.md](/home/lgo/Pictures/Algorithmen/docs/troubleshooting.md)
- **Algorithmen.pdf:** Referenzlehrbuch im `assets/`-Ordner enthalten
- **BlueJ-Dokumentation:** [www.bluej.org/doc/documentation.html](https://www.bluej.org/doc/documentation.html)
- **Java-Tutorials:** [Oracle Java Tutorials](https://docs.oracle.com/javase/tutorial/)

## Support und Feedback

Probleme aufgetreten? Verbesserungsvorschläge?

1. Überprüfe die **[Fehlerbehebungsanleitung](/home/lgo/Pictures/Algorithmen/docs/troubleshooting.md)** für häufige Probleme
2. Lies die **[Einstiegsanleitung](/home/lgo/Pictures/Algorithmen/docs/getting-started.md)** für Setup-Hilfe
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
- Weitere Lektionen zu Methoden, Arrays, objektorientierter Programmierung und fortgeschrittenen Themen

## Lizenz

Dieses Bildungsprojekt ist darauf ausgelegt, Programmierung für Gymnasiasten weltweit zugänglich und ansprechend zu machen.

---

## Schnelllinks

- [Mit Lektion 1 beginnen](/home/lgo/Pictures/Algorithmen/lessons/lesson-01-variables-and-sensor-data/README.md)
- [Einstiegsanleitung](/home/lgo/Pictures/Algorithmen/docs/getting-started.md)
- [Fehlerbehebung](/home/lgo/Pictures/Algorithmen/docs/troubleshooting.md)

**Bereit, deine Mars-Mission zu beginnen? Starte mit Lektion 1!**

---

*Mars Mission Programming Academy - Die nächste Generation von Programmierern durch Weltraumforschung lehren*
