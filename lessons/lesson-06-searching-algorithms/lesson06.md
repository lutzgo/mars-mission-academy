# Lektion 6: Such-Algorithmen - Umfassendes Lernmaterial

================================================================================
     MARS MISSION PROGRAMMIER AKADEMIE - LEKTION 06: SUCH-ALGORITHMEN
                       RESSOURCEN-LOKALISIERUNG & DATEN-DURCHSUCHE
================================================================================
        [o==o]              SOL 213-253 (41 SOLS)
                     Effiziente Entdeckung | Zielerfassung
================================================================================

## Inhaltsverzeichnis

1. [Einführung in die Suche](#einführung-in-die-suche)
2. [Lineare Suche - Vertiefung](#lineare-suche---vertiefung)
3. [Binäre Suche - Vertiefung](#binäre-suche---vertiefung)
4. [Leistungsvergleich](#leistungsvergleich)
5. [Drei Rückgabemuster](#drei-rückgabemuster)
6. [Algorithmus-Auswahl-Entscheidungsbaum](#algorithmus-auswahl-entscheidungsbaum)
7. [Häufige Fallstricke (Alle 8 mit Lösungen)](#häufige-fallstricke-alle-8-mit-lösungen)
8. [Integration mit vorherigen Lektionen](#integration-mit-vorherigen-lektionen)
9. [Mars-Missionsszenarien erklärt](#mars-missionsszenarien-erklärt)
10. [Schritt-für-Schritt-Algorithmus-Verfolgung](#schritt-für-schritt-algorithmus-verfolgung)
11. [Grenzfälle und deren Behandlung](#grenzfälle-und-deren-behandlung)
12. [Glossar der Begriffe](#glossar-der-begriffe)
13. [Vorausverweise](#vorausverweise)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Einführung in die Suche

### Was ist Suche?

**Suche** ist der Prozess, eine bestimmte Element innerhalb einer Datensammlung zu finden. Es ist eine der grundlegendsten Operationen der Informatik und etwas, das wir ständig in der alltäglichen Programmierung tun.

**Beispiele aus der Wirklichkeit:**
- Einen Kontakt im Telefon finden
- Nach einer Datei auf dem Computer suchen
- Ein Wort in einem Wörterbuch nachschlagen
- Ein bestimmtes Produkt in einem Online-Shop finden

### Warum Suche wichtig ist

Auf dem Mars ist effiziente Suche kritisch für:
- **Versorgungsverwaltung**: Schnelle Lokalisierung spezifischer Ausrüstung oder Ressourcen in großen Beständen
- **Sensordaten-Analyse**: Finden spezifischer Temperatur- oder Strahlungslesungen unter Tausenden von Datenpunkten
- **Missionsplanung**: Lokalisieren von Ereignissen an bestimmten Sols in chronologischen Aufzeichnungen
- **Systemdiagnose**: Identifizierung von Fehlercodes oder Anomalien in Systemprotokollen

### Die Herausforderung

Stellen Sie sich vor, Sie müssen eine bestimmte Sensorablesung unter 10.000 Einträgen suchen:
- **Ineffizienter Ansatz**: Überprüfe alle 10.000 Einträge nacheinander
- **Effizienter Ansatz**: Wenn Daten sortiert sind, halbiere die Möglichkeiten bei jedem Schritt (nur etwa 13 Überprüfungen nötig!)

Diese Lektion lehrt Sie beide Ansätze und wann jeder zu verwenden ist.

### Zwei grundlegende Algorithmen

1. **Lineare Suche**: Einfach, funktioniert mit allen Daten, überprüft jedes Element sequenziell
2. **Binäre Suche**: Schnell, benötigt sortierte Daten, halbiert die Möglichkeiten bei jedem Schritt

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Lineare Suche - Vertiefung

### Algorithmus-Erklärung

**Lineare Suche** (auch Sequenzielle Suche genannt) ist der einfachste Such-Algorithmus:

1. Beginnen Sie am Anfang des Arrays
2. Überprüfen Sie jedes Element nacheinander
3. Wenn Sie das Ziel finden, geben Sie seine Position zurück
4. Wenn Sie das Ende erreichen ohne es zu finden, geben Sie „nicht gefunden" zurück

Stellen Sie sich das vor wie das Lesen einer Liste von oben nach unten, bis Sie das Gesuchte finden.


[ASCII Diagram Description: Linear search examining each element sequentially until target is found at index 3.]

  Searching for value: 45

  Schritt 1:
  [ 12 | 23 | 34 | 45 | 56 | 67 ]
    ^^
    Vergleich: 12 != 45, fortfahren

  Schritt 2:
  [ 12 | 23 | 34 | 45 | 56 | 67 ]
         ^^
    Vergleich: 23 != 45, fortfahren

  Schritt 3:
  [ 12 | 23 | 34 | 45 | 56 | 67 ]
              ^^
    Vergleich: 34 != 45, fortfahren

  Schritt 4:
  [ 12 | 23 | 34 | 45 | 56 | 67 ]
                   ^^
    Vergleich: 45 == 45, GEFUNDEN bei Index 3!

**Beschreibung:** Lineare Suche überprüft jedes Element sequenziell von links nach rechts, bis der Zielwert gefunden ist oder das Array endet.


### Wann man Lineare Suche verwendet

**Verwenden Sie Lineare Suche, wenn:**
- ✓ Daten sind **unsortiert** (binäre Suche funktioniert nicht bei unsortierten Daten)
- ✓ Datensatz ist **klein** (Leistungsunterschied vernachlässigbar bei kleinen Arrays)
- ✓ Suche nur **einmal oder zweimal** (nicht wert, vorher zu sortieren)
- ✓ Daten ändern sich **häufig** (sortierte Reihenfolge beibehalten ist teuer)

**Echte Mars-Beispiele:**
- Durchsuchen von Rover-Aktivitätsprotokollen (chronologisch aufgezeichnet, nicht nach Typ)
- Finden von Ausrüstung nach Name, wenn Namen nicht alphabetisch organisiert sind
- Lokalisieren von Besatzungsmitgliedern in einer unsortierten Liste

### Lineare Suche-Implementierung (Index-basiert)

```java
/**
 * Durchsucht Array nach Zielwert mit linearer Suche.
 *
 * WARUM Lineare Suche: Funktioniert bei unsortierten Daten, überprüft jedes Element sequenziell
 *
 * @param array Array zum Durchsuchen (kann unsortiert sein)
 * @param target Zu findender Wert
 * @return Index des Ziels, falls gefunden, -1 falls nicht gefunden
 */
public int linearSearch(int[] array, int target) {
    // Überprüfe jedes Element von links nach rechts
    for (int i = 0; i < array.length; i++) {
        // WARUM mit == vergleichen: Überprüfe, ob aktuelles Element dem Ziel entspricht
        if (array[i] == target) {
            // WARUM i zurückgeben: Ziel gefunden bei Index i
            return i;
        }
    }

    // WARUM -1 zurückgeben: Sentinel-Wert signalisiert „nicht gefunden"
    // (-1 ist kein gültiger Index, daher eindeutig unterscheidbar)
    return -1;
}
```

### Lineare Suche mit vorzeitiger Beendigung

```java
/**
 * Durchsucht Array nach Ziel mit linearer Suche und expliziter vorzeitiger Beendigung.
 *
 * WARUM break verwenden: Stoppt die Suche, sobald Ziel gefunden ist (Effizienz)
 *
 * @param array Array zum Durchsuchen
 * @param target Zu findender Wert
 * @return Index des Ziels, falls gefunden, -1 falls nicht gefunden
 */
public int linearSearchWithBreak(int[] array, int target) {
    int foundIndex = -1;  // WARUM -1: Nehme anfangs an, nicht gefunden

    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            foundIndex = i;  // Speichere den Index, wo gefunden
            break;           // WARUM break: Keine Notwendigkeit, verbleibende Elemente zu überprüfen
        }
    }

    return foundIndex;
}
```

**Anmerkung:** Die erste Implementierung endet bereits früh mit `return i`, weshalb break unnötig ist. Die zweite Version zeigt ein explizites Muster, das nützlich ist, wenn Sie nach der Schleife zusätzliche Verarbeitung durchführen müssen.

### Leistungscharakteristiken (Konzeptionell)

**Bester Fall:** Ziel ist an der ersten Position
- Überprüfungen erforderlich: 1
- Konzeptionelle Notation: O(1) - „konstante Zeit"

**Schlechtester Fall:** Ziel ist an der letzten Position oder nicht im Array
- Überprüfungen erforderlich: N (wobei N die Array-Länge ist)
- Konzeptionelle Notation: O(n) - „lineare Zeit"
- Intuitive Sprache: „überprüft jedes Element"

**Durchschnittlicher Fall:** Ziel ist irgendwo in der Mitte
- Überprüfungen erforderlich: Etwa N/2
- Wird konzeptionell immer noch als O(n) betrachtet
- Intuitive Sprache: „überprüft etwa die Hälfte der Elemente"

**Beispiel mit 1000 Elementen:**
- Bester Fall: 1 Überprüfung
- Schlechtester Fall: 1000 Überprüfungen
- Durchschnittlicher Fall: etwa 500 Überprüfungen

### Mars-Missionsszenario: Rover-Protokoll-Suche

**Szenario:** Ihr Rover zeichnet Aktivitätsprotokolle chronologisch für jeden Sol auf. Ereignisse werden protokolliert, wenn sie auftreten, daher sind die Daten NICHT nach Ereignistyp sortiert. Sie müssen das erste Vorkommen von ERROR_CODE_42 finden, um ein Systemproblem zu diagnostizieren.

**Warum Lineare Suche:**
- Protokolle sind chronologisch geordnet (sortiert nach Zeit, nicht nach Fehlercode)
- Sie müssen nach Fehlercode suchen, was die Daten praktisch unsortiert macht
- Lineare Suche ist die einzige Option, wenn Sie nicht zuerst nach Fehlercode sortieren

**Implementierung:**
```java
public int findErrorCodeInLogs(int[] errorCodes, int targetCode) {
    // WARUM Lineare Suche: Protokolle sind chronologisch, nicht nach Fehlercode sortiert
    for (int i = 0; i < errorCodes.length; i++) {
        if (errorCodes[i] == targetCode) {
            System.out.println("[SOL 213] ERROR_CODE_" + targetCode +
                               " gefunden bei Logeintrag " + i);
            return i;
        }
    }

    System.out.println("[SOL 213] ERROR_CODE_" + targetCode + " nicht in Protokollen gefunden");
    return -1;
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Binäre Suche - Vertiefung

### Algorithmus-Erklärung

**Binäre Suche** verwendet einen „Divide-and-Conquer"-Ansatz:

1. Schauen Sie sich das **mittlere Element** des sortierten Arrays an
2. Wenn es dem Ziel entspricht, sind Sie fertig!
3. Wenn das mittlere Element **zu klein** ist, muss sich das Ziel in der **oberen Hälfte** befinden (untere Hälfte eliminieren)
4. Wenn das mittlere Element **zu groß** ist, muss sich das Ziel in der **unteren Hälfte** befinden (obere Hälfte eliminieren)
5. Wiederholen Sie mit der verbleibenden Hälfte, bis gefunden oder keine Elemente mehr vorhanden sind

Stellen Sie sich das wie ein Ratespiel vor, bei dem jede Vermutung die Hälfte der Möglichkeiten eliminiert.


[ASCII Diagram Description: Binary search dividing sorted array in half repeatedly, showing search space reduction at each step.]

  Suche nach Wert: 67 im sortierten Array

  Initial: [12 | 23 | 34 | 45 | 56 | 67 | 78 | 89 | 90]
            low=0             mid=4             high=8
                                |
                           value=56
                           56 < 67 --> obere Hälfte durchsuchen

  Schritt 1:  [12 | 23 | 34 | 45 | 56 | 67 | 78 | 89 | 90]
                                      low=5  mid=6  high=8
                                               |
                                          value=78
                                          78 > 67 --> untere Hälfte durchsuchen

  Schritt 2:  [12 | 23 | 34 | 45 | 56 | 67 | 78 | 89 | 90]
                                      low=5  mid=5  high=5
                                               |
                                          value=67
                                          67 == 67 --> GEFUNDEN bei Index 5!

**Beschreibung:** Binäre Suche eliminiert bei jedem Schritt die Hälfte des Suchbereichs, indem das Ziel mit dem mittleren Element des verbleibenden Bereichs verglichen wird.


### Kritische Anforderung: Sortierte Daten

**WICHTIG:** Binäre Suche **funktioniert NUR bei sortierten Arrays**. Die Verwendung von binärer Suche bei unsortierten Daten erzeugt falsche Ergebnisse.

**Warum sortierte Daten erforderlich sind:**
- Binäre Suche setzt voraus, dass Elemente in Ordnung sind
- Die Entscheidung, obere oder untere Hälfte zu durchsuchen, hängt von Vergleichslogik ab
- Wenn Daten nicht sortiert sind, bricht die Logik zusammen

**Beispiel für Fehler bei unsortierten Daten:**
```java
int[] unsorted = {45, 12, 88, 3, 67};  // NICHT sortiert!
// Suche nach 12...
// Mittelpunkt: Index 2, Wert 88
// 12 < 88, daher untere Hälfte durchsuchen [45, 12]
// Mittelpunkt: Index 0, Wert 45
// 12 < 45, daher untere Hälfte durchsuchen []
// Nicht gefunden! (Obwohl 12 bei Index 1 ist)
```


[ASCII Diagram Description: Step-by-step binary search showing mid-point calculation, comparison, and search space halving.]

  Binäre Suche-Schritte - Finden von 34 im sortierten Array

  Array: [10 | 20 | 30 | 34 | 40 | 50 | 60 | 70 | 80]
  Indizes: 0    1    2    3    4    5    6    7    8

  Schritt 1: Berechne Mittelpunkt
    low = 0, high = 8
    mid = (0 + 8) / 2 = 4
    array[4] = 40
    34 < 40 --> Verwerfe obere Hälfte [40, 50, 60, 70, 80]
    Neuer Suchbereich: [10 | 20 | 30 | 34]

  Schritt 2: Berechne neuen Mittelpunkt
    low = 0, high = 3
    mid = (0 + 3) / 2 = 1
    array[1] = 20
    34 > 20 --> Verwerfe untere Hälfte [10, 20]
    Neuer Suchbereich: [30 | 34]

  Schritt 3: Berechne finalen Mittelpunkt
    low = 2, high = 3
    mid = (2 + 3) / 2 = 2
    array[2] = 30
    34 > 30 --> Verwerfe untere Hälfte [30]
    Neuer Suchbereich: [34]

  Schritt 4: Finde Ziel
    low = 3, high = 3
    mid = (3 + 3) / 2 = 3
    array[3] = 34
    34 == 34 --> GEFUNDEN bei Index 3!

  Ergebnis: Nur 4 Vergleiche (vs 4 mit linear bei dieser Größe)
          Mit 10.000 Elementen: etwa 14 Vergleiche vs 5.000 Durchschnitt!

**Beschreibung:** Jeder Schritt reduziert den Suchbereich logarithmisch. Die Anzahl der erforderlichen Schritte wächst sehr langsam, auch wenn die Array-Größe dramatisch zunimmt.


### Wann man Binäre Suche verwendet

**Verwenden Sie Binäre Suche, wenn:**
- ✓ Daten sind **bereits sortiert** (aufsteigend oder absteigend)
- ✓ Datensatz ist **groß** (Leistungsvorteil signifikant)
- ✓ Suche **mehrmals** (Sortierkosten auf vielen Suchen amortisiert)
- ✓ Daten sind **relativ statisch** (ändern sich nicht häufig)

**Echte Mars-Beispiele:**
- Durchsuchen von Versorgungsmanifest sortiert nach Ressourcen-ID-Nummern
- Finden von Sensorlesungen nach Sol-Nummer (chronologisch sortiert)
- Lokalisieren geplanter Ereignisse in der sortierten Missionszeitleiste

### Binäre Suche-Implementierung (Index-basiert)

```java
/**
 * Durchsucht Array nach Ziel mit binärer Suche.
 *
 * BENÖTIGT: Array muss in aufsteigender Reihenfolge sortiert sein
 * WARUM Binäre Suche: Viel schneller als lineare Suche für große sortierte Arrays
 *
 * @param array Array zum Durchsuchen (MUSS sortiert sein!)
 * @param target Zu findender Wert
 * @return Index des Ziels, falls gefunden, -1 falls nicht gefunden
 */
public int binarySearch(int[] array, int target) {
    // WARUM low und high: Verfolgung der Grenzen unseres aktuellen Suchbereichs
    int low = 0;                    // Anfang des Suchbereichs
    int high = array.length - 1;    // Ende des Suchbereichs

    // WARUM low <= high: Fortfahren, während Suchbereich nicht leer ist
    // Wenn low > high, haben wir alle Möglichkeiten eliminiert
    while (low <= high) {
        // WARUM (low + high) / 2: Finde mittleres Element
        // Ganzzahldivision von Java schneidet automatisch ab (kein Math.floor nötig)
        int mid = (low + high) / 2;

        // Überprüfe, ob mittleres Element unser Ziel ist
        if (array[mid] == target) {
            // WARUM mid zurückgeben: Ziel bei Index mid gefunden
            return mid;
        }

        // Wenn mittleres Element zu klein ist, muss sich Ziel in oberer Hälfte befinden
        else if (array[mid] < target) {
            // WARUM mid + 1: Wir haben bereits mid überprüft, keine Notwendigkeit es einzuschließen
            // Suche obere Hälfte: [mid+1, high]
            low = mid + 1;
        }

        // Wenn mittleres Element zu groß ist, muss sich Ziel in unterer Hälfte befinden
        else {
            // WARUM mid - 1: Wir haben bereits mid überprüft, keine Notwendigkeit es einzuschließen
            // Suche untere Hälfte: [low, mid-1]
            high = mid - 1;
        }
    }

    // WARUM -1 zurückgeben: Schleife beendet ohne Ziel zu finden (nicht im Array)
    return -1;
}
```

### Mittelpunkt-Berechnung Details

**Die Berechnung `mid = (low + high) / 2` ist entscheidend:**

- Java verwendet **Ganzzahldivision**, die automatisch Dezimalstellen abschneidet
- Beispiel: `(0 + 9) / 2 = 9 / 2 = 4` (nicht 4,5)
- Dies ergibt uns natürlicherweise den unteren Mittelindex, wenn es zwei Mittelelemente gibt
- Kein Bedarf für `Math.floor()` in Java (im Gegensatz zu einigen anderen Sprachen)

**Beispiel:**
- Array-Indizes: 0, 1, 2, 3, 4, 5, 6, 7, 8, 9
- `low = 0`, `high = 9`
- `mid = (0 + 9) / 2 = 4` (Index 4 ist die Mitte)

### Grenzaktualisierungs-Logik (Kritisch!)

**Warum `mid + 1` und `mid - 1` (nicht nur `mid`):**

Wenn wir Grenzen aktualisieren, müssen wir **ausschließen** das Mittelelement, das wir gerade überprüft haben:

- **RICHTIG:** `low = mid + 1` oder `high = mid - 1`
- **FALSCH:** `low = mid` oder `high = mid` (kann zu Endlosschleife führen!)

**Beispiel einer Endlosschleife (FALSCH):**
```java
// Array: [1, 2, 3], Suche nach 1
// Iteration 1: low=0, high=2, mid=1, array[mid]=2
// 2 > 1, daher untere Hälfte durchsuchen
high = mid;  // FALSCH! high wird 1

// Iteration 2: low=0, high=1, mid=0, array[mid]=1
// Gefunden? Nein, sagen wir, wir verpassen es irgendwie...
// Wenn wir high = mid wieder setzen, stecken wir fest!
```

**Korrekte Version:**
```java
high = mid - 1;  // RICHTIG! Verkleinert Suchbereich richtig
```

### Leistungscharakteristiken (Konzeptionell)

**Bester Fall:** Ziel ist an der Mittelposition
- Überprüfungen erforderlich: 1
- Konzeptionelle Notation: O(1) - „konstante Zeit"

**Schlechtester Fall:** Ziel wird nach Elimination aller Hälften gefunden oder nicht im Array
- Überprüfungen erforderlich: log₂(N) wobei N die Array-Länge ist
- Konzeptionelle Notation: O(log n) - „logarithmische Zeit"
- Intuitive Sprache: „eliminiert die Hälfte der Möglichkeiten bei jedem Schritt"

**Beispiel mit 1000 Elementen:**
- Bester Fall: 1 Überprüfung
- Schlechtester Fall: etwa 10 Überprüfungen (weil 2^10 = 1024)
- Durchschnittlicher Fall: etwa 9 Überprüfungen

**Dramatischer Unterschied zur linearen Suche:**
- Lineare Suche: bis zu 1000 Überprüfungen
- Binäre Suche: bis zu 10 Überprüfungen
- Binäre Suche ist etwa 100x schneller für 1000 Elemente!

### Mars-Missionsszenario: Ressourcen-Koordinaten-Nachschlag

**Szenario:** Das Versorgungsmanifest listet 10.000 Ressourcen-Caches sortiert nach Ressourcen-ID-Nummer auf. Sie müssen schnell Ressourcen-ID 5847 lokalisieren, um einen Rover zur Bergung einzusetzen.

**Warum Binäre Suche:**
- Daten sind nach Ressourcen-ID sortiert (perfekt für binäre Suche)
- 10.000 Elemente sind groß (binäre Suche viel schneller als linear)
- Wird während der Mission häufig durchsucht (Sortierkosten wert)

**Implementierung mit Verfolgung:**
```java
public int findResourceByID(int[] resourceIDs, int targetID) {
    int low = 0;
    int high = resourceIDs.length - 1;
    int iteration = 0;

    while (low <= high) {
        iteration++;
        int mid = (low + high) / 2;

        // WARUM Verfolgungsausgabe: Pädagogisch - zeigt Algorithmus arbeiten
        System.out.println("[SOL 221] Iteration " + iteration +
                           ": low=" + low + ", high=" + high +
                           ", mid=" + mid + ", value=" + resourceIDs[mid]);

        if (resourceIDs[mid] == targetID) {
            System.out.println("[SOL 221] Ressourcen-ID " + targetID +
                               " gefunden bei Index " + mid +
                               " nach " + iteration + " Iterationen");
            return mid;
        }
        else if (resourceIDs[mid] < targetID) {
            System.out.println("  → Obere Hälfte durchsuchen");
            low = mid + 1;
        }
        else {
            System.out.println("  → Untere Hälfte durchsuchen");
            high = mid - 1;
        }
    }

    System.out.println("[SOL 221] Ressourcen-ID " + targetID +
                       " nicht gefunden nach " + iteration + " Iterationen");
    return -1;
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Leistungsvergleich

### Konzeptionelles Verständnis (Keine formale Big O erforderlich)

Sie müssen sich keine formale Notation merken oder die Zeitkomplexität beweisen. Verstehen Sie einfach diese Konzepte:

**Lineare Suche:**
- „Überprüft jedes Element nacheinander"
- „Bis zu N Überprüfungen für N Elemente"
- Notation existiert: O(n) - „O von n" oder „lineare Zeit"

**Binäre Suche:**
- „Eliminiert die Hälfte der Möglichkeiten bei jedem Schritt"
- „Etwa log₂(N) Überprüfungen für N Elemente"
- Notation existiert: O(log n) - „O von log n" oder „logarithmische Zeit"


[ASCII Diagram Description: Performance comparison table showing linear search versus binary search worst-case checks for various array sizes.]

  VERGLEICH DER SEARCH-ALGORITHMUS-LEISTUNG

  +-------------+-------------------+-------------------+-----------+
  | Array-Größe | Lineare Suche     | Binäre Suche      | Speedup   |
  |             | (Schlechtester Fall)| (Schlechtester Fall)|       |
  +-------------+-------------------+-------------------+-----------+
  |   10 Elemente | 10 Überprüfungen  |  4 Überprüfungen |  2,5x   |
  | 100 Elemente | 100 Überprüfungen |  7 Überprüfungen |   14x    |
  | 1.000 Elemente| 1.000 Überprüfungen| 10 Überprüfungen| 100x     |
  | 10.000 Elemente| 10.000 Überprüfungen| 14 Überprüfungen| 714x    |
  | 1.000.000   | 1.000.000 Überprüfungen| 20 Überprüfungen | 50.000x |
  +-------------+-------------------+-------------------+-----------+

  HAUPTERKENNTNIS: Je größer der Datensatz, desto dramatischer
                   wird der Vorteil der Binären Suche!

  Lineare Suche:  Überprüfungen wachsen proportional mit Größe (O(n))
  Binäre Suche:   Überprüfungen wachsen logarithmisch mit Größe (O(log n))

  Anforderungen:
  - Lineare Suche:  Funktioniert mit ALLEN Daten (sortiert oder unsortiert)
  - Binäre Suche:   BENÖTIGT sortierte Daten um korrekt zu funktionieren

**Beschreibung:** Das logarithmische Wachstum der Binären Suche bedeutet, dass sie dramatisch besser skaliert als lineare Suche, wenn die Datengröße zunimmt.


### Intuitive Vergleich

Denken Sie daran, einen Namen in einem Telefonbuch zu finden:

**Lineare Such-Ansatz:**
- Beginnen Sie auf Seite 1
- Überprüfen Sie jeden Namen sequenziell
- Mit 10.000 Namen müssen Sie möglicherweise alle 10.000 überprüfen

**Binäre Such-Ansatz:**
- Öffnen Sie die Mitte
- Wenn Name vor Mitte kommt, durchsuchen Sie linke Hälfte
- Wenn Name nach Mitte kommt, durchsuchen Sie rechte Hälfte
- Weiter halbieren bis gefunden
- Mit 10.000 Namen werden nur etwa 13 Überprüfungen benötigt

### Echte Zahlen

| Array-Größe | Lineare Suche (Schlechtester Fall) | Binäre Suche (Schlechtester Fall) | Speedup |
|------------|------|------|---------|
| 10 Elemente | 10 Überprüfungen | 4 Überprüfungen | 2,5x schneller |
| 100 Elemente | 100 Überprüfungen | 7 Überprüfungen | 14x schneller |
| 1.000 Elemente | 1.000 Überprüfungen | 10 Überprüfungen | 100x schneller |
| 10.000 Elemente | 10.000 Überprüfungen | 14 Überprüfungen | 714x schneller |
| 1.000.000 Elemente | 1.000.000 Überprüfungen | 20 Überprüfungen | 50.000x schneller! |

**Haupterkenntnis:** Je größer der Datensatz, desto dramatischer wird der Vorteil der Binären Suche.

### Aber Binäre Suche ist nicht immer besser!

**Erwägen Sie die Einrichtungskosten:**
- Binäre Suche benötigt sortierte Daten
- Sortierung braucht Zeit (Sie werden Sortierung in Lektion 7 lernen)
- Wenn Sie nur einmal suchen, können Sortierung + binäre Suche langsamer sein als nur lineare Suche zu verwenden

**Entscheidungsfaktoren:**
- **Wie oft werden Sie suchen?** Mehr Suchen → Sortierkosten amortisiert → Binäre Suche gewinnt
- **Wie groß ist der Datensatz?** Größere Daten → größerer Leistungsunterschied → Binäre Suche gewinnt
- **Sind Daten bereits sortiert?** Bereits sortiert → Binäre Suche ist offensichtliche Wahl
- **Ändern sich Daten häufig?** Häufige Änderungen → sortierte Reihenfolge zu erhalten ist teuer → Lineare Suche kann einfacher sein

### Formale Notation (Optionales Wissen)

Informatiker verwenden **Big O-Notation**, um die Effizienz von Algorithmen zu beschreiben:

- **O(n)** - Lineare Zeit: Zeit wächst linear mit Eingabegröße
- **O(log n)** - Logarithmische Zeit: Zeit wächst logarithmisch mit Eingabegröße
- **O(1)** - Konstante Zeit: Zeit hängt nicht von Eingabegröße ab

Sie müssen diese Notation nicht beherrschen, aber Sie werden sie in Dokumentationen sehen und sollten sie erkennen.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Drei Rückgabemuster

Such-Methoden können Ergebnisse auf drei verschiedene Arten zurückgeben. Jede hat ihre Anwendungsfälle.


[ASCII Diagram Description: Three different return patterns for search methods showing index-based, boolean, and value returns with their use cases.]

  DREI SEARCH-RÜCKGABEMUSTER

  Muster 1: INDEX-BASIERTE RÜCKGABE (Am flexibelsten)
  +----------------------------------------------------------+
  | Rückgabe: int (Index-Position oder -1 falls nicht gefunden)|
  +----------------------------------------------------------+
  | public int searchByIndex(int[] array, int target) {     |
  |     for (int i = 0; i < array.length; i++) {            |
  |         if (array[i] == target) {                        |
  |             return i;  // Geben Sie den Index zurück     |
  |         }                                                |
  |     }                                                    |
  |     return -1;  // Sentinel: nicht gefunden             |
  | }                                                        |
  +----------------------------------------------------------+
  | Verwendung: int index = searchByIndex(data, 42);        |
  |        if (index != -1) {                                |
  |            System.out.println("Gefunden bei: " + index); |
  |        }                                                 |
  +----------------------------------------------------------+
  | Beste Verwendung: Position benötigt, auf verwandte Daten zugreifen|
  +----------------------------------------------------------+

  Muster 2: BOOLEAN-RÜCKGABE (Existenzkontrolle)
  +----------------------------------------------------------+
  | Rückgabe: boolean (true falls gefunden, false sonst)    |
  +----------------------------------------------------------+
  | public boolean searchByBoolean(int[] array, int target) |
  | {                                                        |
  |     for (int i = 0; i < array.length; i++) {            |
  |         if (array[i] == target) {                        |
  |             return true;  // Gefunden!                   |
  |         }                                                |
  |     }                                                    |
  |     return false;  // Nicht gefunden                    |
  | }                                                        |
  +----------------------------------------------------------+
  | Verwendung: boolean found = searchByBoolean(data, 42);  |
  |        if (found) {                                      |
  |            System.out.println("Existiert in Daten");     |
  |        }                                                 |
  +----------------------------------------------------------+
  | Beste Verwendung: Einfache Existenzchecks, Validierung  |
  +----------------------------------------------------------+

  Muster 3: WERT-RÜCKGABE (Element selbst zurückgeben)
  +----------------------------------------------------------+
  | Rückgabe: Object (das Element falls gefunden, null sonst)|
  +----------------------------------------------------------+
  | public Integer searchByValue(int[] array, int target) { |
  |     for (int i = 0; i < array.length; i++) {            |
  |         if (array[i] == target) {                        |
  |             return array[i];  // Geben Sie den Wert zurück|
  |         }                                                |
  |     }                                                    |
  |     return null;  // Sentinel: nicht gefunden          |
  | }                                                        |
  +----------------------------------------------------------+
  | Verwendung: Integer result = searchByValue(data, 42);   |
  |        if (result != null) {                             |
  |            System.out.println("Gefunden: " + result);    |
  |        }                                                 |
  +----------------------------------------------------------+
  | Beste Verwendung: Objekt-Suchen, ähnliche Elemente finden|
  +----------------------------------------------------------+

**Beschreibung:** Index-basierte Rückgaben sind am flexibelsten (geben Position und ermöglichen Zugriff). Boolean-Rückgaben sind am einfachsten für Existenzchecks. Wert-Rückgaben sind am nützlichsten für Objekt-Sammlungen.


### Muster 1: Index-basierte Rückgabe (Hauptmuster - Am flexibelsten)

**Rückgabe:** Integer-Index wo Element gefunden ist, oder -1 falls nicht gefunden

```java
public int searchByIndex(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            return i;  // Geben Sie den Index zurück
        }
    }
    return -1;  // Sentinel: nicht gefunden
}
```

**Verwendung:**
```java
int index = searchByIndex(sensorData, 42);
if (index != -1) {
    System.out.println("Gefunden bei Position: " + index);
    System.out.println("Wert: " + sensorData[index]);
    // Kann alles mit dem Index tun!
} else {
    System.out.println("Nicht gefunden");
}
```

**Warum Index-basiert am flexibelsten ist:**
- ✓ Sagt Ihnen WO Element sich befindet
- ✓ Kann überprüfen, ob gefunden (`index != -1`)
- ✓ Kann auf Element zugreifen (`array[index]`)
- ✓ Kann auf nahe Elemente zugreifen (`array[index-1]`, `array[index+1]`)
- ✓ Kann Index für weitere Verarbeitung verwenden
- ✓ Am häufigsten verwendetes Muster in echten Programmierung

**Wann zu verwenden:**
- Wenn Sie die Position kennen müssen
- Wenn Sie das Element später möglicherweise ändern müssen
- Wenn Sie Zugriff auf verwandte Daten benötigen
- Standard-Wahl für die meisten Szenarien

---

### Muster 2: Boolean-Rückgabe (Sekundäres Muster - Existenzkontrolle)

**Rückgabe:** true falls Element existiert, false falls nicht gefunden

```java
public boolean searchByBoolean(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            return true;  // Gefunden!
        }
    }
    return false;  // Nicht gefunden
}
```

**Verwendung:**
```java
boolean found = searchByBoolean(sensorData, 42);
if (found) {
    System.out.println("Sensorablesung 42 existiert");
} else {
    System.out.println("Sensorablesung 42 existiert nicht");
}
```

**Warum Boolean einfacher aber weniger flexibel ist:**
- ✓ Klarere Absicht: nur Existenz überprüfen
- ✓ Natürliche Anpassung für if-Anweisungen
- ✓ Einfacher zu lesen für einfache Existenzchecks
- ✗ Sagt nicht WO Element ist
- ✗ Kann nicht direkt auf Element zugreifen
- ✗ Kann keinen zusätzlichen Kontext erhalten

**Wann zu verwenden:**
- Wenn Sie sich nur um Existenz kümmern, nicht um Position
- Bei Implementierung von "contains" oder "exists" Methoden
- Beim Schreiben einfacher Validierungschecks

---

### Muster 3: Wert-Rückgabe (Tertiäres Muster - Element selbst zurückgeben)

**Rückgabe:** Element selbst falls gefunden, null falls nicht gefunden (funktioniert mit Objekten)

```java
public Integer searchByValue(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            return array[i];  // Geben Sie den Wert zurück
        }
    }
    return null;  // Sentinel: nicht gefunden
}
```

**Verwendung:**
```java
Integer result = searchByValue(sensorData, 42);
if (result != null) {
    System.out.println("Gefundener Wert: " + result);
} else {
    System.out.println("Wert nicht gefunden");
}
```

**Warum Wert-Rückgabe am wenigsten üblich für Arrays ist:**
- ✓ Natürlich für Objekt-Suchen (find Person-Objekt, Student-Objekt, etc.)
- ✗ Weniger nützlich für primitive Typen (Sie kennen bereits den Zielwert!)
- ✗ Sagt nicht WO Element ist
- ✗ Benötigt Wrapper-Klasse (Integer, nicht int) um null zurückzugeben

**Wann zu verwenden:**
- Wenn Sie Objekt-Arrays durchsuchen und das Objekt selbst benötigen
- Wenn die Suche das Finden von „ähnlichen" Elementen beinhaltet (nicht genaue Übereinstimmung)
- Bei Implementierung von Wörterbuch/Map-ähnlicher Funktionalität
- Relevanter in Lektion 9 (Objektorientierte Programmierung)

**Anmerkung:** Bei primitiven Arrays ist die Rückgabe des Wertes etwas zirkulär - Sie suchten nach 42 und erhielten 42 zurück. Index-basiert ist nützlicher.

---

### Muster-Vergleichszusammenfassung

| Muster | Rückgabe-Typ | Gefunden | Nicht gefunden | Flexibilität | Beste Verwendung |
|---------|-------------|-------|-----------|-------------|---------------|
| Index | int | Index (0+) | -1 | Höchste | Allgemeiner Zweck, benötige Position |
| Boolean | boolean | true | false | Mittel | Nur Existenzchecks |
| Wert | Object | Element | null | Mittel | Objekt-Suchen, ähnliche Elemente |

**Übung 3 untersucht im Detail, warum Index-basierte Rückgaben am flexibelsten sind.**

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Algorithmus-Auswahl-Entscheidungsbaum

Wie entscheiden Sie, welchen Algorithmus verwendet werden soll? Folgen Sie diesem Entscheidungsbaum:

### Entscheidungsbaum

```
START: Müssen Sie ein Array durchsuchen?
    │
    ├─→ Sind die Daten SORTIERT?
    │       │
    │       ├─→ JA → Ist der Datensatz GROSS (100+ Elemente)?
    │       │           │
    │       │           ├─→ JA → Verwenden Sie BINÄRE SUCHE ✓
    │       │           │        (Viel schneller für große sortierte Daten)
    │       │           │
    │       │           └─→ NEIN → Beide Algorithmen OK
    │       │                        (Leistungsunterschied vernachlässigbar)
    │       │                        Binäre Suche leicht bessere Praxis
    │       │
    │       └─→ NEIN → Verwenden Sie LINEARE SUCHE ✓
    │                   (Binäre Suche wird falsche Ergebnisse geben!)
    │
    └─→ Werden Sie MEHRMALS suchen?
            │
            ├─→ JA → Erwägen Sie zuerst SORTIERUNG, dann BINÄRE SUCHE
            │        (Sortiere einmal, suche viele Male effizient)
            │
            └─→ NEIN → Verwenden Sie LINEARE SUCHE
                       (Vermeiden Sie Sortierungs-Overhead für einmalige Suche)
```

### Implementierung der bedingten Auswahl

```java
/**
 * Intelligente Suche, die Algorithmus basierend auf Datencharakteristiken wählt.
 *
 * WARUM bedingte Auswahl: Verschiedene Algorithmen für verschiedene Situationen
 *
 * @param array Array zum Durchsuchen
 * @param target Zu findender Wert
 * @param isSorted Ob Array sortiert ist
 * @return Index des Ziels, falls gefunden, -1 falls nicht gefunden
 */
public int smartSearch(int[] array, int target, boolean isSorted) {
    // WARUM überprüfen, ob sortiert: Binäre Suche funktioniert nur mit sortierten Daten
    if (isSorted) {
        // WARUM binäre Suche: Daten sind sortiert, nutzen Sie Effizienz
        System.out.println("[SOL 234] Verwenden Sie BINÄRE SUCHE (Daten sind sortiert)");
        return binarySearch(array, target);
    } else {
        // WARUM lineare Suche: Daten sind unsortiert, binäre Suche funktioniert nicht
        System.out.println("[SOL 234] Verwenden Sie LINEARE SUCHE (Daten sind unsortiert)");
        return linearSearch(array, target);
    }
}
```

### Echte Welt-Entscheidungsbeispiele

**Beispiel 1: Ausrüstungs-Datenbank**
- Ausrüstungs-IDs: Nach Nummer SORTIERT → Verwenden Sie binäre Suche
- Ausrüstungsnamen: Alphabetisch UNSORTIERT → Verwenden Sie lineare Suche
- Gleiche Datenbank, verschiedene Felder, verschiedene Algorithmen!

**Beispiel 2: Sensor-Protokolle**
- Temperatur nach Sol: Chronologisch SORTIERT → Verwenden Sie binäre Suche
- Temperatur nach Wert: UNSORTIERT → Verwenden Sie lineare Suche
- Gleiche Daten, verschiedene Suchkriterien, verschiedene Algorithmen!

**Beispiel 3: Einmalige Suche**
- Durchsuchen von 1000 unsortierten Elementen einmal → Lineare Suche (1000 Überprüfungen)
- Sortieren dann Suche → Sortierung (teuer!) + binäre Suche (10 Überprüfungen)
- Möglicherweise nicht wert zu sortieren für einzelne Suche

**Beispiel 4: Wiederholte Suchen**
- Durchsuchen von 1000 Elementen 100 mal → 100.000 Überprüfungen mit linearer Suche
- Sortiere einmal + 100 binäre Suchen → Sortierungskosten + 1.000 Überprüfungen gesamt
- Definitiv wert zu sortieren!

### Analyse von Kompromissen

| Faktor | Bevorzugt Lineare | Bevorzugt Binäre |
|--------|---------------|---------------|
| Daten sortiert? | Nein (erforderlich) | Ja (erforderlich) |
| Datensatzgröße | Klein (<100) | Groß (100+) |
| Such-Häufigkeit | Einmal oder zweimal | Viele Male |
| Datenänderungen | Häufig | Selten |
| Implementierungs-Komplexität | Einfach (leichter) | Moderat (komplexer) |
| Speichernutzung | Gleich | Gleich |

**Grundprinzip:** Wählen Sie den Algorithmus, der zu Ihren Daten-Charakteristiken und Nutzungsmustern passt, nicht nur „dem schnellsten".

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Häufige Fallstricke (Alle 8 mit Lösungen)

### Fallstrick 1: Binäre Suche benötigt sortierte Daten

**Das Problem:**
Die Verwendung von binärer Suche bei unsortierten Daten erzeugt falsche Ergebnisse. Dies ist der #1 häufigste Fehler bei binärer Suche.

**Beispiel (FALSCH):**
```java
int[] unsortedTemperatures = {-23, -15, -42, -18, -35, -12};  // UNSORTIERT!
int index = binarySearch(unsortedTemperatures, -15);
// Gibt -1 zurück (nicht gefunden) obwohl -15 bei Index 1 ist!
```

**Warum es fehlschlägt:**
```
Suche nach -15 im unsortierten Array: [-23, -15, -42, -18, -35, -12]
Mittelpunkt: Index 2, Wert -42
-15 > -42, daher obere Hälfte durchsuchen (Indizes 3-5)
Mittelpunkt: Index 4, Wert -35
-15 > -35, daher obere Hälfte durchsuchen (Indizes 5-5)
Mittelpunkt: Index 5, Wert -12
-15 < -12, daher untere Hälfte durchsuchen (leer!)
Ergebnis: Nicht gefunden (FALSCH! Es ist bei Index 1)
```

**Die sortierte Version:**
```java
int[] sortedTemperatures = {-42, -35, -23, -18, -15, -12};  // SORTIERT!
int index = binarySearch(sortedTemperatures, -15);
// Gibt 4 zurück (RICHTIG!)
```

**Lösung:**
1. **Überprüfen Sie immer**, dass Array sortiert ist, bevor Sie binäre Suche verwenden
2. **Dokumentieren** Sie Sortieranforderung in Methoden-Kommentaren
3. **Verwenden Sie aussagekräftige Variablennamen** wie `sortedResourceIDs` um Erwartung zu zeigen
4. **Testen Sie explizit** mit unsortierten Daten um zu sehen, dass es fehlschlägt (Übung 2 macht das!)
5. **Erwägen Sie Sortierung** zuerst wenn Daten unsortiert sind (Lektion 7 lehrt wie)

**Präventions-Muster:**
```java
/**
 * Suche nach Ziel im sortierten Array.
 *
 * BENÖTIGT: Array muss in aufsteigender Reihenfolge sortiert sein
 * WICHTIG: Binäre Suche funktioniert nur mit sortierten Daten!
 *
 * @param sortedArray Array zum Durchsuchen (MUSS SORTIERT SEIN!)
 * @param target Zu findender Wert
 * @return Index des Ziels, falls gefunden, -1 falls nicht gefunden
 */
public int binarySearch(int[] sortedArray, int target) {
    // Implementierung...
}
```

---

### Fallstrick 2: Eins-Fehler in Binärer Suche

**Das Problem:**
Inkorrekte Mittelpunkt-Berechnung oder Grenzaktualisierungen verursachen falsche Ergebnisse oder Endlosschleifen.

**Beispiel 1 (FALSCH): Inkorrekte Grenzaktualisierung**
```java
while (low <= high) {
    int mid = (low + high) / 2;

    if (array[mid] == target) {
        return mid;
    } else if (array[mid] < target) {
        low = mid;      // FALSCH! Sollte mid + 1 sein
    } else {
        high = mid;     // FALSCH! Sollte mid - 1 sein
    }
}
```

**Warum es fehlschlägt:**
```
Array: [1, 2, 3], Suche nach 4 (nicht im Array)
Iteration 1: low=0, high=2, mid=1, array[mid]=2
2 < 4, daher low = mid = 1
Iteration 2: low=1, high=2, mid=1, array[mid]=2
2 < 4, daher low = mid = 1
Iteration 3: low=1, high=2, mid=1, array[mid]=2
ENDLOSSCHLEIFE! low ändert sich nie!
```

**Beispiel 2 (FALSCH): Eins-Fehler in Berechnung**
```java
int high = array.length;  // FALSCH! Sollte length - 1 sein
// array.length ist eins nach dem letzten gültigen Index
```

**Lösung:**
1. **Verwenden Sie immer `mid + 1` und `mid - 1`** bei Grenzaktualisierungen
2. **Initialisieren Sie `high = array.length - 1`** (nicht `array.length`)
3. **Merken Sie:** Wir haben bereits `mid` überprüft, schließen Sie es aus der nächsten Suche aus

**Korrektes Muster:**
```java
public int binarySearch(int[] array, int target) {
    int low = 0;
    int high = array.length - 1;  // RICHTIG: Letzter gültiger Index

    while (low <= high) {
        int mid = (low + high) / 2;

        if (array[mid] == target) {
            return mid;
        } else if (array[mid] < target) {
            low = mid + 1;   // RICHTIG: Schließen Sie mid aus nächster Suche aus
        } else {
            high = mid - 1;  // RICHTIG: Schließen Sie mid aus nächster Suche aus
        }
    }

    return -1;
}
```

**Gedächtnisstütze:**
- Bei mid gefunden → zurückgeben
- Mid zu klein → Suche **über** mid → `low = mid + 1`
- Mid zu groß → Suche **unter** mid → `high = mid - 1`

---

### Fallstrick 3: Nicht-Behandlung von „Nicht gefunden" Fällen

**Das Problem:**
Methode gibt keinen geeigneten Wert zurück, wenn Element nicht im Array existiert.

**Beispiel (FALSCH):**
```java
public int linearSearch(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            return i;
        }
    }
    // FALSCH! Keine return-Anweisung - Compiler-Fehler!
    // Oder schlimmer: Methode gibt Müll-Wert zurück
}
```

**Compiler-Fehler:**
```
error: fehlende return-Anweisung
}
^
```

**Lösung:**
Geben Sie immer return-Anweisung für „nicht gefunden" Fall mit geeignetem Sentinel-Wert an:

**Index-basierte Rückgabe:**
```java
public int linearSearch(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            return i;
        }
    }
    return -1;  // RICHTIG: Sentinel-Wert für „nicht gefunden"
}
```

**Boolean-Rückgabe:**
```java
public boolean linearSearchBoolean(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            return true;
        }
    }
    return false;  // RICHTIG: Nicht gefunden
}
```

**Wert-Rückgabe (Objekte):**
```java
public String searchByName(String[] names, String target) {
    for (int i = 0; i < names.length; i++) {
        if (names[i].equals(target)) {
            return names[i];
        }
    }
    return null;  // RICHTIG: Sentinel für „nicht gefunden"
}
```

**Warum -1 für Index-basiert:**
- Index 0 ist gültig (erstes Element)
- 0 zurückgeben wäre mehrdeutig
- -1 ist kein gültiger Array-Index
- Klar unterscheidbar von jeder echten Position
- Industrie-Standard-Konvention

---

### Fallstrick 4: Endlosschleifen aus falschen Mittelpunkt-Aktualisierungen

**Das Problem:**
Binäre Suche endet nie, weil Grenzen nicht ordnungsgemäß konvergieren.

**Beispiel (FALSCH):**
```java
while (low <= high) {
    int mid = (low + high) / 2;

    if (array[mid] == target) {
        return mid;
    } else if (array[mid] < target) {
        low = mid;      // FALSCH! Kann Endlosschleife verursachen
    } else {
        high = mid;     // FALSCH! Kann Endlosschleife verursachen
    }
}
```

**Warum Endlosschleife auftritt:**
```
Array: [1, 3, 5, 7, 9], Suche nach 8 (nicht im Array)
Iteration 1: low=0, high=4, mid=2, array[mid]=5
5 < 8, daher low = mid = 2
Iteration 2: low=2, high=4, mid=3, array[mid]=7
7 < 8, daher low = mid = 3
Iteration 3: low=3, high=4, mid=3, array[mid]=7
7 < 8, daher low = mid = 3
ENDLOSSCHLEIFE! low steckt bei 3!
```

**Lösung:**
**Verwenden Sie immer `mid + 1` und `mid - 1`** um sicherzustellen, dass sich Suchbereich verkleinert:

```java
while (low <= high) {
    int mid = (low + high) / 2;

    if (array[mid] == target) {
        return mid;
    } else if (array[mid] < target) {
        low = mid + 1;   // RICHTIG: Verkleinert Suchbereich
    } else {
        high = mid - 1;  // RICHTIG: Verkleinert Suchbereich
    }
}
```

**Warum das funktioniert:**
- Jede Iteration **muss** mindestens ein Element eliminieren
- `mid + 1` und `mid - 1` schließen das Element aus, das wir gerade überprüft haben
- Suchbereich garantiert zu verkleinern
- Schließlich `low > high` und Schleife endet

**Verifizierung:**
```
Array: [1, 3, 5, 7, 9], Suche nach 8 (nicht im Array)
Iteration 1: low=0, high=4, mid=2, array[mid]=5
5 < 8, daher low = mid + 1 = 3
Iteration 2: low=3, high=4, mid=3, array[mid]=7
7 < 8, daher low = mid + 1 = 4
Iteration 3: low=4, high=4, mid=4, array[mid]=9
9 > 8, daher high = mid - 1 = 3
Jetzt low=4, high=3, daher low > high → Schleife endet
Ergebnis: -1 (nicht gefunden) - RICHTIG!
```

---

### Fallstrick 5: Verwendung von == statt .equals() für Strings

**Das Problem:**
String-Vergleich fehlschlagen, weil `==` Referenz-Gleichheit (gleiches Objekt im Speicher) überprüft, nicht Wert-Gleichheit (gleiche Zeichen).

**Beispiel (FALSCH):**
```java
public int searchCrewByName(String[] crewNames, String target) {
    for (int i = 0; i < crewNames.length; i++) {
        if (crewNames[i] == target) {  // FALSCH! Vergleicht Referenzen
            return i;
        }
    }
    return -1;
}
```

**Warum es fehlschlägt:**
```java
String[] crew = {"Alice", "Bob", "Charlie"};
String searchName = new String("Bob");  // Anderes Objekt als crew[1]
int index = searchCrewByName(crew, searchName);
// Gibt -1 zurück (nicht gefunden) obwohl "Bob" bei Index 1 ist!
// Weil crew[1] und searchName verschiedene Objekte im Speicher sind
```

**Lösung:**
Verwenden Sie `.equals()` für String-Vergleiche:

```java
public int searchCrewByName(String[] crewNames, String target) {
    for (int i = 0; i < crewNames.length; i++) {
        if (crewNames[i].equals(target)) {  // RICHTIG! Vergleicht Werte
            return i;
        }
    }
    return -1;
}
```

**Warum .equals() funktioniert:**
- Vergleicht den **Inhalt** (Sequenz von Zeichen)
- Funktioniert auch wenn Strings verschiedene Objekte im Speicher sind
- Standard-Java-Konvention für Objekt-Vergleich

**Für primitive Typen vs Objekte:**
- **Primitive Typen (int, double, boolean):** Verwenden Sie `==` (vergleicht Werte)
- **Objekte (String, Integer, benutzerdefinierte Klassen):** Verwenden Sie `.equals()` (vergleicht Inhalt)

**Beispiel-Vergleich:**
```java
// Primitive Typen: == ist richtig
int a = 5;
int b = 5;
if (a == b) { ... }  // RICHTIG für primitive Typen

// Strings: .equals() ist richtig
String s1 = "Mars";
String s2 = "Mars";
if (s1.equals(s2)) { ... }  // RICHTIG für Strings
if (s1 == s2) { ... }        // FALSCH! Vergleicht Referenzen
```

---

### Fallstrick 6: Ignorieren von Rückgabewerten

**Das Problem:**
Such-Methode aufzurufen aber das Ergebnis nicht zu erfassen oder zu verwenden, macht die Suche sinnlos.

**Beispiel (FALSCH):**
```java
linearSearch(sensorData, 42);  // FALSCH! Ergebnis geht verloren
// Keine Möglichkeit zu wissen, ob 42 gefunden wurde oder wo es ist!
```

**Lösung:**
Erfassen Sie immer den Rückgabewert und verwenden Sie ihn:

```java
// Index-basierte Rückgabe
int index = linearSearch(sensorData, 42);
if (index != -1) {
    System.out.println("[SOL 213] Wert 42 gefunden bei Index " + index);
    System.out.println("Aktueller Wert: " + sensorData[index]);
} else {
    System.out.println("[SOL 213] Wert 42 nicht gefunden");
}
```

```java
// Boolean-Rückgabe
boolean found = searchExists(sensorData, 42);
if (found) {
    System.out.println("[SOL 213] Wert 42 existiert in Daten");
} else {
    System.out.println("[SOL 213] Wert 42 nicht in Daten");
}
```

**Warum das wichtig ist:**
- Such-Methoden **geben Informationen zurück**
- Den Rückgabewert zu ignorieren verschwendet Suchaufwand
- Sie benötigen das Ergebnis um Entscheidungen zu treffen
- Häufiger Anfänger-Fehler aus Missverständnis von Methoden

**Muster:**
```java
// Schritt 1: Rufen Sie Suche auf und erfassen Sie Ergebnis
int result = binarySearch(sortedData, target);

// Schritt 2: Überprüfen Sie Ergebnis
if (result != -1) {
    // Schritt 3: Verwenden Sie das Ergebnis
    processFoundItem(sortedData[result]);
} else {
    // Schritt 4: Behandeln Sie nicht-gefunden Fall
    reportItemNotFound();
}
```

---

### Fallstrick 7: Verwechselung von Low und High Index Aktualisierungen

**Das Problem:**
Falsche Grenze basierend auf Vergleichsergebnis bewegen, verursacht falsche Ergebnisse.

**Beispiel (FALSCH):**
```java
if (array[mid] == target) {
    return mid;
} else if (array[mid] < target) {
    high = mid - 1;  // FALSCH! Sollte low aktualisieren, nicht high
} else {
    low = mid + 1;   // FALSCH! Sollte high aktualisieren, nicht low
}
```

**Warum es fehlschlägt:**
```
Array: [1, 3, 5, 7, 9], Suche nach 7
Iteration 1: low=0, high=4, mid=2, array[mid]=5
5 < 7, daher Ziel ist in OBERER Hälfte
Aber FALSCH code setzt high = mid - 1 = 1
Jetzt durchsuchen [1, 3] - aber 7 ist nicht dort!
Ergebnis: Nicht gefunden (FALSCH!)
```

**Lösung:**
Merken Sie sich die Logik klar:

**Wenn `array[mid] < target`:**
- Ziel ist **größer** als mid Wert
- Ziel muss in **oberer Hälfte** sein (nach rechts)
- Müssen **über** mid suchen
- Aktualisierung: `low = mid + 1`

**Wenn `array[mid] > target`:**
- Ziel ist **kleiner** als mid Wert
- Ziel muss in **unterer Hälfte** sein (nach links)
- Müssen **unter** mid suchen
- Aktualisierung: `high = mid - 1`

**Gedächtnisstütze:**
```
array[mid] ZU KLEIN → suche OBEN → bewege LOW hoch
array[mid] ZU GROSS → suche UNTEN → bewege HIGH runter
```

**Korrektes Muster:**
```java
if (array[mid] == target) {
    return mid;  // Gefunden!
}
else if (array[mid] < target) {
    // Mid ist zu klein, suche obere Hälfte
    low = mid + 1;   // RICHTIG
}
else {  // array[mid] > target
    // Mid ist zu groß, suche untere Hälfte
    high = mid - 1;  // RICHTIG
}
```

**Verifizierung mit Beispiel:**
```
Array: [1, 3, 5, 7, 9], Suche nach 7
Iteration 1: low=0, high=4, mid=2, array[mid]=5
5 < 7, daher low = mid + 1 = 3
Iteration 2: low=3, high=4, mid=3, array[mid]=7
7 == 7, GEFUNDEN! Gebe 3 zurück - RICHTIG!
```

---

### Fallstrick 8: Änderung von Arrays während Suche

**Das Problem:**
Versehentliche Änderung von Array-Elementen während Suche, oft aufgrund von Verwendung von Zuweisung `=` statt Vergleich `==`.

**Beispiel (FALSCH):**
```java
public int linearSearch(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] = target) {  // FALSCH! Zuweisung, nicht Vergleich
            return i;
        }
    }
    return -1;
}
```

**Was eigentlich passiert:**
```java
int[] data = {10, 20, 30, 40, 50};
int index = linearSearch(data, 99);
// Nach Suche, Array ist geändert!
// data ist jetzt: {99, 99, 99, 99, 99}
// Original-Daten zerstört!
```

**Warum es passiert:**
- `=` ist Zuweisung (setzt Wert)
- `==` ist Vergleich (überprüft Gleichheit)
- In Java gibt Zuweisung den zugewiesenen Wert zurück
- `if (array[i] = target)` weist target array[i] zu, dann evaluiert target als boolean (Nicht-Null = true)

**Lösung:**
**Verwenden Sie immer Vergleichs-Operatoren, nicht Zuweisung:**

```java
public int linearSearch(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {  // RICHTIG! Vergleich
            return i;
        }
    }
    return -1;
}
```

**Vergleichs-Operatoren:**
- `==` gleich
- `!=` nicht gleich
- `<` kleiner als
- `>` größer als
- `<=` kleiner oder gleich
- `>=` größer oder gleich

**Verwenden Sie niemals `=` in Bedingungen:**
```java
// FALSCH
if (x = 5) { ... }     // Zuweisung, nicht Vergleich!

// RICHTIG
if (x == 5) { ... }    // Vergleich
```

**Anmerkung:** Einige Sprachen erlauben Zuweisung in Bedingungen (wie C), aber in Java verursacht dies typischerweise einen Compiler-Fehler, wenn nicht zu boolean zugewiesen wird. Vermeiden Sie das Muster ganz um Verwirrung zu vermeiden.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Integration mit vorherigen Lektionen

Such-Algorithmen integrieren Konzepte aus ALLEN vorherigen Lektionen:

### Integration mit Lektion 1: Variablen und Datentypen

**Verwendete Konzepte:**
- Integer-Variablen für Indizes (`low`, `high`, `mid`, `i`)
- Boolean-Flags zur Verfolgung (`found`)
- Variablenbenennung-Konventionen (camelCase)
- Sentinel-Werte (`-1` für nicht gefunden)

**Beispiel:**
```java
int low = 0;              // Lektion 1: Integer-Variable
int high = array.length - 1;
boolean found = false;    // Lektion 1: Boolean-Flag
int result = -1;          // Lektion 1: Sentinel-Wert
```

### Integration mit Lektion 2: Bedingungen und Entscheidungsfindung

**Verwendete Konzepte:**
- Vergleichs-Operatoren (`==`, `<`, `>`)
- If-else-Logik für Algorithmus-Auswahl
- Multi-Branch-Bedingungen in binärer Suche
- Boolean-Logik für gefunden/nicht-gefunden-Checks

**Beispiel:**
```java
if (array[mid] == target) {      // Lektion 2: Vergleich
    return mid;
} else if (array[mid] < target) { // Lektion 2: Multi-Branch
    low = mid + 1;
} else {                          // Lektion 2: else-Klausel
    high = mid - 1;
}
```

**Algorithmus-Auswahl (Lektion 2-Integration):**
```java
if (isSorted) {               // Lektion 2: bedingte Entscheidung
    return binarySearch(array, target);
} else {
    return linearSearch(array, target);
}
```

### Integration mit Lektion 3: Schleifen und Iteration

**Verwendete Konzepte:**
- For-Schleifen für lineare Such-Durchlauf
- While-Schleifen für binäre Such-Grenzen
- Schleifenbedingungen und Beendigung
- Break-Anweisung für vorzeitige Beendigung

**Beispiel (Lineare Suche mit For-Schleife):**
```java
for (int i = 0; i < array.length; i++) {  // Lektion 3: for-Schleife
    if (array[i] == target) {
        return i;
        // Könnte hier break verwenden (Lektion 3-Konzept)
    }
}
```

**Beispiel (Binäre Suche mit While-Schleife):**
```java
while (low <= high) {  // Lektion 3: while-Schleife mit dynamischer Bedingung
    int mid = (low + high) / 2;
    // Such-Logik...
    // Grenzaktualisierungen ändern low/high, beeinflussen Schleifenbedingung
}
```

### Integration mit Lektion 4: Arrays und Daten-Sammlungen

**Verwendete Konzepte:**
- Array-Deklaration und -Initialisierung
- Array-Indexierung (`array[i]`, `array[mid]`)
- `array.length`-Eigenschaft für Grenzen
- Array-Durchlauf-Muster
- Null-basierte Indizierung

**Beispiel:**
```java
int[] sensorData = {45, 23, 67, 12, 89};  // Lektion 4: Array-Initialisierung

for (int i = 0; i < sensorData.length; i++) {  // Lektion 4: array.length
    if (sensorData[i] == target) {             // Lektion 4: Array-Indexierung
        return i;                               // Lektion 4: Null-basierter Index
    }
}
```

**Lektion 4 Übung 3-Muster wiederverwendet:**
```java
// Lektion 4 lehrte dieses Muster zum Filtern
// Lektion 6 verwendet es für Suche mit Filterung (Übung 4)
int count = 0;
for (int i = 0; i < temperatures.length; i++) {
    if (temperatures[i] > threshold) {  // Filter-Bedingung
        count++;
        // Könnte auch hier nach spezifischen Werten suchen
    }
}
```

### Integration mit Lektion 5: Methoden und Modulare Programmierung

**Verwendete Konzepte:**
- Such-Algorithmen als wiederverwendbare Methoden
- Parameter-Übergabe (Arrays, Zielwerte)
- Rückgabewerte (Index, Boolean, Wert)
- Methoden-Zusammenstellung (Methoden rufen andere Methoden auf)
- Methoden-Dokumentation mit WARUM-Kommentaren

**Beispiel:**
```java
/**
 * Durchsucht Array nach Ziel mit linearer Suche.
 *
 * WARUM das eine Methode ist: Wiederverwendbare Such-Logik     // Lektion 5: WARUM-Kommentare
 *
 * @param array Array zum Durchsuchen                    // Lektion 5: Parameter
 * @param target Zu findender Wert
 * @return Index des Ziels, oder -1 falls nicht gefunden    // Lektion 5: Rückgabewert
 */
public int linearSearch(int[] array, int target) { // Lektion 5: Methoden-Signatur
    // Implementierung...
}
```

**Methoden-Zusammenstellung:**
```java
public int smartSearch(int[] array, int target, boolean isSorted) {
    if (isSorted) {
        return binarySearch(array, target);  // Lektion 5: Methode ruft Methode auf
    } else {
        return linearSearch(array, target);  // Lektion 5: Methode ruft Methode auf
    }
}
```

### Zusammenfassung der Cross-Lesson-Integration

| Lektion | Konzepte verwendet in Suche | Beispiel |
|--------|---------------------------|---------|
| Lektion 1 | Variablen, Typen, Sentinel-Werte | `int mid`, `boolean found`, return `-1` |
| Lektion 2 | Bedingungen, Vergleiche, Logik | `if (array[mid] < target)` |
| Lektion 3 | For-Schleifen, While-Schleifen, break | `for (int i = 0; i < n; i++)` |
| Lektion 4 | Arrays, Indexierung, Länge | `array[i]`, `array.length` |
| Lektion 5 | Methoden, Parameter, Rückgaben | `public int search(int[] array, int target)` |

**Haupterkenntnis:** Such-Algorithmen existieren nicht isoliert. Sie integrieren Konzepte aus jeder vorherigen Lektion, zeigen wie Programmier-Fähigkeiten sich kumulativ aufbauen.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Mars-Missionsszenarien erklärt

Jede Übung verwendet realistische Mars-Basis-Szenarien um die Algorithmen zu kontextualisieren.

### Szenario 1: Rover-Protokoll-Anomalie-Suche (Übung 1 - Lineare Suche)

**Kontext:**
Ihr Rover zeichnet Aktivitätsprotokolle für jeden Sol auf. Ereignisse werden chronologisch protokolliert wie sie geschehen - System-Überprüfungen, Sensorlesungen, Bewegungsaufzeichnungen, Fehlercodes, Wartungsaufgaben.

**Die Herausforderung:**
Mission Control berichtet von einer Kommunikationsstörung um Sol 213. Sie müssen ERROR_CODE_42 in den Protokollen lokalisieren um das Problem zu diagnostizieren.

**Warum Lineare Suche:**
- Protokolle sind nach **Zeit** sortiert (chronologische Reihenfolge)
- Sie suchen nach **Fehlercode**, nicht nach Zeit
- Aus Fehlercode-Perspektive sind die Daten praktisch **unsortiert**
- Müssen jedes Logeintrag sequenziell überprüfen bis ERROR_CODE_42 gefunden ist

**Echte Welt-Parallele:**
Wie das Durchlesen eines Tagebuchs um Erwähnungen einer bestimmten Person zu finden - das Tagebuch ist in Datumsreihenfolge, aber Sie suchen nach Name, daher müssen Sie sequenziell lesen.

**Code-Muster:**
```java
public int findErrorInLogs(int[] errorCodes, int targetError) {
    System.out.println("[SOL 213] Durchsuche Rover-Protokolle nach ERROR_CODE_" + targetError);

    for (int i = 0; i < errorCodes.length; i++) {
        if (errorCodes[i] == targetError) {
            System.out.println("[SOL 213] Gefunden bei Logeintrag " + i);
            return i;
        }
    }

    System.out.println("[SOL 213] Fehlercode nicht in Protokollen gefunden");
    return -1;
}
```

---

### Szenario 2: Ressourcen-Koordinaten-Nachschlag (Übung 2 - Binäre Suche)

**Kontext:**
Die Mars-Basis führt ein Versorgungsmanifest mit 10.000+ Ressourcen-Caches der über die Marsoberfläche verstreut sind. Jeder Cache hat eine einzigartige Ressourcen-ID-Nummer. Das Manifest ist nach ID sortiert für effiziente Suche.

**Die Herausforderung:**
Ein Rover benötigt Vorräte und fordert Ressourcen-ID 5847 an. Sie müssen schnell deren Koordinaten lokalisieren um den Rover abzusetzen.

**Warum Binäre Suche:**
- Manifest ist nach **Ressourcen-ID** sortiert (aufsteigend)
- Sie suchen nach **Ressourcen-ID** (das sortierte Feld!)
- Datensatz ist groß (10.000+ Elemente)
- Binäre Suche eliminiert die Hälfte der Möglichkeiten bei jedem Schritt
- Etwa 13 Überprüfungen statt 10.000!

**Echte Welt-Parallele:**
Wie das Nachschlagen einer Telefonnummer in einem Telefonbuch (alphabetisch sortiert) - Sie öffnen die Mitte, entscheiden ob Sie früher oder später nachschlagen müssen, und wiederholen.

**Code-Muster:**
```java
public int findResourceByID(int[] sortedResourceIDs, int targetID) {
    System.out.println("[SOL 221] Suche nach Ressourcen-ID " + targetID);

    int low = 0;
    int high = sortedResourceIDs.length - 1;
    int iteration = 0;

    while (low <= high) {
        iteration++;
        int mid = (low + high) / 2;

        System.out.println("  Iteration " + iteration + ": überprüfe Index " + mid +
                           ", ID " + sortedResourceIDs[mid]);

        if (sortedResourceIDs[mid] == targetID) {
            System.out.println("[SOL 221] Gefunden bei Index " + mid +
                               " nach " + iteration + " Iterationen");
            return mid;
        }
        else if (sortedResourceIDs[mid] < targetID) {
            low = mid + 1;
        }
        else {
            high = mid - 1;
        }
    }

    System.out.println("[SOL 221] Ressourcen-ID nicht gefunden");
    return -1;
}
```

---

### Szenario 3: Ausrüstungs-Verfolgungssystem (Übung 3 - Algorithmus-Auswahl)

**Kontext:**
Die Ausrüstungs-Datenbank verfolgt Tausende von Elementen in der gesamten Basis. Jedes Element hat mehrere Attribute:
- Ausrüstungs-ID: **Sortiert** (numerische IDs sequenziell zugewiesen)
- Ausrüstungsname: **Unsortiert** (Namen wie "Atmospheric Processor", "Drill Bit", etc.)
- Standort: **Unsortiert** (Elemente werden häufig bewegt)

**Die Herausforderung:**
Verschiedene Such-Abfragen erfordern verschiedene Algorithmen:
- Nach ID suchen → Verwenden Sie binäre Suche (IDs sind sortiert)
- Nach Name suchen → Verwenden Sie lineare Suche (Namen sind unsortiert)
- Intelligente Suche → Wählen Sie Algorithmus basierend auf welches Feld Sie durchsuchen

**Warum das wichtig ist:**
- Gleicher Datensatz, verschiedene Perspektiven
- Algorithmus-Wahl hängt davon ab **welches Feld** Sie durchsuchen
- Müssen Daten-Charakteristiken für jeden Abfragetyp verstehen

**Code-Muster:**
```java
// Ausrüstungs-IDs sind sortiert → binäre Suche
public int searchByID(int[] sortedIDs, int targetID) {
    System.out.println("[SOL 234] Nach ID suchen (verwende BINÄRE Suche - Daten sind sortiert)");
    return binarySearch(sortedIDs, targetID);
}

// Ausrüstungsnamen sind unsortiert → lineare Suche
public int searchByName(String[] names, String targetName) {
    System.out.println("[SOL 234] Nach Name suchen (verwende LINEARE Suche - Daten sind unsortiert)");
    return linearSearchString(names, targetName);
}

// Intelligente Suche mit bedingter Logik
public int smartSearch(int[] array, int target, boolean isSorted) {
    if (isSorted) {
        System.out.println("[SOL 234] Daten sind SORTIERT → verwende BINÄRE Suche");
        return binarySearch(array, target);
    } else {
        System.out.println("[SOL 234] Daten sind UNSORTIERT → verwende LINEARE Suche");
        return linearSearch(array, target);
    }
}
```

**Echte Welt-Parallele:**
Wie eine Bibliotheks-Datenbank - nach ISBN suchen (sortiert, schnelle Suche) vs nach Thema suchen (unsortiert, muss alle Bücher überprüfen).

---

### Szenario 4: Umwelt-Überwachungssystem (Übung 4 - Multi-Array-Suche)

**Kontext:**
Das Umwelt-Überwachungssystem verfolgt drei kritische Metriken über 100 Sols:
- Temperaturlesungen (°C)
- Strahlungspegel (mSv/h)
- Stromverbrauch (kWh)

Alle drei Arrays sind chronologisch nach Sol sortiert.

**Die Herausforderung:**
Bauen Sie ein umfassendes Such-Werkzeug um zu:
1. Den ersten Sol finden wo Temperatur -20°C überschreitet
2. **Alle** Sols mit Strahlung-Spitzen über 0,5 mSv/h finden
3. Sols mit Stromverbrauch unter 500 kWh finden
4. Umwelt-Bericht generieren der alle Ergebnisse kombiniert
5. **Erweiterung:** Sols finden wo ALLE DREI Lesungen innerhalb sicherer Bereiche sind

**Warum das komplex ist:**
- Suche über **mehrere Arrays** (Koordination erforderlich)
- Kombinieren von **Suche mit Filterung** (finde alle Treffer, nicht nur ersten)
- **Offenes Design** (Student bestimmt Ansatz)
- **Kreative Synthese** aller Konzepte aus Lektionen 1-6

**Muster-Beispiele:**

**Finde erstes Vorkommen:**
```java
public int findFirstTemperatureAbove(double[] temps, double threshold) {
    System.out.println("[SOL 249] Suche nach ersten Sol mit Temp > " + threshold + "°C");

    for (int i = 0; i < temps.length; i++) {
        if (temps[i] > threshold) {
            System.out.println("[SOL 249] Gefunden bei Sol " + i + ": " + temps[i] + "°C");
            return i;
        }
    }

    return -1;
}
```

**Finde alle Vorkommen (Filterung + Suche):**
```java
public void findAllRadiationSpikes(double[] radiation, double threshold) {
    System.out.println("[SOL 249] Suche nach ALLEN Strahlung-Spitzen > " + threshold + " mSv/h");

    int count = 0;
    for (int i = 0; i < radiation.length; i++) {
        if (radiation[i] > threshold) {
            System.out.println("  Sol " + i + ": " + radiation[i] + " mSv/h");
            count++;
        }
    }

    System.out.println("[SOL 249] Gesamt Spitzen erkannt: " + count);
}
```

**Koordinierte Multi-Array-Suche (Erweiterungs-Herausforderung):**
```java
public void findSafeSols(double[] temps, double[] radiation, double[] power) {
    System.out.println("[SOL 253] Finde Sols wo ALLE Lesungen sicher sind");

    int safeCount = 0;
    for (int i = 0; i < temps.length; i++) {
        // Überprüfe ob ALLE DREI Bedingungen erfüllt sind
        boolean tempSafe = (temps[i] >= -30 && temps[i] <= -10);
        boolean radiationSafe = (radiation[i] < 0.5);
        boolean powerSafe = (power[i] >= 500);

        if (tempSafe && radiationSafe && powerSafe) {
            System.out.println("  Sol " + i + " ist SICHER");
            safeCount++;
        }
    }

    System.out.println("[SOL 253] Gesamt sichere Sols: " + safeCount);
}
```

**Echte Welt-Parallele:**
Wie die Analyse von Wetterdaten über mehrere Sensoren um Muster und Anomalien zu identifizieren - muss Informationen aus mehreren Quellen koordinieren.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Schritt-für-Schritt-Algorithmus-Verfolgung

Lassen Sie uns beide Algorithmen Schritt-für-Schritt durchgehen um genau zu sehen wie sie funktionieren.

### Lineare Suche-Verfolgung

**Array:** `[45, 23, 67, 12, 89, 34, 56, 78, 90, 21]`
**Ziel:** `56`

```
[SOL 213] Starten Lineare Suche nach 56

Schritt 1: Überprüfe Index 0
  array[0] = 45
  45 == 56? Nein
  Fortfahren zum nächsten Element

Schritt 2: Überprüfe Index 1
  array[1] = 23
  23 == 56? Nein
  Fortfahren zum nächsten Element

Schritt 3: Überprüfe Index 2
  array[2] = 67
  67 == 56? Nein
  Fortfahren zum nächsten Element

Schritt 4: Überprüfe Index 3
  array[3] = 12
  12 == 56? Nein
  Fortfahren zum nächsten Element

Schritt 5: Überprüfe Index 4
  array[4] = 89
  89 == 56? Nein
  Fortfahren zum nächsten Element

Schritt 6: Überprüfe Index 5
  array[5] = 34
  34 == 56? Nein
  Fortfahren zum nächsten Element

Schritt 7: Überprüfe Index 6
  array[6] = 56
  56 == 56? JA! GEFUNDEN!
  Gebe Index 6 zurück

[SOL 213] Ergebnis: Gefunden bei Index 6
[SOL 213] Gesamt Überprüfungen: 7 von 10 Elementen
```

**Hauptbeobachtungen:**
- Überprüfte 7 Elemente vor dem Finden des Ziels
- Wenn Ziel bei Index 9 war, würden 10 Überprüfungen benötigt
- Wenn Ziel nicht im Array, würden alle 10 Elemente überprüft
- Leistung: O(n) - Überprüfungen wachsen linear mit Array-Größe

---

### Binäre Suche-Verfolgung

**Array:** `[12, 21, 23, 34, 45, 56, 67, 78, 89, 90]` (SORTIERT!)
**Ziel:** `56`

```
[SOL 221] Starten Binäre Suche nach 56
Array ist sortiert: [12, 21, 23, 34, 45, 56, 67, 78, 89, 90]

Initialer Zustand:
  low = 0 (Index des ersten Elements)
  high = 9 (Index des letzten Elements)
  Suchbereich: [12, 21, 23, 34, 45, 56, 67, 78, 89, 90]

Iteration 1:
  low = 0, high = 9
  mid = (0 + 9) / 2 = 4
  array[mid] = array[4] = 45

  Vergleich: 45 vs 56
  45 < 56 → Ziel ist in OBERER Hälfte
  Aktualisierung: low = mid + 1 = 5
  Neuer Suchbereich: [56, 67, 78, 89, 90]

Iteration 2:
  low = 5, high = 9
  mid = (5 + 9) / 2 = 7
  array[mid] = array[7] = 78

  Vergleich: 78 vs 56
  78 > 56 → Ziel ist in UNTERER Hälfte
  Aktualisierung: high = mid - 1 = 6
  Neuer Suchbereich: [56, 67]

Iteration 3:
  low = 5, high = 6
  mid = (5 + 6) / 2 = 5
  array[mid] = array[5] = 56

  Vergleich: 56 vs 56
  56 == 56 → GEFUNDEN!
  Gebe Index 5 zurück

[SOL 221] Ergebnis: Gefunden bei Index 5
[SOL 221] Gesamt Iterationen: 3
[SOL 221] Eliminierte Elemente: 1. Überprüfung (5), 2. Überprüfung (4), 3. Überprüfung (0)
[SOL 221] Effizienz: 3 Überprüfungen statt 7 mit linearer Suche!
```

**Hauptbeobachtungen:**
- Nur 3 Iterationen um Ziel zu finden (vs 7 mit linearer Suche)
- Jede Iteration eliminierte etwa die Hälfte der verbleibenden Elemente
- Wenn Array 10.000 Elemente hatte, würde binäre Suche immer noch nur etwa 13 Überprüfungen benötigen!
- Leistung: O(log n) - Überprüfungen wachsen logarithmisch mit Array-Größe

---

### Binäre Suche-Verfolgung (Nicht-Gefunden-Fall)

**Array:** `[12, 21, 23, 34, 45, 56, 67, 78, 89, 90]` (SORTIERT!)
**Ziel:** `50` (nicht im Array)

```
[SOL 221] Starten Binäre Suche nach 50
Array ist sortiert: [12, 21, 23, 34, 45, 56, 67, 78, 89, 90]

Iteration 1:
  low = 0, high = 9
  mid = 4, array[mid] = 45
  45 < 50 → low = 5

Iteration 2:
  low = 5, high = 9
  mid = 7, array[mid] = 78
  78 > 50 → high = 6

Iteration 3:
  low = 5, high = 6
  mid = 5, array[mid] = 56
  56 > 50 → high = 4

Iteration 4:
  low = 5, high = 4
  Bedingung: low <= high?
  5 <= 4? NEIN!
  Schleife endet

[SOL 221] Ergebnis: Nicht gefunden (gib -1 zurück)
[SOL 221] Suchbereich erschöpft - 50 ist nicht im Array
```

**Hauptbeobachtung:** Schleife endet wenn `low > high`, zeigt dass keine Elemente mehr zu überprüfen sind.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Grenzfälle und deren Behandlung

### Grenzfall 1: Leeres Array

**Scenario:**
```java
int[] emptyArray = {};  // Length is 0
int result = linearSearch(emptyArray, 42);
```

**How Handled:**

**Linear Search:**
```java
for (int i = 0; i < emptyArray.length; i++) {  // emptyArray.length = 0
    // Loop body never executes because 0 < 0 is false
}
return -1;  // Returns "not found"
```

**Binary Search:**
```java
int low = 0;
int high = emptyArray.length - 1;  // high = -1
while (low <= high) {  // 0 <= -1 is false
    // Loop body never executes
}
return -1;  // Returns "not found"
```

**Conclusion:** Both algorithms gracefully handle empty arrays and correctly return -1 (not found).

---

### Grenzfall 2: Single-Element Array

**Scenario:**
```java
int[] singleElement = {42};
```

**Test Case 1: Target in array**
```java
int result = linearSearch(singleElement, 42);
```

**Linear Search:**
```
Iteration 1: i=0
  array[0] = 42
  42 == 42? YES
  Return 0 ✓
```

**Binary Search:**
```
Iteration 1:
  low = 0, high = 0
  mid = (0 + 0) / 2 = 0
  array[0] = 42
  42 == 42? YES
  Return 0 ✓
```

**Test Case 2: Target not in array**
```java
int result = linearSearch(singleElement, 99);
```

**Linear Search:**
```
Iteration 1: i=0
  array[0] = 42
  42 == 99? NO
Loop ends
Return -1 ✓
```

**Binary Search:**
```
Iteration 1:
  low = 0, high = 0
  mid = 0
  array[0] = 42
  42 < 99? YES
  low = mid + 1 = 1
Now low=1, high=0, so low > high
Loop ends
Return -1 ✓
```

**Conclusion:** Both algorithms handle single-element arrays correctly.

---

### Grenzfall 3: Target at First Position (Index 0)

**Scenario:**
```java
int[] data = {5, 12, 23, 34, 45, 56, 67, 78, 89};
int result = search(data, 5);  // Target at index 0
```

**Linear Search:**
```
Iteration 1: i=0
  array[0] = 5
  5 == 5? YES
  Return 0 immediately ✓
```

**Binary Search:**
```
Iteration 1:
  low = 0, high = 8
  mid = 4
  array[4] = 45
  45 > 5? YES
  high = 3

Iteration 2:
  low = 0, high = 3
  mid = 1
  array[1] = 12
  12 > 5? YES
  high = 0

Iteration 3:
  low = 0, high = 0
  mid = 0
  array[0] = 5
  5 == 5? YES
  Return 0 ✓
```

**Conclusion:** Both algorithms correctly find target at first position. Linear search is optimal here (1 check vs 3).

---

### Grenzfall 4: Target at Last Position

**Scenario:**
```java
int[] data = {5, 12, 23, 34, 45, 56, 67, 78, 89};
int result = search(data, 89);  // Target at last index (8)
```

**Linear Search:**
```
Checks indices 0, 1, 2, 3, 4, 5, 6, 7, 8
Returns 8 after checking all 9 elements
Worst case for linear search
```

**Binary Search:**
```
Iteration 1: mid=4, array[4]=45, 45<89 → low=5
Iteration 2: mid=6, array[6]=67, 67<89 → low=7
Iteration 3: mid=7, array[7]=78, 78<89 → low=8
Iteration 4: mid=8, array[8]=89, 89==89 → Return 8
Only 4 checks! Much better than linear search
```

**Conclusion:** Binary search significantly better when target is at end of large array.

---

### Grenzfall 5: Multiple Occurrences of Target

**Scenario:**
```java
int[] data = {5, 12, 23, 23, 23, 45, 56, 67, 89};
int result = search(data, 23);  // Three occurrences at indices 2, 3, 4
```

**Linear Search:**
```
Returns index 2 (first occurrence from left)
Consistent behavior: always returns leftmost match
```

**Binary Search:**
```
May return index 2, 3, or 4 depending on mid-point calculations
Not guaranteed to return leftmost match
Returns whichever occurrence it finds first
```

**Conclusion:** If you need the **first** occurrence, use linear search. If you just need **any** occurrence, binary search is fine.

**To find ALL occurrences:**
```java
public void findAllOccurrences(int[] array, int target) {
    for (int i = 0; i < array.length; i++) {
        if (array[i] == target) {
            System.out.println("Found at index " + i);
        }
    }
}
// Must use linear search to check every element
```

---

### Grenzfall 6: Array with All Same Values

**Scenario:**
```java
int[] allSame = {7, 7, 7, 7, 7, 7, 7, 7, 7, 7};
int result = search(allSame, 7);
```

**Linear Search:**
```
Iteration 1: array[0] = 7, 7 == 7? YES
Returns 0 immediately (first element)
```

**Binary Search:**
```
Iteration 1:
  mid = 4
  array[4] = 7
  7 == 7? YES
Returns 4 (middle element)
```

**Searching for value not in array:**
```java
int result = search(allSame, 99);
```
Both algorithms correctly return -1 (not found).

---

### Grenzfall 7: Target at Boundary (Just Inside Array Range)

**Scenario (Binary Search):**
```java
int[] sorted = {10, 20, 30, 40, 50};
```

**Boundary Test 1:** Target = 10 (minimum value)
```
Binary search navigates to first element
Returns 0 ✓
```

**Boundary Test 2:** Target = 50 (maximum value)
```
Binary search navigates to last element
Returns 4 ✓
```

**Boundary Test 3:** Target = 9 (just below minimum)
```
Binary search exhausts left side
Returns -1 ✓
```

**Boundary Test 4:** Target = 51 (just above maximum)
```
Binary search exhausts right side
Returns -1 ✓
```

**Conclusion:** Binary search correctly handles boundary conditions without off-by-one errors (if implemented correctly with `mid + 1` and `mid - 1`).

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Glossar der Begriffe

### Algorithmus
A step-by-step procedure for solving a problem or performing a task. Searching algorithms are procedures for finding items in data collections.

### Array
A data structure storing a collection of elements (values) accessible by index. Arrays in this lesson are one-dimensional with zero-based indexing.

### Binäre Suche
A searching algorithm that works on **sorted** arrays by repeatedly dividing the search space in half. Eliminates half the possibilities each iteration.

### Grenze
In binary search, the `low` and `high` indices that define the current search space. Updated each iteration to shrink the search space.

### Vergleich
Checking whether two values are equal, less than, or greater than each other using operators like `==`, `<`, `>`.

### Divide-and-Conquer
An algorithm design strategy that breaks a problem into smaller subproblems. Binary search uses this by dividing the search space in half each iteration.

### Grenzfall
An unusual or extreme situation that might cause an algorithm to fail. Examples: empty array, single element, target at boundaries.

### Index
The position of an element in an array. Arrays use zero-based indexing: first element is at index 0, second at index 1, etc.

### Lineare Suche
A simple searching algorithm that checks each element sequentially from start to end. Works on any data (sorted or unsorted).

### Logarithmus (log)
The inverse of exponentiation. log₂(1000) ≈ 10 means 2^10 ≈ 1000. Binary search's performance is logarithmic.

### Mittelpunkt
In binary search, the middle element of the current search space, calculated as `mid = (low + high) / 2`.

### O(n) Notation
"Big O of n" - describes algorithms whose time grows linearly with input size. Linear search is O(n).

### O(log n) Notation
"Big O of log n" - describes algorithms whose time grows logarithmically with input size. Binary search is O(log n).

### Return Pattern
The way a search method returns its result: index-based (return position), boolean (return true/false), or value (return item itself).

### Sentinel Value
A special value indicating a particular condition. In searching, -1 is commonly used as a sentinel for "not found" because -1 is not a valid array index.

### Sequential Search
Another name for linear search - checking elements in sequence, one after another.

### Sorted Array
An array where elements are arranged in order (ascending or descending). Required for binary search to work correctly.

### Time Complexity
A measure of how an algorithm's running time grows as input size increases. Linear search: O(n), Binary search: O(log n).

### Traversal
The process of visiting each element in a data structure. Linear search traverses the array from start to end.

### Unsorted Array
An array where elements are not in any particular order. Binary search does not work on unsorted arrays; use linear search instead.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Vorausverweise

### Lektion 7: Sortier-Algorithmen

**Was Sie lernen werden:**
- How to transform unsorted data into sorted data
- Multiple sorting algorithms (Bubble Sort, Selection Sort, Insertion Sort)
- Performance comparison between sorting algorithms
- When to use which sorting algorithm

**Warum es wichtig ist:**
- Binary search requires sorted data
- Sorting + binary search is a powerful combination
- Once you master sorting, you can prepare any data for efficient searching
- Many real-world problems require both sorting and searching

**Vorschau:**
```
Unsorted data → [Lesson 7: Sort] → Sorted data → [Lesson 6: Binary Search] → Found!
```

**Connection:**
Exercise 2 demonstrates that binary search fails on unsorted data. Lesson 7 teaches you how to fix that by sorting first!

---

### Lektion 8: Rekursion

**Was Sie lernen werden:**
- Recursive function calls (functions calling themselves)
- Base cases and recursive cases
- Recursive implementations of algorithms
- When to use recursion vs iteration

**Warum es wichtig ist:**
- Binary search can be implemented recursively
- Recursion provides elegant solutions for divide-and-conquer algorithms
- Many advanced algorithms use recursion

**Preview (Recursive Binary Search):**
```java
public int binarySearchRecursive(int[] array, int target, int low, int high) {
    if (low > high) {
        return -1;  // Base case: not found
    }

    int mid = (low + high) / 2;

    if (array[mid] == target) {
        return mid;  // Base case: found
    } else if (array[mid] < target) {
        return binarySearchRecursive(array, target, mid + 1, high);  // Recursive call
    } else {
        return binarySearchRecursive(array, target, low, mid - 1);   // Recursive call
    }
}
```

---

### Lektion 9: Objektorientierte Programmierung

**Was Sie lernen werden:**
- Creating classes and objects
- Encapsulation and data hiding
- Methods operating on object data
- Reusable components

**Warum es wichtig ist:**
- Encapsulate search algorithms in reusable classes
- Search objects with complex properties
- Build sophisticated data structures with built-in search

**Vorschau:**
```java
public class SearchableInventory {
    private Item[] items;

    public Item findByID(int id) {
        // Search for Item object by ID
        // Return the Item object itself (Pattern 3)
    }

    public Item findByName(String name) {
        // Search for Item object by name
        // Return the Item object itself
    }
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Fazit

You've learned the fundamentals of searching algorithms:
- **Linear search** for any data, checking each element sequentially
- **Binary search** for sorted data, eliminating half the possibilities each step
- **Algorithm selection** based on data characteristics
- **Three return patterns** with different use cases
- **Integration** with all previous lesson concepts

**Key Takeaways:**
1. Binary search is dramatically faster than linear search for large sorted datasets
2. Binary search **requires** sorted data to work correctly
3. The best algorithm depends on your data and usage patterns, not just raw speed
4. Searching integrates arrays, loops, conditionals, methods, and decision-making
5. Edge cases must be handled explicitly (not found, empty arrays, boundaries)

**You're Now Ready For:**
- Lesson 7: Sorting Algorithms (create sorted data for binary search)
- Real-world programming challenges involving data lookup
- More advanced data structures and algorithms

**Practice Exercises:**
- Complete all 4 exercises in order
- Experiment with different array sizes and target values
- Trace both algorithms by hand to understand their mechanics
- Build your multi-array search tool (Exercise 4)

**Mars Mission Status:**
You now have the tools to efficiently manage and search through the massive amounts of data generated by Mars base operations. Whether locating supplies, analyzing sensor readings, or tracking equipment, you can choose and implement the right search algorithm for the job.

**Sol 253: Mission Milestone Achieved** ✓

================================================================================
                       MARS MISSION PROGRAMMING ACADEMY
                          Lesson 6: Searching Algorithms
                  "Finding Order in the Martian Data Landscape"
================================================================================

---
