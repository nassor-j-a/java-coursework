package main.java.tutorial17.exercise08mysetusingarrays;

public class MySet {

    // Maximum number of elements allowed in the set.
    private static final int MAX_SIZE = 100;

    // Array used to store Integer objects.
    private Integer[] elements;

    // Number of elements currently stored.
    private int size;

    // Constructor: creates an empty set.
    public MySet() {
        elements = new Integer[MAX_SIZE];
        size = 0;
    }

    // Returns the number of elements in the set.
    public int cardinality() {
        return size;
    }

    // Inserts an element if it is not already present.
    public void insert(int element) {

        // Do not allow duplicates.
        if (contains(element)) {
            return;
        }

        // Check whether the array is full.
        if (size == MAX_SIZE) {
            throw new IllegalStateException("MySet is full.");
        }

        // Insert the new element at the next available position.
        elements[size] = element;
        size++;
    }

    // Removes a given element from the set.
    public void remove(int element) {

        int index = indexOf(element);

        // If the element does not exist, do nothing.
        if (index == -1) {
            return;
        }

        // Shift all elements after the removed element one position left.
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }

        // Remove the duplicate reference at the end.
        elements[size - 1] = null;

        size--;
    }

    // Checks whether the set contains an element.
    public boolean contains(int element) {
        return indexOf(element) != -1;
    }

    // Replaces x with y.
    public void replace(int x, int y) {

        int xIndex = indexOf(x);

        // If x does not exist, insert y.
        if (xIndex == -1) {
            insert(y);
            return;
        }

        // Replacing an element with itself changes nothing.
        if (x == y) {
            return;
        }

        // Check whether y already exists.
        int yIndex = indexOf(y);

        if (yIndex != -1) {

            // y already exists, so remove x to avoid duplicates.
            remove(x);

        } else {

            // y does not exist, so replace x directly.
            elements[xIndex] = y;
        }
    }

    // Checks whether the set is empty.
    public boolean isEmpty() {
        return size == 0;
    }

    // Private helper method: returns an element's array index.
    // Returns -1 if the element is not found.
    private int indexOf(int element) {

        for (int i = 0; i < size; i++) {

            if (elements[i].intValue() == element) {
                return i;
            }
        }

        return -1;
    }

    // Displays the elements currently in the set.
    @Override
    public String toString() {

        StringBuilder result = new StringBuilder("{");

        for (int i = 0; i < size; i++) {

            result.append(elements[i]);

            if (i < size - 1) {
                result.append(", ");
            }
        }

        result.append("}");

        return result.toString();
    }
}