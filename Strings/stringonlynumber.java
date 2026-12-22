package Strings;
import java.util.regex.*;

public class stringonlynumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello";
		if(s.matches("[a-zA-Z]+") ){
			System.out.println("Only numbers");
			
		} else {
			System.out.println("contain other");
		}

	}

}
