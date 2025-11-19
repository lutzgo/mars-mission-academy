# Lektion 4: Arrays und Datensammlungen

================================================================================
     MARS-MISSION-PROGRAMMIERAKADEMIE - LEKTION 04: ARRAYS
================================================================================
        [o==o]              SOL 131-171 (41 SOLS)
================================================================================

## Mars-Mission-Programmierakademie

**Missionsphase:** Sol 131-171 (41 Sols)
**Kernkonzept:** Arrays - Speicherung und Verarbeitung von Sammlungen verwandter Daten
**Integration:** Kombiniert Variablen, Bedingungen, Schleifen und führt Arrays ein
**Geschätzte Zeit:** 4-6 Stunden

---

## Inhaltsverzeichnis

1. [Lektionsüberblick und Lernziele](#1-lektionsüberblick-und-lernziele)
2. [Array-Grundlagen](#2-array-grundlagen)
3. [Array-Deklaration und -Initialisierung](#3-array-deklaration-und--initialisierung)
4. [Array-Zugriff und -Eigenschaften](#4-array-zugriff-und--eigenschaften)
5. [Array-Durchlaufmethoden](#5-array-durchlaufmethoden)
6. [Häufige Array-Operationen](#6-häufige-array-operationen)
7. [Akkumulator-Muster mit Arrays](#7-akkumulator-muster-mit-arrays)
8. [Parallele Arrays](#8-parallele-arrays)
9. [2D-Arrays-Einführung](#9-2d-arrays-einführung)
10. [Integration mit vorherigen Lektionen](#10-integration-mit-vorherigen-lektionen)
11. [Häufige Array-Fallstricke](#11-häufige-array-fallstricke)
12. [Übungsbeschreibungen](#12-übungsbeschreibungen)
13. [Reflexionsfragen](#13-reflexionsfragen)
14. [Zusätzliche Herausforderungen](#14-zusätzliche-herausforderungen)
15. [Sol-Nummerierungs-Referenz](#15-sol-nummerierungs-referenz)
16. [Glossar der Array-Begriffe](#16-glossar-der-array-begriffe)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 1. Lektionsüberblick und Lernziele

### Warum Arrays?

Stell dir vor, du musst Temperaturmessungen für eine Woche von Mars-Sols verfolgen. Ohne Arrays:

```java
double temp1 = -42,5;
double temp2 = -38,7;
double temp3 = -45,2;
double temp4 = -40,1;
double temp5 = -43,8;
double temp6 = -39,5;
double temp7 = -41,2;
```

Das ist mühsam, fehleranfällig und skaliert nicht. Was, wenn du 100 Sols bräuchtest? 1000?

**Mit Arrays:**

```java
double[] temperatures = {-42,5, -38,7, -45,2, -40,1, -43,8, -39,5, -41,2};
```

Eine Variable, alle Daten organisiert!

### Lernziele

Am Ende dieser Lektion wirst du in der Lage sein:

1. **1D-Arrays deklarieren und initialisieren** unter Verwendung mehrerer Syntaxformen
2. **Auf Array-Elemente zugreifen** mit Indexnotation und korrekter Grenzprüfung
3. **Arrays durchlaufen** mit sowohl Standard-for-Schleifen als auch erweiterten for-each-Schleifen
4. **array.length-Eigenschaft korrekt anwenden** (ohne Klammern)
5. **Häufige Array-Operationen implementieren**: Min/Max finden, Durchschnitt berechnen, suchen, zählen
6. **Das Akkumulator-Muster verwenden** mit Arrays (Verstärkung aus Lektion 3)
7. **Mit parallelen Arrays arbeiten** (mehrere verwandte Arrays)
8. **Arrays mit Bedingungen integrieren** (aus Lektion 2) zum Filtern und Kategorisieren
9. **Arrays mit Schleifen integrieren** (aus Lektion 3) zum Durchlaufen und Verarbeiten
10. **Häufige Array-Fallstricke verstehen und vermeiden** (7 Fallstricke explizit behandelt)
11. **Standard-for vs. for-each-Schleifen erklären** (Verständnis der Kompromisse demonstrieren)
12. **Mit 2D-Arrays arbeiten** für gitterbasierte Daten (grundlegende Einführung in Übung 4)
13. **ArrayIndexOutOfBoundsException debuggen** und verwandte Fehler

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 2. Array-Grundlagen

### Was ist ein Array?

Ein **Array** ist ein Container, der eine feste Anzahl von Werten eines einzigen Typs enthält. Stell es dir als eine Reihe nummerierter Boxen vor, wo jede Box einen Wert enthält.

**Hauptmerkmale:**

- **Feste Größe:** Einmal erstellt, kann die Array-Größe nicht geändert werden
- **Gleicher Typ:** Alle Elemente müssen vom selben Datentyp sein
- **Indizierter Zugriff:** Zugriff auf Elemente über Positionsnummer (Index)
- **Nullbasiert:** Erstes Element ist bei Index 0, nicht 1!


[ASCII-Diagramm-Beschreibung: Array zeigt zusammenhängendes Speicherlayout mit Speicheradressen, Indizes und Werten, das demonstriert, wie Arrays Daten sequenziell im Speicher speichern.]

Speicher:  0x100  0x108  0x110  0x118  0x120
        +------+------+------+------+------+
Wert:   | -42,5| -38,7| -45,2| -40,1| -43,8|
        +------+------+------+------+------+
Index:     0      1      2      3      4
        temperatures[0] bis temperatures[4]

**Beschriftung:** Arrays speichern Elemente in zusammenhängenden Speicherorten und ermöglichen schnellen indexbasierten Zugriff. Die gezeigten Speicheradressen sind konzeptionell.


### Warum Arrays verwenden?

**Problem:** 7 Tage Temperaturmessungen verfolgen

**Ohne Arrays (SCHLECHT):**
```java
double day1 = -42,5;
double day2 = -38,7;
// ... 5 weitere Variablen
// Wie berechnet man den Durchschnitt? Addiere sie alle einzeln!
```

**Mit Arrays (GUT):**
```java
double[] temperatures = {-42,5, -38,7, -45,2, -40,1, -43,8, -39,5, -41,2};
// Kann einfach durch alle Werte schleifen!
for (int i = 0; i < temperatures.length; i++) {
    // Verarbeite jede Temperatur
}
```

**Vorteile:**
- Einzelner Variablenname für Sammlung
- Einfach durch alle Werte zu schleifen
- Skalierbar (funktioniert für 7 oder 700 Werte)
- Organisierter und wartbarer Code

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 3. Array-Deklaration und -Initialisierung

### Drei Initialisierungsmuster

Java bietet drei Möglichkeiten, Arrays zu erstellen und zu initialisieren. Jede hat ihren Anwendungsfall.

#### Muster 1: Literal-Initialisierer (Komfortform)

**Wann zu verwenden:** Du kennst alle Werte im Voraus

```java
double[] temperatures = {-42,5, -38,7, -45,2, -40,1, -43,8, -39,5, -41,2};
```

**Wie es funktioniert:**
- Deklariere Array und gib Werte in geschweiften Klammern an
- Java ermittelt automatisch die Größe (hier 7 Elemente)
- Werte werden den Indizes 0-6 zugewiesen

**Beispiel:**
```java
String[] crewMembers = {"Kommandant", "Pilot", "Ingenieur", "Wissenschaftler"};
// Array hat 4 Elemente bei Indizes 0-3
```

#### Muster 2: Deklarieren, dann in Schleife füllen (PRIMÄRES MUSTER)

**Wann zu verwenden:** Dynamische Daten, Berechnungen, am flexibelsten

```java
double[] temperatures = new double[7];  // Erstelle Array der Größe 7
for (int i = 0; i < temperatures.length; i++) {
    temperatures[i] = -45,0 + (i * 1,5);  // Berechne jeden Wert
}
```

**Wie es funktioniert:**
- `new double[7]` erstellt Array mit 7 leeren Slots
- Schleife füllt jeden Slot mit berechneten Werten
- Am flexibelsten - kann Bedingungen, Berechnungen, Eingaben verwenden

**Beispiel:**
```java
int[] fibonacci = new int[10];
fibonacci[0] = 0;
fibonacci[1] = 1;
for (int i = 2; i < fibonacci.length; i++) {
    fibonacci[i] = fibonacci[i-1] + fibonacci[i-2];
}
```

#### Muster 3: Mit Größe deklarieren, später füllen (Explizite Form)

**Wann zu verwenden:** Nullbasierte Indizierung lehren, spärliche Daten

```java
double[] temperatures = new double[7];
temperatures[0] = -42,5;
temperatures[1] = -38,7;
temperatures[2] = -45,2;
// ... usw.
```

**Wie es funktioniert:**
- Erstelle Array mit spezifischer Größe
- Weise Werte spezifischen Indizes explizit zu
- Gut für konzeptionelle Klarheit

### Vergleichstabelle

| Muster | Syntax | Am besten für | Beispiel |
|---------|--------|----------|---------|
| Literal | `{v1, v2, v3}` | Bekannte Werte | Testdaten, Konstanten |
| Schleifen-basiert | `new Typ[Größe]` + Schleife | Dynamische Daten | Berechnungen, Eingabe |
| Explizit | `new Typ[Größe]` + `[i] = v` | Spärliche Daten | Spezifische Indizes |

### Standardwerte

Wenn du ein Array ohne Initialisierung der Werte erstellst, weist Java **Standardwerte** zu:

```java
int[] numbers = new int[5];      // Alle Elemente sind 0
double[] temps = new double[5];  // Alle Elemente sind 0,0
boolean[] flags = new boolean[5]; // Alle Elemente sind false
String[] names = new String[5];  // Alle Elemente sind null
```

+-----------------------------------------------------------------------------+
| WARNUNG: Standardwerte sind KEINE Fehler, aber repräsentieren möglicherweise keine gültigen Daten! |
+-----------------------------------------------------------------------------+

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 4. Array-Zugriff und -Eigenschaften

### Indexbasierter Zugriff

Greife auf Array-Elemente mit **eckiger Klammernotation** zu: `arrayName[index]`

```java
double[] temperatures = {-42,5, -38,7, -45,2, -40,1, -43,8};

double first = temperatures[0];   // -42,5 (erstes Element)
double second = temperatures[1];  // -38,7 (zweites Element)
double last = temperatures[4];    // -43,8 (letztes Element)
```

**Lesen:** `variable = arrayName[index];`
**Schreiben:** `arrayName[index] = wert;`

--- Nullbasierte Indizierung ---------------------------------------------------

### Nullbasierte Indizierung

**Kritisches Konzept:** Arrays beginnen bei 0 zu zählen, nicht bei 1!


[ASCII-Diagramm-Beschreibung: Visuelle Demonstration der nullbasierten Indizierung, die zeigt, warum Arrays bei Index 0 beginnen und das Offset-vom-Start-Konzept erklärt.]

Nullbasierte Indizierung verstehen:
==================================

Denke an Index als "Offset vom Start":

   Index 0 = Kein Offset (erstes Element)
          ↓
        +------+------+------+------+------+
Array:  |erstes|zweites|drittes|viertes|letztes|
        +------+------+------+------+------+
Index:     0      1      2      3      4
           ↑                          ↑
   Erstes Element          Letztes Element (Index 4 für 5 Elemente)

**Beschriftung:** Nullbasierte Indizierung bedeutet, dass das erste Element bei Index 0 ist. Für ein Array der Länge N sind gültige Indizes 0 bis N-1.


**Häufiger mentaler Fehler:**
- "5 Elemente bedeutet Indizes 1-5" ❌ FALSCH!
- "5 Elemente bedeutet Indizes 0-4" ✅ RICHTIG!

**Warum nullbasiert?**
Historische Informatikkonvention. Denke an Index als "Offset" vom Anfang:
- Erstes Element: 0 Schritte vom Start
- Zweites Element: 1 Schritt vom Start
- usw.

--- Array-Grenzen -----------------------------------------------------------

### Die array.length-Eigenschaft

Jedes Array hat eine **length-Eigenschaft**, die dir sagt, wie viele Elemente es enthält.

```java
double[] temperatures = {-42,5, -38,7, -45,2, -40,1, -43,8};
int size = temperatures.length;  // 5
```


[ASCII-Diagramm-Beschreibung: Nebeneinanderstellung, die den kritischen Unterschied zwischen array.length (Eigenschaft ohne Klammern) und String.length() (Methode mit Klammern) zeigt.]

KRITISCH: Keine Klammern für Arrays!
====================================

  ARRAYS                        STRINGS
  ------                        -------

  .length                       .length()
  (Eigenschaft)                 (Methode)

  int size =                    String mission = "Mars";
    temps.length;  ✅           int len = mission.length();  ✅

  FALSCH:                       FALSCH:
  temps.length()  ❌            mission.length  ❌
  (FEHLER!)                     (FEHLER!)

**Beschriftung:** Arrays verwenden .length (Eigenschaft), Strings verwenden .length() (Methode). Verwechsle sie nicht!


### Gültiger Indexbereich

Für ein Array der Länge N:
- **Minimaler gültiger Index:** 0
- **Maximaler gültiger Index:** N - 1 (was `array.length - 1` ist)


[ASCII-Diagramm-Beschreibung: Diagramm zeigt gültigen Indexbereich für ein Array der Länge 7, hebt Grenzbedingungen hervor und demonstriert, was ArrayIndexOutOfBoundsException verursacht.]

Array-Grenzen-Demonstration (Array der Länge 7):
===============================================

        +------+------+------+------+------+------+------+
Wert:   | -42,5| -38,7| -45,2| -40,1| -43,8| -39,5| -41,2|
        +------+------+------+------+------+------+------+
Index:     0      1      2      3      4      5      6      [7]
           ↑                                        ↑        ↑
         GÜLTIG                                  GÜLTIG   UNGÜLTIG!
        (erstes)                                 (letztes)

Gültiger Bereich: 0 bis 6 (length - 1)
Ungültiger Zugriff: temps[7]  ❌  ArrayIndexOutOfBoundsException!

**Beschriftung:** Gültige Indizes reichen von 0 bis length-1. Zugriff auf Index 7 in einem 7-Elemente-Array verursacht eine Exception, da das Zählen bei 0 beginnt.


```java
double[] temps = new double[7];  // Länge ist 7

// Gültige Indizes: 0, 1, 2, 3, 4, 5, 6
temps[0] = -42,5;  ✅ Gültig
temps[6] = -41,2;  ✅ Gültig (letztes Element)

// Ungültiger Index:
temps[7] = -40,0;  ❌ ArrayIndexOutOfBoundsException!
```

**Warum ist Index 7 ungültig?** Weil das Zählen bei 0 beginnt, also:
- Index 0 = 1. Element
- Index 6 = 7. Element (letztes)
- Index 7 = existiert nicht!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 5. Array-Durchlaufmethoden

"Durchlaufen" bedeutet, jedes Element im Array zu besuchen, normalerweise um es zu verarbeiten oder anzuzeigen.

### Methode 1: Standard-For-Schleife

**Wann zu verwenden:** Index benötigt, Array modifizieren, Kontrolle benötigt

```java
double[] temperatures = {-42,5, -38,7, -45,2, -40,1, -43,8, -39,5, -41,2};

for (int i = 0; i < temperatures.length; i++) {
    System.out.println("[SOL " + (131 + i) + "] Temperatur: " + temperatures[i]);
}
```

**Muster:**
```java
for (int i = 0; i < arrayName.length; i++) {
    // Verwende arrayName[i] und/oder i
}
```


[ASCII-Diagramm-Beschreibung: Schrittweise Visualisierung, die einen Schleifen-Index zeigt, der sich durch ein Array bewegt, und hervorhebt, wie auf das aktuelle Element bei jeder Iteration zugegriffen wird.]

Array-Durchlauf mit For-Schleife:
==============================

Schritt 1: i = 0                Schritt 2: i = 1
   ↓                               ↓
+------+------+------+      +------+------+------+
| -42,5| -38,7| -45,2|      | -42,5| -38,7| -45,2|
+------+------+------+      +------+------+------+
  [o==o] -->                        [o==o] -->

Verarbeite temps[0]         Verarbeite temps[1]

Schritt 3: i = 2                ...setzt sich fort...
           ↓
+------+------+------+
| -42,5| -38,7| -45,2|
+------+------+------+
              [o==o] -->

Verarbeite temps[2]

**Beschriftung:** Schleifen-Index (i) bewegt sich durch Array-Positionen und greift auf jedes Element nacheinander mit arrayName[i] zu.


**Warum i < array.length verwenden?**
- Schleife läuft, während i 0, 1, 2, ..., length-1 ist
- Stoppt vor Erreichen von length (was außerhalb der Grenzen wäre!)

**Anwendungsfälle:**
- Index für Berechnungen benötigt (wie Sol-Nummer: 131 + i)
- Array-Elemente modifizieren
- Bestimmte Elemente überspringen
- Paralleler Array-Zugriff (gleicher Index in mehreren Arrays)
- Umgekehrtes Durchlaufen

### Methode 2: Erweiterte For-Each-Schleife

**Wann zu verwenden:** Nur Werte benötigt, nur-lesend, sauberere Syntax

```java
double[] temperatures = {-42,5, -38,7, -45,2, -40,1, -43,8, -39,5, -41,2};

for (double temp : temperatures) {
    System.out.println("Temperatur: " + temp);
}
```

**Muster:**
```java
for (datentyp element : arrayName) {
    // Verwende element direkt (kein Index verfügbar)
}
```

**Wie man es liest:** "Für jedes temp in temperatures..."

**Anwendungsfälle:**
- Summe/Durchschnitt berechnen (nur Werte benötigt)
- Nach Wert suchen (Position nicht benötigt)
- Alle Werte ohne Indizes anzeigen
- Jede nur-lesende Operation

**Was du NICHT mit for-each tun kannst:**
- Auf Index/Position zugreifen
- Array-Elemente modifizieren
- Elemente basierend auf Position überspringen
- Mehrere Arrays parallel durchlaufen

--- Schleifen-Vergleich --------------------------------------------------------

### Entscheidungstabelle: Welche Schleife verwenden?


[ASCII-Diagramm-Beschreibung: Vergleichstabelle zeigt, wann Standard-for-Schleife vs. for-each-Schleife für verschiedene Array-Operationen zu verwenden ist.]

For-Schleife vs. For-Each-Schleife-Entscheidungshilfe:
=========================================

Szenario                        Standard-For    For-Each
--------                        ------------    --------
Index für Berechnung benötigt        ✓             ✗
Array-Elemente modifizieren          ✓             ✗
Nur Werte lesen                      ✓         ✓ (sauberer)
Paralleler Array-Zugriff             ✓             ✗
Umgekehrtes Durchlaufen              ✓             ✗
Summe/Durchschnitt berechnen         ✓         ✓ (sauberer)
Elemente nach Position überspringen  ✓             ✗

**Beschriftung:** Wähle Standard-for, wenn du Index oder Modifikation benötigst; wähle for-each für einfache nur-lesende Operationen.


### Vergleichsbeispiel

**Aufgabe:** Temperaturen mit Sol-Nummern anzeigen

```java
// MUSS Standard-for verwenden (Index für Sol-Nummer benötigt)
for (int i = 0; i < temperatures.length; i++) {
    System.out.println("[SOL " + (131 + i) + "] " + temperatures[i]);
}
```

**Aufgabe:** Durchschnittstemperatur berechnen

```java
// Kann for-each verwenden (nur Werte benötigt, sauberer)
double total = 0,0;
for (double temp : temperatures) {
    total += temp;
}
double average = total / temperatures.length;
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 6. Häufige Array-Operationen

### Operation 1: Minimalwert finden

**Muster:**
1. Initialisiere min auf erstes Element (NICHT auf 0!)
2. Durchlaufe verbleibende Elemente
3. Wenn aktuelles Element < min, aktualisiere min


[ASCII-Diagramm-Beschreibung: Schrittweise Visualisierung zeigt den Prozess, den Minimalwert in einem Array zu finden, Vergleiche und Aktualisierungen der min-Variable zu verfolgen.]

Algorithmus zum Finden des Minimalwerts:
================================

Array: [-42,5, -38,7, -45,2, -40,1, -43,8]

Schritt 1: Initialisieren      Schritt 2: Vergleiche i=1    Schritt 3: Vergleiche i=2
min = temps[0] = -42,5       -38,7 < -42,5?             -45,2 < -42,5?
                             NEIN (behalte -42,5)       JA (aktualisiere!)

  +-------+                    +-------+                  +-------+
  | -42,5 | <- min             | -42,5 | <- min           | -45,2 | <- NEUES min
  +-------+                    +-------+                  +-------+
     ↓                            ↓                          ↓
  [-42,5, -38,7, -45,2, ...]  [-42,5, -38,7, -45,2, ...]  [-42,5, -38,7, -45,2, ...]

...setzt Vergleich mit verbleibenden Elementen fort...

Endergebnis: min = -45,2 (kälteste Temperatur)

**Beschriftung:** Initialisiere min auf erstes Element, dann vergleiche mit jedem verbleibenden Element und aktualisiere, wenn ein kleinerer Wert gefunden wird.


```java
double[] temperatures = {-42,5, -38,7, -45,2, -40,1, -43,8};

double minTemp = temperatures[0];  // Beginne mit erstem Element

for (int i = 1; i < temperatures.length; i++) {  // Beginne bei i=1
    if (temperatures[i] < minTemp) {
        minTemp = temperatures[i];
    }
}

System.out.println("Kälteste Temperatur: " + minTemp);  // -45,2
```

**Warum auf temperatures[0] initialisieren?**
- Stellt sicher, dass min ein tatsächlicher Array-Wert ist
- Funktioniert auch wenn alle Werte negativ sind (Initialisierung auf 0 würde nicht funktionieren!)

**Index auch verfolgen:**
```java
double minTemp = temperatures[0];
int minIndex = 0;

for (int i = 1; i < temperatures.length; i++) {
    if (temperatures[i] < minTemp) {
        minTemp = temperatures[i];
        minIndex = i;
    }
}

System.out.println("Kälteste: " + minTemp + " bei Index " + minIndex);
```

### Operation 2: Maximalwert finden

**Muster:** Gleich wie Minimum, aber verwende `>` statt `<`

```java
double maxTemp = temperatures[0];
int maxIndex = 0;

for (int i = 1; i < temperatures.length; i++) {
    if (temperatures[i] > maxTemp) {
        maxTemp = temperatures[i];
        maxIndex = i;
    }
}

System.out.println("Wärmste: " + maxTemp + " bei Index " + maxIndex);
```

### Operation 3: Durchschnitt berechnen

**Muster:** Summiere alle Elemente, dann dividiere durch Anzahl

```java
double[] temperatures = {-42,5, -38,7, -45,2, -40,1, -43,8};

double total = 0,0;
for (int i = 0; i < temperatures.length; i++) {
    total += temperatures[i];
}

double average = total / temperatures.length;
System.out.println("Durchschnitt: " + average);  // -42,06
```

**Mit for-each (sauberer):**
```java
double total = 0,0;
for (double temp : temperatures) {
    total += temp;
}
double average = total / temperatures.length;
```

**Das ist das AKKUMULATOR-MUSTER aus Lektion 3!**
- Initialisiere vor Schleife: `total = 0,0`
- Akkumuliere in Schleife: `total += temp`
- Verwende nach Schleife: `average = total / count`

### Operation 4: Lineare Suche

**Muster:** Finde, ob Wert existiert, optional Position verfolgen


[ASCII-Diagramm-Beschreibung: Lineare Such-Visualisierung zeigt sequenziellen Element-für-Element-Vergleich, bis der Zielwert gefunden oder das Ende erreicht ist.]

Linearer Suchprozess:
=====================

Suche nach: -40,1

Array: [-42,5, -38,7, -45,2, -40,1, -43,8]

Schritt 1:                  Schritt 2:                  Schritt 3:
  ↓                           ↓                           ↓
[-42,5, -38,7, -45,2, -40,1, -43,8]    [-42,5, -38,7, -45,2, -40,1, -43,8]    [-42,5, -38,7, -45,2, -40,1, -43,8]
  ≠ -40,1                       ≠ -40,1                       ≠ -40,1
  Weiter -->                    Weiter -->                    Weiter -->

Schritt 4:
           ↓
[-42,5, -38,7, -45,2, -40,1, -43,8]
                      = -40,1  ✓ GEFUNDEN bei Index 3!

**Beschriftung:** Lineare Suche untersucht jedes Element sequenziell, bis das Ziel gefunden wird oder das Array endet.


```java
double[] temperatures = {-42,5, -38,7, -45,2, -40,1, -43,8};
double searchValue = -40,1;

boolean found = false;
int foundIndex = -1;  // -1 bedeutet "nicht gefunden"

for (int i = 0; i < temperatures.length; i++) {
    if (temperatures[i] == searchValue) {
        found = true;
        foundIndex = i;
        break;  // Suche nach erstem Treffer stoppen
    }
}

if (found) {
    System.out.println("Gefunden " + searchValue + " bei Index " + foundIndex);
} else {
    System.out.println(searchValue + " nicht gefunden");
}
```

**Warum break verwenden?** Effizienz - keine Notwendigkeit weiterzusuchen nach Finden eines Treffers!

### Operation 5: Zählen mit Kriterien

**Muster:** Zähler + bedingte Prüfung

```java
double[] temperatures = {-42,5, -38,7, -45,2, -40,1, -43,8};
int count = 0;

for (int i = 0; i < temperatures.length; i++) {
    if (temperatures[i] < -42,0) {
        count++;
    }
}

System.out.println("Temperaturen unter -42°C: " + count);  // 3
```

**Das kombiniert Arrays mit Bedingungen (Lektion 2)!**

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 7. Akkumulator-Muster mit Arrays

Das **Akkumulator-Muster** aus Lektion 3 ist fundamental für die Array-Verarbeitung!

### Musterstruktur

1. **Initialisiere** Akkumulator vor Schleife
2. **Aktualisiere** Akkumulator in Schleife
3. **Verwende** Akkumulator nach Schleife

### Beispiel: Summe und Durchschnitt

```java
double[] temperatures = {-42,5, -38,7, -45,2, -40,1, -43,8};

// Schritt 1: Initialisieren
double totalTemp = 0,0;

// Schritt 2: In Schleife akkumulieren
for (double temp : temperatures) {
    totalTemp += temp;
}

// Schritt 3: Nach Schleife verwenden
double average = totalTemp / temperatures.length;
System.out.println("Durchschnitt: " + average);
```

### Mehrere Akkumulatoren

Du kannst mehrere Akkumulatoren gleichzeitig verwenden:

```java
double[] temperatures = {-42,5, -38,7, -45,2, -40,1, -43,8};

double totalTemp = 0,0;
int coldCount = 0;     // Anzahl unter -42
int moderateCount = 0; // Anzahl zwischen -42 und -40
int warmCount = 0;     // Anzahl über -40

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
System.out.println("Kalt: " + coldCount + ", Moderat: " + moderateCount + ", Warm: " + warmCount);
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 8. Parallele Arrays

**Parallele Arrays** sind mehrere Arrays, bei denen derselbe Index auf verwandte Daten verweist.

### Konzept

```java
double[] temperatures = {-42,5, -38,7, -45,2};
double[] radiation = {0,25, 0,30, 0,28};

// temperatures[0] und radiation[0] beziehen sich beide auf Sol 131
// temperatures[1] und radiation[1] beziehen sich beide auf Sol 132
// Gleicher Index = gleicher Zeitpunkt!
```


[ASCII-Diagramm-Beschreibung: Parallele Arrays-Diagramm zeigt zwei synchronisierte Arrays, bei denen derselbe Index in jedem Array auf verwandte Daten vom selben Zeitpunkt verweist.]

Parallele Arrays-Synchronisation:
================================

  [===]  Sensor-Paket - Mehrere Messungen pro Sol
  | o |
  |---|
  [___]

Index:           0        1        2
              +--------+--------+--------+
temperatures: | -42,5  | -38,7  | -45,2  |  (Sol 131, 132, 133)
              +--------+--------+--------+
                  ||       ||       ||
                  ||       ||       ||  Gleicher Index = Gleicher Sol
                  \/       \/       \/
              +--------+--------+--------+
radiation:    |  0,25  |  0,30  |  0,28  |  (Sol 131, 132, 133)
              +--------+--------+--------+

**Beschriftung:** Parallele Arrays bewahren Synchronisation: gleicher Index über Arrays hinweg verweist auf verwandte Daten vom selben Beobachtungspunkt.


### Synchronisiertes Durchlaufen

```java
double[] temperatures = {-42,5, -38,7, -45,2};
double[] radiation = {0,25, 0,30, 0,28};

for (int i = 0; i < temperatures.length; i++) {
    System.out.println("[SOL " + (131 + i) + "] Temp: " + temperatures[i] +
                       ", Strahlung: " + radiation[i]);
}
```

**Ausgabe:**
```
[SOL 131] Temp: -42,5, Strahlung: 0,25
[SOL 132] Temp: -38,7, Strahlung: 0,30
[SOL 133] Temp: -45,2, Strahlung: 0,28
```

### Kombinierte Analyse

```java
// Finde Sol mit höchstem kombinierten Sensorwert
double maxCombined = temperatures[0] + radiation[0];
int maxSol = 0;

for (int i = 1; i < temperatures.length; i++) {
    double combined = temperatures[i] + radiation[i];
    if (combined > maxCombined) {
        maxCombined = combined;
        maxSol = i;
    }
}

System.out.println("Höchster kombinierter Wert: Sol " + (131 + maxSol));
```

+-----------------------------------------------------------------------------+
| WARNUNG: Beide Arrays MÜSSEN die gleiche Länge haben für Synchronisation!  |
+-----------------------------------------------------------------------------+

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 9. 2D-Arrays-Einführung

### Was ist ein 2D-Array?

Ein **2D-Array** ist ein Array von Arrays - stell es dir als Gitter oder Tabelle mit Zeilen und Spalten vor.

**1D-Array (Zeile):**
```
[120, 115, 110, 105]
```

**2D-Array (Gitter):**
```
       Spalte 0  Spalte 1  Spalte 2  Spalte 3
Zeile 0:  120    115    110    105
Zeile 1:  125    130    120    115
Zeile 2:  135    140    145    140
```


[ASCII-Diagramm-Beschreibung: 2D-Array-Visualisierung zeigt Gitterstruktur mit beschrifteten Zeilen und Spalten und demonstriert, wie auf Elemente mit Zeilen- und Spaltenindizes zugegriffen wird.]

2D-Array-Struktur (Gelände-Höhen-Gitter):
============================================

              Spaltenindizes
                 ↓  ↓  ↓  ↓
           Sp.: 0  1  2  3
                +--+--+--+--+
Zeile 0:        |120|115|110|105|  ← terrainGrid[0]
                +--+--+--+--+
Zeile 1:        |125|130|120|115|  ← terrainGrid[1]
                +--+--+--+--+
Zeile 2:        |135|140|145|140|  ← terrainGrid[2]
                +--+--+--+--+
                 ↑
              Zeilenindizes

Zugriff: terrainGrid[zeile][spalte]
Beispiel: terrainGrid[1][2] = 120

**Beschriftung:** 2D-Arrays werden mit [zeile][spalte]-Notation zugegriffen. Jede Zeile ist selbst ein Array.


### Deklaration und Initialisierung

```java
// Methode 1: Literal-Initialisierung
int[][] terrainGrid = {
    {120, 115, 110, 105},  // Zeile 0
    {125, 130, 120, 115},  // Zeile 1
    {135, 140, 145, 140}   // Zeile 2
};

// Methode 2: Mit Größe deklarieren, später füllen
int[][] grid = new int[3][4];  // 3 Zeilen, 4 Spalten
grid[0][0] = 120;
grid[0][1] = 115;
// usw.
```

### Zugriff auf Elemente

**Syntax:** `arrayName[zeile][spalte]`

```java
int[][] terrainGrid = {
    {120, 115, 110, 105},
    {125, 130, 120, 115},
    {135, 140, 145, 140}
};

int topLeft = terrainGrid[0][0];      // 120
int topRight = terrainGrid[0][3];     // 105
int bottomRight = terrainGrid[2][3];  // 140
int middleCenter = terrainGrid[1][1]; // 130
```

+-----------------------------------------------------------------------------+
| TIPP: Merke [zeile][spalte] NICHT [spalte][zeile]!                         |
+-----------------------------------------------------------------------------+

### Dimensionen

```java
int numRows = terrainGrid.length;           // 3 (Anzahl Zeilen)
int numCols = terrainGrid[0].length;        // 4 (Anzahl Spalten in Zeile 0)
int totalCells = numRows * numCols;         // 12 (Gesamtzellen)
```

### Verschachtelte Schleifen-Durchlauf

**Muster:**
- **Äußere Schleife:** Verarbeitet jede Zeile
- **Innere Schleife:** Verarbeitet jede Spalte in dieser Zeile

```java
int[][] terrainGrid = {
    {120, 115, 110, 105},
    {125, 130, 120, 115},
    {135, 140, 145, 140}
};

// Alle Elemente anzeigen
for (int row = 0; row < terrainGrid.length; row++) {
    for (int col = 0; col < terrainGrid[row].length; col++) {
        System.out.print(terrainGrid[row][col] + " ");
    }
    System.out.println();  // Neue Zeile nach jeder Zeile
}
```

**Ausgabe:**
```
120 115 110 105
125 130 120 115
135 140 145 140
```

### Maximum in 2D-Array finden

```java
int max = terrainGrid[0][0];
int maxRow = 0;
int maxCol = 0;

for (int row = 0; row < terrainGrid.length; row++) {
    for (int col = 0; col < terrainGrid[row].length; col++) {
        if (terrainGrid[row][col] > max) {
            max = terrainGrid[row][col];
            maxRow = row;
            maxCol = col;
        }
    }
}

System.out.println("Max: " + max + " bei [" + maxRow + "," + maxCol + "]");
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 10. Integration mit vorherigen Lektionen

Arrays existieren nicht isoliert - sie integrieren sich mit allem, was du gelernt hast!

### Integration mit Lektion 1 (Variablen)

**Verwendete Konzepte:**
- Ganzzahl-Variablen für Indizes (`low`, `high`, `mid`, `i`)
- Boolean-Flags zum Verfolgen (`found`)
- Variablenbenennung-Konventionen (camelCase)
- Sentinel-Werte (`-1` für nicht gefunden)

**Beispiel:**
```java
int low = 0;              // Lektion 1: Ganzzahl-Variable
int high = array.length - 1;
boolean found = false;    // Lektion 1: Boolean-Flag
int result = -1;          // Lektion 1: Sentinel-Wert
```

### Integration mit Lektion 2 (Bedingungen)

**Verwendete Konzepte:**
- Vergleichsoperatoren (`==`, `<`, `>`)
- If-else-Logik für Algorithmusauswahl
- Mehrfach-Verzweigungen in binärer Suche
- Boolean-Logik für gefunden/nicht gefunden-Prüfungen

**Beispiel:**
```java
for (int i = 0; i < temperatures.length; i++) {
    if (temperatures[i] < -50,0) {
        System.out.println("KRITISCH: Extreme Kälte erkannt!");
    } else if (temperatures[i] < -40,0) {
        System.out.println("WARNUNG: Kalte Temperatur");
    } else {
        System.out.println("Temperatur normal");
    }
}
```

**Multi-Kriterien-Filterung:**
```java
for (int i = 0; i < temperatures.length; i++) {
    if (temperatures[i] < -45,0 && i < temperatures.length / 2) {
        // Kalte Temperatur in erster Hälfte des Datensatzes
        System.out.println("Früher Missions-Kältespitze bei Index " + i);
    }
}
```

### Integration mit Lektion 3 (Schleifen)

**Verwendete Konzepte:**
- For-Schleifen für Array-Durchlauf
- While-Schleifen für binäre Such-Grenzen
- Schleifenbedingungen und -beendigung
- Break-Anweisung für frühe Beendigung

**Beispiel (Lineare Suche mit For-Schleife):**
```java
for (int i = 0; i < array.length; i++) {  // Lektion 3: for-Schleife
    if (array[i] == target) {
        return i;
        // Könnte break hier verwenden (Lektion 3-Konzept)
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

### Integration mit Lektion 4 (Arrays)

**Verwendete Konzepte:**
- Array-Deklaration und -Initialisierung
- Array-Indizierung (`array[i]`, `array[mid]`)
- `array.length`-Eigenschaft für Grenzen
- Array-Durchlaufmuster
- Nullbasierte Indizierung

**Beispiel:**
```java
int[] sensorData = {45, 23, 67, 12, 89};  // Lektion 4: Array-Initialisierung

for (int i = 0; i < sensorData.length; i++) {  // Lektion 4: array.length
    if (sensorData[i] == target) {             // Lektion 4: Array-Indizierung
        return i;                               // Lektion 4: nullbasierter Index
    }
}
```

**Lektion 4 Übung 3-Muster wiederverwendet:**
```java
// Lektion 4 lehrte dieses Muster zum Filtern
// Lektion 6 verwendet es zum Suchen mit Filterung (Übung 4)
int count = 0;
for (int i = 0; i < temperatures.length; i++) {
    if (temperatures[i] > threshold) {  // Filterbedingung
        count++;
        // Könnte hier auch nach spezifischen Werten suchen
    }
}
```

### Vollständiges Integrationsbeispiel

```java
// Temperaturdaten analysieren und Status bestimmen
//
// INTEGRATION:
// - Lektion 1 (Variablen): Lokale Variablen, Typen
// - Lektion 2 (Bedingungen): Sicherheitsprüfungen, Entscheidungen
// - Lektion 3 (Schleifen): Array-Durchlauf, Akkumulation
// - Lektion 4 (Arrays): Array-Parameter, Verarbeitung
// - Lektion 5 (Methoden): Modulare Organisation
public void analyzeTemperatureData(double[] temperatures) {
    // Lektion 1: Variablen mit geeigneten Typen
    double sum = 0,0;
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

        // Lektion 2: Bedingtes Zählen
        if (temp < -45,0 || temp > 0,0) {
            dangerousCount++;
        }
    }

    // Lektion 1: Durchschnitt berechnen
    double average = sum / temperatures.length;

    // Ergebnisse anzeigen (Lektion 5: void-Methode zeigt an)
    System.out.println("Temperaturanalyse:");
    System.out.println("  Minimum: " + min + " °C");
    System.out.println("  Maximum: " + max + " °C");
    System.out.println("  Durchschnitt: " + String.format("%.1f", average) + " °C");
    System.out.println("  Gefährliche Messwerte: " + dangerousCount);

    // Lektion 2: Entscheidung basierend auf Analyse
    if (dangerousCount > 0) {
        System.out.println("  STATUS: VORSICHT - Extreme Temperaturen erkannt");
    } else {
        System.out.println("  STATUS: Alle Temperaturen im sicheren Bereich");
    }
}
```

Diese eine Methode demonstriert Beherrschung aller fünf Lektionen!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 11. Häufige Array-Fallstricke

Das Verstehen häufiger Fehler hilft dir, sie zu vermeiden!

### Fallstrick 1: ArrayIndexOutOfBoundsException

**Problem:** Zugriff auf Index außerhalb des gültigen Bereichs [0, length-1]

```java
double[] temps = new double[7];  // Gültige Indizes: 0-6

double last = temps[7];  // ❌ FEHLER! Index 7 existiert nicht!
```

**Fehlermeldung:**
```
java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
```

**Warum es passiert:**
- Array hat 7 Elemente: Indizes 0, 1, 2, 3, 4, 5, 6
- Index 7 ist das 8. Element, das nicht existiert!
- Verwirrung durch nullbasierte Indizierung

**Prävention:**
```java
// ✅ RICHTIG: Verwende < array.length
for (int i = 0; i < temps.length; i++) {
    System.out.println(temps[i]);
}

// ❌ FALSCH: Verwendung von <= würde temps[7] versuchen
for (int i = 0; i <= temps.length; i++) {
    System.out.println(temps[i]);  // Stürzt ab wenn i=7!
}
```

**Immer daran denken:**
- Gültiger Bereich: `0` bis `array.length - 1`
- Schleifenbedingung: `i < array.length` (NICHT `i <= array.length`)

### Fallstrick 2: Off-By-One-Fehler

**Problem:** Schleife läuft zu oft oder zu selten

```java
// ❌ FALSCH: Läuft 8 Mal (0-7), stürzt bei temps[7] ab
for (int i = 0; i <= temps.length; i++) {
    System.out.println(temps[i]);
}

// ✅ RICHTIG: Läuft 7 Mal (0-6)
for (int i = 0; i < temps.length; i++) {
    System.out.println(temps[i]);
}
```

**Anderes Beispiel:**
```java
// ❌ FALSCH: Verpasst letztes Element
for (int i = 0; i < temps.length - 1; i++) {
    // Verarbeitet nur Indizes 0-5, überspringt Index 6!
}

// ✅ RICHTIG: Verarbeitet alle Elemente
for (int i = 0; i < temps.length; i++) {
    // Verarbeitet Indizes 0-6
}
```

**Prävention:**
- Verwende `i < array.length` als Standardmuster
- Verstehe, dass length "Anzahl" ist, nicht "letzter Index"
- Letzter gültiger Index ist immer `length - 1`

### Fallstrick 3: Nullbasierte Indizierung vergessen

**Problem:** Denken, erstes Element ist bei Index 1

```java
double[] temps = {-42,5, -38,7, -45,2, -40,1, -43,8};

// ❌ FALSCHES mentales Modell: "5 Elemente = Indizes 1-5"
// ✅ RICHTIG: 5 Elemente = Indizes 0-4

double first = temps[1];  // ❌ Holt ZWEITES Element!
double first = temps[0];  // ✅ Holt erstes Element
```

**Warum nullbasiert?**
Denke an Index als "Offset vom Anfang":
- Index 0: Kein Offset (erstes Element)
- Index 1: 1 Position Offset (zweites Element)
- Index 4: 4 Positionen Offset (fünftes Element)

**Prävention:**
- Immer daran denken: Erstes = 0, Letztes = length-1
- Array mit Indexnummern über Elementen visualisieren
- Mit kleinen Beispielen üben

### Fallstrick 4: array.length vs String.length() verwechseln

**Problem:** Syntax mischen (Eigenschaft vs. Methode)

```java
double[] temps = new double[7];
String mission = "Mars";

// ✅ RICHTIG:
int arraySize = temps.length;      // KEINE Klammern (Eigenschaft)
int stringSize = mission.length(); // MIT Klammern (Methode)

// ❌ FALSCH:
int wrong1 = temps.length();       // FEHLER! Arrays haben keine length()
int wrong2 = mission.length;       // FEHLER! Strings haben keine length-Eigenschaft
```

**Warum der Unterschied?**
- Arrays: `.length` ist ein öffentliches Feld (Eigenschaft)
- Strings: `.length()` ist eine Methode

**Merkhilfe:** "Arrays brauchen keine Klammern, Strings schon"

**Prävention:**
- Bei Arrays denke: "length-Eigenschaft"
- Bei Strings denke: "length-Methode"
- Compiler fängt diesen Fehler sofort ab

### Fallstrick 5: Nicht-initialisierte Array-Elemente

**Problem:** Annehmen, nicht-initialisierte Elemente sind "leer" oder verursachen Fehler

```java
double[] temps = new double[5];
// Alle Elemente sind standardmäßig 0,0 (nicht "leer"!)

System.out.println(temps[0]);  // Gibt aus: 0,0 (kein Fehler!)
```

**Standardwerte nach Typ:**
- `int[]` → 0
- `double[]` → 0,0
- `boolean[]` → false
- `String[]` → null

**Warum das wichtig ist:**
```java
int[] readings = new int[7];
// readings ist mit 0en gefüllt

// Später im Code:
if (readings[0] == 0) {
    System.out.println("Keine Daten");  // Könnte falsch sein! Wurde es nie gesetzt oder ist 0 gültiger Datenwert?
}
```

**Prävention:**
- Initialisiere Arrays immer explizit vor Verwendung von Daten
- Verlasse dich nicht auf Standardwerte, die "keine Daten" repräsentieren
- Verwende Sentinel-Werte (wie -999), wenn du "nicht gesetzt" markieren musst

### Fallstrick 6: Arrays sind fester Größe

**Problem:** Versuch, Array-Größe nach Erstellung zu ändern

```java
double[] temps = new double[7];

// Später: "Ich brauche mehr Platz!"
temps.length = 10;  // ❌ FEHLER! Kann Array-Größe nicht ändern!

// Muss neues Array erstellen:
temps = new double[10];  // ✅ Erstellt neues Array, verliert alte Daten
```

**Warum feste Größe?**
- Arrays allokieren zusammenhängenden Speicher
- Größenänderung erfordert neue Speicherzuweisung
- Deshalb gibt es ArrayList (zukünftige Lektion!)

**Workarounds:**
1. **Größeres Array von Anfang an erstellen:** Vorausplanen
2. **Neues Array erstellen und kopieren:** Mühsam
3. **ArrayList verwenden:** Dynamische Größenanpassung (Lektion 5!)

**Prävention:**
- Array-Größe sorgfältig planen
- Überschätzen bei Unsicherheit
- Verstehen, dass dies ArrayList motiviert

### Fallstrick 7: Daten-"Ghosting" - Arrays wiederverwenden

**Problem:** Array-Variablen ohne Löschen alter Daten wiederverwenden

```java
double[] readings = new double[7];

// Für Sol 131 füllen
for (int i = 0; i < 7; i++) {
    readings[i] = -42,0 - i;
}

// Später: Für Sol 138 wiederverwenden (nur erste 3 aktualisieren)
readings[0] = -45,0;
readings[1] = -43,0;
readings[2] = -41,0;

// Indizes 3-6 haben immer noch Sol 131-Daten! ("Ghosting")
System.out.println(readings[5]);  // Alte Daten: -47,0
```

**Warum es passiert:**
- Arrays löschen sich nicht automatisch, wenn du aufhörst sie zu verwenden
- Alte Werte bleiben, bis sie explizit überschrieben werden
- Partielle Aktualisierungen hinterlassen alte Daten

**Prävention:**
```java
// ✅ RICHTIG: Frisches Array erstellen
readings = new double[7];

// ODER: Alle Elemente explizit löschen
for (int i = 0; i < readings.length; i++) {
    readings[i] = 0,0;
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 12. Übungsbeschreibungen

### Übung 1: Wochenlange Temperaturaufzeichnung

**Sol-Bereich:** 131-137 (7 Sols)
**Gerüst:** Stark (60% bereitgestellt)
**Zeit:** 30-40 Minuten

**Lernfokus:**
- Array-Literal-Initialisierung
- Nullbasierte Indizierung
- array.length-Eigenschaft
- Grundlegender for-Schleifen-Durchlauf
- Min/Max finden
- Durchschnitt berechnen

**Was du tun wirst:**
1. Alle Temperaturen mit Sol-Nummern anzeigen
2. Kälteste Temperatur finden
3. Wärmste Temperatur finden
4. Durchschnittstemperatur berechnen

**Wichtige Erkenntnisse:**
- Erste praktische Erfahrung mit Arrays
- Nullbasierte Indizierung verstehen
- array.length üben (keine Klammern!)
- Akkumulator-Muster mit Arrays sehen

### Übung 2: Parallele Sensordaten

**Sol-Bereich:** 138-144 (7 Sols)
**Gerüst:** Moderat (40% bereitgestellt)
**Zeit:** 35-45 Minuten

**Lernfokus:**
- Parallele Arrays-Konzept
- Schleifen-basierte Array-Initialisierung
- Erweiterte for-each-Schleifen-Einführung
- Standard-for vs. for-each-Entscheidung
- Synchronisiertes Durchlaufen

**Was du tun wirst:**
1. Zwei parallele Arrays initialisieren (Temperatur und Strahlung)
2. Durchschnitte mit verschiedenen Schleifenstilen berechnen
3. Sol mit höchstem kombiniertem Wert finden
4. Sols zählen, die beide Schwellenwerte überschreiten

**Wichtige Erkenntnisse:**
- Parallele Array-Synchronisation verstehen
- Lernen, wann for-each vs. Standard-for verwendet wird
- Mehrere Akkumulator-Variablen üben
- Arrays mit Bedingungen integrieren

### Übung 3: Missionsdaten suchen und filtern

**Sol-Bereich:** 145-164 (20 Sols)
**Gerüst:** Leicht (20% bereitgestellt)
**Zeit:** 45-60 Minuten

**Lernfokus:**
- **Integrationsübung** kombiniert Lektionen 1-4
- Lineare Suche mit Boolean-Flags
- Gefilterte Akkumulation
- Multi-Kriterien-Analyse
- Professionelle Berichtserstellung

**Was du tun wirst:**
1. Messwerte über/unter Schwellenwerten zählen
2. Lineare Suche für erstes Vorkommen implementieren
3. Gefilterten Durchschnitt berechnen (Bereich: -45 bis -40)
4. Multi-Kriterien-Analyse durchführen
5. Umfassenden Diagnosebericht erstellen

**Wichtige Erkenntnisse:**
- Arrays, Bedingungen, Schleifen, Variablen kombinieren
- Suchalgorithmen implementieren
- Gefilterte Operationen üben
- Kumulativen Kompetenzaufbau sehen

### Übung 4: 2D-Gitter-Analyse (ERWEITERUNG)

**Sol-Bereich:** 165-171 (7 Sols)
**Gerüst:** Minimal (10% bereitgestellt)
**Zeit:** 55-70 Minuten

**Lernfokus:**
- 2D-Arrays-Einführung
- Verschachtelte Schleifen für Gitter-Durchlauf
- Koordinatenbasierter Zugriff [zeile][spalte]
- Vollständige Integration aller Lektionen
- Unabhängige Problemlösung

**Was du tun wirst:**
1. Formatiertes Gelände-Höhen-Gitter anzeigen
2. Höchste Höhe mit Koordinaten finden
3. Niedrigste Höhe mit Koordinaten finden
4. Durchschnittliche Höhe berechnen
5. Zellen zählen, die Schwellenwert überschreiten
6. Umfassenden Geländebericht erstellen

**Wichtige Erkenntnisse:**
- 2D-Array-Struktur verstehen
- Verschachtelte Schleifenmuster beherrschen
- Koordinaten verfolgen (Zeile, Spalte)
- Alle gelernten Konzepte unabhängig anwenden
- Programmier-Meisterschaft demonstrieren

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 13. Reflexionsfragen

### Nach Übung 1:

1. Warum verwendet das Array Indizes 0-6 statt 1-7 für 7 Elemente?
2. Was würde passieren, wenn du versuchst auf temperatures[7] zuzugreifen?
3. Erkläre den Unterschied zwischen array.length und String.length()
4. Warum min/max auf temperatures[0] statt 0 initialisieren?
5. Könntest du eine while-Schleife statt for-Schleife verwenden? Besser oder schlechter?

### Nach Übung 2:

1. Wann würdest du for-each über Standard-for-Schleife wählen?
2. Wie bewahren parallele Arrays Synchronisation?
3. Warum kannst du for-each nicht verwenden, wenn du Sol-Nummern brauchst?
4. Was passiert, wenn parallele Arrays unterschiedliche Längen haben?
5. Vergleiche for-each (Übung 2.4) vs. Standard-for (2.5) - was ist sauberer?

### Nach Übung 3:

1. Wie hast du Bedingungen mit Array-Durchlauf integriert?
2. Erkläre deine lineare Such-Strategie - warum Boolean-Flag verwenden?
3. Wie unterscheidet sich gefilterter Durchschnitt von regulärem Durchschnitt?
4. Warum Akkumulatoren vor der Schleife initialisieren?
5. Was passiert, wenn du break in linearer Suche vergisst?
6. Identifiziere, wo du Konzepte aus Lektionen 1-4 verwendet hast

### Nach Übung 4:

1. Wie beziehen sich verschachtelte Schleifen auf 2D-Array-Struktur?
2. Warum sowohl Zeilen- als auch Spaltenvariablen benötigt?
3. Wie unterscheidet sich Max in 2D vom Finden in 1D?
4. Was wäre, wenn du [spalte][zeile] statt [zeile][spalte] verwendet hättest?
5. Wie viele Gesamtiterationen in verschachtelten Schleifen? (Zeilen × Spalten)
6. Könntest du for-each für 2D-Arrays verwenden? Was würdest du verlieren?

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 14. Zusätzliche Herausforderungen

Nach Abschluss aller Übungen versuche diese Erweiterungen:

### Herausforderung 1: Temperaturbereich-Analyse
Modifiziere Übung 1, um den größten Temperaturschwung (max - min) zu finden und melde, zwischen welchen Sols es aufgetreten ist.

### Herausforderung 2: Gleitender Durchschnitt
Implementiere einen 3-Tages-gleitenden Durchschnitt für Übung 1s Daten (Durchschnitt von aktuellem + 2 vorherigen Sols).

### Herausforderung 3: Parallele Array-Korrelation
Berechne in Übung 2 die Korrelation zwischen Temperatur und Strahlung - tendieren sie dazu, sich zusammen zu bewegen?

### Herausforderung 4: Erweiterte Suche
Erweitere Übung 3s Suche, um ALLE Vorkommen zu finden (nicht nur erstes), speichere Indizes in Ergebnis-Array.

### Herausforderung 5: 3D-Gitter
Erweitere Übung 4 auf ein 3D-Array (Tiefe × Zeilen × Spalten), das Mehrschicht-Geländescanning repräsentiert. Finde Max im 3D-Raum.

### Herausforderung 6: Array-Sortierung
Implementiere Auswahlsortierung oder Blasensortierung auf einem Temperatur-Array (recherchiere diese Algorithmen online).

### Herausforderung 7: Median finden
Berechne den Median (mittlerer Wert) sortierter Temperaturdaten. Behandle sowohl ungerade als auch gerade Array-Längen.

### Herausforderung 8: Datenvalidierung
Füge Eingabevalidierung hinzu: prüfe auf doppelte Sol-Nummern, erkenne Sensorfehlfunktions-Muster, identifiziere Ausreißer.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 15. Sol-Nummerierungs-Referenz

### Lektion 4 Missions-Zeitlinie

**Gesamtdauer:** 41 Sols (Sol 131-171)

| Übung | Sol-Bereich | Dauer | Missionsphase |
|----------|-----------|----------|---------------|
| Übung 1 | 131-137 | 7 Sols | Wochenlange Temperaturanalyse |
| Übung 2 | 138-144 | 7 Sols | Parallele Sensorüberwachung |
| Übung 3 | 145-164 | 20 Sols | Erweiterte Missionsdatensuche |
| Übung 4 | 165-171 | 7 Sols | Geologische Gitteruntersuchung |

### Kumulativer Missionsfortschritt

| Lektion | Sol-Bereich | Dauer | Thema |
|--------|-----------|----------|-------|
| Lektion 1 | 1-30 | 30 Sols | Variablen und Sensordaten |
| Lektion 2 | 31-60 | 30 Sols | Bedingungen und Entscheidungen |
| Lektion 3 | 90-130 | 41 Sols | Schleifen und Iteration |
| **Lektion 4** | **131-171** | **41 Sols** | **Arrays und Sammlungen** |
| Lektion 5 | 172+ | TBD | ArrayList und dynamische Sammlungen |

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## 16. Glossar der Array-Begriffe

**Array:** Ein Container, der eine feste Anzahl von Werten eines einzigen Typs enthält

**Element:** Einzelner Wert im Array gespeichert

**Index:** Positionsnummer zum Zugriff auf Element (nullbasiert)

**Nullbasierte Indizierung:** Erstes Element bei Index 0, nicht 1

**Länge:** Anzahl der Elemente im Array (Eigenschaft: array.length)

**Grenzen:** Gültiger Indexbereich: 0 bis length-1

**Durchlauf:** Jedes Element im Array besuchen

**For-Each-Schleife:** Erweiterte Schleife, die auf Werte ohne Indizes zugreift

**Parallele Arrays:** Mehrere Arrays, wobei gleicher Index = verwandte Daten

**2D-Array:** Array von Arrays, erstellt Gitterstruktur

**Zeile:** Horizontale Sequenz in 2D-Array (erste Dimension)

**Spalte:** Vertikale Sequenz in 2D-Array (zweite Dimension)

**Akkumulator:** Variable, die Werte durch Schleife akkumuliert

**Lineare Suche:** Sequenzielle Suche durch Array-Elemente

**Sentinel-Wert:** Spezieller Wert, der "keine Daten" oder Ende markiert

**ArrayIndexOutOfBoundsException:** Fehler durch Zugriff auf ungültigen Index

**Feste Größe:** Array-Größe kann nach Erstellung nicht geändert werden

**Standardwerte:** Automatische Initialisierung (0, false, null)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Fazit

Du hast Lektion 4 abgeschlossen! Du verstehst jetzt:

✅ Array-Deklaration und -Initialisierung (3 Muster)
✅ Nullbasierte Indizierung und gültige Bereiche
✅ Array-Durchlauf (for und for-each)
✅ Häufige Operationen (min, max, Durchschnitt, suchen, zählen)
✅ Parallele Arrays für verwandte Daten
✅ 2D-Arrays für gitterbasierte Daten
✅ Integration mit Lektionen 1-3
✅ 7 häufige Fallstricke und Prävention

**Nächstes:** Lektion 5 wird **ArrayList** einführen - dynamische Arrays, die wachsen und schrumpfen können!

Die Einschränkung fester Größe von Arrays wird motivieren, warum ArrayList nützlich ist.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

**[SOL 171] LEKTION 4 ABGESCHLOSSEN - ARRAY-MEISTERSCHAFT ERREICHT!**

    ___
   |[_]|
  /|   |\
 (_|___|_)

**Gesamter Lektionsinhalt:** ~3.000 Zeilen
**Abgeschlossene Übungen:** 4
**Gemeisterte Konzepte:** 13 Lernziele
**Erreichte Integration:** Alle vorherigen Lektionen kombiniert

Setze deine Mars-Missions-Programmierreise fort!

================================================================================
                         ENDE VON LEKTION 4: ARRAYS
================================================================================
