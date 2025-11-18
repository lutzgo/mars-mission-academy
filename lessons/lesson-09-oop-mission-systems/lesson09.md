==========================================================================
     MARS MISSION PROGRAMMING ACADEMY - LEKTION 09: OOP
================================================================================
    [o==o]   |====|   /|\         SOL 359-410 (52 SOLS)
            |====|   / | \
            |====|     |
================================================================================

# Lektion 9: Objektorientierte Programmierung (Aufbau von Missionen-Systemen)

**Missionsbefehl**: Intelligente Systeme auf dem Mars entwerfen
**Sol-Bereich**: Sol 359-410 (52 Sols)
**Schwierigkeitsgrad**: Fortgeschritten
**Voraussetzungen**: Lektionen 1-8

---

## Inhaltsverzeichnis

1. [Einführung](#einführung)
2. [Klassen und Objekte](#klassen-und-objekte)
3. [Kapselung](#kapselung)
4. [Vererbung](#vererbung)
5. [Polymorphie](#polymorphie)
6. [Integration - Alles zusammenbringen](#integration)
7. [Teststrategie](#teststrategie)
8. [Häufige Fehler und Problembehebung](#häufige-fehler)
9. [Verweise auf Lektion 10](#verweise)
10. [Glossar](#glossar)

---

## Einführung

Willkommen zu Lektion 9, in der du die grundlegenden Prinzipien der **Objektorientierten Programmierung (OOP)** lernst – eines der mächtigsten Paradigmen in der Softwareentwicklung. Am Ende dieser Lektion wirst du in der Lage sein, komplexe, wartbare Systeme mit vier grundlegenden OOP-Konzepten zu entwerfen und zu erstellen:

1. **Klassen & Objekte**: Entwürfe für Daten und Verhalten erstellen
2. **Kapselung**: Details verbergen und Datenintegrität schützen
3. **Vererbung**: Spezialisierte Versionen erstellen, die gemeinsame Eigenschaften nutzen
4. **Polymorphie**: Vielfältige Typen einheitlich über eine gemeinsame Schnittstelle verwalten

### Warum Objektorientierte Programmierung?

Bisher hast du **prozedurale Code** geschrieben – Sequenzen von Anweisungen, die auf Daten operieren. OOP bietet einen grundlegend anderen Ansatz: du modellierst deine Programme als **Objekte**, die miteinander interagieren, ähnlich wie Entitäten in der realen Welt.

**Vorteile der OOP**:
- **Organisation**: Codestruktur spiegelt Problemstruktur wider
- **Wiederverwendbarkeit**: Schreibe gemeinsamen Code einmal, vererbe überall
- **Wartbarkeit**: Änderungen sind auf spezifische Klassen begrenzt
- **Erweiterbarkeit**: Füge neue Typen hinzu, ohne vorhandenen Code zu ändern
- **Natürliche Modellierung**: Objekte repräsentieren reale Entitäten intuitiv

### Missionskontext

Deine Mars-Mission ist zunehmend komplexer geworden. Du verwaltest Rover, Bohrer, Solarpanels, Lebenserhaltungssysteme und Navigationsmodule. Jedes Gerät hat einzigartige Fähigkeiten, aber sie teilen auch gemeinsame Eigenschaften. OOP bietet das perfekte Rahmenwerk, um diese Komplexität zu organisieren.

**Was du aufbauen wirst**:
- **Übung 1**: Rover-Klasse mit Kapselung (Sol 359-380)
- **Übung 2**: MissionEquipment-Hierarchie mit Vererbung (Sol 381-393)
- **Übung 3**: Flottenverwaltungssystem mit Polymorphie (Sol 394-404)
- **Übung 4**: Dein eigenes intelligentes System-Design (Sol 405-410)

### Lernfortschritt

Diese Lektion folgt einem sorgfältig strukturierten Fortschritt:

1. **60% Gerüst** (Übung 1): Erlernte Klassen und Kapselung mit umfassender Anleitung
2. **40% Gerüst** (Übung 2): Wende Vererbung mit gemäßigter Anleitung an
3. **20% Gerüst** (Übung 3): Implementiere Polymorphie mit minimaler Anleitung
4. **10% Gerüst** (Übung 4): Entwerfe dein eigenes System mit nur konzeptionellen Hinweisen

Nach Übung 4 wirst du komplette OOP-Systeme unabhängig entwerfen!

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Klassen und Objekte

### Das grundlegende Konzept

Eine **Klasse** ist ein **Entwurf**, der definiert, welche Daten (Attribute) und Verhalten (Methoden) Objekte dieses Typs haben werden. Ein **Objekt** ist eine **spezifische Instanz**, die aus diesem Entwurf erstellt wird.

**Analogie**: Denke an eine Klasse als architektonischen Entwurf für ein Haus. Der Entwurf definiert Zimmer, Abmessungen und Eigenschaften. Jedes Haus, das aus diesem Entwurf gebaut wird, ist ein Objekt – eine spezifische, greifbare Instanz.

### Aufbau einer Klasse

```java
public class Rover {
    // ATTRIBUTE (Daten) - was das Objekt weiß
    private String roverId;
    private int energyLevel;

    // KONSTRUKTOR - wie das Objekt initialisiert wird
    public Rover(String id, int energy) {
        this.roverId = id;
        this.energyLevel = energy;
    }

    // METHODEN (Verhalten) - was das Objekt tun kann
    public void move(String destination) {
        // Implementierung...
    }

    public int getEnergyLevel() {
        return energyLevel;
    }
}
```

**Komponenten erklärt**:

1. **Attribute (Instanzvariablen)**:
   - Speichern den **Zustand** des Objekts (Daten)
   - Jedes Objekt hat seine eigene Kopie dieser Attribute
   - Werden normalerweise `private` deklariert, um Kapselung zu erzwingen (mehr dazu später)

2. **Konstruktor**:
   - Besondere Methode mit dem **gleichen Namen wie die Klasse**
   - **Kein Rückgabetyp** (nicht einmal `void`)
   - Wird automatisch aufgerufen, wenn du ein neues Objekt mit `new` erstellst
   - Initialisiert die Attribute des Objekts

3. **Methoden (Instanzmethoden)**:
   - Definieren, was das Objekt **tun kann** (Verhalten)
   - Können auf die Attribute des Objekts zugreifen und sie verändern
   - Werden auf spezifischen Objektinstanzen aufgerufen

### Erstelle von Objekten (Instanziierung)

Sobald du eine Klasse definiert hast, erstellst du Objekte mit dem Schlüsselwort `new`:

```java
// Erstelle ein neues Rover-Objekt
Rover spirit = new Rover("Spirit", 100);
Rover opportunity = new Rover("Opportunity", 95);

// Jedes Objekt ist unabhängig
spirit.move("Exploration Zone Alpha");
opportunity.move("Research Station Beta");

// Jedes hat sein eigenes Energieniveau
System.out.println(spirit.getEnergyLevel());     // 85 (bewegte, verbrauchte Energie)
System.out.println(opportunity.getEnergyLevel()); // 80 (bewegte, verbrauchte Energie)
```

**Wichtiger Punkt**: `spirit` und `opportunity` sind **separate Objekte**, die aus dem gleichen `Rover`-Klassenentwurf erstellt werden. Sie haben unabhängigen Zustand – das Ändern eines beeinträchtigt nicht das andere.


[ASCII Diagram Description: Class as blueprint on left creates multiple object instances on right with different field values, demonstrating one-to-many relationship.]

```
  KLASSE (Entwurf)                    OBJEKTE (Instanzen)

  +----------------+                 +------------------+
  | Rover          |                 | Rover            |
  |----------------|   erstellt -->  |------------------|
  | - roverId      |                 | - roverId: "R1"  |
  | - energyLevel  |                 | - energyLevel: 85|
  | - location     |                 | - location: "A3" |
  |----------------|                 |------------------|
  | + move()       |                 | + move()         |
  | + recharge()   |                 | + recharge()     |
  +----------------+                 +------------------+

                                     +------------------+
                          erstellt -> | Rover            |
                                     |------------------|
                                     | - roverId: "R2"  |
                                     | - energyLevel: 92|
                                     | - location: "B7" |
                                     |------------------|
                                     | + move()         |
                                     | + recharge()     |
                                     +------------------+

  Ein Klassenentwurf erstellt viele unabhängige Objekte.
```

**Beschriftung:** Jedes Objekt hat seine eigene Kopie der Attribute, die in der Klasse definiert sind. Das Ändern des Energieniveaus eines Objekts beeinträchtigt nicht das Energieniveau eines anderen Objekts.


### Das Schlüsselwort `this`

Innerhalb einer Klasse bezieht sich `this` auf **die aktuelle Objektinstanz** – das spezifische Objekt, dessen Methode gerade aufgerufen wird.

```java
public class Rover {
    private String roverId;

    public Rover(String roverId) {
        // 'this.roverId' bezieht sich auf das Attribut
        // 'roverId' bezieht sich auf den Parameter
        this.roverId = roverId;
    }

    public void displayInfo() {
        // 'this' bezieht sich auf das aktuelle Objekt
        System.out.println("This rover is: " + this.roverId);
    }
}
```

**Wann man `this` verwendet**:
- **Erforderlich**: Wenn Parameternamen mit Attributnamen übereinstimmen (Konstruktor oben)
- **Klarstellung**: Um explizit anzuzeigen, dass du dich auf ein Attribut beziehst
- **Methodenverkettung**: Gibt `this` zurück, um Methodenaufrufe zu verketten (fortgeschritten)

**Häufiges Missverständnis**: Du benötigst `this` nicht *immer*, wenn du auf Attribute zugreifst:

```java
public void showEnergy() {
    // Diese sind gleichwertig:
    System.out.println(this.energyLevel);  // Explizit
    System.out.println(energyLevel);       // Implizit (bevorzugt, wenn eindeutig)
}
```

### Klassen vs. Objekte: Schlüsselunterschiede

| **Klasse** | **Objekt** |
|-----------|------------|
| Entwurf/Vorlage | Spezifische Instanz |
| Definiert Struktur | Hat tatsächliche Daten |
| Einmal geschrieben | Viele erstellen |
| `Rover` (das Konzept) | `spirit`, `opportunity` (spezifische Rover) |

### BlueJ-Objektbank

BlueJ bietet die **Objektbank** – einen visuellen Bereich, in dem du Objekte sehen und mit ihnen interagieren kannst:

**Erstelle von Objekten auf der Bank**:
1. Kompiliere deine Klasse (klicke auf "Compile")
2. Klicke mit der rechten Maustaste auf das Klassensymbol
3. Wähle `new Rover(...)` (oder deinen Klassennamen)
4. Gib Konstruktorparameter im Dialog ein
5. Objekt erscheint auf der Bank mit einem Namen (z.B. `rover1`)

**Interaktion mit Objekten**:
- **Rechtsklick auf Objekt** → **Methode aufrufen**: Rufe Methoden auf dem Objekt auf
- **Rechtsklick auf Objekt** → **Prüfen**: Sehe alle Attributwerte
- **Beobachte Zustandsänderungen**: Rufe Methoden auf, dann überprüfe, wie sich Attribute geändert haben

**Vorteile**:
- **Visuelles Lernen**: Sehe Objekte als greifbare Entitäten
- **Interaktives Testen**: Experimentiere ohne Testcode zu schreiben
- **Debugging**: Überprüfe den internen Zustand jederzeit

### Praktisches Beispiel: Rover-Klasse

Bauen wir eine komplette `Rover`-Klasse schrittweise:

```java
public class Rover {
    // Schritt 1: Definiere Attribute (was ein Rover "weiß")
    private String roverId;
    private int energyLevel;
    private String location;

    // Schritt 2: Konstruktor (wie man einen Rover erstellt)
    public Rover(String id, int energy, String loc) {
        this.roverId = id;
        this.energyLevel = energy;
        this.location = loc;
    }

    // Schritt 3: Getter (Nur-Lese-Zugriff auf Attribute)
    public String getRoverId() {
        return roverId;
    }

    public int getEnergyLevel() {
        return energyLevel;
    }

    public String getLocation() {
        return location;
    }

    // Schritt 4: Verhaltensmethoden (was ein Rover "tun kann")
    public void move(String destination) {
        if (energyLevel < 15) {
            System.out.println("ERROR: Insufficient energy.");
            return;
        }
        this.location = destination;
        this.energyLevel -= 15;
        System.out.println("Moved to " + destination + ". Energy: " + energyLevel + "%");
    }

    public void recharge(int amount) {
        this.energyLevel += amount;
        if (energyLevel > 100) {
            energyLevel = 100;
        }
        System.out.println("Recharged. Energy: " + energyLevel + "%");
    }
}
```

**Verwendung der Rover-Klasse**:

```java
// Erstelle zwei unabhängige Rover
Rover spirit = new Rover("Spirit", 100, "Base Camp");
Rover opportunity = new Rover("Opportunity", 90, "Landing Site");

// Betreibe Spirit
spirit.move("Crater Rim");        // Energie: 85 %
spirit.move("Rock Formation");    // Energie: 70 %
spirit.recharge(30);              // Energie: 100 %

// Betreibe Opportunity unabhängig
opportunity.move("Sand Dunes");   // Energie: 75 %

// Jeder Rover hat seinen eigenen Zustand
System.out.println(spirit.getLocation());      // "Rock Formation"
System.out.println(opportunity.getLocation()); // "Sand Dunes"
```

### Häufige Fehler

**Fehler 1: `new` vergessen**
```java
Rover spirit;  // Deklariert eine Variable, aber KEIN Objekt!
spirit.move("Camp");  // ERROR: NullPointerException

// FIX: Verwende 'new', um das Objekt zu erstellen
Rover spirit = new Rover("Spirit", 100, "Base");
```

**Fehler 2: Klasse und Objekt verwechseln**
```java
// FALSCH: Kann nicht instance-Methoden auf der Klasse aufrufen
Rover.move("Camp");  // ERROR: Kann nicht instance-Methode auf Klassennamen aufrufen

// RICHTIG: Rufe instance-Methoden auf Objekten auf
Rover spirit = new Rover("Spirit", 100, "Base");
spirit.move("Camp");  // ✓ Korrekt
```

**Fehler 3: Falsche Konstruktorsyntax**
```java
// FALSCH: Konstruktor hat einen Rückgabetyp
public void Rover(String id) { ... }  // Das ist KEIN Konstruktor!

// RICHTIG: Konstruktor hat keinen Rückgabetyp
public Rover(String id) { ... }  // ✓ Gültiger Konstruktor
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Kapselung

### Das Prinzip

**Kapselung** bedeutet **interne Details verbergen** und nur das Notwendige über eine **öffentliche Schnittstelle** offenlegen. Es geht darum, die Daten eines Objekts zu schützen und sicherzustellen, dass sie nur auf kontrollierte Weise geändert werden können.

**Real-World-Analogie**: Das Lenkrad, die Pedale und das Armaturenbrett eines Autos sind deine **öffentliche Schnittstelle** – du interagierst mit dem Auto über diese. Die inneren Motormechaniken sind **verborgen** (gekapselt) – du manipulierst nicht direkt Kolben oder Einspritzung.

### Warum Kapselung wichtig ist

**Problem ohne Kapselung**:
```java
public class Rover {
    public int energyLevel;  // ÖFFENTLICHES Attribut - jeder kann es ändern!
}

// Anderswo im Code:
Rover spirit = new Rover();
spirit.energyLevel = -50;  // OOPS! Ungültiger Zustand!
spirit.energyLevel = 200;  // OOPS! Energie sollte 0-100 sein!
```

Ohne Kapselung gibt es **keine Kontrolle** über die Datenintegrität. Jeder kann ungültige Werte setzen und die Invarianten deines Objekts brechen.

**Lösung mit Kapselung**:
```java
public class Rover {
    private int energyLevel;  // PRIVATES Attribut - von außen verborgen

    // ÖFFENTLICHE Methode mit Validierung - kontrollierter Zugriff!
    public void setEnergyLevel(int energy) {
        if (energy < 0) {
            System.out.println("ERROR: Energy cannot be negative.");
            return;  // Lehne ungültige Werte ab
        }
        if (energy > 100) {
            System.out.println("WARNING: Energy capped at 100%.");
            this.energyLevel = 100;
        } else {
            this.energyLevel = energy;
        }
    }

    public int getEnergyLevel() {
        return energyLevel;
    }
}

// Jetzt werden ungültige Werte abgelehnt:
Rover spirit = new Rover();
spirit.setEnergyLevel(-50);  // Fehlermeldung, Attribut unverändert
spirit.setEnergyLevel(200);  // Gedeckelt bei 100
```

### Zugriffmodifizierer

Java bietet **Zugriffmodifizierer** zur Kontrolle der Sichtbarkeit:

| **Modifizierer** | **Sichtbarkeit** | **Anwendungsfall** |
|--------------|----------------|--------------|
| `private` | Nur in der gleichen Klasse | Attribute (fast immer) |
| `public` | Überall | Methoden (öffentliche Schnittstelle), Klassen |
| `protected` | Gleiche Klasse + Subklassen + gleiches Paket | Attribute in Vererbungshierarchien |
| (default) | Nur im gleichen Paket | Wird selten explizit verwendet |

**Best Practice**:
- **Attribute**: Fast immer `private` (Kapselung)
- **Methoden**: `public`, wenn teil der Klassenschnittstelle, `private`, wenn interner Helfer
- **Klassen**: `public`, wenn sie von anderen verwendet werden sollen

### Getter und Setter

**Getter**: Methode, die den Wert eines privaten Attributs **zurückgibt** (Lesezugriff)
**Setter**: Methode, die den Wert eines privaten Attributs **ändert** (Schreibzugriff, mit Validierung)

```java
public class Rover {
    private String roverId;
    private int energyLevel;

    // GETTER für roverId (Nur-Lese-Zugriff)
    public String getRoverId() {
        return roverId;
    }

    // GETTER für energyLevel
    public int getEnergyLevel() {
        return energyLevel;
    }

    // SETTER für energyLevel (mit Validierung!)
    public void setEnergyLevel(int energy) {
        if (energy < 0 || energy > 100) {
            System.out.println("ERROR: Energy must be 0-100.");
            return;
        }
        this.energyLevel = energy;
    }

    // Hinweis: Kein Setter für roverId - es ist nur-lesen!
    // Einmal im Konstruktor gesetzt, kann es nicht geändert werden
}
```

**Namenkonventionen**:
- Getter: `get` + Attributname (großgeschrieben): `getEnergyLevel()`
- Setter: `set` + Attributname (großgeschrieben): `setEnergyLevel(int)`
- Boolean Getter: `is` + Attributname: `isActive()` (für boolesche Attribute)

### Vorteile der Kapselung

**1. Datenintegrität**
```java
// Setter stellt sicher, dass Energie im gültigen Bereich bleibt
public void setEnergyLevel(int energy) {
    if (energy < 0) energy = 0;
    if (energy > 100) energy = 100;
    this.energyLevel = energy;
}
```

**2. Flexibilität, die Implementierung zu ändern**
```java
// Version 1: Speichere Energie als Prozentsatz (0-100)
private int energyLevel;

// Später, ändere zu Dezimal (0,0-1,0) intern
private double energyLevel;

// ÖFFENTLICHE SCHNITTSTELLE ändert sich nicht!
public int getEnergyLevel() {
    return (int)(energyLevel * 100);  // Konvertiere intern
}

public void setEnergyLevel(int energy) {
    this.energyLevel = energy / 100,0;  // Konvertiere intern
}

// Externer Code, der getEnergyLevel() verwendet, bricht nicht!
```

**3. Einfacheres Debugging**
```java
public void setEnergyLevel(int energy) {
    System.out.println("DEBUG: Setting energy to " + energy);  // Protokolliere Änderungen
    if (energy < 0) {
        // Breakpoint hier hinzufügen, um ungültige Zustände zu erfassen
        System.out.println("ERROR: Invalid energy!");
        return;
    }
    this.energyLevel = energy;
}
```

Wenn `energyLevel` öffentlich wäre, hättest du keinen einzigen Punkt zum Protokollieren oder Debuggen von Änderungen – Änderungen könnten *überall* in deiner Codebasis erfolgen!

### Kapselung in der Praxis

Schauen wir uns Kapselung angewendet auf eine komplette Rover-Klasse an:

```java
public class Rover {
    // PRIVATE ATTRIBUTE - Von außen verborgen
    private String roverId;
    private int energyLevel;
    private String location;
    private String operationalStatus;

    // ÖFFENTLICHER KONSTRUKTOR - Erstelle Rover mit Anfangszustand
    public Rover(String id, int energy, String loc, String status) {
        // Validierung auch im Konstruktor!
        this.roverId = (id != null && !id.isEmpty()) ? id : "UNKNOWN";
        this.setEnergyLevel(energy);  // Verwende Setter zur Validierung
        this.setLocation(loc);
        this.operationalStatus = status;
    }

    // ÖFFENTLICHE GETTER - Nur-Lese-Zugriff
    public String getRoverId() { return roverId; }
    public int getEnergyLevel() { return energyLevel; }
    public String getLocation() { return location; }
    public String getOperationalStatus() { return operationalStatus; }

    // ÖFFENTLICHE SETTER - Kontrollierter Schreibzugriff mit Validierung
    public void setEnergyLevel(int energy) {
        if (energy < 0) {
            System.out.println("ERROR: Energy cannot be negative.");
            return;
        }
        if (energy > 100) {
            System.out.println("WARNING: Energy capped at 100%.");
            this.energyLevel = 100;
        } else {
            this.energyLevel = energy;
        }
    }

    public void setLocation(String loc) {
        if (loc == null || loc.isEmpty()) {
            System.out.println("ERROR: Invalid location.");
            return;
        }
        this.location = loc;
    }

    // ÖFFENTLICHE VERHALTENSMETHODEN - Was der Rover tun kann
    public void move(String destination) {
        if (energyLevel < 15) {
            System.out.println("ERROR: Insufficient energy for move.");
            return;
        }
        setLocation(destination);  // Verwende Setter zur Validierung
        energyLevel -= 15;
        System.out.println("Moved to " + destination);
    }

    public void recharge(int amount) {
        int newEnergy = energyLevel + amount;
        setEnergyLevel(newEnergy);  // Verwende Setter zum Deckeln
        System.out.println("Recharged. Energy: " + energyLevel + "%");
    }

    // PRIVATE HILFSMETHODE - Nur intern, nicht teil der öffentlichen Schnittstelle
    private boolean isLowEnergy() {
        return energyLevel < 20;
    }
}
```

**Wichtigste Beobachtungen**:
- Alle Attribute sind `private`
- Öffentliche Methoden bieten kontrollierten Zugriff
- Validierung erfolgt in Settern
- Private Hilfsmethoden (`isLowEnergy()`) sind verborgen


[ASCII Diagram Description: Encapsulation showing private fields in inner protected box with public methods in outer interface layer, demonstrating controlled access through methods.]

```
  +-------------------------------------------------------------------+
  |                  Rover-Klasse (Kapselung)                         |
  |                                                                   |
  |  +-----------------------------------------------------------+   |
  |  |  PRIVATE (Verborgener interner Zustand)                   |   |
  |  |  - roverId: String                                        |   |
  |  |  - energyLevel: int                                       |   |
  |  |  - location: String                                       |   |
  |  |  - operationalStatus: String                              |   |
  |  +-----------------------------------------------------------+   |
  |                           |                                       |
  |                  (kontrollierter Zugriff)                         |
  |                           |                                       |
  |  +-----------------------------------------------------------+   |
  |  |  PUBLIC (Schnittstelle - Externer Zugriff)                |   |
  |  |  + getRoverId(): String                                   |   |
  |  |  + getEnergyLevel(): int                                  |   |
  |  |  + setEnergyLevel(int): void  <-- Validierung hier        |   |
  |  |  + move(String): void                                     |   |
  |  |  + recharge(int): void                                    |   |
  |  +-----------------------------------------------------------+   |
  +-------------------------------------------------------------------+

  Die Außenwelt kann NUR auf öffentliche Methoden zugreifen.
  Private Attribute sind vor ungültigen Änderungen geschützt.
```

**Beschriftung:** Kapselung schafft eine Schutzbarriere um Daten. Externer Code kann nicht direkt auf private Attribute zugreifen, was sicherstellt, dass alle Änderungen durch validierte Setter-Methoden erfolgen.


### Testen der Kapselung in BlueJ

**Versuche Folgendes**:
1. Erstelle ein `Rover`-Objekt auf der Objektbank
2. Rechtsklick → **Prüfen**: Du kannst *private Attribute anschauen* (BlueJs Inspektionsfunktion)
3. Versuche, ein privates Attribut direkt zu ändern: **Du kannst nicht!**
4. Rufe `setEnergyLevel(-50)` auf: Sieh zu, wie es ungültige Werte ablehnt
5. Rufe `setEnergyLevel(150)` auf: Sieh zu, wie es auf 100 gedeckelt wird

**Compiler-Test**: Versuche, diesen Code zu schreiben:
```java
Rover spirit = new Rover("Spirit", 100, "Base", "ACTIVE");
spirit.energyLevel = 200;  // COMPILER ERROR: energyLevel is private!
```

Der Compiler erzwingt Kapselung – du **musst** öffentliche Methoden verwenden.

### Häufige Fehler

**Fehler 1: Öffentliche Attribute**
```java
// SCHLECHT: Öffentliches Attribut - keine Kapselung
public class Rover {
    public int energyLevel;  // Jeder kann dies auf irgendetwas setzen!
}

// GUT: Privates Attribut mit öffentlichem Getter/Setter
public class Rover {
    private int energyLevel;
    public int getEnergyLevel() { return energyLevel; }
    public void setEnergyLevel(int energy) { /* Validierung */ }
}
```

**Fehler 2: Validierung in Settern vergessen**
```java
// SCHLECHT: Setter ohne Validierung - verfehlt den Zweck!
public void setEnergyLevel(int energy) {
    this.energyLevel = energy;  // Könnte negativ, über 100, etc. sein.
}

// GUT: Setter mit ordnungsgemäßer Validierung
public void setEnergyLevel(int energy) {
    if (energy < 0 || energy > 100) {
        System.out.println("ERROR: Invalid energy.");
        return;
    }
    this.energyLevel = energy;
}
```

**Fehler 3: Mutable Objekte offenlegen**
```java
// SCHLECHT: Zurückgabe von Referenz zu mutable internem Array
public class MissionControl {
    private Rover[] fleet;

    public Rover[] getFleet() {
        return fleet;  // Externer Code kann dieses Array ändern!
    }
}

// GUT: Gebe eine Kopie zurück, oder stelle Nur-Lese-Zugriffsmethoden bereit
public Rover getRoverAt(int index) {
    if (index < 0 || index >= fleetSize) return null;
    return fleet[index];  // Gebe einzelnes Element zurück
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Vererbung

### Das Prinzip

**Vererbung** ermöglicht es dir, neue Klassen (Subklassen) zu erstellen, die Attribute und Methoden von bestehenden Klassen (Superklassen/Basisklassen) **erben**. Es modelliert eine **IS-A-Beziehung**: "Ein Rover IS-A MissionEquipment".

**Real-World-Analogie**: Alle Fahrzeuge (Autos, Lastkraftwagen, Motorräder) teilen gemeinsame Merkmale: Motor, Räder, Kraftstofftank. Aber jeder Typ fügt spezialisierte Merkmale hinzu. Autos haben Sitze, Lastkraftwagen haben Ladeflächen, Motorräder haben zwei Räder. Vehicle ist die **Basisklasse**, Auto/Lastkraftwagen/Motorrad sind **Subklassen**.

### Warum Vererbung?

**Problem ohne Vererbung**:
```java
public class Rover {
    private String id;
    private int energyLevel;
    private String status;
    // Rover-spezifischer Code...
}

public class Drill {
    private String id;            // Duplizierung!
    private int energyLevel;      // Duplizierung!
    private String status;        // Duplizierung!
    // Drill-spezifischer Code...
}

public class SolarPanel {
    private String id;            // Duplizierung!
    private int energyLevel;      // Duplizierung!
    private String status;        // Duplizierung!
    // SolarPanel-spezifischer Code...
}
```

**Jede Klasse dupliziert die gleichen gemeinsamen Attribute und Methoden!**

**Lösung mit Vererbung**:
```java
// BASISKLASSE - Gemeinsame Merkmale für ALLE Ausrüstungen
public class MissionEquipment {
    protected String equipmentID;
    protected int energyLevel;
    protected String operationalStatus;

    public MissionEquipment(String id, int energy, String status) {
        this.equipmentID = id;
        this.energyLevel = energy;
        this.operationalStatus = status;
    }

    public int getEnergy() { return energyLevel; }
    // Andere gemeinsame Methoden...
}

// SUBKLASSE - Erbt gemeinsame Merkmale, fügt spezialisierte hinzu
public class Rover extends MissionEquipment {
    private String terrainType;  // Rover-spezifisch
    private int speedKph;        // Rover-spezifisch

    public Rover(String id, int energy, String status, String terrain, int speed) {
        super(id, energy, status);  // Initialisiere Basisklassenattribute
        this.terrainType = terrain;
        this.speedKph = speed;
    }

    public void move(String destination) {
        // Rover-spezifisches Verhalten
    }
}

// Noch eine Subklasse
public class Drill extends MissionEquipment {
    private int drillDepth;      // Drill-spezifisch
    private int sampleCapacity;  // Drill-spezifisch

    public Drill(String id, int energy, String status, int depth, int capacity) {
        super(id, energy, status);  // Initialisiere Basisklassenattribute
        this.drillDepth = depth;
        this.sampleCapacity = capacity;
    }

    public void drill(int depth) {
        // Drill-spezifisches Verhalten
    }
}
```

**Vorteile**:
- **Code-Wiederverwendung**: Gemeinsamer Code ist einmal in der Basisklasse geschrieben
- **Logische Organisation**: Hierarchie spiegelt reale Beziehungen wider
- **Einfache Wartung**: Ändere Basisklasse, alle Subklassen erben die Änderung


[ASCII Diagram Description: Inheritance hierarchy showing MissionEquipment base class at top with three subclasses below connected by extends arrows, demonstrating IS-A relationships.]

```
                   +------------------------+
                   |  MissionEquipment      |
                   |  (Basisklasse)         |
                   |------------------------|
                   | # equipmentID: String  |
                   | # energyLevel: int     |
                   | # status: String       |
                   |------------------------|
                   | + displayStatus()      |
                   | + getEnergy(): int     |
                   +------------------------+
                            ^
                            | extends
              +-------------+-------------+
              |             |             |
     +--------+------+  +---+-------+  +--+-------------+
     |   Rover       |  |   Drill   |  |  SolarPanel    |
     | (Subklasse)   |  |(Subklasse)|  |  (Subklasse)   |
     |---------------|  |-----------|  |----------------|
     |+ terrainType  |  |+ drillDepth|  |+ surfaceArea   |
     |+ speedKph     |  |+ capacity  |  |+ efficiency    |
     |---------------|  |-----------|  |----------------|
     |+ move()       |  |+ drill()   |  |+ generate()    |
     |+ scan()       |  |+ extract() |  |+ adjust()      |
     +---------------+  +-----------+  +----------------+

  IS-A-Beziehungen:
  - Rover IS-A MissionEquipment
  - Drill IS-A MissionEquipment
  - SolarPanel IS-A MissionEquipment
```

**Beschriftung:** Vererbung schafft eine Hierarchie, in der Subklassen alle nicht-privaten Mitglieder von der Basisklasse erben und ihre eigenen spezialisierten Funktionen hinzufügen. Der Pfeil nach oben zeigt die "extends"-Beziehung an.


### Vererbungssyntax

**Basisklasse (Superklasse)**:
```java
public class MissionEquipment {
    // Gemeinsame Attribute und Methoden
}
```

**Subklasse (Abgeleitete Klasse)**:
```java
public class Rover extends MissionEquipment {
    // Rover-spezifische Attribute und Methoden
}
```

**Das `extends`-Schlüsselwort**: Etabliert die Vererbungsbeziehung. `Rover extends MissionEquipment` bedeutet:
- Rover **IS-A** MissionEquipment
- Rover **erbt** alle nicht-privaten Attribute und Methoden von MissionEquipment
- Rover kann **neue** Attribute und Methoden **hinzufügen**
- Rover kann Methoden **überschreiben**, um spezialisiertes Verhalten zu bieten

### Das `super`-Schlüsselwort

`super` bezieht sich auf die **Superklasse** (Basisklasse). Es wird in zwei Hauptkontexten verwendet:

**1. Konstruktor-Verkettung**:
```java
public class Rover extends MissionEquipment {
    private String terrainType;

    public Rover(String id, int energy, String status, String terrain) {
        // MUSS super() ZUERST aufrufen, um Basisklassenattribute zu initialisieren
        super(id, energy, status);

        // Initialisiere dann subklassenspezifische Attribute
        this.terrainType = terrain;
    }
}
```

**REGEL**: Wenn die Basisklasse einen Konstruktor mit Parametern hat, müssen Subklassen-Konstruktoren `super(...)` als **erste Anweisung** aufrufen.


[ASCII Diagram Description: Step-by-step flow showing constructor chaining from Rover subclass to MissionEquipment base class using super(), demonstrating initialization order.]

```
  Erstelle: Rover r = new Rover("R1", 85, "ACTIVE", "ROCKY", 15, "GPS");

  Schritt 1: Rover-Konstruktor aufgerufen
      |
      | public Rover(String id, int energy, String status,
      |              String terrain, int speed, String navSys)
      v
  Schritt 2: super(id, energy, status) aufgerufen
      |
      | Ausführung springt zu MissionEquipment-Konstruktor
      v
  +-----------------------------------------------------------+
  |  MissionEquipment-Konstruktor                             |
  |  public MissionEquipment(String id, int energy,           |
  |                          String status)                   |
  |                                                           |
  |  Initialisiert:                                            |
  |  - this.equipmentID = "R1"                                |
  |  - this.energyLevel = 85                                  |
  |  - this.operationalStatus = "ACTIVE"                      |
  +-----------------------------------------------------------+
      |
      | Gibt Kontrolle an Rover-Konstruktor zurück
      v
  Schritt 3: Fahre Rover-Konstruktor fort
      |
      | Initialisiere jetzt Rover-spezifische Attribute:
      | - this.terrainType = "ROCKY"
      | - this.speedKph = 15
      | - this.navigationSystem = "GPS"
      v
  Schritt 4: Rover-Objekt vollständig konstruiert
      |
      | Alle Attribute initialisiert (Basis + Subklasse)
      v
  [Objekt r ist einsatzbereit]
```

**Beschriftung:** Konstruktor-Verkettung stellt sicher, dass Basisklassenattribute vor Subklassen-Attributen initialisiert werden. Der super()-Aufruf muss die erste Anweisung im Subklassen-Konstruktor sein.


**2. Aufrufen von überschriebenen Basis-Klassenmethoden**:
```java
public class Rover extends MissionEquipment {
    @Override
    public void displayStatus() {
        super.displayStatus();  // Rufe erst die Basisklassenversion auf
        // Füge dann Rover-spezifische Informationen hinzu
        System.out.println("  Terrain: " + terrainType);
    }
}
```

### Geerbte Mitglieder

**Was wird geerbt?**
- **Öffentliche Attribute/Methoden**: Geerbt und zugänglich
- **Geschützte Attribute/Methoden**: Geerbt und zugänglich (für Vererbung verwendet)
- **Private Attribute/Methoden**: NICHT zugänglich (existieren aber noch im Speicher)

```java
public class MissionEquipment {
    private String equipmentID;       // NICHT direkt für Subklassen zugänglich
    protected int energyLevel;        // Für Subklassen zugänglich
    public String operationalStatus;  // Für Subklassen zugänglich

    public String getEquipmentID() {  // Geerbt, zugänglich
        return equipmentID;
    }
}

public class Rover extends MissionEquipment {
    public void showInfo() {
        // System.out.println(equipmentID);  // ERROR: equipmentID is private
        System.out.println(energyLevel);      // ✓ OK: protected
        System.out.println(operationalStatus); // ✓ OK: public
        System.out.println(getEquipmentID()); // ✓ OK: geerbte öffentliche Methode
    }
}
```

**Best Practice**: Verwende `protected` für Attribute, auf die Subklassen zugreifen müssen, halte sie aber vor externen Klassen verborgen.

### Methodenüberschreibung

**Überschreiben** bedeutet, eine **spezialisierte Implementierung** einer Methode bereitzustellen, die bereits in der Basisklasse definiert ist.

```java
public class MissionEquipment {
    public void displayStatus() {
        System.out.println("Equipment ID: " + equipmentID);
        System.out.println("Energy: " + energyLevel + "%");
    }
}

public class Rover extends MissionEquipment {
    private String terrainType;

    // ÜBERSCHREIBUNG: Spezialisierte Version für Rover
    @Override  // Annotation (gute Praxis!)
    public void displayStatus() {
        super.displayStatus();  // Rufe erst die Basisversion auf
        // Füge Rover-spezifische Informationen hinzu
        System.out.println("Terrain: " + terrainType);
        System.out.println("Speed: " + speedKph + " kph");
    }
}
```


[ASCII Diagram Description: Method overriding showing base class method and subclass override with @Override annotation, highlighting how subclass provides specialized implementation.]

```
  BASISKLASSE-METHODE                  SUBKLASSE-ÜBERSCHREIBUNG

  +---------------------------+        +---------------------------+
  | MissionEquipment          |        | Rover                     |
  |---------------------------|        |---------------------------|
  | public void displayStatus()|       | @Override                 |
  | {                         |        | public void displayStatus()|
  |   println("Equipment ID:")|   -->  | {                         |
  |   println("Energy: ")     |        |   super.displayStatus()   |
  | }                         |        |   println("Terrain: ")    |
  |                           |        |   println("Speed: ")      |
  +---------------------------+        | }                         |
                                       +---------------------------+
    Basis-Implementierung              Spezialisierte Implementierung
         (generisch)                      (fügt Rover-Details hinzu)

  Fluss wenn rover.displayStatus() aufgerufen wird:
  1. Betritt Rover.displayStatus()
  2. Ruft super.displayStatus() auf --> MissionEquipment-Version wird ausgeführt
  3. Kehrt zu Rover.displayStatus() zurück
  4. Führt Rover-spezifische println-Anweisungen aus
```

**Beschriftung:** Methodenüberschreibung ermöglicht es Subklassen, spezialisiertes Verhalten bereitzustellen, während sie optional die Basisklassenimplementierung mit super aufrufen. Die @Override-Annotation hilft, Fehler zur Kompilierungszeit zu erfassen.


**Die `@Override`-Annotation**:
- **Nicht erforderlich**, aber **sehr empfohlen**
- Sagt dem Compiler: "Ich überschreibe absichtlich eine Basisklassenmethode"
- Wenn die Methodensignatur nicht mit der Basisklasse übereinstimmt, gibt der Compiler einen Fehler aus
- Verhindert versehentliche Fehler (Tippfehler, falsche Parameter)

**Regeln für Überschreibung**:
1. Methodensignatur muss genau übereinstimmen (gleicher Name, Parameter)
2. Der Rückgabetyp muss gleich sein (oder eine Subklasse, "kovariante Rückgaben")
3. Die Zugriffsstufe kann nicht restriktiver sein (kann öffentliche Methode nicht privat machen)

**Häufiges Muster**: Rufe `super.methodName()` zuerst auf, füge dann spezialisiertes Verhalten hinzu.

### Beispiel für Klassenhierarchie

Bauen wir eine komplette MissionEquipment-Hierarchie:

```java
// BASISKLASSE
public class MissionEquipment {
    protected String equipmentID;
    protected int energyLevel;
    protected String operationalStatus;

    public MissionEquipment(String id, int energy, String status) {
        this.equipmentID = id;
        this.energyLevel = (energy < 0) ? 0 : (energy > 100) ? 100 : energy;
        this.operationalStatus = status;
    }

    public void displayStatus() {
        System.out.println("  Equipment ID: " + equipmentID);
        System.out.println("  Energy Level: " + energyLevel + "%");
        System.out.println("  Status: " + operationalStatus);
    }

    public int getEnergy() { return energyLevel; }
    public void setEnergy(int energy) {
        this.energyLevel = (energy < 0) ? 0 : (energy > 100) ? 100 : energy;
    }
    public String getEquipmentID() { return equipmentID; }
}

// SUBCLASS 1: Rover
public class Rover extends MissionEquipment {
    private String terrainType;
    private int speedKph;
    private String navigationSystem;

    public Rover(String id, int energy, String status,
                 String terrain, int speed, String navSys) {
        super(id, energy, status);  // Initialize base class
        this.terrainType = terrain;
        this.speedKph = speed;
        this.navigationSystem = navSys;
    }

    // Rover-specific method
    public void move(String destination) {
        if (energyLevel < 15) {
            System.out.println("ERROR: Insufficient energy.");
            return;
        }
        System.out.println("Moving to " + destination + "...");
        energyLevel -= 15;
    }

    // Override to add specialized information
    @Override
    public void displayStatus() {
        super.displayStatus();  // Common info
        System.out.println("  Terrain: " + terrainType);
        System.out.println("  Speed: " + speedKph + " kph");
        System.out.println("  Navigation: " + navigationSystem);
    }
}

// SUBCLASS 2: Drill
public class Drill extends MissionEquipment {
    private int drillDepth;
    private int sampleCapacity;

    public Drill(String id, int energy, String status, int depth, int capacity) {
        super(id, energy, status);
        this.drillDepth = depth;
        this.sampleCapacity = capacity;
    }

    public void drill(int targetDepth) {
        if (energyLevel < 30) {
            System.out.println("ERROR: Insufficient energy.");
            return;
        }
        System.out.println("Drilling to " + targetDepth + "m...");
        energyLevel -= 30;
    }

    @Override
    public void displayStatus() {
        super.displayStatus();
        System.out.println("  Drill Depth: " + drillDepth + "m");
        System.out.println("  Sample Capacity: " + sampleCapacity + " kg");
    }
}

// SUBCLASS 3: SolarPanel
public class SolarPanel extends MissionEquipment {
    private double surfaceArea;
    private double efficiency;

    public SolarPanel(String id, int energy, String status,
                     double area, double eff) {
        super(id, energy, status);
        this.surfaceArea = area;
        this.efficiency = eff;
    }

    public int generateEnergy() {
        double generated = (surfaceArea * efficiency) / 10.0;
        int energyGenerated = (int) generated;
        energyLevel += energyGenerated;
        if (energyLevel > 100) energyLevel = 100;
        return energyGenerated;
    }

    @Override
    public void displayStatus() {
        super.displayStatus();
        System.out.println("  Surface Area: " + surfaceArea + " m²");
        System.out.println("  Efficiency: " + efficiency + "%");
    }
}
```

**Visual Hierarchy**:
```
         MissionEquipment (base class)
                 |
     +-----------+-----------+
     |           |           |
   Rover       Drill    SolarPanel
 (subclass)  (subclass)  (subclass)
```

**Using the Hierarchy**:
```java
// Create instances of each type
Rover spirit = new Rover("ROV-001", 100, "ACTIVE", "Rocky", 15, "GPS");
Drill deepCore = new Drill("DRL-001", 80, "ACTIVE", 50, 10);
SolarPanel panel = new SolarPanel("SOL-001", 100, "ACTIVE", 25.0, 92.0);

// All have inherited methods
System.out.println(spirit.getEnergy());    // 100 (inherited)
System.out.println(deepCore.getEnergy());  // 80 (inherited)
System.out.println(panel.getEnergy());     // 100 (inherited)

// Each has specialized methods
spirit.move("Crater Rim");       // Rover-specific
deepCore.drill(40);              // Drill-specific
panel.generateEnergy();          // SolarPanel-specific

// displayStatus() shows specialized info for each
spirit.displayStatus();     // Shows terrain, speed, navigation
deepCore.displayStatus();   // Shows drill depth, capacity
panel.displayStatus();      // Shows surface area, efficiency
```

### IS-A Relationship

Inheritance creates an **IS-A** relationship:
- Rover **IS-A** MissionEquipment
- Drill **IS-A** MissionEquipment
- SolarPanel **IS-A** MissionEquipment

**Important Implication**: Anywhere a `MissionEquipment` is expected, you can provide a `Rover`, `Drill`, or `SolarPanel`. This is the foundation of **polymorphism** (next section).

```java
public void checkEnergy(MissionEquipment equipment) {
    System.out.println("Energy: " + equipment.getEnergy() + "%");
}

// Can pass ANY subclass!
checkEnergy(new Rover(...));      // ✓ Rover IS-A MissionEquipment
checkEnergy(new Drill(...));      // ✓ Drill IS-A MissionEquipment
checkEnergy(new SolarPanel(...)); // ✓ SolarPanel IS-A MissionEquipment
```

### BlueJ Class Diagram

BlueJ visualizes inheritance with **arrows**:

```
MissionEquipment
     ↑    ↑    ↑
     |    |    |
   Rover Drill SolarPanel
```

The arrow points **from subclass to superclass** (from child to parent).

**In BlueJ**:
1. Compile all classes
2. View the class diagram
3. See inheritance arrows connecting subclasses to base class
4. Right-click a subclass → "Open Editor" → See `extends` keyword

### Common Pitfalls

**Pitfall 1: Forgetting `super()` Call**
```java
public class Rover extends MissionEquipment {
    public Rover(String id, int energy, String status, String terrain) {
        // ERROR: No super() call!
        this.terrainType = terrain;
    }
}

// FIX: Call super() first
public Rover(String id, int energy, String status, String terrain) {
    super(id, energy, status);  // ✓ Initialize base class
    this.terrainType = terrain;
}
```

**Pitfall 2: Wrong Method Signature in Override**
```java
public class MissionEquipment {
    public void displayStatus() { ... }
}

public class Rover extends MissionEquipment {
    // WRONG: Different signature (added parameter) - NOT an override!
    public void displayStatus(String message) { ... }
}

// FIX: Match signature exactly
@Override
public void displayStatus() { ... }  // ✓ Correct override
```

**Pitfall 3: Making Overridden Method More Restrictive**
```java
public class MissionEquipment {
    public void displayStatus() { ... }  // public
}

public class Rover extends MissionEquipment {
    // ERROR: Can't make it private (more restrictive)!
    @Override
    private void displayStatus() { ... }
}

// FIX: Keep same or less restrictive access level
@Override
public void displayStatus() { ... }  // ✓ Same access level
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Polymorphie

### Das Prinzip

**Polymorphie** bedeutet "viele Formen". In der OOP bedeutet es, dass du Objekte verschiedener Typen **einheitlich** über eine **gemeinsame Schnittstelle** (Basisklasse oder Schnittstelle) behandeln kannst, und jedes Objekt reagiert mit seinem **eigenen spezialisierten Verhalten** zur **Laufzeit**.

**Real-World-Analogie**: Du drückst den "Start"-Knopf auf verschiedenen Fahrzeugen – Auto, Motorrad, Lastkraftwagen. Jedes Fahrzeug startet unterschiedlich (Schlüssel drehen, Knopf drücken, usw.), aber du verwendest für alle den gleichen "Start"-Befehl. Der Fahrzeugtyp bestimmt, was tatsächlich zur Laufzeit passiert.

### Warum Polymorphie?

**Problem**: Du musst eine vielfältige Sammlung von Ausrüstungen (Rover, Bohrer, Solarpanels) verwalten. Wie schreibst du Code, der mit allen Typen funktioniert, ohne die spezifischen Typen zu kennen?

**Ohne Polymorphie** (hässliche Lösung):
```java
public class MissionControl {
    private Rover[] rovers;
    private Drill[] drills;
    private SolarPanel[] panels;

    public void statusReportAll() {
        // Separate Schleifen für jeden Typ - wiederholend!
        for (int i = 0; i < rovers.length; i++) {
            rovers[i].displayStatus();
        }
        for (int i = 0; i < drills.length; i++) {
            drills[i].displayStatus();
        }
        for (int i = 0; i < panels.length; i++) {
            panels[i].displayStatus();
        }
    }
}
```

**Mit Polymorphie** (elegante Lösung):
```java
public class MissionControl {
    private MissionEquipment[] fleet;  // EIN Array für ALLE Typen!

    public void statusReportAll() {
        // EINE Schleife funktioniert für alle Typen!
        for (int i = 0; i < fleet.length; i++) {
            fleet[i].displayStatus();  // Laufzeit bestimmt, welche Version aufgerufen wird
        }
    }
}
```

**Hauptvorteile**:
- **Einheitliche Schnittstelle**: Behandle vielfältige Typen auf die gleiche Weise
- **Erweiterbarkeit**: Füge neue Ausrüstungstypen hinzu, ohne MissionControl zu ändern
- **Einfachheit**: Schreibe Code einmal, funktioniert für alle Subklassen

### Polymorphe Referenzen

**Kernkonzept**: Eine **Basisklassen-Referenz** kann auf ein **Subklassen-Objekt** zeigen.

```java
// Basisklassen-Referenz → Subklassen-Objekt
MissionEquipment equipment = new Rover("ROV-001", 100, "ACTIVE", "Rocky", 15, "GPS");
```

**Was das bedeutet**:
- Variablentyp: `MissionEquipment` (Basisklasse)
- Tatsächliches Objekt: `Rover` (Subklasse)
- Compiler weiß: "Das ist ein MissionEquipment"
- Laufzeit weiß: "Das ist eigentlich ein Rover"

**Polymorphes Array**:
```java
MissionEquipment[] fleet = new MissionEquipment[10];
fleet[0] = new Rover("ROV-001", 100, "ACTIVE", "Rocky", 15, "GPS");
fleet[1] = new Drill("DRL-001", 80, "ACTIVE", 50, 10);
fleet[2] = new SolarPanel("SOL-001", 100, "ACTIVE", 25.0, 92.0);
fleet[3] = new Rover("ROV-002", 90, "ACTIVE", "Sandy", 18, "GPS");

// Array enthält vielfältige Typen, alle behandelt als MissionEquipment
```

### Runtime-Methodenauflösung (Dynamischer Dispatch)

Wenn du eine **überschriebene Methode** auf einer polymorphen Referenz aufrufen, bestimmt Java **zur Laufzeit**, welche Version der Methode ausgeführt werden soll, basierend auf dem **tatsächlichen Objekttyp**.

```java
MissionEquipment equipment = new Rover(...);
equipment.displayStatus();  // Ruft Rovers displayStatus() zur Laufzeit auf!
```

**Prozess**:
1. **Kompilierungszeit**: Compiler überprüft, dass `MissionEquipment` eine `displayStatus()`-Methode hat ✓
2. **Laufzeit**: Java schaut sich den tatsächlichen Objekttyp (`Rover`) an und ruft `Rover.displayStatus()` auf

**Weiteres Beispiel**:
```java
MissionEquipment[] fleet = new MissionEquipment[3];
fleet[0] = new Rover(...);
fleet[1] = new Drill(...);
fleet[2] = new SolarPanel(...);

for (int i = 0; i < 3; i++) {
    fleet[i].displayStatus();  // Polymorphe Aufruf!
}

// Ausgabe:
// Rovers displayStatus() wird ausgeführt (zeigt Terrain, Geschwindigkeit, Navigation)
// Drills displayStatus() wird ausgeführt (zeigt Bohrtiefe, Kapazität)
// SolarPanels displayStatus() wird ausgeführt (zeigt Oberflächenfläche, Effizienz)
```

**Wichtiger Punkt**: Gleicher Methodenaufruf (`displayStatus()`), unterschiedliches Verhalten je nach tatsächlichem Objekttyp. Das ist **Polymorphie** in Aktion!


[ASCII Diagram Description: Polymorphic array showing MissionEquipment base class array holding different subclass objects, demonstrating runtime method dispatch to appropriate subclass methods.]

```
  MissionEquipment[] fleet = new MissionEquipment[3];

  +---------------------------------------------------------------+
  | fleet[0] = new Rover(...)                                     |
  | fleet[1] = new Drill(...)                                     |
  | fleet[2] = new SolarPanel(...)                                |
  +---------------------------------------------------------------+

  Memory Layout (Polymorphic Array):

  fleet:  [  MissionEquipment  |  MissionEquipment  |  MissionEquipment  ]
               reference              reference             reference
                  |                      |                      |
                  v                      v                      v
           +----------+          +----------+           +-------------+
           |  Rover   |          |  Drill   |           | SolarPanel  |
           | (actual) |          | (actual) |           |  (actual)   |
           +----------+          +----------+           +-------------+

  Polymorphic Method Call:

  for (int i = 0; i < fleet.length; i++) {
      fleet[i].displayStatus();  <--- SAME METHOD CALL
  }

  Runtime Dispatch:
  - fleet[0].displayStatus() --> Rover.displayStatus() executes
      Output: Equipment ID, Energy, Terrain, Speed, Navigation

  - fleet[1].displayStatus() --> Drill.displayStatus() executes
      Output: Equipment ID, Energy, Drill Depth, Capacity

  - fleet[2].displayStatus() --> SolarPanel.displayStatus() executes
      Output: Equipment ID, Energy, Surface Area, Efficiency

  Same method call, DIFFERENT behavior based on actual object type!
```

**Caption:** Polymorphism allows a base class array to hold different subclass objects. At runtime, Java determines which subclass method to call based on the actual object type, not the reference type. This enables writing code once that works for all current and future subclasses.


### Abstrakte Klassen und Methoden

Eine **abstrakte Klasse** ist eine Klasse, die **nicht direkt instanziiert werden kann**. Sie dient als **Entwurf** für Subklassen.

Eine **abstrakte Methode** ist eine Methode, die **ohne Implementierung** deklariert ist. Subklassen **müssen** die Implementierung bereitstellen.

**Warum abstrakte Klassen?**:
- **Verträge erzwingen**: Zwinge alle Subklassen, bestimmte Methoden zu implementieren
- **Instanziierung verhindern**: Einige Klassen sind zu generisch, um instanziiert zu werden (z.B. "MissionEquipment" ohne Typspezifikation)
- **Polymorphie**: Biete einen gemeinsamen Typ für polymorphe Sammlungen

**Syntax**:
```java
// ABSTRAKTE BASISKLASSE
public abstract class MissionEquipment {
    protected String equipmentID;
    protected int energyLevel;

    // Konkrete Methoden (haben Implementierung)
    public MissionEquipment(String id, int energy) {
        this.equipmentID = id;
        this.energyLevel = energy;
    }

    public int getEnergy() {
        return energyLevel;
    }

    // ABSTRAKTE METHODE (keine Implementierung!)
    public abstract void performMaintenanceCheck();
}
```


[ASCII Diagram Description: Abstract class showing abstract methods without implementation and concrete methods with implementation, plus indication that abstract classes cannot be instantiated directly.]

```
  +----------------------------------------------------------------+
  |  public abstract class MissionEquipment                        |
  +----------------------------------------------------------------+
  |  # equipmentID: String                                         |
  |  # energyLevel: int                                            |
  +----------------------------------------------------------------+
  |  CONCRETE METHODS (have implementation):                       |
  |  + MissionEquipment(String id, int energy) { ... }             |
  |  + getEnergy(): int { return energyLevel; }                    |
  |  + displayStatus(): void { println(...); }                     |
  +----------------------------------------------------------------+
  |  ABSTRACT METHODS (no implementation - must be overridden):    |
  |  + performMaintenanceCheck(): void  <-- No body { }            |
  +----------------------------------------------------------------+
              |
              | Cannot instantiate abstract class:
              | MissionEquipment eq = new MissionEquipment(...);  X ERROR!
              |
              v
  +----------------------------------------------------------------+
  |  Concrete Subclasses MUST implement all abstract methods:      |
  +----------------------------------------------------------------+

  public class Rover extends MissionEquipment {
      @Override
      public void performMaintenanceCheck() {
          // Rover-specific maintenance implementation
          System.out.println("Checking navigation system...");
          System.out.println("Checking wheel integrity...");
      }
  }

  public class Drill extends MissionEquipment {
      @Override
      public void performMaintenanceCheck() {
          // Drill-specific maintenance implementation
          System.out.println("Checking drill bit condition...");
          System.out.println("Checking sample storage...");
      }
  }

  Now CAN instantiate concrete subclasses:
  MissionEquipment rover = new Rover(...);  ✓ OK
  MissionEquipment drill = new Drill(...);  ✓ OK
```

**Caption:** Abstract classes cannot be instantiated but provide a template for subclasses. Abstract methods enforce that all subclasses must provide their own implementation. This ensures consistency while allowing flexibility.


**Rules**:
- Abstract class declared with `abstract` keyword
- Abstract methods declared with `abstract` keyword, **no body** (no `{}`)
- Abstract classes **cannot be instantiated**:
  ```java
  MissionEquipment generic = new MissionEquipment(...);  // ERROR!
  ```
- Subclasses **must** implement all abstract methods (or be abstract themselves)

**Implementing Abstract Methods in Subclasses**:
```java
public class Rover extends MissionEquipment {
    // MUST implement abstract method from base class
    @Override
    public void performMaintenanceCheck() {
        System.out.println("Checking navigation system...");
        System.out.println("Checking wheel integrity...");
        // Rover-specific maintenance
    }
}

public class Drill extends MissionEquipment {
    @Override
    public void performMaintenanceCheck() {
        System.out.println("Checking drill bit condition...");
        System.out.println("Checking sample storage...");
        // Drill-specific maintenance
    }
}
```

**Benefits**:
- **Consistency**: All subclasses guaranteed to have `performMaintenanceCheck()` method
- **Polymorphism**: Can call `equipment.performMaintenanceCheck()` on any MissionEquipment, runtime dispatches to correct version
- **Flexibility**: Each subclass provides its own specialized implementation

### Polymorphism Example: MissionControl

Let's build a complete polymorphic system:

```java
// ABSTRACT BASE CLASS
public abstract class MissionEquipment {
    protected String equipmentID;
    protected int energyLevel;
    protected String operationalStatus;

    public MissionEquipment(String id, int energy, String status) {
        this.equipmentID = id;
        this.energyLevel = energy;
        this.operationalStatus = status;
    }

    // Concrete methods
    public void displayStatus() {
        System.out.println("  Equipment ID: " + equipmentID);
        System.out.println("  Energy: " + energyLevel + "%");
        System.out.println("  Status: " + operationalStatus);
    }

    public int getEnergy() { return energyLevel; }
    public String getEquipmentID() { return equipmentID; }

    // ABSTRACT METHOD - subclasses must implement
    public abstract void performMaintenanceCheck();
}

// SUBCLASSES (Rover, Drill, SolarPanel)
// [Implementations from previous section...]

// POLYMORPHIC CONTROLLER
public class MissionControl {
    private MissionEquipment[] fleet;  // POLYMORPHIC ARRAY
    private int fleetSize;
    private int capacity;

    public MissionControl(int capacity) {
        this.capacity = capacity;
        this.fleet = new MissionEquipment[capacity];
        this.fleetSize = 0;
    }

    // POLYMORPHIC PARAMETER - accepts ANY MissionEquipment subclass
    public void addEquipment(MissionEquipment equipment) {
        if (fleetSize >= capacity) {
            System.out.println("ERROR: Fleet at capacity.");
            return;
        }
        fleet[fleetSize] = equipment;  // Polymorphic assignment!
        fleetSize++;
        System.out.println("+ Added: " + equipment.getEquipmentID());
    }

    // POLYMORPHIC METHOD - works with any equipment type
    public void statusReportAll() {
        System.out.println("STATUS REPORT:");
        for (int i = 0; i < fleetSize; i++) {
            System.out.println("\n" + fleet[i].getEquipmentID() + ":");
            fleet[i].displayStatus();  // RUNTIME DISPATCH!
        }
    }

    // POLYMORPHIC METHOD - calls abstract method
    public void maintenanceCheckAll() {
        System.out.println("MAINTENANCE CHECK:");
        for (int i = 0; i < fleetSize; i++) {
            fleet[i].performMaintenanceCheck();  // RUNTIME DISPATCH!
            System.out.println();
        }
    }
}
```

**Using the Polymorphic System**:
```java
// Create MissionControl
MissionControl control = new MissionControl(10);

// Add diverse equipment types
control.addEquipment(new Rover("ROV-001", 100, "ACTIVE", "Rocky", 15, "GPS"));
control.addEquipment(new Drill("DRL-001", 80, "ACTIVE", 50, 10));
control.addEquipment(new SolarPanel("SOL-001", 100, "ACTIVE", 25.0, 92.0));
control.addEquipment(new Rover("ROV-002", 90, "ACTIVE", "Sandy", 18, "GPS"));

// Polymorphic method calls work on entire fleet!
control.statusReportAll();       // Calls displayStatus() on each (runtime dispatch)
control.maintenanceCheckAll();   // Calls performMaintenanceCheck() on each
```

**Output**:
```
STATUS REPORT:

ROV-001:
  Equipment ID: ROV-001
  Energy: 100%
  Status: ACTIVE
  Terrain: Rocky
  Speed: 15 kph
  Navigation: GPS

DRL-001:
  Equipment ID: DRL-001
  Energy: 80%
  Status: ACTIVE
  Drill Depth: 50m
  Sample Capacity: 10 kg

SOL-001:
  Equipment ID: SOL-001
  Energy: 100%
  Status: ACTIVE
  Surface Area: 25.0 m²
  Efficiency: 92.0%

...
```

**Notice**: MissionControl doesn't know or care about specific types. It treats everything as `MissionEquipment`, but each object responds with its own specialized behavior!

### The Power of Polymorphism

**Extensibility**: Add new equipment types without modifying MissionControl:

```java
// NEW SUBCLASS - No changes to MissionControl needed!
public class Excavator extends MissionEquipment {
    private int bucketCapacity;

    public Excavator(String id, int energy, String status, int capacity) {
        super(id, energy, status);
        this.bucketCapacity = capacity;
    }

    @Override
    public void performMaintenanceCheck() {
        System.out.println("Checking hydraulic system...");
        System.out.println("Checking bucket integrity...");
    }

    @Override
    public void displayStatus() {
        super.displayStatus();
        System.out.println("  Bucket Capacity: " + bucketCapacity + " m³");
    }
}

// ADD TO FLEET - works automatically!
control.addEquipment(new Excavator("EXC-001", 95, "ACTIVE", 5));
control.statusReportAll();  // Includes Excavator now!
control.maintenanceCheckAll();  // Excavator's maintenance check runs!
```

**MissionControl didn't change at all!** This is the power of polymorphism—code that works with the base class automatically works with all current and future subclasses.

### Common Pitfalls

**Pitfall 1: Trying to Instantiate Abstract Class**
```java
// ERROR: Cannot instantiate abstract class
MissionEquipment generic = new MissionEquipment("GEN", 100, "ACTIVE");

// FIX: Instantiate concrete subclass
MissionEquipment rover = new Rover("ROV-001", 100, "ACTIVE", ...);
```

**Pitfall 2: Forgetting to Implement Abstract Methods**
```java
// ERROR: Must implement abstract method from base class
public class Excavator extends MissionEquipment {
    // Compiler error: performMaintenanceCheck() not implemented!
}

// FIX: Implement all abstract methods
public class Excavator extends MissionEquipment {
    @Override
    public void performMaintenanceCheck() {
        // Implementation
    }
}
```

**Pitfall 3: Casting Without Checking Type**
```java
MissionEquipment equipment = fleet[0];  // Might be any subclass

// DANGEROUS: What if it's not a Rover?
Rover rover = (Rover) equipment;  // ClassCastException if equipment is Drill!
rover.move("Camp");

// SAFE: Check type first
if (equipment instanceof Rover) {
    Rover rover = (Rover) equipment;
    rover.move("Camp");
}
```

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Integration

### Alles zusammenbringen

Du hast die vier grundlegenden OOP-Konzepte einzeln erlernt. Schauen wir uns jetzt an, wie sie **zusammen** in einem kohärenten System funktionieren.

**Die vier Säulen in einem System**:

1. **Klassen & Objekte**: Definiere Entwürfe (Klassen) und erstelle Instanzen (Objekte)
2. **Kapselung**: Verberge interne Details, biete kontrollierten Zugriff
3. **Vererbung**: Erstelle spezialisierte Subklassen, die gemeinsame Merkmale erben
4. **Polymorphie**: Verwalte vielfältige Typen einheitlich über eine gemeinsame Schnittstelle

### Design-Prozess

Wenn du ein OOP-System entwirfst, folge diesem Prozess:

**Schritt 1: Identifiziere Objekte**
- Welche **Entitäten** existieren in deiner Domäne?
- Mars-Mission: Rover, Bohrer, Solarpanels, Lebenserhaltungseinheiten, Navigationsmodule...

**Schritt 2: Identifiziere gemeinsame Merkmale**
- Was **teilen** diese Entitäten?
- Alle Ausrüstungen: ID, Energieniveau, Betriebszustand

**Schritt 3: Entwerfe Klassenhierarchie**
- Erstelle **Basisklasse** für gemeinsame Merkmale
- Erstelle **Subklassen** für spezialisierte Merkmale
```
        MissionEquipment (Basis)
            /       |       \
         Rover   Drill  SolarPanel
```

**Schritt 4: Wende Kapselung an**
- Mache Attribute **private** oder **protected**
- Biete **öffentliche Methoden** für kontrollierten Zugriff
- **Validiere** Eingaben in Settern

**Schritt 5: Entwerfe polymorphe Schnittstelle**
- Welche Methoden sollten **alle** Subklassen haben?
- Mache sie **abstrakt**, wenn jede Subklasse spezialisiertes Verhalten braucht
- Beispiel: `performMaintenanceCheck()` - jeder Ausrüstungstyp, aber unterschiedliche Implementierung

**Schritt 6: Erstelle Controller/Manager**
- Baue eine Klasse, die Sammlungen von Objekten **polymorphisch** verwaltet
- Beispiel: `MissionControl` verwaltet `MissionEquipment[]`-Array

### Beispiel für ein komplettes System

Schauen wir uns ein komplettes System-Design an:

**Domäne**: Lebenserhaltungssystem für Mars-Habitat

**Schritt 1: Identifiziere Objekte**
- OxygenGenerator
- WaterRecycler
- TemperatureRegulator

**Schritt 2: Gemeinsame Merkmale**
- Alle haben: unitID, powerLevel, operationalStatus, alertLevel
- Alle benötigen: Notfall-Protokoll-Handhabung

**Schritt 3: Entwerfe Hierarchie**
```
      LifeSupportUnit (abstrakte Basisklasse)
          /       |           \
  OxygenGen  WaterRecycler  TempRegulator
```

**Schritt 4: Wende Kapselung an**
```java
public abstract class LifeSupportUnit {
    // PRIVATE/PROTECTED Attribute
    protected String unitID;
    protected int powerLevel;
    protected String operationalStatus;
    protected int alertLevel;

    // ÖFFENTLICHER Konstruktor mit Validierung
    public LifeSupportUnit(String id, int power, String status) {
        this.unitID = (id != null) ? id : "UNKNOWN";
        this.powerLevel = (power < 0) ? 0 : (power > 100) ? 100 : power;
        this.operationalStatus = status;
        this.alertLevel = 0;
    }

    // ÖFFENTLICHE Methoden für kontrollierten Zugriff
    public int getPower() { return powerLevel; }
    public void setPower(int power) {
        this.powerLevel = (power < 0) ? 0 : (power > 100) ? 100 : power;
    }
}
```

**Step 5: Polymorphic Interface**
```java
public abstract class LifeSupportUnit {
    // ...

    // ABSTRACT METHOD - forces all subclasses to implement
    public abstract void performEmergencyProtocol();
}

// Subclasses provide specialized implementations
public class OxygenGenerator extends LifeSupportUnit {
    @Override
    public void performEmergencyProtocol() {
        System.out.println("Increasing oxygen production to 150%!");
        // Oxygen-specific emergency response
    }
}

public class WaterRecycler extends LifeSupportUnit {
    @Override
    public void performEmergencyProtocol() {
        System.out.println("Entering water conservation mode!");
        // Water-specific emergency response
    }
}
```

**Step 6: Polymorphic Controller**
```java
public class LifeSupportControl {
    private LifeSupportUnit[] units;  // POLYMORPHIC ARRAY
    private int unitCount;

    public LifeSupportControl(int capacity) {
        this.units = new LifeSupportUnit[capacity];
        this.unitCount = 0;
    }

    // POLYMORPHIC PARAMETER
    public void addUnit(LifeSupportUnit unit) {
        units[unitCount] = unit;
        unitCount++;
    }

    // POLYMORPHIC METHOD - works with all unit types
    public void emergencyProtocolAll() {
        for (int i = 0; i < unitCount; i++) {
            units[i].performEmergencyProtocol();  // RUNTIME DISPATCH!
        }
    }
}
```

### Design Decisions

**When to Use Inheritance**:
✓ **Use when**: IS-A relationship exists (Rover IS-A MissionEquipment)
✗ **Don't use when**: Relationship is HAS-A (Rover HAS-A Engine) → use composition instead

**When to Make a Class Abstract**:
✓ **Use when**: Class is too generic to instantiate directly
✓ **Use when**: You want to force subclasses to implement certain methods
✗ **Don't use when**: The class represents a concrete, instantiable entity

**When to Make a Method Abstract**:
✓ **Use when**: Every subclass needs the method, but implementation differs
✗ **Don't use when**: You can provide a reasonable default implementation

**Protected vs. Private Fields**:
- **Use protected**: When subclasses need direct access
- **Use private**: When even subclasses shouldn't access directly (use getters/setters)

### Real-World Considerations

**Maintainability**:
- **Good Design**: Change base class → all subclasses inherit the change
- **Bad Design**: Copy-paste code across classes → must change in multiple places

**Testability**:
- **Good Design**: Test base class methods once
- **Good Design**: Test each subclass's specialized methods independently
- **Bad Design**: No inheritance → must test common code in every class

**Extensibility**:
- **Good Design**: Add new subclass → existing code works automatically
- **Bad Design**: Add new type → must modify controller/manager classes

### Integration Checklist

When building an OOP system, verify:

✓ **Classes and Objects**:
- [ ] Each class has a clear, single purpose
- [ ] Objects model real-world entities
- [ ] Constructor initializes all fields properly

✓ **Encapsulation**:
- [ ] All fields are private or protected
- [ ] Public methods provide controlled access
- [ ] Validation in setters protects invariants

✓ **Inheritance**:
- [ ] Base class contains common features
- [ ] Subclasses add specialized features
- [ ] Constructors use super() for chaining
- [ ] Method overrides use @Override annotation

✓ **Polymorphism**:
- [ ] Base class provides polymorphic type
- [ ] Controller uses base class arrays/parameters
- [ ] Methods dispatch to correct subclass at runtime
- [ ] System is extensible (new subclasses work automatically)

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Teststrategie

### Manuelles Testen in BlueJ

Da wir noch nicht JUnit verwenden (das ist Lektion 10!), wirst du **strukturiertes manuelles Testen** mit BlueJs Objektbank und Test-Methoden durchführen.

### Testen von Klassen und Kapselung

**Test-Ziel**: Objekterstellung, Attributinitialisierung, Kapselung überprüfen

**BlueJ-Workflow**:
1. **Kompiliere die Klasse**
2. **Erstelle Objekt**: Rechtsklick auf Klasse → `new Rover(...)`
3. **Rufe Methoden auf**: Rechtsklick auf Objekt → teste Getter, Setter, Verhaltensmethoden
4. **Überprüfe Zustand**: Rechtsklick auf Objekt → "Prüfen" → zeige Attributwerte
5. **Verifiziere Kapselung**: Versuche, private Attribute direkt zuzugreifen (sollte fehlschlagen)

**Test-Fälle für Übung 1 (Rover)**:

✓ **Normaler Fall**:
```
Erstelle: Rover("Spirit", 100, "Base Camp", "ACTIVE")
Teste Getter: getRoverId() → "Spirit", getEnergyLevel() → 100
Rufe move("Zone Delta") auf: Energie sollte auf 85 reduziert werden
Rufe recharge(20) auf: Energie sollte auf 100 erhöht werden (gedeckelt)
```

✓ **Grenzfall - Null-Energie**:
```
Erstelle: Rover("LowPower", 0, "Remote", "STANDBY")
Rufe move("Nearby") auf: Sollte Fehler zeigen, nicht bewegen
```

✓ **Grenzfall - Ungültige Setter-Werte**:
```
Erstelle: Rover("Test", 50, "Site", "ACTIVE")
Rufe setEnergyLevel(-50) auf: Sollte ablehnen, Energie unverändert
Rufe setEnergyLevel(150) auf: Sollte auf 100 gedeckelt sein
Rufe setLocation(null) auf: Sollte ablehnen, Location unverändert
```

✓ **Kapselungs-Test**:
```java
// Versuche zu schreiben:
Rover spirit = new Rover("Spirit", 100, "Base", "ACTIVE");
spirit.energyLevel = 200;  // Compiler-Fehler: energyLevel ist private!
```

### Testen von Vererbung

**Test-Ziel**: Verifiziere, dass Subklassen Basisklassen-Mitglieder erben, Konstruktor-Verkettung funktioniert

**Test-Fälle für Übung 2**:

✓ **Vererbungs-Überprüfung**:
```
Erstelle: Rover("ROV-001", 100, "ACTIVE", "Rocky", 15, "GPS")
Rufe geerbte Methode auf: getEnergy() → 100 (geerbt von MissionEquipment)
Rufe geerbte Methode auf: setEnergy(75) → Energie wechselt zu 75
Rufe spezialisierte Methode auf: move("Camp") → Rover-spezifisches Verhalten
```

✓ **Konstruktor-Verkettung**:
```
Erstelle: Drill("DRL-001", 80, "ACTIVE", 50, 7, 10)
Prüfe: Überprüfe, dass Basisklassen-Attribute (equipmentID, energyLevel) initialisiert sind
Prüfe: Überprüfe, dass Subklassen-Attribute (drillDepth, sampleCapacity) initialisiert sind
```

✓ **Methodenüberschreibung**:
```
Erstelle: Rover(...), Drill(...), SolarPanel(...)
Rufe displayStatus() auf jedem auf
Verifiziere: Jede zeigt Basisklassen-Info + spezialisierte Info
```

### Testen von Polymorphie

**Test-Ziel**: Verifiziere polymorphe Arrays, Runtime-Methodenauflösung, abstrakte Methoden

**Test-Fälle für Übung 3**:

✓ **Polymorphes Array**:
```
Erstelle: MissionControl(10)
Füge hinzu: Rover("ROV-001", ...), Drill("DRL-001", ...), SolarPanel("SOL-001", ...)
Rufe auf: displayFleetSummary() → Sollte alle 3 Ausrüstungseinheiten zeigen
```

✓ **Runtime-Methodenauflösung**:
```
Rufe auf: statusReportAll()
Verifiziere: Rover zeigt Terrain/Geschwindigkeit, Drill zeigt Tiefe/Kapazität, SolarPanel zeigt Fläche/Effizienz
Ergebnis: Gleicher Methodenaufruf (displayStatus), unterschiedliches Verhalten pro Typ!
```

✓ **Abstrakte Methoden-Polymorphie**:
```
Rufe auf: maintenanceCheckAll()
Verifiziere: Rover überprüft Navigation, Drill überprüft Bit, SolarPanel überprüft Ausrichtung
Ergebnis: Jede Subklassen-implementierung von performMaintenanceCheck() wird ausgeführt
```

✓ **Abstrakte Klassen-Beschränkung**:
```java
// Versuche zu schreiben:
MissionEquipment generic = new MissionEquipment("GEN", 100, "ACTIVE");
// Compiler-Fehler: MissionEquipment ist abstrakt, kann nicht instanziiert werden!
```

### Test-Dokumentation

**Dokumentiere deine Tests** in Kommentaren oder einer einfachen Textdatei:

```java
/**
 * TEST-ERGEBNISSE - Übung 1: Rover-Klasse
 * ======================================
 *
 * TEST 1: Normale Betriebsweise
 * - Erstelle Rover("Spirit", 100, "Base", "ACTIVE")
 * - move("Zone Delta"): Energie reduziert auf 85 ✓
 * - recharge(20): Energie erhöht auf 100 ✓
 * - BESTANDEN
 *
 * TEST 2: Grenzfall - Null-Energie
 * - Erstelle Rover("LowPower", 0, "Remote", "STANDBY")
 * - move("Nearby"): Fehlermeldung angezeigt, keine Bewegung ✓
 * - BESTANDEN
 *
 * TEST 3: Ungültige Setter-Werte
 * - setEnergyLevel(-50): Abgelehnt, Energie unverändert ✓
 * - setEnergyLevel(150): Gedeckelt auf 100 ✓
 * - setLocation(null): Abgelehnt, Location unverändert ✓
 * - BESTANDEN
 *
 * TEST 4: Kapselung
 * - Versuchter direkter Attributzugriff: Compiler-Fehler ✓
 * - BESTANDEN
 *
 * ALLE TESTS BESTANDEN ✓
 */
```

### Vorschau: JUnit (Lektion 10)

Jetzt testest du **manuell** – erstellst Objekte, rufst Methoden auf, überprüfst die Ausgabe visuell. In Lektion 10 lernst du **JUnit**, das diesen Prozess automatisiert:

**Manuell (Jetzt)**:
```java
Rover spirit = new Rover("Spirit", 100, "Base", "ACTIVE");
spirit.move("Zone Delta");
System.out.println(spirit.getEnergyLevel());  // Visuell überprüfen: sollte 85 sein
```

**Automatisiert (Lektion 10)**:
```java
@Test
public void testMove() {
    Rover spirit = new Rover("Spirit", 100, "Base", "ACTIVE");
    spirit.move("Zone Delta");
    assertEquals(85, spirit.getEnergyLevel());  // Automatische Verifizierung!
}
```

**Vorteile von JUnit** (kommt bald!):
- **Automatisiert**: Hunderte von Tests in Sekunden ausführen
- **Wiederholbar**: Tests laufen immer gleich ab
- **Regressions-Erkennung**: Wenn du später etwas brichst, erfassen Tests es
- **Dokumentation**: Tests dienen als Beispiele, wie Code funktionieren sollte

---

## Häufige Fehler

### Fehler 1: NullPointerException aus nicht initialisierten Objekten

**Problem**:
```java
Rover spirit;  // Deklariert aber nicht initialisiert!
spirit.move("Camp");  // NullPointerException!
```

**Warum**: `spirit` wird deklariert, enthält aber `null` (kein Objekt erstellt).

**Lösung**:
```java
Rover spirit = new Rover("Spirit", 100, "Base", "ACTIVE");  // ✓ Objekt erstellen
spirit.move("Camp");  // ✓ Funktioniert jetzt
```

**Debug-Tipp**: Wenn du `NullPointerException` siehst, überprüfe, dass du `new` zum Erstellen des Objekts verwendet hast.

---

### Fehler 2: `super()` in Subklassen-Konstruktoren vergessen

**Problem**:
```java
public class Rover extends MissionEquipment {
    public Rover(String id, int energy, String status, String terrain) {
        // FEHLER: Kein super()-Aufruf!
        this.terrainType = terrain;
    }
}
```

**Warum**: Basisklassen-Attribute (equipmentID, energyLevel, status) werden nie initialisiert.

**Lösung**:
```java
public Rover(String id, int energy, String status, String terrain) {
    super(id, energy, status);  // ✓ Initialisiere Basisklasse zuerst
    this.terrainType = terrain;
}
```

**Regel**: Wenn die Basisklasse einen Konstruktor mit Parametern hat, rufe **immer `super(...)` zuerst auf**.

---

### Fehler 3: Versuch, abstrakte Klassen zu instanziieren

**Problem**:
```java
MissionEquipment generic = new MissionEquipment("GEN", 100, "ACTIVE");
// Compiler-Fehler: MissionEquipment ist abstrakt; kann nicht instanziiert werden
```

**Warum**: Abstrakte Klassen sind unvollständig – sie können abstrakte Methoden ohne Implementierung haben.

**Lösung**:
```java
MissionEquipment rover = new Rover("ROV-001", 100, "ACTIVE", ...);  // ✓ Instanziiere Subklasse
```

**Verständnis**: Abstrakte Klassen sind **Entwürfe**, keine instanziierbaren Entitäten. Du musst konkrete Subklassen instanziieren.

---

### Fehler 4: Falsche Methodensignaturen (Überschreibt nicht wirklich)

**Problem**:
```java
public class MissionEquipment {
    public void displayStatus() { ... }
}

public class Rover extends MissionEquipment {
    // FALSCH: Unterschiedliche Signatur (Parameter hinzugefügt) - NICHT an Überschreibung!
    public void displayStatus(String message) { ... }
}
```

**Warum**: Methodensignaturen stimmen nicht überein (Parameterliste unterscheidet sich), also ist dies **nicht** eine Überschreibung – es ist eine **neue Methode**.

**Lösung**:
```java
@Override  // Compiler erfasst Signatur-Nichtübereinstimmung!
public void displayStatus() {  // ✓ Exakte Übereinstimmung
    super.displayStatus();
    System.out.println("  Terrain: " + terrainType);
}
```

**Prävention**: Verwende immer `@Override`-Annotation. Der Compiler wird einen Fehler ausgeben, wenn die Methode nicht wirklich überschrieben wird.

---

### Fehler 5: Klassennamen mit Objektnamen verwechseln

**Problem**:
```java
Rover.move("Camp");  // FEHLER: Kann nicht instance-Methode auf Klassennamen aufrufen!
```

**Warum**: `Rover` ist die **Klasse** (Entwurf), nicht ein **Objekt**. Instance-Methoden müssen auf Objekten aufgerufen werden.

**Lösung**:
```java
Rover spirit = new Rover(...);  // Objekt erstellen
spirit.move("Camp");  // ✓ Methode auf Objekt aufrufen
```

---

### Fehler 6: Zugriffmodifizierer-Probleme

**Problem**:
```java
public class MissionEquipment {
    private String equipmentID;  // private
}

public class Rover extends MissionEquipment {
    public void showID() {
        System.out.println(equipmentID);  // FEHLER: equipmentID ist private!
    }
}
```

**Warum**: Private Attribute sind **nicht für Subklassen zugänglich**.

**Lösung**:
```java
// Option 1: Mache Attribut protected
protected String equipmentID;  // ✓ Für Subklassen zugänglich

// Option 2: Verwende öffentlichen Getter
public String getEquipmentID() { return equipmentID; }
// In Subklasse:
System.out.println(getEquipmentID());  // ✓ Verwende Getter
```

---

### Fehler 7: Array-Index außerhalb der Grenzen in der Flottenverwaltung

**Problem**:
```java
public class MissionControl {
    private MissionEquipment[] fleet = new MissionEquipment[10];
    private int fleetSize = 0;

    public void displayAll() {
        for (int i = 0; i < fleet.length; i++) {  // FALSCH: Verwendet Array-Länge!
            fleet[i].displayStatus();  // Absturz wenn i >= fleetSize!
        }
    }
}
```

**Warum**: Array hat Kapazität 10, aber nur `fleetSize`-Elemente sind tatsächlich hinzugefügt. Zugriff über `fleetSize` gibt `null`.

**Lösung**:
```java
public void displayAll() {
    for (int i = 0; i < fleetSize; i++) {  // ✓ Verwende tatsächliche Größe, nicht Kapazität
        fleet[i].displayStatus();
    }
}
```

---

### Fehler 8: Überschriebene Methoden restriktiver machen

**Problem**:
```java
public class MissionEquipment {
    public void displayStatus() { ... }  // public
}

public class Rover extends MissionEquipment {
    @Override
    private void displayStatus() { ... }  // FEHLER: Kann nicht restriktiver machen!
}
```

**Warum**: Subklassen-Methoden können **nicht weniger zugänglich** sein als Basisklassen-Methoden (verstößt gegen Liskov Substitution Principle).

**Lösung**:
```java
@Override
public void displayStatus() { ... }  // ✓ Behalte gleich oder weniger restriktiv
```

**Regel**: Zugriffsstufe kann gleich bleiben oder **weniger** restriktiv werden (z.B. protected → public), niemals **mehr** restriktiv.

/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\/\

## Verweise auf Lektion 10

### Was kommt als Nächstes: Lektion 10

Du hast die Grundlagen der Objektorientierten Programmierung gemeistert! In **Lektion 10: Datenstrukturen & Design-Muster** wirst du auf diesem Fundament aufbauen:

**Schnittstellen** (erweitert Polymorphie):
- **Mehrere Verträge**: Eine Klasse kann mehrere Schnittstellen implementieren (anders als einzelne Vererbung)
- **Flexibles Design**: "Flyable"-Schnittstelle für alles, das fliegt (Drohne, Vogel, Hubschrauber)
- **Polymorphie 2.0**: Auch unverwandte Klassen können eine gemeinsame Schnittstelle teilen

**Collections API** (auf Wiedersehen manuelle Arrays!):
- **ArrayList**: Dynamische Arrays, die automatisch wachsen
- **HashMap**: Schlüssel-Wert-Speicherung (O(1)-Suche!)
- **LinkedList, TreeSet, PriorityQueue**: Spezialisierte Datenstrukturen
- **Iteratoren**: Elegante Schleifen über Sammlungen

**JUnit Testing** (automatisiere, was du manuell machst):
- **@Test-Annotationen**: Markiere Methoden als Tests
- **Assertions**: `assertEquals(expected, actual)` - automatische Verifizierung
- **Test-Suites**: Führe hunderte Tests in Sekunden aus
- **Mocking**: Isoliere Komponenten zum Testen

**Design-Muster** (bewährte Lösungen für häufige Probleme):
- **Factory-Muster**: Zentralisiere Objekterstellung
- **Singleton-Muster**: Stelle sicher, dass nur eine Instanz existiert
- **Observer-Muster**: Ereignisgesteuerte Programmierung
- **Strategy-Muster**: Wechsle Algorithmen zur Laufzeit

**Warum diese Dinge wichtig sind**:
- **Schnittstellen**: Machen deine Designs flexibler
- **Sammlungen**: Ersetze fehleranfällige manuelle Array-Verwaltung
- **JUnit**: Erfasse Fehler, bevor sie in die Produktion gehen
- **Design-Muster**: Lerne branchenstandardisierte Lösungen

### Von hier zur Industrie

Die OOP-Konzepte, die du heute gelernt hast, sind **universell**:

**Spielentwicklung**:
- GameObject-Basisklasse → Player, Enemy, Powerup-Subklassen
- Polymorphe Visualisierung: `for (GameObject obj : gameObjects) { obj.render(); }`

**Web-Entwicklung**:
- User-Basisklasse → Admin, Customer, Guest-Subklassen
- Polymorphe Authentifizierung: `if (user.hasPermission("edit")) { ... }`

**Data Science**:
- DataSource-Basisklasse → CSV, JSON, Database-Subklassen
- Polymorphes Laden: `for (DataSource source : sources) { source.load(); }`

**Mobile Apps**:
- Widget-Basisklasse → Button, TextField, ImageView-Subklassen
- Polymorphe Ereignisbehandlung: `widget.handleTouch(event)`

**Alle großen Programmiersprachen unterstützen OOP**:
- Java, C++, Python, C#, JavaScript, Swift, Kotlin, Ruby, PHP...
- Lerne es einmal, wende es überall an!

---

## Glossar

### Grundkonzepte

**Klasse**
- Ein **Entwurf** oder eine **Vorlage**, die die Struktur (Attribute) und das Verhalten (Methoden) für Objekte definiert.
- Beispiel: Die `Rover`-Klasse definiert, was alle Rover-Objekte haben und tun können.

**Objekt**
- Eine **spezifische Instanz**, die aus einer Klasse erstellt wird.
- Beispiel: `spirit` und `opportunity` sind zwei separate Rover-Objekte.

**Instanziierung**
- Der Prozess des **Erstellens eines Objekts** aus einer Klasse mit dem Schlüsselwort `new`.
- Beispiel: `Rover spirit = new Rover(...);`

**Kapselung**
- **Interne Details verbergen** und kontrollierten Zugriff über öffentliche Methoden bieten.
- Erreicht durch Festlegung von Attributen als `private` und Bereitstellung öffentlicher Getter/Setter.

**Vererbung**
- Erstellung von **spezialisierten Klassen** (Subklassen), die Attribute und Methoden von einer **Basisklasse** (Superklasse) **erben**.
- Modelliert eine **IS-A-Beziehung**.
- Beispiel: Rover **IS-A** MissionEquipment.

**Polymorphie**
- Behandlung von Objekten verschiedener Typen **einheitlich** über eine gemeinsame Schnittstelle (Basisklasse oder Schnittstelle).
- Methodenaufrufe werden zur **Laufzeit** an die korrekte Subklassen-Implementierung verteilt.
- Beispiel: `equipment.displayStatus()` ruft unterschiedliche Versionen je nach tatsächlichem Objekttyp auf.

**Abstraktion**
- Vereinfachung komplexer Systeme durch Modellierung von Klassen auf einer angemessenen Detailebene.
- **Abstrakte Klassen** können nicht instanziiert werden und können **abstrakte Methoden** ohne Implementierung enthalten.

---

### Klassstruktur-Begriffe

**Attribut (Instanzvariable)**
- Eine Variable, die Daten **für jedes Objekt** speichert.
- Jedes Objekt hat seine eigene Kopie.
- Beispiel: `private int energyLevel;`

**Methode (Instanzmethode)**
- Eine Funktion, die in einer Klasse definiert ist und mit Objektdaten arbeitet.
- Beispiel: `public void move(String destination) { ... }`

**Konstruktor**
- Eine besondere Methode mit dem **gleichen Namen wie die Klasse** und **keinem Rückgabetyp**.
- Wird automatisch aufgerufen, wenn ein neues Objekt mit `new` erstellt wird.
- Initialisiert Objekt-Attribute.
- Beispiel: `public Rover(String id, int energy) { ... }`

**Getter**
- Eine Methode, die den Wert eines privaten Attributs **zurückgibt** (Lesezugriff).
- Konvention: `get` + Attributname (großgeschrieben).
- Beispiel: `public int getEnergyLevel() { return energyLevel; }`

**Setter**
- Eine Methode, die den Wert eines privaten Attributs **ändert** (Schreibzugriff), normalerweise mit Validierung.
- Konvention: `set` + Attributname (großgeschrieben).
- Beispiel: `public void setEnergyLevel(int energy) { this.energyLevel = energy; }`

---

### Vererbungs-Begriffe

**Basisklasse (Superklasse, Oberklasse)**
- Die Klasse, von der **geerbt wird**.
- Enthält gemeinsame Attribute und Methoden.
- Beispiel: `MissionEquipment` ist die Basisklasse.

**Subklasse (Abgeleitete Klasse, Unterklasse)**
- Die Klasse, die von einer Basisklasse **erbt**.
- Fügt spezialisierte Attribute und Methoden hinzu.
- Beispiel: `Rover extends MissionEquipment` - Rover ist die Subklasse.

**`extends`-Schlüsselwort**
- Etabliert die Vererbungsbeziehung.
- Syntax: `public class Rover extends MissionEquipment { ... }`

**`super`-Schlüsselwort**
- Bezieht sich auf die **Superklasse** (Basisklasse).
- Wird verwendet, um den Superklassen-Konstruktor aufzurufen: `super(id, energy, status);`
- Wird verwendet, um eine überschriebene Superklassen-Methode aufzurufen: `super.displayStatus();`

**Methodenüberschreibung**
- Bereitstellung einer **spezialisierten Implementierung** einer in der Basisklasse bereits definierten Methode.
- Syntax: Verwende `@Override`-Annotation, stimme die Methodensignatur genau ab.
- Beispiel: Rover überschreibt `displayStatus()`, um Terrain-Informationen hinzuzufügen.

**`@Override`-Annotation**
- Optionale aber empfehlenswerte Annotation vor überschriebenen Methoden.
- Der Compiler überprüft, dass die Methode tatsächlich eine Basisklassen-Methode überschreibt.
- Verhindert Fehler durch Tippfehler oder falsche Signaturen.

**`protected`-Zugriffmodifizierer**
- Zugänglich in der gleichen Klasse, Subklassen und dem gleichen Paket.
- Verwende für Attribute, auf die Subklassen zugreifen müssen.

**Abstrakte Klasse**
- Eine Klasse, die mit dem `abstract`-Schlüsselwort deklariert ist und **nicht instanziiert werden kann**.
- Kann **abstrakte Methoden** (keine Implementierung) enthalten.
- Dient als Entwurf für Subklassen.
- Beispiel: `public abstract class MissionEquipment { ... }`

**Abstrakte Methode**
- Eine Methode, die mit dem `abstract`-Schlüsselwort deklariert ist und **keinen Rumpf** (keine Implementierung) hat.
- Subklassen **müssen** abstrakte Methoden implementieren (oder selbst abstrakt sein).
- Beispiel: `public abstract void performMaintenanceCheck();`

**Konkrete Klasse**
- Eine Klasse, die **instanziiert werden kann** (nicht abstrakt).
- Muss alle abstrakten Methoden aus Basisklassen implementieren.

---

### Polymorphie-Begriffe

**Polymorphe Referenz**
- Eine Basisklassen-Variable, die eine Referenz zu einem Subklassen-Objekt hält.
- Beispiel: `MissionEquipment equipment = new Rover(...);`

**Polymorphes Array/Sammlung**
- Ein Array (oder Sammlung) vom Basisklassen-Typ, das Objekte beliebiger Subklassen halten kann.
- Beispiel: `MissionEquipment[] fleet = new MissionEquipment[10];`

**Runtime-Methodenauflösung (Dynamischer Dispatch)**
- Der Prozess, durch den Java **zur Laufzeit** bestimmt, welche Methoden-Implementierung ausgeführt werden soll, basierend auf dem **tatsächlichen Objekttyp**, nicht dem Referenztyp.
- Beispiel: `equipment.displayStatus()` ruft `Rover.displayStatus()` auf, wenn equipment tatsächlich ein Rover ist.

**Kompilierungs-Zeit-Typ vs. Runtime-Typ**
- **Kompilierungs-Zeit-Typ**: Typ der Referenzvariablen (was der Compiler sieht).
- **Runtime-Typ**: Tatsächlicher Typ des Objekts (was im Speicher existiert).
- Beispiel: `MissionEquipment equipment = new Rover(...)` → Kompilierungszeit: MissionEquipment, Laufzeit: Rover.

**`instanceof`-Operator**
- Überprüft, ob ein Objekt eine Instanz einer bestimmten Klasse ist.
- Gibt `true` oder `false` zurück.
- Beispiel: `if (equipment instanceof Rover) { ... }`

**Typumwandlung**
- Umwandlung einer Basisklassen-Referenz zu einer Subklassen-Referenz.
- Syntax: `Rover rover = (Rover) equipment;`
- Gefährlich, wenn der Runtime-Typ nicht übereinstimmt – verwende `instanceof` zuerst zur Überprüfung.

---

### Zugriffmodifizierer

**`private`**
- Zugänglich **nur innerhalb der gleichen Klasse**.
- Verwende für Attribute, um Kapselung durchzusetzen.

**`public`**
- Zugänglich **von überall**.
- Verwende für Methoden, die die öffentliche Schnittstelle der Klasse bilden.

**`protected`**
- Zugänglich in der gleichen Klasse, Subklassen und dem gleichen Paket.
- Verwende für Attribute, auf die Subklassen zugreifen müssen.

**(default / Paket-privat)**
- Kein Modifizierer angegeben.
- Zugänglich nur innerhalb des gleichen Pakets.
- Wird selten explizit verwendet.

---

### Weitere wichtige Begriffe

**`this`-Schlüsselwort**
- Bezieht sich auf die **aktuelle Objektinstanz**.
- Wird verwendet, um zwischen Attributnamen und Parameternamen zu unterscheiden.
- Beispiel: `this.energyLevel = energyLevel;`

**IS-A-Beziehung**
- Vererbungsbeziehung: Subklasse IS-A Basisklasse.
- Beispiel: Rover IS-A MissionEquipment.
- Test: Kannst du sagen "A [Subklasse] ist ein [Basisklasse]" und es macht Sinn?

**HAS-A-Beziehung**
- Zusammensetzungsbeziehung: Klasse HAS-A Attribut eines anderen Klassentyps.
- Beispiel: Rover HAS-A Engine (Attribut).
- Unterschiedlich von Vererbung – verwende Zusammensetzung, nicht Vererbung.

**BlueJ-Objektbank**
- Visueller Bereich in BlueJ, in dem instanziierte Objekte erscheinen.
- Ermöglicht interaktives Testen: erstelle Objekte, rufe Methoden auf, inspiziere Zustand.

**Signatur (Methodensignatur)**
- Name der Methode + Parametertypen (nicht einschließlich Rückgabetyp).
- Beispiel: `move(String)` ist die Signatur von `public void move(String destination)`.
- Zum Überschreiben müssen Signaturen genau übereinstimmen.

---

### UML-Grundlagen

**UML (Unified Modeling Language)**
- Standardnotation zur Visualisierung von Klassenstrukturen und -beziehungen.
- Nicht erforderlich für diese Lektion, aber nützlich für Design-Dokumentation.

**Klassen-Diagramm-Feld**:
```
+-------------------+
| ClassName         |  ← Klassenname
+-------------------+
| - field1: type    |  ← Attribute (- bedeutet private)
| # field2: type    |  ← Attribute (# bedeutet protected)
+-------------------+
| + method1(): ret  |  ← Methoden (+ bedeutet public)
| + method2(): ret  |
+-------------------+
```

**Vererbungspfeil**:
```
   BaseClass
       ↑
       |
   Subclass
```
Pfeil zeigt von Subklasse zu Basisklasse (Kind zu Eltern).

**Beziehungstypen** (Vorschau für Lektion 10):
- **Feste Linie mit hohlem Pfeil**: Vererbung (IS-A)
- **Gestrichelte Linie mit hohlem Pfeil**: Schnittstellen-Implementierung
- **Feste Linie mit ausgefüllter Raute**: Zusammensetzung (HAS-A, starkes Eigentum)
- **Feste Linie mit hohler Raute**: Aggregation (HAS-A, schwaches Eigentum)

---

## Zusammenfassung

Du hast Lektion 9 abgeschlossen – Herzlichen Glückwunsch! Du verstehst jetzt die vier grundlegenden Säulen der Objektorientierten Programmierung:

1. **Klassen & Objekte**: Entwürfe und Instanzen
2. **Kapselung**: Details verbergen, Daten schützen
3. **Vererbung**: Spezialisierte Subklassen, die gemeinsame Merkmale erben
4. **Polymorphie**: Einheitliche Schnittstelle für vielfältige Typen

**Wichtigste Erkenntnisse**:
- OOP modelliert Code als interagierende Objekte (wie Entitäten in der realen Welt)
- Kapselung schützt Datenintegrität durch kontrollierten Zugriff
- Vererbung eliminiert Code-Duplikation und modelliert IS-A-Beziehungen
- Polymorphie ermöglicht erweiterbare, wartbare Systeme

**Du bist jetzt bereit für**:
- Das Entwerfen komplexer objektorientierter Systeme
- Das Aufbau modularer, wartbarer Codebases
- Lektion 10: Datenstrukturen, Schnittstellen, JUnit und Design-Muster

**Weiter erforschen**:
- Entwerfe deine eigenen OOP-Systeme für Projekte, die du leidenschaftlich verfolgst
- Experimentiere mit BlueJs Objektbank und Klassendiagrammen
- Denke über reale Entitäten als potenzielle Klassen nach

**Die Mars-Mission geht weiter – du bist jetzt ausgestattet, um intelligente, skalierbare Systeme zu bauen!**
