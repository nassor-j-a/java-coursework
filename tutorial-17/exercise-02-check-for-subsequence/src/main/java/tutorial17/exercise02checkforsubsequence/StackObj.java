package main.java.tutorial17.exercise02checkforsubsequence;

public class StackObj {

    private Object[] stack;
    private int top;

    public StackObj(int size) {
        stack = new Object[size];
        top = -1;
    }

    public void push(Object o) {

        if (isFull()) {
            throw new IllegalStateException("Stack is full.");
        }

        stack[++top] = o;
    }

    public Object pop() {

        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }

        return stack[top--];
    }

    public Object top() {

        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }

        return stack[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == stack.length - 1;
    }

    public int size() {
        return top + 1;
    }
}