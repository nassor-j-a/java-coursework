package main.java.tutorial16.exercise11reverseastack;

public class StackReversals {

    // Part (b)(1): Reverse the stack.
    // The original stack is allowed to be destroyed.
    public static ArrayStack reverse1(ArrayStack s) {

        ArrayStack reversed = new ArrayStack(s.size());

        while (!s.isEmpty()) {
            reversed.push(s.pop());
        }

        return reversed;
    }

    // Part (b)(2): Return a reversed stack.
    // Restore the original stack to its initial state.
    public static ArrayStack reverse2(ArrayStack s) {

        ArrayStack reversed = new ArrayStack(s.size());
        ArrayStack temporary = new ArrayStack(s.size());

        // Transfer elements from the original into both stacks.
        while (!s.isEmpty()) {

            int value = s.pop();

            reversed.push(value);
            temporary.push(value);
        }

        // Restore the original stack.
        while (!temporary.isEmpty()) {
            s.push(temporary.pop());
        }

        return reversed;
    }

    // Part (b)(3): Reverse the original stack directly.
    public static void reverse3(ArrayStack s) {

        ArrayStack first = new ArrayStack(s.size());
        ArrayStack second = new ArrayStack(s.size());

        // Transfer original stack into first.
        while (!s.isEmpty()) {
            first.push(s.pop());
        }

        // Transfer first into second.
        while (!first.isEmpty()) {
            second.push(first.pop());
        }

        // Transfer second back into original.
        while (!second.isEmpty()) {
            s.push(second.pop());
        }
    }
}