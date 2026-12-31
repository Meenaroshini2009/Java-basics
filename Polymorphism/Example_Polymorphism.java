package Polymorphism;
class Animal{
	void sound() {
		System.out.println("Animal makes sound");
	}
}
class Dog extends Animal{
	void sound() {
		System.out.println("Dog barks");
	}
}
class Cat extends Animal{
	void sound() {
		System.out.println("cat meow");
	}
}

public class Example_Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal a;//reference object
		a=new Dog();
		a.sound();
		a=new Cat();
		a.sound();

	}

}
