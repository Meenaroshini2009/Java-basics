package Strings_problems;
import java.util.*;
public class Find_duplicate_strings {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
        String[] a = new String[n];
        for(int i = 0; i < n; i++) {
            a[i] = sc.next();
        }
        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {
                if(a[i].equals(a[j])) {
                    System.out.println(a[i]);
                    break;
                }
            }
        }

	}

}
