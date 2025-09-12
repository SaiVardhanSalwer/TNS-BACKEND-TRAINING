package CollectionFramework;

import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        // Create an ArrayList of Integers
        java.util.ArrayList<Integer> numbers = new java.util.ArrayList<>();

        // Add elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println("Numbers List: " + numbers);

        // Access element
        System.out.println("First number: " + numbers.get(0));

        // Modify element
        numbers.set(2, 35); // change 30 -> 35
        System.out.println("After Update: " + numbers);

        // Remove element
        numbers.remove(Integer.valueOf(20));
        System.out.println("After Removing 20: " + numbers);

        // Check if list contains a value
        System.out.println("Contains 40? " + numbers.contains(40));

        // Size of list
        System.out.println("Size of List: " + numbers.size());

        // Iterate using for-each loop
        System.out.println("\nIterating through list:");
        for (Integer num : numbers) {
            System.out.println(num);
        }
    }
}

