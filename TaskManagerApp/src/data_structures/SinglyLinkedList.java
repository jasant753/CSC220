// SLL to store task history as a simple chain of text entries
package data_structures;

public class SinglyLinkedList {
    private static class Node {
        String data;
        Node next;
        Node(String data) { this.data = data; }
    }

    private Node head;

    public void add(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) current = current.next;
            current.next = newNode;
        }
    }

    public void printAll() {
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
