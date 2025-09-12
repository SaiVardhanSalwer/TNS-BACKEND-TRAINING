package CollectionFramework;

import java.util.Vector;

public class VectorDemo {
    public static void main(String[] args) {
        // Create a Vector of Integers
        Vector<Integer> numbers = new Vector<>();

        // Add elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println("Vector: " + numbers);

        // Access element
        System.out.println("First element: " + numbers.get(0));

        // Update element
        numbers.set(2, 35); // change 30 -> 35
        System.out.println("After Update: " + numbers);

        // Remove element
        numbers.remove(Integer.valueOf(20));
        System.out.println("After Removing 20: " + numbers);

        // Check if Vector contains an element
        System.out.println("Contains 40? " + numbers.contains(40));

        // Size and Capacity
        System.out.println("Size: " + numbers.size());
        System.out.println("Capacity: " + numbers.capacity());

        // Iterate using for-each loop
        System.out.println("\nIterating through Vector:");
        for (Integer num : numbers) {
            System.out.println(num);
        }
    }
}

