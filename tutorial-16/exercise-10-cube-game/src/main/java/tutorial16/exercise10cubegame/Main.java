package main.java.tutorial16.exercise10cubegame;

public class Main {

    public static void main(String[] args) {

        // Test 1: Equal halves.
        ArrayStack stack1 = new ArrayStack(4);

        stack1.push(3);
        stack1.push(9);
        stack1.push(4);
        stack1.push(8);

        System.out.println("Test 1: " + CubeGame.check(stack1));
        System.out.println("Original stack after check:");
        stack1.printStack();

        // Test 2: Unequal halves.
        ArrayStack stack2 = new ArrayStack(4);

        stack2.push(2);
        stack2.push(6);
        stack2.push(3);
        stack2.push(4);

        System.out.println("Test 2: " + CubeGame.check(stack2));
        System.out.println("Original stack after check:");
        stack2.printStack();

        // Test 3: Odd number of elements.
        ArrayStack stack3 = new ArrayStack(5);

        stack3.push(3);
        stack3.push(9);
        stack3.push(5);
        stack3.push(4);
        stack3.push(8);

        System.out.println("Test 3: " + CubeGame.check(stack3));
        System.out.println("Original stack after check:");
        stack3.printStack();
    }
}