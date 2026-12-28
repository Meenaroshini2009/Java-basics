package oops;
class Student {
	int id;
    String name;
    Student(int i, String n) {
        id = i;
        name = n;
    }
    void display() {
        System.out.println(id);
        System.out.println(name);
    }
}
public class parametrized_constructor {

    public static void main(String[] args) {

        Student s1 = new Student(101, "arun");

        s1.display();
    }
}
