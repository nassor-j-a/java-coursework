package main.java.tutorial18.exercise01reversequeue;

public class Stack {

    private Object[] elements;
    private int top;

    // Constructor
    public Stack(int s) {
        elements = new Object[s];
        top = -1;
    }

    // Pushes an object onto the stack.
    public void push(Object k) {

        if (isFull()) {
            throw new IllegalStateException("Stack is full.");
        }

        top++;
        elements[top] = k;
    }

    // Removes and returns the top object.
    public Object pop() {

        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }

        Object value = elements[top];

        elements[top] = null;
        top--;

        return value;
    }

    // Returns the number of elements.
    public int size() {
        return top + 1;
    }

    // Returns the top array index.
    public int top() {
        return top;
    }

    // Checks whether the stack is empty.
    public boolean isEmpty() {
        return top == -1;
    }

    // Checks whether the stack is full.
    public boolean isFull() {
        return top == elements.length - 1;
    }
}