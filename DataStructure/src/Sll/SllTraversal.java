package Sll;
class SllTraversal {
    Node head;

    
    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {  
            current = current.next;
        }
        current.next = newNode;
    }

   
    public void traversal() {
        Node current = head;
        if (head == null) {
            System.out.println("The list is empty");
            return;
        }
        System.out.print("The elements of the list: ");
        while (current != null) {
            System.out.print(current.data + " --> ");
            current = current.next;   
        }
        System.out.println("null");   
    }
}

