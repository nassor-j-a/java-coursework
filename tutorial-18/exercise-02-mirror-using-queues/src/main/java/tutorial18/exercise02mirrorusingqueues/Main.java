package main.java.tutorial18.exercise02mirrorusingqueues;
import main.java.tutorial18.exercise01reversequeue.Queue;

public class Main {

    public static void main(String[] args) {

        // Create the original queue.
        Queue original = new Queue(10);

        original.enqueue(1);
        original.enqueue(8);
        original.enqueue(15);
        original.enqueue(7);
        original.enqueue(2);

        System.out.println("Original queue:");
        displayQueue(original);

        // Create the mirror image.
        Queue mirrored = QueueMirror.mirror(original);

        System.out.println("\nMirror image:");
        displayQueue(mirrored);

        System.out.println("\nOriginal queue size: " + original.size());
        System.out.println("Mirrored queue size: " + mirrored.size());

        // Test a queue containing one element.
        Queue single = new Queue(5);
        single.enqueue(99);

        Queue singleMirror = QueueMirror.mirror(single);

        System.out.println("\nSingle-element mirror:");
        displayQueue(singleMirror);

        // Test an empty queue.
        Queue empty = new Queue(5);

        Queue emptyMirror = QueueMirror.mirror(empty);

        System.out.println("\nEmpty queue mirror:");
        displayQueue(emptyMirror);
    }

    // Displays a queue while preserving its order.
    public static void displayQueue(Queue queue) {

        int n = queue.size();

        for (int i = 0; i < n; i++) {

            Object element = queue.dequeue();

            System.out.print(element + " ");

            queue.enqueue(element);
        }

        System.out.println();
    }
}