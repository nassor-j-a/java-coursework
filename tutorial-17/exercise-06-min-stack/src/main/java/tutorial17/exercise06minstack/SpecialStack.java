package main.java.tutorial17.exercise06minstack;

import java.util.Stack;

public class SpecialStack {

    // Stores all stack elements.
    private Stack<Integer> stack;

    // Tracks the minimum elements.
    private Stack<Integer> minStack;

    public SpecialStack() {

        stack = new Stack<>();
        minStack = new Stack<>();
    }

    // Push an element onto the stack.
    public void push(int value) {

        stack.push(value);

        // Store the value if it is a new minimum
        // or equal to the current minimum.
        if (minStack.isEmpty() || value <= minStack.peek()) {

            minStack.push(value);
        }
    }

    // Remove and return the top element.
    public int pop() {

        int removed = stack.pop();

        // If the removed element is the current minimum,
        // remove it from minStack as well.
        if (removed == minStack.peek()) {

            minStack.pop();
        }

        return removed;
    }

    // Return the top element without removing it.
    public int peek() {

        return stack.peek();
    }

    // Return the minimum element.
    public int getMin() {

        return minStack.peek();
    }

    // Check whether the stack is empty.
    public boolean isEmpty() {

        return stack.isEmpty();
    }

    // Return the number of elements.
    public int size() {

        return stack.size();
    }
}