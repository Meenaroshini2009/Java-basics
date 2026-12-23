package Strings;
import java.util.*;

public class countNoOfString {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         String str = sc.nextLine();
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= '0' && str.charAt(i) <= '9') {
                count++;
            }
        }

        System.out.println(count);
    }
}
