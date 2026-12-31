package CSLL;

import java.util.Scanner;

public class CsllDeleteMain {

	public static void main(String[] args) {
		CsllDelete c = new CsllDelete();
		CsllTraversal d = new CsllTraversal();
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number of elements : ");
		int n = sc.nextInt();
		
		System.out.print("Enter the elements : ");
		for(int i=0;i<n;i++) {
			int data = sc.nextInt();
			d.insert(data);
		}
		
		System.out.print("Enter the position to be deleted : ");
		int pos = sc.nextInt();
		
		d.head = c.Delete(d.head,pos);
		d.traversal();
		sc.close();
		
	}


}
