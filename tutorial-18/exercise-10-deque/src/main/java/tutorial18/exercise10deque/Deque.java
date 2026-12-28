package main.java.tutorial18.exercise10deque;

import java.util.NoSuchElementException;

public class Deque {

    private Object[] elements;
    private int front;
    private int size;

    // Constructor
    public Deque(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }

        elements = new Object[capacity];
        front = 0;
        size = 0;
    }

    // Insert an element at the front
    public void insertFirst(Object o) {
        if (isFull()) {
            throw new IllegalStateException("Deque is full.");
        }

        front = (front - 1 + elements.length) % elements.length;
        elements[front] = o;
        size++;
    }

    // Insert an element at the rear
    public void insertLast(Object o) {
        if (isFull()) {
            throw new IllegalStateException("Deque is full.");
        }

        int rear = (front + size) % elements.length;
        elements[rear] = o;
        size++;
    }

    // Remove and return the front element
    public Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("Deque is empty.");
        }

        Object removed = elements[front];

        elements[front] = null;
        front = (front + 1) % elements.length;
        size--;

        return removed;
    }

    // Remove and return the rear element
    public Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("Deque is empty.");
        }

        int rear = (front + size - 1) % elements.length;

        Object removed = elements[rear];

        elements[rear] = null;
        size--;

        return removed;
    }

    // Return the front element without removing it
    public Object peekFront() {
        if (isEmpty()) {
            throw new NoSuchElementException("Deque is empty.");
        }

        return elements[front];
    }

    // Return the rear element without removing it
    public Object peekRear() {
        if (isEmpty()) {
            throw new NoSuchElementException("Deque is empty.");
        }

        int rear = (front + size - 1) % elements.length;

        return elements[rear];
    }

    // Check whether the deque is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Check whether the deque is full
    public boolean isFull() {
        return size == elements.length;
    }

    // Return the number of elements
    public int size() {
        return size;
    }
}