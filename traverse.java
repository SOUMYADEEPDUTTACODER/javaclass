import java.util.LinkedList;

public class traverse {
    public static void main(String[] args) {
        // Create a LinkedList of integers
        LinkedList<Integer> list = new LinkedList<>();

        // Add elements to the list
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        // Traverse the list using a for loop
        System.out.println("Traversing the linked list:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println("Element at index " + i + ": " + list.get(i));
        }

        // You can also use an enhanced for loop
        System.out.println("\nUsing enhanced for loop:");
        for (int value : list) {
            System.out.println(value);
        }

        // You can also use an iterator (optional)
        System.out.println("\nUsing iterator:");
        var iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

    
}
