package Queue;

public class QueueArr {
	int MAX;
	int front;
	int rear;
	int[] QueueArr;

	public QueueArr(int MAX) {
		this.MAX = MAX;
		QueueArr = new int[MAX];
		this.front = -1;
		this.rear = -1;
	}
	public void insert(int data) {
		//overflow condition
		if(rear == MAX-1) {
			System.out.println("Queue is full");
			return;
		}
		//insertion of the first element
		if(front == -1 && rear == -1) {
			front = 0;
			rear = 0;
			QueueArr[rear] = data;
		}
		else {
			rear = rear + 1;
			QueueArr[rear] = data;
		}
		System.out.println("The element is stored sucessfully");
	}
	public void delete() {
		//underflow condition
		if(front == -1 || front>rear || rear == -1) {
			System.out.println("The queue is empty");
			return;
		}
		else {
			if(front == rear) {
				int elem = QueueArr[front];
				front = -1;
				System.out.println(elem + " is dequeued");
			}
			else {
			int elem = QueueArr[front];
			front = front + 1;
			System.out.println(elem + " is dequeued");
		}
		}
	}
	public void display() {
		if (front == -1 ) {
            System.out.println("The queue is empty");
            return;
		}
		System.out.print("The elements are : ");
		for(int i=front;i<=rear;i++) {
			System.out.print(QueueArr[i]+" ");
		}
		System.out.print("\n");
	}

}
