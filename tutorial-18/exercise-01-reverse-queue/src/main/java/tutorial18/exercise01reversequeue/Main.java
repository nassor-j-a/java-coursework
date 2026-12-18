package main.java.tutorial18.exercise01reversequeue;

public class Main {

    public static void main(String[] args) {

        // Create a queue with capacity 10.
        Queue queue = new Queue(10);

        // Insert elements.
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
        queue.enqueue("D");
        queue.enqueue("E");

        System.out.println("Original queue:");

        displayQueue(queue);

        // Reverse the queue.
        QueueReverser.reverse(queue);

        System.out.println("\nReversed queue:");

        displayQueue(queue);

        System.out.println("\nQueue size: " + queue.size());
        System.out.println("Is queue empty? " + queue.isEmpty());
    }

    // Displays the queue without changing its original order.
    public static void displayQueue(Queue queue) {

        Queue temporary = new Queue(queue.size());

        while (!queue.isEmpty()) {

            Object element = queue.dequeue();

            System.out.print(element + " ");

            temporary.enqueue(element);
        }

        // Restore the original queue.
        while (!temporary.isEmpty()) {

            queue.enqueue(temporary.dequeue());
        }

        System.out.println();
    }
}