import java.util.ArrayList;

/**
 * Lab 10 - Exercise 1: Stack ADT implemented with an ArrayList.
 * The top of the stack is the last element of the list, so push and pop are O(1).
 */
class Stack {
    private final ArrayList<Integer> elements = new ArrayList<>();

    /** Inserts an element at the top. */
    public void push(int element) {
        elements.add(element);
        System.out.println("Pushed: " + element);
    }

    /** Removes and returns the top element. */
    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack underflow: cannot pop from an empty stack");
        }
        return elements.remove(elements.size() - 1);
    }

    /** Returns the top element without removing it. */
    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return elements.get(elements.size() - 1);
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    public int size() {
        return elements.size();
    }

    /** Shows the stack from top to bottom. */
    public void display() {
        StringBuilder sb = new StringBuilder("Stack (top -> bottom): [");
        for (int i = elements.size() - 1; i >= 0; i--) {
            sb.append(elements.get(i));
            if (i > 0) sb.append(", ");
        }
        System.out.println(sb.append("]  size = ").append(elements.size()));   // v2: also show the size
    }
}

public class StackADT {
    public static void main(String[] args) {
        Stack stack = new Stack();

        // push five integer elements
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        stack.display();

        // display the top element
        System.out.println("Top Element: " + stack.peek());

        // remove two elements using pop
        System.out.println("Popped Element: " + stack.pop());
        System.out.println("Popped Element: " + stack.pop());
        stack.display();

        // display the updated size and check whether the stack is empty
        System.out.println("Updated Stack Size: " + stack.size());
        System.out.println("Is Stack Empty? " + stack.isEmpty());
    }
}
