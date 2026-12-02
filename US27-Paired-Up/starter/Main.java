import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;

class Main {
    record Group(int count, int output) {}

    private static int read(Scanner input, int lower, int upper, String label) {
        int value = input.nextInt();
        if (value < lower || value > upper) {
            throw new IllegalArgumentException("Invalid " + label);
        }
        return value;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(new BufferedInputStream(
                Files.newInputStream(Path.of("pairup.in"))))) {
            int size = read(input, 1, 100_000, "group count");
            Group[] groups = new Group[size];
            long total = 0;
            for (int i = 0; i < size; i++) {
                int count = read(input, 0, 1_000_000_000, "group size");
                int output = read(input, 1, 1_000_000_000, "milk output");
                groups[i] = new Group(count, output);
                total += count;
            }
            if (total > 1_000_000_000 || total % 2 != 0) {
                throw new IllegalArgumentException("Expected an even cow count at most 1000000000");
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            Files.writeString(Path.of("pairup.out"), minimumMaximum(groups) + "\n");
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static long minimumMaximum(Group[] groups) {
        throw new UnsupportedOperationException("TASK: minimumMaximum");
    }
}
