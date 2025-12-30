package java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Surendra {

    public static void main(String[] args) {

        List<String> wordList = Arrays.asList("surendra", "alaparthi", "hyderabad", "bangalore", "chennai");
         List<String> res= wordList.stream().filter(w -> w.startsWith("h")).collect(Collectors.toList());
         System.out.println(res);

         System.out.println("===========");

         wordList.stream().map(e -> e.toUpperCase()).collect(Collectors.toList()).forEach(e -> System.out.println(e));

        System.out.println("------------------");

        wordList.stream().map(e -> e.substring(0,1).toUpperCase() + e.substring(1)).collect(Collectors.toList()).forEach(System.out::println);




    }
}

