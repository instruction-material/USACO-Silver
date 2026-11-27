import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.StringJoiner;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

class Main {
    private static int integer(Scanner input) {
        if (!input.hasNextInt()) {
            throw new IllegalArgumentException("Expected an integer");
        }
        return input.nextInt();
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int vertices = integer(input);
            int edges = integer(input);
            int start = integer(input);
            if (vertices < 1 || vertices > 10_000 || edges < 0 || edges > 30_000
                    || start < 0 || start >= vertices) {
                throw new IllegalArgumentException("Invalid graph size or start");
            }
            List<List<Integer>> graph = new ArrayList<>();
            for (int vertex = 0; vertex < vertices; vertex++) {
                graph.add(new ArrayList<>());
            }
            for (int edge = 0; edge < edges; edge++) {
                int from = integer(input);
                int to = integer(input);
                if (from < 0 || from >= vertices || to < 0 || to >= vertices) {
                    throw new IllegalArgumentException("Invalid edge endpoint");
                }
                graph.get(from).add(to);
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected input after the last edge");
            }

            StringJoiner output = new StringJoiner(" ");
            for (int value : discoveryOrder(graph, start)) {
                output.add(Integer.toString(value));
            }
            System.out.println(output);
        } catch (IllegalArgumentException | UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static List<Integer> discoveryOrder(List<List<Integer>> graph, int start) {
        boolean[] seen = new boolean[graph.size()];
        List<Integer> order = new ArrayList<>();
        Deque<Iterator<Integer>> pending = new ArrayDeque<>();
        seen[start] = true;
        order.add(start);
        pending.push(graph.get(start).iterator());

        while (!pending.isEmpty()) {
            Iterator<Integer> neighbors = pending.peek();
            if (!neighbors.hasNext()) {
                pending.pop();
                continue;
            }
            int next = neighbors.next();
            if (!seen[next]) {
                seen[next] = true;
                order.add(next);
                pending.push(graph.get(next).iterator());
            }
        }
        return order;
    }
}
