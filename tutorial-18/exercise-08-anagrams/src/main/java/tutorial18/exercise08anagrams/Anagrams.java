package main.java.tutorial18.exercise08anagrams;

import main.java.tutorial18.exercise01reversequeue.Queue;

public class Anagrams {

    public static boolean anagrams(String a, String b) {

        // Handle null inputs.
        if (a == null || b == null) {
            return false;
        }

        // Strings with different lengths cannot be anagrams.
        if (a.length() != b.length()) {
            return false;
        }

        int n = a.length();

        // Create two queues.
        Queue queueA = new Queue(Math.max(1, n));
        Queue queueB = new Queue(Math.max(1, n));

        // Insert every character of the first string.
        for (int i = 0; i < n; i++) {
            queueA.enqueue(a.charAt(i));
        }

        // Insert every character of the second string.
        for (int i = 0; i < n; i++) {
            queueB.enqueue(b.charAt(i));
        }

        // Process every character in the first queue.
        while (!queueA.isEmpty()) {

            // Remove the current character from queue A.
            Character current = (Character) queueA.dequeue();

            boolean found = false;

            // Check every remaining character in queue B.
            int rotations = queueB.size();

            for (int i = 0; i < rotations; i++) {

                Character candidate = (Character) queueB.dequeue();

                if (current.equals(candidate)) {

                    // A match was found.
                    // Do not put the matched character back.
                    found = true;
                    break;

                } else {

                    // No match yet. Rotate the character to the rear.
                    queueB.enqueue(candidate);
                }
            }

            // No matching character was found.
            if (!found) {
                return false;
            }
        }

        // Both queues should now be empty.
        return queueB.isEmpty();
    }
}
