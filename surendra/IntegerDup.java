package surendra;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class IntegerDup {
    
    public static void main(String[] args){
        int[] val = {1,2,3,4,5,1,2,3};
        IntegerDup i =  new IntegerDup();
        System.out.println(i.fecthDuplicate(val));
    }

    private Set<Integer> fecthDuplicate(int[] val) {
        Set<Integer> hashSet = new HashSet<>();
         return Arrays.stream(val).boxed().filter(n -> !hashSet.add(n)).collect(Collectors.toSet());
    }

}
