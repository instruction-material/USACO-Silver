import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class Main {
    private static final int ALPHABET = 18;
    private static final int LIMIT = 100_000;

    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
            String first = readLetters(reader, LIMIT);
            String second = readLetters(reader, LIMIT);
            int count = Integer.parseInt(requiredLine(reader));
            if (count < 1 || count > LIMIT) {
                throw new IllegalArgumentException("Query count must be from 1 to 100000");
            }
            String[] queries = new String[count];
            boolean[] seen = new boolean[1 << ALPHABET];
            for (int i = 0; i < count; i++) {
                String query = readLetters(reader, ALPHABET);
                int previous = -1;
                int mask = 0;
                for (int j = 0; j < query.length(); j++) {
                    int letter = query.charAt(j) - 'a';
                    if (letter <= previous) {
                        throw new IllegalArgumentException("Each query must be strictly increasing");
                    }
                    previous = letter;
                    mask |= 1 << letter;
                }
                if (query.isEmpty() || seen[mask]) {
                    throw new IllegalArgumentException("Expected a nonempty, unique subset");
                }
                seen[mask] = true;
                queries[i] = query;
            }
            if (reader.readLine() != null) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            System.out.println(compareSubsets(first, second, queries));
        } catch (IOException | IllegalArgumentException | UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    private static String requiredLine(BufferedReader reader) throws IOException {
        String line = reader.readLine();
        if (line == null) {
            throw new IllegalArgumentException("Missing input line");
        }
        return line;
    }

    private static String readLetters(BufferedReader reader, int maximum) throws IOException {
        String line = requiredLine(reader);
        if (line.length() > maximum) {
            throw new IllegalArgumentException("Input line is too long");
        }
        for (int i = 0; i < line.length(); i++) {
            if (line.charAt(i) < 'a' || line.charAt(i) >= 'a' + ALPHABET) {
                throw new IllegalArgumentException("Only letters a through r are allowed");
            }
        }
        return line;
    }

    static String compareSubsets(String first, String second, String[] queries) {
        // TASK 1: Compare projections onto each singleton and each pair of letters.
        // TASK 2: Store the answers in a table indexed by the two letter codes.
        // TASK 3: For each query, look up every singleton and pair it contains.
        // TASK 4: Append Y if all agree, otherwise append N, preserving query order.
        throw new UnsupportedOperationException("TASK: compareSubsets");
    }
}
