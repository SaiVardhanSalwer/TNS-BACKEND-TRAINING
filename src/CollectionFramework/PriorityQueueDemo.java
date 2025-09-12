package CollectionFramework;

import java.util.PriorityQueue;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        // Create a PriorityQueue of Integers
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // Add elements
        pq.add(50);
        pq.add(20);
        pq.add(40);
        pq.add(10);
        pq.add(30);

        System.out.println("PriorityQueue elements: " + pq);

        // Peek - get head element without removing
        System.out.println("Head element (peek): " + pq.peek());

        // Poll - remove head element
        System.out.println("Removed element (poll): " + pq.poll());
        System.out.println("After poll: " + pq);

        // Remove a specific element
        pq.remove(40);
        System.out.println("After removing 40: " + pq);

        // Check if contains
        System.out.println("Contains 30? " + pq.contains(30));

        // Size
        System.out.println("Size of PriorityQueue: " + pq.size());

        // Iterate (order may not be sorted fully)
        System.out.println("\nIterating through PriorityQueue:");
        for (Integer num : pq) {
            System.out.println(num);
        }
    }
}

