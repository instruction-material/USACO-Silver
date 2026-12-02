import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

class Main {
    record Window(int start, int end) {}

    private static int read(Scanner input, int lower, int upper, String label) {
        int value = input.nextInt();
        if (value < lower || value > upper) {
            throw new IllegalArgumentException("Invalid " + label);
        }
        return value;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(new BufferedInputStream(
                Files.newInputStream(Path.of("helpcross.in"))))) {
            int chickens = read(input, 1, 20_000, "chicken count");
            int cows = read(input, 1, 20_000, "cow count");
            int[] times = new int[chickens];
            Window[] windows = new Window[cows];
            for (int i = 0; i < chickens; i++) {
                times[i] = read(input, 0, 1_000_000_000, "chicken time");
            }
            for (int i = 0; i < cows; i++) {
                int start = read(input, 0, 1_000_000_000, "window start");
                int end = read(input, start, 1_000_000_000, "window end");
                windows[i] = new Window(start, end);
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            Files.writeString(Path.of("helpcross.out"), maximumPairs(times, windows) + "\n");
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static int maximumPairs(int[] times, Window[] windows) {
        Arrays.sort(times);
        Arrays.sort(windows, Comparator.comparingInt(Window::start));
        PriorityQueue<Integer> endings = new PriorityQueue<>();
        int next = 0;
        int matched = 0;
        for (int time : times) {
            while (next < windows.length && windows[next].start <= time) {
                endings.add(windows[next++].end);
            }
            while (!endings.isEmpty() && endings.peek() < time) {
                endings.remove();
            }
            if (!endings.isEmpty()) {
                endings.remove();
                matched++;
            }
        }
        return matched;
    }
}
