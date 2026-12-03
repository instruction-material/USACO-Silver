import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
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
                Files.newInputStream(Path.of("ariprog.in"))))) {
            int length = read(input, 3, 25, "progression length");
            int bound = read(input, 1, 250, "bisquare bound");
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            writeAnswer(length, bound);
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    private static void writeAnswer(int length, int bound) throws IOException {
        Path temporary = Files.createTempFile(Path.of("."), "ariprog-", ".tmp");
        try {
            try (BufferedWriter output = Files.newBufferedWriter(temporary)) {
                writeProgressions(length, bound, output);
            }
            Files.move(temporary, Path.of("ariprog.out"), StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporary);
        }
    }

    static void writeProgressions(int length, int bound, BufferedWriter output) throws IOException {
        int maximum = 2 * bound * bound;
        boolean[] isBisquare = new boolean[maximum + 1];
        for (int p = 0; p <= bound; p++) {
            for (int q = p; q <= bound; q++) {
                isBisquare[p * p + q * q] = true;
            }
        }

        int[] starts = new int[maximum + 1];
        int count = 0;
        for (int value = 0; value <= maximum; value++) {
            if (isBisquare[value]) {
                starts[count++] = value;
            }
        }

        boolean found = false;
        for (int step = 1; step <= maximum / (length - 1); step++) {
            int lastStart = maximum - (length - 1) * step;
            for (int index = 0; index < count && starts[index] <= lastStart; index++) {
                int start = starts[index];
                // The endpoint eliminates most candidates before visiting the interior.
                if (!isBisquare[start + (length - 1) * step]) {
                    continue;
                }
                int offset = 1;
                while (offset < length - 1 && isBisquare[start + offset * step]) {
                    offset++;
                }
                if (offset == length - 1) {
                    output.write(Integer.toString(start));
                    output.write(' ');
                    output.write(Integer.toString(step));
                    output.write('\n');
                    found = true;
                }
            }
        }
        if (!found) {
            output.write("NONE");
            output.write('\n');
        }
    }
}
