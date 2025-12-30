package java8;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class second {

    public static void main(String[] args){
        List<Integer> list = Arrays.asList(10,20,45,998, 2561, 51660);
        Integer v = list.stream().distinct().sorted(Collections.reverseOrder()).skip(1).findFirst().orElse(0);
        System.out.println(v);
    }
}
