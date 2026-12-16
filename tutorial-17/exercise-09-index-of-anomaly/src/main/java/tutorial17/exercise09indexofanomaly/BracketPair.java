package main.java.tutorial17.exercise09indexofanomaly;

public class BracketPair {

    private char bracket;
    private int index;

    // Constructor
    public BracketPair(char bracket, int index) {
        this.bracket = bracket;
        this.index = index;
    }

    // Returns the opening bracket.
    public char getBracket() {
        return bracket;
    }

    // Returns the original position of the bracket.
    public int getIndex() {
        return index;
    }

    @Override
    public String toString() {
        return "(" + bracket + ", " + index + ")";
    }
}
