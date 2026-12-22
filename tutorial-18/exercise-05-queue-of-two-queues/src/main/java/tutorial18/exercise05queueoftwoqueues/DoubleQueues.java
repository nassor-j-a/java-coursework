package main.java.tutorial18.exercise05queueoftwoqueues;

import main.java.tutorial18.exercise01reversequeue.Queue;

public class DoubleQueues {

    private Queue queue1;
    private Queue queue2;


    // Constructor: both queues have the same capacity.
    public DoubleQueues(int capacity) {

        this(capacity, capacity);
    }


    // Constructor: each queue has its own capacity.
    public DoubleQueues(int capacity1, int capacity2) {

        if (capacity1 <= 0 || capacity2 <= 0) {
            throw new IllegalArgumentException(
                "Queue capacities must be positive."
            );
        }

        queue1 = new Queue(capacity1);
        queue2 = new Queue(capacity2);
    }


    // Adds an object to the first queue.
    public void enqueue1(Object x) {

        if (x == null) {
            throw new IllegalArgumentException(
                "Null elements are not allowed."
            );
        }

        if (queue1.isFull()) {
            throw new IllegalStateException(
                "The first queue is full."
            );
        }

        queue1.enqueue(x);
    }


    // Adds an object to the second queue.
    public void enqueue2(Object x) {

        if (x == null) {
            throw new IllegalArgumentException(
                "Null elements are not allowed."
            );
        }

        if (queue2.isFull()) {
            throw new IllegalStateException(
                "The second queue is full."
            );
        }

        queue2.enqueue(x);
    }


    // Removes and returns an object from the first queue.
    public Object dequeue1() {

        if (queue1.isEmpty()) {
            throw new IllegalStateException(
                "The first queue is empty."
            );
        }

        return queue1.dequeue();
    }


    // Removes and returns an object from the second queue.
    public Object dequeue2() {

        if (queue2.isEmpty()) {
            throw new IllegalStateException(
                "The second queue is empty."
            );
        }

        return queue2.dequeue();
    }


    // Returns the number of elements in the first queue.
    public int size1() {

        return queue1.size();
    }


    // Returns the number of elements in the second queue.
    public int size2() {

        return queue2.size();
    }


    // Checks whether the first queue is empty.
    public boolean isEmpty1() {

        return queue1.isEmpty();
    }


    // Checks whether the second queue is empty.
    public boolean isEmpty2() {

        return queue2.isEmpty();
    }


    // Checks whether the first queue is full.
    public boolean isFull1() {

        return queue1.isFull();
    }


    // Checks whether the second queue is full.
    public boolean isFull2() {

        return queue2.isFull();
    }


    // Returns the total number of objects in both queues.
    public int totalSize() {

        return queue1.size() + queue2.size();
    }


    // Checks whether both queues are empty.
    public boolean areBothEmpty() {

        return queue1.isEmpty() && queue2.isEmpty();
    }


    // Checks whether both queues are full.
    public boolean areBothFull() {

        return queue1.isFull() && queue2.isFull();
    }
}
