package main.java.tutorial18.exercise04queueusingstacks;

import main.java.tutorial18.exercise01reversequeue.Stack;

public class QueueUsingStacks {

    private Stack inputStack;
    private Stack outputStack;
    private int capacity;


    // Constructor
    public QueueUsingStacks(int capacity) {

        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }

        this.capacity = capacity;

        inputStack = new Stack(capacity);
        outputStack = new Stack(capacity);
    }


    // Adds an element to the rear of the queue.
    public void enqueue(Object element) {

        if (isFull()) {
            throw new IllegalStateException("Queue is full.");
        }

        inputStack.push(element);
    }


    // Removes and returns the front element.
    public Object dequeue() {

        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty.");
        }

        transferIfNeeded();

        return outputStack.pop();
    }


    // Returns the front element without removing it.
    public Object peek() {

        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty.");
        }

        transferIfNeeded();

        // The Stack class has no method to return its top element.
        // Pop and immediately push the element back.
        Object front = outputStack.pop();

        outputStack.push(front);

        return front;
    }


    // Transfers elements only when outputStack is empty.
    private void transferIfNeeded() {

        if (outputStack.isEmpty()) {

            while (!inputStack.isEmpty()) {

                Object element = inputStack.pop();

                outputStack.push(element);
            }
        }
    }


    // Returns the number of elements in the queue.
    public int size() {

        return inputStack.size() + outputStack.size();
    }


    // Checks whether the queue is empty.
    public boolean isEmpty() {

        return inputStack.isEmpty() && outputStack.isEmpty();
    }


    // Checks whether the queue has reached its capacity.
    public boolean isFull() {

        return size() == capacity;
    }
}
