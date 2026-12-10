package main.java.tutorial17.exercise02checkforsubsequence;

public class Main {

    public static void main(String[] args) {

        String s1 = "KOTTAYAM";
        String target1 = "KOTA";

        String s2 = "DATASTRUCTURES";
        String target2 = "DATADATA";

        String s3 = "DATASTRUCTURES";
        String target3 = "STRE";

        System.out.println("S = " + s1);
        System.out.println("Target = " + target1);
        System.out.println("Is subsequence? "
                + SubsequenceChecker.isSubsequence(s1, target1));

        System.out.println();

        System.out.println("S = " + s2);
        System.out.println("Target = " + target2);
        System.out.println("Is subsequence? "
                + SubsequenceChecker.isSubsequence(s2, target2));

        System.out.println();

        System.out.println("S = " + s3);
        System.out.println("Target = " + target3);
        System.out.println("Is subsequence? "
                + SubsequenceChecker.isSubsequence(s3, target3));
    }
}