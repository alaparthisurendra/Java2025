package surendra;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringLogic {

    public static void main(String[] args) {
        String s = "absasbsbakkx";

       // s.chars().mapToObj(v -> (char) v).distinct().collect(Collectors.toList()).forEach(System.out::println);

        String res = s.chars().mapToObj(w -> (char) w).distinct().collect(Collectors.
                collectingAndThen(Collectors.toList(), l -> {
                            Collections.reverse(l);
                            return l.stream().map(String::valueOf).collect(Collectors.joining());
                        }
                ));

        System.out.println("result:"+res);


        String str = s.chars().mapToObj(c -> String.valueOf((char)c)).distinct().reduce("", (a, b) -> b + a);
        System.out.println("str:"+str);

        Integer s1 = Stream.of(10,25,450, 10).sorted().reduce(0, (a, b) -> a + b);
        System.out.println(s1);

    }
}