import java.util.Random;

class GameSystem {

    private String currentPlayer;
    private char player1Symbol;
    private char player2Symbol;

    public void startGame() {
        System.out.println("Game started!");

        // Random number generation (0 or 1)
        Random random = new Random();
        int tossResult = random.nextInt(2); // 0 or 1

        // Conditional logic based on toss
        if (tossResult == 0) {
            currentPlayer = "Player 1";
            player1Symbol = 'X';
            player2Symbol = 'O';
        } else {
            currentPlayer = "Player 2";
            player2Symbol = 'X';
            player1Symbol = 'O';
        }

        // Store and display game state
        displayGameState();
    }

    private void displayGameState() {
        System.out.println("Toss completed!");
        System.out.println("Starting Player: " + currentPlayer);
        System.out.println("Player 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);
    }

    // Getters (useful for later gameplay)
    public String getCurrentPlayer() {
        return currentPlayer;
    }

    public char getPlayer1Symbol() {
        return player1Symbol;
    }

    public char getPlayer2Symbol() {
        return player2Symbol;
    }

    public static void main(String[] args) {
        GameSystem game = new GameSystem();
        game.startGame();
    }
}