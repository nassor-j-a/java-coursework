package main.java.tutorial16.exercise11reverseastack;

public class Main {

    // Creates a stack containing 10, 20, 30, 40.
    private static ArrayStack createStack() {

        ArrayStack stack = new ArrayStack(5);

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        return stack;
    }

    public static void main(String[] args) {

        // Test (a): Internal reversal.
        System.out.println("PART (a): INTERNAL REVERSAL");

        ArrayStack stack1 = createStack();

        System.out.println("Before:");
        stack1.printStack();

        stack1.reverse();

        System.out.println("After:");
        stack1.printStack();


        // Test (b)(1): External reverse1.
        System.out.println("\nPART (b)(1): reverse1()");

        ArrayStack stack2 = createStack();

        System.out.println("Original before:");
        stack2.printStack();

        ArrayStack reversed1 = StackReversals.reverse1(stack2);

        System.out.println("Original after:");
        stack2.printStack();

        System.out.println("Returned reversed stack:");
        reversed1.printStack();


        // Test (b)(2): External reverse2.
        System.out.println("\nPART (b)(2): reverse2()");

        ArrayStack stack3 = createStack();

        System.out.println("Original before:");
        stack3.printStack();

        ArrayStack reversed2 = StackReversals.reverse2(stack3);

        System.out.println("Original after:");
        stack3.printStack();

        System.out.println("Returned reversed stack:");
        reversed2.printStack();


        // Test (b)(3): External reverse3.
        System.out.println("\nPART (b)(3): reverse3()");

        ArrayStack stack4 = createStack();

        System.out.println("Before:");
        stack4.printStack();

        StackReversals.reverse3(stack4);

        System.out.println("After:");
        stack4.printStack();
    }
}
