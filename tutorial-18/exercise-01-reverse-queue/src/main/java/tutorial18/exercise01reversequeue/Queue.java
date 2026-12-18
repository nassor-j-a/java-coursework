package main.java.tutorial18.exercise01reversequeue;

public class Queue {

    private Object[] elements;
    private int front;
    private int rear;
    private int count;

    // Constructor
    public Queue(int s) {
        elements = new Object[s];
        front = 0;
        rear = -1;
        count = 0;
    }

    // Adds an object at the rear of the queue.
    public void enqueue(Object k) {

        if (isFull()) {
            throw new IllegalStateException("Queue is full.");
        }

        rear = (rear + 1) % elements.length;

        elements[rear] = k;

        count++;
    }

    // Removes and returns the front object.
    public Object dequeue() {

        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty.");
        }

        Object value = elements[front];

        elements[front] = null;

        front = (front + 1) % elements.length;

        count--;

        return value;
    }

    // Returns the number of elements.
    public int size() {
        return count;
    }

    // Returns the front array index.
    public int peek() {
        return isEmpty() ? -1 : front;
    }

    // Checks whether the queue is empty.
    public boolean isEmpty() {
        return count == 0;
    }

    // Checks whether the queue is full.
    public boolean isFull() {
        return count == elements.length;
    }
}