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
                Files.newInputStream(Path.of("hps.in"))))) {
            int rounds = read(input, 1, 100_000, "round count");
            int[] gestures = new int[rounds];
            for (int i = 0; i < rounds; i++) {
                gestures[i] = readGesture(input.next());
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            String result = maximumWins(gestures) + "\n";
            Files.writeString(Path.of("hps.out"), result);
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    private static int readGesture(String token) {
        return switch (token) {
            case "H" -> 0;
            case "P" -> 1;
            case "S" -> 2;
            default -> throw new IllegalArgumentException("Invalid gesture: " + token);
        };
    }

    static int maximumWins(int[] gestures) {
        // TASK 1: Count the three gestures on the right of the initial split.
        // TASK 2: Score a split using the largest count on each side.
        // TASK 3: Advance the split by moving one gesture from right to left.
        // TASK 4: Keep the highest score, allowing an empty side.
        throw new UnsupportedOperationException("TASK: maximumWins");
    }
}
