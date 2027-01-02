package main.java.tutorial20.exercise01linkedlistoperations;

public class Link {

    public Object data;
    public Link next;

    public Link(Object o) {
        this.data = o;
        this.next = null;
    }

    @Override
    public String toString() {
        return data.toString();
    }
}