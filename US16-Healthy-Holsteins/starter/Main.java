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
                Files.newInputStream(Path.of("holstein.in"))))) {
            int vitamins = read(input, 1, 25, "vitamin count");
            int[] requirements = new int[vitamins];
            for (int i = 0; i < vitamins; i++) {
                requirements[i] = read(input, 1, 1000, "vitamin requirement");
            }
            int count = read(input, 1, 15, "feed count");
            int[][] feeds = new int[count][vitamins];
            int[] available = new int[vitamins];
            for (int feed = 0; feed < count; feed++) {
                for (int v = 0; v < vitamins; v++) {
                    feeds[feed][v] = read(input, 0, 1000, "feed amount");
                    available[v] += feeds[feed][v];
                }
            }
            for (int i = 0; i < vitamins; i++) {
                if (available[i] < requirements[i]) {
                    throw new IllegalArgumentException("No feed combination meets the requirements");
                }
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            int[] feedsToUse = minimumFeedSet(requirements, feeds);
            StringBuilder result = new StringBuilder().append(feedsToUse.length);
            for (int feed : feedsToUse) {
                result.append(' ').append(feed);
            }
            result.append('\n');
            Files.writeString(Path.of("holstein.out"), result.toString());
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static int[] minimumFeedSet(int[] requirements, int[][] feeds) {
        throw new UnsupportedOperationException("TASK: minimumFeedSet");
    }
}
