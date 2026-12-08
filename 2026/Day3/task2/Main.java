package Day3.task2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static char[][] readFile(String fileName) {
        List<char[]> res = new ArrayList<>();
        File file = new File(fileName);
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                res.add(line.toCharArray());
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getLocalizedMessage());
        }
        return res.toArray(new char[0][]);
    }

    // formula ponts( A=(x1,y1), B=(x2,y2) C=(x1-dy, y1+dx), D=(x2-dy, y2-dx))
    // clockwise (-dy,dx)
    // anticlockwise (dy, -dx)
    public static Integer countSqure() {

        char[][] grid = readFile("map.txt");
        int res = 0;
        int rows = grid.length;
        int cols = grid[0].length;
        List<int[]> points = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '#') {
                    points.add(new int[] { r, c });
                }
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(readFile("map.txt"));
    }
}
