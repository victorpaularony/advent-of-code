import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static char[][] fileReader(String filePath) {
        List<char[]> grid = new ArrayList<>();
        File file = new File(filePath);

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                grid.add(line.toCharArray());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getLocalizedMessage());
        }

        return grid.toArray(new char[0][]);
    }

    public static Integer countSquares() {
        char[][] grid = fileReader("program.txt");
        int count = 0;

        int rows = grid.length;
        int cols = grid[0].length;

        // the formula = { (r,c), (r,c+d), (r+d, c), (r+d,c+d)}
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != '#') {
                    continue;
                }

                for (int d = 1; r + d < rows && c + d < cols; d++) {
                    if (grid[r][c + d] == '#' &&
                            grid[r + d][c] == '#' &&
                            grid[r + d][c + d] == '#') {
                        count += 1;
                    }

                }

            }

        }

        return count;
    }

    public static void main(String[] args) {
        System.out.println("Squares: \n" + countSquares());
    }
}
