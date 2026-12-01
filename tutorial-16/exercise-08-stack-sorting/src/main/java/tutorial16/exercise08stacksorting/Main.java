package main.java.tutorial16.exercise08stacksorting;

public class Main {

    public static void main(String[] args) {

        StackObj stack = new StackObj(5);

        // Push elements from bottom to top.
        stack.push(4);
        stack.push(2);
        stack.push(5);
        stack.push(1);
        stack.push(3);

        System.out.println("Original stack:");
        stack.printStack();

        StackSorting.stackSort(stack);

        System.out.println("Sorted stack:");
        stack.printStack();
    }
}