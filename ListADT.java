import java.util.ArrayList;

/**
 * Lab 10 - Exercise 3: List ADT for student names, implemented with an ArrayList.
 * Supports add, remove, search, update and display.
 */
class StudentList {
    private final ArrayList<String> students = new ArrayList<>();

    public void add(String name) {
        students.add(name);
        System.out.println("Added: " + name);
    }

    /** Removes the first student with this name; returns false if not found. */
    public boolean remove(String name) {
        boolean removed = students.remove(name);
        System.out.println(removed ? "Removed: " + name : "Cannot remove " + name + ": not in the list");
        return removed;
    }

    /** Returns the position of the name, or -1 if it is not in the list. */
    public int search(String name) {
        return students.indexOf(name);
    }

    /** Replaces the name at the given position. */
    public void update(int index, String newName) {
        if (index < 0 || index >= students.size()) {
            System.out.println("Cannot update: index " + index + " is out of range");
            return;
        }
        String old = students.set(index, newName);
        System.out.println("Updated index " + index + ": " + old + " -> " + newName);
    }

    public void display() {
        System.out.println("Student List: " + students);
        for (int i = 0; i < students.size(); i++) {
            System.out.println("  [" + i + "] " + students.get(i));
        }
        System.out.println("Total students: " + students.size());
    }
}

public class ListADT {
    public static void main(String[] args) {
        StudentList list = new StudentList();

        // add
        list.add("Ali");
        list.add("Sara");
        list.add("Ahmed");
        list.add("Fatima");
        list.display();

        // search
        int pos = list.search("Ahmed");
        System.out.println("Search Ahmed: " + (pos >= 0 ? "found at index " + pos : "not found"));
        pos = list.search("Bilal");
        System.out.println("Search Bilal: " + (pos >= 0 ? "found at index " + pos : "not found"));

        // update
        list.update(1, "Sarah");
        list.update(9, "Nobody");

        // remove
        list.remove("Ali");
        list.remove("Bilal");

        // display
        list.display();
    }
}
