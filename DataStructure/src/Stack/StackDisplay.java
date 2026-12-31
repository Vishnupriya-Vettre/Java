package Stack;

public class StackDisplay {
    public static void display(Node top) {
        if (top == null) {
            System.out.println("Stack is empty.");
        } else {
            Node current = top;
            System.out.print("Stack elements: ");
            while (current != null) {
                System.out.print(current.data + " ");
                current = current.next;
            }
            System.out.println();
        }
    }
}
