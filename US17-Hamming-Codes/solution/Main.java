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
        int limit = 1 << bits;
        BitSet[] compatible = new BitSet[limit];
        for (int a = 0; a < limit; a++) {
            compatible[a] = new BitSet(limit);
            for (int b = 0; b < limit; b++) {
                if (Integer.bitCount(a ^ b) >= distance) {
                    compatible[a].set(b);
                }
            }
        }
        int[] chosen = new int[count];
        // XOR with the first word of any feasible code maps one word to zero
        // and preserves all distances, so a lexicographically first code starts at zero.
        if (count > 1 && !search(compatible[0], compatible, chosen, 1)) {
            throw new IllegalArgumentException("No code fits these parameters");
        }
        return chosen;
    }

    private static boolean search(BitSet candidates, BitSet[] compatible, int[] chosen, int size) {
        int needed = chosen.length - size;
        BitSet rest = (BitSet) candidates.clone();
        while (rest.cardinality() >= needed && hasEnoughColors(rest, compatible, needed)) {
            int next = rest.nextSetBit(0);
            rest.clear(next);
            chosen[size] = next;
            if (needed == 1) {
                return true;
            }
            BitSet later = (BitSet) rest.clone();
            later.and(compatible[next]);
            if (search(later, compatible, chosen, size + 1)) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasEnoughColors(BitSet candidates, BitSet[] compatible, int needed) {
        BitSet uncolored = (BitSet) candidates.clone();
        for (int colors = 0; colors < needed; colors++) {
            if (uncolored.isEmpty()) {
                return false;
            }
            BitSet sameColor = (BitSet) uncolored.clone();
            for (int vertex = sameColor.nextSetBit(0); vertex >= 0; vertex = sameColor.nextSetBit(0)) {
                uncolored.clear(vertex);
                sameColor.clear(vertex);
                sameColor.andNot(compatible[vertex]);
            }
        }
        return true;
    }
}
