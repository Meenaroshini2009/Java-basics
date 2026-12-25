package Strings_problems;
import java.util.*;
public class Count_strings_starting_with_vowels {
public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 int n = sc.nextInt();
	     String[] a = new String[n];
	     for(int i = 0; i < n; i++) {
	            a[i] = sc.next();
	        }
	     int count = 0;
	     for(int i = 0; i < n; i++) {
	            char ch = Character.toLowerCase(a[i].charAt(0));
	            if(ch == 'a' || ch == 'e' || ch == 'i' ||
	               ch == 'o' || ch == 'u') {
	                count++;
	            }
	        }
	     System.out.println(count);
		// TODO Auto-generated method stub

	}

}
