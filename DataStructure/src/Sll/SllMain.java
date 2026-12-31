package Sll;
import java.util.Scanner;

public class SllMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SllTraversal list = new SllTraversal();

        System.out.print("Enter the number of elements : ");
        int n = sc.nextInt();

        System.out.print("Enter the elements : ");
        for (int i = 0; i < n; i++) {
            list.insert(sc.nextInt());
        }

        list.traversal();
        sc.close();
    }
}
