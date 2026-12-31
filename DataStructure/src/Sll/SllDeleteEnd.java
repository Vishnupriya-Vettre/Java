package Sll;

public class SllDeleteEnd {
	public void DeleteEnd(Node head) {
		if(head == null) {
			System.out.print("The list is empty");
			return;
		}
		Node current = head;
		while(current.next.next!=null) {
			current = current.next;
		}
		current.next = null;
	}

}
