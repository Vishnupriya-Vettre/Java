package Stack;

import java.util.*;

class ArrayImplementation{
	int top;
	int MAXSIZE;
	int[] stack;
	
	ArrayImplementation(int size){
		this.MAXSIZE = size;
		stack = new int[MAXSIZE];
		top = -1;
	}
	
	public void push(int value) {
		//overflow condition
		if(top == MAXSIZE - 1) {
			System.out.println("The Stack is full");
			return;
		}
		else {
			stack[++top] = value;
			System.out.println(value + " is pushed on to the stack");
		}
	}
	
	public void pop() {
		//underflow condition
		if(top == -1) {
			System.out.println("The Stack is empty");
			return;
		}
		else {
			int data = stack[top];
			top--;
			System.out.println(data+ " is poped from the stack");
		}
	}
	public void peek() {
		if(top == -1) {
			System.out.println("The Stack is empty");
			return;
		}
		else {
			System.out.println("The topmost element is "+stack[top]);
		}
	}
	public void display() {
		if(top == -1) {
			System.out.println("The Stack is empty");
			return;
		}
		System.out.print("The stack elements are ");
		for(int i=0;i<=top;i++) {
			System.out.print(stack[i] + " ");
		
	}
		System.out.print("\n");
		
}
}
public class StackArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size : ");
		int size = sc.nextInt();
		ArrayImplementation a = new ArrayImplementation(size);
		
		System.out.println("\n--- Stack Menu ---");
        System.out.println("1. Push");
        System.out.println("2. Pop");
        System.out.println("3. Peek");
        System.out.println("4. Display");
        System.out.println("5. Exit");
        
        while (true) {
            
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    int value = sc.nextInt();
                    a.push(value);
                    break;

                case 2:
                    a.pop();
                    break;

                case 3:
                    a.peek();
                    break;

                case 4:
                    a.display();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}



	