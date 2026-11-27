import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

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
                    case "ADD" -> operations.add(new Operation(command, integer(input)));
                    case "POLL", "PEEK", "SIZE", "EMPTY" ->
                            operations.add(new Operation(command, 0));
                    default -> throw new IllegalArgumentException("Unknown command: " + command);
                }
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected input after the last command");
            }
            System.out.print(runQueue(operations));
        } catch (IllegalArgumentException | UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    static String runQueue(List<Operation> operations) {
        throw new UnsupportedOperationException("TASK: runQueue");
    }
}
