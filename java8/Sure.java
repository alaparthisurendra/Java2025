package java8;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Sure {

    public static void main(String[] args){
        Map<String, List<String>> map = new HashMap<>();

        List<String> lt = List.of("Surendra","Alaparthi","CTS");

        List<String> lt1 = List.of("RRR","SP","AV");

        map.put("1",lt);
        map.put("2",lt1);


        map.keySet().stream().collect(Collectors.toList()).forEach(System.out::println);
        map.values().stream().flatMap(List::stream).collect(Collectors.toList()).forEach(e -> System.out.println(e));
       Boolean ans =  map.values().stream().anyMatch(s -> s.contains("RRR"));
       System.out.println(ans);

       String s = String.valueOf(map.entrySet().stream().filter(k -> k.getValue().contains("RRR")).map(Map.Entry::getValue).findFirst());
       System.out.println(s);


       Boolean b = map.values().stream().flatMap(List::stream).anyMatch(v -> v.equals("RRR"));
       System.out.println("b:"+b);

        //

     // System.out.println(map.entrySet().stream().map(v -> v.getValue()).filter(f  -> f.contains("RRR")).collect(Collectors.toSet()));


      map.entrySet().stream().map(e -> e.getValue()).collect(Collectors.toList()).forEach(e -> System.out.println(e));
    }
}
