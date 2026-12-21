package main.java.tutorial18.exercise04queueusingstacks;

public class Main {

    public static void main(String[] args) {

        QueueUsingStacks queue = new QueueUsingStacks(5);

        // Test enqueue.
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        System.out.println("Queue size: " + queue.size());
        System.out.println("Queue empty: " + queue.isEmpty());

        // Test peek.
        System.out.println("Front element: " + queue.peek());

        // Test dequeue.
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());

        // Add more elements.
        queue.enqueue("D");
        queue.enqueue("E");

        System.out.println("Queue size: " + queue.size());
        System.out.println("Front element: " + queue.peek());

        // Remove remaining elements.
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());

        System.out.println("Queue empty: " + queue.isEmpty());
    }
}