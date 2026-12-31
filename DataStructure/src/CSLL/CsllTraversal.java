package CSLL;

public class CsllTraversal {
	Node head;

    
    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            newNode.next = head;
            return;
        }
        Node current = head;
        while (current.next != head) {  
            current = current.next;
        }
        current.next = newNode;
        newNode.next = head; 
    }

   
    public void traversal() {
        Node current = head;
        if (head == null) {
            System.out.println("The list is empty");
            return;
        }
        System.out.print("The elements of the list: ");
        do{
            System.out.print(current.data + " --> ");
            current = current.next;   
        }while (current != head) ;
        System.out.println("null");   
    }
}
