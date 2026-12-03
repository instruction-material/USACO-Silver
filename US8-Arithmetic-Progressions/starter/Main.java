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
        // TASK 1: Mark each bisquare up to 2 * bound * bound in a membership table.
        // TASK 2: Visit positive differences in order, then bisquare starts in order.
        // TASK 3: Reject a pair when any later term is missing from the table.
        // TASK 4: Write the accepted pairs one per line, or NONE with a newline.
        throw new UnsupportedOperationException("TASK: writeProgressions");
    }
}
