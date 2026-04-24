public class MoveValidator {

    // Method to validate the move
    public static boolean isValidMove(char[][] board, int row, int col) {

        // Check bounds (0–2)
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Check if cell is empty
        if (board[row][col] != ' ') {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        // Sample 3x3 board
        char[][] board = {
            {'X', 'O', ' '},
            {' ', 'X', ' '},
            {'O', ' ', ' '}
        };

        // Test cases
        int row = 1;
        int col = 0;

        if (isValidMove(board, row, col)) {
            System.out.println("Move is valid.");
        } else {
            System.out.println("Move is invalid.");
        }
    }
}