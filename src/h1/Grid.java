package h1;

public class Grid {
private Cell[][] gridArray; 
	
	// Getter
	public Cell[][] getGridArray(){
		return this.gridArray;
	}
	// Setter 
	public void setGridArray(Cell[][] newGridArray) {
		this.gridArray = newGridArray;
	}
	
	public Grid(Cell[] cells, int gridRows, int gridCols) {
		gridArray = new Cell[gridRows][gridCols]; 

		
	    for(int i = 0; i < gridArray.length; i++) {
	        for(int j = 0;  j < gridArray[0].length; j++) {
	            gridArray[i][j] = new Cell(i,j); 
	            gridArray[i][j].setAlive(false); 
	        }
	    }

		
	    if (cells != null) {
	        for(int y = 0; y < cells.length; y++) {
	            int r = cells[y].getIndexRow();
	            int c = cells[y].getIndexCol();
	            
	            if (r >= 0 && r < gridRows && c >= 0 && c < gridCols) {
	                gridArray[r][c].setAlive(true);
	            }
	        }
	    }
	    
	   
	    for(int i = 0; i < gridArray.length; i++) {
	        for(int j = 0; j < gridArray[0].length; j++) {
	            gridArray[i][j].countLivingNeighbors(gridArray);
	        }
	    }
	}
	
	public void computeNextGen() {
		
		for(int i = 0; i< gridArray.length; i++) {
			for(int j = 0;  j < gridArray[i].length; j++) {
				gridArray[i][j].countLivingNeighbors(gridArray);
			}
		}
		
		
		for(int i = 0; i < gridArray.length; i++) {
			for(int j = 0;  j < gridArray[0].length; j++) {
				if(gridArray[i][j].getIsAliveNextGen()) {
					gridArray[i][j].setAlive(true); 
				} else {
					gridArray[i][j].setAlive(false);
				}
			}
		}
	}
	
	public void computeGeneration(int n) {
		for(int i = 1; i <= n; i++) {
			computeNextGen();
		}
	}
}
