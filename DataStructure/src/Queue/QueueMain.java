package Queue;
import java.util.*;

public class QueueMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Queue<Integer> q = new LinkedList<>();
		
		 System.out.println("\n--- Queue Menu ---");
	     System.out.println("1. Enqueue");
	     System.out.println("2. Dequeue");
	     System.out.println("3. Peek");
	     System.out.println("4. Display");
	     System.out.println("5. Exit");
	     
	     while(true) {
	    	 System.out.print("Enter your choice : ");
	    	 int choice = sc.nextInt();
	    	 switch(choice) {
	    	 	case 1:
	    	 		System.out.print("Enter the element :");
	    	 		int data = sc.nextInt();
	    	 		q.add(data);
	    	 		break;
	    	 	case 2 :
	    	 		System.out.print("The removed element is : "+ q.remove());
	    	 		break;
	    	 	case 3 :
	    	 		System.out.print("The front element is : "+ q.peek() );
	    	 		break;
	    	 	case 4 :
	    	 		System.out.print("Queue : "+ q );
	    	 		break;
	    	 	case 5 :
	    	 		System.out.print("Exiting...");
	    	 		return;
	    	 	default:
                    System.out.println("Invalid choice! Try again.");
	    	 }
	     }

	}

}
