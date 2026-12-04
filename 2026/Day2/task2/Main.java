package task2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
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

    //get the longest distance 
    public static String reArrage() {
        String str = fileReader("program.txt");
        String ord = "rvbgyo";

        List<Character> lst = new ArrayList<>();
        for(char c : str.toCharArray()) lst.add(c); //convert to list for sorting

        lst.sort(Comparator.comparingInt(ord::indexOf)); //sorting based on the indices

        //convert back to string
        StringBuilder res = new StringBuilder();
        for(char c: lst) res.append(c);
        return res.toString();  
    }

    //get the distance of the longest path now 
    public static Integer getDistance(){
        int step = 0;
        int dist = 0;
        String ord = "roygbv";
        String prg = reArrage();

        for (int i = 0; i < prg.length(); i++) {
            int nxt = ord.indexOf(prg.charAt(i));
            int post = (nxt - (dist%6) + 6) %6;

            if (post == 0) {
                post = 6;
            }
            step += post;

            dist += post;
            
        }
        return step;

    }
    public static void main(String[] args) {
        System.out.println(reArrage());
        System.out.println(getDistance());
    }

}
