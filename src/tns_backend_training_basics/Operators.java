package tns_backend_training_basics;

public class Operators {
     public static void main(String[] args) {
        int a = 10, b = 5;

        // 1. Relational Operators
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println("a > b  : " + (a > b));
        System.out.println("a < b  : " + (a < b));
        System.out.println("a >= b : " + (a >= b));
        System.out.println("a <= b : " + (a <= b));

        // 2. Logical Operators
        boolean x = true, y = false;
        System.out.println("x && y : " + (x && y)); // AND
        System.out.println("x || y : " + (x || y)); // OR
        System.out.println("!x     : " + (!x));     // NOT

        // 3. Assignment Operators
        int num = 20;
        num += 5; // num = num + 5
        System.out.println("After += : " + num);
        num -= 3; // num = num - 3
        System.out.println("After -= : " + num);
        num *= 2;
        System.out.println("After *= : " + num);
        num /= 4;
        System.out.println("After /= : " + num);
        num %= 3;
        System.out.println("After %= : " + num);

        // 4. Bitwise Operators
        int m = 5, n = 3;
        System.out.println("m & n  : " + (m & n));  // AND
        System.out.println("m | n  : " + (m | n));  // OR
        System.out.println("m ^ n  : " + (m ^ n));  // XOR
        System.out.println("~m     : " + (~m));     // NOT
        System.out.println("m << 1 : " + (m << 1)); // Left shift
        System.out.println("m >> 1 : " + (m >> 1)); // Right shift
        System.out.println("m >>> 1: " + (m >>> 1));// Unsigned right shift

        // 5. Ternary Operator
        int max = (a > b) ? a : b;
        System.out.println("Max value: " + max);
    }
}
