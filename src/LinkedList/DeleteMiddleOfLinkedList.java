package LinkedList;

// You can save this file as: DeleteMiddleOfLinkedList.java

class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}

public class DeleteMiddleOfLinkedList {

    // Function to delete the middle node
    static Node deleteMid(Node head) {

        // Case 1: empty list or single node
        if (head == null || head.next == null) {
            return null;
        }

        // Step 1: count length
        int length = 0;
        Node temp = head;
        while (temp != null) {
            length++;
            temp = temp.next;
        }

        // Step 2: reach node before middle
        temp = head;
        for (int i = 1; i < length / 2; i++) {
            temp = temp.next;
        }

        // Step 3: delete middle node
        temp.next = temp.next.next;

        // Step 4: return updated list
        return head;
    }

    // Helper function to print list
    static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Main method for testing
    public static void main(String[] args) {

        // Creating linked list: 1 -> 2 -> 3 -> 4 -> 5
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        System.out.print("Original List: ");
        printList(head);

        head = deleteMid(head);

        System.out.print("After Deleting Middle: ");
        printList(head);
    }
}
