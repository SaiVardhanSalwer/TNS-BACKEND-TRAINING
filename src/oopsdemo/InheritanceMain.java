package oopsdemo;

public class InheritanceMain {
    public static void main(String[] args) {

        ElectricCar tesla = new ElectricCar();
        tesla.type();    
        tesla.brand();   
        tesla.battery(); 

        System.out.println("------------");

        Bike yamaha = new Bike();
        yamaha.type();   
        yamaha.engine(); 
    }
}
