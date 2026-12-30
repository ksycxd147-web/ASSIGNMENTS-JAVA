package Assignment1;

public class DoublyLinkedListTasks {

    static class DNode {
        int data;
        DNode prev;
        DNode next;

        DNode(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    // Question 11: Write a function to traverse a doubly linked list in reverse and print all elements
    public static void printReverse(DNode head) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        DNode temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        DNode n1 = new DNode(10);
        DNode n2 = new DNode(20);
        DNode n3 = new DNode(30);

        n1.next = n2; n2.prev = n1;
        n2.next = n3; n3.prev = n2;

        // Q11
        System.out.print("Q11 Reverse: ");
        printReverse(n1);
    }
}