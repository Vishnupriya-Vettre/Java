package Sll;
import java.util.Scanner;

public class SllDeleteMiddleMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		SllTraversal list = new SllTraversal();
		SllDeleteMiddle d = new SllDeleteMiddle();
		System.out.print("Enter the number of elements : ");
		int n = sc.nextInt();
		System.out.print("Enter the elements : ");
		for(int i=0;i<n;i++) {
			int data = sc.nextInt();
			list.insert(data);
		}
		System.out.print("Enter the position to be deleted : ");
		int pos = sc.nextInt();
		System.out.println("The list elements before deletion are : ");
		list.traversal();
		list.head = d.DeleteMiddle(list.head,pos);
		System.out.println("The list elements after deletion are : ");
		list.traversal();
		sc.close();

	}
	

}
