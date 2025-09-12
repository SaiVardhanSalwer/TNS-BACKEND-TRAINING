package CollectionFramework;

import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        // Create a LinkedList of Strings
        LinkedList<String> animals = new LinkedList<>();

        // Add elements
        animals.add("Dog");
        animals.add("Cat");
        animals.add("Horse");
        animals.add("Elephant");

        System.out.println("Animals List: " + animals);

        // Access element
        System.out.println("First Animal: " + animals.get(0));

        // Add element at first and last
        animals.addFirst("Tiger");
        animals.addLast("Lion");
        System.out.println("After adding Tiger & Lion: " + animals);

        // Remove elements
        animals.remove("Cat");
        animals.removeFirst();
        System.out.println("After Removing Cat & First element: " + animals);

        // Check if list contains a value
        System.out.println("Contains Horse? " + animals.contains("Horse"));

        // Size of list
        System.out.println("Size of List: " + animals.size());

        // Iterate using for-each loop
        System.out.println("\nIterating through LinkedList:");
        for (String animal : animals) {
            System.out.println(animal);
        }
    }
}

