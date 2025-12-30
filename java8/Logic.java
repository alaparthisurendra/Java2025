package java8;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Logic {

    public static void main(String[] args){
        List<String> stringList = Arrays.asList("surendrai", "asindhu", "shirisha");
        Set<Character>  commomChar = stringList.stream().map(c -> c.chars().mapToObj(o -> (char)o).
                 collect(Collectors.toSet())).reduce((s1, s2) -> {
                     s1.retainAll(s2);

            return s1;
        }).orElse(Collections.emptySet());
        System.out.println(commomChar);
    }
}
