package tns_backend_training_basics;

public class ExplicitTypeCasting {
     public static void main(String[] args) {
        int num = 130;         // int value
        byte b = (byte) num;   // int → byte (may lose data)
        System.out.println("Integer value: " + num);
        System.out.println("Byte value: " + b);
    }
}
