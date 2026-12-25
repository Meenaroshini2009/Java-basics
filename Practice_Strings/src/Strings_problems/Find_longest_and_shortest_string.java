package Strings_problems;
import java.util.*;
public class Find_longest_and_shortest_string {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
        String[] a = new String[n];
        for(int i = 0; i < n; i++) {
            a[i] = sc.next();
        }
        String longest = a[0];
        String shortest = a[0];
        for(int i = 1; i < n; i++) {
            if(a[i].length() > longest.length()) {
                longest = a[i];
            }
            if(a[i].length() < shortest.length()) {
                shortest = a[i];
            }
        }
        System.out.println("Longest: " + longest);
        System.out.println("Shortest: " + shortest);

	}

}
