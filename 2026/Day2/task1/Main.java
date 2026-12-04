import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    static String waypoints = "roygbv";

    // reading the program from a file
    public static String fileReader(String fileName) {
        StringBuilder str = new StringBuilder();
        File file = new File(fileName);
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNext()) {
                    str.append(scanner.next());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getLocalizedMessage());
        }
        return str.toString();
    }

    // counting the steps encounted from the waypoint and program
    public static Integer countSteps() {
        int steps = 0;
        String prog = fileReader("program.txt");

        int j = 0;
        for (int i = 0; i < prog.length(); i++) {
            //find the index of the next position
            int nxt = waypoints.indexOf(prog.charAt(i));

            //calculate the distance
            int dist = (nxt - (j%6) + 6)%6;

            //if distance is 0, move a full cycle
            if (dist == 0) {
                dist = 6;
            }

            //update total dist
            steps += dist;

            //update the position
            j += dist;
          
        }
        return steps;
    }

    public static void main(String[] args) {

        System.out.println(countSteps());
    }

}
