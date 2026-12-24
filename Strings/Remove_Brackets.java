package Strings;
import java.util.*;

public class Remove_Brackets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   Scanner sc = new Scanner(System.in);
		   System.out.println("Enter expression:");
		   String result = "";
		   for(int i = 0; i < s.length(); i++)
	        {
	            char ch = s.charAt(i);
	            if(ch != '(' && ch != ')' &&
	               ch != '{' && ch != '}' &&
	               ch != '[' && ch != ']')
	            {
	                result = result + ch;
	            }
	        }

	        System.out.println(result);

	}

}
