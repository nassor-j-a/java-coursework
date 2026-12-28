package main.java.tutorial18.exercise09palindromeusingstacksqueues;

public class Main {

    public static void main(String[] args) {

        test("MADAM");
        test("RADAR");
        test("NOON");
        test("LEVEL");
        test("RACE CAR");
        test("NEVER ODD OR EVEN");
        test("HELLO");
        test("JAVA");
        test("ABBA");
        test("ABC");
        test("");
        test(null);
    }

    public static void test(String phrase) {

        System.out.println(
            "\"" + phrase + "\" -> "
            + Palindrome.isPalindrome(phrase)
        );
    }
}