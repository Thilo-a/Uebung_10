package h2;

public class Spielstein {
	private int currentRow;
    private int currentCol;
    private Spielbrett brett;

    public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
        this.brett = brett;
        this.currentRow = indexRow;
        this.currentCol = indexCol;
    }

    // Getter und Setter 
    public int getCurrentRow() {
        return currentRow;
    }

    public void setCurrentRow(int currentRow) {
        this.currentRow = currentRow;
    }

    public int getCurrentCol() {
        return currentCol;
    }

    public void setCurrentCol(int currentCol) {
        this.currentCol = currentCol;
    }

    public Spielbrett getBrett() {
        return brett;
    }

    public void setBrett(Spielbrett brett) {
        this.brett = brett;
    }

    // Prüft, ob der nächste Schritt das Brett verlassen würde.
    private boolean movesOut() {
        
        Feld currentFeld = brett.getBrett()[currentRow][currentCol];
        char dir = currentFeld.getDirection();
        int maxIndex = brett.getDim() - 1;

        // Prüfen, ob die Richtung über die Grenzen führt
        if (dir == 'U' && currentRow == 0) return true;
        if (dir == 'D' && currentRow == maxIndex) return true;
        if (dir == 'L' && currentCol == 0) return true;
        if (dir == 'R' && currentCol == maxIndex) return true;

        return false;
    }

    public void go(int n) {
        // Bei n=0 passiert nichts  
        for (int i = 0; i < n; i++) {
            
         
            Feld currentFeld = brett.getBrett()[currentRow][currentCol];

            // Regel: Ist das Feld "böse", verbleibt der Stein auf der Position 
            if (currentFeld.isBoese()) {
                continue; // Nächste Iteration, Position bleibt gleich
            }

            // Regel: Würde der Stein das Brett verlassen, verbleibt er auf der Position 
            if (movesOut()) {
                continue; // Nächste Iteration, Position bleibt gleich
            }

            // Wenn wir hier sind, ist der Zug gültig. 
            char dir = currentFeld.getDirection();
            switch (dir) {
                case 'U':
                    currentRow--;
                    break;
                case 'D':
                    currentRow++;
                    break;
                case 'L':
                    currentCol--;
                    break;
                case 'R':
                    currentCol++;
                    break;
            }
        }
    }
}
