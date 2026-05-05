package latice.model;

public class GameBoard {
    private int heightSize;
    private int widthSize;
    private Position[] matrice;

    public GameBoard(int heightSize, int widthSize, Position[] matrice) {
        this.heightSize = heightSize;
        this.widthSize = widthSize;
        this.matrice = matrice;
    }

    public int getHeight() {
        return heightSize;
    }

    public int getWidth() {
        return widthSize;
    }

    public Boolean getSun(int x, int y) {
    	Boolean valid = false;
    	for (Position position : matrice) {
    		if((position.getX() == x)&&(position.getY()==y)&&(position.getType()==Type.SUN)) {
    				valid = true;
    		}
    	}
    	return valid;
    }
}