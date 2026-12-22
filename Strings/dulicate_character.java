package Strings;

public class dulicate_character {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Programming";
		String result="";
		for(int i=0; i<s.length(); i++) {
			char ch=s.charAt(i);
			if(result.indexOf(ch)==-1){
				result=result+ch;
			}
		}
		System.out.println(result);

	}

}
