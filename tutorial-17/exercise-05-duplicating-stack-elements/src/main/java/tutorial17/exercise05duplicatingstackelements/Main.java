package main.java.tutorial17.exercise05duplicatingstackelements;

import main.java.tutorial17.exercise02checkforsubsequence.StackObj;

public class Main {

    // Displays a stack from top to bottom without changing it.
    public static void displayStack(StackObj stack) {

        StackObj temp = new StackObj(Math.max(1, stack.size()));

        while (!stack.isEmpty()) {

            Object value = stack.pop();

            System.out.println(value);

            temp.push(value);
        }

        // Restore the original stack.
        while (!temp.isEmpty()) {

            stack.push(temp.pop());
        }
    }

    public static void main(String[] args) {

        StackObj strings = new StackObj(3);
        StackObj integers = new StackObj(3);

        // Push strings in reverse of the required display order.
        strings.push("Slim");
        strings.push("Abdellatif");
        strings.push("Hend");

        // Push corresponding repetition counts.
        integers.push(2);
        integers.push(3);
        integers.push(1);

        System.out.println("ORIGINAL STRING STACK:");
        displayStack(strings);

        System.out.println("\nORIGINAL INTEGER STACK:");
        displayStack(integers);

        // Create duplicated stack.
        StackObj result =
                StackDuplicator.createDuplicates(strings, integers);

        System.out.println("\nRESULT STACK:");
        displayStack(result);

        System.out.println("\nCHECKING ORIGINAL STACKS:");

        System.out.println("String stack:");
        displayStack(strings);

        System.out.println("Integer stack:");
        displayStack(integers);
    }
}
