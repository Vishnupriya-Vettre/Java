package CSLL;

public class CsllInsertMiddle {
    Node head;

    public void insertMiddle(Node head,int pos, int element) {
        Node newNode = new Node(element);

        // Case 1: Empty list
        if (head == null) {
            head = newNode;
            newNode.next = head; 
            return;
        }

        // Case 2: Insert at position 1
        if (pos == 1) {
            Node last = head;
            while (last.next != head) { 
                last = last.next;
            }
            newNode.next = head;
            head = newNode;
            last.next = head; 
            return;
        }

        // Case 3: Insert at given middle position (or end if pos > length)
        Node current = head;
        int count = 1;
        while (count < pos - 1 && current.next != head) {
            current = current.next;
            count++;
        }

        newNode.next = current.next;
        current.next = newNode;
    }
}