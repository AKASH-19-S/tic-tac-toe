package project3;

import java.util.Scanner;

//public class pro3 {

	//import java.util.Scanner;

	public class Main {
	    public static void main(String[] args) {
	        // Initialize the 3x3 game board
	        char[][] board = new char[3][3];
	        for (int row = 0; row < board.length; row++) {
	            for (int col = 0; col < board[row].length; col++) {
	                board[row][col] = ' '; // Initialize all cells as empty spaces
	            }
	        }

	        char player = 'X';
	        boolean gameOver = false;
	        Scanner scanner = new Scanner(System.in);

	        // Main game loop
	        while (!gameOver) {
	            printBoard(board);

	            System.out.println("Player " + player + " enter your move (row and col from 0-2):");
	            int row = scanner.nextInt();
	            int col = scanner.nextInt();
	            
	            // Validate the move and update the board
	            if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ') {
	                board[row][col] = player;
	                
	                // Check for a win after the move
	                gameOver = hasWon(board, player);

	                if (gameOver) {
	                    System.out.println("Player " + player + " has won!");
	                } else {
	                    // Switch players using a ternary operator
	                    player = (player == 'X') ? 'O' : 'X';
	                }
	            } else {
	                System.out.println("Invalid move. Try again.");
	            }
	        }
	        
	        // Print the final board
	        printBoard(board);
	        scanner.close();
	    }

	    // Function to check if the current player has won
	    public static boolean hasWon(char[][] board, char player) {
	        // Check rows
	        for (int row = 0; row < board.length; row++) {
	            if (board[row][0] == player && board[row][1] == player && board[row][2] == player) {
	                return true;
	            }
	        }

	        // Check columns
	        for (int col = 0; col < board[0].length; col++) {
	            if (board[0][col] == player && board[1][col] == player && board[2][col] == player) {
	                return true;
	            }
	        }

	        // Check diagonal (top-left to bottom-right)
	        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
	            return true;
	        }

	        // Check anti-diagonal (top-right to bottom-left)
	        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
	            return true;
	        }

	        return false;
	    }

	    // Function to print the board to the console
	    public static void printBoard(char[][] board) {
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                System.out.print(board[i][j]);
	                if (j < 2) {
	                    System.out.print(" | ");
	                }
	            }
	            System.out.println();
	            if (i < 2) {
	                System.out.println("----------");
	            }
	        }
	    }
	}
//}

