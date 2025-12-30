package Interview;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Alaparthi {

    public static void main(String[] args){
         String s ="abcbdefhabdce";

         Map<Character, Long> characterMap = s.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy( Function.identity(), Collectors.counting()));
         System.out.println(characterMap);

        Long v=  characterMap.values().stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();

         characterMap.entrySet().stream().filter(e -> e.getValue() == v).forEach(
                e -> System.out.println(e.getKey() +" "+e.getValue())
         );

         Character cc = s.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(c ->c, LinkedHashMap::new,
                 Collectors.counting())).entrySet().stream().filter(e -> e.getValue() ==1).map(Map.Entry::getKey).findFirst().orElse(null);

         System.out.println(cc);


        String s1 ="abcbdefhabdce";

        for(int i=0; i<s1.length()-1; i++){
            char w  = s1.charAt(i);
            System.out.println("w: "+w);

            if(s1.indexOf(w) == s1.lastIndexOf(w)){
                System.out.println("First Non rep::"+w);
                break;
            }
        }

    }
}
