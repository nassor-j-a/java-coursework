package main.java.tutorial16.exercise07pancakestacksorting;

public class Main {

    public static void main(String[] args) {

        StackObj stack = new StackObj(5);

        // Push pancakes from bottom to top.
        stack.push(1);
        stack.push(4);
        stack.push(3);
        stack.push(2);
        stack.push(5);

        System.out.println("Original stack:");
        stack.printStack();

        PancakeStackSorting.stackSort(stack);

        System.out.println("Sorted stack:");
        stack.printStack();
    }
}