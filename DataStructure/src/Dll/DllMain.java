package Dll;
import java.util.*;

public class DllMain {

	public static void main(String[] args) {
		DllTraversal d = new DllTraversal();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number of elemets : ");
		int n = sc.nextInt();
		System.out.print("Enter the elements : ");
		for(int i=0;i<n;i++) {
			int data = sc.nextInt();
			d.insert(data);
		}
		
		d.traversal();
		sc.close();
	}

}
