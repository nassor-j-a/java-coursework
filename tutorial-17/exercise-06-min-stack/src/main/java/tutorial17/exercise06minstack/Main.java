package main.java.tutorial17.exercise06minstack;

public class Main {

    public static void main(String[] args) {

        SpecialStack stack = new SpecialStack();

        // Push elements.
        stack.push(5);
        stack.push(3);
        stack.push(7);
        stack.push(2);
        stack.push(4);

        System.out.println("Stack size: " + stack.size());
        System.out.println("Top element: " + stack.peek());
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

        // Test duplicate minimum values.
        System.out.println("\nTesting duplicate minimum values:");

        stack.push(3);
        stack.push(3);

        System.out.println("Minimum element: " + stack.getMin());

        stack.pop();

        System.out.println("Minimum after popping one 3: "
                + stack.getMin());

        stack.pop();

        System.out.println("Minimum after popping the other 3: "
                + stack.getMin());
    }
}