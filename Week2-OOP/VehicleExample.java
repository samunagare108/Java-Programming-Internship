
class Vehicle {

    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car is starting");
    }
}

class Bike extends Vehicle {

    @Override
    void start() {
        System.out.println("Bike is starting");
    }
}

public class VehicleExample {

    public static void main(String[] args) {

        Car car = new Car();
        Bike bike = new Bike();

        car.start();
        bike.start();
    }
}
