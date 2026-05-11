package latice.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import latice.model.*;

public class GameBoardTest {

    @Test
    void testBoardDimensions() {
        GameBoard board = new GameBoard(9, 9);

        assertEquals(9, board.getHeight());
        assertEquals(9, board.getWidth());
        assertEquals(81, board.matrice.length);
    }

    @Test
    void testMoonAtCenter() {
        GameBoard board = new GameBoard(9, 9);

        Position center = board.matrice[4 * 9 + 4];

        assertEquals(Type.MOON, center.getType());
    }

    @Test
    void testForbiddenLinesHaveNoSun() {
        GameBoard board = new GameBoard(9, 9);

        // interdict line
        assertFalse(board.getSun(3, 3));
        assertFalse(board.getSun(5, 5));
    }

    @Test
    void testSunOnMainDiagonal() {
        GameBoard board = new GameBoard(9, 9);

        assertTrue(board.getSun(0, 0));
        assertTrue(board.getSun(1, 1));
        assertTrue(board.getSun(2, 2));

        assertFalse(board.getSun(3, 3));
        assertFalse(board.getSun(5, 5));

    }

    @Test
    void testSunOnSecondaryDiagonal() {
        GameBoard board = new GameBoard(9, 9);

        assertTrue(board.getSun(0, 8));
        assertTrue(board.getSun(1, 7));
        assertTrue(board.getSun(2, 6));

        assertFalse(board.getSun(3, 5));
        assertFalse(board.getSun(5, 3));
    }

    @Test
    void testModulo4SunPositions() {
        GameBoard board = new GameBoard(9, 9);

        assertTrue(board.getSun(0, 0));
        assertTrue(board.getSun(0, 4));
        assertTrue(board.getSun(4, 0));
        assertTrue(board.getSun(8, 8));
    }

    @Test
    void testAllPositionsHaveValidType() {
        GameBoard board = new GameBoard(9, 9);

        for (Position p : board.matrice) {
            assertNotNull(p.getType());
            assertTrue(
                p.getType() == Type.SUN ||
                p.getType() == Type.MOON ||
                p.getType() == Type.SEA
            );
        }
    }

    @Test
    void testPrintBoardDoesNotCrash() {
        GameBoard board = new GameBoard(9, 9);

        assertDoesNotThrow(board::printBoard);
    }

    @Test
    void testSunCountRoughlyCorrect() {
        GameBoard board = new GameBoard(9, 9);

        long sunCount = 
            java.util.Arrays.stream(board.matrice)
                .filter(p -> p.getType() == Type.SUN)
                .count();

        assertTrue(sunCount > 10);
        assertTrue(sunCount < 40);
    }
}
