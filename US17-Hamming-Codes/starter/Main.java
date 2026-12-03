import java.util.BitSet;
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
                Files.newInputStream(Path.of("hamming.in"))))) {
            int count = read(input, 1, 64, "codeword count");
            int bits = read(input, 1, 8, "bit width");
            int distance = read(input, 1, 7, "minimum distance");
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            if (count > 1 << bits || (count > 1 && distance > bits)) {
                throw new IllegalArgumentException("No code fits these parameters");
            }
            int[] codes = codewords(count, bits, distance);
            StringBuilder answer = new StringBuilder();
            for (int i = 0; i < codes.length; i++) {
                if (i > 0) {
                    answer.append(i % 10 == 0 ? '\n' : ' ');
                }
                answer.append(codes[i]);
            }
            Files.writeString(Path.of("hamming.out"), answer.append('\n'));
        } catch (IOException | IllegalArgumentException | NoSuchElementException | UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static int[] codewords(int count, int bits, int distance) {
        // TASK 1: List the B-bit candidates, including zero.
        // TASK 2: Use XOR and bit count to check compatibility.
        // TASK 3: Search increasing choices and prune impossible prefixes.
        // TASK 4: Return the first complete list in lexicographic order.
        throw new UnsupportedOperationException("TASK: codewords");
    }
}
