package exceptionalhandling;

public class Finally {
    public static void main(String[] args) {
        try {
            int num = 10 / 0; // exception occurs
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Finally block always executes!");
        }
    }
}
