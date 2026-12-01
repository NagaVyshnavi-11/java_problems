
class Vehicle {
    String brand;
    int speed;

    // Parent class constructor
    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    // Start method
    void start() {
        System.out.println(brand + " is starting");
    }

    // Stop method
    void stop() {
        System.out.println(brand + " is stopping");
    }
}

// Child class Car
class Car extends Vehicle {
    int numberOfDoors;

    Car(String brand, int speed, int numberOfDoors) {
        super(brand, speed);
        this.numberOfDoors = numberOfDoors;
    }

    void openTrunk() {
        System.out.println("Car trunk is opening");
    }
}

// Child class Bike
class Bike extends Vehicle {
    boolean hasGear;

    Bike(String brand, int speed, boolean hasGear) {
        super(brand, speed);
        this.hasGear = hasGear;
    }

    void doWheelie() {
        System.out.println("Bike is performing a whelie");
    }
}

// Child class Truck
class Truck extends Vehicle {
    double loadCapacity;

    Truck(String brand, int speed, double loadCapacity) {
        super(brand, speed);
        this.loadCapacity = loadCapacity;
    }

    void carryLoad() {
        System.out.println("Truck is carrying a load");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        // Car object
        Car c = new Car("Toyota", 120, 4);
        c.start();
        System.out.println("Car doors: " + c.numberOfDoors);
        c.openTrunk();
        c.stop();

        System.out.println();

        // Bike object
        Bike b = new Bike("Honda", 100, true);
        b.start();
        System.out.println("Bike has gear: " + b.hasGear);
        b.doWheelie();
        b.stop();

        System.out.println();

        // Truck object
        Truck t = new Truck("Tata", 80, 10.5);
        t.start();
        System.out.println("Truck load capacity: " + t.loadCapacity);
        t.carryLoad();
        t.stop();
    }
}
