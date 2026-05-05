package latice.model;

public class GameBoard {
    private int heightSize;
    private int widthSize;
    private Position[][] matrice;

    public GameBoard(int heightSize, int widthSize, Position[][] matrice) {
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

    public Position getSur(int x, int y) {
        if (x >= 0 && x < matrice.length && y >= 0 && y < matrice[0].length) {
            return matrice[x][y];
        }
        return null; 
    }
}