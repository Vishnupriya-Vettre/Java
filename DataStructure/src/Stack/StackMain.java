package Stack;

import java.util.Scanner;

public class StackMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node top = null;  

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
                    top = StackPush.push(top, value);
                    break;

                case 2:
                    top = StackPop.pop(top);
                    break;

                case 3:
                    StackPeek.peek(top);
                    break;

                case 4:
                    StackDisplay.display(top);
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

