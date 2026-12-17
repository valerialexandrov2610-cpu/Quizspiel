import java.util.Scanner; // Scanner wird gebraucht, um Eingaben von der Tastatur zu lesen

// ============================================================
// Oberklasse fuer alle Fragen
// Speichert den Fragetext und die Punkte. Die Methoden zeigen(),
// istRichtig() und loesung() werden in den Unterklassen
// ueberschrieben (jede Fragen-Art hat ihre eigene Version).
// ============================================================
class Frage{
	private String text;   // der Fragetext
	private int punkte;    // wie viele Punkte die Frage bringt

	// Konstruktor: erstellt eine neue Frage mit Text und Punkten
	// Vorbedingung: text ist nicht leer, punkte ist groesser als 0
	// Nachbedingung: die Frage speichert text und punkte
	public Frage( String text, int punkte) {
		this.text = text;       // this.text = Variable der Klasse, text = uebergebener Wert
		this.punkte = punkte;
	}

	// get-Methode: gibt den Fragetext zurueck
	public String getText () {
		return text;
	}

	// get-Methode: gibt die Punkte der Frage zurueck
	public int getPunkte () {
		return punkte;
	}

	// zeigt die Frage an (wird in den Unterklassen ueberschrieben)
	public void zeigen () {
		System.out.println (text);
	}

	// prueft die Antwort (wird in den Unterklassen ueberschrieben)
	public boolean istRichtig (String antwort) {
		return false;
	}

	// gibt die richtige Loesung als Text zurueck (wird ueberschrieben)
	public String loesung () {
		return "";
	}
}

// ============================================================
// Frage mit 3 Antwortmoeglichkeiten
// Der Spieler tippt 1, 2 oder 3. Bringt 1 Punkt.
// ============================================================
class AuswahlFrage extends Frage {      // extends: AuswahlFrage erbt alles von Frage
	private String [] anworten;        // Array mit den Antwortmoeglichkeiten
	private int richtig;               // Nummer der richtigen Antwort (1, 2 oder 3)

	// Vorbedingung: richtig liegt zwischen 1 und anworten.length
	// Nachbedingung: eine Auswahl-Frage mit 1 Punkt ist erstellt
	public AuswahlFrage (String text, String[] anworten, int richtig) {
		super (text, 1);               // Konstruktor der Oberklasse: Text und 1 Punkt
		this.anworten = anworten;
		this.richtig = richtig;
	}

	// zeigt die Frage und alle Antworten mit Nummern an
	public void zeigen () {
		System.out.println (getText () );
		// Schleife ueber alle Antworten; i + 1, damit die Nummern bei 1 anfangen
		for (int i=0; i < anworten.length; i++) {
			System.out.println ( "  " + (i + 1) + " ) " + anworten[i]);
		}
		System.out.print( "Deine Antwort (1-" + anworten.length + "): ");
	}

	// prueft, ob die eingetippte Nummer richtig ist
	// Vorbedingung: antwort ist die Eingabe des Spielers (darf auch falsch sein)
	// Nachbedingung: true bei richtiger Zahl, sonst false; kein Absturz bei Buchstaben
	public boolean istRichtig (String antwort) {
		try {
			// Text in Zahl umwandeln; trim() entfernt Leerzeichen
			int zahl = Integer.parseInt(antwort.trim ());
			return zahl == richtig;
		} catch (NumberFormatException e) {
			// Fehler abfangen, wenn keine Zahl eingegeben wurde
			System.out.println ( "Das war keine Zahl! ");
			return false;
		}
	}

	// gibt die richtige Antwort zurueck, z. B. "2) extends"
	// richtig - 1, weil ein Array bei 0 anfaengt zu zaehlen
	public String loesung () {
		return richtig + ") " + anworten [richtig - 1];
	}
}

// ============================================================
// Ja/Nein-Frage
// Der Spieler tippt "ja" oder "nein". Bringt 1 Punkt.
// ============================================================
class JaNeinFrage extends Frage {
	private boolean richtig;           // true = richtige Antwort ist "ja", false = "nein"

	public JaNeinFrage (String text, boolean richtig) {
		super (text, 1) ;
		this.richtig = richtig;
	}

	// zeigt die Frage an
	public void zeigen () {
		System.out.println (getText ());
		System.out.print( "Deine Antwort (ja/nein): ");
	}

	// prueft die Antwort "ja" oder "nein"
	// Nachbedingung: true, wenn die Antwort stimmt; bei anderer Eingabe Hinweis und false
	public boolean istRichtig (String antwort) {
		// equalsIgnoreCase: Gross- und Kleinschreibung ist egal (ja, JA, Ja)
		if (antwort.trim ().equalsIgnoreCase ( "ja")) {
			return richtig == true;
		}else if (antwort.trim ().equalsIgnoreCase ("nein")) {
			return richtig == false;
		} else {
			// weder ja noch nein eingegeben
			System.out.println ("Bitte nur ja oder nein eingeben!");
			return false;
		}
	}

	// gibt "ja" oder "nein" als richtige Loesung zurueck
	public String loesung () {
		if (richtig) {
			return "ja";
		} else {
			return "nein";
		}
	}
}

// ============================================================
// Frage, bei der man eine Zahl eingeben muss (2 Punkte)
// ============================================================
class ZahlenFrage extends Frage {

	private int richtig;               // die richtige Zahl

	public ZahlenFrage (String text, int richtig) {
		super (text, 2);               // diese Frage bringt 2 Punkte
		this.richtig = richtig;
	}

	// zeigt die Frage an
	public void zeigen () {
		System.out.println(getText ());
		System.out.print( "Deine Antwort (Zahl): ");
	}

	// prueft, ob die eingetippte Zahl richtig ist
	// Nachbedingung: true bei richtiger Zahl, sonst false; kein Absturz bei Buchstaben
	public boolean istRichtig (String antwort) {
		try {
			int zahl = Integer.parseInt (antwort.trim  ());
			return zahl == richtig;
		} catch (NumberFormatException e) {
			System.out.println ("Das war keine Zahl!");
			return false;
		}
	}

	// "" + richtig macht aus der Zahl einen Text
	public String loesung () {
		return "" + richtig;
	}
}

// ============================================================
// Hauptprogramm: stellt die Fragen, zaehlt die Punkte und
// zeigt am Ende das Ergebnis an.
// ============================================================
public class Quiz {

	// Hier startet das Programm
	// Nachbedingung: alle Fragen wurden gestellt und das Ergebnis angezeigt;
	// das Quiz wird wiederholt, solange der Spieler "ja" eingibt
	public static void main (String [] args) {
		Scanner keyboard = new Scanner (System.in);   // liest Eingaben von der Tastatur
		String nochmal;                               // Antwort auf "Nochmal spielen?"

		// Ueberschrift anzeigen
		System.out.println( "=====");
		System.out.println( " Informatik-Quiz: Java- Grundlagen");
		System.out.println("=====");

		// do-while-Schleife: das Quiz laeuft mindestens einmal
		do {
			Frage[] fragen = erstelleFragen ();   // alle 8 Fragen holen
			int punkte = 0;                       // erreichte Punkte
			int maxPunkte = 0;                    // moegliche Punkte

			// for-Schleife: alle Fragen nacheinander stellen
			for (int i= 0; i < fragen.length; i++) {
				System.out.println ();
				System.out.print(" Frage " + (i + 1) + " von " + fragen.length + " : ");
				fragen [i].zeigen ();             // Polymorphismus: Java waehlt die passende zeigen()-Methode
				String antwort = keyboard.nextLine ();   // Antwort des Spielers einlesen

				maxPunkte = maxPunkte + fragen[i].getPunkte ();
				// Antwort pruefen (auch hier wird die passende istRichtig()-Methode benutzt)
				if (fragen [i].istRichtig (antwort)) {
					punkte = punkte + fragen [i].getPunkte ();   // Punkte dazuzaehlen
					System.out.println("RICHTIG! +" + fragen [i].getPunkte () + "Punkt (e) ");
				} else {
					System.out.println ("FALSCH! Richtig waere: " + fragen [i].loesung());
				}
			}

			zeigeErgebnis (punkte, maxPunkte);    // Ergebnis und Bewertung anzeigen

			System.out.println();
			System.out.print( "Nochmal spielen? (ja/nein):");
			nochmal = keyboard.nextLine ();
		} while (nochmal.trim (). equalsIgnoreCase ("ja"));   // wiederholen, solange "ja" eingegeben wird

		System.out.println("Tschuess!");
	}

	// Alle Fragen in ein Array legen
	// Nachbedingung: das Array enthaelt genau 8 Fragen, kein Platz ist leer
	public static Frage [] erstelleFragen () {
		Frage [] f = new Frage [8];               // Array mit Platz fuer 8 Fragen

		// Antwortmoeglichkeiten fuer die Auswahl-Fragen
		String[] antworten1 = { "implements" , "extends", "import"};
		String[] antworten2 = { "start", "run", "main"};
		String[] antworten3 = { "try-catch", "if-else", "switch"};

		// verschiedene Fragen-Arten in einem Array vom Typ Frage (Vererbung)
		// die letzte Zahl ist jeweils die richtige Antwort
		f [0] = new AuswahlFrage ("Mit welchem Schluesselwort erbt eine Klasse von einer anderen?", antworten1, 2);
		f[1] = new JaNeinFrage ("Hat ein Konstruktor einen Rueckgabetyp wie void" , false);
		f[2] = new ZahlenFrage ("Ein Array hat 6 Elemente. Was ist der hoechste Index?", 5);
		f[3] = new AuswahlFrage("Welche Methode muss jedes ausfuehrbare Java-Programm haben?", antworten2, 3 );
		f[4] = new JaNeinFrage ("Unterstuetzt Java Mehrfachvererbung von Klassen?", false);
		f[5] = new ZahlenFrage ("Was ergibt 17 % 5 in Java?",2);
		f[6] = new AuswahlFrage( " Womit faengt man in Java eine Ausnahme ab?", antworten3, 1);
		f[7]= new JaNeinFrage ( "Ist Object die Oberklasse aller Klassen in Java?", true);

		return f;


	}

	// Ergebnis mit Bewertung ausgeben
	// Vorbedingung: maxPunkte ist groesser als 0 (sonst Teilung durch 0)
	// Nachbedingung: Punkte, Prozent und genau eine Bewertung werden angezeigt
	public static void zeigeErgebnis (int punkte, int maxPunkte) {
		int prozent = punkte * 100 / maxPunkte;   // Punkte in Prozent umrechnen

		System .out.println ();
		System.out.println("=====");
		System.out.println ("Ergebnis: " + punkte + " von " + maxPunkte + " Punkte ( " + prozent + "%) ");

		// Bewertung je nach Prozent
		if (prozent >= 90) {
			System.out.println ( "Sehr gut! Du bist ein Java-Profi!");
		} else if (prozent >= 70) {
			System.out.println( "Gut gemacht!");
		} else if (prozent >= 50) {
			System.out.println("Bestanden,aber da geht noch mehr.");
		}else {
			System.out.println("Nicht bestanden. Schau dir die Folien nochmal an!");
		}
		System.out.println("=====");

	}
}
