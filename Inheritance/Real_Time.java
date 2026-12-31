package inheritance;
class Person{
	String name;
	int age;
	Person(String name,int age){//constructor
	this.name=name;
	this.age=age;
	System.out.println("Person constructor can be accessed");
	}
	
}
class Employee extends Person{
	int employeeId;
	double salary;
	Employee(String name,int age, int employeeId,double salary ){
		super(name,age);
		this.employeeId=employeeId;
		this.salary=salary;
		System.out.println("Employee constructor called");
	}
}
class Manager extends Employee{
	String department;
	Manager(String name,int age, int employeeId,double salary,String department){
	super(name,age,employeeId,salary);
	this.department=department;
	System.out.println("Manager constructor called");
	}
void display() {
	System.out.println("Name:" +name);
	System.out.println("Age:" +age);
	System.out.println("Employee Id:" +employeeId);
	System.out.println("Salary:" +salary);
	System.out.println("Department:" +department);
	
}
}
public class Real_Time {
	public static void main(String[] args) {
		Manager m=new Manager("Meena",24,967,40000,"CSE");
		 m.display();
		
	}

}
