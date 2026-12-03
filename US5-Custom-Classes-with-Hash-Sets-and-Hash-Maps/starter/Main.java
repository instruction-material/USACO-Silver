import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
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
            int count = read(input, 1, 10_000, "command count");
            String[] commands = new String[count];
            Student[] students = new Student[count];
            String[] schools = new String[count];
            for (int i = 0; i < count; i++) {
                commands[i] = input.next();
                switch (commands[i]) {
                    case "ADD" -> {
                        String first = input.next();
                        String last = input.next();
                        students[i] = new Student(first, last, read(input, 1, 12, "grade"));
                        schools[i] = input.next();
                    }
                    case "LOOKUP" -> students[i] = new Student(
                            input.next(), "", read(input, 1, 12, "grade"));
                    case "SIZE" -> { }
                    default -> throw new IllegalArgumentException("Unknown command: " + commands[i]);
                }
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            System.out.print(process(commands, students, schools));
        } catch (IllegalArgumentException | NoSuchElementException | UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    private record Student(String first, String last, int grade) {
        // TASK 1: Override equals to compare only first and grade.
        // TASK 2: Override hashCode to use exactly the same key fields.
    }

    private static String process(String[] commands, Student[] students, String[] schools) {
        // TASK 3: Use a HashSet to report additions and count distinct keys.
        // TASK 4: Use a HashMap to store and look up the newest school.
        throw new UnsupportedOperationException("TASK: process");
    }
}
