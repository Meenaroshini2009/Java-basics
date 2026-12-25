package Strings_problems;
import java.util.*;
public class frequency_each_string {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
        String[] a = new String[n];
        for(int i = 0; i < n; i++) {
            a[i] = sc.next();
        }
        boolean[] visited = new boolean[n];
        for(int i = 0; i < n; i++) {
        	if(visited[i]) {
                continue;
            }
        	int count = 1;
        	for(int j = i + 1; j < n; j++) {
                if(a[i].equals(a[j])) {
                    count++;
                    visited[j] = true;
                }
            }
        	System.out.println(a[i] + " - " + count);
        }

	}

}
