package surendra;

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args){
        int[] res = {30,50,45, 15, 16, 58, 9, 80};

        for(int i=0; i< res.length-1; i++){
            for(int j= i+1; j< res.length-1; j++){
                if(res[i] > res[j]){
                    int temp = res[i];
                    res[i] = res[j];
                    res[j] = temp;
                }
            }
        }

        System.out.println(Arrays.toString(res));

    }
}
