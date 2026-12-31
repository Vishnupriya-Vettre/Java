package Queue;

public class QueueLinked {
	Node front;
	Node rear;
	QueueLinked(){
		front = null;
		rear = null;
	}
	public void insert(int data) {
		Node newNode = new Node(data);
		
		if(front == null) {
			front = newNode;
			rear = newNode;
		}
		else {
			rear.next = newNode;
			rear = newNode;
		}
		System.out.println("The data is sucessfully enqueued");
	}

	public void delete() {
		if(front == null) {
			System.out.println("Queue is empty so cannot delete a data");
			return;
		}
		int del;
		if(front == rear) {
			del = front.data;
			front = null;
			rear = null;
		}
		else {
			del = front.data;
			front = front.next;
			
		}
		System.out.println(del + " is dequeued");
	}

	public void display() {
		Node current = front;
		if(front == null) {
			System.out.println("Queue is empty");
			return;
		}
		while(current != null) {
			System.out.print(current.data + " ");
			current = current.next;
		}
		System.out.println();
		
	}

}
