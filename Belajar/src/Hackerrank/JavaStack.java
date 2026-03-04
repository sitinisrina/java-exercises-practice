package Hackerrank;

import java.util.*;

class JavaStack{
    
    public static void main(String[] argh) {
        Scanner sc = new Scanner(System.in);
        
        while (sc.hasNext()) {
            String input = sc.next();
            System.out.println(isBalanced(input));
        }
        
        sc.close();
    }
    
    public static boolean isBalanced(String input) {
        Stack<Character> stack = new Stack<>();
        for (char bracket : input.toCharArray()) {
            if (bracket == '{' || bracket == '[' || bracket == '(') {
                stack.push(bracket);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (bracket == '}' && top != '{') {
                    return false;
                }
                if (bracket == ']' && top != '[') {
                    return false;
                }
                if (bracket == ')' && top != '(') {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
