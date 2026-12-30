package inheritance;
class Animal{
	void eat() {
		System.out.println("Animal is eating");
	}
	//variable(properties)
	//methods(behaviour)
}
class Dog extends Animal {
	void bark() {
		System.out.println("Dog is barking");
	}
	//variable
	//methods
}
public class Single_Inheritance {

	public static void main(String[] args) {
		Dog d=new Dog();
		d.eat();
		d.bark();

	}

}
