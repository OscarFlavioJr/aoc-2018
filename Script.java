import java.io.*;
import java.util.*;

public class Script {
    public static void main(String[] args) {
        List <Integer> Results = new ArrayList<>();
            int init = 0;
        try (BufferedReader br = new BufferedReader(new FileReader ("input.txt"))){
            String line;

            while((line = br.readLine()) != null){
            
            char symbol = line.charAt(0);

            String num = line.substring(1);
            int number = Integer.parseInt(num);

            if(symbol == '+'){
                init += number;
            } else{
                init -= number;
        }

        Results.add(init);
    }            

    System.out.println(init);


        } catch (Exception e) {
        }
    }
}
