package surendra;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharCount {

    public static void main(String[] args){
        String s = "asdcbcds";
        Map<Character, Long> cMap = s.chars().mapToObj(w -> (char)w).collect(Collectors.groupingBy(Function.identity(),
                Collectors.counting()));

        System.out.println("cmap:"+cMap);

        List<String> slist = Arrays.asList("surendra", "alaparthi", "chowdaryyyy");
        String s1 = slist.stream().max(Comparator.comparingInt(String::length)).orElse("");

        System.out.println(s1);

        System.out.println("sss:"+slist.stream().collect(Collectors.maxBy(Comparator.comparingInt(String::length))));

        String ss  = "java is a  Programming   language";

        String res= Arrays.stream(ss.trim().split("\\s+")).max(Comparator.comparingInt(String::length)).orElse("");
        System.out.println("res:"+res);

        ss.chars().mapToObj(a  -> String.valueOf(a)).collect(Collectors.joining());
    }
}
