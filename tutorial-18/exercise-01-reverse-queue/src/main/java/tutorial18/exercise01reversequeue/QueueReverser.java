package main.java.tutorial18.exercise01reversequeue;

public class QueueReverser {

    public static void reverse(Queue queue) {

        // Create a temporary stack.
        Stack stack = new Stack(queue.size());

        // Transfer all queue elements into the stack.
        while (!queue.isEmpty()) {

            Object element = queue.dequeue();

            stack.push(element);
        }

        // Transfer all stack elements back into the queue.
        while (!stack.isEmpty()) {

            Object element = stack.pop();

            queue.enqueue(element);
        }
    }
}
