import java.util.Scanner;

public class UserInput {

    // Method to get slot input from user
    public static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);
        int slot;

        while (true) {
            System.out.print("Enter a slot number (1-9): ");
            
            // Check if input is an integer
            if (scanner.hasNextInt()) {
                slot = scanner.nextInt();
                
                // Validate range
                if (slot >= 1 && slot <= 9) {
                    return slot; // valid input
                } else {
                    System.out.println("Invalid input! Please enter a number between 1 and 9.");
                }
            } else {
                System.out.println("Invalid input! Please enter a valid integer.");
                scanner.next(); // clear invalid input
            }
        }
    }

    // Example main method (Game logic calls this)
    public static void main(String[] args) {
        int userSlot = getUserSlot();
        System.out.println("You selected slot: " + userSlot);

        // Control returns to game logic here
    }
}