package java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class charcount {

    public static void main(String[] args){
        String s = "surendraa";

       Map<Character, Long> charmap =  s.chars().mapToObj(c-> (char) c).
               collect(Collectors.groupingBy(c->c, Collectors.counting()));
        System.out.println(charmap);


        String str = "hello surendra welcome to java hello wolrd";
        Map<String, Long> wordmap = Arrays.stream(str.split(" ")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(wordmap);

        List<Integer> integerList = Arrays.asList(10, 30, 47, 42, 47, 40,29);

        integerList.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().stream().
                collect(Collectors.toList()).forEach(System.out::println);

        System.out.println("==============");

        List<Integer> l1 = Arrays.asList(1,2, 3, 5,6);
        List<Integer> l2 = Arrays.asList(0,9, 8, 5,6);
        l1.stream().filter(l2::contains).collect(Collectors.toList()).forEach(System.out::println);

    }
}
