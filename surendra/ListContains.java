package surendra;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ListContains {

    public static void main(String[] args){
        List<String> list = Arrays.asList("surendra", "alaparthi", "hyd");
        List<String> list1 = Arrays.asList("Hyd", "Surendra", "chowdary");

        list.stream().filter(list1::contains).collect(Collectors.toList()).forEach(System.out::println);
    }
}
