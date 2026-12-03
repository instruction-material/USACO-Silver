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
                Files.newInputStream(Path.of("berries.in"))))) {
            int count = read(input, 1, 1000, "tree count");
            int baskets = read(input, 2, 1000, "basket count");
            if (baskets % 2 != 0) {
                throw new IllegalArgumentException("The basket count must be even");
            }
            int[] trees = new int[count];
            for (int i = 0; i < count; i++) {
                trees[i] = read(input, 1, 1000, "berry count");
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            String answer = maximumBerries(trees, baskets) + "\n";
            Files.writeString(Path.of("berries.out"), answer);
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static int maximumBerries(int[] trees, int baskets) {
        // TASK 1: Try basket sizes up to the most berries on any tree.
        // TASK 2: Count whole baskets of that size and the remainders.
        // TASK 3: Reserve half the baskets for Elsie, then fill Bessie's.
        // TASK 4: Compare all feasible sizes, treating unused baskets as empty.
        throw new UnsupportedOperationException("TASK: maximumBerries");
    }
}
