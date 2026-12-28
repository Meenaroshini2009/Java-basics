package oops;

class car {
	
		String color="Black";
		int speed=0;
		void accelerate() {
			speed = speed+20;
		}
		void brake() {
			speed=0;
		}
		void display() {
			System.out.println("Color:"+ color);
			System.out.println("speed:"+ speed);
		}
}
public class cars {
public static void main (String[] args) {
	car c1=new car();
	c1.display();
	c1.accelerate();
	c1.brake();
}
}
