package java8;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class Programming {

    public static void main(String[] args){
        String s = "Programming";
        List<Character> characterList = s.chars().mapToObj(v ->(char)v).collect(Collectors.toList()).stream().
               distinct().collect(Collectors.toList());


        List<Character> characterList1 = s.chars().mapToObj(v ->(char)v).collect(Collectors.toList()).stream().
                distinct().collect(Collectors.toList());


         Collections.reverse(characterList);
          System.out.println(characterList);







    }
}
