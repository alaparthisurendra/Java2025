package surendra;

import java.util.stream.Stream;

public class Alaparthi {

    public static void main(String[] args){
        String str = "sure@#ndra";

        System.out.println(str.replaceAll("[a-zA-z0-9]", ""));


        for(char ch: str.toCharArray()){
            if(!Character.isLetterOrDigit(ch)){
                System.out.print(ch);
            }
        }

       //str.chars().mapToObj(v -> (char)v).distinct().map(String::valueOf).forEach(System.out::print);

    }



}
