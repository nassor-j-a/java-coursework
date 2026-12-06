package main.java.tutorial16.exercise12removenthelement;

public class RemoveNth {

    public static void removeNth(ArrayStack s, int n) {

        // Count the elements above the target.
        int elementsAbove = s.size() - n;

        // Temporary stack for the elements above the target.
        ArrayStack temporary = new ArrayStack(elementsAbove);

        // Move the elements above the target into temporary.
        for (int i = 0; i < elementsAbove; i++) {
            temporary.push(s.pop());
        }

        // Remove the target element.
        s.pop();

        // Restore the remaining elements.
        while (!temporary.isEmpty()) {
            s.push(temporary.pop());
        }
    }
}