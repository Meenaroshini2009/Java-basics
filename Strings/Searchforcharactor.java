package Strings;

public class Searchforcharactor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello";
		char ch='e';
		boolean found=false;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==ch) {
				found=true;
				break;
			}
		}
		if(found=true) {
			System.out.println("character is found");
			
		}
		else {
			System.out.println("Not found");
		}

	}

}
