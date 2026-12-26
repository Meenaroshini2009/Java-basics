package Strings_problems;
import java.util.*;
public class Count_students_who_scored_above_50 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            if (a[i] > 50)
                count++;
        }
        System.out.println("Count = " + count);

	}

}
