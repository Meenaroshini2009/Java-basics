package Strings;
import java.util.regex.*;

public class Regularexpressions {

	public static void main(String[] args) {
		String s="Hello123";
		Pattern p=Pattern.compile("[\\w]+");//used to search an element from seprate
		Matcher m=p.matcher(s);
		if (m.find()) {
            System.out.println("Number found: " + m.group());
        } 

	}

}
