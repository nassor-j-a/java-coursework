package main.java.tutorial16.exercise15stackinsertionsort;

public class Main {

    public static void main(String[] args) {

        ObjectStack stack = new ObjectStack(5);

        // Push elements from bottom to top.
        stack.push(5);
        stack.push(3);
        stack.push(7);
        stack.push(2);
        stack.push(4);

        System.out.println("Original stack (top to bottom):");
        System.out.println("4, 2, 7, 3, 5");

        // Sort the stack.
        StackSorting.stackSort(stack);

        System.out.println("\nSorted stack (top to bottom):");

        // Pop and display the sorted elements.
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }
    }
}