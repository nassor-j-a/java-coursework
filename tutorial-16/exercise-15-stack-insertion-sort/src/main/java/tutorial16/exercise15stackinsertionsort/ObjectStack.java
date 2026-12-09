package main.java.tutorial16.exercise15stackinsertionsort;

public class ObjectStack {

    private Object[] stack;
    private int top;

    public ObjectStack(int maxSize) {
        stack = new Object[maxSize];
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