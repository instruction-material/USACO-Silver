import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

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
                Files.newInputStream(Path.of("sprime.in"))))) {
            int digits = read(input, 1, 8, "digit count");
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            List<Integer> primes = superprimes(digits);
            StringBuilder result = new StringBuilder();
            for (int prime : primes) {
                result.append(prime).append('\n');
            }
            Files.writeString(Path.of("sprime.out"), result.toString());
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static List<Integer> superprimes(int digits) {
        throw new UnsupportedOperationException("TASK: superprimes");
    }
}
