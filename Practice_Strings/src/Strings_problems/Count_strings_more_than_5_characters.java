package Strings_problems;
import java.util.*;
public class Count_strings_more_than_5_characters {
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
            if(a[i].length() > 5) {
                count++;
            }
        }
        System.out.println(count);

	}

}
