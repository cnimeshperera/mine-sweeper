package edu.u3.gic.minesweeper;


public class InputParser {
    public static int[] parse(String input) {
        input = input.trim().toUpperCase();
        char rowChar = input.charAt(0);
        int col = Integer.parseInt(input.substring(1)) - 1;
        int row = rowChar - 'A';
        return new int[]{row, col};
    }
}

