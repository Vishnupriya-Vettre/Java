package Dll;

public class DllTraversal {
	Node head;
	public void insert(int data) {
		Node newNode = new Node(data);
		if(head == null) {
			head = newNode;
			return;
		}
		Node current = head;
		while(current.next!=null) {
			current = current.next;
		}
		current.next = newNode;
		newNode.prev = current;
		
	}
	public void traversal() {
		if(head == null) {
			System.out.print("The List is empty");
			return;
		}
		Node current = head;
		System.out.print("The elements are(Forward) : ");
		while(current!=null) {
			System.out.print(current.data + " <-> ");
			current = current.next;
		}
		System.out.println("null");
		
		//go to last node
		Node current1 = head;
        while (current1.next != null) {
            current1 = current1.next;
        }

        // Traverse backward
		System.out.print("The elements are(backward) : ");
		while(current1!=null) {
			System.out.print(current1.data + " <-> ");
			current1 = current1.prev;
		}
		System.out.print("null");
	}
}
