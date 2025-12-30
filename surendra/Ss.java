package surendra;

public class Ss {

        public static void main(String[] args) {
            String str = "Hello";
            System.out.println("Original String: " + str);
            str.concat(" World");

            System.out.println("After concat (String): " + str); //Result ??  Hello
            str = str.concat(" World");

            System.out.println("After reassignment (String): " + str); //Result ??  Hello World

            StringBuffer sb = new StringBuffer("Hello");

            System.out.println("\nOriginal StringBuffer: " + sb);
            sb.append(" World"); // This modifies the original object
            System.out.println("After append (StringBuffer): " + sb); //Result ?? Hello World
        }
}
