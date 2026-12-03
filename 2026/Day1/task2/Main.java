import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Main {

    //Read the text file that contain the numbers IDs
    public static List<Integer> fileReader(String fileName) {
        List<Integer> numbers = new ArrayList<>();
        File file = new File(fileName);
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNext()) {
                if (scanner.hasNextInt()) {
                    numbers.add(scanner.nextInt());

                } else {
                    scanner.next();
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getLocalizedMessage());
        }
        return numbers;
    }

    //get the multiple of the three least common IDs
    public static Long multiply() {
        List<Integer> nums = fileReader("numbers.txt");

        Long prod = nums.stream()
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            .entrySet().stream()
            .sorted(Map.Entry.comparingByValue())
            .limit(3)
            .mapToLong(Map.Entry::getKey)
            .reduce(1l, (a,b) -> a*b);

            return prod;
    }

    public static void main(String[] args) {
        Long mult = multiply();
        System.out.println("Multiplying: " + mult);
    }

}
