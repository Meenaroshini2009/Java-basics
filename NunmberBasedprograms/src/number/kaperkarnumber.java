package number;
import java.util.*;
public class kaperkarnumber {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sq = n * n;
        int temp = n, count = 0;
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }
        int div = 1;
        for (int i = 1; i <= count; i++) {
            div = div * 10;
        }
        int a = sq / div;
        int b = sq % div;
        if (a + b == n)
            System.out.println("Kaprekar Number");
        else
            System.out.println("Not Kaprekar Number");
    }

}
