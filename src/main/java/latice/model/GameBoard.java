package latice.model;

import java.util.ArrayList;
import java.util.List;

public class GameBoard {

    private int heightSize;
    private int widthSize;
    public Position[] matrice;

    private static final int[] FORBIDDEN = {3, 5};

    // Couleurs ANSI
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE   = "\u001B[34m";
    private static final String PURPLE = "\u001B[35m";
    private static final String RESET  = "\u001B[0m";

    public GameBoard(int heightSize, int widthSize) {
        this.heightSize = heightSize;
        this.widthSize = widthSize;
        this.matrice = generateBoard();
    }
    

   /* public int getHeight() {
        return heightSize;
    }

    public int getWidth() {
        return widthSize;
    }*/
    
    public Position getPosition(int x, int y) {
        return matrice[x * widthSize + y];
    }

    private boolean isForbidden(int i) {
        for (int f : FORBIDDEN) {
            if (i == f) return true;
        }
        return false;
    }

    private Position[] generateBoard() {
        List<Position> list = new ArrayList<>();

        for (int i = 0; i < heightSize; i++) {
            int diag = -1;

            for (int j = 0; j < widthSize; j++) {

                Type type = Type.SEA;

                // lune center
                if (i == 4 && j == 4) {
                    type = Type.MOON;

                } else if (i == j && !isForbidden(i)) {
                    diag = j;
                    type = Type.SUN;

                } else if (j == (widthSize - 1 - i) && !isForbidden(i)) {
                    type = Type.SUN;

                } else if (j == (widthSize - 1 - diag) && !isForbidden(i) && diag != -1) {
                    type = Type.SUN;

                } else if (i % 4 == 0 && j % 4 == 0) {
                    type = Type.SUN;
                }

                list.add(new Position(i, j, type, null));
            }
        }

        return list.toArray(new Position[0]);
    }
 
    public void printBoard() {
        for (int i = 0; i < heightSize; i++) {
            for (int j = 0; j < widthSize; j++) {

                Position p = matrice[i * widthSize + j];
                String symbol;

                if (p.haveTile()) {
                	System.out.print(p.getTile().toString());
                }
                else {
                	switch (p.getType()) {
                		case SUN:
                			symbol = YELLOW + " S " + RESET;
                			break;
                		case MOON:
                			symbol = PURPLE + " M " + RESET;
                			break;
                		default:
                			symbol = BLUE + " ~ " + RESET;
                	}
                    System.out.print(symbol);
                }
            }
            System.out.println();
        }
    }
    
    public void setPositionnedTile(int x,int y,Tiles tile) {
    	Position p = matrice [x * widthSize + y];
    	
    	p.setTile(tile);
    }
    public boolean isBoardEmpty() {
    	for (Position p : matrice) {
    		if (p.haveTile())
    			return false;
    	}
    	return true;
    }
		public boolean canPlaceTile(int x, int y, Tiles tiles) {
			Position p = getPosition(x,y);
			
			if (p.haveTile()) {
				System.out.println("Case already occupied!");
				return false;
			}
			
			boolean match = false;
			
			//up 
			if (y > 0) {
				Position up = getPosition(x,y -1);
				if (up.haveTile() && (up.getTile().getColors().name().equals(tiles.getColors().name()) || up.getTile().getShapes().name().equals(tiles.getShapes().name())))
					match = true; 
			}
			//down
			if (y < heightSize -1 ) {
				Position down = getPosition(x,y +1);
				if (down.haveTile() && (down.getTile().getColors().name().equals(tiles.getColors().name()) || down.getTile().getShapes().name().equals(tiles.getShapes().name())))
					match = true; 
			}
			//left
			if (x > 0 ) {
				Position left = getPosition(x -1,y);
				if (left.haveTile() && (left.getTile().getColors().name().equals(tiles.getColors().name()) || left.getTile().getShapes().name().equals(tiles.getShapes().name())))
					match = true; 
			}
			//right
			if (x < widthSize -1 ) {
				Position right = getPosition(x +1 ,y);
				if (right.haveTile() && (right.getTile().getColors().name().equals(tiles.getColors().name()) || right.getTile().getShapes().name().equals(tiles.getShapes().name())))
					match = true; 
			}
			
			return match;
		}
		
		
		public boolean isValidPlacement(int x, int y, Tiles tile) {
			Position pos = getPosition(x, y);
			
			if (pos.haveTile())
				return false;
			if (isBoardEmpty()) {
				return pos.getType() == Type.MOON;
			}
			
			return canPlaceTile(x,y, tile);
		}
}