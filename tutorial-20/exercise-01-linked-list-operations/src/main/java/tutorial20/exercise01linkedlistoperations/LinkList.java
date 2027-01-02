package main.java.tutorial20.exercise01linkedlistoperations;

public class LinkList {

    private Link head;

    public LinkList() {
        head = null;
    }

    // Insert at the beginning
    public void insertFirst(Object o) {

        Link newLink = new Link(o);

        newLink.next = head;
        head = newLink;
    }

    // Remove and return the first element
    public Object removeFirst() {

        if (isEmpty()) {
            throw new IllegalStateException("List is empty.");
        }

        Object res = head.data;

        head = head.next;

        return res;
    }

    // Return the first element
    public Object getFirst() {

        if (isEmpty()) {
            throw new IllegalStateException("List is empty.");
        }

        return head.data;
    }

    // External iterative implementation of insertLast()
    public void insertLast(Object o) {

        Link newLink = new Link(o);

        // Case 1: Empty list
        if (head == null) {
            head = newLink;
            return;
        }

        // Case 2: Non-empty list
        Link current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newLink;
    }

    // Internal recursive implementation of insertLast()
    public void insertLastRecursive(Object o) {

        Link newLink = new Link(o);

        // Case 1: Empty list
        if (head == null) {
            head = newLink;
            return;
        }

        // Start recursion from the head
        insertLastRecursive(head, newLink);
    }

    // Recursive helper method
    private void insertLastRecursive(Link current, Link newLink) {

        // Base case: We have reached the last node
        if (current.next == null) {
            current.next = newLink;
            return;
        }

        // Recursive case: Move to the next node
        insertLastRecursive(current.next, newLink);
    }

    // External iterative implementation of removeLast()
    public Object removeLast() {

        // Case 1: Empty list
        if (head == null) {
            throw new IllegalStateException("List is empty.");
        }

        // Case 2: Only one node
        if (head.next == null) {

            Object res = head.data;

            head = null;

            return res;
        }

        // Case 3: More than one node
        Link current = head;

        // Stop at the second-last node
        while (current.next.next != null) {
            current = current.next;
        }

        Object res = current.next.data;

        // Disconnect the last node
        current.next = null;

        return res;
    }

    // Return the last element
    public Object getLast() {

        if (isEmpty()) {
            throw new IllegalStateException("List is empty.");
        }

        Link current = head;

        while (current.next != null) {
            current = current.next;
        }

        return current.data;
    }

    // Check whether the list is empty
    public boolean isEmpty() {
        return head == null;
    }

    // Display the linked list
    @Override
    public String toString() {

        if (head == null) {
            return "[ ]";
        }

        String res = "[ " + head.data;

        Link current = head.next;

        while (current != null) {
            res += ", " + current.data;
            current = current.next;
        }

        res += " ]";

        return res;
    }
}
