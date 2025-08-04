import java.util.LinkedList;
import java.util.Scanner;

class MergeSortedLinkedList {
    // Function to merge two sorted linked lists
    public static LinkedList<Integer> mergeSortedLists(LinkedList<Integer> list1, LinkedList<Integer> list2) {
        LinkedList<Integer> mergedList = new LinkedList<>();
        int i = 0, j = 0;

        while (i < list1.size() && j < list2.size()) {
            if (list1.get(i) < list2.get(j)) {
                mergedList.add(list1.get(i));
                i++;
            } else {
                mergedList.add(list2.get(j));
                j++;
            }
        }

        while (i < list1.size()) {
            mergedList.add(list1.get(i));
            i++;
        }

        while (j < list2.size()) {
            mergedList.add(list2.get(j));
            j++;
        }

        return mergedList;
    }

    // Function to take user input for linked list
    public static LinkedList<Integer> getUserInput() {
        Scanner scanner = new Scanner(System.in);
        LinkedList<Integer> list = new LinkedList<>();

        System.out.print("Enter the number of elements in the list: ");
        int n = scanner.nextInt();

        System.out.println("Enter the elements in sorted order:");
        for (int i = 0; i < n; i++) {
            list.add(scanner.nextInt());
        }

        return list;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter first sorted linked list:");
        LinkedList<Integer> list1 = getUserInput();

        System.out.println("Enter second sorted linked list:");
        LinkedList<Integer> list2 = getUserInput();

        LinkedList<Integer> mergedList = mergeSortedLists(list1, list2);
        System.out.println("Merged Sorted Linked List: " + mergedList);
        
        scanner.close();
    }
}
