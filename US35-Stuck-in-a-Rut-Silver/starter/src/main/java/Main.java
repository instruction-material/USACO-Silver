import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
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
            int count = read(input, 1, 1000, "cow count");
            Cow[] cows = new Cow[count];
            Set<Integer> xs = new HashSet<>();
            Set<Integer> ys = new HashSet<>();
            for (int i = 0; i < count; i++) {
                String direction = input.next();
                if (!direction.equals("E") && !direction.equals("N")) {
                    throw new IllegalArgumentException("Expected E or N");
                }
                int x = read(input, 0, 1_000_000_000, "x coordinate");
                int y = read(input, 0, 1_000_000_000, "y coordinate");
                if (!xs.add(x) || !ys.add(y)) {
                    throw new IllegalArgumentException("Coordinates must be distinct on each axis");
                }
                cows[i] = new Cow(direction.equals("E"), x, y);
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            StringBuilder answer = new StringBuilder();
            for (int stopped : blame(cows)) {
                answer.append(stopped).append('\n');
            }
            System.out.print(answer);
        } catch (IllegalArgumentException | NoSuchElementException | UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    private record Cow(boolean east, int x, int y) {}

    static int[] blame(Cow[] cows) {
        // TASK 1: Compute potential stops for forward crossings with unequal times.
        // TASK 2: Consider possible stops in order of the victim's arrival.
        // TASK 3: Accept only stops whose blocker actually ate that cell.
        // TASK 4: Compute every cow's descendant count in the accepted forest.
        throw new UnsupportedOperationException("TASK: blame");
    }
}
