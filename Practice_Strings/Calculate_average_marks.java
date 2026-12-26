package Strings_problems;
import java.util.*;
public class Calculate_average_marks {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
        int sum = 0;
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            sum += a[i];
        }
        double avg = (double) sum / n;
        System.out.println("Average = " + avg);

	}

}
