package oops;
class Student {
	int id;
	String name;
	Student(){
		id=101;
		name="Arun";
	}
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
}

public class constructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student();
		s1.display();

	}

}
