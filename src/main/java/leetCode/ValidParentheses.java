package leetCode;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class ValidParentheses {
    public boolean isValid(String s) {

        Deque<Character> stack = new ArrayDeque<>();
        Map<Character,Character> parenthesis = new HashMap<>();
        parenthesis.put(')','(');
        parenthesis.put(']','[');
        parenthesis.put('}','{');

        // mas e se a primeira for ) ou ] ou }: já retorna false

        for (int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '['){
                stack.push(s.charAt(i));
            }
            else if(stack.isEmpty()|| parenthesis.get(s.charAt(i)) != stack.pop()) return  false;
        }
        return stack.isEmpty();
    }

    static void main() {
        String s = "()";
        System.out.println(new ValidParentheses().isValid(s));
    }
}
