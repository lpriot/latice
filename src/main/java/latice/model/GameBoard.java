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

    public GameBoard(int heightSize, int widthSize, Position[] matrice) {
        this.heightSize = heightSize;
        this.widthSize = widthSize;
        this.matrice = matrice;
    }

    public GameBoard(int heightSize, int widthSize) {
        this.heightSize = heightSize;
        this.widthSize = widthSize;
        this.matrice = generateBoard();
    }

    public int getHeight() {
        return heightSize;
    }

    public int getWidth() {
        return widthSize;
    }

    public boolean getSun(int x, int y) {
        for (Position position : matrice) {
            if (position.getX() == x &&
                position.getY() == y &&
                position.getType() == Type.SUN) {
                return true;
            }
        }
        return false;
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
    /********** 
     * For a litle implementation test
     * attention, it is important to uncomment everything so that the unit test works
     **********
 
    public void printBoard() {
        for (int i = 0; i < heightSize; i++) {
            for (int j = 0; j < widthSize; j++) {

                Position p = matrice[i * widthSize + j];
                String symbol;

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
            System.out.println();
        }
    }


    public static void main(String[] args) {
        GameBoard board = new GameBoard(9, 9);
        board.printBoard();
    } **/
}
