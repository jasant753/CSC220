// DLL for managing tasks with forward and backward traversal

package data_structures;

import tasks.Task;
import java.util.*;

public class DoublyLinkedList {
    private Task head, tail;

    public void add(Task task) {
        if (head == null) {
            head = tail = task;
        } else {
            tail.next = task;
            task.prev = tail;
            tail = task;
        }
    }

    public void remove(Task task) {
        if (task == head) head = task.next;
        if (task == tail) tail = task.prev;
        if (task.prev != null) task.prev.next = task.next;
        if (task.next != null) task.next.prev = task.prev;
        task.prev = task.next = null;
    }

    public List<Task> toList() {
        List<Task> list = new ArrayList<>();
        Task current = head;
        while (current != null) {
            list.add(current);
            current = current.next;
        }
        return list;
    }

    public void printAll() {
        Task current = head;
        while (current != null) {
            System.out.println(current);
            current = current.next;
        }
    }
}