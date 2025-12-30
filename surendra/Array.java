package surendra;

import java.util.HashMap;
import java.util.Map;

public class Array {
    public static void main(String[] args){
        String [] s = {"abc", "bcd", "abc", "aaa", "aaa", "aaaa"};
        Map<String, Integer> resultmap =  new HashMap<>();
        for(String val : s){
            int count =1;
            if(resultmap.containsKey(val)){
                count++;
                resultmap.put(val,count);

            }else{
                resultmap.put(val, count);
            }
        }

        System.out.println(resultmap);
    }
}
