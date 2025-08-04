import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Ask for the number of elements in the array
        System.out.println("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        // Create an array of size n
        int[] arr = new int[n];
        
        // Ask the user to input array elements
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        // Initialize min and max with the first element
        int min = arr[0];
        int max = arr[0];

        // Loop to find min and max
        for (int i = 1; i < n; i++) { // Start loop from 1 to avoid redundant check for arr[0]
            if (arr[i] < min) {
                min = arr[i];
            }
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // Print the minimum and maximum values
        System.out.println("Minimum Value: " + min);
        System.out.println("Maximum Value: " + max);

        // Close the scanner
        scanner.close();
    }
}
