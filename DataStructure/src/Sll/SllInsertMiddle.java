package Sll;
public class SllInsertMiddle {
    public void insertMiddle(Node head, int pos, int element) {
        Node newNode = new Node(element);

        if (pos == 1) { 
            newNode.next = head;
            head = newNode;
            return;
        }

        Node current = head;
        int count = 1;

        while (count < pos - 1 && current != null) {
            current = current.next;
            count++;
        }

        if (current == null) {
            System.out.println("Position out of range!");
            return;
        }

        newNode.next = current.next;
        current.next = newNode;
    }
}
