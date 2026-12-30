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
class Cat extends Animal{
	void meow() {
		System.out.println("Cat can meow");
	}
}
public class HierarchicalInheritance {
	public static void main(String[] args) {
		Dog d1=new Dog();
		d1.eat();
		d1.bark();
		Cat c1=new Cat();
		c1.eat();
		c1.meow();
		

	}

}
