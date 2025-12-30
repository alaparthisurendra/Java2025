package java8;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ReverseString {

    public static void main(String[] args){
        String s ="surendraalaparthi";
        char[] c = s.toCharArray();
        String  rev= "";
         for(int i = c.length-1; i >=0; i--){
             rev += c[i];
         }
         System.out.println("reverse string:"+rev);


         String ss = Arrays.stream(s.split("")).sorted(Collections.reverseOrder()).collect(Collectors.joining());
         System.out.println("reverse string: "+ss);
    }

}
