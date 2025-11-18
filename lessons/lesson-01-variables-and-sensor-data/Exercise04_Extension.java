/**
 * Übung 4: Erweiterungsherausforderung (Optional)
 *
 * PROGRESSION: Dies ist Übung 4 von 4 - die abschließende Herausforderung!
 *              Beenden Sie die Übungen 1-3 vor dem Versuch dieser optionalen Erweiterung.
 *
 * Mission Context: Glückwunsch, Ingenieur! Sie haben die Grundlagen beherrscht
 * Variablendeklaration, Berechnungen und Ausgabeformatierung. Mission Control
 * ist beeindruckt von Ihrer Arbeit und weist Ihnen eine fortgeschrittene Aufgabe zu: Erweitern Sie
 * das Sensor-Überwachungssystem des Rovers mit zusätzlichen Funktionen.
 *
 * Dies ist eine offene Herausforderung mit minimalen Grundgerüsten. Nutzen Sie Ihre Kreativität
 * und wenden Sie das an, was Sie gelernt haben, um ein umfassenderes Überwachungssystem aufzubauen.
 *
 * Herausforderungsaufgaben (wählen Sie 2-3 oder versuchen Sie alle):
 * 1. Fügen Sie 3+ neue Sensortypen hinzu (z.B. Strahlung, Luftfeuchtigkeit, Windgeschwindigkeit, UV-Index)
 * 2. Implementieren Sie Mehrtagesmeldungen (speichern Sie Daten für 2-3 verschiedene Missionstage)
 * 3. Fügen Sie komplexere Berechnungen hinzu (z.B. tägliche Trends, Unterschiede zwischen Tagen)
 * 4. Erstellen Sie einen detaillierteren formatierten Bericht mit Abschnitten und Überschriften
 * 5. Fügen Sie boolesche Statusflags für mehrere Sensoren hinzu
 * 6. Berechnen Sie abgeleitete Metriken (z.B. Bewohnbarkeitswert aus mehreren Sensoren)
 *
 * Learning Focus:
 * - Unabhängige Anwendung gelernter Konzepte
 * - Kreatives Problemlösen
 * - Planung und Organisation von Code
 * - Experimentieren und Erkundung
 *
 * @author Mars Mission Programming Academy
 * @version 1.0
 */
public class Exercise04_Extension {

    /**
     * Main method - Wenden Sie Ihr Wissen kreativ an!
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {

        // ===================================================================
        // IHR ERWEITERUNGSCODE BEGINNT HIER
        // ===================================================================
        // Richtlinien und Vorschläge:
        //
        // NEUE SENSORTYPEN ZU BERÜCKSICHTIGEN:
        // - Strahlungsniveau (double): 0,0 bis 0,3 Millisievert/Tag
        // - Luftfeuchtigkeit (double): 0,0 bis 0,1% (Der Mars ist sehr trocken!)
        // - Windgeschwindigkeit (double): 0 bis 30 m/s
        // - UV-Index (double): 1,0 bis 9,0
        // - Staubkonzentration (double): 0,0 bis 100,0 Mikrogramm/m³
        // - Solarenergie (double): 0,0 bis 100,0% Ladung
        // - Seismische Aktivität (double): 0,0 bis 5,0 Magnitude
        //
        // MEHRTAGESMELDUNGS-IDEEN:
        // - Speichern Sie Sensormessungen für Missionstag 10, Missionstag 11, Missionstag 12
        // - Berechnen Sie, wie sich die Messwerte zwischen den Tagen änderten
        // - Finden Sie den wärmsten/kältesten Tag
        // - Berechnen Sie mehrtägige Durchschnitte
        //
        // FORTGESCHRITTENE BERECHNUNGEN:
        // - Temperaturtrend: Wird es wärmer oder kälter?
        // - Druckstabilität: Wie sehr variiert es?
        // - Bewohnbarkeitswert: Kombinieren Sie mehrere Faktoren
        // - Energieeffizienz: Solarenergie vs. Temperaturkorrelation
        //
        // FORMATIERUNGSHERAUSFORDERUNGEN:
        // - Erstellen Sie einen Mehrbereichsbericht mit Überschriften
        // - Fügen Sie Trennlinien hinzu (====== oder ------)
        // - Gruppieren Sie zusammenhängende Sensoren
        // - Fügen Sie Zeitstempel oder detaillierte Sensorstatus hinzu
        //
        // Denken Sie daran: Bleiben Sie im Lektionsbereich!
        // - Verwenden Sie nur Variablen (noch keine Arrays)
        // - Verwenden Sie nur grundlegende Arithmetik (keine Bedingungen oder Schleifen)
        // - Verwenden Sie nur abgedeckte Datentypen: int, double, String, boolean


        // TODO: [Erweiterungsherausforderung] Implementieren Sie Ihr fortgeschrittenes Sensor-Überwachungssystem
        // Planen Sie Ihren Ansatz, deklarieren Sie Ihre Variablen, führen Sie Berechnungen durch,
        // und erstellen Sie formatierte Ausgabe. Seien Sie kreativ!













        // ===================================================================
        // STRETCH GOALS (für fortgeschrittene Schüler)
        // ===================================================================
        // Wenn Sie die Hauptaufgaben abgeschlossen haben, versuchen Sie diese:
        //
        // 1. Erstellen Sie einen "Datenqualitätsbericht", der zeigt, welche Sensoren betriebsbereit sind
        // 2. Berechnen Sie prozentuale Änderungen zwischen Tagen (z.B. "Temperatur +5,2%")
        // 3. Erstellen Sie eine umfassende "Missionszusammenfassung", die mehrere Missionstage kombiniert
        // 4. Fügen Sie Sensorkalibrierungsdaten hinzu (Offsetwerte, Genauigkeitsbewertungen)
        // 5. Erstellen Sie mehrere Berichtsformate (Zusammenfassung vs. detailliert)


    }
}

/*
 * HINWEIS: Diese Übung hat keine "erwartete Ausgabe", weil sie offenede ist!
 * Ihre Ausgabe sollte demonstrieren:
 * - Kreative Nutzung von Variablen und Datentypen
 * - Korrekte arithmetische Berechnungen
 * - Professionelle, lesbare Formatierung
 * - Anwendung von Konzepten aus den Übungen 1-3
 *
 * Die Beispielausgabe könnte so aussehen:
 * ================================================
 * [MISSIONSTAG 10] UMFASSENDER UMWELTBERICHT
 * ================================================
 * Temperatur: -45,3 C | Druck: 650 Pa | CO2: 95,2%
 * Strahlung: 0,15 mSv/Tag | UV-Index: 4,5
 * Windgeschwindigkeit: 12,3 m/s | Luftfeuchtigkeit: 0,03%
 * Solarenergie: 78,5% | Alle Sensoren: BETRIEBSBEREIT
 * ================================================
 * [MISSIONSTAG 11] UMFASSENDER UMWELTBERICHT
 * ================================================
 * Temperatur: -43,1 C | Druck: 655 Pa | CO2: 95,3%
 * Strahlung: 0,14 mSv/Tag | UV-Index: 4,8
 * Windgeschwindigkeit: 8,7 m/s | Luftfeuchtigkeit: 0,04%
 * Solarenergie: 82,1% | Alle Sensoren: BETRIEBSBEREIT
 * ================================================
 * MEHRTAGIGE ANALYSE:
 * Temperaturänderung: +2,2 C (Wärmungstrend)
 * Durchschnittliche Solarenergie: 80,3%
 * ================================================
 */
