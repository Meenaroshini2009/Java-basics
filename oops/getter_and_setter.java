package oops;
class Student1 {
	private int age;//this.age
	public void setAge(int age){
		this.age=age;
		}
	public int getAge() {
		return age;
	}
}

public class getter_and_setter {

	public static void main(String[] args) {
		Student1 s=new Student();
		s.setAge(22);
		System.out.println(s.getAge());

	}

}
