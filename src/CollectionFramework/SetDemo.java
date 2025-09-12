package CollectionFramework;

import java.util.HashSet;
import java.util.Set;

public class SetDemo {
    public static void main(String[] args) {
        // Create a Set using HashSet
        Set<String> cities = new HashSet<>();

        // Add elements
        cities.add("Hyderabad");
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Chennai");
        cities.add("Delhi"); // duplicate, won't be added

        System.out.println("Cities Set: " + cities);

        // Remove element
        cities.remove("Mumbai");
        System.out.println("After Removing Mumbai: " + cities);

        // Check if set contains a value
        System.out.println("Contains Chennai? " + cities.contains("Chennai"));

        // Size of set
        System.out.println("Size of Set: " + cities.size());

        // Iterate using for-each loop
        System.out.println("\nIterating through Set:");
        for (String city : cities) {
            System.out.println(city);
        }
    }
}

