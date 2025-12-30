package java8;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Nonrepeated {

    public static void main(String[] args){
        List<String> list = Arrays.asList("Surendra", "alaparthi", "hyderabad");

        list.forEach(v -> {
            Character val = v.toLowerCase().chars().mapToObj(c -> (char) c).
                    collect(Collectors.groupingBy(Function.identity(),
                            LinkedHashMap::new, Collectors.counting())).entrySet().stream().filter(e -> e.getValue() ==1).map(Map.Entry::getKey).findFirst().orElse(null);

            System.out.println(val);
        });
    }
}
