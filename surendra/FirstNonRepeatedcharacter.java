package surendra;

public class FirstNonRepeatedcharacter {

    public static void main(String[] args){
        String s = "surendruas";
        System.out.println(findFirstnonrepeated(s));
    }

    private static Character findFirstnonrepeated(String s) {
        for(int i= 0;  i< s.length(); i++){
            char c = s.charAt(i);
            System.out.println("i Value "+i);
            System.out.println("alaparthi:"+s.indexOf(c));
            System.out.println("surendra:"+s.lastIndexOf(c));
            if(s.indexOf(c) == s.lastIndexOf(c)){
                System.out.println("i"+ " " + s.indexOf(c));
                System.out.println("i"+ " " +s.lastIndexOf(c));
                return c;
            }
        }
        return null;
    }
}
