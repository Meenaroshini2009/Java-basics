package methods;

public class Parameter_Passing {
	//pass by reference
	/*static void change(int x) {
		x=100;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10;
		change(a);
		System.out.println(a);
		*/
	//pass by value
	static void inc(int x) {
		x++;
		System.out.println(x);

	}
	public static void main(String[]args) {
		int a=10,b=15;
		inc(a);
		System.out.println(a);
		
	}

}
