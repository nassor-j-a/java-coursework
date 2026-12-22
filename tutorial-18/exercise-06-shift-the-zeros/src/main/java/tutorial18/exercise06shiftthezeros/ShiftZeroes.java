package main.java.tutorial18.exercise06shiftthezeros;

import main.java.tutorial18.exercise01reversequeue.Queue;
import main.java.tutorial18.exercise01reversequeue.Stack;

public class ShiftZeroes {

    public static void shiftZeroes(Queue q) {

        if (q == null) {
            throw new IllegalArgumentException("Queue cannot be null.");
        }

        // Store the original number of elements.
        int n = q.size();

        // Temporary queue for non-zero elements.
        Queue nonZeroes = new Queue(Math.max(1, n));

        // Temporary stack for zeroes.
        Stack zeroes = new Stack(Math.max(1, n));

        // Process exactly the original number of elements.
        for (int i = 0; i < n; i++) {

            Object element = q.dequeue();

            if (!(element instanceof Integer)) {
                throw new IllegalArgumentException(
                    "Queue must contain Integer objects."
                );
            }

            int value = (Integer) element;

            if (value == 0) {

                // Store zero in the stack.
                zeroes.push(element);

            } else {

                // Preserve the order of non-zero elements.
                nonZeroes.enqueue(element);
            }
        }

        // Move non-zero elements back into the original queue.
        while (!nonZeroes.isEmpty()) {

            q.enqueue(nonZeroes.dequeue());
        }

        // Move all zeroes to the rear.
        while (!zeroes.isEmpty()) {

            q.enqueue(zeroes.pop());
        }
    }
}
