package Assignment2;

import java.util.Stack;

public class StackTasks {

    // Question 1: Write a function to reverse a string using Stack.
    public static String reverseString(String str) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }

        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        return reversed.toString();
    }

    // Question 2: Write a function to sort a stack using only another Stack.
    public static Stack<Integer> sortStack(Stack<Integer> input) {
        Stack<Integer> tempStack = new Stack<>();

        while (!input.isEmpty()) {
            int current = input.pop();

            while (!tempStack.isEmpty() && tempStack.peek() > current) {
                input.push(tempStack.pop());
            }
            tempStack.push(current);
        }
        return tempStack; // أصغر عنصر في الأعلى (أو اعكسيها إذا تبغين تنازلي)
    }

    public static void main(String[] args) {
        // Q1
        String text = "hello";
        System.out.println("Q1 Reversed String: " + reverseString(text));

        // Q2
        Stack<Integer> s = new Stack<>();
        s.push(34);
        s.push(3);
        s.push(31);
        s.push(98);
        s.push(92);
        s.push(23);

        Stack<Integer> sorted = sortStack(s);
        System.out.println("Q2 Sorted Stack (top to bottom): " + sorted);
    }
}