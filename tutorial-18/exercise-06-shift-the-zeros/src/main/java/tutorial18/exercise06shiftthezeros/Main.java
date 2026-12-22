package main.java.tutorial18.exercise06shiftthezeros;

import main.java.tutorial18.exercise01reversequeue.Queue;

public class Main {

    public static void main(String[] args) {

        Queue q = new Queue(10);

        // Insert the original elements.
        q.enqueue(5);
        q.enqueue(0);
        q.enqueue(1);
        q.enqueue(4);
        q.enqueue(3);
        q.enqueue(0);
        q.enqueue(0);
        q.enqueue(6);
        q.enqueue(1);
        q.enqueue(0);

        System.out.println("Original queue:");
        displayQueue(q);

        // Shift all zeroes to the rear.
        ShiftZeroes.shiftZeroes(q);

        System.out.println("\nQueue after shifting zeroes:");
        displayQueue(q);

        System.out.println("\nQueue size: " + q.size());
        System.out.println("Queue empty: " + q.isEmpty());


        // Test a queue containing no zeroes.
        Queue q2 = new Queue(5);

        q2.enqueue(2);
        q2.enqueue(4);
        q2.enqueue(6);

        System.out.println("\nQueue without zeroes:");
        displayQueue(q2);

        ShiftZeroes.shiftZeroes(q2);

        System.out.println("After shifting:");
        displayQueue(q2);


        // Test a queue containing only zeroes.
        Queue q3 = new Queue(4);

        q3.enqueue(0);
        q3.enqueue(0);
        q3.enqueue(0);

        System.out.println("\nQueue containing only zeroes:");
        displayQueue(q3);

        ShiftZeroes.shiftZeroes(q3);

        System.out.println("After shifting:");
        displayQueue(q3);


        // Test an empty queue.
        Queue q4 = new Queue(5);

        System.out.println("\nEmpty queue:");

        ShiftZeroes.shiftZeroes(q4);

        displayQueue(q4);
    }


    // Displays the queue without changing its original order.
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