package Sll;

public class SllDeleteMiddle {
    public Node DeleteMiddle(Node head, int pos) {
        if (head == null) {
            System.out.print("The list is empty");
            return null;
        }

        if (pos == 1) {
            return head.next;
            
        }

        Node current = head;
        int count = 1;
        while (current != null && count != pos - 1) {
            current = current.next;
            count++;
        }

        if (current == null || current.next == null) {
            System.out.println("Position out of range");
            return head;
        }

        current.next = current.next.next;
        return head;
    }
}
