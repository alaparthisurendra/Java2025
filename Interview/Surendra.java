package Interview;


import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Surendra {

   /* Given two strings s and t, return true if t is an anagram of s, and false otherwise.
            Input: s = "anagram", t = "nagaram"
    Output: true*/

    public static void main(String[] args){
        //List<Integer> numbers = Arrays.asList(5, 9, 11, 2, 8, 7);
        //System.out.println(numbers.stream().distinct().sorted(Collections.reverseOrder()).skip(1).findFirst().get());

        String s = "anagram";
        String t = "nagaram";
       // System.out.println(checkAnagram(s, t));

        }
       // String s ="manam"
   /* public static boolean checkAnagram(String s1, String s2) {
        Boolean ans;
        if(s1.length() != s2.length()){
            return false;
        }else{
           char[] c1 =  s1.toCharArray();
           char[] c2 =  s2.toCharArray();

           Arrays.sort(c1);
           Arrays.sort(c2);
            return Arrays.equals(c1, c2);
        }
    }*/
}
