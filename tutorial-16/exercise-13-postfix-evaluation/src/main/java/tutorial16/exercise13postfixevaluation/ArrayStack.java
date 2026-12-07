package main.java.tutorial16.exercise13postfixevaluation;

public class ArrayStack {
	private int[] stackArray; // The array that holds the items
	private int top; // Index of top item in the stack
	private int maxSize; // Maximum Capacity for the stack

	// constructor

	public ArrayStack(int s) {
		maxSize = s; // set array size
		stackArray = new int[maxSize]; // create array
		top = -1; // no items yet
	} // end of constructor

	public void push(int i) {
		top++;
		stackArray[top] = i; // increment top, insert item
	}

	public int pop() {
		int result = stackArray[top];
		top--;
		return result; // decrement top, return item
	}

	public int top() {
		return stackArray[top];
	}

	public boolean isEmpty() {
		return (top == -1);
	}

	public boolean isFull() {
		return (top == maxSize - 1);
	}

    public int size(){
        return maxSize;          
    }

    // Part (a): Reverse the stack internally.
    public void reverse() {

        ArrayStack first = new ArrayStack(size());
        ArrayStack second = new ArrayStack(size());

        // Transfer this stack to the first temporary stack.
        while (!isEmpty()) {
            first.push(pop());
        }

        // Transfer the first temporary stack to the second.
        while (!first.isEmpty()) {
            second.push(first.pop());
        }

        // Transfer the second temporary stack back to this stack.
        while (!second.isEmpty()) {
            push(second.pop());
        }
    }

    public void printStack(){
        if(top == -1){
            System.out.println("Stack is empty!!\n");
            
        }
        else{
            System.out.println(stackArray[top] + " <- top");
            for(int i = top-1; i>=0;i--){
                System.out.println(stackArray[i]);
                
            }
        }
    }
}