import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static String fileReader(String filePath) {
        StringBuilder res = new StringBuilder();
        File file = new File("filePath");
        try (Scanner scanner = new Scanner(file)){
             while (scanner.hasNext()) {
                res.append(scanner.next());
        }
        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getLocalizedMessage());
        }
       
        return res.toString();
    }

}
