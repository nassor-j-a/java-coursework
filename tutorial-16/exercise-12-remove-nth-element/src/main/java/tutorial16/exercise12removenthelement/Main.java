package main.java.tutorial16.exercise12removenthelement;

public class Main {

    private static ArrayStack createStack() {

        ArrayStack stack = new ArrayStack(10);

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        return stack;
    }

    public static void main(String[] args) {

        // Test 1: Remove the first element from the bottom.
        System.out.println("TEST 1: REMOVE THE BOTTOM ELEMENT");

        ArrayStack stack1 = createStack();

        System.out.println("Before:");
        stack1.printStack();

        RemoveNth.removeNth(stack1, 1);

        System.out.println("After:");
        stack1.printStack();


        // Test 2: Remove the third element from the bottom.
        System.out.println("\nTEST 2: REMOVE A MIDDLE ELEMENT");

        ArrayStack stack2 = createStack();

        System.out.println("Before:");
        stack2.printStack();

        RemoveNth.removeNth(stack2, 3);

        System.out.println("After:");
        stack2.printStack();


        // Test 3: Remove the top element.
        System.out.println("\nTEST 3: REMOVE THE TOP ELEMENT");

        ArrayStack stack3 = createStack();

        System.out.println("Before:");
        stack3.printStack();

        RemoveNth.removeNth(stack3, 5);

        System.out.println("After:");
        stack3.printStack();
    }
}