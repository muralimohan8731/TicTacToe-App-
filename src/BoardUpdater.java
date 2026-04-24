public class BoardUpdater {

    // Method to place a symbol on the board
    public static void updateBoard(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // Method to print the board
    public static void printBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) System.out.println("---------");
        }
    }

    public static void main(String[] args) {

        // Initial empty board
        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };

        System.out.println("Before move:");
        printBoard(board);

        // Example move
        int row = 1;
        int col = 1;
        char symbol = 'X';

        updateBoard(board, row, col, symbol);

        System.out.println("\nAfter move:");
        printBoard(board);
    }
}