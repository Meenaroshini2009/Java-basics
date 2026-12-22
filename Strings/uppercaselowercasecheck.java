package Strings;
import java.util.regex.*;
import java.util.*;
public class uppercaselowercasecheck {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter password:");
        String password = sc.nextLine();
        if (password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}")) {
        	System.out.println("Valid");
        	} else {
        	System.out.println("Invalid");
        	}
    }
}
