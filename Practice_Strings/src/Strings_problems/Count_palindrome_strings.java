package Strings_problems;
import java.util.*;
public class Count_palindrome_strings {
public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
        String[] a = new String[n];
        for(int i = 0; i < n; i++) {
            a[i] = sc.next();
        }
        int count = 0;
        for(int i = 0; i < n; i++) {
            String rev = new StringBuilder(a[i]).reverse().toString();
            if(a[i].equals(rev)) {
                count++;
            }
        }

        System.out.println(count);

	}

}
