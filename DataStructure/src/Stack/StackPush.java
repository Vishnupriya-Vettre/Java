package Stack;

public class StackPush {
	
	public static Node push(Node top,int data) {
		Node newNode = new Node(data);
		
		newNode.next = top;
		top = newNode;
		
		System.out.println(data + " pushed into stack.");
		return top;
		
	}
}
