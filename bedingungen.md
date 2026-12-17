# Vor- und Nachbedingungen

Hier stehen die Vor- und Nachbedingungen für die wichtigsten Methoden meines Quiz-Spiels.

- **Vorbedingung:** Was muss stimmen, **bevor** die Methode ausgeführt wird?
- **Nachbedingung:** Was ist garantiert, **nachdem** die Methode fertig ist?

---

## Klasse `Frage` (Oberklasse)

### Konstruktor `Frage(String text, int punkte)`
- **Vorbedingung:** `text` ist nicht leer. `punkte` ist größer als 0.
- **Nachbedingung:** Ein neues Frage-Objekt ist erstellt. Es speichert den Fragetext und die Punkte.

### `getText()` und `getPunkte()`
- **Vorbedingung:** Das Frage-Objekt wurde mit dem Konstruktor erstellt.
- **Nachbedingung:** Der gespeicherte Fragetext bzw. die Punkte werden zurückgegeben. Das Objekt wird nicht verändert.

---

## Klasse `AuswahlFrage`

### Konstruktor `AuswahlFrage(String text, String[] anworten, int richtig)`
- **Vorbedingung:** `anworten` enthält mindestens eine Antwort. `richtig` liegt zwischen 1 und der Anzahl der Antworten (hier 1 bis 3).
- **Nachbedingung:** Eine Auswahl-Frage mit 1 Punkt ist erstellt. Die Antworten und die Nummer der richtigen Antwort sind gespeichert.

### `zeigen()`
- **Vorbedingung:** Die Frage wurde erstellt, und das Array `anworten` ist gefüllt.
- **Nachbedingung:** Der Fragetext und alle Antworten mit den Nummern 1, 2, 3 stehen in der Konsole. Danach steht die Aufforderung „Deine Antwort (1-3):“.

### `istRichtig(String antwort)`
- **Vorbedingung:** `antwort` ist der Text, den der Spieler eingetippt hat (er darf auch falsch sein, zum Beispiel Buchstaben).
- **Nachbedingung:** Gibt `true` zurück, wenn die eingetippte Zahl gleich `richtig` ist, sonst `false`. Wenn keine Zahl eingegeben wurde, steht „Das war keine Zahl!“ in der Konsole, und es wird `false` zurückgegeben. Das Programm stürzt **nicht** ab.

### `loesung()`
- **Vorbedingung:** `richtig` liegt zwischen 1 und der Anzahl der Antworten.
- **Nachbedingung:** Gibt die richtige Antwort als Text zurück, zum Beispiel `2) extends`.

---

## Klasse `JaNeinFrage`

### `istRichtig(String antwort)`
- **Vorbedingung:** `antwort` ist der Text, den der Spieler eingetippt hat.
- **Nachbedingung:** Bei „ja“ oder „nein“ (Groß- und Kleinschreibung egal) wird zurückgegeben, ob die Antwort richtig ist. Bei jeder anderen Eingabe steht „Bitte nur ja oder nein eingeben!“ in der Konsole, und es wird `false` zurückgegeben.

### `loesung()`
- **Vorbedingung:** Die Frage wurde erstellt.
- **Nachbedingung:** Gibt `"ja"` oder `"nein"` zurück, je nachdem, was richtig ist.

---

## Klasse `ZahlenFrage`

### Konstruktor `ZahlenFrage(String text, int richtig)`
- **Vorbedingung:** `text` ist nicht leer.
- **Nachbedingung:** Eine Zahlen-Frage mit **2 Punkten** ist erstellt. Die richtige Zahl ist gespeichert.

### `istRichtig(String antwort)`
- **Vorbedingung:** `antwort` ist der Text, den der Spieler eingetippt hat.
- **Nachbedingung:** Gibt `true` zurück, wenn die eingetippte Zahl gleich `richtig` ist, sonst `false`. Bei Buchstaben steht „Das war keine Zahl!“ in der Konsole, und es wird `false` zurückgegeben.

---

## Klasse `Quiz` (Hauptprogramm)

### `erstelleFragen()`
- **Vorbedingung:** keine.
- **Nachbedingung:** Gibt ein Array mit genau 8 Fragen zurück. Kein Platz im Array ist leer (`null`). Die Fragen sind gemischt: Auswahl-, Ja/Nein- und Zahlen-Fragen.

### `zeigeErgebnis(int punkte, int maxPunkte)`
- **Vorbedingung:** `maxPunkte` ist größer als 0 (sonst würde durch 0 geteilt). `punkte` liegt zwischen 0 und `maxPunkte`.
- **Nachbedingung:** Punkte, Prozent und genau **eine** Bewertung stehen in der Konsole:
  - ab 90 %: „Sehr gut! Du bist ein Java-Profi!“
  - ab 70 %: „Gut gemacht!“
  - ab 50 %: „Bestanden, aber da geht noch mehr.“
  - unter 50 %: „Nicht bestanden.“

### `main(String[] args)`
- **Vorbedingung:** Das Programm wird gestartet, und über die Tastatur kann etwas eingegeben werden.
- **Nachbedingung:** Alle 8 Fragen wurden gestellt, die Punkte wurden gezählt, und das Ergebnis wurde angezeigt. Das Quiz wird so oft wiederholt, wie der Spieler „ja“ eingibt. Danach endet das Programm mit „Tschuess!“.
