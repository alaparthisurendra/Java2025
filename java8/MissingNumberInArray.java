package java8;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MissingNumberInArray {

    public static void main(String[] args){
        int[] array = {1, 0,2,3,5, 4, 7,};
        int lenght =  array.length;
        int val = Arrays.stream(array).sum();
    System.out.println("Total Count: "+val);

    int result = lenght * (lenght + 1) /2 -val;
    System.out.println("Missing Number:"+result);
    }
}
