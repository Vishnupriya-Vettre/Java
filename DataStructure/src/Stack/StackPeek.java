package Stack;

public class StackPeek {
	public static void peek(Node top) {
		if(top == null) {
			System.out.println("Stack is underflow! cannot pop");
			return;
		}
		System.out.println("The topmost element is :" + top.data);
		
	}
}
