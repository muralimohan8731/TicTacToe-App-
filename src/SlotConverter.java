import java.util.Scanner;

public class SlotConverter {

    // Method to convert slot number to row and column
    public static int[] convertToRowCol(int slot) {
        int row = (slot - 1) / 3;   // integer division
        int col = (slot - 1) % 3;   // modulo
        return new int[]{row, col};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a slot number (1-9): ");
        int slot = scanner.nextInt();

        int[] result = convertToRowCol(slot);

        System.out.println("Row index: " + result[0]);
        System.out.println("Column index: " + result[1]);
    }
}