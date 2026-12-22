package Strings;
import java.util.*;
import java.util.regex.*;

public class validateEmailAddress {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter email:");
		String email=sc.nextLine();
		if (email.matches("[a-zA-Z0-9.]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}"))  {
			System.out.println("valid");
			
		}
		else {
			System.out.println("Invalid");
		}
		// TODO Auto
		// TODO Auto-generated method stub

	}

}
