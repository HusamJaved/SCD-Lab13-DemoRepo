import java.util.LinkedList;

/**
 * Lab 10 - Exercise 2: Queue ADT implemented with a LinkedList.
 * Elements join at the rear (addLast) and leave from the front (removeFirst): FIFO.
 */
class Queue {
    private final LinkedList<String> elements = new LinkedList<>();

    /** Inserts an element at the rear. */
    public void enqueue(String element) {
        elements.addLast(element);
        System.out.println("Enqueued: " + element);
    }

    /** Removes and returns the front element. */
    public String dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue underflow: cannot dequeue from an empty queue");
        }
        return elements.removeFirst();
    }

    /** Returns the front element without removing it. */
    public String peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return elements.getFirst();
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    public int size() {
        return elements.size();
    }

    public void display() {
        System.out.println("Queue (front -> rear): " + elements);
    }
}

public class QueueADT {
    public static void main(String[] args) {
        Queue queue = new Queue();

        // insert five student names
        queue.enqueue("Ali");
        queue.enqueue("Sara");
        queue.enqueue("Ahmed");
        queue.enqueue("Fatima");
        queue.enqueue("Usman");

        // display the queue
        queue.display();

        // remove two students
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());

        // display the remaining elements and the front element
        System.out.print("Remaining ");
        queue.display();
        System.out.println("Front Element: " + queue.peek());
        System.out.println("Queue Size: " + queue.size());
    }
}
