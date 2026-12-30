package Assignment1;

public class CircularLinkedListTasks {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Question 13: Write a function to insert a node at a specific position in a circular linked list
    public static Node insertAtPosition(Node head, int data, int pos) {
        Node newNode = new Node(data);

        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }

        if (pos <= 1) {
            Node tail = head;
            while (tail.next != head) {
                tail = tail.next;
            }
            newNode.next = head;
            tail.next = newNode;
            return newNode;
        }

        Node temp = head;
        for (int i = 1; i < pos - 1 && temp.next != head; i++) {
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next = newNode;
        return head;
    }

    // Question 15: Write a function to search for an element in a circular linked list
    public static int search(Node head, int target) {
        if (head == null) return -1;

        Node temp = head;
        int pos = 1;
        do {
            if (temp.data == target) return pos;
            temp = temp.next;
            pos++;
        } while (temp != head);

        return -1;
    }

    public static void printList(Node head) {
        if (head == null) return;
        Node temp = head;
        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != head);
        System.out.println("(head)");
    }

    public static void main(String[] args) {
        Node head = null;

        // Q13
        head = insertAtPosition(head, 5, 1);
        head = insertAtPosition(head, 10, 2);
        head = insertAtPosition(head, 15, 2);
        System.out.print("Q13 Circular List: ");
        printList(head);

        // Q15
        System.out.println("Q15 Position of 15: " + search(head, 15));
    }
}