package edu.u3.gic.minesweeper;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BoardTest {

    @Test
    public void testBoardInitialization() {
        Board board = new Board(4, 2);
        Assertions.assertEquals(4, board.getSize());
    }

    @Test
    public void testRevealCellWithoutMine() {
        Board board = new Board(3, 0); // no mines
        GameStatus status = board.revealCell(0, 0);
        Assertions.assertEquals(GameStatus.WON, status); // all cells auto revealed
    }

    @Test
    public void testRevealCellWithMine() {
        Board board = new Board(2, 1);
        int row = -1, col = -1;
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                if (board.getGrid()[r][c].hasMine()) {
                    row = r;
                    col = c;
                }
            }
        }
        GameStatus status = board.revealCell(row, col);
        Assertions.assertEquals(GameStatus.LOST, status);
    }
}
