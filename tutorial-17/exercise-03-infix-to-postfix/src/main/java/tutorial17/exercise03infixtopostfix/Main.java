package main.java.tutorial17.exercise03infixtopostfix;

public class Main {

    public static void main(String[] args) {

        String expression1 = "1+2*3+4";
        String expression2 = "2*3+4*5";
        String expression3 = "1+2+3+4";
        String expression4 = "2*3*4+5";

        System.out.println(expression1 + " -> "
                + InfixToPostfix.infixToPostfix(expression1));

        System.out.println(expression2 + " -> "
                + InfixToPostfix.infixToPostfix(expression2));

        System.out.println(expression3 + " -> "
                + InfixToPostfix.infixToPostfix(expression3));

        System.out.println(expression4 + " -> "
                + InfixToPostfix.infixToPostfix(expression4));
    }
}