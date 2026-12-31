package Sll;
import java.util.Scanner;

public class SllDeleteEndMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		SllTraversal list = new SllTraversal();
		SllDeleteEnd d = new SllDeleteEnd();
		System.out.print("Enter the number of elements : ");
		int n = sc.nextInt();
		System.out.print("Enter the elements : ");
		for(int i=0;i<n;i++) {
			int data = sc.nextInt();
			list.insert(data);
		}
		System.out.println("The list elements before deletion are : ");
		list.traversal();
		d.DeleteEnd(list.head);
		System.out.println("The list elements after deletion are : ");
		list.traversal();
		sc.close();

	}

}
