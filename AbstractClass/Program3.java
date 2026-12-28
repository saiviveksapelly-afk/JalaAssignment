abstract class Vehicle {
    abstract void start();
}

class Car extends Vehicle {
    void start() {
        System.out.println("Car started by implementing the abstract method.");
    }
    static void createChildAndCallAbstractMethod() {
        Car car = new Car();
        car.start();
    }
}

public class Program3 {
    public static void main(String[] args) {
        Car.createChildAndCallAbstractMethod();
    }
}
