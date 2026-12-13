package main.java.tutorial17.exercise05duplicatingstackelements;

import main.java.tutorial17.exercise02checkforsubsequence.StackObj;

public class StackDuplicator {

    public static StackObj createDuplicates(
            StackObj strings, StackObj integers) {

        if (strings == null || integers == null) {
            throw new IllegalArgumentException("Stacks cannot be null.");
        }

        if (strings.size() != integers.size()) {
            throw new IllegalArgumentException(
                    "Both stacks must have equal sizes.");
        }

        // Temporary stacks.
        StackObj tempStrings = new StackObj(strings.size());
        StackObj tempIntegers = new StackObj(integers.size());

        int totalElements = 0;

        // Step 1: Transfer both original stacks into temporary stacks.
        // This also calculates the capacity needed for the result.
        while (!strings.isEmpty()) {

            String value = (String) strings.pop();
            int count = (Integer) integers.pop();

            if (count < 0) {
                throw new IllegalArgumentException(
                        "Repetition counts cannot be negative.");
            }

            tempStrings.push(value);
            tempIntegers.push(count);

            totalElements += count;
        }

        // Step 2: Create the result stack.
        StackObj result = new StackObj(Math.max(1, totalElements));

        // Step 3: Process the temporary stacks.
        while (!tempStrings.isEmpty()) {

            String value = (String) tempStrings.pop();
            int count = (Integer) tempIntegers.pop();

            // Restore the original stacks.
            strings.push(value);
            integers.push(count);

            // Repeat the current string the required number of times.
            for (int i = 0; i < count; i++) {

                result.push(value);
            }
        }

        return result;
    }
}
