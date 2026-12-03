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
                Files.newInputStream(Path.of("castle.in"))))) {
            int columns = read(input, 1, 50, "column count");
            int rows = read(input, 1, 50, "row count");
            int[][] walls = new int[rows][columns];
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    walls[row][column] = read(input, 0, 15, "wall mask");
                }
            }
            if (input.hasNext()) {
                throw new IllegalArgumentException("Unexpected trailing input");
            }
            validate(walls);
            String answer = summarize(walls);
            Files.writeString(Path.of("castle.out"), answer);
        } catch (IOException | IllegalArgumentException | NoSuchElementException |
                 UnsupportedOperationException error) {
            System.err.println(error.getMessage());
            System.exit(2);
        }
    }

    private static final int[] DR = {0, -1, 0, 1};
    private static final int[] DC = {-1, 0, 1, 0};

    private static void validate(int[][] walls) {
        int rows = walls.length;
        int columns = walls[0].length;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                int mask = walls[row][column];
                boolean validEdges = (column > 0 || (mask & 1) != 0)
                        && (row > 0 || (mask & 2) != 0)
                        && (column + 1 < columns || (mask & 4) != 0)
                        && (row + 1 < rows || (mask & 8) != 0);
                boolean matchesLeft = column == 0
                        || ((mask & 1) != 0) == ((walls[row][column - 1] & 4) != 0);
                boolean matchesAbove = row == 0
                        || ((mask & 2) != 0) == ((walls[row - 1][column] & 8) != 0);
                if (!validEdges || !matchesLeft || !matchesAbove) {
                    throw new IllegalArgumentException("Inconsistent walls at row " + (row + 1)
                            + ", column " + (column + 1));
                }
            }
        }
    }

    static String summarize(int[][] walls) {
        int rows = walls.length;
        int columns = walls[0].length;
        int[][] room = new int[rows][columns];
        int[] areas = new int[rows * columns + 1];
        int[] queue = new int[rows * columns];
        int rooms = 0;
        int largest = 0;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (room[row][column] == 0) {
                    int size = flood(walls, room, queue, ++rooms, row, column);
                    areas[rooms] = size;
                    largest = Math.max(largest, size);
                }
            }
        }
        if (rooms < 2) {
            throw new IllegalArgumentException("The castle must contain at least two rooms");
        }

        int bestArea = 0;
        String bestWall = "";
        for (int column = 0; column < columns; column++) {
            for (int row = rows - 1; row >= 0; row--) {
                int label = room[row][column];
                if (row > 0 && room[row - 1][column] != label) {
                    int area = areas[label] + areas[room[row - 1][column]];
                    if (area > bestArea) {
                        bestArea = area;
                        bestWall = (row + 1) + " " + (column + 1) + " N";
                    }
                }
                if (column + 1 < columns && room[row][column + 1] != label) {
                    int area = areas[label] + areas[room[row][column + 1]];
                    if (area > bestArea) {
                        bestArea = area;
                        bestWall = (row + 1) + " " + (column + 1) + " E";
                    }
                }
            }
        }
        return rooms + "\n" + largest + "\n" + bestArea + "\n" + bestWall + "\n";
    }

    private static int flood(int[][] walls, int[][] room, int[] queue, int label,
                             int startRow, int startColumn) {
        int columns = walls[0].length;
        int tail = 1;
        queue[0] = startRow * columns + startColumn;
        room[startRow][startColumn] = label;
        for (int head = 0; head < tail; head++) {
            int row = queue[head] / columns;
            int column = queue[head] % columns;
            for (int direction = 0; direction < 4; direction++) {
                if ((walls[row][column] & (1 << direction)) != 0) {
                    continue;
                }
                int nextRow = row + DR[direction];
                int nextColumn = column + DC[direction];
                if (room[nextRow][nextColumn] == 0) {
                    room[nextRow][nextColumn] = label;
                    queue[tail++] = nextRow * columns + nextColumn;
                }
            }
        }
        return tail;
    }
}
