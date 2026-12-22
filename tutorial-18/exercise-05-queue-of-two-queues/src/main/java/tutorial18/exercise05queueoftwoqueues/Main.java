package main.java.tutorial18.exercise05queueoftwoqueues;

public class Main {

    public static void main(String[] args) {

        DoubleQueues queues = new DoubleQueues(3, 2);

        // Add elements to the first queue.
        queues.enqueue1("Apple");
        queues.enqueue1("Banana");

        // Add elements to the second queue.
        queues.enqueue2(100);
        queues.enqueue2(200);

        System.out.println("First queue size: " + queues.size1());
        System.out.println("Second queue size: " + queues.size2());
        System.out.println("Total size: " + queues.totalSize());

        System.out.println();

        // Remove from the first queue.
        System.out.println("Removed from first queue: "
                + queues.dequeue1());

        // Add another element to the first queue.
        queues.enqueue1("Orange");

        // Remove from the second queue.
        System.out.println("Removed from second queue: "
                + queues.dequeue2());

        System.out.println();

        // Check the remaining elements.
        System.out.println("First queue remaining:");

        while (!queues.isEmpty1()) {
            System.out.println(queues.dequeue1());
        }

        System.out.println("Second queue remaining:");

        while (!queues.isEmpty2()) {
            System.out.println(queues.dequeue2());
        }

        System.out.println();

        // Check empty conditions.
        System.out.println("First queue empty: "
                + queues.isEmpty1());

        System.out.println("Second queue empty: "
                + queues.isEmpty2());

        System.out.println("Both queues empty: "
                + queues.areBothEmpty());

        System.out.println();

        // Test an attempt to dequeue from an empty queue.
        try {
            queues.dequeue1();
        } catch (IllegalStateException e) {
            System.out.println("Empty queue test: " + e.getMessage());
        }

        // Fill the first queue.
        queues.enqueue1("One");
        queues.enqueue1("Two");
        queues.enqueue1("Three");

        System.out.println();

        System.out.println("First queue full: "
                + queues.isFull1());

        // Test an attempt to enqueue into a full queue.
        try {
            queues.enqueue1("Four");
        } catch (IllegalStateException e) {
            System.out.println("Full queue test: " + e.getMessage());
        }
    }
}
