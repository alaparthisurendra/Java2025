package java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class groupingby {

    public static void main(String[] args){

        List<String> words = Arrays.asList("Apple","banana", "orange", "kiwi", "pomo", "graphes",
                "guava", "pineapple", "plum");

        Map<Integer, List<String>> map = words.stream().collect(Collectors.groupingBy(String::length));

        System.out.println(map);

        map.forEach((len, word) ->
                System.out.println(len+": "+ word)
                );


        Map<Integer, Long>  wordMap = words.stream().collect(Collectors.groupingBy(String::length, Collectors.counting()));

        wordMap.forEach((s, v)-> System.out.println(s +": "+v)
                );

        System.out.println("================");
        TreeMap<Integer, List<String>> sortrdMap = words.stream().collect(Collectors.groupingBy(String::length, TreeMap::new, Collectors.toList()));

        System.out.println(sortrdMap);
    }
}
