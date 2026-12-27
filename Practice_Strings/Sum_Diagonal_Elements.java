package Strings_problems;
import java.util.*;
public class Sum_Diagonal_Elements {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
		 int n = sc.nextInt();
	        int a[][] = new int[n][n];
	        int sum = 0;
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                a[i][j] = sc.nextInt();
	            }
	        }
	        for (int i = 0; i < n; i++) {
	            sum = sum + a[i][i];
	        }

	        System.out.println("Sum of diagonal elements: " + sum);

	}

}
