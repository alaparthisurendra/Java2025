package surendra;

import java.util.Arrays;
import java.util.Stack;
import java.util.stream.Stream;

public class Interview {

    public static void main(String[] args) {
        // String input1= "{[()]}";//correct order
        System.out.println(validateString("{[()]}"));
        System.out.println(validateString("[]{"));

    }

    public static Boolean validateString(String s) {
        Stack<Character> characterStack = new Stack<>();

        for (Character c : s.toCharArray()) {
            if (c == '{' || c == '(' || c == '[')  {
                characterStack.push(c);
            } else {
                if (characterStack.isEmpty()) return false;
                    char open = characterStack.pop();
                    if ((c == ')' && open != 'c') || (c == '}' && open != '}') || (c == ']' && open != ']')) {
                        return false;
                    }
                }
            }
            return false;
        }
    }
