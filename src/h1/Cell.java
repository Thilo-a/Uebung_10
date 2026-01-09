package h1;

public class Cell {
	private int indexRow; 
	private int indexCol;
	private boolean alive; 
	private int numLivingNeighbors;
	private boolean isAliveNextGen; 
	
	
	//Setter
	public void setIndexRow(int newIndexRow) {
		this.indexRow = newIndexRow; 
	}
	public void setIndexCol(int newIndexCol) {
		this.indexCol = newIndexCol; 
	}
	public void setAlive(boolean istAlive) {
		this.alive = istAlive; 
	}
	public void setNumLivingNeighbors(int newNumLivingNeighbors) {
		this.numLivingNeighbors = newNumLivingNeighbors; 
	}
	public void setIsAliveNextGen(boolean newIsAliveNextGen) {
		this.isAliveNextGen = newIsAliveNextGen; 
	}
	
	
	//Getter
	public int getIndexRow() {
		return this.indexRow;
	}
	public int getIndexCol() {
		return this.indexCol;
	}
	public boolean getAlive() {
		return this.alive; 
	}
	public int getNumLivingNeighbors() {
		return this.numLivingNeighbors;
	}
	public boolean getIsAliveNextGen() {
		return this.isAliveNextGen; 
	}
	
	//Beide Konstruktor
	public Cell(int indexRow, int indexCol, boolean alive){
		this.indexRow = indexRow;
		this.indexCol = indexCol;
		this.alive = alive;
	}
	
	public Cell(int indexRow, int indexCol){
		this.indexRow = indexRow;
		this.indexCol = indexCol;
	}
	
	
	public void countLivingNeighbors(Cell[][] gridArray) {
		this.numLivingNeighbors = 0;
		
			for(int i = this.indexRow - 1; i <= this.indexRow + 1; i++) {
				for(int j = this.indexCol - 1;  j <= this.indexCol +1; j++) {
					if(i >= 0 && i < gridArray.length && j >= 0 && j < gridArray[i].length) {
						if(!(i == this.indexRow && j == this.indexCol)) {
							if(gridArray[i][j].getAlive()) {
								this.numLivingNeighbors++;
							}
						}
					}
					
				}
					
			} 
			
			decideNextStatus();
		}
	
	private void decideNextStatus() {
		if (this.numLivingNeighbors == 3) {
	        this.isAliveNextGen = true;
	    } else if (this.numLivingNeighbors == 2) {
	        this.isAliveNextGen = this.alive; 
	    } else {
	        this.isAliveNextGen = false; 
	    }
		
	}
	
}
