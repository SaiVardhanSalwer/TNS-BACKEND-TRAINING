package oopsdemo;

public class OverloadDemo {
    public int calculate(int a, int b) {
        return a + b; 
    }

    
    public float calculate(float a, float b, float c) {
        return a * b * c; 
    }

    
    public double calculate(double a, double b) {
        return a - b; 
    }
}
