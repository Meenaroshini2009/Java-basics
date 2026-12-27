package Strings_problems;
import java.util.*;
public class Diagonal_Matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
		 int n = sc.nextInt();
	        int a[][] = new int[n][n];
	        boolean flag = true;
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                a[i][j] = sc.nextInt();
	            }
	        }
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                if (i != j && a[i][j] != 0) {
	                    flag = false;
	                }
	            }
	        }
	        if (flag)
	            System.out.println("Diagonal Matrix");
	        else
	            System.out.println("Not a Diagonal Matrix");

	}

}
