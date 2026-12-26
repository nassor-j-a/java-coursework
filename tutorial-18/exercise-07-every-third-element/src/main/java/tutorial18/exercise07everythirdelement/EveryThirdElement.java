package main.java.tutorial18.exercise07everythirdelement;

import main.java.tutorial18.exercise01reversequeue.Queue;
import main.java.tutorial18.exercise01reversequeue.Stack;

public class EveryThirdElement {

    public static Queue everyThird(Queue q) {

        if (q == null) {
            throw new IllegalArgumentException("Queue cannot be null.");
        }

        int n = q.size();

        // Stack used to reverse the queue.
        Stack reverseStack = new Stack(Math.max(1, n));

        // Stack used to restore the original queue.
        Stack restoreStack = new Stack(Math.max(1, n));

        // Queue containing the selected elements.
        Queue result = new Queue(Math.max(1, (n + 2) / 3));

        // Step 1: Transfer all elements into the first stack.
        for (int i = 0; i < n; i++) {
            reverseStack.push(q.dequeue());
        }

        // Step 2: Process elements starting from the rear.
        int position = 1;

        while (!reverseStack.isEmpty()) {

            Object element = reverseStack.pop();

            // Select positions 1, 4, 7, 10, ...
            if (position % 3 == 1) {
                result.enqueue(element);
            }

            // Preserve the original queue's elements.
            restoreStack.push(element);

            position++;
        }

        // Step 3: Restore the original queue.
        while (!restoreStack.isEmpty()) {
            q.enqueue(restoreStack.pop());
        }

        return result;
    }
}