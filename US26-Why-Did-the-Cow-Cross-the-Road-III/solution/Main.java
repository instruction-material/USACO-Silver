import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Scanner;

class Main {
    private static final int[] ROW_STEP = {-1, 0, 1, 0};
    private static final int[] COL_STEP = {0, 1, 0, -1};

    private static int field(Scanner input, int size) {
        int row = read(input, 1, size, "field row") - 1;
        int col = read(input, 1, size, "field column") - 1;
        return row * size + col;
    }

    private static int read(Scanner input, int lower, int upper, String label) {
        int value = input.nextInt();
        if (value < lower || value > upper) {
            throw new IllegalArgumentException("Invalid " + label);
        }
        return value;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(new BufferedInputStream(
                Files.newInputStream(Path.of("countcross.in"))))) {
            int size = read(input, 2, 100, "grid size");
            int cows = read(input, 1, Math.min(100, size * size), "cow count");
            int roads = read(input, 0, 2 * size * (size - 1), "road count");
            boolean[][] blocked = new boolean[size * size][4];
            for (int i = 0; i < roads; i++) {
                int from = field(input, size);
                int to = field(input, size);
                int row = to / size - from / size;
                int col = to % size - from % size;
                int direction = 0;
                while (direction < 4 &&
                        (ROW_STEP[direction] != row || COL_STEP[direction] != col)) {
                    direction++;
                }
                if (direction == 4 || blocked[from][direction]) {
                    throw new IllegalArgumentException("Expected a distinct road between adjacent fields");
                }
                blocked[from][direction] = true;
                blocked[to][(direction + 2) % 4] = true;
            }
            boolean[] occupied = new boolean[size * size];
            for (int i = 0; i < cows; i++) {
                int location = field(input, size);
                if (occupied[location]) {
                    throw new IllegalArgumentException("Expected distinct cow locations");
                }
                occupied[location] = true;
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            Files.writeString(Path.of("countcross.out"), countDistantPairs(size, blocked, occupied) + "\n");
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static int countDistantPairs(int size, boolean[][] blocked, boolean[] occupied) {
        boolean[] visited = new boolean[size * size];
        int[] queue = new int[size * size];
        int earlierCows = 0;
        int pairs = 0;
        for (int start = 0; start < visited.length; start++) {
            if (visited[start]) {
                continue;
            }
            int head = 0;
            int tail = 1;
            int componentCows = 0;
            queue[0] = start;
            visited[start] = true;
            while (head < tail) {
                int field = queue[head++];
                if (occupied[field]) {
                    componentCows++;
                }
                for (int dir = 0; dir < 4; dir++) {
                    int row = field / size + ROW_STEP[dir];
                    int col = field % size + COL_STEP[dir];
                    if (blocked[field][dir] || row < 0 || row >= size || col < 0 || col >= size) {
                        continue;
                    }
                    int next = row * size + col;
                    if (!visited[next]) {
                        visited[next] = true;
                        queue[tail++] = next;
                    }
                }
            }
            pairs += earlierCows * componentCows;
            earlierCows += componentCows;
        }
        return pairs;
    }
}
