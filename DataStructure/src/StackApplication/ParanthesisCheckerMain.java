package StackApplication;
import java.util.*;

public class ParanthesisCheckerMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Expression : ");
		String s = sc.next();
		ParanthesisChecker pc = new ParanthesisChecker();
		boolean result = pc.checker(s);
		if(result) {
			System.out.print("The expression is balanced");
		}
		else {
			System.out.print("The expression is not balanced");
		}
	}

}
