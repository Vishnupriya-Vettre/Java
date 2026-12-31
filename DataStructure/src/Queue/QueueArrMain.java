package Queue;
import java.util.*;

public class QueueArrMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Size : ");
		int max = sc.nextInt();
		QueueArr q = new QueueArr(max);
		
		System.out.println("\n--- Queue Menu ---");
        System.out.println("1. Enqueue");
        System.out.println("2. Dequeue");
        System.out.println("3. Display");
        System.out.println("4. Exit");
		
        while(true) {
        	System.out.print("Enter your choice : ");
        	int choice  = sc.nextInt();
        	switch(choice) {
        		case 1 : 
        			System.out.print("Enter the element : ");
        			int data = sc.nextInt();
        			q.insert(data);
        			break;
        		case 2 :
        			q.delete();
        			break;
        		case 3 :
        			q.display();
        			break;
        		case 4 :
        			System.out.print("Exiting...");
        			return;
        		default :
        			System.out.print("Your choice is invalid");
        			break;
        	}
        }
	}

}
