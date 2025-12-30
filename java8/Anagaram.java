package java8;

import java.util.stream.IntStream;

public class Anagaram {
    public static void main(String[] args){
        String s = "manam";
        int start = 0;
        int end = s.length()-1;
        boolean anagram = true;

        while(start < end){
            if(s.charAt(start) != s.charAt(end)){
                anagram = false;
                break;
            }
            start++;
            end--;
        }
       System.out.println(anagram);

        System.out.println(IntStream.range(1, 10).max().getAsInt());

    }
}
