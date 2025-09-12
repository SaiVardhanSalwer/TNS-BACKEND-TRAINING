package oopsdemo;

public class OverloadMain {
    public static void main(String[] args) {
        OverloadDemo obj = new OverloadDemo();

        
        int sum = obj.calculate(10, 20);
        System.out.println("Sum of integers: " + sum);

        
        float product = obj.calculate(2.5f, 3.5f, 4.0f);
        System.out.println("Product of floats: " + product);

        
        double difference = obj.calculate(50.5, 20.2);
        System.out.println("Difference of doubles: " + difference);
    }
}
