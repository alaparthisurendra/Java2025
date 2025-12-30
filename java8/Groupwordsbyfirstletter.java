package java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Groupwordsbyfirstletter {

    public static void main(String[] args){

        List<String> words= Arrays.asList("Surendra", "sindhu", "hyderabad", "bharath","bangalore");

        words.stream().map(String::toLowerCase).collect(Collectors.groupingBy(c -> c.charAt(0))).
                forEach((k, v) ->  System.out.println(k +" :"+v)
                );
    }
}
