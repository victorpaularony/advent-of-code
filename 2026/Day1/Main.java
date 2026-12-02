import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    //count the occurance of all the numbers
    //sort them based on there occurances from highest to lowest
    //then keep the top three.

    public static List<Integer> fileReader(String filePath){
        List<Integer> numbers = new ArrayList<>();
        File file = new File(filePath);

       try ( Scanner scanner = new Scanner(file)) {
        while (scanner.hasNext()) {
            if (scanner.hasNext()) {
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
    public static void main(String[] args) {
        List<Integer> numbers = fileReader("numbers.txt");
        System.out.println("Numbers: " + numbers);
    }


}
