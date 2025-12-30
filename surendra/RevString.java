package surendra;

import static java.util.Collections.reverse;

public class RevString {

    public static void main(String[] args){
        String s = "abc";
        System.out.println(reverseString(s));
    }

    public static String reverseString(String s){
        if(s.length() <= 1 || s == null){
            return s;
        }
        return reverseString(s.substring(1)) + s.charAt(0);  // bc + a
        //c +b +a

    }
}
