package Assignment1;

public class SinglyLinkedListTasks {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Question 5: Write a function to concatenate two linked lists
    public static Node concatenate(Node head1, Node head2) {
        if (head1 == null) return head2;
        if (head2 == null) return head1;

        Node temp = head1;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = head2;
        return head1;
    }

    // Question 7: Write a function to search for element in singly linked list and return its position
    public static int search(Node head, int target) {
        Node temp = head;
        int pos = 1;
        while (temp != null) {
            if (temp.data == target) return pos;
            temp = temp.next;
            pos++;
        }
        return -1;
    }

    // Question 9: Write a function to remove at specific position from singly linked list
    public static Node removeAtPosition(Node head, int pos) {
        if (head == null || pos <= 0) return head;
        if (pos == 1) return head.next;

        Node temp = head;
        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }
        if (temp == null || temp.next == null) return head;

        temp.next = temp.next.next;
        return head;
    }

    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Node list1 = new Node(1);
        list1.next = new Node(2);

        Node list2 = new Node(3);
        list2.next = new Node(4);

        // Q5
        Node merged = concatenate(list1, list2);
        System.out.print("Q5 Concatenated: ");
        printList(merged);

        // Q7
        System.out.println("Q7 Position of 3: " + search(merged, 3));

        // Q9
        merged = removeAtPosition(merged, 2);
        System.out.print("Q9 After remove pos 2: ");
        printList(merged);
    }
}