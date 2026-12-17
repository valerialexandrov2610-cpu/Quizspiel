# Informatik-Quiz: Java-Grundlagen

## Beschreibung
Ein Quiz-Spiel für die Konsole, das 8 Fragen zu den Java-Grundlagen stellt. Der Spieler tippt seine Antworten ein und bekommt sofort eine Rückmeldung, ob sie richtig oder falsch ist. Am Ende zeigt das Programm die Punkte, die Prozent und eine Bewertung an. So kann man den Stoff aus dem Informatik-Unterricht spielerisch wiederholen.

## Funktionen
* Drei Arten von Fragen: Auswahl-Fragen (Antwort 1, 2 oder 3), Ja/Nein-Fragen und Zahlen-Fragen.
* Sofortige Rückmeldung nach jeder Frage („RICHTIG!“ oder „FALSCH!“ mit der richtigen Lösung).
* Punktezählung: Auswahl- und Ja/Nein-Fragen geben 1 Punkt, Zahlen-Fragen 2 Punkte (maximal 10 Punkte).
* Ergebnis am Ende mit Prozent und Bewertung (von „Sehr gut!“ bis „Nicht bestanden“).
* Falsche Eingaben (zum Beispiel Buchstaben statt einer Zahl) werden abgefangen, das Programm stürzt nicht ab.
* Das Quiz kann beliebig oft wiederholt werden.

## Technische Voraussetzungen
* Java Version: Java 17 oder höher (entwickelt mit Java 25)
* Entwicklungsumgebung: Eclipse IDE for Java Developers

## Installation und Ausführung
1. **Repository klonen:**
   Laden Sie den Code herunter oder klonen Sie das Repository in Ihr lokales Verzeichnis:
   `git clone https://github.com/valerialexandrov2610-cpu/Quizspiel.git`
2. **Code kompilieren:**
   Navigieren Sie im Terminal in den Ordner mit der Datei `Quiz.java` und kompilieren Sie das Programm:
   `javac Quiz.java`
3. **Programm starten:**
   Führen Sie das kompilierte Programm aus:
   `java Quiz`

**Alternativ in Eclipse:** Neues Java-Projekt anlegen, `Quiz.java` in den Ordner `src` kopieren, dann Rechtsklick auf `Quiz.java` → **Run As → Java Application**.

## Bedienung (User Guide)
Nach dem Start erscheint die Überschrift, und die erste Frage wird gestellt.

* Bei einer **Auswahl-Frage** tippen Sie die Nummer der Antwort ein (1, 2 oder 3) und drücken Enter.
* Bei einer **Ja/Nein-Frage** tippen Sie `ja` oder `nein` ein (Groß- und Kleinschreibung ist egal).
* Bei einer **Zahlen-Frage** tippen Sie eine Zahl ein.

Nach jeder Antwort sehen Sie, ob sie richtig war. Nach der 8. Frage erscheint das Ergebnis. Danach werden Sie gefragt: „Nochmal spielen? (ja/nein)“. Mit `ja` startet das Quiz neu, mit `nein` wird das Programm beendet.

### Aufbau des Programms
Das Programm besteht aus 5 Klassen in der Datei `Quiz.java`:

| Klasse | Aufgabe |
| --- | --- |
| `Frage` | Oberklasse: speichert Fragetext und Punkte |
| `AuswahlFrage` | Frage mit 3 Antworten (erbt von `Frage`) |
| `JaNeinFrage` | Frage mit „ja“ oder „nein“ (erbt von `Frage`) |
| `ZahlenFrage` | Frage mit einer Zahl als Antwort, 2 Punkte (erbt von `Frage`) |
| `Quiz` | Hauptprogramm: stellt die Fragen, zählt die Punkte, zeigt das Ergebnis |

Verwendete Konzepte: Variablen, `if`/`else`, `for`- und `do-while`-Schleifen, Arrays, Klassen und Objekte, Vererbung (`extends`, `super`), Polymorphismus (Überschreiben von Methoden) und Ausnahmebehandlung (`try`/`catch`).

## Planungsdokumente
* Die Flussdiagramme befinden sich im Ordner `/docs/flussdiagramme`:
  * `01_hauptablauf.png` – Ablauf des ganzen Quiz (Methode `main`)
  * `02_antwort_pruefen_zahl.png` – Antwort prüfen bei Auswahl- und Zahlen-Fragen
  * `03_antwort_pruefen_janein.png` – Antwort prüfen bei Ja/Nein-Fragen
  * `04_ergebnis.png` – Ergebnis berechnen und bewerten
* Die Vor- und Nachbedingungen für die Kernmethoden sind in der Datei `/docs/bedingungen.md` und zusätzlich als Kommentare direkt im Code dokumentiert.

### Flussdiagramm: Hauptablauf
![Flussdiagramm Hauptablauf](docs/flussdiagramme/01_hauptablauf.png)

## Autor
* **Valeri Alexandrov** - Fakultetsnummer: 271226003
