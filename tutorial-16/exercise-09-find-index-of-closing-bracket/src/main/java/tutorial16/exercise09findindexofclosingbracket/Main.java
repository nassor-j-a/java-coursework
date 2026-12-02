package main.java.tutorial16.exercise09findindexofclosingbracket;

public class Main {

    public static void main(String[] args) {

        String expression = "[ABC[23]][89]";

        int index1 = 0;
        int index2 = 4;
        int index3 = 8;

        System.out.println("Expression: " + expression);

        System.out.println(
                "Closing bracket for index " + index1 + ": " +
                ClosingBracketFinder.findClosingBracket(expression, index1)
        );

        System.out.println(
                "Closing bracket for index " + index2 + ": " +
                ClosingBracketFinder.findClosingBracket(expression, index2)
        );

        System.out.println(
                "Closing bracket for index " + index3 + ": " +
                ClosingBracketFinder.findClosingBracket(expression, index3)
        );
    }
}