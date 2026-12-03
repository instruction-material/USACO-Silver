import java.util.ArrayList;
import java.util.List;
import java.io.BufferedInputStream;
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
        try (Scanner input = new Scanner(new BufferedInputStream(System.in))) {
            int cows = read(input, 2, 100_000, "position count");
            int swaps = read(input, 1, 200_000, "swap count");
            int[] first = new int[swaps];
            int[] second = new int[swaps];
            for (int i = 0; i < swaps; i++) {
                first[i] = read(input, 1, cows, "left position") - 1;
                second[i] = read(input, first[i] + 2, cows, "right position") - 1;
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            StringBuilder answer = new StringBuilder();
            for (int count : visits(cows, first, second)) {
                answer.append(count).append('\n');
            }
            System.out.print(answer);
        } catch (IllegalArgumentException | NoSuchElementException | UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static int[] visits(int cows, int[] first, int[] second) {
        // TASK 1: Record starting positions and visits in one round.
        // TASK 2: Form the permutation from each cow to its end position.
        // TASK 3: Find each cycle and count the union of its paths.
        // TASK 4: Assign the union size to every cow in that cycle.
        throw new UnsupportedOperationException("TASK: visits");
    }
}
