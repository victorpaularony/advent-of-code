import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static List<Integer> fileReader (String fileName) {
        List<Integer> numbers = new ArrayList<Integer>();
        try(Scanner scanner = new Scanner(fileName)) {
            while (scanner.hasNext()) {
                if (scanner.hasNextInt()) {
                    numbers.add(scanner.nextInt());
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
        
    }

}
