import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Scanner;

class Main {
    private static int[][] readGroup(Scanner input, int cows, int columns) {
        int[][] group = new int[cows][columns];
        for (int i = 0; i < cows; i++) {
            String row = input.next();
            if (row.length() != columns) {
                throw new IllegalArgumentException("Incorrect row length");
            }
            for (int c = 0; c < columns; c++) {
                int base = "ACGT".indexOf(row.charAt(c));
                if (base < 0) {
                    throw new IllegalArgumentException("Expected A, C, G or T");
                }
                group[i][c] = base;
            }
        }
        return group;
    }

    private static int read(Scanner input, int lower, int upper, String label) {
        int value = input.nextInt();
        if (value < lower || value > upper) {
            throw new IllegalArgumentException("Invalid " + label);
        }
        return value;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(new BufferedInputStream(
                Files.newInputStream(Path.of("cownomics.in"))))) {
            int cows = read(input, 1, 500, "cow count per group");
            int columns = read(input, 3, 50, "column count");
            int[][] spotted = readGroup(input, cows, columns);
            int[][] plain = readGroup(input, cows, columns);
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            Files.writeString(Path.of("cownomics.out"), distinguishingTriples(spotted, plain) + "\n");
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static int distinguishingTriples(int[][] spotted, int[][] plain) {
        throw new UnsupportedOperationException("TASK: distinguishingTriples");
    }
}
