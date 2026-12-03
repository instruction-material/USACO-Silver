import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Scanner;

class Main {
    private static int read(Scanner input, int lower, int upper, String label) {
        int value = input.nextInt();
        if (value < lower || value > upper) {
            throw new IllegalArgumentException("Invalid " + label);
        }
        return value;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(new BufferedInputStream(
                Files.newInputStream(Path.of("castle.in"))))) {
            int columns = read(input, 1, 50, "column count");
            int rows = read(input, 1, 50, "row count");
            int[][] walls = new int[rows][columns];
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    walls[row][column] = read(input, 0, 15, "wall mask");
                }
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            validate(walls);
            String answer = summarize(walls);
            Files.writeString(Path.of("castle.out"), answer);
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    private static void validate(int[][] walls) {
        int rows = walls.length;
        int columns = walls[0].length;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                int mask = walls[row][column];
                boolean validEdges = (column > 0 || (mask & 1) != 0)
                        && (row > 0 || (mask & 2) != 0)
                        && (column + 1 < columns || (mask & 4) != 0)
                        && (row + 1 < rows || (mask & 8) != 0);
                boolean matchesLeft = column == 0
                        || ((mask & 1) != 0) == ((walls[row][column - 1] & 4) != 0);
                boolean matchesAbove = row == 0
                        || ((mask & 2) != 0) == ((walls[row - 1][column] & 8) != 0);
                if (!validEdges || !matchesLeft || !matchesAbove) {
                    throw new IllegalArgumentException("Inconsistent walls at row " + (row + 1)
                            + ", column " + (column + 1));
                }
            }
        }
    }

    static String summarize(int[][] walls) {
        // TASK 1: Label every room by flood-filling through open sides.
        // TASK 2: Count each room's area and find the largest.
        // TASK 3: Visit candidate walls in the required tie order.
        // TASK 4: Merge distinct room labels and format all four output lines.
        throw new UnsupportedOperationException("TASK: summarize");
    }
}
