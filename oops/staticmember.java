package oops;

class Student3 {
    int rollNo;
    String name;
    static String college = "KITE";

    Student3(int rollno, String name) {
        this.rollNo = rollno;
        this.name = name;
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("College: " + college);
        System.out.println();
    }
}

public class staticmember {
    public static void main(String[] args) {

        Student3 s1 = new Student3(10, "Arun");
        Student3 s2 = new Student3(11, "Abi");

        s1.display();
        s2.display();
    }
}