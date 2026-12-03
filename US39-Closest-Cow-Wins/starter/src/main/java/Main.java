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
            int grass = read(input, 1, 200_000, "patch count");
            int rivals = read(input, 1, 200_000, "rival count");
            int cows = read(input, 1, 200_000, "new cow count");
            Set<Integer> known = new HashSet<>();
            Patch[] patches = new Patch[grass];
            for (int i = 0; i < grass; i++) {
                int point = read(input, 0, 1_000_000_000, "patch position");
                int value = read(input, 0, 1_000_000_000, "patch value");
                if (!known.add(point)) {
                    throw new IllegalArgumentException("Repeated patch or rival position");
                }
                patches[i] = new Patch(point, value);
            }
            int[] enemy = new int[rivals];
            for (int i = 0; i < rivals; i++) {
                enemy[i] = read(input, 0, 1_000_000_000, "rival position");
                if (!known.add(enemy[i])) {
                    throw new IllegalArgumentException("Repeated patch or rival position");
                }
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            System.out.println(maximumValue(patches, enemy, cows));
        } catch (IllegalArgumentException | NoSuchElementException | UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    private record Patch(int point, int value) {}

    static long maximumValue(Patch[] patches, int[] enemy, int cows) {
        // TASK 1: Sort the patches and rivals and assign patches to gaps.
        // TASK 2: Find each bounded gap's best strict half-gap window.
        // TASK 3: Split each bounded gap into its first and second cow gains.
        // TASK 4: Take the largest gains with 64-bit totals.
        throw new UnsupportedOperationException("TASK: maximumValue");
    }
}
