package main.java.tutorial18.exercise02mirrorusingqueues;
import main.java.tutorial18.exercise01reversequeue.Queue;

public class QueueMirror {

    public static Queue mirror(Queue original) {

        // Store the original number of elements.
        int n = original.size();

        // Create a queue to preserve the original sequence.
        Queue originalCopy = new Queue(Math.max(1, n));

        // Create the result queue.
        // It needs space for twice the original number of elements.
        Queue result = new Queue(Math.max(1, 2 * n));

        // Step 1: Copy the original queue while restoring it.
        for (int i = 0; i < n; i++) {

            Object element = original.dequeue();

            originalCopy.enqueue(element);

            original.enqueue(element);
        }

        // Step 2: Extract elements from the original queue in reverse order.
        int remaining = n;

        while (remaining > 0) {

            // Move the first remaining-1 elements to the rear.
            for (int i = 0; i < remaining - 1; i++) {

                Object element = original.dequeue();

                original.enqueue(element);
            }

            // The last original element is now at the front.
            Object element = original.dequeue();

            // Add it to the result.
            result.enqueue(element);

            remaining--;
        }

        // Step 3: Append the original sequence.
        while (!originalCopy.isEmpty()) {

            result.enqueue(originalCopy.dequeue());
        }

        // Step 4: Return the mirrored queue.
        return result;
    }
}