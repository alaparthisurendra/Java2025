package Interview;


import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Stringrev {

    public static void main(String[] args){
        String str = "This is Java";

        String[] res = str.split(" ");

        StringBuilder stringBuilder =  new StringBuilder();

        for(int i= res.length-1;  i>=0 ; i--){
            stringBuilder.append(res[i]);
            if(i !=0){
                stringBuilder.append(" ");
            }
        }
        System.out.println("reverseString: "+ stringBuilder.toString());

        String output = Arrays.asList(str.split(" ")).stream().collect(Collectors.collectingAndThen(
                Collectors.toList(),  list -> {
                    Collections.reverse(list);
                    return String.join(" ", list);
                }
        ));

        System.out.println(output);

    }


}
