import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayDeque;
import java.util.Deque;

class Main {
    record Operation(String command, int value) {}

    private static int integer(Scanner input) {
        if (!input.hasNextInt()) {
            throw new IllegalArgumentException("Expected an integer");
        }
        return input.nextInt();
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int count = integer(input);
            if (count < 0 || count > 30_000) {
                throw new IllegalArgumentException("Invalid operation count");
            }
            List<Operation> operations = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                if (!input.hasNext()) {
                    throw new IllegalArgumentException("Missing command");
                }
                String command = input.next();
                switch (command) {
                    case "PUSH" -> operations.add(new Operation(command, integer(input)));
                    case "POP", "PEEK", "SIZE", "EMPTY" ->
                            operations.add(new Operation(command, 0));
                    default -> throw new IllegalArgumentException("Unknown command: " + command);
                }
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected input after the last command");
            }
            System.out.print(runStack(operations));
        } catch (IllegalArgumentException | UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static String runStack(List<Operation> operations) {
        Deque<Integer> values = new ArrayDeque<>();
        StringBuilder output = new StringBuilder();
        for (Operation operation : operations) {
            switch (operation.command()) {
                case "PUSH" -> values.addLast(operation.value());
                case "POP" -> {
                    Integer removed = values.pollLast();
                    output.append(removed == null ? "EMPTY" : removed.toString()).append('\n');
                }
                case "PEEK" -> {
                    Integer next = values.peekLast();
                    output.append(next == null ? "EMPTY" : next.toString()).append('\n');
                }
                case "SIZE" -> output.append(values.size()).append('\n');
                case "EMPTY" -> output.append(values.isEmpty()).append('\n');
                default -> throw new IllegalArgumentException("Unknown command");
            }
        }
        return output.toString();
    }
}
