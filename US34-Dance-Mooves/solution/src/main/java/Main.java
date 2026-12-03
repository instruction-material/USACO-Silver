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
        List<List<Integer>> paths = new ArrayList<>(cows);
        int[] occupant = new int[cows];
        for (int cow = 0; cow < cows; cow++) {
            occupant[cow] = cow;
            List<Integer> path = new ArrayList<>();
            path.add(cow);
            paths.add(path);
        }
        for (int i = 0; i < first.length; i++) {
            int a = first[i];
            int b = second[i];
            int cowA = occupant[a];
            int cowB = occupant[b];
            occupant[a] = cowB;
            occupant[b] = cowA;
            paths.get(cowA).add(b);
            paths.get(cowB).add(a);
        }
        int[] next = new int[cows];
        for (int position = 0; position < cows; position++) {
            next[occupant[position]] = position;
        }

        int[] answer = new int[cows];
        int[] unionMark = new int[cows];
        for (int start = 0; start < cows; start++) {
            if (answer[start] != 0) {
                continue;
            }
            int count = 0;
            int cow = start;
            int marker = start + 1;
            do {
                for (int position : paths.get(cow)) {
                    if (unionMark[position] != marker) {
                        unionMark[position] = marker;
                        count++;
                    }
                }
                cow = next[cow];
            } while (cow != start);
            do {
                answer[cow] = count;
                cow = next[cow];
            } while (cow != start);
        }
        return answer;
    }
}
