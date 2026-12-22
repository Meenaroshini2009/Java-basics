package Strings;
import java.util.regex.*;
import java.util.*;

public class String_hash_consonants {

	public static void main(String[] args) {
		String s="Hello";
		String result=s.replaceAll("[^aeiouAEIOU ]","#");
		System.out.println(result);
		// TODO Auto-generated method stub

	}

}
