package main.java.tutorial16.exercise06nextsmallerelement;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] array1 = {4, 5, 2, 10, 8};
        int[] array2 = {3, 7, 1, 9, 6};

        System.out.println("Input:  " + Arrays.toString(array1));
        System.out.println("Output: " +
                Arrays.toString(
                        NextSmallerElement.findNextSmallerElements(array1)
                ));

        System.out.println();

        System.out.println("Input:  " + Arrays.toString(array2));
        System.out.println("Output: " +
                Arrays.toString(
                        NextSmallerElement.findNextSmallerElements(array2)
                ));
    }
}