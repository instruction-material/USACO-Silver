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
                Files.newInputStream(Path.of("sort3.in"))))) {
            int count = read(input, 1, 1000, "sequence length");
            int[] values = new int[count];
            for (int i = 0; i < count; i++) {
                values[i] = read(input, 1, 3, "sequence value");
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            String result = minimumSwaps(values) + "\n";
            Files.writeString(Path.of("sort3.out"), result.toString());
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static int minimumSwaps(int[] values) {
        throw new UnsupportedOperationException("TASK: minimumSwaps");
    }
}
