package main.java.tutorial18.exercise07everythirdelement;

import main.java.tutorial18.exercise01reversequeue.Queue;

public class Main {

    public static void main(String[] args) {

        // Test 1: Five elements.
        Queue q1 = new Queue(5);

        q1.enqueue(1);
        q1.enqueue(2);
        q1.enqueue(3);
        q1.enqueue(4);
        q1.enqueue(5);

        System.out.println("Original queue:");
        displayQueue(q1);

        Queue result1 = EveryThirdElement.everyThird(q1);

        System.out.println("Every third element in reverse:");
        displayQueue(result1);

        System.out.println("Original queue after method call:");
        displayQueue(q1);


        // Test 2: Ten elements.
        Queue q2 = new Queue(10);

        for (int i = 1; i <= 10; i++) {
            q2.enqueue(i);
        }

        System.out.println("\nOriginal queue:");
        displayQueue(q2);

        Queue result2 = EveryThirdElement.everyThird(q2);

        System.out.println("Every third element in reverse:");
        displayQueue(result2);


        // Test 3: Fewer than three elements.
        Queue q3 = new Queue(2);

        q3.enqueue(15);
        q3.enqueue(20);

        System.out.println("\nQueue with two elements:");
        displayQueue(q3);

        Queue result3 = EveryThirdElement.everyThird(q3);

        System.out.println("Result:");
        displayQueue(result3);


        // Test 4: Empty queue.
        Queue q4 = new Queue(5);

        System.out.println("\nEmpty queue:");

        Queue result4 = EveryThirdElement.everyThird(q4);

        System.out.println("Result:");
        displayQueue(result4);
    }


    // Displays a queue without changing its order.
    public static void displayQueue(Queue q) {

        int n = q.size();

        for (int i = 0; i < n; i++) {

            Object element = q.dequeue();

            System.out.print(element + " ");

            q.enqueue(element);
        }

        System.out.println();
    }
}
