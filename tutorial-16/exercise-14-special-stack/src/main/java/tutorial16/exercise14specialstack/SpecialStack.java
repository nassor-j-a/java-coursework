package main.java.tutorial16.exercise14specialstack;

public class SpecialStack {

    // Stores all elements.
    private final ArrayStack values;

    // Stores the minimum elements.
    private final ArrayStack minimums;

    // Constructor.
    public SpecialStack(int s) {
        values = new ArrayStack(s);
        minimums = new ArrayStack(s);
    }

    // Push an element onto the SpecialStack.
    public void push(int k) {

        if (isFull()) {
            throw new IllegalStateException("Stack is full.");
        }

        // Push onto the main stack.
        values.push(k);

        // Push onto minimums if it is a new minimum
        // or equal to the current minimum.
        if (minimums.isEmpty() || k <= minimums.top()) {
            minimums.push(k);
        }
    }

    // Remove and return the top element.
    public int pop() {

        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }

        int removed = values.pop();

        // If the removed element was a minimum,
        // remove it from the minimums stack too.
        if (removed == minimums.top()) {
            minimums.pop();
        }

        return removed;
    }

    // Return the current minimum element.
    public int getMin() {

        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }

        return minimums.top();
    }

    // Return the top element without removing it.
    public int top() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }

        return values.top();
    }

    // Check whether the stack is empty.
    public boolean isEmpty() {
        return values.isEmpty();
    }

    // Check whether the stack is full.
    public boolean isFull() {
        return values.isFull();
    }

    // Return the number of elements.
    public int size() {
        return values.size();
    }
}