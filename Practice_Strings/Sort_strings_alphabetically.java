package Strings_problems;
import java.util.*;
public class Sort_strings_alphabetically {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	String[] a = new String[n];
	for(int i = 0; i < n; i++) {
	            a[i] = sc.next();
	        }
	Arrays.sort(a);
	for(int i = 0; i < n; i++) {
	            System.out.println(a[i]);
	        }

	}

}
