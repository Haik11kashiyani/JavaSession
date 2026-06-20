package com.tss.tictactoe;

import java.util.Scanner;

public class TicTacToeGame {
    public static void main(String[] args) {
        PlayGround playGround = new PlayGround(3, 3);
        Player playerX = new Player("Player X", Symbol.X);
        Player playerO = new Player("Player O", Symbol.O);
        Player currentPlayer = playerX;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Tic Tac Toe game started.");
        playGround.printBoard();

        while (true) {
            System.out.printf("%s, enter row and column (0..2) separated by space: ", currentPlayer.getName());
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            if (!playGround.placeSymbol(row, col, currentPlayer.getSymbol())) {
                System.out.println("Invalid move. Cell already taken or out of range. Try again.");
                continue;
            }

            playGround.printBoard();

            if (playGround.hasWinner(currentPlayer.getSymbol())) {
                System.out.println(currentPlayer.getName() + " wins!");
                break;
            }

            if (playGround.isFull()) {
                System.out.println("The game is a draw.");
                break;
            }

            currentPlayer = currentPlayer == playerX ? playerO : playerX;
        }


    }
}
