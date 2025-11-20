import java.util.Random;
import java.util.Scanner;

public class NumberGrid {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int gridSize = 0;

        while (true) {
            System.out.print("Enter the grid size: ");
            String userInput = scanner.nextLine();

            try {
                gridSize = Integer.parseInt(userInput);
                if (gridSize > 0) break;
                System.out.println("Please enter a number greater than 0.");
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }

        int[][] numberGrid = new int[gridSize][gridSize];

        for (int row = 0; row < gridSize; row++) {
            for (int col = 0; col < gridSize; col++) {
                int evenNumber = 2 + random.nextInt(10) * 2;
                numberGrid[row][col] = evenNumber;
            }
        }

        System.out.println("\nStep 1:");
        displayGrid(numberGrid);

        int selectedNumber = 0;

        while (true) {
            System.out.print("\nChoose an even number between 2 and 20: ");
            String userChoice = scanner.nextLine();

            try {
                selectedNumber = Integer.parseInt(userChoice);
                if (selectedNumber >= 2 && selectedNumber <= 20 && selectedNumber % 2 == 0) break;
                System.out.println("Please enter a valid even number within range.");
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
            }
        }

        System.out.println("\nStep 2:");
        int occurrenceCount = displayHighlightedGrid(numberGrid, selectedNumber);

        System.out.println("\nThe number " + selectedNumber + " appeared " + occurrenceCount + " times.");
    }

    public static void displayGrid(int[][] grid) {
        for (int[] row : grid) {
            for (int num : row) {
                System.out.printf("%3d ", num);
            }
            System.out.println();
        }
    }

    public static int displayHighlightedGrid(int[][] grid, int highlight) {
        int count = 0;

        for (int[] row : grid) {
            for (int num : row) {
                if (num == highlight) {
                    System.out.printf("[%2d] ", num);
                    count++;
                } else {
                    System.out.printf("%3d  ", num);
                }
            }
            System.out.println();
        }

        return count;
    }
}
