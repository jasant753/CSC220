// CLL to handle recurring tasks in a looped structure
package data_structures;

import java.util.ArrayList;
import java.util.List;

import tasks.Task;

public class CircularLinkedList {
    private Node tail; // Tail pointer to track the last node

    // Internal Node class to wrap each Task and link to next node
    private static class Node {
        Task task;
        Node next;

        Node(Task task) {
            this.task = task;
            this.next = null;
        }
    }

    // Add task to circular list
    public void add(Task task) {
        Node newNode = new Node(task);
        if (tail == null) {
            tail = newNode;
            tail.next = tail;  // points to itself, circular
        } else {
            newNode.next = tail.next;
            tail.next = newNode;
            tail = newNode;
        }
    }

    public void printAll() {
        if (tail == null) {
            System.out.println("No recurring tasks.");
            return;
        }
        Node current = tail.next;
        do {
            System.out.println(current.task);
            current = current.next;
        } while (current != tail.next);
    }

    public boolean isEmpty() {
        return tail == null;
    }
    
    public List<Task> toList() {
        List<Task> list = new ArrayList<>();
        if (tail == null) return list;

        Node current = tail.next;
        do {
            list.add(current.task);
            current = current.next;
        } while (current != tail.next);

        return list;
    }


}
