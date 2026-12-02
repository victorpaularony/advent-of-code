import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Main {
    //count the occurance of all the numbers
    //sort them based on there occurances from highest to lowest
    //then keep the top three.

    public static List<Integer> fileReader(String filePath){
        List<Integer> numbers = new ArrayList<>();
        File file = new File(filePath);

       try ( Scanner scanner = new Scanner(file)) {
        while (scanner.hasNext()) {
            if (scanner.hasNextInt()) {
                numbers.add(scanner.nextInt());
            } else {
                scanner.next();
            }
        }
       } catch (FileNotFoundException e) {
        System.out.println("Error: " + e.getMessage());
       }
        return numbers;

    }

    public static List<Integer> multiplyer() {
        List<Integer> nums = fileReader("numbers.txt");
        //iteration
        List<Integer> ans = nums.stream()
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
            .sorted(Map.Entry.<Integer, Long>comparingByKey().reversed())
            .limit(3)
            .map(Map.Entry::getKey)
            .toList();
            // .reduce(1l, (a,b) -> a*b);


        return ans;
    }
    public static void main(String[] args) {
        List<Integer> num = multiplyer();

        System.out.println("Multiply: " + num);
    }


}
