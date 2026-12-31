package CSLL;

public class CsllDelete {
    
    public Node Delete(Node head,int pos) {
        // Case 1: empty list
        if (head == null) {
            System.out.println("List is empty");
            return head;
        }

        // Case 2: only one node
        if (head.next == head && pos == 1) {
            head = null;
            return head;
        }

        // Case 3: delete first node
        if (pos == 1) {
            Node last = head;
            while (last.next != head) {
                last = last.next;
            }
            head = head.next;
            last.next = head;
            return head;
        }

        // Case 4: delete middle/end node
        Node current = head;
        int count = 1;
        while (count < pos - 1 && current.next != head) {
            current = current.next;
            count++;
        }
        current.next = current.next.next;
        return head;
    }
}