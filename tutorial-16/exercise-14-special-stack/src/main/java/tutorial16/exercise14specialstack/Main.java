package main.java.tutorial16.exercise14specialstack;

public class Main {

    public static void main(String[] args) {

        SpecialStack stack = new SpecialStack(10);

        // Push elements.
        stack.push(5);
        stack.push(3);
        stack.push(7);
        stack.push(2);
        stack.push(4);

        System.out.println("Stack size: " + stack.size());
        System.out.println("Top element: " + stack.top());
        System.out.println("Minimum element: " + stack.getMin());

        // Remove 4.
        System.out.println("\nPopped: " + stack.pop());
        System.out.println("Minimum element: " + stack.getMin());

        // Remove 2.
        System.out.println("\nPopped: " + stack.pop());
        System.out.println("Minimum element: " + stack.getMin());

        // Remove 7.
        System.out.println("\nPopped: " + stack.pop());
        System.out.println("Minimum element: " + stack.getMin());

        // Check stack status.
        System.out.println("\nStack size: " + stack.size());
        System.out.println("Is empty? " + stack.isEmpty());
        System.out.println("Is full? " + stack.isFull());
    }
}