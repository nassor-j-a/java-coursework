package main.java.tutorial16.exercise13postfixevaluation;

public class Main {

    public static void main(String[] args) {

        String expression1 = "2 3 4 + *";
        String expression2 = "8 2 / 3 -";
        String expression3 = "5 1 2 + 4 * + 3 -";
        String expression4 = "9 3 /";

        System.out.println(expression1 + " = "
                + PostfixEv.evaluate(expression1));

        System.out.println(expression2 + " = "
                + PostfixEv.evaluate(expression2));

        System.out.println(expression3 + " = "
                + PostfixEv.evaluate(expression3));

        System.out.println(expression4 + " = "
                + PostfixEv.evaluate(expression4));
    }
}