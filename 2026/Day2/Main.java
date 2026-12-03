import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public String waypoints = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv";

    public static List<String> fileReader (String fileName) {
        List<String> numbers = new ArrayList<String>();
        File file = new File(fileName);
        try(Scanner scanner = new Scanner(file)) {
            while (scanner.hasNext()) {
                if (scanner.hasNext()) {
                    numbers.add(scanner.next());
                }else {
                    scanner.next();
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getLocalizedMessage());
        }
        return numbers;
    }
    public static void main(String[] args) {
        System.out.println(fileReader("program.txt"));
    }

}
