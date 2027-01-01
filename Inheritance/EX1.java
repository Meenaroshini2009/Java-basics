package inheritance;
class Grandfather {
    int house = 1;
    void displayHouse() {
        System.out.println("Grandfather House: " + house);
    }
}
class Father extends Grandfather {
    int car = 1;

    void displayCar() {
        System.out.println("Father Car: " + car);
    }
}
class Son extends Father {
    int bike = 1;

    void displayBike() {
        System.out.println("Son Bike: " + bike);
    }
}
public class EX1 {
    public static void main(String[] args) {

        Son s = new Son();

        s.displayHouse();
        s.displayCar();
        s.displayBike();
    }
}

