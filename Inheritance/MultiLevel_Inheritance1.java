package inheritance;
class Animal{
	void eat() {
		System.out.println("This animal eats");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("Dog barks");
	}
}
class puppy extends Dog{
	void weep() {
		System.out.println("Puppy weeps");
	}
}

public class MultiLevel_Inheritance1 {

	public static void main(String[] args) {
		puppy p1=new puppy();
		p1.weep();
		p1.bark();
		p1.eat();

	}

}
