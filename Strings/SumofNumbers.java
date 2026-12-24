package Strings;
import java.util.*;
public class SumofNumbers {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
        String s = sc.nextLine();
        int sum = 0;
        int num = 0;
        for(int i = 0; i < s.length(); i++)
        {
            char ch = s.charAt(i);
            if(Character.isDigit(ch))
            {
                num = num * 10 + (ch - '0');
            }
            else
            {
                sum = sum + num;
                num = 0;
            }
        }
        sum = sum + num;
        System.out.println("Sum = " + sum);

	}

}
