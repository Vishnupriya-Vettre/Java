package CSLL;
import java.util.*;

public class CsllInsertMiddleMain {

	public static void main(String[] args) {
		CsllInsertMiddle c = new CsllInsertMiddle();
		CsllTraversal d = new CsllTraversal();
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number of elements : ");
		int n = sc.nextInt();
		
		System.out.print("Enter the elements : ");
		for(int i=0;i<n;i++) {
			int data = sc.nextInt();
			d.insert(data);
		}
		
		System.out.print("Enter the position to be inserted : ");
		int pos = sc.nextInt();
		
		System.out.print("Enter the element to be inserted : ");
		int element = sc.nextInt();
		
		c.insertMiddle(d.head,pos,element);
		d.traversal();
		sc.close();
		
	}

}
