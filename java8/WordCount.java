package java8;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class WordCount {
    public static void main(String[] args){
        List<String> list = Arrays.asList("india", "Surendra", "alaparthi", "hyderabad");

        list.stream().collect(Collectors.toMap(e -> e, String::length)).forEach((k, v) ->
                System.out.println(k +": "+v)
                );

        Set<Character> distinct = list.stream().flatMap(s -> s.chars().
                mapToObj(c -> (char) c)).collect(Collectors.toSet());

        System.out.println(distinct);
    }
}
