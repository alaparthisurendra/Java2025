package java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PrimeNum {

    public static void main(String[] args){

        String[] s = {"1", "2", "3", "4", "5", "7", "9", "10","11"};
        List<Integer> list = Arrays.stream(s).toList().stream().map(Integer::parseInt).collect(Collectors.toList());

        Map<Boolean, List<Integer>> map = list.stream().collect(Collectors.groupingBy(val -> val % 2 == 0));

        System.out.println(map.get(true));

        int sum = list.stream().collect(Collectors.reducing(100, (a, b) -> a+b));
        System.out.println(sum);

        List<String> nameList = Arrays.asList("Surendra", "alaparthi", "hyderabad");
        String result =  nameList.stream().collect(Collectors.reducing("", (a, b) -> a +","+b));
        System.out.println(result);
        String r = nameList.stream().collect(Collectors.joining(","));
        System.out.println(r);

    }
}
