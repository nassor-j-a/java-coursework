package main.java.tutorial18.exercise03prefixevaluation;

public class Main {

    public static void main(String[] args) {

        String exp1 = "+ 10 * 2 3";
        String exp2 = "* + 2 3 4";
        String exp3 = "- 10 4";
        String exp4 = "+ * 2 3 / 8 2";
        String exp5 = "/ 20 4";

        System.out.println("Expression: " + exp1);
        System.out.println("Result: " + PrefixEvaluation.evaluate(exp1));

        System.out.println();

        System.out.println("Expression: " + exp2);
        System.out.println("Result: " + PrefixEvaluation.evaluate(exp2));

        System.out.println();

        System.out.println("Expression: " + exp3);
        System.out.println("Result: " + PrefixEvaluation.evaluate(exp3));

        System.out.println();

        System.out.println("Expression: " + exp4);
        System.out.println("Result: " + PrefixEvaluation.evaluate(exp4));

        System.out.println();

        System.out.println("Expression: " + exp5);
        System.out.println("Result: " + PrefixEvaluation.evaluate(exp5));
    }
}