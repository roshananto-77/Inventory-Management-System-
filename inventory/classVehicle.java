class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts with a key ignition!");
    }
}

public class Main {
    public static void main(String[] args) {

        Vehicle v = new Vehicle();
        v.start(); // parent method

        Car c = new Car();
        c.start(); // overridden method
    }
}
