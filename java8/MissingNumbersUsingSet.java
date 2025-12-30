package java8;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MissingNumbersUsingSet {

    public static void main(String[] args){
        int [] array = {1,2,4,6, 8, 1, 2, 10, 15};

        //System.out.println(IntStream.of(array).sum());

        int maxNum= IntStream.of(array).max().orElse(0);
        System.out.println("MaxNumber in Array:"+ maxNum);

        Set<Integer> set = Arrays.stream(array).boxed().collect(Collectors.toSet());
        System.out.println(set);

        List<Integer> missingNum = IntStream.range(0, maxNum).filter(e -> !set.contains(e)).boxed().collect(Collectors.toList());

       System.out.println("Missing Numbers in Array:"+ missingNum);

    }
}
