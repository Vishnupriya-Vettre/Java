package Stack;

public class StackPop {
	public static Node pop(Node top) {
		if(top==null) {
			System.out.println("Stack Underflow! Cannot pop.");
			return null;
		}
		System.out.println("Popped: " + top.data);
		top = top.next;
		return top;
	}
}
