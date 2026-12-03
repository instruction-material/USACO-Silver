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

    private record Stop(int victim, int blocker, int late, int early) {}

    static int[] blame(Cow[] cows) {
        List<Stop> candidates = new ArrayList<>();
        for (int e = 0; e < cows.length; e++) {
            if (!cows[e].east()) {
                continue;
            }
            for (int n = 0; n < cows.length; n++) {
                if (cows[n].east()) {
                    continue;
                }
                int eastTime = cows[n].x() - cows[e].x();
                int northTime = cows[e].y() - cows[n].y();
                if (eastTime < 0 || northTime < 0 || eastTime == northTime) {
                    continue;
                }
                if (eastTime < northTime) {
                    candidates.add(new Stop(n, e, northTime, eastTime));
                } else {
                    candidates.add(new Stop(e, n, eastTime, northTime));
                }
            }
        }
        candidates.sort(Comparator.comparingInt(Stop::late));
        int[] stopTime = new int[cows.length];
        Arrays.fill(stopTime, Integer.MAX_VALUE);
        int[] parent = new int[cows.length];
        Arrays.fill(parent, -1);
        int[] children = new int[cows.length];
        for (Stop candidate : candidates) {
            if (stopTime[candidate.victim()] == Integer.MAX_VALUE
                    && stopTime[candidate.blocker()] > candidate.early()) {
                stopTime[candidate.victim()] = candidate.late();
                parent[candidate.victim()] = candidate.blocker();
                children[candidate.blocker()]++;
            }
        }
        return countDescendants(parent, children);
    }

    private static int[] countDescendants(int[] parent, int[] children) {
        int[] total = new int[parent.length];
        int[] leaves = new int[parent.length];
        int tail = 0;
        for (int i = 0; i < parent.length; i++) {
            if (children[i] == 0) {
                leaves[tail++] = i;
            }
        }
        for (int head = 0; head < tail; head++) {
            int leaf = leaves[head];
            int next = parent[leaf];
            if (next >= 0) {
                total[next] += total[leaf] + 1;
                if (--children[next] == 0) {
                    leaves[tail++] = next;
                }
            }
        }
        return total;
    }
}
