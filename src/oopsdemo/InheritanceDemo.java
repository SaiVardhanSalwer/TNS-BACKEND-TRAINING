package oopsdemo;

public class InheritanceDemo {
    public void type() {
        System.out.println("This is a vehicle");
    }
}

class Car extends InheritanceDemo {
    public void brand() {
        System.out.println("Brand: Tesla");
    }
}

class ElectricCar extends Car {
    public void battery() {
        System.out.println("Battery Capacity: 80 kWh");
    }
}

class Bike extends InheritanceDemo {
    public void engine() {
        System.out.println("Bike Engine: 150cc");
    }
}
