# Lektion 1: Variablen und Sensordaten

## Schnellstart-Anleitung

Willkommen zu deiner ersten Lektion in der Mars Mission Programming Academy! In dieser Lektion lernst du, wie man Variablen verwendet, um Sensordaten eines Mars-Rovers zu speichern und zu verarbeiten.

**Geschätzte Zeit:** 1-2 Stunden

## Schnellstart-Checkliste

**Erstmalige Nutzer, befolge diese Schritte:**

- [ ] Schritt 1: BlueJ installieren (siehe Voraussetzungen unten)
- [ ] Schritt 2: Diese Lektion in BlueJ öffnen
- [ ] Schritt 3: lesson01.md lesen, um Konzepte zu verstehen
- [ ] Schritt 4: Exercise01.java bearbeiten
- [ ] Schritt 5: Exercise02.java bearbeiten
- [ ] Schritt 6: Exercise03.java bearbeiten
- [ ] Schritt 7: (Optional) Exercise04_Extension.java bearbeiten

**Stecken geblieben?** Siehe Abschnitt "Fehlerbehebungstipps für BlueJ" unten!

## Was du lernen wirst

Nach Abschluss dieser Lektion wirst du in der Lage sein:
- Variablen in Java zu deklarieren und zu initialisieren
- Grundlegende Datentypen zu verstehen und zu verwenden (`int`, `double`, `String`, `boolean`)
- Einfache arithmetische Operationen auf Sensordaten durchzuführen
- Ausgabe-Strings zu formatieren, um professionelle Sensorberichte zu erstellen
- Die Bedeutung von Datenpräzision im wissenschaftlichen Rechnen zu verstehen

## Voraussetzungen

- **BlueJ IDE** installiert (Version 5.x oder höher)
- **Keine Programmiererfahrung erforderlich** - diese Lektion ist für absolute Anfänger konzipiert
- Grundlegende Computerkenntnisse (Dateien öffnen, in Ordnern navigieren)

## Dateien in dieser Lektion

### Kerndateien
- **`MarsRoverSensors_REFERENCE_ONLY.java`** - Vollständige Referenzimplementierung, die alle Konzepte demonstriert (studiere dies, aber bearbeite es nicht!)
- **`lesson01.md`** - Ausführliche Lektionsdokumentation mit Erklärungen und Beispielen
- **`package.bluej`** - BlueJ-Projektkonfigurationsdatei

### Übungsdateien
- **`Exercise01.java`** - Übung zur grundlegenden Variablendeklaration
- **`Exercise02.java`** - Einfache Berechnungen mit Sensordaten
- **`Exercise03.java`** - Übung zur Ausgabeformatierung
- **`Exercise04_Extension.java`** - Optionale fortgeschrittene Herausforderung

### Lösungsdateien (im Ordner `/solutions/lesson-01-variables-and-sensor-data/`)
- Vollständige Lösungen für alle Übungen (zur Selbstkontrolle, nachdem du sie versucht hast)

## Übungsablauf

Bearbeite die Übungen in dieser Reihenfolge:

1. **Exercise01.java** - Grundlegende Variablendeklaration (Beginne hier!)
2. **Exercise02.java** - Einfache Berechnungen mit Sensordaten
3. **Exercise03.java** - Übung zur Ausgabeformatierung
4. **Exercise04_Extension.java** - Optionale fortgeschrittene Herausforderung (Bonus)

Jede Übungsdatei enthält:
- Klare TODO-Markierungen, die zeigen, wo Code hinzugefügt werden soll
- Kommentare, die erklären, was zu tun ist
- Erwartete Ausgabe zur Überprüfung

**Dateibenennungs-Leitfaden:**
- **ExerciseNN.java** - Deine Arbeitsdateien (bearbeite diese!)
- **[Name]_REFERENCE_ONLY.java** - Beispielcode (studiere, aber bearbeite nicht)
- **[Name]_Solution.java** - Lösungen zur Selbstkontrolle (im Ordner solutions/)

## Wie man diese Lektion verwendet

### Schritt 1: Projekt in BlueJ öffnen
1. Starte BlueJ
2. Klicke auf **Project** > **Open Project...**
3. Navigiere zu `/home/lgo/Pictures/Algorithmen/lessons/lesson-01-variables-and-sensor-data/`
4. Klicke auf **Open**

### Schritt 2: Lektionsdokumentation lesen
Öffne `lesson01.md` in einem Texteditor oder Markdown-Betrachter, um die Konzepte zu verstehen.

### Schritt 3: Referenzimplementierung studieren
1. Doppelklicke in BlueJ auf die Klasse **MarsRoverSensors_REFERENCE_ONLY**, um den Code anzuzeigen
2. Lies die Kommentare durch und verstehe jeden Abschnitt
3. Rechtsklicke auf die Klasse und wähle **void main(String[] args)**, um sie auszuführen
4. Beobachte die Ausgabe im Terminal-Fenster

### Schritt 4: Übungen bearbeiten
1. Beginne mit **Exercise01.java** und arbeite jede Übung der Reihe nach durch
2. Suche nach **TODO**-Markierungen, die anzeigen, wo du Code hinzufügen musst
3. Kompiliere und führe jede Übung aus, um deine Arbeit zu testen
4. Vergleiche deine Ausgabe mit der erwarteten Ausgabe in den Kommentaren

### Schritt 5: Lösungen überprüfen
Nachdem du jede Übung versucht hast, kannst du deine Arbeit mit den Lösungsdateien im Ordner `/solutions/lesson-01-variables-and-sensor-data/` vergleichen.

### Schritt 6: Erweiterungsaufgabe versuchen (Optional)
Wenn du die Kernübungen abgeschlossen hast und eine zusätzliche Herausforderung möchtest, probiere **Exercise04_Extension.java**. Dies ist eine offene kreative Herausforderung ohne einzelne richtige Antwort!

## Fehlerbehebungstipps für BlueJ

### Problem: Klasse erscheint nicht im Klassendiagramm
**Lösung:** Stelle sicher, dass die Datei im richtigen Verzeichnis gespeichert ist und der Dateiname genau mit dem Klassennamen übereinstimmt (Groß-/Kleinschreibung beachten).

### Problem: Fehler "Cannot find symbol"
**Lösung:** Überprüfe, dass du alle Variablen deklariert hast, bevor du sie verwendest. Variablennamen unterscheiden zwischen Groß- und Kleinschreibung.

### Problem: Fehler "Missing semicolon"
**Lösung:** Jede Anweisung in Java muss mit einem Semikolon (`;`) enden. Überprüfe die im Fehler genannte Zeile.

### Problem: Änderungen erscheinen nicht, wenn ich den Code ausführe
**Lösung:** Stelle sicher, dass du auf die Schaltfläche **Compile** klickst (oder Strg+K drückst), bevor du den Code ausführst. BlueJ führt die kompilierte Version aus, nicht deine neuesten Bearbeitungen.

### Problem: Terminal-Fenster zeigt keine Ausgabe an
**Lösung:** Suche nach einem "Terminal"-Fenster am unteren Rand von BlueJ. Wenn du es nicht siehst, gehe zu **View** > **Show Terminal**.

## Benötigst du mehr Hilfe?

- **Erste-Schritte-Anleitung:** Siehe `/docs/getting-started.md` für detaillierte BlueJ-Einrichtungsanweisungen
- **Fehlerbehebungs-Anleitung:** Siehe `/docs/troubleshooting.md` für häufige Fehler und Lösungen
- **Algorithmen.pdf Referenz:** Diese Lektion entspricht den Abschnitten 2.1-2.3 (Variablen und Datentypen)

## Was kommt als Nächstes?

Nach Abschluss dieser Lektion bist du bereit, zu **Lektion 2: Bedingungen und Entscheidungsfindung** überzugehen, wo du lernen wirst, wie deine Mars-Rover-Programme auf verschiedene Sensorbedingungen reagieren können!

---

**Mars Mission Programming Academy**
Programmieren lernen durch die Erkundung des Roten Planeten!
