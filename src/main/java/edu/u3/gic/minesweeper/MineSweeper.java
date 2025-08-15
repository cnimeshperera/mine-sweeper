package edu.u3.gic.minesweeper;

import java.util.Scanner;

public class MineSweeper {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Welcome to Minesweeper!");
            int size = requestNumberInput("Enter the size of the grid: ", scanner);

            int maxMines = (int) (size * size * 0.35);
            int mines = requestNumberInput("Enter the number of mines (max " + maxMines + "): ", scanner);

            Board board = new Board(size, mines);
            GameStatus status = GameStatus.IN_PROGRESS;

            while (status == GameStatus.IN_PROGRESS) {
                BoardPrinter.print(board);
                status = selectSquare(scanner, board);

                if (status == GameStatus.LOST) {
                    System.out.println("Oh no, you detonated a mine! Game over.");
                } else if (status == GameStatus.WON) {
                    BoardPrinter.print(board);
                    System.out.println("Congratulations, you have won the game!");
                }
            }
            System.out.print("Press any key to play again...");
            scanner.nextLine();
        }
    }

    private static int requestNumberInput(String text, Scanner scanner) {
        System.out.print(text);
        int size = 0;
        try {
            size = Integer.parseInt(scanner.nextLine());
            if (size < 0) {
                System.out.println("Invalid Input! Please enter number");
                size = requestNumberInput(text, scanner);
            }
        } catch (IllegalArgumentException  e) {
            System.out.println("Invalid Input! Please enter number");
            size = requestNumberInput(text, scanner);
        }
        return size;
    }

    private static GameStatus selectSquare(Scanner scanner, Board board) {
        GameStatus status = null;
        try {
            System.out.print("Select a square (e.g., A1): ");
            String input = scanner.nextLine();
            int[] coords = InputParser.parse(input);
            status = board.revealCell(coords[0], coords[1]);
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException | StringIndexOutOfBoundsException e) {
            System.out.println("Invalid input for square!");
            status = selectSquare(scanner, board);
        }
        return status;
    }
}
