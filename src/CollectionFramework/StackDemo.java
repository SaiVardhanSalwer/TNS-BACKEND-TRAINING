package CollectionFramework;

import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
        // Create a Stack of Strings
        Stack<String> stack = new Stack<>();

        // Push elements onto the stack
        stack.push("Book");
        stack.push("Notebook");
        stack.push("Pen");
        stack.push("Pencil");

        System.out.println("Stack: " + stack);

        // Peek top element
        System.out.println("Top element (peek): " + stack.peek());

        // Pop element from stack
        System.out.println("Popped element: " + stack.pop());
        System.out.println("After pop: " + stack);

        // Search element (position from top, 1-based index)
        System.out.println("Position of Notebook: " + stack.search("Notebook"));

        // Check if stack is empty
        System.out.println("Is stack empty? " + stack.isEmpty());

        // Iterate through stack
        System.out.println("\nIterating through Stack:");
        for (String item : stack) {
            System.out.println(item);
        }
    }
}

