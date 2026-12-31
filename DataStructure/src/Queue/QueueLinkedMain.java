package Queue;
import java.util.*;

public class QueueLinkedMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		QueueLinked q = new QueueLinked();
		
		System.out.println("---------Queue Menu---------");
		System.out.println("1. Enqueue");
		System.out.println("2. Dequeue");
		System.out.println("3. Display");
		System.out.println("4.Exit");
		
		while(true) {
			System.out.print("Enter your choice : ");
			int choice = sc.nextInt();
			switch(choice) {
				case 1 :
					System.out.print("Enter the data : ");
					int data = sc.nextInt();
					q.insert(data);
					break;
				case 2 :
					q.delete();
					break;
				case 3 :
					q.display();
					break;
				case 4:
					System.out.print("Exiting...");
					return;
				default :
					System.out.println("Invalid Choice...Try again");
					break;
			}
		}

	}

}
