package Webdirekt;

import java.util.Stack;

public class ReverseUsingStack {

    public static void main(String[] args) {
        String str = "java";
        Stack<Character> stack = new Stack<>();

        str.chars().forEach(c -> stack.push((char)c));

        print(stack);
    }

    static void print(Stack<Character> stack){
        if (stack.isEmpty())
            return;

            System.out.print(stack.pop());
            print(stack);

    }
}
