package h2;

public class H2_main {

	public static void main(String[] args) {
		
        int dim = 5;
        Spielbrett sb = new Spielbrett(dim);
        Feld[][] felder = sb.getBrett();

        // Richtungen aus Beispiel 1 [
        String[] config = {
            "URLLD",
            "LRLLD",
            "ULLLR",
            "DRULL",
            "URLDD"
        };

        // Brett befüllen (alle boese = false laut Beispiel 
        for (int r = 0; r < dim; r++) {
            for (int c = 0; c < dim; c++) {
                char richtung = config[r].charAt(c);
                felder[r][c] = new Feld(false, richtung);
            }
        }

        // Spielstein startet auf (3, 2) [cite: 245]
        Spielstein stein = new Spielstein(sb, 3, 2);

        System.out.println("Startposition: (" + stein.getCurrentRow() + ", " + stein.getCurrentCol() + ")");
        
        // Führe 6 Schritte aus (go(6)) [cite: 246]
        // Erwarteter Ablauf laut PDF:
        // Start: (3,2) -> 'U'
        // 1. (2,2) -> 'L'
        // 2. (2,1) -> 'L'
        // 3. (2,0) -> 'U'
        // 4. (1,0) -> 'L'
        // 5. (1,0) -> 'L' (movesOut greift, da links Rand ist -> bleibt stehen)
        // 6. (1,0) -> bleibt stehen
        
        stein.go(6);

        System.out.println("Endposition nach 6 Schritten: (" + stein.getCurrentRow() + ", " + stein.getCurrentCol() + ")");
        
        // Böses Feld
        felder[1][0].setBoese(true); 
       
        felder[1][0].setDirection('R');
        
        stein.go(1);
        System.out.println( " "+ stein.getCurrentRow() + ", " + stein.getCurrentCol());
    }
	}


