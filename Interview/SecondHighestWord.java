package Interview;

import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SecondHighestWord {

    public static void main(String[] args){
        String s = "hello hello hello sure sur hen sun gun sun";

        Map<String, Long> map = Stream.of(s.split(" ")).
                collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println(map);

        System.out.println(map.values().stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get());

        System.out.println(map.entrySet().stream().sorted(Map.Entry.<String, Long>comparingByValue().reversed()).skip(1).findFirst().get());

    }
}
