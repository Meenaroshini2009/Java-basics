package Polymorphism;
//method overloading
class Calculator {
	int add(int a, int b) {
		return a+b;
	}
	int add(int a,int b,int c) {
		return a+b+c;
	}
	double add(double a,double b) {
		return a+b;
		}
}
public class Compile_timePolymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator c=new Calculator();
		System.out.println(c.add(10,20));
		System.out.println(c.add(10,20,30));
		System.out.println(c.add(10.5,20.5));
	}
}
