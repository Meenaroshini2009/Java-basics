package Strings_problems;
import java.util.*;
public class Searh_particular_string {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
        String[] a = new String[n];
        for(int i = 0; i < n; i++) {
            a[i] = sc.next();
        }
        String key = sc.next();
        boolean found = false;
        for(int i = 0; i < n; i++) {
            if(a[i].equals(key)) {
                found = true;
                break;
            }
        }if(found) {
            System.out.println("Found");
        } else {
            System.out.println("Not Found");
        }

	}

}
