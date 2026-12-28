package main.java.tutorial18.exercise10deque;

public class Main {

    public static void main(String[] args) {

        Deque deque = new Deque(5);

        // Test insertLast()
        System.out.println("Inserting A, B and C at the rear.");

        deque.insertLast("A");
        deque.insertLast("B");
        deque.insertLast("C");

        display(deque);

        // Test removeFirst()
        System.out.println("\nRemoved from front: " + deque.removeFirst());

        display(deque);

        // Test circular insertion at the rear
        System.out.println("\nInserting D and E at the rear.");

        deque.insertLast("D");
        deque.insertLast("E");

        display(deque);

        // Test insertFirst()
        System.out.println("\nInserting Z at the front.");

        deque.insertFirst("Z");

        display(deque);

        // Test peekFront() and peekRear()
        System.out.println("\nFront element: " + deque.peekFront());
        System.out.println("Rear element: " + deque.peekRear());

        // Test size(), isFull() and isEmpty()
        System.out.println("\nCurrent size: " + deque.size());
        System.out.println("Is full? " + deque.isFull());
        System.out.println("Is empty? " + deque.isEmpty());

        // Test removeLast()
        System.out.println("\nRemoved from rear: " + deque.removeLast());

        display(deque);

        // Test removeFirst()
        System.out.println("\nRemoved from front: " + deque.removeFirst());

        display(deque);

        // Remove remaining elements
        System.out.println("\nRemoving remaining elements:");

        while (!deque.isEmpty()) {
            System.out.println("Removed: " + deque.removeFirst());
        }

        // Test empty deque
        System.out.println("\nFinal size: " + deque.size());
        System.out.println("Is empty? " + deque.isEmpty());
        System.out.println("Is full? " + deque.isFull());
    }

    // Display elements without changing their order
    public static void display(Deque deque) {

        int n = deque.size();

        System.out.print("Deque: ");

        for (int i = 0; i < n; i++) {

            Object element = deque.removeFirst();

            System.out.print(element + " ");

            deque.insertLast(element);
        }

        System.out.println();
    }
}