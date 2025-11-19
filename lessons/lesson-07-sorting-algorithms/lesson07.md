# Lektion 7: Sortieralgorithmen - Umfassendes Tutorial

================================================================================
     MARS-MISSIONS-PROGRAMMIERAKADEMIE - LEKTION 07: SORTIERALGORITHMEN
                         AUFGABENPRIORISIERUNG & DATENORGANISATION
================================================================================
        [o==o]              SOL 254-305 (52 SOLS)
                      Prioritätsverwaltung | Effiziente Sortierung
================================================================================

## Missionsauftrag: Priorisierung von Missionsaufgaben

**Missionskontext:**

Willkommen auf Sol 254 deiner Reise durch die Mars-Missions-Programmierakademie. Du hast bereits Variablen, Bedingungen, Schleifen, Arrays, Methoden und Suchalgorithmen gemeistert. Jetzt stellst du dich einer kritischen operativen Herausforderung: **unsortierte Missionsdaten organisieren**.

Dein Mars-Habitat generiert täglich tausende Datenpunkte:
- Aufgabenproritäten, die nach Dringlichkeit geordnet werden müssen
- Versorgungsbestände, die zur schnellen Suche nach ID organisiert werden müssen
- Sensormessungen, die vor der binären Suche sortiert werden müssen
- Missionszeitplainereignisse, die chronologisch geordnet werden müssen

**Die Herausforderung:**

Unsortierte Daten sind Chaos. Die Missionsleitzentrale kann die dringendste Aufgabe nicht effizient finden. Wartungsteams verschwenden Zeit beim Durchsuchen von unorganisierten Behältern. Die Sensoranalyse schlägt fehl, wenn Daten nicht für die binäre Suche vorbereitet sind.

**Deine Mission:**

Lerne drei grundlegende Sortieralgorithmen, um Ordnung ins Chaos zu bringen:
1. **Blasensortieren**: Beherrsche die Mechanik des paarweisen Vergleichs und Austauschs
2. **Auswahlsortieren**: Verstehe, wie man Minima findet und sortierte Grenzen aufbaut
3. **Einfügesortieren**: Lerne inkrementelle Sortierung mit Elementverschiebung

Nach Sol 305 hast du vollständige Kontrolle über die Datenorganisation, was effiziente Operationen ermöglicht und Datensätze für die schnellen binären Suchtechniken vorbereitet, die du in Lektion 6 gemeistert hast.

---

## Inhaltsverzeichnis

1. [Kernkonzepte](#kernkonzepte)
2. [Was ist Sortieren?](#was-ist-sortieren)
3. [Sortieren in-place vs. Kopie-basiertes Sortieren](#sortieren-in-place-vs-kopie-basiertes-sortieren)
4. [Übersicht vergleichsbasiertes Sortieren](#übersicht-vergleichsbasiertes-sortieren)
5. [Blasensortieren](#blasensortieren)
6. [Auswahlsortieren](#auswahlsortieren)
7. [Einfügesortieren](#einfügesortieren)
8. [Diskussion zur konzeptionellen Komplexität](#diskussion-zur-konzeptionellen-komplexität)
9. [Algorithmusvergleich](#algorithmusvergleich)
10. [Integration mit Suche](#integration-mit-suche)
11. [Häufige Fehler](#häufige-fehler)
12. [Hilfsmethoden](#hilfsmethoden)
13. [Sortieren in-place Ansatz](#sortieren-in-place-ansatz)
14. [Schritt-für-Schritt-Algorithmus-Traces](#schritt-für-schritt-algorithmus-traces)
15. [Vorausblicke](#vorausblicke)
16. [Teststrategie](#teststrategie)
17. [Glossar](#glossar)
18. [Integration mit vorherigen Lektionen](#integration-mit-vorherigen-lektionen)
19. [Mars-Missionsszenarien](#mars-missionsszenarien)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Kernkonzepte

### Was ist Sortieren?

<!-- PLACEHOLDER: Detailed explanation of sorting concept -->
- Definition: Anordnung von Daten in einer bestimmten Reihenfolge (aufsteigend oder absteigend)
- Zweck: Effiziente Suche ermöglichen, Datenlesbarkeit verbessern, nach Priorität organisieren
- Beispiele aus der Praxis: Alphabetische Listen, chronologische Zeitrahmen, Prioritätswarteschlangen
- Missionskontext: Aufgaben, Bestand, Sensordaten, Zeitpläne organisieren

**Wichtige Punkte:**
- Sortierung transformiert unsortierte Daten in geordnete Daten
- Es existieren mehrere Algorithmen mit unterschiedlichen Vor- und Nachteilen
- Die Auswahl hängt von Datencharakteristiken und Anforderungen ab
- Sortierte Daten ermöglichen binäre Suche (Verbindung zu Lektion 6)


[ASCII-Diagrammbeschreibung: Sortierungstransformation vor und nach mit unsortiertem Array, das zu geordnetem Array wird.]

Vor dem Sortieren (Chaotisch):
  [ 64 | 34 | 25 | 12 | 22 | 90 ]
   Aufgabenprioritäten wie entdeckt protokolliert - keine Ordnung

                    |
                    | SORTIEREN
                    v

Nach dem Sortieren (Organisiert):
  [ 12 | 22 | 25 | 34 | 64 | 90 ]
   Prioritäten geordnet - am dringendsten bis am wenigsten dringend

**Beschriftung:** Sortieren bringt Ordnung in Daten und ermöglicht effiziente Missionsoperationen.

---

### Sortieren in-place vs. Kopie-basiertes Sortieren

<!-- PLACEHOLDER: Explanation of in-place modification vs copying -->

**Sortieren in-place (in dieser Lektion verwendet):**
- Ändert das ursprüngliche Array direkt
- Kein zusätzliches Array erzeugt
- Speichereffizient
- Ursprüngliche Daten gehen verloren (werden umgeordnet)
- Methodensignatur: `public void sortMethod(int[] array)`

**Kopie-basiertes Sortieren (nicht in dieser Lektion verwendet):**
- Erzeugt ein neues sortiertes Array
- Erhält das ursprüngliche Array unverändert
- Verwendet mehr Speicher
- Methodensignatur: `public int[] sortMethod(int[] array)`

**Pädagogischer Hinweis:**
Echte Systeme kopieren Arrays manchmal, um die ursprünglichen Daten zu bewahren. Zu Lernzwecken konzentrieren wir uns auf das Sortieren in-place, um die grundlegenden Algorithmen zu verstehen. In Produktionscode könnten Sie `Arrays.copyOf()` verwenden, um eine Kopie vor dem Sortieren zu erstellen, falls Sie das Original behalten möchten.

---

### Übersicht vergleichsbasiertes Sortieren

<!-- PLACEHOLDER: Overview of comparison-based algorithms -->

**Was ist vergleichsbasiertes Sortieren?**
- Algorithmen, die Elemente durch gegenseitige Vergleiche ordnen
- Verwenden Vergleichsoperatoren: `>`, `<`, `>=`, `<=`, `==`
- Alle drei Algorithmen in dieser Lektion sind vergleichsbasiert
- Funktioniert mit jedem Datentyp, der Vergleiche unterstützt

**Allgemeines Muster:**
1. Vergleiche zwei Elemente
2. Bestimme, ob sie in der richtigen Reihenfolge sind
3. Führe eine Aktion durch (tauschen, verschieben oder zum nächsten Vergleich gehen)
4. Wiederhole, bis das gesamte Array sortiert ist

**Drei Algorithmen, drei Ansätze:**
- **Blasensortieren**: Vergleiche benachbarte Paare, tausche wenn falsch geordnet
- **Auswahlsortieren**: Finde Minimum, platziere an richtiger Position
- **Einfügesortieren**: Füge jedes Element in sortierten Bereich ein

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Blasensortieren

### Algorithmuserklärung

**Kernmechanismus:** Paarweise Vergleich und Tausch

**So funktioniert es:**
1. Vergleiche benachbarte Elemente (array[j] und array[j+1])
2. Wenn sie falsch geordnet sind, tausche sie
3. Wiederhole für alle benachbarten Paare
4. Nach einem vollständigen Durchgang wird das größte Element zum "Blase" zum Ende
5. Wiederhole Durchgänge, bis Array sortiert ist

**Warum „Blase"?**
Größere Werte "sprudeln" mit jedem Durchgang allmählich zum Ende des Arrays auf, wie Blasen, die im Wasser aufsteigen.

**Visuelles Konzept:**
```
Durchgang 1: [42, 89, 61, 105, 73, 58]
              ↓   ↓
             Vergleiche jedes benachbarte Paar, tausche wenn falsch geordnet
             Ergebnis: Größtes (105) sprudelt zum Ende

Durchgang 2: [42, 61, 73, 58, 89, 105]
             Weiterführen bis vollständig sortiert
```


[ASCII-Diagrammbeschreibung: Blasensortieren Schritt-für-Schritt mit einem vollständigen Durchgang mit benachbarten Elementvergleichen und Tauschvorgängen, größtes Element sprudelt zum Ende.]

Anfangsarray:    [ 64 | 34 | 25 | 12 | 22 ]

Durchgang 1 - Schritt 1:  [ 64 | 34 | 25 | 12 | 22 ]
                    ^^   ^^
Vergleiche 64 > 34, TAUSCH

Durchgang 1 - Schritt 2:  [ 34 | 64 | 25 | 12 | 22 ]
                         ^^   ^^
Vergleiche 64 > 25, TAUSCH

Durchgang 1 - Schritt 3:  [ 34 | 25 | 64 | 12 | 22 ]
                              ^^   ^^
Vergleiche 64 > 12, TAUSCH

Durchgang 1 - Schritt 4:  [ 34 | 25 | 12 | 64 | 22 ]
                                   ^^   ^^
Vergleiche 64 > 22, TAUSCH

Durchgang 1 - Schritt 5:  [ 34 | 25 | 12 | 22 | 64 ]
                                        ^^
Ergebnis: Das größte Element (64) ist zum Ende "gesprudelt"!

**Beschriftung:** Jeder Durchgang sprudelt das größte unsortierte Element durch benachbarte Vergleiche zu seiner endgültigen Position.

### Schritt-für-Schritt-Trace

<!-- PLACEHOLDER: Complete Bubble Sort trace with intermediate states -->

**Anfangsarray:** `[42, 89, 61, 105, 73, 58]`

**Durchgang 1:**
- Vergleiche 42 und 89: Richtig geordnet, kein Tausch → `[42, 89, 61, 105, 73, 58]`
- Vergleiche 89 und 61: Falsch geordnet, Tausch → `[42, 61, 89, 105, 73, 58]`
- Vergleiche 89 und 105: Richtig geordnet, kein Tausch → `[42, 61, 89, 105, 73, 58]`
- Vergleiche 105 und 73: Falsch geordnet, Tausch → `[42, 61, 89, 73, 105, 58]`
- Vergleiche 105 und 58: Falsch geordnet, Tausch → `[42, 61, 89, 73, 58, 105]`
- **Ergebnis nach Durchgang 1:** `[42, 61, 89, 73, 58, 105]` - Größtes Element (105) an Position

**Durchgang 2:**
- Ähnlicher Prozess, zweitgrößtes (89) sprudelt an Position
- **Ergebnis nach Durchgang 2:** `[42, 61, 73, 58, 89, 105]`

**Weiterführen bis sortiert...**

**Finales sortiertes Array:** `[42, 58, 61, 73, 89, 105]`

### Codebeispiel

<!-- PLACEHOLDER: Bubble Sort code with WHY-focused comments -->

```java
public void bubbleSort(int[] array) {
    // Äußere Schleife: Anzahl der Durchgänge durch Array
    // WARUM: Jeder Durchgang sprudelt ein Element an seine richtige Position
    for (int i = 0; i < array.length - 1; i++) {

        // Innere Schleife: Paarweise Vergleiche für diesen Durchgang
        // WARUM: Wir vergleichen benachbarte Elemente und tauschen falls falsch geordnet
        // Hinweis: length - i - 1 weil die letzten i Elemente bereits sortiert sind
        for (int j = 0; j < array.length - i - 1; j++) {

            // Vergleiche benachbarte Elemente
            // WARUM: Aufsteigende Reihenfolge bedeutet links sollte ≤ rechts sein
            if (array[j] > array[j + 1]) {
                // Elemente falsch geordnet, tausche sie
                swap(array, j, j + 1);
            }
        }
    }
}
```

### Konzeptionelle Komplexität

**Intuitive Verständnis:**
„Blasensortieren prüft jedes Paar immer wieder, daher ist es langsam für große Listen."

**Warum quadratisches Wachstum?**
- Äußere Schleife läuft n-1 mal (Anzahl der Durchgänge)
- Innere Schleife führt bis zu n-1 Vergleiche pro Durchgang durch
- Gesamte Vergleiche: ungefähr n × n = n² (quadratisch)

**Praktische Auswirkungen:**
- Kleine Arrays (< 50 Elemente): Leistung ist ausreichend
- Große Arrays (1000+ Elemente): Wird merklich langsam
- Verdopplung der Datengröße vervierfacht ungefähr die Arbeit

### Wann man Blasensortieren verwendet

**Geeignet für:**
- Unterricht der Tausch-Mechanik (pädagogischer Wert)
- Sehr kleine Datensätze, wo Einfachheit zählt
- Fast sortierte Daten mit Optimierung (frühzeitige Beendigung)

**Nicht geeignet für:**
- Große Datensätze (zu langsam)
- Produktionssysteme (bessere Algorithmen verfügbar)
- Leistungskritische Anwendungen

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Auswahlsortieren

### Algorithmuserklärung

**Kernmechanismus:** Finden des Minimumelements und Platzierung an Position

**So funktioniert es:**
1. Teile Array in sortierte und unsortierte Portionen (anfangs ist sortierte Portion leer)
2. Finde Minimumelement in unsortierter Portion
3. Tausche Minimum mit erstem Element der unsortierten Portion
4. Vergrößere sortierte Portion um eins, verkleinere unsortierte Portion um eins
5. Wiederhole bis gesamtes Array sortiert ist

**Warum „Auswahl"?**
Du wählst wiederholt das Minimumelement aus der unsortierten Portion aus und platzierst es an der Grenze.

**Visuelles Konzept:**
```
Anfangs: [305, 102, 458, 201, 389, 156]
          ↑                            (sortierte Grenze)

Durchgang 1: Finde min (102), tausche mit erstem
             [102 | 305, 458, 201, 389, 156]
                  ↑                         (Grenze verschoben)

Durchgang 2: Finde min in unsortierten (156), tausche
             [102, 156 | 458, 201, 389, 305]
                       ↑                    (Grenze verschoben)

Weiterführen bis sortiert...
```


[ASCII-Diagrammbeschreibung: Auswahlsortieren-Visualisierung zeigt das Finden des Minimums in unsortierten Portion und das Vergrößern sortierter Grenze durch mehrere Durchgänge.]

Anfangsarray:    [ 305 | 102 | 458 | 201 | 389 | 156 ]
                    ^       ^
                    |       |
Sortiert: [ ]      Finde Minimum (102)
Unsortiert: Alle Elemente

Durchgang 1 fertig:  [ 102 | 305 | 458 | 201 | 389 | 156 ]
                    ^^^^
Sortiert: [102]    Minimum an den Anfang getauscht
Unsortiert: Rest

Durchgang 2 - Suchen:  [ 102 | 305 | 458 | 201 | 389 | 156 ]
                           ^                       ^^^^
                           |         Minimum ist 156 -->
Sortiert: [102]    Durchsuche unsortierten Bereich
Unsortiert: [305, 458, 201, 389, 156]

Durchgang 2 fertig:  [ 102 | 156 | 458 | 201 | 389 | 305 ]
                    ^^^^^^^^^^
Sortiert: [102, 156]     Minimum zur Grenze getauscht
Unsortiert: Rest

Durchgang 3 fertig:  [ 102 | 156 | 201 | 458 | 389 | 305 ]
                    ^^^^^^^^^^^^^^^^^^^^
Sortierter Bereich wächst    Unsortierter schrumpft

**Beschriftung:** Auswahlsortieren baut einen sortierten Bereich auf, indem wiederholt das Minimum aus der unsortierten Portion ausgewählt wird.

### Schritt-für-Schritt-Trace

<!-- PLACEHOLDER: Complete Selection Sort trace showing sorted boundary growth -->

**Anfangsarray:** `[305, 102, 458, 201, 389, 156]`

**Durchgang 1:**
- Sortierte Portion: `[]` (leer)
- Unsortierte Portion: `[305, 102, 458, 201, 389, 156]`
- Finde Minimum: 102 bei Index 1
- Tausche mit erstem unsortierten (Index 0)
- **Ergebnis:** `[102, 305, 458, 201, 389, 156]` (sortiert: 1 Element)

**Durchgang 2:**
- Sortierte Portion: `[102]`
- Unsortierte Portion: `[305, 458, 201, 389, 156]`
- Finde Minimum: 156 bei Index 5
- Tausche mit erstem unsortierten (Index 1)
- **Ergebnis:** `[102, 156, 458, 201, 389, 305]` (sortiert: 2 Elemente)

**Weiterführen bis sortiert...**

**Finales sortiertes Array:** `[102, 156, 201, 305, 389, 458]`

### Codebeispiel

<!-- PLACEHOLDER: Selection Sort code with WHY-focused comments -->

```java
public void selectionSort(int[] array) {
    // Äußere Schleife: Etabliere sortierte Grenze
    // WARUM: Jede Iteration vergrößert die sortierte Portion um ein Element
    for (int i = 0; i < array.length - 1; i++) {

        // Nimm an, dass das erste unsortierte Element das Minimum ist
        int minIndex = i;

        // Innere Schleife: Finde tatsächliches Minimum in unsortierter Portion
        // WARUM: Wir müssen das kleinste Element finden, um es an der Grenze zu platzieren
        for (int j = i + 1; j < array.length; j++) {
            if (array[j] < array[minIndex]) {
                minIndex = j;  // Neues Minimum gefunden
            }
        }

        // Tausche Minimum mit erstem unsortierten Element
        // WARUM: Dies vergrößert die sortierte Portion und bewahrt die Reihenfolge
        if (minIndex != i) {  // Tausche nur wenn nötig
            swap(array, i, minIndex);
        }
    }
}
```

### Konzeptionelle Komplexität

**Intuitive Verständnis:**
„Auswahlsortieren durchsucht in jedem Durchgang die gesamte unsortierte Portion, um das Minimum zu finden."

**Warum quadratisches Wachstum?**
- Äußere Schleife läuft n-1 mal (wächst sortierte Grenze)
- Innere Schleife durchsucht unsortierte Portion (n, n-1, n-2, ... Vergleiche)
- Gesamte Vergleiche: ungefähr n × n = n² (quadratisch)

**Praktische Auswirkungen:**
- Weniger Tauschvorgänge als Blasensortieren (einer pro Durchgang)
- Gleiche Anzahl von Vergleichen (immer noch quadratisch)
- Nützlich wenn Tauschvorgänge teuer sind

### Wann man Auswahlsortieren verwendet

**Geeignet für:**
- Minimierung der Anzahl von Tauschvorgängen (einer pro Durchgang)
- Kleine Datensätze
- Szenarien, wo Schreibvorgänge teuer sind (Tausch kostet mehr als Vergleich)

**Nicht geeignet für:**
- Große Datensätze (quadratisches Wachstum)
- Szenarien, wo Vergleich teuer ist
- Fast sortierte Daten (profitiert nicht wie Einfügesortieren)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Einfügesortieren

### Algorithmuserklärung

**Kernmechanismus:** Inkrementelle Sortierung durch Einfügen von Elementen in sortierten Bereich

**So funktioniert es:**
1. Starte mit erstem Element als „sortierter Bereich" (trivial sortiert)
2. Nimm nächstes Element aus unsortiertem Bereich
3. Verschiebe Elemente im sortierten Bereich nach rechts, um Platz zu schaffen
4. Füge Element an richtige Position ein
5. Wiederhole, bis alle Elemente eingefügt sind

**Warum „Einfügen"?**
Du fügst wiederholt jedes Element an seiner richtigen Position innerhalb des bereits sortierten Bereichs ein.

**Visuelles Konzept:**
```
Anfangs: [42,5, 38,1, 45,2, 39,8, 43,6, 40,2]
          ↑
          Sortierter Bereich (1 Element)

Füge 38,1 ein: Verschiebe 42,5 nach rechts, füge 38,1 ein
               [38,1, 42,5 | 45,2, 39,8, 43,6, 40,2]
                           ↑
                           Sortierter Bereich (2 Elemente)

Füge 45,2 ein: Bereits an Position (keine Verschiebung nötig)
               [38,1, 42,5, 45,2 | 39,8, 43,6, 40,2]
                                  ↑
                                  Sortierter Bereich (3 Elemente)

Weiterführen bis alle eingefügt...
```


[ASCII-Diagrammbeschreibung: Einfügesortier-Prozess zeigt Element wird in sortierten Bereich eingefügt mit Elementen, die verschieben, um Platz zu schaffen.]

Anfangsarray:    [ 42 | 38 | 45 | 39 | 43 ]
                    ^^
Sortiert: [42]    Start: Erstes Element ist sortiert
Unsortiert: Rest

Füge 38 ein:      [ 42 | 38 | 45 | 39 | 43 ]
                    ^^   ^^
                    |     |
                    Nimm 38 aus unsortiertem Bereich

Verschiebung:     [ 42 | 42 | 45 | 39 | 43 ]
                    ^^   ^^
                    |    Verschiebe 42 nach rechts
                    |
Füge 38 hier ein -> [ 38 | 42 | 45 | 39 | 43 ]
                    ^^^^^^^^^^
Sortiert: [38, 42]   38 an richtige Position eingefügt

Füge 45 ein:      [ 38 | 42 | 45 | 39 | 43 ]
                    ^^^^^^^^^^   ^^
                    Bereits sortiert - 45 > 42, keine Verschiebung nötig
Sortiert: [38, 42, 45]

Füge 39 ein:      [ 38 | 42 | 45 | 39 | 43 ]
                    ^^^^^^^^^^   ^^
Verschiebe 45 und 42 nach rechts, füge 39 ein
Ergebnis:         [ 38 | 39 | 42 | 45 | 43 ]
                    ^^^^^^^^^^^^^^
Sortiert: [38, 39, 42, 45]

**Beschriftung:** Einfügesortieren vergrößert den sortierten Bereich, indem jedes Element an seiner richtigen Position eingefügt wird, andere verschieben, um Platz zu schaffen.

### Schritt-für-Schritt-Trace

<!-- PLACEHOLDER: Complete Insertion Sort trace showing insertions -->

**Anfangsarray:** `[42,5, 38,1, 45,2, 39,8, 43,6, 40,2]`

**Start:**
- Sortierte Portion: `[42,5]` (erstes Element, trivial sortiert)
- Unsortierte Portion: `[38,1, 45,2, 39,8, 43,6, 40,2]`

**Füge 38,1 ein:**
- Vergleiche mit 42,5: 38,1 < 42,5, also verschiebe 42,5 nach rechts
- Füge 38,1 am Anfang ein
- **Ergebnis:** `[38,1, 42,5, 45,2, 39,8, 43,6, 40,2]`

**Füge 45,2 ein:**
- Vergleiche mit 42,5: 45,2 > 42,5, bereits an Position
- Keine Verschiebungen nötig
- **Ergebnis:** `[38,1, 42,5, 45,2, 39,8, 43,6, 40,2]`

**Füge 39,8 ein:**
- Vergleiche mit 45,2: 39,8 < 45,2, verschiebe 45,2 nach rechts
- Vergleiche mit 42,5: 39,8 < 42,5, verschiebe 42,5 nach rechts
- Vergleiche mit 38,1: 39,8 > 38,1, füge nach 38,1 ein
- **Ergebnis:** `[38,1, 39,8, 42,5, 45,2, 43,6, 40,2]`

**Weiterführen bis alle eingefügt...**

**Finales sortiertes Array:** `[38,1, 39,8, 40,2, 42,5, 43,6, 45,2]`

### Codebeispiel

<!-- PLACEHOLDER: Insertion Sort code with WHY-focused comments -->

```java
public void insertionSort(int[] array) {
    // Äußere Schleife: Nimm jedes Element aus unsortierter Portion
    // WARUM: Wir bauen sortierte Portion inkrementell auf, ein Element auf einmal
    for (int i = 1; i < array.length; i++) {

        // Speichere aktuelles Element zum Einfügen
        int currentValue = array[i];
        int j = i - 1;

        // Innere Schleife: Verschiebe Elemente nach rechts, um Platz zu schaffen
        // WARUM: Wir müssen größere Elemente nach rechts verschieben, bis wir richtige Position finden
        while (j >= 0 && array[j] > currentValue) {
            array[j + 1] = array[j];  // Verschiebe nach rechts
            j--;
        }

        // Füge aktuellen Wert an richtige Position ein
        // WARUM: j+1 ist der Platz, den wir gerade freigegeben haben
        array[j + 1] = currentValue;
    }
}
```

### Effizienz bei teilweise sortierten Daten

**Wichtige Erkenntnis:**
Die innere Schleife des Einfügesortierens läuft nur so lange, wie Verschiebungen nötig sind. Bei fast sortierten Daten befinden sich die meisten Elemente bereits in der Nähe ihrer Position, sodass die innere Schleife schnell beendet wird.

**Beispiel:**
- Fast sortiert: `[10, 20, 25, 30, 22, 40]` → Nur 22 muss verschoben werden
- Rückwärts sortiert: `[40, 30, 20, 10]` → Jedes Element braucht maximale Verschiebung

**Wann zu verwenden:**
- Daten sind bereits teilweise sortiert
- Online-Sortierung (Daten kommen ein Element nach dem anderen an)
- Kleine Datensätze, wo Einfachheit und Anpassungsfähigkeit zählen

### Konzeptionelle Komplexität

**Intuitive Verständnis:**
„Einfügesortieren verschiebt Elemente, bis die richtige Position für jedes Einfügen gefunden wird."

**Warum quadratisches Wachstum?**
- Äußere Schleife läuft n-1 mal (fügt jedes Element ein)
- Innere Schleife verschiebt bis zu i Elemente pro Einfügung
- Schlechtester Fall: ungefähr n × n = n² (quadratisch)
- Bester Fall (bereits sortiert): Nur n Vergleiche (keine Verschiebungen)

**Praktische Auswirkungen:**
- Anpassungsfähig: Leistung verbessert sich bei fast sortierten Daten
- Das beste der drei für teilweise sortierte Daten
- Immer noch quadratisch im schlimmsten Fall

### Wann man Einfügesortieren verwendet

**Geeignet für:**
- Fast sortierte Daten (anpassungsfähige Leistung)
- Kleine Datensätze
- Online-Sortierung (Elemente kommen nacheinander an)
- Stabile Sortieranforderung (bewahrt die Reihenfolge gleicher Elemente)

**Nicht geeignet für:**
- Rückwärts sortierte Daten (schlimmster Fall)
- Große komplett unsortierte Datensätze
- Wenn konsistente Leistung unabhängig von Eingabereihenfolge nötig ist

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Diskussion zur konzeptionellen Komplexität

<!-- PLACEHOLDER: Intuitive explanation of quadratic growth -->

### Warum führen verschachtelte Schleifen zu quadratischem Wachstum?

**Visuelles Verständnis:**

Stelle dir Sortierung als Überprüfung von Kombinationen vor:
- Mit 4 Elementen könnten Sie bis zu 4 × 4 = 16 Kombinationen prüfen
- Mit 8 Elementen könnten Sie bis zu 8 × 8 = 64 Kombinationen prüfen
- Verdopplung der Elemente vervierfacht ungefähr die Arbeit

**Verschachtelte Schleifenstruktur:**
```java
for (int i = 0; i < n; i++) {           // Läuft n mal
    for (int j = 0; j < n; j++) {       // Läuft n mal pro äußerer Schleife
        // Irgendwelche Operationen
    }
}
// Gesamtoperationen: n × n = n² (quadratisch)
```

### Einführung von „Quadratisch" als Vokabular

**Ungezwungene Einführung:**

Wir nennen dies „quadratisches Wachstum", weil die Arbeit ungefähr wie das Quadrat der Eingabegröße wächst. Wenn Sie doppelt so viele Daten haben, erledigen Sie etwa vier Mal so viel Arbeit (2² = 4). Dreimal so viele Daten bedeuten etwa neun Mal so viel Arbeit (3² = 9).

**Keine formale Mathematik:**
- Wir führen keine mathematischen Beweise oder formale Big-O-Notation durch
- Der Fokus liegt auf intuitivem Verständnis: „Warum sind verschachtelte Schleifen langsam?"
- Das Wort „quadratisch" ist einfach Vokabular, um das Muster zu beschreiben

**Praktische Auswirkungen:**

| Arraygröße | Ungefähre Vergleiche |
|------------|------------------------|
| 10 Elemente | ~100 Vergleiche |
| 100 Elemente | ~10.000 Vergleiche |
| 1.000 Elemente | ~1.000.000 Vergleiche |

Beachte, wie die Arbeit explodiert, wenn Daten wachsen!

### Kleine vs. große Datensätze

**Kleine Arrays (< 50 Elemente):**
- Leistungsunterschiede zwischen Algorithmen sind vernachlässigbar
- Einfachheit und Code-Klarheit zählen mehr
- Jeder der drei Algorithmen funktioniert gut

**Große Arrays (1000+ Elemente):**
- Quadratische Algorithmen werden merklich langsam
- Effizientere Algorithmen nötig (Merge Sort, Quick Sort in Lektion 8)
- Der „richtige" Algorithmus zählt für die Leistung

### Vorschau: Effizientere Algorithmen

**Blick auf Lektion 8 voraus:**

Die Sortieralgorithmen in dieser Lektion sind quadratisch, weil sie verschachtelte Schleifen verwenden. Fortgeschrittenere Algorithmen wie Merge Sort und Quick Sort verwenden **Teile-und-Herrsche**-Strategien mit Rekursion, um bessere Leistung zu erreichen (konzeptionell näher bei „n log n" als bei „n²").

**Warum zuerst quadratische Sortierer lernen?**
- Aufbau von Intuition für Tausch, Vergleich und Verschiebung
- Verstehe das Problem, bevor du Optimierung lernst
- Einfacher zu verfolgen und zu verstehen
- Grundlage für das Verständnis, warum fortgeschrittene Algorithmen wichtig sind

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Algorithmusvergleich

<!-- PLACEHOLDER: Side-by-side comparison of all three algorithms -->


[ASCII-Diagrammbeschreibung: Vergleichstabelle zeigt Charakteristiken von Blasensortieren, Auswahlsortieren und Einfügesortieren einschließlich Zeitkomplexität, Stabilität und beste Anwendungsfälle.]

+==============================================================================+
|                   SORTIERALGORITHMEN VERGLEICHSTABELLE                       |
+==============================================================================+
| Charakteristik     | Blasensort.    | Auswahlsort.   | Einfügesort.      |
+------------------------------------------------------------------------------+
| Kernmechanismus    | Paarweise      | Finde Minimum  | Füge in           |
|                    | Tausch benach. | platziere vorne| sortierten       |
+------------------------------------------------------------------------------+
| Vergleiche         | ~n²            | ~n²            | ~n² (best: n)     |
+------------------------------------------------------------------------------+
| Tausch/Verschieb.  | Viele (bis n²) | Wenig (n-1 T.) | Viele (bis n²)    |
+------------------------------------------------------------------------------+
| Bester Fall        | Quadratisch    | Quadratisch    | Linear (sortiert) |
+------------------------------------------------------------------------------+
| Schlechtester Fall | Quadratisch    | Quadratisch    | Quadratisch       |
+------------------------------------------------------------------------------+
| Teilweise Sortiert | Kein Vorteil   | Kein Vorteil   | BEDEUTENDER       |
| Datenvorteil       |                |                | VORTEIL           |
+------------------------------------------------------------------------------+
| Speichernutzung    | In-place (O(1))| In-place (O(1))| In-place (O(1))   |
+------------------------------------------------------------------------------+
| Stabil?            | Ja*            | Nein           | Ja                |
|                    | (*wenn sorgf.) |                |                   |
+------------------------------------------------------------------------------+
| Wann verwenden     | Nur Unterr.    | Min. Tausch    | Fast-sortierte    |
|                    |                |                | Daten             |
+------------------------------------------------------------------------------+
| Große Datensätze   | NICHT empf.    | NICHT empf.    | NICHT empf.       |
| (1000+ Elemente)   |                |                |                   |
+==============================================================================+

**STABILITÄTSERKLÄRUNG:**
Stabil = bewahrt relative Reihenfolge gleicher Elemente
Beispiel: [(5, "A"), (3, "B"), (5, "C")] bleibt [(3, "B"), (5, "A"), (5, "C")]
         Beachte: "A" vor "C" (beide haben Wert 5)

**Beschriftung:** Wähle deinen Algorithmus basierend auf Datencharakteristiken und Leistungsanforderungen.

### Details zu Charakteristiken

**Anzahl der Vergleiche:**
- Alle drei Algorithmen vergleichen ungefähr n² Elementpaare im schlimmsten Fall
- Einfügesortieren passt sich an: nur n Vergleiche wenn Daten bereits sortiert

**Anzahl der Tauschvorgänge:**
- Blasensortieren: Viele Tauschvorgänge (jedes falsch geordnete Paar)
- Auswahlsortieren: Minimale Tauschvorgänge (einer pro Durchgang, genau n-1 total)
- Einfügesortieren: Viele Verschiebungen (ähnlich Tausch, aber anders implementiert)

**Bester/schlechtester Fall Verhalten:**
- **Blasensortieren**: Immer ungefähr quadratisch (kann mit Flagge optimiert werden)
- **Auswahlsortieren**: Durchsucht immer gesamte unsortierte Portion (kein bester Fall)
- **Einfügesortieren**: Bester Fall ist linear (bereits sortiert), schlimmster ist quadratisch (rückwärts sortiert)

### Wann wählt man jeden Algorithmus

**Wähle Blasensortieren wenn:**
- Du Anfängern die Tausch-Mechanik unterrichtest
- Code-Einfachheit paramount (sehr kleine Datensätze)
- Niemals in Produktion (bessere Alternativen existieren immer)

**Wähle Auswahlsortieren wenn:**
- Tauschvorgänge sind teuer (Schreiben kostet mehr als Lesen)
- Du eine vorhersagbare Anzahl von Tauschvorgängen willst (genau n-1)
- Datensatz ist klein und Konsistenz zählt mehr als Geschwindigkeit

**Wähle Einfügesortieren wenn:**
- Daten sind teilweise sortiert oder fast sortiert
- Online-Sortierung (Elemente kommen nacheinander an)
- Kleine Datensätze wo Anpassungsfähigkeit hilfreich ist
- Stabile Sortierung ist erforderlich

**Wähle keine dieser (verwende Lektion 8 Algorithmen) wenn:**
- Datensatz ist groß (1000+ Elemente)
- Leistung ist kritisch
- Daten sind komplett unsortiert und groß
- Produktionssystem braucht Effizienz

### Praktische Überlegungen

**Zum Lernen:**
- Implementiere alle drei, um verschiedene Ansätze zu verstehen
- Vergleiche Verhalten auf gleichen Daten
- Verfolge jeden, um unterschiedliche Mechaniken zu sehen

**Für echte Anwendungen:**
- Kleine Daten (< 50 Elemente): Verwende jeden einfachen Algorithmus oder eingebautes Sortieren
- Mittlere Daten (50-1000 Elemente): Berücksichtige Datencharakteristiken
- Große Daten (1000+ Elemente): Verwende fortgeschrittene Algorithmen (Lektion 8) oder Bibliotheksmethoden

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Integration mit Suche

<!-- PLACEHOLDER: Sort-then-search workflow explanation -->

### Sortiere-Dann-Suche Workflow

**Das Problem:**
Binäre Suche (Lektion 6) ist viel schneller als lineare Suche, aber sie benötigt sortierte Daten. Wie bekommen wir sortierte Daten?

**Die Lösung:**
Sortiere zuerst, dann suche. Die Sortierkosten sind ein einmaliges Setup, das viele schnelle Suchen ermöglicht.

### Warum Sortieren binäre Suche ermöglicht

**Unsortierte Daten:**
- Muss lineare Suche verwenden (prüfe jedes Element)
- Zeit wächst linear mit Datengröße
- Keine Abkürzungen möglich

**Sortierte Daten:**
- Kann binäre Suche verwenden (halbiere Bereich bei jedem Schritt)
- Zeit wächst logarithmisch mit Datengröße
- Viel schneller für wiederholte Suchen

**Kosten-Nutzen-Analyse:**
- Einmalige Sortierung: Quadratische Kosten (n² Operationen)
- Mehrfache binäre Suchen: Logarithmische Kosten jeweils (log n Operationen)
- Wenn mehrfach gesucht: Sortierkosten werden amortisiert

### Codebeispiel aus Übung 3

<!-- PLACEHOLDER: Integration code example -->

```java
public void sortThenSearch(int[] array, int target) {
    // Schritt 1: Sortiere die Daten (einmalige Kosten)
    insertionSort(array);
    System.out.println("Daten sortiert - bereit für schnelle Suche");

    // Schritt 2: Binäre Suche (schnell, wiederholbar)
    int index = binarySearch(array, target);

    if (index != -1) {
        System.out.println("Gefunden " + target + " bei Index " + index);
    } else {
        System.out.println(target + " nicht gefunden");
    }
}

// Binäre Suche aus Lektion 6
public int binarySearch(int[] array, int target) {
    int low = 0;
    int high = array.length - 1;

    while (low <= high) {
        int mid = (low + high) / 2;

        if (array[mid] == target) {
            return mid;  // Gefunden
        } else if (array[mid] < target) {
            low = mid + 1;  // Durchsuche obere Hälfte
        } else {
            high = mid - 1;  // Durchsuche untere Hälfte
        }
    }

    return -1;  // Nicht gefunden
}
```

### Demonstratie der Leistungsvorteile

**Szenario:** Array von 1000 Sensormessungen, Suche nach 50 verschiedenen Werten

**Ansatz 1: Lineare Suche auf unsortierten Daten**
- Jede Suche: ~500 Vergleiche durchschnittlich (Hälfte des Arrays)
- Gesamt: 50 × 500 = 25.000 Vergleiche

**Ansatz 2: Sortiere einmal, dann binäre Suche**
- Sortierung: ~1.000.000 Vergleiche (quadratisch, einmalig)
- Jede Suche: ~10 Vergleiche (log₂ 1000 ≈ 10)
- Gesamt: 1.000.000 + (50 × 10) = 1.000.500 Vergleiche

**Warte, das ist schlimmer!**

Wahr für nur 50 Suchen. Aber wenn du 100 mal suchst:
- Linear: 50.000 Vergleiche
- Sortiere-Dann-Binär: 1.001.000 Vergleiche (immer noch schlimmer)

**Breakeven-Punkt:** Ungefähr 2000 Suchen
- Linear: 1.000.000 Vergleiche
- Sortiere-Dann-Binär: 1.020.000 Vergleiche (ungefähr gleich)

**Für 10.000 Suchen:**
- Linear: 5.000.000 Vergleiche
- Sortiere-Dann-Binär: 1.100.000 Vergleiche (viel besser!)

**Wichtige Erkenntnis:**
Wenn du oft suchst, lohnt sich einmaliges Sortieren. Wenn du nur wenige Male suchst, könnte lineare Suche besser sein.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Häufige Fehler

<!-- PLACEHOLDER: All 7 pitfalls with WRONG/CORRECT examples -->

### Fehler 1: Off-by-One Fehler in Schleifengrenzen

**Problem:** Falsche Schleifengrenzen verursachen ArrayIndexOutOfBoundsException oder verpasste Elemente.

**Beispiel (FALSCH):**
```java
// Blasensortieren innere Schleife
for (int j = 0; j <= array.length - i; j++) {  // FALSCH! Sollte < nicht <= sein
    if (array[j] > array[j + 1]) {  // Wird array[length] bei letzter Iteration zugreifen!
        swap(array, j, j + 1);
    }
}
```

**Warum dies fehlschlägt:**
Wenn j `array.length - i` erreicht, versucht der Vergleich `array[j + 1]` auf `array[array.length]` zuzugreifen, das außerhalb der Grenzen liegt (letzter gültiger Index ist `array.length - 1`).

**Lösung:**
```java
// Korrekte Grenze
for (int j = 0; j < array.length - i - 1; j++) {  // Beachte: < nicht <=, und -1 für j+1 Zugriff
    if (array[j] > array[j + 1]) {
        swap(array, j, j + 1);
    }
}
```

**Präventionsstrategien:**
- Merke: `array.length - 1` ist letzter gültiger Index
- Wenn `array[j]` und `array[j+1]` verglichen werden, muss Schleife bei `array.length - 2` stoppen
- Teste mit kleinen Arrays (Länge 2-3), um Grenzenfehler schnell zu fangen
- Nutze klare Kommentare: "// Innere Schleife stoppt bei length - i - 1, um j+1 außerhalb zu vermeiden"

---

### Fehler 2: Fehlende oder falsche Tauschvorgänge

**Problem:** Temp-Variable vergessen oder falsche Reihenfolge verdirbt Daten.

**Beispiel (FALSCH):**
```java
// Versuche Tausch ohne Temp-Variable
array[i] = array[j];  // FALSCH! Ursprünglicher Wert von array[i] geht verloren
array[j] = array[i];  // Jetzt haben beide den Wert von array[j]!
```

**Warum dies fehlschlägt:**
Nach der ersten Zuweisung enthält array[i] jetzt array[j]'s Wert. Die zweite Zuweisung kopiert diesen Wert zurück zu array[j], also haben beide Indizes den gleichen Wert. Der ursprüngliche array[i] Wert ist für immer verloren.

**Lösung:**
```java
// Korrekter dreistufiger Tausch
int temp = array[i];    // Speichere array[i], bevor es überschrieben wird
array[i] = array[j];    // Überschreibe array[i] mit array[j]
array[j] = temp;        // Stelle ursprünglichen array[i] zu array[j] wieder her
```

**Präventionsstrategien:**
- Verwende immer Temp-Variable zum Tauschen
- Erstelle wiederverwendbare Tausch-Hilfsmethode: `swap(int[] array, int i, int j)`
- Teste Tausch-Methode unabhängig, bevor sie in Sortierung verwendet wird
- Denke an Temp als "Halteraum", während Werte ihre Plätze tauschen

---

### Fehler 3: Vergleich falscher Indizes

**Problem:** Falsche Elemente vergleichen oder falsche Variablen im Vergleich verwenden.

**Beispiel (FALSCH - Auswahlsortieren):**
```java
int minIndex = i;
for (int j = i + 1; j < array.length; j++) {
    if (array[j] < array[i]) {  // FALSCH! Sollte mit array[minIndex] vergleichen
        minIndex = j;
    }
}
```

**Warum dies fehlschlägt:**
Du vergleichst mit `array[i]` (das konstant bleibt), anstatt mit `array[minIndex]` (das das aktuell gefundene Minimum verfolgen sollte). Dies bedeutet, du könntest das eigentliche Minimum verpassen, wenn es früh in der unsortierten Portion gefunden wird.

**Lösung:**
```java
int minIndex = i;
for (int j = i + 1; j < array.length; j++) {
    if (array[j] < array[minIndex]) {  // KORREKT! Vergleiche mit aktuellem Minimum
        minIndex = j;
    }
}
```

**Präventionsstrategien:**
- Verfolge Indizes (minIndex) getrennt von Werten (array[minIndex])
- Nutze klare Variablennamen: `minIndex`, `currentIndex`, `compareIndex`
- Vergleiche immer mit der verfolgten Index-Variable, nicht mit der Schleifenzähler
- Füge Kommentar hinzu: "// Vergleiche mit aktuellem Minimum, nicht nur Startpunkt"

---

### Fehler 4: Missverständnis verschachtelter Schleifen

**Problem:** Verwirrtheit über Zweck äußerer vs. innerer Schleife führt zu falscher Implementierung.

**Beispiel (FALSCH - Blasensortieren):**
```java
// Äußere und innere Schleifen haben Rollen getauscht!
for (int i = 0; i < array.length - 1; i++) {
    for (int j = 0; j < array.length; j++) {  // FALSCH! Sollte von i abhängen
        if (array[i] > array[j]) {  // Falsches Vergleichsmuster
            swap(array, i, j);
        }
    }
}
```

**Warum dies fehlschlägt:**
Die innere Schleife hängt nicht von der äußeren Schleifenvariable (i) ab, also vergleicht sie immer wieder die gleichen Elemente. Außerdem vergleicht `array[i]` mit `array[j]` nicht-benachbarte Elemente, was Blasensortierers paarweises Vergleichsmuster bricht.

**Lösung (Blasensortieren):**
```java
// Äußere Schleife: Anzahl der Durchgänge
for (int i = 0; i < array.length - 1; i++) {
    // Innere Schleife: Paarweise Vergleiche, Bereich hängt von i ab
    for (int j = 0; j < array.length - i - 1; j++) {
        if (array[j] > array[j + 1]) {  // Vergleiche benachbarte Elemente
            swap(array, j, j + 1);
        }
    }
}
```

**Präventionsstrategien:**
- Verstehe Rolle jeder Schleife:
  - **Äußere Schleife:** Steuert Anzahl der Durchgänge/Iterationen durchs Array
  - **Innere Schleife:** Führt Vergleiche/Tauschvorgänge innerhalb jedes Durchgangs durch
- Verfolge Algorithmus zuerst von Hand (auf Papier, mit kleinem Array)
- Kommentiere Zweck jeder Schleife klar
- Grenzen der inneren Schleife sollten typisch von äußerer Schleifenvariable abhängen

---

### Fehler 5: Versehentliche Datenverschmutzung

**Problem:** Falsche Zuweisung oder Vergleich verdirbt Array während Sortierung.

**Beispiel (FALSCH):**
```java
for (int j = 0; j < array.length - 1; j++) {
    if (array[j] = array[j + 1]) {  // FALSCH! Zuweisung (=) statt Vergleich (==)
        // Dies überschreibt array[j] mit array[j+1] Wert!
    }
}
```

**Warum dies fehlschlägt:**
Einzelnes `=` (Zuweisung) statt `==` oder `>` (Vergleich) ändert den Array-Wert in der Bedingung selbst. Jede Iteration verdirbt Daten durch Überschreiben von array[j].

**Lösung:**
```java
for (int j = 0; j < array.length - 1; j++) {
    if (array[j] > array[j + 1]) {  // KORREKT! Vergleichsoperator
        swap(array, j, j + 1);
    }
}
```

**Präventionsstrategien:**
- Verwende Vergleichsoperatoren: `>`, `<`, `==`, `>=`, `<=`
- VERWENDE NIEMALS Zuweisung `=` in Bedingungen
- Java Compiler warnen manchmal davor (beachte Warnungen)
- Drucke Array-Zustand zwischen Durchgängen, um Verschmutzung früh zu erkennen
- Teste mit bekannten Eingaben, um Ausgabekorrektheit zu überprüfen

---

### Fehler 6: Unbeabsichtigte Umkehrung der Reihenfolge

**Problem:** Falscher Vergleichsoperator sortiert in entgegengesetzter Richtung.

**Beispiel (FALSCH - will aufsteigend, bekommt absteigend):**
```java
// Versuche aufsteigend zu sortieren, aber verwende falschen Operator
if (array[j] < array[j + 1]) {  // FALSCH! Dies sortiert ABSTEIGEND
    swap(array, j, j + 1);
}
```

**Warum dies fehlschlägt:**
Du tauschst wenn links < rechts, was kleinere Werte zum Ende bewegt. Dies erzeugt absteigend, nicht aufsteigend.

**Lösung:**
```java
// Korrekt für aufsteigend
if (array[j] > array[j + 1]) {  // Tausche wenn links > rechts (aufsteigend)
    swap(array, j, j + 1);
}
```

**Logikerklärung:**
- **Aufsteigend (klein zu groß):** Tausche wenn links > rechts (bewege größere Werte rechts)
- **Absteigend (groß zu klein):** Tausche wenn links < rechts (bewege kleinere Werte rechts)

**Präventionsstrategien:**
- Teste mit bekannten Arrays, um Sortierrichtung zu überprüfen
- Nutze klare Kommentare: "// Tausche wenn falsch geordnet (aufsteigend)"
- Merke: "Größer als bewegt größere Werte nach rechts" (aufsteigend)
- Verfolge ersten Durchgang von Hand, um Richtung zu überprüfen

---

### Fehler 7: Fehler beim Zurücksetzen von Vergleichsindizes pro äußerer Schleife

**Problem:** Verfolgungsvariablen nicht für jeden Durchgang neu initialisieren.

**Beispiel (FALSCH - Auswahlsortieren):**
```java
int minIndex = 0;  // FALSCH! Außerhalb äußerer Schleife deklariert
for (int i = 0; i < array.length - 1; i++) {
    // minIndex nicht zurückgesetzt - wird alten Wert von vorherigem Durchgang verwenden!
    for (int j = i + 1; j < array.length; j++) {
        if (array[j] < array[minIndex]) {
            minIndex = j;
        }
    }
    swap(array, i, minIndex);
}
```

**Warum dies fehlschlägt:**
Nach dem ersten Durchgang behält minIndex seinen Wert von der vorherigen Iteration. In nachfolgenden Durchgängen verwenden Vergleiche diesen alten Index, anstatt mit der aktuellen sortierten Grenze (i) von vorne zu beginnen.

**Lösung:**
```java
for (int i = 0; i < array.length - 1; i++) {
    int minIndex = i;  // KORREKT! Für jeden Durchgang zurückgesetzt
    for (int j = i + 1; j < array.length; j++) {
        if (array[j] < array[minIndex]) {
            minIndex = j;
        }
    }
    swap(array, i, minIndex);
}
```

**Präventionsstrategien:**
- Deklariere Verfolgungsvariablen innerhalb äußerer Schleife (richtige Gültigkeitsbereich)
- Setze zu angemessenem Startwert für jeden Durchgang zurück
- Für Auswahlsortieren: `minIndex = i` (Anfang unsortierter Portion)
- Für Einfügesortieren: `currentValue = array[i]` (einzufügendes Element)
- Verstehe Variablengültigkeitsbereich: äußere Schleifenvariablen werden bei jeder Iteration zurückgesetzt

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Hilfsmethoden

<!-- PLACEHOLDER: Swap and display method explanations -->

### Tausch-Methode

**Zweck:** Tausche zwei Array-Elemente nach Index

**Implementierung:**
```java
public void swap(int[] array, int i, int j) {
    // Dreistufiger Tausch mit Temp-Variable
    int temp = array[i];    // Speichere ersten Wert
    array[i] = array[j];    // Überschreibe ersten mit zweitem
    array[j] = temp;        // Stelle ersten Wert an zweiter Position wieder her
}
```

**Warum eine Hilfsmethode verwenden?**
- Wiederverwendbarkeit: Verwendet in Blasensortieren und Auswahlsortieren
- Klarheit: Absicht ist klar vom Methodennamen
- Reduziert Fehler: Implementiere einmal, verwende oft
- Einfacheres Testen: Kann Tausch unabhängig testen

**Verwendungsbeispiel:**
```java
int[] data = {5, 2, 8};
swap(data, 0, 2);  // Tausche ersten und letzten
// Ergebnis: {8, 2, 5}
```

### Anzeige Array-Methode

**Zweck:** Drucke Array-Inhalte zum Debuggen und Verfolgen

**Basis-Implementierung:**
```java
public void displayArray(int[] array) {
    System.out.print("[");
    for (int i = 0; i < array.length; i++) {
        System.out.print(array[i]);
        if (i < array.length - 1) {
            System.out.print(", ");
        }
    }
    System.out.println("]");
}
```

**Version mit Beschriftung:**
```java
public void displayArrayWithLabel(int[] array, String label) {
    System.out.print(label + ": ");
    displayArray(array);
}
```

**Verwendungsbeispiel:**
```java
int[] data = {42, 58, 61, 73};
displayArrayWithLabel(data, "Nach Durchgang 3");
// Ausgabe: Nach Durchgang 3: [42, 58, 61, 73]
```

### Wiederverwendbare Muster

**Muster: Hilfsmethoden für häufige Operationen**
- Zerlege komplexe Operationen in kleine, wiederverwendbare Methoden
- Jede Hilfsmethode tut eine Sache gut
- Hauptalgorithmus wird lesbarer
- Einfacher zu testen und zu debuggen

**Weitere mögliche Helfer:**
- `isSorted(int[] array)` - Überprüfe ob Array sortiert ist
- `findMin(int[] array, int startIndex)` - Finde Minimum in Bereich
- `shiftRight(int[] array, int startIndex, int endIndex)` - Verschiebe Elemente zum Einfügen

---

## Sortieren in-place Ansatz

<!-- PLACEHOLDER: Void methods and in-place modification explanation -->

### Was ist Sortieren in-place?

**Definition:**
Sortieren in-place bedeutet, dass der Algorithmus das ursprüngliche Array direkt ändert, ohne eine Kopie zu erstellen. Das sortierte Ergebnis überschreibt die ursprünglichen unsortierten Daten.

**Methodensignatur-Muster:**
```java
public void sortMethod(int[] array) {
    // Ändere Array direkt
    // Keine Rückgabeanweisung - Array-Parameter wird geändert
}
```

**Wichtige Charakteristiken:**
- Rückgabetyp ist `void` (kein Rückgabewert)
- Array-Parameter wird während Ausführung geändert
- Kein neues Array erzeugt
- Speichereffizient (kein zusätzlicher Platz nötig)
- Ursprüngliche Daten gehen verloren (werden umgeordnet)

### Warum Sortieren in-place zum Lernen?

**Pädagogische Vorteile:**
- Konzentriere dich auf fundamentale Algorithmus-Mechanik
- Verstehe direkte Array-Manipulation
- Einfacher zu verfolgen (ein Array, nicht zwei)
- Entspricht wie die meisten Lehrbücher Sortierung unterrichten

**Kontext aus der Praxis:**
Produktionssysteme müssen manchmal ursprüngliche Daten bewahren. In diesen Fällen würdest du zuerst das Array kopieren:

```java
// Produktionsmuster: Bewahre Original
int[] originalData = {5, 2, 8, 1};
int[] sortedData = Arrays.copyOf(originalData, originalData.length);
bubbleSort(sortedData);  // Sortiere die Kopie

// Jetzt bleibt originalData unverändert, sortedData ist sortiert
```

### Auswirkungen des Void-Rückgabetyps

**Verwendungsmuster:**
```java
int[] taskPriorities = {42, 89, 61, 105, 73, 58};
System.out.println("Vorher: " + Arrays.toString(taskPriorities));

bubbleSort(taskPriorities);  // Kein Rückgabewert

System.out.println("Nachher: " + Arrays.toString(taskPriorities));
// Array wurde in-place geändert
```

**Gegenüber Kopie-basiert (nicht in dieser Lektion verwendet):**
```java
// Kopie-basierter Ansatz (NICHT in dieser Lektion verwendet)
int[] sortedArray = bubbleSort(originalArray);  // Gibt neues Array zurück
// originalArray unverändert, sortedArray ist sortiert
```

### Speichereffizienz

**Vorteil Sortieren in-place:**
- Raumkomplexität: O(1) - nur wenige Variablen (i, j, temp)
- Egal wie groß das Array, zusätzlicher Speicher ist konstant
- Wichtig für eingebettete Systeme, Mars-Rover, speicherbeschränkte Umgebungen

**Kompromiss:**
- Ursprüngliche Daten gehen verloren
- Wenn du unsortierte und sortierte Versionen brauchst, muss zuerst kopiert werden

---

## Schritt-für-Schritt-Algorithmus-Traces

<!-- PLACEHOLDER: Complete traces for at least Bubble Sort -->

### Kompletter Blasensortier-Trace

**Missionszenario:** Aufgabenprioritäten brauchen Organisation

**Anfangsarray:** `[42, 89, 61, 105, 73, 58]`

**[SOL 254] AUFGABENPRIORITÄT SORTIERUNG - Blasensortieren**
```
Ursprüngliche Aufgabendringlichkeiten: [42, 89, 61, 105, 73, 58]
```

**[SOL 256] Durchgang 1 - Sprudele größtes Element zum Ende**

Vergleich und Tausch-Phase:
1. Vergleiche 42 und 89: 42 < 89, kein Tausch → `[42, 89, 61, 105, 73, 58]`
2. Vergleiche 89 und 61: 89 > 61, TAUSCH → `[42, 61, 89, 105, 73, 58]`
3. Vergleiche 89 und 105: 89 < 105, kein Tausch → `[42, 61, 89, 105, 73, 58]`
4. Vergleiche 105 und 73: 105 > 73, TAUSCH → `[42, 61, 89, 73, 105, 58]`
5. Vergleiche 105 und 58: 105 > 58, TAUSCH → `[42, 61, 89, 73, 58, 105]`

```
[SOL 256] Nach Durchgang 1: [42, 61, 89, 73, 58, 105]
Ergebnis: Größtes Element (105) ist zum Ende "gesprudelt"
```

**[SOL 258] Durchgang 2 - Sprudele zweitgrößtes zur Position**

Vergleich und Tausch-Phase (stoppe vor letztem Element - bereits sortiert):
1. Vergleiche 42 und 61: 42 < 61, kein Tausch → `[42, 61, 89, 73, 58, 105]`
2. Vergleiche 61 und 89: 61 < 89, kein Tausch → `[42, 61, 89, 73, 58, 105]`
3. Vergleiche 89 und 73: 89 > 73, TAUSCH → `[42, 61, 73, 89, 58, 105]`
4. Vergleiche 89 und 58: 89 > 58, TAUSCH → `[42, 61, 73, 58, 89, 105]`

```
[SOL 258] Nach Durchgang 2: [42, 61, 73, 58, 89, 105]
Ergebnis: Zweitgrößtes Element (89) an Position
```

**[SOL 260] Durchgang 3**

Vergleich und Tausch-Phase:
1. Vergleiche 42 und 61: 42 < 61, kein Tausch → `[42, 61, 73, 58, 89, 105]`
2. Vergleiche 61 und 73: 61 < 73, kein Tausch → `[42, 61, 73, 58, 89, 105]`
3. Vergleiche 73 und 58: 73 > 58, TAUSCH → `[42, 61, 58, 73, 89, 105]`

```
[SOL 260] Nach Durchgang 3: [42, 61, 58, 73, 89, 105]
```

**[SOL 262] Durchgang 4**

Vergleich und Tausch-Phase:
1. Vergleiche 42 und 61: 42 < 61, kein Tausch → `[42, 61, 58, 73, 89, 105]`
2. Vergleiche 61 und 58: 61 > 58, TAUSCH → `[42, 58, 61, 73, 89, 105]`

```
[SOL 262] Nach Durchgang 4: [42, 58, 61, 73, 89, 105]
```

**[SOL 264] Durchgang 5**

Vergleich und Tausch-Phase:
1. Vergleiche 42 und 58: 42 < 58, kein Tausch → `[42, 58, 61, 73, 89, 105]`

```
[SOL 264] Nach Durchgang 5: [42, 58, 61, 73, 89, 105]
Keine Tauschvorgänge nötig - Array ist jetzt sortiert!
```

**Finales Ergebnis:**
```
Sortierte Aufgabendringlichkeiten: [42, 58, 61, 73, 89, 105]
================================================
[SOL 277] MISSIONSSTATUS: Prioritätssortierung fertig
```

**Wichtige Beobachtungen:**
- Nach jedem Durchgang erreicht ein weiteres Element seine endgültige Position (vom Ende)
- Anzahl der Vergleiche sinkt bei jedem Durchgang (sortierter Bereich wächst)
- Gesamte Durchgänge: n-1 (5 Durchgänge für 6 Elemente)
- Visuelles Muster: Größte Werte "sprudeln" zum Ende wie Blasen, die im Wasser aufsteigen

---

## Vorausblicke

<!-- PLACEHOLDER: Preview of Lesson 8 and stability -->

### Vorschau: Fortgeschrittenere Sortieralgorithmen (Lektion 8)

**Einschränkungen aktueller Algorithmen:**

Die drei Algorithmen, die du gelernt hast (Blasen, Auswahl, Einfügen), haben alle quadratisches Wachstum - ungefähr n² Operationen für n Elemente. Das ist gut für kleine Datensätze, wird aber bei großen Daten langsam.

**Was in Lektion 8 kommt:**

Fortgeschrittenere Algorithmen verwenden **Rekursion** und **Teile-und-Herrsche**-Strategien:

1. **Merge Sort**
   - Teilt Array rekursiv in Hälften
   - Verschmilzt sortierte Hälften wieder zusammen
   - Konzeptionelle Komplexität: „n log n" (viel besser als n²)
   - Immer konsistente Leistung

2. **Quick Sort**
   - Wählt ein Pivot-Element
   - Partitioniert Array um Pivot
   - Sortiert Partitionen rekursiv
   - Konzeptionelle Komplexität: „n log n" durchschnittlicher Fall
   - Oft schnellster in der Praxis

**Warum zuerst iterative Sortierer lernen?**
- Aufbau von Intuition für Vergleiche, Tauschvorgänge und Verschiebungen
- Verstehe das Problem, bevor du Optimierung lernst
- Einfacher zu verfolgen und zu debuggen
- Grundlage für das Verständnis, warum Rekursion wichtig ist

**Blick voraus:**
Nach Lektion 8 kannst du den richtigen Sortieralgorithmus für jedes Szenario wählen - von einfachen iterativen Sortierer für kleine Daten bis zu effizienten rekursiven Sortierer für große Datensätze.

### Kurze Stabilitätsdefinition

**Was ist eine stabile Sortierung?**

Eine stabile Sortierung bewahrt die relative Reihenfolge von Elementen mit gleichen Werten.

**Beispiel:**
```
Ursprüngliche Daten (sortiert nach ID, dann nach Name):
  [(ID: 5, Name: "Alice"), (ID: 3, Name: "Bob"), (ID: 5, Name: "Charlie")]

Nach Sortierung nach ID mit STABILER Sortierung:
  [(ID: 3, Name: "Bob"), (ID: 5, Name: "Alice"), (ID: 5, Name: "Charlie")]
  Beachte: Alice vor Charlie (beide haben ID 5)

Nach Sortierung nach ID mit INSTABILER Sortierung:
  [(ID: 3, Name: "Bob"), (ID: 5, Name: "Charlie"), (ID: 5, Name: "Alice")]
  Alice und Charlie können vertauscht werden (Reihenfolge nicht bewahrt)
```

**Welche Algorithmen sind stabil?**
- **Blasensortieren**: Stabil (wenn du gleiche Elemente nicht tauschst)
- **Auswahlsortieren**: Instabil (typische Implementierung)
- **Einfügesortieren**: Stabil (Einfügungen bewahren Reihenfolge)

**Warum ist Stabilität wichtig?**
Beim Sortieren nach mehreren Kriterien (Primär- und Sekundärschlüsseln) stellt Stabilität sicher, dass die sekundäre Reihenfolge nach Primärsortierung bewahrt bleibt. Das ist wichtig für Datenbankabfragen und Multi-Feld-Sortierung.

**Hinweis:** Stabilität ist nicht kritisch für diese Lektion's Übungen (wir sortieren Ganzzahlen), aber es ist gutes Vokabular zum Lernen für die Zukunft.

---

## Teststrategie

<!-- PLACEHOLDER: Test case categories and approaches -->

### Testfall-Kategorien

**1. Unsortierte Arrays (Standard-Fall):**
```java
int[] unsorted = {42, 89, 61, 105, 73, 58};
bubbleSort(unsorted);
// Erwartet: [42, 58, 61, 73, 89, 105]
```
Teste normales Sortierverhalten auf zufälligen Daten.

**2. Rückwärts-Sortierte Arrays (Schlechtester Fall):**
```java
int[] reverseSorted = {100, 80, 60, 40, 20, 10};
selectionSort(reverseSorted);
// Erwartet: [10, 20, 40, 60, 80, 100]
```
Teste schlimmsten Fall - maximale Tauschvorgänge/Verschiebungen nötig.

**3. Bereits Sortierte Arrays (Bester Fall):**
```java
int[] alreadySorted = {10, 20, 30, 40, 50};
insertionSort(alreadySorted);
// Erwartet: [10, 20, 30, 40, 50] (unverändert)
```
Teste bestes Fall-Verhalten - Einfügesortieren sollte sehr schnell sein.

**4. Teilweise Sortierte Arrays:**
```java
int[] partiallySorted = {10, 20, 15, 30, 25, 40};
insertionSort(partiallySorted);
// Erwartet: [10, 15, 20, 25, 30, 40]
```
Teste anpassungsfähiges Verhalten - Einfügesortieren sollte andere übertrumpfen.

**5. Arrays mit Duplikaten:**
```java
int[] withDuplicates = {5, 2, 8, 2, 9, 2};
bubbleSort(withDuplicates);
// Erwartet: [2, 2, 2, 5, 8, 9]
```
Teste Umgang mit gleichen Elementen (Stabilitätsbetrachtung).

**6. Kleine Arrays (Grenzwert-Testung):**
```java
int[] twoElements = {5, 2};
selectionSort(twoElements);
// Erwartet: [2, 5]

int[] oneElement = {42};
bubbleSort(oneElement);
// Erwartet: [42] (unverändert)

int[] empty = {};
insertionSort(empty);
// Erwartet: [] (kein Fehler)
```
Teste Grenzfälle und Grenzbedingungen.

### Teststrategie

**Während Entwicklung (2-8 fokussierte Tests):**
- Teste grundlegende Sortierkorrektheit (unsortiert → sortiert)
- Teste einen Grenzfall (leer oder einzelnes Element)
- Teste schlechtesten Fall (rückwärts sortiert)
- Teste Hilfsmethoden unabhängig (Tausch)

**Qualitätssicherung (bis zu 10 zusätzliche Tests):**
- Teste verbleibende Grenzfälle
- Teste alle drei Algorithmen auf gleichen Daten (Vergleich)
- Teste Integration (Sortiere-Dann-Suche)
- Überprüfe keine Off-by-One Fehler (Grenzwert-Testung)

**Gesamttests:** 18-42 Tests maximal (fokussiert auf kritisches Verhalten)

### Wie man in BlueJ testet

**Manuelle Testung:**
1. Erstelle Objekt auf Objektbereich: `new Exercise01()`
2. Rechtsklick auf Objekt, wähle Sortier-Methode
3. Gebe Test-Array als Parameter
4. Beobachte Terminal-Ausgabe

**Verfolgungstestung:**
- Füge print-Anweisungen nach jedem Durchgang hinzu
- Überprüfe ob Array-Zustand mit erwarteten Zwischenzuständen passt
- Bestätige finales Ergebnis ist korrekt sortiert

**Vergleichstestung:**
- Sortiere gleiches Array mit allen drei Algorithmen
- Überprüfe alle erzeugen gleiches Endergebnis
- Beobachte unterschiedliche Zwischenzustände (unterschiedliche Mechaniken)

---

## Glossar

<!-- PLACEHOLDER: Key terms and definitions -->

### Algorithmus-Begriffe

**Sortieren in-place:**
Sortierung, die das ursprüngliche Array direkt modifiziert, ohne eine Kopie zu erstellen. Verwendet minimalen zusätzlichen Speicher (nur wenige Variablen).

**Vergleichsbasiertes Sortieren:**
Algorithmen, die Elemente durch Vergleichsoperatoren ordnen (`>`, `<`, etc.). Alle drei Algorithmen in dieser Lektion sind vergleichsbasiert.

**Stabile Sortierung:**
Eine Sortierung, die die relative Reihenfolge von Elementen mit gleichen Werten bewahrt. Blasensortieren und Einfügesortieren sind stabil; Auswahlsortieren ist typischerweise instabil.

**Durchgang / Iteration:**
Eine vollständige Durchquerung des Arrays. Die meisten Sortieralgorithmen benötigen mehrere Durchgänge, um die Daten vollständig zu sortieren.

**Sortierte Grenze:**
Die Trennlinie zwischen den sortierten und unsortierten Teilen des Arrays. Wächst bei jedem Durchgang beim Auswahlsortieren.

### Komplexitätsbegriffe

**Quadratisches Wachstum:**
Wenn die Menge der Arbeit ungefähr wie das Quadrat der Eingabegröße wächst (n²). Verschachtelte Schleifen führen typischerweise zu quadratischem Wachstum.

**Konzeptionelle Komplexität:**
Ein intuitives Verständnis, wie die Leistung eines Algorithmus mit der Eingabegröße wächst, ohne formale mathematische Notation.

### Sortier-Mechaniken

**Paarweise Vergleich:**
Vergleich zweier benachbarter Elemente, um festzustellen, ob sie geordnet sind. Kernmechanismus des Blasensortierens.

**Tausch:**
Austausch der Positionen zweier Array-Elemente. Benötigt eine Temp-Variable, um Werte beim Austausch zu bewahren.

**Verschiebung:**
Bewegung von Elementen um eine Position nach rechts (oder links), um Platz für Einfügung zu schaffen. Kernmechanismus des Einfügesortierens.

**Verschachtelte Schleifen:**
Eine Schleife innerhalb einer anderen Schleife. Erzeugt quadratisches Verhalten, da innere Schleife pro äußerer Iteration mehrfach läuft.

### Array-Operationen

**Temp-Variable:**
Eine temporäre Speicherstelle, um einen Wert während Tausch zu bewahren. Beispiel: `int temp = a;`

**Index:**
Die numerische Position eines Elements in einem Array. Erstes Element ist bei Index 0.

**Grenzbedingung:**
Die Grenzen einer Schleife oder Array-Zugriff (z.B. `i < array.length - 1`), die Out-of-Bounds Fehler verhindern.

### Leistungsbegriffe

**Bester Fall:**
Eingabe, die Algorithm optimal arbeiten lässt. Für Einfügesortieren: bereits sortiertes Array.

**Schlechtester Fall:**
Eingabe, die Algorithm schlecht arbeiten lässt. Für die meisten Sortierer: rückwärts sortiertes Array.

**Anpassungsfähig:**
Ein Algorithmus, dessen Leistung bei teilweise sortierten Daten verbessert. Einfügesortieren ist anpassungsfähig.

---

## Integration mit vorherigen Lektionen

<!-- PLACEHOLDER: Connections to Lessons 1-6 -->

### Aus Lektion 1: Variablen und Datentypen

**Temp-Variablen zum Tauschen:**
```java
int temp = array[i];    // Lektion 1: Variablendeklaration und Zuweisung
array[i] = array[j];
array[j] = temp;
```
Das Tausch-Muster benötigt Verständnis von Variablenspeicherung und Zuweisung aus Lektion 1.

**Index-Variablen:**
```java
int i = 0;           // Äußere Schleife Zähler
int j = i + 1;       // Innere Schleife Zähler
int minIndex = i;    // Verfolgungsvariable
```
Alle Sortieralgorithmen verwenden mehrere Integer-Variablen, um Positionen und Indizes zu verfolgen.

### Aus Lektion 2: Bedingungen und Entscheidungsfindung

**Vergleichsoperatoren:**
```java
if (array[j] > array[j + 1]) {  // Vergleiche für Ordnung
    swap(array, j, j + 1);
}

if (array[j] < array[minIndex]) {  // Finde Minimum
    minIndex = j;
}
```
Jeder Sortieralgorithmus verlässt sich stark auf Bedingungen und Vergleichsoperatoren aus Lektion 2.

**Algorithmus-Auswahl (Übung 3-4):**
Die Wahl, welches Sortieren basierend auf Datencharakteristiken zu verwenden, wendet Entscheidungslogik an.

### Aus Lektion 3: Schleifen und Wiederholung

**Verschachtelte Schleifenstrukturen:**
```java
for (int i = 0; i < array.length - 1; i++) {      // Äußere: Durchgänge
    for (int j = 0; j < array.length - i - 1; j++) {  // Innere: Vergleiche
        // Sortieroperationen
    }
}
```
Alle drei Algorithmen verwenden verschachtelte Schleifen - das definierende Muster aus Lektion 3.

**While-Schleifen (Einfügesortieren):**
```java
while (j >= 0 && array[j] > currentValue) {
    array[j + 1] = array[j];
    j--;
}
```
Einfügesortierers Verschiebungsmechanismus verwendet While-Schleifen aus Lektion 3.

### Aus Lektion 4: Arrays und Datensammlungen

**Array-Manipulation:**
```java
array[j] = array[j + 1];        // Elementzugriff und Zuweisung
int length = array.length;       // Array-Längeneigenschaft
int[] data = {5, 2, 8, 1};      // Array-Initialisierung
```
Sortierung ist grundlegend das Manipulieren von Array-Elementen - Kernfähigkeit aus Lektion 4.

**Array-Durchquerungs-Muster:**
Sequenzieller Durchgang, indizierter Zugriff und Grenzprüfung kommen alle aus Lektion 4.

### Aus Lektion 5: Methoden und Modulare Programmierung

**Sortieren als Methoden:**
```java
public void bubbleSort(int[] array) {     // Methode mit Array-Parameter
    // Implementierung
}

public void swap(int[] array, int i, int j) {  // Hilfsmethode
    // Implementierung
}
```
Jedes Sortieren ist eine wiederverwendbare Methode. Hilfsmethoden (Tausch, Anzeige) wenden modulare Gestaltung aus Lektion 5 an.

**Void-Rückgabetypen:**
Sortieren in-place verwendet void-Methoden - das sortierte Array ist eine Nebenwirkung, kein Rückgabewert.

### Aus Lektion 6: Suchalgorithmen

**Binäre Such-Integration:**
```java
insertionSort(sensorData);           // Sortiere zuerst (Lektion 7)
int index = binarySearch(sensorData, 43.6);  // Dann suche (Lektion 6)
```
Übung 3 zeigt den Sortiere-Dann-Suche Workflow, der Lektionen 6 und 7 kombiniert.

**Index-basierte Rückgaben:**
Sowohl Suche als auch Sortierung verfolgen Elementpositionen mit Indizes.

---

## Mars-Missionsszenarien

<!-- PLACEHOLDER: Context for each exercise -->

### Übung 1: Aufgabenpriorität Sortieren

**Missionskontext:**

Die Missionsleitzentrale erhält täglich dutzende Wartungsaufgaben, jede mit einer Dringlichkeitsbewertung von 1-100. Höhere Bewertungen bedeuten dringender. Derzeit werden Aufgaben chronologisch protokolliert, wie sie entdeckt werden, was eine unsortierte Liste erzeugt.

**Das Problem:**

Wenn Wartungsteams ihre Schicht beginnen, müssen sie zuerst die dringendsten Aufgaben angehen. Das Durchsuchen einer unsortierten Liste kostet wertvolleListe Zeit und riskiert kritische Probleme zu übersehen.

**Deine Lösung:**

Implementiere Blasensortieren, um Aufgabenprioritäten in aufsteigender Ordnung zu organisieren. Während Blasensortieren nicht der effizienteste Algorithmus ist, ist es perfekt zum Verständnis der grundlegenden Tausch-Mechanik, die du auf deiner Sortier-Reise verwenden wirst.

**Missionsausgabe-Beispiel:**
```
[SOL 254] AUFGABENPRIORITÄT SORTIERUNG - Blasensortieren
================================================
Ursprüngliche Aufgabendringlichkeiten: [42, 89, 61, 105, 73, 58]
...
Sortierte Aufgabendringlichkeiten: [42, 58, 61, 73, 89, 105]
================================================
[SOL 277] MISSIONSSTATUS: Prioritätssortierung fertig
```

### Übung 2: Versorgungsbestandsverwaltung

**Missionskontext:**

Das Mars-Habitat lagert hunderte Versorgungskisten, jede mit einer eindeutigen ID-Nummer. Lieferungen kommen in Sendungen an und werden in jedem verfügbaren Platz gestapelt, was zu einem unorganisierten Bestand führt. Eine spezifische Kiste zu finden, benötigt die Durchsuchung des gesamten Lagers.

**Das Problem:**

Während Notfällen zählt jede Sekunde. Medizinische Versorgung, Ersatzteile und Notfallausrüstung müssen sofort gefunden werden. Ein unorganisierter Bestand ist eine Sicherheitsgefahr.

**Deine Lösung:**

Implementiere Auswahlsortieren, um Versorgungskisten nach ID-Nummer zu organisieren. Auswahlsortieren minimiert die Anzahl von physischen Kastenbewegungen (Tauschvorgänge) - wichtig beim Bewegen schwerer Versorgungskisten!

**Missionsausgabe-Beispiel:**
```
[SOL 278] VERSORGUNGSBESTANDSVERWALTUNG - Auswahlsortieren
================================================
Ursprüngliche Versorgungskisten-IDs: [305, 102, 458, 201, 389, 156]
...
Sortierte Versorgungskisten-IDs: [102, 156, 201, 305, 389, 458]
================================================
[SOL 293] MISSIONSSTATUS: Bestand organisiert
```

### Übung 3: Sensor-Datenorganisation zum Suchen

**Missionskontext:**

Mars-Habitat Sensoren registrieren täglich tausende Messwerte: Temperatur, Druck, Strahlung, Luftqualität. Analyse-Software muss schnell nach spezifischen Messwerten oder Werten, die Sicherheitsschwellen übersteigen, suchen. Jedoch protokollieren Sensoren Daten chronologisch (unsortiert), was binäre Suche unmöglich macht.

**Das Problem:**

Lineare Suche ist zu langsam für Echtzeit-Überwachung von tausenden Messwerten. Binäre Suche ist schnell, benötigt aber sortierte Daten. Das Habitat's Analyse-System steckt mit langsamen Suchen fest.

**Deine Lösung:**

Implementiere Einfügesortieren, um Sensor-Daten für binäre Suche vorzubereiten. Einfügesortieren ist effizient bei den fast-sortierten Datenströmen, die bei Sensormessungen häufig sind. Dann zeige den Sortiere-Dann-Suche Workflow, der Lektion 7 Sortieren mit Lektion 6 Suchen kombiniert.

**Missionsausgabe-Beispiel:**
```
[SOL 294] SENSOR-DATENSORTIERUNG - Einfügesortieren
================================================
Ursprüngliche Sensormesswerte: [42,5, 38,1, 45,2, 39,8, 43,6, 40,2]
...
Sortierte Sensormesswerte: [38,1, 39,8, 40,2, 42,5, 43,6, 45,2]

[SOL 297] INTEGRATION: SORTIERE-DANN-SUCHE DEMO
================================================
Suche nach Messwert 43,6 mit binärer Suche...
Gefunden bei Index 4: 43,6

WARUM Sortierung zählt:
- Unsortierte Daten: Muss lineare Suche verwenden (langsam)
- Sortierte Daten: Kann binäre Suche verwenden (schnell)
================================================
[SOL 301] MISSIONSSTATUS: Sensordaten organisiert und durchsuchbar
```

### Übung 4: Missionszeitplan-Optimierung

**Missionskontext:**

Die Missionsleitzentrale verwaltet einen umfassenden Zeitplan aller geplanten Ereignisse: Wartungsfenster, Crew-Meetings, Lieferungen, Experimente, Systemdiagnose. Ereignisse werden protokolliert, wie sie geplant werden, was einen chronologisch chaotischen Zeitplan ergibt. Ereignisse haben sowohl Sol-Nummern als auch spezifische Tageszeiten.

**Das Problem:**

Crew-Mitglieder müssen den täglichen Zeitplan in chronologischer Ordnung sehen. Wissenschaftler müssen Lücken für neue Experimente finden. Die Missionsleitzentrale muss Planungskonflikte vermeiden. Der aktuelle ungeordnete Zeitplan macht all das schwierig.

**Deine Lösung:**

Dies ist eine offene Herausforderung. Du musst:
1. Die Zeitplan-Datenstruktur analysieren
2. Wählen, welcher Sortieralgorithmus zu verwenden ist (begründe deine Wahl!)
3. Chronologisches Sortieren implementieren
4. Multi-Feld-Sortierung handhaben, falls nötig (Sol-Nummer, dann Tageszeit)

**Missionsausgabe-Beispiel:**
```
[SOL 302] MISSIONSZEITPLAN-OPTIMIERUNG
================================================
Missionsereignisse (unsortiert):
  [SOL 256 14:30] Rover-Wartung geplant
  [SOL 254 08:00] Lieferung erwartet
  [SOL 256 09:15] Sonnenkollektor-Inspektion
  [SOL 255 16:45] Crew-Meeting - Missionsüberblick
  [SOL 254 20:00] Systemdiagnose

[SOL 303] ZEITPLAN SORTIEREN...
Algorithmus gewählt: Einfügesortieren
Grund: Zeitplandaten wahrscheinlich teilweise geordnet, wenn Ereignisse protokolliert werden

Sortierter Missionszeitplan:
  [SOL 254 08:00] Lieferung erwartet
  [SOL 254 20:00] Systemdiagnose
  [SOL 255 16:45] Crew-Meeting - Missionsüberblick
  [SOL 256 09:15] Sonnenkollektor-Inspektion
  [SOL 256 14:30] Rover-Wartung geplant

================================================
[SOL 305] MISSIONSSTATUS: Zeitplan optimiert und bereit
```

## Externe Visualizer-Links

Um dein Verständnis von Sortieralgorithmen zu verbessern, erkunde diese interaktiven Online-Visualizer:

### 1. Sort Visualizer von Fenil Sonani

**URL:** https://sortvisualizer.fenilsonani.com/

**Funktionen:**
- Interaktive Steuerung mit Geschwindigkeitsanpassung
- Schritt-für-Schritt-Modus, um Algorithmus-Ausführung zu verfolgen
- Visuelle Animationen für Blasensortieren, Auswahlsortieren, Einfügesortieren und mehr
- Array-Größen-Anpassung

**Beste für:** Echtzeit-Beobachtung, wie Elemente während Sortierung bewegt werden

### 2. Sort Visualizer (Alternative)

**URL:** https://www.sortvisualizer.com/

**Funktionen:**
- Nebeneinander-Algorithmus-Vergleich
- Audio-Feedback, das mit Sortieroperationen synchronisiert wird
- Mehrere Datensatz-Optionen (zufällig, fast sortiert, rückwärts)
- Leistungs-Metriken-Anzeige

**Beste für:** Vergleich verschiedener Algorithmen auf identischen Daten

### 3. Toptal Sortieralgorithmen Animationen

**URL:** https://www.toptal.com/developers/sorting-algorithms

**Funktionen:**
- Algorithmus-Komplexitäts-Information (intuitiv, nicht formal)
- Mehrere Datentypen und Größen
- Leistungs-Analyse-Tools
- Animations-Geschwindigkeit-Steuerung

**Beste für:** Verständnis von Algorithmus-Effizienz-Unterschieden

### Wie man diese Visualizer verwendet

1. **Teste jeden Algorithmus:** Führe Blasensortieren, Auswahlsortieren und Einfügesortieren auf gleichen Datensätzen durch
2. **Probiere verschiedene Daten:** Beobachte Verhalten auf zufälligen, fast-sortierten und rückwärts-sortierten Arrays
3. **Zähle Operationen:** Beachte wie viele Vergleiche und Tauschvorgänge jeder Algorithmus macht
4. **Erkenne Muster:** Beobachte, welcher Algorithmus beste Leistung auf teilweise-sortierten Daten zeigt (Einfügesortieren!)
5. **Verfolge Ausführung:** Verwende Schritt-für-Schritt-Modus, um das zu vergleichen, was du mit von Hand verfolgten Algorithmen siehst

Diese Visualizer ergänzen die textuellen Traces in dieser Lektion und helfen, intuitives Verständnis von Algorithmus-Mechaniken aufzubauen.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Zusammenfassung

Du hast das umfassende Tutorial für Lektion 7: Sortieralgorithmen abgeschlossen. Du verstehst jetzt:

- **Drei Sortieralgorithmen:** Blasensortieren (paarweise Tausch), Auswahlsortieren (Minimum-Suche), Einfügesortieren (inkrementelle Einfügung)
- **Konzeptionelle Komplexität:** Warum verschachtelte Schleifen zu quadratischem Wachstum führen (ungefähr n² Operationen)
- **Algorithmus-Mechaniken:** Tausch mit Temp-Variablen, Verfolgung von Indizes, Verschiebung von Elementen
- **Wann man jeden verwendet:** Blasen (Unterricht), Auswahl (minimale Tauschvorgänge), Einfügen (fast-sortierte Daten)
- **Sieben häufige Fehler:** Von Off-by-One Fehlern bis zu Zurücksetzen-Fehlern
- **Integration mit Suche:** Sortiere-Dann-Binäre-Suche Workflow
- **Sortieren in-place:** Direkte Modifizierung von Arrays mit void-Methoden

**Nächste Schritte:**
1. Absolviere Übungen 1-4 in Reihenfolge
2. Teste deine Implementierungen gründlich
3. Verfolge Algorithmen von Hand, um Intuition aufzubauen
4. Experimentiere mit externen Visualizern
5. Bereite dich auf Lektion 8 vor: Rekursive Algorithmen (Merge Sort und Quick Sort)

**[SOL 305] MISSIONSAUFTRAG FERTIG - Bereit, mit Übungen zu beginnen!**

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

**Mars-Missions-Programmierakademie**
*Lektion 7: Sortieralgorithmen - Umfassendes Tutorial*
*Sol 254-305 - Organisieren von Missionsdaten*

================================================================================
