package edu.u3.gic.minesweeper;


import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Board {
    private final int size;
    private final Cell[][] grid;
    private final int totalMines;
    private int revealedCells;

    private static final int[][] DIRECTIONS = {
            {-1, -1}, {-1, 0}, {-1, 1},
            { 0, -1},          { 0, 1},
            { 1, -1}, { 1, 0}, { 1, 1}
    };

    public Board(int size, int mines) {
        this.size = size;
        this.totalMines = mines;
        this.grid = new Cell[size][size];
        initBoard();
        placeMines();
        calculateAdjacents();
    }

    private void initBoard() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                grid[r][c] = new Cell();
            }
        }
    }

    private void placeMines() {
        List<int[]> positions = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                positions.add(new int[]{r, c});
            }
        }
        Collections.shuffle(positions);
        positions.stream()
                .limit(totalMines)
                .forEach(pos -> grid[pos[0]][pos[1]].setMine(true));
    }

    private void calculateAdjacents() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (!grid[r][c].hasMine()) {
                    grid[r][c].setAdjacentMines(countAdjacentMines(r, c));
                }
            }
        }
    }

    private int countAdjacentMines(int row, int col) {
        int count = 0;
        for (int[] d : DIRECTIONS) {
            int nr = row + d[0], nc = col + d[1];
            if (isInside(nr, nc) && grid[nr][nc].hasMine()) {
                count++;
            }
        }
        return count;
    }

    private boolean isInside(int r, int c) {
        return r >= 0 && r < size && c >= 0 && c < size;
    }

    public GameStatus revealCell(int row, int col) {
        if (grid[row][col].isRevealed()) return GameStatus.IN_PROGRESS;

        grid[row][col].reveal();
        revealedCells++;

        if (grid[row][col].hasMine()) return GameStatus.LOST;
        System.out.println(String.format("This square contains %d adjacent mines.", grid[row][col].getAdjacentMines()));
        if (grid[row][col].getAdjacentMines() == 0) {
            revealAdjacentZeros(row, col);
        }

        if (revealedCells == size * size - totalMines) return GameStatus.WON;

        return GameStatus.IN_PROGRESS;
    }

    private void revealAdjacentZeros(int row, int col) {
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{row, col});

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int[] d : DIRECTIONS) {
                int nr = cell[0] + d[0], nc = cell[1] + d[1];
                if (isInside(nr, nc) && !grid[nr][nc].isRevealed() && !grid[nr][nc].hasMine()) {
                    grid[nr][nc].reveal();
                    revealedCells++;
                    if (grid[nr][nc].getAdjacentMines() == 0) {
                        queue.add(new int[]{nr, nc});
                    }
                }
            }
        }
    }

    public Cell[][] getGrid() { return grid; }
    public int getSize() { return size; }
}

