package StackApplication;
import java.util.*;

public class ReverseList {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number of elements : ");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		System.out.print("Enter the elements :");
		for(int i =0;i<n ;i++) {
			arr[i] = sc.nextInt();
		}
		
		Stack<Integer> stack = new  Stack<>();
		for(int i : arr) {
			stack.push(i);
		}
		System.out.print("The Reversed array using stack is : ");
		for(int i=0 ; i<n;i++) {
			System.out.print(stack.pop()+" ");
		}

	}

}
