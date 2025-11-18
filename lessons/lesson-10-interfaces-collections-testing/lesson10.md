==========================================================================
     MARS MISSION PROGRAMMING ACADEMY - LEKTION 10: SCHNITTSTELLEN & SAMMLUNGEN
================================================================================
    [o==o]   <^>   /___\            SOL 411-461 (51 SOLS)
             |
            /|\
================================================================================

# Lektion 10: Schnittstellen, Sammlungen, Testen & Einführung in Entwurfsmuster

**Vollständiges Lernprogramm und Nachschlagewerk**

---

## Inhaltsverzeichnis

1. [Einleitung](#einleitung)
2. [Schnittstellen & Protokolle](#schnittstellen--protokolle)
3. [Sammlungs-Framework](#sammlungs-framework)
4. [JUnit-Testen](#junit-testen)
5. [Strategy Entwurfsmuster](#strategy-entwurfsmuster)
6. [Integration & Best Practices](#integration--best-practices)
7. [Häufige Fehler](#häufige-fehler)
8. [Sammlungs-API-Referenz](#sammlungs-api-referenz)
9. [Glossar](#glossar)

---

## Einleitung

### Missionsauftrag

Erstellen Sie robuste Missionsservices — Einheiten, die eine gemeinsame Sprache sprechen (Schnittstellen), Missionsdaten speichern und abfragen (Sammlungen) und durch automatisierte Überprüfungen validiert werden (Unit-Tests). Abschließend lernen Sie ein kleines Entwurfsmuster, das das Verhalten in Missionsystemen austauschbar macht.

### Warum diese Lektion wichtig ist

Sie haben die OOP-Grundlagen in Lektion 9 (Klassen, Kapselung, Vererbung, Polymorphie) beherrscht. Jetzt lernen Sie **professionelle Entwicklungspraktiken**:

- **Schnittstellen**: Definieren Sie flexible Verträge für vielfältige Typen
- **Sammlungen**: Ersetzen Sie starre Arrays mit dynamischen, funktionsreichen Datenstrukturen
- **Testen**: Wechseln Sie vom manuellen Konsolen-Testen zur automatisierten Verifikation
- **Entwurfsmuster**: Wenden Sie bewährte Lösungen auf häufige Probleme an

Dies sind keine akademischen Konzepte — sie sind **unverzichtbare Werkzeuge**, die täglich in der professionellen Softwareentwicklung verwendet werden.

### Voraussetzungen

**Erforderlich**:
- Lektion 9: OOP (Klassen, Kapselung, Vererbung, Polymorphie)
- Lektion 4: Arrays (als Grundlage für ArrayList)
- Lektion 6: Suchen (als Kontext für HashMap-Effizienz)

**Hilfreich, aber nicht erforderlich**:
- Lektion 7: Sortieren (zum Verständnis von Collections.sort())
- Lektion 8: Rekursion (für A*-Algorithmus-Kontext)

### Lernziele

Nach Abschluss dieser Lektion werden Sie:

1. Java-Schnittstellen definieren und implementieren
2. ArrayList und HashMap effektiv nutzen
3. Automatisierte JUnit-Tests schreiben
4. Das Strategy-Entwurfsmuster implementieren
5. Alle Konzepte in kohärenten Systemen integrieren

### Sol-Zeitplan

**Gesamtdauer**: Sol 411-461 (51 Sols)

- **Übung 1**: Sol 411-435 (25 Sols) - Schnittstellen & Missionsprotokolle
- **Übung 2**: Sol 436-455 (20 Sols) - Sammlungen & Lookup
- **Übung 3**: Sol 456-459 (4 Sols) - JUnit-Testen + Integration
- **Übung 4**: Sol 460-461 (2 Sols) - Strategy-Muster & Missionsherausforderung

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Schnittstellen & Protokolle

### Was sind Schnittstellen?

**Definition**: Eine Schnittstelle ist ein **Vertrag**, der Methodensignaturen ohne Implementierungen definiert. Jede Klasse, die die Schnittstelle implementiert, MUSS Implementierungen für alle ihre Methoden bereitstellen.

**Analogie**: Stellen Sie sich Schnittstellen als **Stellenbeschreibungen** vor:
- Stellenbeschreibung sagt: "Muss fahren, navigieren und Status berichten können"
- Verschiedene Kandidaten (Rover, Orbiter, Basisstation) erfüllen Anforderungen unterschiedlich
- Arbeitgeber (Missionskontrolle) kümmert sich nicht DARUM, wie sie es tun, nur dass sie es KÖNNEN

### Warum Schnittstellen verwenden?

**Problem ohne Schnittstellen**:
```java
// Missionskontrolle benötigt für jeden Typ unterschiedliche Logik
public void commandUnits() {
    if (unit instanceof Rover) {
        Rover rover = (Rover) unit;
        rover.executeMission();
    } else if (unit instanceof Orbiter) {
        Orbiter orbiter = (Orbiter) unit;
        orbiter.executeMission();
    } else if (unit instanceof BaseStation) {
        // ... mehr Bedingungslogik
    }
}
```

**Probleme**:
- Wiederholte Bedingungslogik
- Funktioniert nicht, wenn ein neuer Einheitentyp hinzugefügt wird (alle Codes müssen geändert werden)
- Tightly Coupled (Missionskontrolle kennt alle spezifischen Typen)

**Lösung mit Schnittstellen**:
```java
// Missionskontrolle arbeitet mit Schnittstellenreferenz
public void commandUnits(List<IMissionUnit> units) {
    for (IMissionUnit unit : units) {
        unit.executeMission(); // Polymorphe Aufrufe!
    }
}
```

**Vorteile**:
- **Flexibilität**: Neue Einheitentypen hinzufügen, ohne die Missionskontrolle zu ändern
- **Polymorphie**: Vielfältige Typen einheitlich über Schnittstellenreferenz verwalten
- **Vertragsdurchsetzung**: Der Compiler stellt sicher, dass alle Implementierungen vollständig sind
- **Entkopplung**: Missionskontrolle kennt (oder kümmert sich um) bestimmte Typen nicht

### Schnittstellendefinition-Syntax

```java
public interface IMissionUnit {
    // Methodensignaturen (keine Implementierung)
    void executeMission();      // Zugeordnete Mission ausführen
    String sendReport();         // Aktuellen Status berichten
    int getPriority();           // Missions-Prioritätslevel
}
```

**Wichtige Punkte**:
- Schnittstellenmethoden sind standardmäßig `public abstract` (implizit)
- Keine Methodenrümpfe (keine `{ }` Implementierung)
- Kann Konstanten enthalten (`public static final` Felder)
- Können nicht direkt instanziiert werden (`new IMissionUnit()` → Compilerfehler)

### Schnittstellen implementieren

```java
public class Rover implements IMissionUnit {
    // Rover-spezifische Felder
    private String roverId;
    private int energyLevel;

    // Konstruktor
    public Rover(String id, int energy) {
        this.roverId = id;
        this.energyLevel = energy;
    }

    // MUSS alle Schnittstellenmethoden implementieren
    @Override
    public void executeMission() {
        System.out.println(roverId + " executing mission...");
        // Rover-spezifische Implementierung
        energyLevel -= 15;
    }

    @Override
    public String sendReport() {
        return roverId + ": Energy " + energyLevel + "%";
    }

    @Override
    public int getPriority() {
        return 5; // Mittlere Priorität
    }
}
```

**Wichtige Punkte**:
- `implements IMissionUnit` deklariert die Vertragserfullung
- **MUSS ALLE Schnittstellenmethoden implementieren** (Compiler erzwingt)
- `@Override` Anmerkung zeigt an, dass Methode Schnittstelle implementiert
- Implementierung ist klassenspezifisch (Rover vs. Orbiter verhalten sich unterschiedlich)


[ASCII Diagram Description: Comparison showing interface with no implementation on left and class with complete implementation on right, demonstrating that interfaces define WHAT while classes define HOW.]

```
  SCHNITTSTELLE                     KLASSE
  (Vertrag - keine Implementierung) (Bauplan - mit Implementierung)

  +------------------+              +------------------+
  | IMissionUnit     |              | Rover            |
  | (schnittstelle)  |              | (klasse)         |
  +------------------+              +------------------+
  |                  |              | - roverId        |
  | (keine Felder)   |              | - energyLevel    |
  |                  |              | - location       |
  +------------------+              +------------------+
  | executeMission() |              | executeMission() |
  | sendReport()     | implementiert| sendReport()     |
  | getPriority()    | <---------   | getPriority()    |
  |                  |              | move()           |
  | (kein Text)      |              | recharge()       |
  +------------------+              |                  |
                                    | (alle mit Text)  |
                                    +------------------+
```

**Beschriftung:** Schnittstelle definiert WAS, Klasse definiert WIE.

### Polymorphe Sammlungen mit Schnittstellen

**Die Kraft von Schnittstellenreferenzen**:

```java
// Erstelle polymorphe Sammlung
List<IMissionUnit> missionUnits = new ArrayList<>();

// Vielfältige Typen hinzufügen - alle implementieren IMissionUnit
missionUnits.add(new Rover("Spirit", 100));
missionUnits.add(new Orbiter("MarsRecon", 400));
missionUnits.add(new BaseStation("AlphaBase"));

// Durchlaufen und Schnittstellenmethoden aufrufen
for (IMissionUnit unit : missionUnits) {
    unit.executeMission(); // Polymorphe Methodenaufrufe!
    System.out.println(unit.sendReport());
}
```

**Was passiert**:
1. Liste hält Referenzen zu `IMissionUnit` (Schnittstellentyp)
2. Referenzen zeigen auf tatsächliche Objekte (Rover, Orbiter, Basisstation)
3. Wenn `unit.executeMission()` aufgerufen wird:
   - Wenn Unit auf Rover zeigt → Rovers executeMission() läuft
   - Wenn Unit auf Orbiter zeigt → Orbiters executeMission() läuft
   - **Gleicher Methodenaufruf, unterschiedliches Verhalten = Polymorphie!**


[ASCII Diagram Description: Schnittstelle oben mit drei implementierenden Klassen unten, zeigt implementiert Beziehungen mit gestrichelten Pfeilen, demonstriert dass alle Klassen alle Schnittstellenmethoden implementieren müssen.]

```
                    +------------------+
                    |  IMissionUnit    |
                    |  (schnittstelle) |
                    +------------------+
                    | + executeMission()|
                    | + sendReport()   |
                    | + getPriority()  |
                    +------------------+
                             △
                             : implementiert
              +--------------+-------------+
              :              :             :
      +-------+------+  +----+--------+  +-+----------+
      |   Rover      |  |   Orbiter   |  | Basisstat. |
      |(implementiert| |(implementiert| |(implement) |
      +--------------+  +-------------+  +------------+
      |+ execute...()| |+ execute...()| |+ execute...|
      |+ sendReport()| |+ sendReport()| |+ sendReport|
      |+ getPriority | |+ getPriority | |+ getPriority|
      +--------------+  +-------------+  +------------+
```

**Beschriftung:** ALLE Klassen MÜSSEN ALLE Schnittstellenmethoden implementieren.

### Schnittstellen vs. abstrakte Klassen

**Wann Schnittstelle verwenden**:
- Definieren Sie „was" ein Objekt kann tun (Fähigkeiten)
- Mehrere unrelated Klassen benötigen gleiche Fähigkeit
- Möchten Flexibilität (Klasse kann mehrere Schnittstellen implementieren)
- Reiner Vertrag, keine gemeinsame Implementierung

**Wann abstrakte Klasse verwenden**:
- Definieren Sie „was und wie" (teilweise Implementierung)
- Verwandte Klassen teilen gemeinsames Verhalten
- Benötigen Felder und Konstruktoren
- Möchten Standard-Implementierungen bereitstellen

**Vergleichstabelle**:

| Feature | Schnittstelle | Abstrakte Klasse |
|---------|-----------|----------------|
| Zweck | Vertrag (Fähigkeiten) | Teilweise Implementierung |
| Methoden | Nur Signaturen (Java 7) | Können Implementierungen haben |
| Felder | Nur Konstanten | Beliebige Felder erlaubt |
| Konstruktoren | Nicht erlaubt | Erlaubt |
| Mehrfachvererbung | Klasse kann viele implementieren | Klasse erweitert nur eine |
| Wann zu verwenden | "kann tun" Beziehungen | "ist eine" Beziehungen |

**Beispiel**:
```java
// Schnittstelle: Definiere Fähigkeit
public interface PowerConsumer {
    void consumeEnergy(int amount);
    int getEnergyLevel();
}

// Abstrakte Klasse: Gemeinsame Implementierung
public abstract class MissionEquipment {
    protected String equipmentId;

    public abstract void performMaintenance(); // Abstrakt

    public String getEquipmentId() { // Konkret
        return equipmentId;
    }
}

// Klasse kann BEIDES tun!
public class Rover extends MissionEquipment implements PowerConsumer {
    // Implementiert beide Verträge
}
```

### Mehrfach-Schnittstellenimplementierung

**Eine Klasse kann MEHRERE Schnittstellen implementieren**:

```java
public class Rover implements IMissionUnit, PowerConsumer, Communicable {
    // Muss Methoden aus ALLEN drei Schnittstellen implementieren

    // Von IMissionUnit
    public void executeMission() { ... }
    public String sendReport() { ... }
    public int getPriority() { ... }

    // Von PowerConsumer
    public void consumeEnergy(int amount) { ... }
    public int getEnergyLevel() { ... }

    // Von Communicable
    public void sendMessage(String msg) { ... }
    public String receiveMessage() { ... }
}
```

**Anwendungsfall**: Rover hat mehrere Fähigkeiten (Missionsausführung, Stromverwaltung, Kommunikation). Jede Schnittstelle definiert einen Aspekt.

### Zusammenfassung der Schnittstellenvorteile

1. **Flexibilität**: Neue Implementierungen hinzufügen, ohne Client-Code zu ändern
2. **Polymorphie**: Einheitliche Verwaltung vielfältiger Typen
3. **Vertragsdurchsetzung**: Compiler garantiert vollständige Implementierung
4. **Testbarkeit**: Einfach Mock-Implementierungen zum Testen erstellen
5. **Entkopplung**: Client-Code hängt von Schnittstelle, nicht von konkreten Klassen ab

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Sammlungs-Framework

### Warum Sammlungen?

**Problem mit Arrays**:
```java
// Feste Größe - müssen Kapazität im Voraus kennen
Rover[] fleet = new Rover[10];

// Manuelle Indexverwaltung
int fleetSize = 0;
fleet[fleetSize++] = new Rover("Spirit");

// Entfernen erfordert Verschieben von Elementen
for (int i = removeIndex; i < fleetSize - 1; i++) {
    fleet[i] = fleet[i + 1];
}
fleetSize--;

// Suchen erfordert manuelle Schleifen
Rover found = null;
for (int i = 0; i < fleetSize; i++) {
    if (fleet[i].getId().equals(targetId)) {
        found = fleet[i];
        break;
    }
}
```

**Probleme**:
- Feste Größe (manuelle Anpassung erforderlich)
- Manuelle Indexverfolgung
- Keine Built-in-Operationen (Suchen, Entfernen, Enthält)
- Ausführlicher Code

**Lösung: Sammlungen**:
```java
// Dynamische Größe
ArrayList<Rover> fleet = new ArrayList<>();

// Umfangreiche API
fleet.add(new Rover("Spirit"));        // Hinzufügen
Rover rover = fleet.get(0);            // Nach Index abrufen
fleet.remove(rover);                    // Nach Objekt entfernen
boolean hasRover = fleet.contains(rover); // Enthält-Prüfung
int size = fleet.size();                // Größe verfolgen

// Built-in Iteration
for (Rover rover : fleet) {
    rover.executeMission();
}
```

**Vorteile**:
- Dynamische Größe (wächst automatisch)
- Umfangreiche API (add, remove, contains, size, usw.)
- Typ-Sicherheit mit Generika (`ArrayList<Rover>`)
- Keine manuelle Indexverwaltung

### ArrayList<E>: Dynamische Arrays

**Was ist ArrayList?**

ArrayList ist ein **dynamisches Array**, das:
- Automatisch wächst, wenn Elemente hinzugefügt werden
- Indexierten Zugriff wie Arrays bietet (`get(index)`)
- List-Schnittstelle implementiert

**Generic-Typparameter `<E>`**:
- `<E>` ist Platzhalter für Elementtyp
- Beispiel: `ArrayList<Rover>` bedeutet "ArrayList von Rovern"
- Bietet Typ-Sicherheit zur Kompilierzeit


[ASCII Diagram Description: Nebeneinandervergleich zwischen Fixed-Size Array auf der linken Seite und dynamischem ArrayList auf der rechten Seite, zeigt Syntax-Unterschiede und Wachstumsfähigkeiten.]

```
  ARRAY (Feste Größe)                 ARRAYLIST (Dynamische Größe)

  int[] numbers = new int[5];         ArrayList<Integer> numbers =
                                          new ArrayList<>();

  [ 10 | 20 | 30 | __ | __ ]         [ 10 | 20 | 30 ]
    0    1    2    3    4               0    1    2

  Größe: 5 (fest, kann nicht ändern) Größe: 3 (kann wachsen/schrumpfen)

  numbers[0] = 10;                    numbers.add(10);
  numbers[1] = 20;                    numbers.add(20);
  numbers[2] = 30;                    numbers.add(30);

  Kann 6. Element nicht hinzufügen!   numbers.add(40);  // Wächst automatisch!
                                      [ 10 | 20 | 30 | 40 ]
                                        0    1    2    3

  Länge: numbers.length              Größe: numbers.size()
  (eigenschaft, keine klammern)      (method, mit klammern)
```

**Beschriftung:** Arrays haben feste Größe; ArrayList wächst bei Bedarf dynamisch.

**Allgemeine Operationen**:

```java
import java.util.ArrayList;

// Leeres ArrayList erstellen
ArrayList<Rover> fleet = new ArrayList<>();

// Elemente hinzufügen (zum Ende anhängen)
fleet.add(new Rover("Spirit", 100));
fleet.add(new Rover("Opportunity", 90));
fleet.add(new Rover("Curiosity", 95));

// Element nach Index abrufen (0-basiert)
Rover first = fleet.get(0);           // Spirit
Rover second = fleet.get(1);          // Opportunity

// Größe
int count = fleet.size();              // 3

// Enthält-Prüfung
boolean hasSpirit = fleet.contains(first); // true

// Nach Index entfernen
fleet.remove(0);                       // Entfernt Spirit

// Nach Objekt entfernen
fleet.remove(second);                  // Entfernt Opportunity

// Set (an Index ersetzen)
fleet.set(0, new Rover("Perseverance", 100));

// Alle Elemente löschen
fleet.clear();

// Prüfe ob leer
boolean isEmpty = fleet.isEmpty();     // true
```

**Iterationsmuster**:

```java
// For-each Schleife (empfohlen für einfache Iteration)
for (Rover rover : fleet) {
    System.out.println(rover.getId());
}

// Index-basierte Schleife (wenn Sie Index benötigen)
for (int i = 0; i < fleet.size(); i++) {
    Rover rover = fleet.get(i);
    System.out.println("Index " + i + ": " + rover.getId());
}

// Iterator (für sicheres Entfernen während Iteration)
Iterator<Rover> iterator = fleet.iterator();
while (iterator.hasNext()) {
    Rover rover = iterator.next();
    if (rover.getEnergyLevel() < 20) {
        iterator.remove(); // Sicheres Entfernen!
    }
}
```

**Leistungsmerkmale**:

| Vorgang | Zeit-Komplexität | Anmerkungen |
|-----------|----------------|-------|
| `add(element)` | O(1) amortisiert | Gelegentliche Größenänderung O(n) |
| `get(index)` | O(1) | Direkter Array-Zugriff |
| `set(index, element)` | O(1) | Direkter Array-Zugriff |
| `remove(index)` | O(n) | Verschiebt Elemente |
| `contains(element)` | O(n) | Lineare Suche |
| `size()` | O(1) | Zwischengespeicherter Wert |

**Wann ArrayList verwenden**:
- Benötigen indexierten Zugriff (häufiger `get(i)`)
- Häufig durchlaufen (schnelle Durchquerung)
- Häufig zum Ende hinzufügen (O(1) amortisiert)
- Selten von Mitte entfernen

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

### HashMap<K,V>: Schlüssel-basierte Lookups

**Was ist HashMap?**

HashMap ist ein **Schlüssel-Wert-Speicher**, der:
- Paare speichert: Schlüssel → Wert
- O(1) durchschnittliche Suche nach Schlüssel bietet
- Map-Schnittstelle implementiert

**Generic-Typparameter `<K,V>`**:
- `<K>` ist Schlüsseltyp
- `<V>` ist Werttyp
- Beispiel: `HashMap<String, SensorReading>` bedeutet "String-Schlüssel, SensorReading-Werte"


[ASCII Diagram Description: HashMap-interne Struktur zeigt wie Schlüssel gehasht wird um Bucket zu finden der Wert enthält, mit zwei Beispieleinträgen demonstriert O(1) Lookup.]

```
  HashMap<String, SensorReading> registry = new HashMap<>();

  registry.put("TEMP-01", new SensorReading(-42,5, "°C"));
  registry.put("RAD-05", new SensorReading(0,25, "mSv"));

  Interne Struktur:

    Schlüssel      Hash-Funktion       Bucket       Wert
  +---------+       |              +--------+  +--------------+
  |"TEMP-01"|  -->  |  hash()  --> | Bucket |  | SensorReading|
  +---------+       |              |   3    |  | -42,5, "°C"  |
                    |              +--------+  +--------------+

  +---------+       |              +--------+  +--------------+
  |"RAD-05" |  -->  |  hash()  --> | Bucket |  | SensorReading|
  +---------+       |              |   7    |  | 0,25, "mSv"  |
                    |              +--------+  +--------------+

  Abruf:
  SensorReading temp = registry.get("TEMP-01");
                        |
                   hash("TEMP-01") -> Bucket 3 -> Wert abrufen

  O(1) durchschnittliche Suchzeit!
```

**Beschriftung:** HashMap nutzt Hash-Funktion um Schlüssel in Buckets abzubilden für konstante Suchzeit.

**Allgemeine Operationen**:

```java
import java.util.HashMap;

// Leeres HashMap erstellen
HashMap<String, SensorReading> registry = new HashMap<>();

// Put (Schlüssel-Wert-Paar hinzufügen/aktualisieren)
registry.put("TEMP-001", new SensorReading(-63,0, "°C"));
registry.put("PRES-002", new SensorReading(610,0, "Pa"));

// Wert nach Schlüssel abrufen
SensorReading temp = registry.get("TEMP-001");

// Prüfe ob Schlüssel existiert
boolean hasSensor = registry.containsKey("TEMP-001"); // true

// Prüfe ob Wert existiert (weniger häufig)
boolean hasValue = registry.containsValue(temp);

// Nach Schlüssel entfernen
SensorReading removed = registry.remove("TEMP-001");

// Größe
int count = registry.size();

// Alle Einträge löschen
registry.clear();

// Prüfe ob leer
boolean isEmpty = registry.isEmpty();
```

**Kritisch: Null-Prüfung bei get()**:

```java
// get() gibt NULL zurück wenn Schlüssel nicht existiert!
SensorReading reading = registry.get("MISSING-999");

// FALSCH: Verursacht NullPointerException!
double value = reading.getValue(); // reading ist null!

// RICHTIG: Erst auf null prüfen
SensorReading reading = registry.get("TEMP-001");
if (reading != null) {
    double value = reading.getValue(); // Sicher!
} else {
    System.out.println("Sensor nicht gefunden");
}

// ALTERNATIVE: Erst containsKey nutzen
if (registry.containsKey("TEMP-001")) {
    SensorReading reading = registry.get("TEMP-001");
    // Garantiert nicht-null hier
}
```

**Iterationsmuster**:

```java
// Über Schlüssel durchlaufen
for (String sensorId : registry.keySet()) {
    System.out.println("Schlüssel: " + sensorId);
}

// Über Werte durchlaufen
for (SensorReading reading : registry.values()) {
    System.out.println("Wert: " + reading);
}

// Über Einträge durchlaufen (Schlüssel-Wert-Paare)
for (Map.Entry<String, SensorReading> entry : registry.entrySet()) {
    String key = entry.getKey();
    SensorReading value = entry.getValue();
    System.out.println(key + " → " + value);
}
```

**Leistungsmerkmale**:

| Vorgang | Zeit-Komplexität | Anmerkungen |
|-----------|----------------|-------|
| `put(key, value)` | O(1) durchschnittlich | Gelegentliche Größenänderung O(n) |
| `get(key)` | O(1) durchschnittlich | Hash-basierte Suche |
| `containsKey(key)` | O(1) durchschnittlich | Hash-basierte Prüfung |
| `remove(key)` | O(1) durchschnittlich | Hash-basierte Entfernung |
| `size()` | O(1) | Zwischengespeicherter Wert |

**Wann HashMap verwenden**:
- Benötigen schnelle Suche nach Schlüssel (O(1) vs. O(n) für ArrayList)
- Natürliche Schlüssel-Wert-Zuordnungen (ID → Objekt)
- Eindeutige Schlüssel (keine Duplikate)
- Reihenfolge ist egal

### ArrayList vs HashMap: Wann welche verwenden

| Szenario | ArrayList verwenden | HashMap verwenden |
|----------|---------------|-------------|
| **Benötigen indexierten Zugriff** | ✓ `get(0)`, `get(1)` | ✗ Keine Indizes |
| **Benötigen Schlüssel-Lookup** | ✗ Erfordert lineare Suche | ✓ `get("TEMP-001")` |
| **Reihenfolge ist wichtig** | ✓ Einfügungsreihenfolge | ✗ Keine garantierte Reihenfolge |
| **Duplikate erlaubt** | ✓ Gleiches Objekt mehrmals | ✗ Schlüssel eindeutig |
| **Häufig zum Ende hinzufügen** | ✓ O(1) amortisiert | — |
| **Häufige Suche** | ✗ O(n) lineare Suche | ✓ O(1) Hash-Lookup |
| **Häufig durchlaufen** | ✓ Schnelle Durchquerung | ✓ Kann durchlaufen |
| **Aus Mitte entfernen** | ✗ O(n) verschiebt Elemente | — |

**Beispiele**:

```java
// Flottenmanagement: indexierter Zugriff, Iteration
ArrayList<Rover> fleet = new ArrayList<>();
fleet.add(rover);
Rover first = fleet.get(0);
for (Rover rover : fleet) { ... }

// Ausrüstungsregister: Schlüssel-Lookup nach ID
HashMap<String, Equipment> registry = new HashMap<>();
registry.put("ROV-001", rover);
Equipment equip = registry.get("ROV-001"); // O(1) Lookup!

// Task-Warteschlange: sortierte Verarbeitung
LinkedList<Task> taskQueue = new LinkedList<>();
taskQueue.addFirst(urgentTask);  // Zum Anfang hinzufügen
Task next = taskQueue.removeFirst(); // Aus Anfang verarbeiten
```

### LinkedList<E>: Alternative zu ArrayList

**Was ist LinkedList?**

LinkedList ist eine **doppelt verlinkte Liste**, die:
- Jedes Element verlinkt sich zu nächstem und vorherigem
- Schnelles Einfügen/Löschen an den Enden (O(1))
- Langsamerer indexierter Zugriff (O(n))

**Wann LinkedList statt ArrayList verwenden**:

| Vorgang | ArrayList | LinkedList |
|-----------|-----------|------------|
| Nach Index abrufen | O(1) ✓ | O(n) ✗ |
| Zum Ende hinzufügen | O(1) ✓ | O(1) ✓ |
| Zum Anfang hinzufügen | O(n) ✗ | O(1) ✓ |
| Aus Mitte entfernen | O(n) ✗ | O(n) ✗ |
| Speicher-Overhead | Niedriger | Höher (Verknüpfungszeiger) |

**LinkedList verwenden wenn**:
- Häufiges Einfügen/Löschen am Anfang
- Implementierung von Warteschlange (FIFO) oder Deque
- Selten nach Index abrufen

**ArrayList verwenden wenn** (am häufigsten):
- Häufiger indexierter Zugriff
- Meist zum Ende hinzufügen
- Häufig durchlaufen
- **Standardwahl** für die meisten Szenarien

**Beispiel: Task-Warteschlange**:
```java
LinkedList<Task> taskQueue = new LinkedList<>();

// Warteschlangen-Operationen (FIFO - First In, First Out)
taskQueue.addLast(task);          // Einreihen (zum Ende hinzufügen)
Task next = taskQueue.removeFirst(); // Ausreihen (von Anfang entfernen)

// Stack-Operationen (LIFO - Last In, First Out)
taskQueue.addFirst(task);         // Push (zum Anfang hinzufügen)
Task top = taskQueue.removeFirst();  // Pop (von Anfang entfernen)
```


[ASCII Diagram Description: Tree diagram showing Collection interfaces at top with List, Set, and Map branches, and their common implementations below including ArrayList, LinkedList, HashSet, and HashMap.]

```
                        +--------------+
                        |  Sammlung    |
                        +--------------+
                               |
                +--------------+----------------+
                |              |                |
         +------+------+  +----+-----+   +------+------+
         |    Liste   |  |  Menge   |   |   Karte     |
         | (sortiert) |  | (eindeutig)| (schlüssel-wert)|
         +-------------+  +----------+   +-------------+
               |                |              |
        +------+------+         |         +----+----+
        |             |         |         |         |
   +----+-----+  +----+-----+  ++-+  +----+----+  +-+----+
   | ArrayList|  |LinkedList|  |HashSet|  |HashMap|  |TreeMap|
   +----------+  +----------+  +-------+  +-------+  +-------+
   | Dynamisch|  | Verlinkt |  | Keine |  | Schlüs->| Sortiert|
   | Array    |  | Knoten   |  | Dupl. |  | Wert    | Schlüs.|
   | O(1) get |  | O(1) add |  | Schnell| O(1)    | O(log n)|
   +----------+  | am Ende  |  | Lookup | Lookup  | Lookup |
                 +----------+  +-------+  +--------+  +-------+
```

**Beschriftung:** Java-Sammlungshierarchie zeigt Schnittstellen und häufige Implementierungen.

### Sichere Iteration mit Iterator.remove()

**Problem: ConcurrentModificationException**:

```java
// FALSCH: Sammlung während For-each Schleife modifizieren
for (Rover rover : fleet) {
    if (rover.getEnergyLevel() < 20) {
        fleet.remove(rover); // FEHLER!
    }
}
```

**Warum es fehlschlägt**:
- For-each Schleife nutzt internen Iterator
- Entfernen über `fleet.remove()` modifiziert Sammlung
- Iterator erkennt Änderung und wirft Ausnahme (Fail-fast-Verhalten)

**Lösung: Iterator.remove() verwenden**:

```java
// RICHTIG: Iterator.remove() für sicheres Löschen verwenden
Iterator<Rover> iterator = fleet.iterator();
while (iterator.hasNext()) {
    Rover rover = iterator.next();
    if (rover.getEnergyLevel() < 20) {
        iterator.remove(); // Sicheres Entfernen!
    }
}
```

**Warum es funktioniert**:
- Iterator kennt das Entfernen (hat es durchgeführt)
- Keine gleichzeitige Änderung erkannt
- Interner Status bleibt konsistent

**Regel**: Verwenden Sie immer `Iterator.remove()` beim Entfernen während Iteration.

### Sammlungen-Zusammenfassung

**Wichtige Erkenntnisse**:

1. **ArrayList**: Dynamisches Array, indexierter Zugriff, O(1) get/add
2. **HashMap**: Schlüssel-Wert-Speicher, O(1) Lookup, eindeutige Schlüssel
3. **LinkedList**: Doppelt verlinkt, O(1) add/remove an Enden, O(n) indexierter Zugriff
4. **Generika**: `<E>`, `<K,V>` stellen Typ-Sicherheit sicher
5. **Iterator.remove()**: Sicheres Löschen während Iteration
6. **Null-Prüfung**: Immer HashMap.get() Ergebnis auf null prüfen

**Sammlungs-Auswahlentscheidungsbaum**:

```
Benötigen Sie Schlüssel-Lookup nach ID?
├─ Ja → HashMap<K,V>
└─ Nein → Benötigen indexierten Zugriff?
         ├─ Ja → ArrayList<E>
         └─ Nein → Häufiges Add/Remove am Anfang?
                  ├─ Ja → LinkedList<E>
                  └─ Nein → ArrayList<E> (Standard)
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## JUnit-Testen

### Warum automatisiertes Testen?

**Problem: Manuelles Testen**:

```java
// Lektion 9 Ansatz: manuelles Konsolen-Testen
public static void main(String[] args) {
    Rover rover = new Rover("Test", 100);
    rover.move("Zone Alpha");

    // Manuelle Verifikation: Konsole lesen, Ausgabe prüfen
    System.out.println("Energy: " + rover.getEnergyLevel());
    // Erwartet: 85% (100 - 15)
    // Hat es funktioniert? Sie prüfen manuell!
}
```

**Probleme**:
- **Mühsam**: Programm ausführen, Ausgabe lesen, jedes Mal manuell verifizieren
- **Fehleranfällig**: Leicht Fehler zu übersehen
- **Nicht reproduzierbar**: Keine Aufzeichnung was getestet wurde
- **Regressions-anfällig**: Änderungen brechen alte Features, Sie bemerken es nicht
- **Zeitaufwendig**: Alles nach jeder Änderung neu testen

**Lösung: Automatisiertes Testen mit JUnit**:

```java
@Test
public void testRoverMove() {
    Rover rover = new Rover("Test", 100);
    rover.move("Zone Alpha");

    // Automatisierte Verifikation: Assertions prüfen
    assertEquals(85, rover.getEnergyLevel());
    // Test BESTANDEN oder FEHLGESCHLAGEN automatisch!
}
```

**Vorteile**:
- **Schnell**: Alle Tests in Sekunden ausführen
- **Zuverlässig**: Computer verifikiert, wird nie müde
- **Reproduzierbar**: Gleiche Tests, gleiche Ergebnisse jedes Mal
- **Regressions-Vermeidung**: Fängt Bugs wenn Code sich ändert
- **Dokumentation**: Tests zeigen erwartetes Verhalten
- **Vertrauen**: Wissen Ihr Code funktioniert

### JUnit-Grundlagen

**Was ist JUnit?**

JUnit ist ein **Test-Framework**, das:
- Anmerkungen (`@Test`, `@Before`) bereitstellt um Test-Methoden zu markieren
- Assertions (`assertEquals`, `assertTrue`) bereitstellt um Verhalten zu verifizieren
- Tests automatisch ausführt und Ergebnisse meldet (grün/rot)
- Mit IDEs integriert ist (BlueJ, IntelliJ, Eclipse)


[ASCII Diagram Description: Test class structure showing @Test annotation marking test methods, assertion methods for verification, and arrange-act-assert pattern organization.]

```
  +-----------------------------------------------------------+
  |                    RoverTest (Test-Klasse)                |
  +-----------------------------------------------------------+
  |                                                           |
  |  @Test                                                    |
  |  public void testRoverMove() {                            |
  |      // ARRANGE: Test-Daten einrichten                    |
  |      Rover rover = new Rover("Test", 100);                |
  |                                                           |
  |      // ACT: Aktion ausführen                             |
  |      rover.move("Zone Alpha");                            |
  |                                                           |
  |      // ASSERT: Ergebnis verifizieren                     |
  |      assertEquals(85, rover.getEnergyLevel());            |
  |  }                                                        |
  |                                                           |
  |  @Test                                                    |
  |  public void testRoverRecharge() {                        |
  |      // ARRANGE                                           |
  |      Rover rover = new Rover("Test", 50);                 |
  |                                                           |
  |      // ACT                                               |
  |      rover.recharge();                                    |
  |                                                           |
  |      // ASSERT                                            |
  |      assertTrue(rover.getEnergyLevel() > 50);             |
  |  }                                                        |
  |                                                           |
  |  Assertion-Methoden:                                      |
  |  - assertEquals(erwartet, aktuell)                        |
  |  - assertTrue(bedingung)                                  |
  |  - assertFalse(bedingung)                                 |
  |  - assertNotNull(objekt)                                  |
  |  - assertNull(objekt)                                     |
  +-----------------------------------------------------------+
```

**Beschriftung:** JUnit Test-Struktur mit @Test Anmerkungen und Arrange-Act-Assert Muster.

**Einfaches Test-Beispiel**:

```java
import org.junit.Test;
import static org.junit.Assert.*;

public class RoverTest {

    @Test
    public void testRoverMove() {
        // Arrange: Test-Daten einrichten
        Rover rover = new Rover("Test", 100);

        // Act: Aktion ausführen
        rover.move("Zone Alpha");

        // Assert: Ergebnis verifizieren
        assertEquals(85, rover.getEnergyLevel());
    }
}
```

**Test-Struktur (AAA-Muster)**:
1. **Arrange**: Test-Daten und Vorbedingungen einrichten
2. **Act**: Zu testende Methode ausführen
3. **Assert**: Verifiziere dass Ergebnis Erwartungen entspricht

### JUnit-Anmerkungen

**@Test**: Markiert Methode als Test
```java
@Test
public void testMethodName() {
    // Test-Code
}
```
- JUnit führt diese Methode automatisch aus
- Methode muss `public void` mit keinen Parametern sein
- Nutzen Sie aussagekräftige Namen: `testCalculateDistance()` nicht `test1()`

**@Before** (JUnit 4) / **@BeforeEach** (JUnit 5): Läuft vor jedem Test
```java
@Before  // JUnit 4
public void setUp() {
    // Gemeinsame Test-Daten initialisieren
    rover = new Rover("Test", 100);
}

@Test
public void testA() {
    // rover ist bereits von setUp() initialisiert
}

@Test
public void testB() {
    // setUp() läuft wieder, frische Rover-Instanz
}
```

**@After** (JUnit 4) / **@AfterEach** (JUnit 5): Läuft nach jedem Test
```java
@After  // JUnit 4
public void tearDown() {
    // Ressourcen bereinigen (Dateien schließen, Verbindungen, usw.)
}
```

**@BeforeClass** / **@AfterClass**: Läuft einmal für gesamte Test-Klasse
```java
@BeforeClass
public static void setUpClass() {
    // Teure Einrichtung (läuft einmal)
    // Beispiel: Mit Datenbank verbinden
}

@AfterClass
public static void tearDownClass() {
    // Aufräumen nach allen Tests
    // Beispiel: Datenbank-Verbindung schließen
}
```

### Assertions: Verhalten verifizieren

**assertEquals(erwartet, aktuell)**: Prüfe ob zwei Werte gleich sind
```java
@Test
public void testCalculateDistance() {
    double distance = MissionSystem.calculateDistance(0, 0, 3, 4);
    assertEquals(5.0, distance, 0.001); // Delta für Fließkomma-Vergleich
}
```

**assertTrue(bedingung)**: Prüfe ob Bedingung wahr ist
```java
@Test
public void testRoverImplementsInterface() {
    Rover rover = new Rover("Test", 100);
    assertTrue(rover instanceof IMissionUnit);
}
```

**assertFalse(bedingung)**: Prüfe ob Bedingung falsch ist
```java
@Test
public void testFleetNotEmpty() {
    fleet.add(rover);
    assertFalse(fleet.isEmpty());
}
```

**assertNotNull(objekt)**: Prüfe ob Objekt nicht null ist
```java
@Test
public void testGetRoverById() {
    Rover found = fleet.getRoverById("ROV-001");
    assertNotNull(found);
}
```

**assertNull(objekt)**: Prüfe ob Objekt null ist
```java
@Test
public void testGetMissingRover() {
    Rover notFound = fleet.getRoverById("MISSING");
    assertNull(notFound);
}
```

**assertSame(erwartet, aktuell)**: Prüfe ob gleiche Objekt-Referenz
```java
@Test
public void testSingletonInstance() {
    MissionControl control1 = MissionControl.getInstance();
    MissionControl control2 = MissionControl.getInstance();
    assertSame(control1, control2); // Gleiches Objekt
}
```

**fail(message)**: Erzwinge Test-Fehler
```java
@Test
public void testExceptionThrown() {
    try {
        rover.setEnergyLevel(-10); // Sollte Ausnahme werfen
        fail("Expected IllegalArgumentException");
    } catch (IllegalArgumentException e) {
        // Test besteht (Ausnahme wie erwartet geworfen)
    }
}
```

### Test-Fixtures: Duplikation reduzieren

**Problem: Wiederholter Einrichtungs-Code**:

```java
@Test
public void testA() {
    Rover rover = new Rover("Test", 100);
    rover.setPosition(0, 0);
    // Test-Code mit Rover
}

@Test
public void testB() {
    Rover rover = new Rover("Test", 100);
    rover.setPosition(0, 0);
    // Anderer Test, gleiche Einrichtung
}
```

**Lösung: Test-Fixtures mit @Before**:

```java
public class RoverTest {
    private Rover rover; // Fixture-Feld

    @Before
    public void setUp() {
        // Läuft vor JEDEM Test
        rover = new Rover("Test", 100);
        rover.setPosition(0, 0);
    }

    @Test
    public void testA() {
        // rover ist bereits initialisiert
        rover.move("Zone Alpha");
        assertEquals(85, rover.getEnergyLevel());
    }

    @Test
    public void testB() {
        // setUp() läuft wieder, frischer Rover
        assertEquals(100, rover.getEnergyLevel());
    }
}
```

**Vorteile**:
- Reduziert Code-Duplikation
- Stellt konsistente Test-Einrichtung sicher
- Frische Fixtures für jeden Test (Tests beeinflussen sich nicht)

### Test-Getriebene Entwicklung (TDD)

**Red/Green/Refactor-Zyklus**:

1. **ROT**: Fehlgeschlagener Test schreiben (Methode existiert nicht oder hat Fehler)
2. **GRÜN**: Methode implementieren um Test zu bestehen (minimaler Code)
3. **REFACTOR**: Code aufräumen während Tests grün bleiben

**Beispiel: TDD-Arbeitsablauf**:

**Schritt 1 - ROT: Fehlgeschlagener Test ZUERST schreiben**:
```java
@Test
public void testFindNearestRover() {
    fleet.add(new Rover("R1", 0, 0));
    fleet.add(new Rover("R2", 5, 5));
    fleet.add(new Rover("R3", 10, 10));

    Rover nearest = fleet.findNearestRover(10, 10);

    assertEquals("R3", nearest.getId());
}
```

Test ausführen → **ROT** (fehlgeschlagen weil `findNearestRover()` nicht existiert)

**Schritt 2 - GRÜN: Methode implementieren um Test zu bestehen**:
```java
public Rover findNearestRover(double x, double y) {
    if (fleet.isEmpty()) return null;

    Rover nearest = fleet.get(0);
    double minDist = nearest.distanceTo(x, y);

    for (Rover rover : fleet) {
        double dist = rover.distanceTo(x, y);
        if (dist < minDist) {
            minDist = dist;
            nearest = rover;
        }
    }
    return nearest;
}
```

Test ausführen → **GRÜN** (bestanden!)

**Schritt 3 - REFACTOR: Aufräumen (optional)**:
```java
// Vielleicht Distanzberechnung extrahieren, optimieren, usw.
// Tests sind immer noch grün nach Refactor → sicher!
```

**TDD-Vorteile**:
- **Tests leiten Design**: Test zuerst schreiben erzwingt API-Gedanken
- **Vertrauen**: Wenn Tests bestehen, funktioniert Code
- **Regressions-Vermeidung**: Tests fangen Bugs wenn Sie später etwas brechen
- **Dokumentation**: Tests zeigen wie Code zu verwenden ist

### Test-Best-Practices

**1. Öffentlichen Vertrag testen, nicht Implementierung**:

```java
// FALSCH: Private Implementierungsdetails testen
@Test
public void testInternalCacheSize() {
    // Testen Sie nicht private Felder oder Methoden!
}

// RICHTIG: Öffentliches Verhalten testen
@Test
public void testGetRoverReturnsCorrectRover() {
    fleet.add(rover);
    Rover found = fleet.getRoverById("ROV-001");
    assertEquals(rover, found);
}
```

**2. Aussagekräftige Test-Namen verwenden**:

```java
// SCHLECHT: Unklar was getestet wird
@Test public void test1() { ... }
@Test public void test2() { ... }

// GUT: Klar, selbst-dokumentierend
@Test public void testAddRoverIncreasesFleetSize() { ... }
@Test public void testRemoveNonexistentRoverReturnsFalse() { ... }
@Test public void testFindNearestRoverReturnsClosestOne() { ... }
```

**3. Normale Fälle UND Grenzfälle testen**:

```java
@Test
public void testCalculateDistance_NormalCase() {
    double dist = calculateDistance(0, 0, 3, 4);
    assertEquals(5.0, dist, 0.001);
}

@Test
public void testCalculateDistance_ZeroDistance() {
    double dist = calculateDistance(0, 0, 0, 0);
    assertEquals(0.0, dist, 0.001);
}

@Test
public void testCalculateDistance_NegativeCoordinates() {
    double dist = calculateDistance(-3, -4, 0, 0);
    assertEquals(5.0, dist, 0.001);
}
```

**4. Tests unabhängig halten**:

```java
// FALSCH: Tests hängen voneinander ab
@Test public void testA() { fleet.add(rover); }
@Test public void testB() { // Annahme: Rover von testA ist da } // ZERBRECHLICH!

// RICHTIG: Jeder Test ist unabhängig
@Test
public void testA() {
    fleet.add(rover);
    // Test-Code
}

@Test
public void testB() {
    fleet.add(rover); // Richten Sie eigene Daten ein
    // Test-Code
}
```

**5. Eine Assertion pro Konzept (nicht unbedingt pro Test)**:

```java
// Akzeptabel: Verwandte Assertions testen gleiches Konzept
@Test
public void testFleetAddRemove() {
    assertEquals(0, fleet.size()); // Startet leer
    fleet.add(rover);
    assertEquals(1, fleet.size()); // Nach Hinzufügen
    fleet.remove(rover);
    assertEquals(0, fleet.size()); // Nach Entfernen
}

// Aber separate Tests für verschiedene Konzepte
@Test public void testFleetAdd() { ... }
@Test public void testFleetRemove() { ... }
@Test public void testFleetSearch() { ... }
```

### Fallback: Testen ohne JUnit

**Wenn JUnit nicht verfügbar ist**, nutzen Sie manuelles Test-Harness:

```java
public class ManualTests {

    public static void runTests() {
        int passed = 0;
        int failed = 0;

        // Test 1
        try {
            testCalculateDistance();
            System.out.println("✓ testCalculateDistance BESTANDEN");
            passed++;
        } catch (AssertionError e) {
            System.out.println("✗ testCalculateDistance FEHLGESCHLAGEN: " + e.getMessage());
            failed++;
        }

        // Test 2
        try {
            testFleetAddRemove();
            System.out.println("✓ testFleetAddRemove BESTANDEN");
            passed++;
        } catch (AssertionError e) {
            System.out.println("✗ testFleetAddRemove FEHLGESCHLAGEN: " + e.getMessage());
            failed++;
        }

        System.out.println("\nTests durchgeführt: " + (passed + failed));
        System.out.println("Bestanden: " + passed);
        System.out.println("Fehlgeschlagen: " + failed);
    }

    public static void testCalculateDistance() {
        double dist = MissionSystem.calculateDistance(0, 0, 3, 4);
        assert Math.abs(dist - 5.0) < 0.001 : "Erwartet 5.0, bekam " + dist;
    }

    public static void testFleetAddRemove() {
        FleetManager fleet = new FleetManager();
        assert fleet.getFleetSize() == 0 : "Flotte sollte leer starten";

        fleet.add(new Rover("R1", 100));
        assert fleet.getFleetSize() == 1 : "Flotte sollte 1 Rover nach Hinzufügen haben";
    }

    public static void main(String[] args) {
        runTests();
    }
}
```

**Beschränkungen vs. JUnit**:
- Keine IDE-Integration (grün/rot visuelles Feedback)
- Manueller Test-Runner
- Weniger ausgefeilte Fehlerberichterstattung
- Keine Test-Fixtures (@Before)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Strategy-Entwurfsmuster

### Was sind Entwurfsmuster?

**Definition**: Entwurfsmuster sind **bewährte Lösungen** zu **häufigen Problemen** in der Softwaredesign.

**Analogie**: Wie architektonische Baupläne für Gebäude:
- Problem: Brücke über Fluss benötigt
- Muster: Hängebrücke, Bogenbrücke, Fachwerk-Brücke
- Wählen Sie Muster basierend auf Kontext (Spannweite, Last, Materialien)

**Vorteile**:
- **Wiederverwendbarkeit**: Das Rad nicht neu erfinden
- **Kommunikation**: Entwickler verstehen "Strategy-Muster" sofort
- **Best Practices**: Bewährt in realen Projekten
- **Flexibilität**: Design für Änderungen

### Strategy-Muster: Übersicht

**Problem**: Verschiedene Algorithmen austauschbar nutzen und zur Laufzeit wechseln können.

**Beispiel**: Rover-Navigation
- Felsiges Terrain → A*-Pfadfindung (optimal aber langsam)
- Flaches Terrain → Greedy gerade Linie (schnell aber kann Hindernisse nicht ausweichen)
- Sand-Terrain → Vorsichtige Navigation (verhindert Steckenbleiben)

**Ohne Muster** (❌ Unflexibel):
```java
public class Rover {
    private String navigationType;

    public Path navigate(Point start, Point end) {
        if (navigationType.equals("A*")) {
            // A*-Algorithmus-Code hier
        } else if (navigationType.equals("Greedy")) {
            // Greedy-Algorithmus-Code hier
        } else if (navigationType.equals("Cautious")) {
            // Vorsichtig-Algorithmus-Code hier
        }
        // Probleme:
        // - Alle Algorithmen in einer Methode (überaufgeblasen)
        // - Neuen Algorithmus hinzufügen erfordert Rover-Klasse ändern
        // - Schwer Algorithmen unabhängig zu testen
    }
}
```

**Mit Strategy-Muster** (✓ Flexibel):
```java
// Strategy-Schnittstelle
public interface NavigationStrategy {
    Path navigate(Point start, Point end);
}

// Konkrete Strategien
public class AStarStrategy implements NavigationStrategy {
    public Path navigate(Point start, Point end) {
        // A*-Algorithmus
    }
}

public class GreedyStrategy implements NavigationStrategy {
    public Path navigate(Point start, Point end) {
        // Greedy-Algorithmus
    }
}

// Context (Rover) nutzt Strategy
public class Rover {
    private NavigationStrategy strategy;

    public void setNavigationStrategy(NavigationStrategy strategy) {
        this.strategy = strategy;
    }

    public Path navigate(Point start, Point end) {
        return strategy.navigate(start, end); // Delegation!
    }
}

// Verwendung: Laufzeit-Strategy-Austausch
Rover rover = new Rover();
rover.setNavigationStrategy(new AStarStrategy()); // Nutzen Sie A*
Path path1 = rover.navigate(p1, p2);

rover.setNavigationStrategy(new GreedyStrategy()); // Wechsel zu Greedy!
Path path2 = rover.navigate(p1, p2); // Anderes Verhalten, gleicher Methodenaufruf
```

**Vorteile**:
- **Flexibilität**: Tauschen Sie Algorithmen zur Laufzeit
- **Erweiterbarkeit**: Fügen Sie neue Strategien ohne Rover zu ändern
- **Testbarkeit**: Testen Sie Strategien unabhängig
- **Clean Code**: Jeder Algorithmus in separater Klasse
- **Open/Closed-Prinzip**: Offen für Erweiterung, geschlossen für Änderung


[ASCII Diagram Description: Strategy pattern diagram showing NavigationStrategy interface at top, two concrete strategy implementations below, and Rover context class that uses and swaps strategies at runtime.]

```
                 +----------------------+
                 | NavigationStrategy   |
                 |    (schnittstelle)   |
                 +----------------------+
                 | + navigate(start,end)|
                 +----------------------+
                          △
                          : implementiert
              +-----------+----------+
              :                      :
     +--------+--------+     +-------+--------+
     | AStarStrategy   |     | GreedyStrategy |
     +-----------------+     +----------------+
     |+ navigate()     |     |+ navigate()    |
     |  (optimaler Pfad)|    |  (gerade Linie)|
     +-----------------+     +----------------+

  +------------------------------------------+
  |            Rover (Context)               |
  +------------------------------------------+
  | - strategy: NavigationStrategy           |
  +------------------------------------------+
  | + setNavigationStrategy(strategy)        |
  | + navigate(start, end)                   |
  |     -> strategy.navigate(start, end)     |
  +------------------------------------------+
             |
             | nutzt
             v
  rover.setNavigationStrategy(new AStarStrategy());
  rover.navigate(A, B);  // Nutzt A*-Algorithmus

  rover.setNavigationStrategy(new GreedyStrategy());
  rover.navigate(A, B);  // Nutzt Greedy-Algorithmus

  Gleicher Rover, anderes Verhalten zur Laufzeit!
```

**Beschriftung:** Strategy-Muster ermöglicht Tausch von Algorithmen zur Laufzeit durch Komposition.

### Strategy-Muster: Struktur

**Muster-Komponenten**:

1. **Strategy-Schnittstelle**: Definiert Algorithmus-Vertrag
   ```java
   public interface NavigationStrategy {
       Path navigate(Point start, Point end);
   }
   ```

2. **Konkrete Strategien**: Implementieren verschiedene Algorithmen
   ```java
   public class AStarStrategy implements NavigationStrategy { ... }
   public class GreedyStrategy implements NavigationStrategy { ... }
   ```

3. **Context**: Nutzt Strategy (hält Referenz, delegiert)
   ```java
   public class Rover {
       private NavigationStrategy strategy; // HAT-EINE Strategy

       public void setNavigationStrategy(NavigationStrategy strategy) {
           this.strategy = strategy; // Setter zum Austausch
       }

       public Path navigate(Point start, Point end) {
           return strategy.navigate(start, end); // Delegation
       }
   }
   ```

4. **Client**: Wählt und setzt Strategy
   ```java
   Rover rover = new Rover();
   NavigationStrategy strategy = selectStrategyByTerrain(terrain);
   rover.setNavigationStrategy(strategy);
   rover.navigate(start, end);
   ```

**UML-Diagramm (Text-Darstellung)**:
```
┌───────────────────────┐
│  NavigationStrategy   │ (Schnittstelle)
│  «schnittstelle»      │
├───────────────────────┤
│ + navigate(start, end)│
└───────────────────────┘
         △
         │ implementiert
    ┌────┴────┐
    │         │
┌───┴────┐  ┌┴───────┐
│ AStar  │  │ Greedy │
│Strategy│  │Strategy│
└────────┘  └────────┘

       ┌───────────┐
       │   Rover   │ (Context)
       ├───────────┤
       │ - strategy│─────┐
       ├───────────┤     │ HAT-EINE
       │ + navigate│     │
       │ + setStra │     │
       └───────────┘     │
              │          │
              └──────────┘
             Delegiert zu Strategy
```

### Strategy-Muster: Implementierungsschritte

**Schritt 1: Strategy-Schnittstelle definieren**:
```java
public interface NavigationStrategy {
    /**
     * Berechne Navigationspfad von Start zu Ende
     * @param start Startposition
     * @param end   Ziel
     * @return Pfad mit Wegpunkten
     */
    Path navigate(Point start, Point end);

    /**
     * Hole Strategy-Name zum Protokollieren
     */
    String getStrategyName();
}
```

**Schritt 2: Konkrete Strategien implementieren**:
```java
public class AStarStrategy implements NavigationStrategy {
    @Override
    public Path navigate(Point start, Point end) {
        System.out.println("Nutze A*-Pfadfindung...");

        // A*-Algorithmus: optimaler Pfad, berücksichtigt Hindernisse
        Path path = new Path();
        // ... A*-Implementierung (vereinfacht für Demo)
        int waypoints = 12; // Mehr Wegpunkte = vorsichtige Navigation
        // ... generiere Wegpunkte die Hindernisse ausweichen
        path.setEstimatedTime(45); // Langsamer aber sicherer

        return path;
    }

    @Override
    public String getStrategyName() {
        return "A*-Pfadfindung";
    }
}

public class GreedyStrategy implements NavigationStrategy {
    @Override
    public Path navigate(Point start, Point end) {
        System.out.println("Nutze Greedy direkte Navigation...");

        // Greedy: gerade Linie, schnell aber kann Hindernisse treffen
        Path path = new Path();
        path.addWaypoint(start);
        path.addWaypoint(end); // Nur 2 Wegpunkte
        path.setEstimatedTime(20); // Schneller

        return path;
    }

    @Override
    public String getStrategyName() {
        return "Greedy (Direkt)";
    }
}
```

**Schritt 3: Context (Rover) mit Strategy erstellen**:
```java
public class Rover {
    private String roverId;
    private Point position;
    private NavigationStrategy strategy; // HAT-EINE Strategy

    public Rover(String id, Point position, NavigationStrategy strategy) {
        this.roverId = id;
        this.position = position;
        this.strategy = strategy;
    }

    /**
     * Setz Navigation-Strategy (Laufzeit-Austausch)
     */
    public void setNavigationStrategy(NavigationStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Navigiere zum Ziel (delegiert zu Strategy)
     */
    public Path navigate(Point destination) {
        System.out.println(roverId + " navigiert von " + position + " zu " + destination);

        // DELEGATION: Frag Strategy um Pfad zu berechnen
        Path path = strategy.navigate(position, destination);

        // Aktualisiere Position nach Navigation
        position = destination;

        return path;
    }

    public NavigationStrategy getNavigationStrategy() {
        return strategy;
    }
}
```

**Schritt 4: Client wählt und setzt Strategy**:
```java
public class MissionControl {

    /**
     * Wähle optimale Strategy basierend auf Terrain-Typ
     */
    public NavigationStrategy selectStrategyByTerrain(String terrain) {
        if (terrain.equalsIgnoreCase("ROCKY")) {
            return new AStarStrategy(); // Optimal für Hindernisse
        } else if (terrain.equalsIgnoreCase("FLAT")) {
            return new GreedyStrategy(); // Schnell für klares Terrain
        } else {
            return new AStarStrategy(); // Standard: sicherere Wahl
        }
    }

    public static void main(String[] args) {
        MissionControl control = new MissionControl();

        // Erstelle Rover mit initiale Strategy
        Rover spirit = new Rover("Spirit", new Point(0, 0), new AStarStrategy());

        // Navigiere mit A* (felsiges Terrain)
        spirit.navigate(new Point(50, 50));

        // Terrain wechselt zu flach → tausche Strategy!
        System.out.println("Terrain wechselt zu FLACH");
        spirit.setNavigationStrategy(control.selectStrategyByTerrain("FLAT"));

        // Navigiere mit Greedy (flaches Terrain)
        spirit.navigate(new Point(100, 100));
    }
}
```

### Strategy-Muster: Wann zu verwenden

**Verwenden Sie Strategy-Muster wenn**:
- Sie mehrere Algorithmen für gleiche Operation haben
- Algorithmen zur Laufzeit tauschen möchten
- Algorithmen vom Client-Code isolieren müssen
- Bedingungslogik wird komplex (`if-else` oder `switch` für Algorithmus-Auswahl)

**Beispiele**:
- **Sortieren**: Verschiedene Sortier-Algorithmen (QuickSort, MergeSort, InsertionSort)
- **Kompression**: Verschiedene Formate (ZIP, GZIP, TAR)
- **Zahlung**: Verschiedene Methoden (Kreditkarte, PayPal, Bitcoin)
- **Navigation**: Verschiedene Strategien (A*, Greedy, Dijkstra)
- **Preisgestaltung**: Verschiedene Strategien (RegularPrice, DiscountPrice, SalePrice)

**Verwenden Sie NICHT Strategy-Muster wenn**:
- Nur ein Algorithmus (Overkill)
- Algorithmus ändert sich nie
- Einfache Logik (Muster fügt Komplexität hinzu)

### Strategy-Muster: Vorteile & Trade-offs

**Vorteile**:
1. **Laufzeit-Flexibilität**: Tauschen Sie Algorithmen dynamisch
2. **Open/Closed-Prinzip**: Fügen Sie neue Strategien ohne Context zu ändern
3. **Einzelne Verantwortung**: Jede Strategy in separater Klasse
4. **Testbarkeit**: Mock-Strategien für Unit-Tests
5. **Eliminiert Bedingungen**: Keine ungeordneten if-else Ketten

**Trade-offs**:
1. **Mehr Klassen**: Jede Strategy ist separate Klasse
2. **Client muss Strategien kennen**: Client wählt welche Strategy zu verwenden
3. **Overhead für einfache Fälle**: Muster fügt Komplexität für triviale Algorithmen

### Strategy-Muster: Vergleich zu anderen Mustern

**Strategy vs. State-Muster**:
- **Strategy**: Verhalten ändert sich basierend auf Algorithmus-Wahl (Client entscheidet)
- **State**: Verhalten ändert sich basierend auf internem Zustand (Objekt entscheidet)

**Strategy vs. Template-Method**:
- **Strategy**: Ganzer Algorithmus austauschbar (Komposition, HAT-EINE)
- **Template-Method**: Schritte des Algorithmus anpassbar (Vererbung, IST-EINE)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Integration & Best Practices

### Alles zusammenbringen

**Professionelles Missions-System**:

```java
// 1. SCHNITTSTELLEN: Definieren Sie Verträge
public interface IMissionUnit {
    void executeMission();
    String sendReport();
}

// 2. SAMMLUNGEN: Verwalten Sie dynamische Daten
public class MissionControl {
    private List<IMissionUnit> units = new ArrayList<>(); // Polymorphe Sammlung
    private HashMap<String, Equipment> registry = new HashMap<>(); // Schlüssel-Lookup

    public void registerUnit(IMissionUnit unit) {
        units.add(unit);
    }

    public void executeAllMissions() {
        for (IMissionUnit unit : units) {
            unit.executeMission(); // Polymorphe Aufrufe
        }
    }

    public Equipment getEquipment(String id) {
        return registry.get(id); // O(1) Lookup
    }
}

// 3. STRATEGY-MUSTER: Austauschbare Algorithmen
public class Rover implements IMissionUnit {
    private NavigationStrategy strategy;

    public void navigate(Point dest) {
        strategy.navigate(position, dest); // Delegation
    }

    public void setNavigationStrategy(NavigationStrategy strategy) {
        this.strategy = strategy; // Laufzeit-Austausch
    }
}

// 4. TESTEN: Automatisierte Verifikation
public class MissionSystemTest {
    @Test
    public void testPolymorphicExecution() {
        List<IMissionUnit> units = new ArrayList<>();
        units.add(new Rover(...));
        units.add(new Orbiter(...));

        for (IMissionUnit unit : units) {
            unit.executeMission(); // Sollte nicht werfen
        }

        assertTrue(true); // Wenn wir hier ankommen, Test bestanden
    }
}
```

### Angewandte Design-Prinzipien

**1. Programmieren Sie gegen Schnittstellen, nicht Implementierung**:
```java
// FALSCH: Hängt von konkreter Klasse ab
public void commandUnit(Rover rover) {
    rover.executeMission();
}

// RICHTIG: Hängt von Schnittstelle ab
public void commandUnit(IMissionUnit unit) {
    unit.executeMission();
}
```

**2. Bevorzugen Sie Komposition über Vererbung**:
```java
// FALSCH: Vererbung für Verhaltens-Änderung
public class RoverWithAStar extends Rover {
    public void navigate() { /* A*-Algorithmus */ }
}
public class RoverWithGreedy extends Rover {
    public void navigate() { /* Greedy-Algorithmus */ }
}

// RICHTIG: Komposition mit Strategy-Muster
public class Rover {
    private NavigationStrategy strategy; // Komposition!

    public void navigate() {
        strategy.navigate(); // Delegieren
    }
}
```

**3. Open/Closed-Prinzip**:
- **Offen für Erweiterung**: Fügen Sie neue Strategien, Einheitstypen hinzu
- **Geschlossen für Änderung**: Ändern Sie bestehenden Code nicht

```java
// Neuen Einheitstyp hinzufügen: Implementieren Sie einfach Schnittstelle
public class SolarPanel implements IMissionUnit {
    // Keine Änderungen zu MissionControl!
}

// Neue Strategy hinzufügen: Implementieren Sie einfach Schnittstelle
public class DijkstraStrategy implements NavigationStrategy {
    // Keine Änderungen zu Rover!
}
```

### Code-Organisations-Best-Practices

**Paket-Struktur**:
```
mars.mission/
├── interfaces/
│   ├── IMissionUnit.java
│   ├── PowerConsumer.java
│   └── NavigationStrategy.java
├── units/
│   ├── Rover.java
│   ├── Orbiter.java
│   └── BaseStation.java
├── strategies/
│   ├── AStarStrategy.java
│   └── GreedyStrategy.java
├── collections/
│   ├── FleetManager.java
│   └── SensorRegistry.java
├── control/
│   └── MissionControl.java
└── tests/
    └── MissionSystemTest.java
```

**Benennungskonventionen**:
- Schnittstellen: `IMissionUnit` (Präfix mit I) oder `MissionUnit` (kein Präfix)
- Implementierungen: `Rover`, `Orbiter` (aussagekräftige Substantive)
- Strategien: `AStarStrategy`, `GreedyStrategy` (Algorithmus-Name + Strategy)
- Tests: `MissionSystemTest` (Klassen-Name + Test)
- Test-Methoden: `testMethodName_Scenario()` (aussagekräftig)

**Dokumentations-Standards**:
```java
/**
 * Navigiere zum Ziel mit aktuelle Strategy
 *
 * @param destination Ziel-Koordinaten
 * @return Pfad mit Wegpunkten und geschätzter Zeit
 * @throws IllegalStateException wenn Strategy nicht gesetzt
 */
public Path navigate(Point destination) {
    if (strategy == null) {
        throw new IllegalStateException("Strategy nicht gesetzt");
    }
    return strategy.navigate(position, destination);
}
```

### Leistungs-Überlegungen

**ArrayList vs. LinkedList**:
```java
// Häufiger indexierter Zugriff → ArrayList
for (int i = 0; i < fleet.size(); i++) {
    Rover rover = fleet.get(i); // O(1) für ArrayList, O(n) für LinkedList
}

// Häufiges Add/Remove am Anfang → LinkedList
taskQueue.addFirst(urgentTask); // O(1) für LinkedList, O(n) für ArrayList
```

**HashMap-Schlüssel-Auswahl**:
```java
// GUT: Unveränderliche Schlüssel (String, Integer)
HashMap<String, Rover> registry = new HashMap<>();

// SCHLECHT: Veränderliche Schlüssel (Custom-Objekte ohne proper hashCode/equals)
// Wenn Schlüssel nach Einfügen sich ändert, kann Wert nicht abgerufen werden!
```

**Sammlungs-Größen-Hinweise**:
```java
// Wenn Sie Größe voraus kennen, geben Sie initiale Kapazität
ArrayList<Rover> fleet = new ArrayList<>(100); // Reduziert Größenänderung

HashMap<String, Equipment> registry = new HashMap<>(50); // Initiale Kapazität
```

### Fehlerbehandlung Best Practices

**Null-Prüfung HashMap-Ergebnisse**:
```java
// Immer auf null prüfen
SensorReading reading = registry.get(sensorId);
if (reading == null) {
    // Fehlendem Schlüssel behandeln
    System.out.println("Sensor nicht gefunden: " + sensorId);
    return defaultValue;
}
return reading.getValue();
```

**Strategy-Nicht-Null validieren**:
```java
public Path navigate(Point dest) {
    if (strategy == null) {
        throw new IllegalStateException("Strategy nicht gesetzt");
    }
    return strategy.navigate(position, dest);
}
```

**Sichere Iteration**:
```java
// Verwenden Sie immer Iterator.remove() beim Entfernen während Iteration
Iterator<Rover> iterator = fleet.iterator();
while (iterator.hasNext()) {
    Rover rover = iterator.next();
    if (condition) {
        iterator.remove(); // Sicher!
    }
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Häufige Fehler

### Schnittstellen-Fehler

**Fehler 1: Versuchen Sie Schnittstelle zu instanziieren**:
```java
// FALSCH: Kann Schnittstelle nicht instanziieren
IMissionUnit unit = new IMissionUnit(); // Compilerfehler!

// RICHTIG: Implementierende Klasse instanziieren
IMissionUnit unit = new Rover("Spirit", 100);
```

**Fehler 2: Vergessen ALL Methoden zu implementieren**:
```java
// FALSCH: getPriority() Methode fehlt
public class Rover implements IMissionUnit {
    public void executeMission() { ... }
    public String sendReport() { ... }
    // getPriority() fehlt → Compilerfehler!
}

// RICHTIG: Implementieren Sie ALLE Schnittstellenmethoden
public class Rover implements IMissionUnit {
    public void executeMission() { ... }
    public String sendReport() { ... }
    public int getPriority() { return 5; } // Alle Methoden implementiert
}
```

**Fehler 3: Verwechseln Sie `implements` mit `extends`**:
```java
// FALSCH: Verwenden Sie extends für Schnittstellen
public class Rover extends IMissionUnit { ... } // Fehler!

// RICHTIG: Verwenden Sie implements für Schnittstellen
public class Rover implements IMissionUnit { ... }

// RICHTIG: Verwenden Sie extends für Klassen
public class Rover extends MissionEquipment { ... }

// BEIDES: Können beides tun!
public class Rover extends MissionEquipment implements IMissionUnit { ... }
```

### Sammlungs-Fehler

**Fehler 1: ConcurrentModificationException**:
```java
// FALSCH: Entfernen während For-each Schleife
for (Rover rover : fleet) {
    if (rover.getEnergy() < 20) {
        fleet.remove(rover); // FEHLER!
    }
}

// RICHTIG: Verwenden Sie Iterator.remove()
Iterator<Rover> iterator = fleet.iterator();
while (iterator.hasNext()) {
    Rover rover = iterator.next();
    if (rover.getEnergy() < 20) {
        iterator.remove(); // Sicher!
    }
}
```

**Fehler 2: Nicht Null-Prüfung HashMap.get()**:
```java
// FALSCH: Verursacht NullPointerException wenn Schlüssel fehlt
SensorReading reading = registry.get("MISSING-999");
double value = reading.getValue(); // reading ist null → CRASH!

// RICHTIG: Auf null prüfen
SensorReading reading = registry.get("TEMP-001");
if (reading != null) {
    double value = reading.getValue(); // Sicher!
} else {
    System.out.println("Sensor nicht gefunden");
}
```

**Fehler 3: Off-by-One Fehler mit ArrayList**:
```java
// FALSCH: fleet.size() ist NICHT gültiger Index
for (int i = 0; i <= fleet.size(); i++) { // <= ist falsch!
    Rover rover = fleet.get(i); // IndexOutOfBoundsException auf letzte Iteration
}

// RICHTIG: Verwenden Sie < (nicht <=)
for (int i = 0; i < fleet.size(); i++) {
    Rover rover = fleet.get(i); // Gültige Indizes: 0 bis size-1
}
```

**Fehler 4: Annahme HashMap hält Reihenfolge**:
```java
// FALSCH: Erwartet Einfügungsreihenfolge
HashMap<String, Rover> map = new HashMap<>();
map.put("R1", rover1);
map.put("R2", rover2);
map.put("R3", rover3);

for (String key : map.keySet()) {
    // Könnte NICHT R1, R2, R3 Reihenfolge sein!
}

// RICHTIG: Verwenden Sie LinkedHashMap wenn Reihenfolge wichtig
LinkedHashMap<String, Rover> map = new LinkedHashMap<>();
// Behält Einfügungsreihenfolge bei
```

### Test-Fehler

**Fehler 1: Implementierung statt Verhalten testen**:
```java
// FALSCH: Private Implementierungsdetails testen
@Test
public void testInternalCacheSize() {
    // Testen Sie nicht private Felder!
}

// RICHTIG: Öffentliches Verhalten testen
@Test
public void testGetRoverReturnsCorrectRover() {
    fleet.add(rover);
    Rover found = fleet.getRoverById("ROV-001");
    assertEquals(rover, found);
}
```

**Fehler 2: Tests hängen voneinander ab**:
```java
// FALSCH: testB hängt davon ab dass testA zuerst läuft
@Test public void testA() { fleet.add(rover); }
@Test public void testB() { assertEquals(1, fleet.size()); } // Zerbrechlich!

// RICHTIG: Jeder Test ist unabhängig
@Test
public void testA() {
    fleet.add(rover);
    assertEquals(1, fleet.size());
}

@Test
public void testB() {
    fleet.add(rover); // Eigene Einrichtung
    fleet.remove(rover);
    assertEquals(0, fleet.size());
}
```

**Fehler 3: Nicht Grenzfälle testen**:
```java
// UNVOLLSTÄNDIG: Testet nur normalen Fall
@Test
public void testFindRover() {
    fleet.add(rover);
    Rover found = fleet.findById("ROV-001");
    assertNotNull(found);
}

// VOLLSTÄNDIG: Testet auch Grenzfälle
@Test
public void testFindRover_WhenExists() {
    fleet.add(rover);
    Rover found = fleet.findById("ROV-001");
    assertNotNull(found);
}

@Test
public void testFindRover_WhenMissing() {
    Rover found = fleet.findById("NONEXISTENT");
    assertNull(found); // Grenzfall!
}

@Test
public void testFindRover_WhenFleetEmpty() {
    Rover found = fleet.findById("ANY");
    assertNull(found); // Grenzfall!
}
```

### Strategy-Muster-Fehler

**Fehler 1: Vergessen Sie Strategy zu setzen**:
```java
// FALSCH: Strategy ist null
Rover rover = new Rover("Spirit", new Point(0, 0), null);
rover.navigate(destination); // NullPointerException!

// RICHTIG: Immer Strategy setzen
Rover rover = new Rover("Spirit", new Point(0, 0), new AStarStrategy());
rover.navigate(destination);

// ODER: Validieren Sie in navigate()
public Path navigate(Point dest) {
    if (strategy == null) {
        throw new IllegalStateException("Strategy nicht gesetzt");
    }
    return strategy.navigate(position, dest);
}
```

**Fehler 2: Über-Engineering mit Mustern**:
```java
// FALSCH: Muster nutzen wenn nicht benötigt (nur ein Algorithmus)
// Implementieren Sie einfach direkt in Klasse!

// RICHTIG: Nutzen Sie Muster wenn mehrere Algorithmen existieren
// Und Austausch zur Laufzeit nötig ist
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Sammlungs-API-Referenz

### ArrayList<E> Methoden-Referenz

| Methode | Beschreibung | Zeit-Komplexität |
|--------|-------------|----------------|
| `add(E element)` | Element zum Ende anhängen | O(1) amortisiert |
| `add(int index, E element)` | Element an Index einfügen | O(n) |
| `get(int index)` | Element an Index abrufen | O(1) |
| `set(int index, E element)` | Element an Index ersetzen | O(1) |
| `remove(int index)` | Element an Index entfernen | O(n) |
| `remove(Object o)` | Erste Vorkommen entfernen | O(n) |
| `contains(Object o)` | Prüfe ob Element enthält | O(n) |
| `indexOf(Object o)` | Finde ersten Index von Element | O(n) |
| `size()` | Anzahl der Elemente abrufen | O(1) |
| `isEmpty()` | Prüfe ob leer | O(1) |
| `clear()` | Alle Elemente entfernen | O(n) |

### HashMap<K,V> Methoden-Referenz

| Methode | Beschreibung | Zeit-Komplexität |
|--------|-------------|----------------|
| `put(K key, V value)` | Schlüssel-Wert-Paar hinzufügen/aktualisieren | O(1) durchschnittlich |
| `get(Object key)` | Wert nach Schlüssel abrufen (null wenn fehlt) | O(1) durchschnittlich |
| `containsKey(Object key)` | Prüfe ob Schlüssel existiert | O(1) durchschnittlich |
| `containsValue(Object value)` | Prüfe ob Wert existiert | O(n) |
| `remove(Object key)` | Eintrag nach Schlüssel entfernen | O(1) durchschnittlich |
| `keySet()` | Menge aller Schlüssel abrufen | O(1) |
| `values()` | Sammlung aller Werte abrufen | O(1) |
| `entrySet()` | Menge von Schlüssel-Wert-Einträgen abrufen | O(1) |
| `size()` | Anzahl der Einträge abrufen | O(1) |
| `isEmpty()` | Prüfe ob leer | O(1) |
| `clear()` | Alle Einträge entfernen | O(n) |

### Wann welche Sammlung verwenden

| Szenario | Beste Sammlung | Grund |
|----------|----------------|--------|
| Indexierter Zugriff (nach Position abrufen) | `ArrayList` | O(1) indexierter get |
| Schlüssel-Zugriff (nach ID abrufen) | `HashMap` | O(1) Hash-Lookup |
| Häufiges Hinzufügen zum Ende | `ArrayList` | O(1) amortisiert |
| Häufiges Add/Remove am Anfang | `LinkedList` | O(1) an Enden |
| Einfügungsreihenfolge beibehalten | `LinkedHashMap` | Erhält Reihenfolge |
| Sortierte Reihenfolge | `TreeMap` | Nach Schlüsseln sortiert |
| Eindeutige Elemente | `HashSet` | Keine Duplikate |
| Stack benötigt (LIFO) | `LinkedList` oder `ArrayDeque` | addFirst/removeFirst |
| Warteschlange benötigt (FIFO) | `LinkedList` oder `ArrayDeque` | addLast/removeFirst |

---

## Glossar

**Abstrakte Klasse**: Klasse mit abstrakten Methoden (keine Implementierung); Unterklassen stellen Implementierungen bereit. Kann Felder und Konstruktoren haben.

**Aggregation**: Kombinieren mehrerer Werte in Zusammenfassung (z.B. Summe, Durchschnitt, Anzahl).

**ArrayList**: Dynamisches Array das automatisch wächst; bietet indexierten Zugriff (O(1)).

**Assertion**: Aussage in Test die erwarteten vs. aktuellen Wert prüft; Test schlägt fehl wenn Assertion fehlschlägt.

**Sammlung**: Datenstruktur die Gruppe von Objekten hält (ArrayList, HashMap, etc.).

**ConcurrentModificationException**: Ausnahme geworfen wenn Sammlung während Iteration ohne Iterator.remove() modifiziert.

**Vertrag**: Schnittstelle definiert Vertrag (erforderliche Methoden); implementierende Klasse erfüllt Vertrag.

**Delegation**: Objekt bittet anderes Objekt um Operation auszuführen (Strategy-Muster nutzt Delegation).

**Entwurfsmuster**: Bewährte Lösung zu häufigen Design-Problem.

**Fixture (Test-Fixture)**: Gemeinsame Test-Daten vor jedem Test eingerichtet (mit @Before/@BeforeEach).

**Generic-Typ**: Typ-Parameter (z.B. `<E>`, `<K,V>`) der Typ-Sicherheit zur Kompilierzeit stellt sicher.

**HashMap**: Schlüssel-Wert-Speicher mit O(1) durchschnittlicher Suche nach Schlüssel.

**Schnittstelle**: Vertrag der Methodensignaturen ohne Implementierungen definiert.

**Iterator**: Objekt zum Durchlaufen von Sammlung; Iterator.remove() ermöglicht sicheres Löschen während Iteration.

**JUnit**: Test-Framework das Anmerkungen (@Test) und Assertions (assertEquals) bereitstellt.

**LinkedList**: Doppelt verlinkte Liste; O(1) add/remove an Enden, O(n) indexierter Zugriff.

**Karte**: Sammlung von Schlüssel-Wert-Paaren (HashMap, TreeMap, LinkedHashMap).

**Mock**: Test-Double das reales Objekt zum Testen simuliert.

**Null-Prüfung**: Prüfen ob Referenz null ist vor Verwendung (verhindert NullPointerException).

**O(1)**: Konstante Zeit-Komplexität (Operationszeit unabhängig von Größe).

**O(n)**: Lineare Zeit-Komplexität (Operationszeit proportional zu Größe).

**Polymorphie**: Gleicher Methodenaufruf, anderes Verhalten (über Schnittstellen oder Vererbung).

**Red/Green/Refactor**: TDD-Zyklus: fehlgeschlagenen Test schreiben (ROT) → implementieren zum Bestehen (GRÜN) → aufräumen (REFACTOR).

**Regression**: Bug der nach Code-Änderung wieder auftaucht; automatisierte Tests verhindert Regressions.

**Strategy-Muster**: Entwurfsmuster das Algorithmen zur Laufzeit austauschbar macht.

**Test-Getriebene Entwicklung (TDD)**: Test zuerst schreiben, implementieren zum Bestehen des Tests.

**Test-Suite**: Sammlung von Tests die zusammen laufen.

---

## Schluss

Sie haben Lektion 10 abgeschlossen: Schnittstellen, Sammlungen, Testen & Einführung in Entwurfsmuster!

### Was Sie gelernt haben

1. **Schnittstellen**: Definieren flexible Verträge die Polymorphie ermöglichen
2. **Sammlungen**: ArrayList und HashMap für dynamische Datenverwaltung
3. **JUnit-Testen**: Automatisierte Verifikation verhindert Regressions
4. **Strategy-Muster**: Austauschbare Algorithmen zur Laufzeit

### Erworbene professionelle Fertigkeiten

- Programmieren Sie gegen Schnittstellen, nicht Implementierung
- Bevorzugen Sie Komposition über Vererbung
- Schreiben Sie automatisierte Tests für Vertrauen
- Wenden Sie Entwurfsmuster zur Lösung echter Probleme an
- Bauen Sie flexible, erweiterbare Systeme

### Nächste Schritte

1. **Üben**: Bauen Sie Mini-Projekt das alle Konzepte kombiniert
2. **Studieren**: Überprüfen Sie `MarsCollections_REFERENCE_ONLY.java`
3. **Erforschen**: Lesen Sie über mehr Entwurfsmuster (Observer, Factory, Singleton)
4. **Fortschritt**: Bereiten Sie sich auf Streams API, Lambda-Ausdrücke, erweiterte Sammlungen vor

### Letzter Missionen-Status

```
[SOL 461] MISSIONS-STATUS: Komplettes Missionsystem betriebsbereit
================================================

SYSTEME ONLINE:
  ✓ Schnittstellen definieren Verträge (IMissionUnit, NavigationStrategy)
  ✓ Sammlungen verwalten dynamische Daten (ArrayList, HashMap)
  ✓ JUnit-Tests verifizieren Verhalten automatisch
  ✓ Strategy-Muster bietet austauschbare Algorithmen

GLÜCKWUNSCH: Lektion 10 abgeschlossen!
```

Sie sind jetzt mit professionellen Entwicklungspraktiken ausgestattet die in echter Software-Ingenieurwesen verwendet werden. Weiter erkunden, weiter programmieren, und bauen Sie fantastische Missionsysteme!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

**Mars Mission Programming Academy**
Lesson 10: Interfaces, Collections, Testing & Intro Design Patterns
© 2025 Mars Mission Programming Academy
