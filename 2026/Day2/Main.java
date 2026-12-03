import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    static String waypoints = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv";

    // reading the program from a file
    public static String fileReader(String fileName) {
        String str = "";
        File file = new File(fileName);
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNext()) {
                if (scanner.hasNext()) {
                    str += scanner.next();
                } else {
                    scanner.next();
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getLocalizedMessage());
        }
        return str;
    }

    // counting the steps encounted from the waypoint and program
    public static Integer countSteps() {
        int steps = 0;
        String prog = fileReader("program.txt");

        int j = 0;
        for (int i = 0; j < prog.length(); i++) {
            steps+= i;
            if (prog.charAt(j) == waypoints.charAt(i)) {
                j++;
            }
        }
        return steps;
    }

    public static void main(String[] args) {

        System.out.println(countSteps());
    }

}
