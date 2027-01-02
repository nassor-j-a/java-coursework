package main.java.tutorial20.exercise01linkedlistoperations;

public class Main {

    public static void main(String[] args) {

        LinkList list = new LinkList();

        // Test an empty list
        System.out.println("INITIAL LIST");
        System.out.println(list);
        System.out.println("Is empty? " + list.isEmpty());

        // Test insertFirst()
        System.out.println("\nINSERT FIRST");

        list.insertFirst(20);
        list.insertFirst(10);

        System.out.println(list);

        // Test iterative insertLast()
        System.out.println("\nITERATIVE INSERT LAST");

        list.insertLast(30);
        list.insertLast(40);

        System.out.println(list);

        // Test recursive insertLast()
        System.out.println("\nRECURSIVE INSERT LAST");

        list.insertLastRecursive(50);
        list.insertLastRecursive(60);

        System.out.println(list);

        // Test getFirst() and getLast()
        System.out.println("\nFIRST AND LAST ELEMENTS");

        System.out.println("First: " + list.getFirst());
        System.out.println("Last: " + list.getLast());

        // Test removeLast()
        System.out.println("\nREMOVE LAST");

        System.out.println("Removed: " + list.removeLast());
        System.out.println("List: " + list);

        System.out.println("Removed: " + list.removeLast());
        System.out.println("List: " + list);

        // Test removeFirst()
        System.out.println("\nREMOVE FIRST");

        System.out.println("Removed: " + list.removeFirst());
        System.out.println("List: " + list);

        // Test removing the final remaining node
        System.out.println("\nREMOVE REMAINING ELEMENTS");

        while (!list.isEmpty()) {
            System.out.println("Removed: " + list.removeLast());
        }

        System.out.println("Final list: " + list);
        System.out.println("Is empty? " + list.isEmpty());

        // Test removing from an empty list
        System.out.println("\nREMOVE FROM EMPTY LIST");

        try {
            list.removeLast();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}