package surendra;

public class FinalChar {

    public static void main(String[] args){

         String result = alternateChars("abcd", 3);
         System.out.println("result:"+result);
    }
    public static String alternateChars(String s, int a){
        StringBuilder stringBuilder = new StringBuilder();
        for(int i=0; i<a; i++){
            stringBuilder.append(s);
        }
        String res =  stringBuilder.toString();
        System.out.println("Orginal:"+res);

        while(res.length() > 1){
            StringBuilder sb = new StringBuilder();
             for(int i= 0; i< res.length(); i++){
                 System.out.println("char"+res.charAt(i));
                 if(i%2 == 1){
                     sb.append(res.charAt(i));
                     System.out.println("SSS:"+ sb);
                 }
             }
             res = sb.toString();
        }

        return res;
    }
}
