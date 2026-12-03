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
        boolean[][] agrees = new boolean[ALPHABET][ALPHABET];
        for (int a = 0; a < ALPHABET; a++) {
            for (int b = a; b < ALPHABET; b++) {
                agrees[a][b] = sameProjection(first, second, (char) ('a' + a), (char) ('a' + b));
            }
        }

        StringBuilder answers = new StringBuilder(queries.length);
        for (String query : queries) {
            answers.append(matches(agrees, query) ? 'Y' : 'N');
        }
        return answers.toString();
    }

    private static boolean sameProjection(String first, String second, char a, char b) {
        int i = 0;
        int j = 0;
        while (true) {
            i = nextSelected(first, i, a, b);
            j = nextSelected(second, j, a, b);
            if (i == first.length() || j == second.length()) {
                return i == first.length() && j == second.length();
            }
            if (first.charAt(i++) != second.charAt(j++)) {
                return false;
            }
        }
    }

    private static int nextSelected(String text, int start, char a, char b) {
        int index = start;
        while (index < text.length() && text.charAt(index) != a && text.charAt(index) != b) {
            index++;
        }
        return index;
    }

    private static boolean matches(boolean[][] agrees, String query) {
        for (int i = 0; i < query.length(); i++) {
            int a = query.charAt(i) - 'a';
            for (int j = i; j < query.length(); j++) {
                if (!agrees[a][query.charAt(j) - 'a']) {
                    return false;
                }
            }
        }
        return true;
    }
}
