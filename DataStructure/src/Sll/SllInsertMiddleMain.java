package Sll;
import java.util.Scanner;
public class SllInsertMiddleMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		SllTraversal list = new SllTraversal();
		SllInsertMiddle mid = new SllInsertMiddle();
		
		System.out.print("Enter the number of elements : ");
		int n = sc.nextInt();
		
		System.out.print("Enter the elements : ");
		int data;
		for(int i=0;i<n;i++) {
			data =sc.nextInt();
			list.insert(data);
		}
		System.out.print("Enter the position where the elements needs to be inserted : ");
		int pos = sc.nextInt();
		System.out.print("Enter the element :");
		int element = sc.nextInt();
		
		mid.insertMiddle(list.head,pos, element);
		list.traversal();
		sc.close();

	}

}
