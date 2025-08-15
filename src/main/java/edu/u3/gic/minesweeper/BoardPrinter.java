package edu.u3.gic.minesweeper;

public class BoardPrinter {
    public static void print(Board board) {
        Cell[][] grid = board.getGrid();
        int size = board.getSize();

        System.out.print("  ");
        for (int c = 1; c <= size; c++) {
            System.out.print(c + " ");
        }
        System.out.println();

        for (int r = 0; r < size; r++) {
            char rowLabel = (char) ('A' + r);
            System.out.print(rowLabel + " ");
            for (int c = 0; c < size; c++) {
                if (grid[r][c].isRevealed()) {
                    if (grid[r][c].hasMine()) {
                        System.out.print("* ");
                    } else {
                        System.out.print(grid[r][c].getAdjacentMines() + " ");
                    }
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println();
        }
    }
}

