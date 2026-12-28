package oops;
class Student{
	int id;
	String name;
}
public class object_identity {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student();
		Student s2=new Student();
		s2.id=101;
		s1.name=" meena";
		s2.name="meena";
		System.out.println(s1==s2);

	}

}
